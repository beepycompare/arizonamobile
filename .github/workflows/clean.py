#!/usr/bin/env python3
import pathlib
import re
import shutil
import subprocess
import tarfile
import tempfile

ROOT = pathlib.Path(__file__).resolve().parents[2]
SOURCES = ROOT / "sources"
RESOURCES = ROOT / "resources"

GENERATED_NAME = re.compile(r"^(?:R(?:\$.*)?|BuildConfig)\.java$")
RES_ID_PREFIX = re.compile(r"res_0x[0-9a-fA-F]{8}_")

JADX_LINE = re.compile(r"^\s*/\*\s*JADX\s+(?:INFO|WARN|WARNING|DEBUG|TRACE):.*?\*/\s*$")
JADX_BLOCK_START = re.compile(r"^\s*/\*\s*JADX\s+(?:ERROR|WARN|WARNING):")
LOADED_FROM = re.compile(r"^\s*/\*\s*loaded from:.*?\*/\s*$", re.IGNORECASE)
JADX_INLINE = re.compile(r"\s*/\*\s*JADX\s+(?:INFO|WARN|WARNING|ERROR|DEBUG|TRACE):.*?\*/")

SYNTHETIC_METHOD = re.compile(r"\b(mo?)(\d{3,})([A-Za-z_$])")
SYNTHETIC_BACKPORT = re.compile(r"(\$\$ExternalSyntheticBackport)\d+")
SYNTHETIC_LAMBDA = re.compile(r"(\$\$ExternalSyntheticLambda)\d+")


def clean(text: str) -> str:
    lines = text.splitlines()
    out = []
    in_block = False
    for line in lines:
        if in_block:
            if "*/" in line:
                in_block = False
            continue
        if JADX_LINE.match(line) or LOADED_FROM.match(line):
            continue
        if JADX_BLOCK_START.match(line):
            if "*/" not in line:
                in_block = True
            continue
        out.append(line.rstrip())

    text = "\n".join(out)
    text = JADX_INLINE.sub("", text)

    # Resource IDs: res_0x7f0801ac_name -> res_name
    text = RES_ID_PREFIX.sub("res_", text)

    # R8/Compose synthetic names:
    # mo11517tryReceivePtdJZtk -> moNtryReceivePtdJZtk
    # m11528getOrNullImpl -> mNgetOrNullImpl
    text = SYNTHETIC_METHOD.sub(r"\1N\3", text)
    text = SYNTHETIC_BACKPORT.sub(r"\1N", text)
    text = SYNTHETIC_LAMBDA.sub(r"\1N", text)

    text = re.sub(r"[ \t]+(?=\n)", "", text)
    text = re.sub(r"\n{3,}", "\n\n", text)
    return text.rstrip() + "\n"


def normalize_rel(rel: str) -> str:
    return "/".join(RES_ID_PREFIX.sub("res_", part) for part in rel.split("/"))


def normalize_worktree_paths() -> int:
    renamed = 0
    files = []
    for base in (SOURCES, RESOURCES):
        if base.is_dir():
            files.extend(p for p in base.rglob("*") if p.is_file())

    for path in files:
        rel = path.relative_to(ROOT).as_posix()
        new_rel = normalize_rel(rel)
        if new_rel == rel:
            continue
        target = ROOT / new_rel
        if target.exists():
            print(f"WARN: skip rename, target exists: {new_rel}")
            continue
        target.parent.mkdir(parents=True, exist_ok=True)
        shutil.move(str(path), str(target))
        renamed += 1
    return renamed


def extract_head_tree(dest: pathlib.Path) -> None:
    proc = subprocess.Popen(
        ["git", "archive", "--format=tar", "HEAD", "sources", "resources"],
        cwd=ROOT,
        stdout=subprocess.PIPE,
        stderr=subprocess.PIPE,
    )
    with tarfile.open(fileobj=proc.stdout, mode="r|") as tar:
        tar.extractall(dest)
    proc.wait()
    if proc.returncode != 0:
        raise SystemExit("git archive failed: " + proc.stderr.read().decode("utf-8", "replace"))


def main() -> None:
    if not SOURCES.is_dir():
        raise SystemExit("sources directory not found")

    removed = 0
    for path in SOURCES.rglob("*.java"):
        if GENERATED_NAME.match(path.name):
            path.unlink()
            removed += 1

    renamed = normalize_worktree_paths()
    text_exts = {".java", ".xml"}
    reverted = 0
    updated = 0

    with tempfile.TemporaryDirectory() as tmp:
        tmp_path = pathlib.Path(tmp)
        extract_head_tree(tmp_path)

        old_map = {}
        for base_name in ("sources", "resources"):
            base = tmp_path / base_name
            if not base.is_dir():
                continue
            for p in base.rglob("*"):
                if p.is_file():
                    rel = p.relative_to(tmp_path).as_posix()
                    old_map[normalize_rel(rel)] = (rel, p)

        for base in (SOURCES, RESOURCES):
            if not base.is_dir():
                continue
            for path in sorted(base.rglob("*")):
                if not path.is_file() or path.suffix not in text_exts:
                    continue

                rel = path.relative_to(ROOT).as_posix()
                new_text = path.read_text(encoding="utf-8", errors="replace")
                cleaned_new = clean(new_text)

                old_entry = old_map.get(rel)
                if old_entry is not None:
                    old_rel, old_path = old_entry
                    if old_rel == rel:
                        old_text = old_path.read_text(encoding="utf-8", errors="replace")
                        if clean(old_text) == cleaned_new:
                            shutil.copyfile(old_path, path)
                            reverted += 1
                            continue
                    # old_rel != rel — одноразовое переименование файла с ID,
                    # сразу коммитим уже очищенный вариант

                if cleaned_new != new_text:
                    path.write_text(cleaned_new, encoding="utf-8", newline="\n")
                updated += 1

    print(f"removed generated: {removed}, renamed: {renamed}, reverted noise-only: {reverted}, updated: {updated}")


if __name__ == "__main__":
    main()
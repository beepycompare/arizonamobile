#!/usr/bin/env python3
import pathlib
import re
import subprocess

ROOT = pathlib.Path(__file__).resolve().parents[2]
SOURCES = ROOT / "sources"

GENERATED_NAME = re.compile(r"^(?:R(?:\$.*)?|BuildConfig)\.java$")
JADX_LINE = re.compile(r"^\s*/\*\s*JADX\s+(?:INFO|WARN|WARNING|DEBUG|TRACE):.*?\*/\s*$")
JADX_BLOCK_START = re.compile(r"^\s*/\*\s*JADX\s+(?:ERROR|WARN|WARNING):")
LOADED_FROM = re.compile(r"^\s*/\*\s*loaded from:.*?\*/\s*$", re.IGNORECASE)
JADX_INLINE = re.compile(r"\s*/\*\s*JADX\s+(?:INFO|WARN|WARNING|ERROR|DEBUG|TRACE):.*?\*/")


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
    # R8 synthetic backport methods: m9994m -> mN and class index ...Backport0 -> ...BackportN
    text = re.sub(r"\bm\d{3,}([A-Za-z_$])\b", r"mN\1", text)
    text = re.sub(r"(\$\$ExternalSyntheticBackport)\d+", r"\1N", text)
    text = re.sub(r"[ \t]+(?=\n)", "", text)
    text = re.sub(r"\n{3,}", "\n\n", text)
    return text.rstrip() + "\n"


def git(*args, check=False):
    return subprocess.run(
        ["git", *args],
        cwd=ROOT,
        capture_output=True,
        text=True,
        encoding="utf-8",
        errors="replace",
        check=check,
    )


def main():
    if not SOURCES.is_dir():
        raise SystemExit("sources directory not found")

    removed = 0
    for path in SOURCES.rglob("*.java"):
        if GENERATED_NAME.match(path.name):
            path.unlink()
            removed += 1

    reverted = 0
    updated = 0
    for path in sorted(SOURCES.rglob("*.java")):
        rel = path.relative_to(ROOT).as_posix()
        new_text = path.read_text(encoding="utf-8", errors="replace")
        cleaned_new = clean(new_text)

        old = git("show", f"HEAD:{rel}")
        if old.returncode == 0:
            cleaned_old = clean(old.stdout)
            if cleaned_old == cleaned_new:
                git("checkout", "HEAD", "--", rel)
                reverted += 1
                continue

        if cleaned_new != new_text:
            path.write_text(cleaned_new, encoding="utf-8", newline="\n")
        updated += 1

    print(f"removed generated: {removed}, reverted noise-only: {reverted}, updated: {updated}")


if __name__ == "__main__":
    main()
package io.appmetrica.analytics.impl;

import java.io.Closeable;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
public abstract class AbstractC0396lb {
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.io.File r9) {
        /*
            r1 = 0
            if (r9 == 0) goto L78
            boolean r0 = r9.exists()
            if (r0 != 0) goto Lb
            goto L78
        Lb:
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L46 java.lang.Throwable -> L6d
            java.lang.String r0 = "r"
            r2.<init>(r9, r0)     // Catch: java.lang.Throwable -> L46 java.lang.Throwable -> L6d
            java.nio.channels.FileChannel r3 = r2.getChannel()     // Catch: java.lang.Throwable -> L41 java.lang.Throwable -> L44
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r8 = 1
            r4 = 0
            java.nio.channels.FileLock r4 = r3.lock(r4, r6, r8)     // Catch: java.lang.Throwable -> L41 java.lang.Throwable -> L44
            long r5 = r9.length()     // Catch: java.lang.Throwable -> L3f java.lang.Throwable -> L6f
            int r0 = (int) r5     // Catch: java.lang.Throwable -> L3f java.lang.Throwable -> L6f
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)     // Catch: java.lang.Throwable -> L3f java.lang.Throwable -> L6f
            r3.read(r0)     // Catch: java.lang.Throwable -> L3f java.lang.Throwable -> L6f
            r0.flip()     // Catch: java.lang.Throwable -> L3f java.lang.Throwable -> L6f
            byte[] r0 = r0.array()     // Catch: java.lang.Throwable -> L3f java.lang.Throwable -> L6f
            r9.getAbsolutePath()
            a(r4)
            io.appmetrica.analytics.impl.Oo.a(r2)
            goto L79
        L3f:
            r0 = move-exception
            goto L49
        L41:
            r0 = move-exception
            r4 = r1
            goto L49
        L44:
            r4 = r1
            goto L6f
        L46:
            r0 = move-exception
            r2 = r1
            r4 = r2
        L49:
            io.appmetrica.analytics.impl.qk r3 = io.appmetrica.analytics.impl.Oj.f713a     // Catch: java.lang.Throwable -> L62
            java.lang.String r5 = "error_during_file_reading"
            r3.getClass()     // Catch: java.lang.Throwable -> L62
            io.appmetrica.analytics.impl.Pj r6 = new io.appmetrica.analytics.impl.Pj     // Catch: java.lang.Throwable -> L62
            r6.<init>(r5, r0)     // Catch: java.lang.Throwable -> L62
            r3.a(r6)     // Catch: java.lang.Throwable -> L62
            r9.getAbsolutePath()
            a(r4)
            io.appmetrica.analytics.impl.Oo.a(r2)
            goto L78
        L62:
            r0 = move-exception
            r9.getAbsolutePath()
            a(r4)
            io.appmetrica.analytics.impl.Oo.a(r2)
            throw r0
        L6d:
            r2 = r1
            r4 = r2
        L6f:
            r9.getAbsolutePath()
            a(r4)
            io.appmetrica.analytics.impl.Oo.a(r2)
        L78:
            r0 = r1
        L79:
            if (r0 == 0) goto L82
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r9 = java.nio.charset.StandardCharsets.UTF_8
            r1.<init>(r0, r9)
        L82:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.AbstractC0396lb.a(java.io.File):java.lang.String");
    }

    public static void a(FileLock fileLock) {
        if (fileLock == null || !fileLock.isValid()) {
            return;
        }
        try {
            fileLock.release();
        } catch (IOException unused) {
        }
    }

    public static void a(String str, FileOutputStream fileOutputStream) {
        FileLock fileLock = null;
        try {
            FileChannel channel = fileOutputStream.getChannel();
            fileLock = channel.lock();
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            ByteBuffer allocate = ByteBuffer.allocate(bytes.length);
            allocate.put(bytes);
            allocate.flip();
            channel.write(allocate);
            channel.force(true);
        } catch (IOException unused) {
        } finally {
            a(fileLock);
            Oo.a((Closeable) fileOutputStream);
        }
    }

    public static byte[] a(String str) {
        try {
            return MessageDigest.getInstance("MD5").digest(str.getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException unused) {
            return new byte[0];
        }
    }
}

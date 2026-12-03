package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oy2 implements Closeable {
    public final RandomAccessFile X;
    public final FileChannel Y;
    public final long[] Z;
    public final long[] h0;
    public final int[] i0;

    public oy2(File file) {
        int i;
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        this.X = randomAccessFile;
        FileChannel channel = randomAccessFile.getChannel();
        channel.getClass();
        this.Y = channel;
        try {
            long size = channel.size();
            byte[] bArr = st3.j;
            if (size < 21) {
                throw new IOException("too short");
            }
            byte[] bArr2 = new byte[5];
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2);
            byteBufferWrap.getClass();
            j(0L, byteBufferWrap);
            if (!Arrays.equals(bArr2, bArr)) {
                throw new IOException("not a frame pack");
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            ByteBuffer byteBufferOrder = byteBufferAllocate.order(byteOrder);
            byteBufferOrder.getClass();
            j(size - 16, byteBufferOrder);
            byteBufferOrder.flip();
            long j = byteBufferOrder.getLong();
            int i2 = byteBufferOrder.getInt();
            byte[] bArr3 = new byte[4];
            byteBufferOrder.get(bArr3);
            if (!Arrays.equals(bArr3, st3.k) || i2 < 0 || (i2 * 20) + j + 16 != size) {
                throw new IOException("no index");
            }
            ByteBuffer byteBufferOrder2 = ByteBuffer.allocate(i2 * 20).order(byteOrder);
            byteBufferOrder2.getClass();
            j(j, byteBufferOrder2);
            byteBufferOrder2.flip();
            this.Z = new long[i2];
            this.h0 = new long[i2];
            this.i0 = new int[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                this.Z[i3] = byteBufferOrder2.getLong();
                this.h0[i3] = byteBufferOrder2.getLong();
                this.i0[i3] = byteBufferOrder2.getInt();
                long j2 = this.h0[i3];
                if (j2 < 5 || (i = this.i0[i3]) < 0 || j2 + i > j) {
                    throw new IOException("bad entry " + i3);
                }
            }
        } catch (Throwable th) {
            try {
                this.X.close();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.X.close();
        } catch (Throwable unused) {
        }
    }

    public final int d(long j) {
        long[] jArr = this.Z;
        jArr.getClass();
        if (jArr.length == 0) {
            return -1;
        }
        int length = jArr.length - 1;
        int i = 0;
        while (i < length) {
            int i2 = (i + length) >>> 1;
            if (jArr[i2] < j) {
                i = i2 + 1;
            } else {
                length = i2;
            }
        }
        long j2 = jArr[i];
        if (j2 >= j && i > 0) {
            int i3 = i - 1;
            if (j - jArr[i3] <= j2 - j) {
                return i3;
            }
        }
        return i;
    }

    public final void j(long j, ByteBuffer byteBuffer) throws IOException {
        while (byteBuffer.hasRemaining()) {
            int i = this.Y.read(byteBuffer, j);
            if (i < 0) {
                ju1.q("unexpected end");
                return;
            }
            j += i;
        }
    }
}

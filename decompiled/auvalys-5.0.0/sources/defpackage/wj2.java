package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wj2 extends InputStream {
    public final InputStream X;
    public int Y = 1073741824;

    public wj2(InputStream inputStream) {
        this.X = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.Y;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.X.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.X.read();
        if (i == -1) {
            this.Y = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.X.skip(j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i = this.X.read(bArr);
        if (i == -1) {
            this.Y = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.X.read(bArr, i, i2);
        if (i3 == -1) {
            this.Y = 0;
        }
        return i3;
    }
}

package defpackage;

import java.io.InputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fs1 extends InputStream {
    public final kk8 X;
    public final hs1 Y;
    public boolean h0 = false;
    public boolean i0 = false;
    public final byte[] Z = new byte[1];

    public fs1(kk8 kk8Var, hs1 hs1Var) {
        this.X = kk8Var;
        this.Y = hs1Var;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.i0) {
            return;
        }
        this.X.close();
        this.i0 = true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        w02.L(!this.i0);
        boolean z = this.h0;
        kk8 kk8Var = this.X;
        if (!z) {
            kk8Var.j(this.Y);
            this.h0 = true;
        }
        int i3 = kk8Var.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        return i3;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.Z;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}

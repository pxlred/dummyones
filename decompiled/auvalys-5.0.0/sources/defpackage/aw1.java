package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aw1 implements en2 {
    public final wr1 Y;
    public final long Z;
    public long h0;
    public int j0;
    public int k0;
    public byte[] i0 = new byte[65536];
    public final byte[] X = new byte[4096];

    static {
        gc5.a("media3.extractor");
    }

    public aw1(wr1 wr1Var, long j, long j2) {
        this.Y = wr1Var;
        this.h0 = j;
        this.Z = j2;
    }

    public final boolean a(int i, boolean z) throws EOFException, InterruptedIOException {
        b(i);
        int iC = this.k0 - this.j0;
        while (iC < i) {
            aw1 aw1Var = this;
            int i2 = i;
            boolean z2 = z;
            iC = aw1Var.c(this.i0, this.j0, i2, iC, z2);
            if (iC == -1) {
                return false;
            }
            aw1Var.k0 = aw1Var.j0 + iC;
            this = aw1Var;
            i = i2;
            z = z2;
        }
        this.j0 += i;
        return true;
    }

    public final void b(int i) {
        int i2 = this.j0 + i;
        byte[] bArr = this.i0;
        if (i2 > bArr.length) {
            this.i0 = Arrays.copyOf(this.i0, ao9.h(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    public final int c(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.Y.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    public final void d(int i) {
        int i2 = this.k0 - i;
        this.k0 = i2;
        this.j0 = 0;
        byte[] bArr = this.i0;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.i0 = bArr2;
    }

    @Override // defpackage.en2
    public final long f() {
        return this.Z;
    }

    @Override // defpackage.en2
    public final long getPosition() {
        return this.h0;
    }

    @Override // defpackage.en2
    public final boolean i(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = this.k0;
        if (i3 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i3, i2);
            System.arraycopy(this.i0, 0, bArr, i, iMin);
            d(iMin);
        }
        int iC = iMin;
        while (iC < i2 && iC != -1) {
            iC = c(bArr, i, i2, iC, z);
        }
        if (iC != -1) {
            this.h0 += iC;
        }
        return iC != -1;
    }

    @Override // defpackage.en2
    public final boolean k(int i, boolean z) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.k0, i);
        d(iMin);
        int iC = iMin;
        while (iC < i && iC != -1) {
            byte[] bArr = this.X;
            iC = c(bArr, -iC, Math.min(i, bArr.length + iC), iC, z);
        }
        if (iC != -1) {
            this.h0 += iC;
        }
        return iC != -1;
    }

    @Override // defpackage.en2
    public final boolean l(byte[] bArr, int i, int i2, boolean z) {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.i0, this.j0 - i2, bArr, i, i2);
        return true;
    }

    @Override // defpackage.en2
    public final long m() {
        return this.h0 + this.j0;
    }

    @Override // defpackage.en2
    public final void n(int i) throws EOFException, InterruptedIOException {
        a(i, false);
    }

    @Override // defpackage.en2
    public final int p(int i) throws EOFException, InterruptedIOException {
        aw1 aw1Var;
        int iMin = Math.min(this.k0, i);
        d(iMin);
        if (iMin == 0) {
            byte[] bArr = this.X;
            aw1Var = this;
            iMin = aw1Var.c(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            aw1Var = this;
        }
        if (iMin != -1) {
            aw1Var.h0 += iMin;
        }
        return iMin;
    }

    @Override // defpackage.wr1
    public final int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        aw1 aw1Var;
        int i3 = this.k0;
        int iC = 0;
        if (i3 != 0) {
            int iMin = Math.min(i3, i2);
            System.arraycopy(this.i0, 0, bArr, i, iMin);
            d(iMin);
            iC = iMin;
        }
        if (iC == 0) {
            aw1Var = this;
            iC = aw1Var.c(bArr, i, i2, 0, true);
        } else {
            aw1Var = this;
        }
        if (iC != -1) {
            aw1Var.h0 += iC;
        }
        return iC;
    }

    @Override // defpackage.en2
    public final void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        i(bArr, i, i2, false);
    }

    @Override // defpackage.en2
    public final int t(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        aw1 aw1Var;
        int iMin;
        b(i2);
        int i3 = this.k0;
        int i4 = this.j0;
        int i5 = i3 - i4;
        if (i5 == 0) {
            aw1Var = this;
            iMin = aw1Var.c(this.i0, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            aw1Var.k0 += iMin;
        } else {
            aw1Var = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(aw1Var.i0, aw1Var.j0, bArr, i, iMin);
        aw1Var.j0 += iMin;
        return iMin;
    }

    @Override // defpackage.en2
    public final void v() {
        this.j0 = 0;
    }

    @Override // defpackage.en2
    public final void w(int i) throws EOFException, InterruptedIOException {
        k(i, false);
    }

    @Override // defpackage.en2
    public final void z(byte[] bArr, int i, int i2) {
        l(bArr, i, i2, false);
    }
}

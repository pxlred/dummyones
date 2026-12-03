package defpackage;

import java.io.EOFException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kr8 implements vc9 {
    public final vc9 a;
    public final hr8 b;
    public jr8 g;
    public jx2 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = ao9.b;
    public final i86 c = new i86();

    public kr8(vc9 vc9Var, hr8 hr8Var) {
        this.a = vc9Var;
        this.b = hr8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.vc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, uc9 uc9Var) {
        int i4;
        int i5;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, uc9Var);
            return;
        }
        w02.z("DRM on subtitles is not supported", uc9Var == null);
        int i6 = (this.e - i3) - i2;
        try {
            i4 = i6;
        } catch (RuntimeException e) {
            e = e;
            i4 = i6;
        }
        try {
            this.g.E(this.f, i4, i2, ir8.c, new iu1(this, j, i));
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!this.i) {
                throw runtimeException;
            }
            r55.q0("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i5 = i4 + i2;
            this.d = i5;
            if (i5 != this.e) {
            }
        }
        i5 = i4 + i2;
        this.d = i5;
        if (i5 != this.e) {
            this.d = 0;
            this.e = 0;
        }
    }

    @Override // defpackage.vc9
    public final void b(i86 i86Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(i86Var, i, i2);
            return;
        }
        h(i);
        i86Var.k(this.f, this.e, i);
        this.e += i;
    }

    @Override // defpackage.vc9
    public final int f(wr1 wr1Var, int i, boolean z) throws EOFException {
        if (this.g == null) {
            return this.a.f(wr1Var, i, z);
        }
        h(i);
        int i2 = wr1Var.read(this.f, this.e, i);
        if (i2 != -1) {
            this.e += i2;
            return i2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.vc9
    public final void g(jx2 jx2Var) {
        jx2Var.o.getClass();
        String str = jx2Var.o;
        w02.A(tj5.f(str) == 3);
        boolean zEquals = jx2Var.equals(this.h);
        hr8 hr8Var = this.b;
        if (!zEquals) {
            this.h = jx2Var;
            this.g = hr8Var.k(jx2Var) ? hr8Var.w(jx2Var) : null;
        }
        jr8 jr8Var = this.g;
        vc9 vc9Var = this.a;
        if (jr8Var == null) {
            vc9Var.g(jx2Var);
            return;
        }
        ix2 ix2VarA = jx2Var.a();
        ix2VarA.n = tj5.k("application/x-media3-cues");
        ix2VarA.j = str;
        ix2VarA.s = Long.MAX_VALUE;
        ix2VarA.L = hr8Var.J(jx2Var);
        fo0.v(ix2VarA, vc9Var);
    }

    public final void h(int i) {
        int length = this.f.length;
        int i2 = this.e;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.d;
        int iMax = Math.max(i3 * 2, i + i3);
        byte[] bArr = this.f;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.d, bArr2, 0, i3);
        this.d = 0;
        this.e = i3;
        this.f = bArr2;
    }
}

package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sy1 extends ry1 {
    public final boolean A0;
    public final int B0;
    public final boolean C0;
    public final String D0;
    public final boolean i0;
    public final oy1 j0;
    public final boolean k0;
    public final boolean l0;
    public final boolean m0;
    public final int n0;
    public final int o0;
    public final int p0;
    public final int q0;
    public final int r0;
    public final int s0;
    public final int t0;
    public final boolean u0;
    public final int v0;
    public final boolean w0;
    public final int x0;
    public final boolean y0;
    public final boolean z0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sy1(int i, sc9 sc9Var, int i2, oy1 oy1Var, int i3, String str, int i4, boolean z) {
        boolean z2;
        boolean z3;
        int i5;
        int iG;
        int i6;
        String strC;
        jx2 jx2Var;
        int i7;
        int i8;
        int i9;
        jx2 jx2Var2;
        int i10;
        int i11;
        int i12;
        super(i, sc9Var, i2);
        this.j0 = oy1Var;
        boolean z4 = oy1Var.x0;
        fm3 fm3Var = oy1Var.m;
        fm3 fm3Var2 = oy1Var.o;
        int i13 = z4 ? 24 : 16;
        int i14 = 0;
        this.w0 = false;
        if (!z || (((i10 = (jx2Var2 = this.h0).v) != -1 && i10 > oy1Var.a) || ((i11 = jx2Var2.w) != -1 && i11 > oy1Var.b))) {
            z2 = false;
        } else {
            float f = jx2Var2.z;
            if ((f == -1.0f || f <= oy1Var.c) && ((i12 = jx2Var2.j) == -1 || i12 <= oy1Var.d)) {
                z2 = true;
            }
        }
        this.i0 = z2;
        if (!z || (((i7 = (jx2Var = this.h0).v) != -1 && i7 < oy1Var.e) || ((i8 = jx2Var.w) != -1 && i8 < oy1Var.f))) {
            z3 = false;
        } else {
            float f2 = jx2Var.z;
            if ((f2 == -1.0f || f2 >= oy1Var.g) && ((i9 = jx2Var.j) == -1 || i9 >= oy1Var.h)) {
                z3 = true;
            }
        }
        this.k0 = z3;
        this.l0 = ha0.l(i3, false);
        jx2 jx2Var3 = this.h0;
        float f3 = jx2Var3.z;
        this.m0 = f3 != -1.0f && f3 >= 10.0f;
        this.n0 = jx2Var3.j;
        this.o0 = jx2Var3.b();
        int i15 = 0;
        while (true) {
            i5 = Integer.MAX_VALUE;
            if (i15 >= fm3Var2.size()) {
                iG = 0;
                i15 = Integer.MAX_VALUE;
                break;
            } else {
                iG = ty1.g(this.h0, (String) fm3Var2.get(i15), false);
                if (iG > 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        this.q0 = i15;
        this.r0 = iG;
        int i16 = this.h0.f;
        int i17 = oy1Var.p;
        p26 p26Var = ty1.k;
        this.s0 = (i16 == 0 || i16 != i17) ? Integer.bitCount(i16 & i17) : Integer.MAX_VALUE;
        int i18 = this.h0.f;
        this.u0 = i18 == 0 || (i18 & 1) != 0;
        this.v0 = ty1.g(this.h0, str, ty1.j(str) == null);
        jx2 jx2Var4 = this.h0;
        String str2 = jx2Var4.o;
        int i19 = i3 & 384;
        if (i19 == 256 && (strC = o95.c(jx2Var4)) != null) {
            str2 = strC;
        }
        int i20 = 0;
        while (true) {
            if (i20 < fm3Var.size()) {
                if (str2 != null && str2.equals(fm3Var.get(i20))) {
                    i5 = i20;
                    break;
                }
                i20++;
            } else {
                break;
            }
        }
        this.p0 = i5;
        this.t0 = ty1.f(this.h0, oy1Var.n);
        this.y0 = i19 == 128 || i19 == 256;
        boolean z5 = i19 == 128;
        this.z0 = z5;
        this.A0 = (i3 & 64) == 64;
        this.D0 = str2;
        if (str2 != null) {
            i6 = 4;
            switch (str2) {
                case "video/dolby-vision":
                    i6 = 5;
                    break;
                case "video/hevc":
                    i6 = 3;
                    break;
                case "video/avc":
                    i6 = 1;
                    break;
                case "video/x-vnd.on2.vp9":
                    i6 = 2;
                    break;
            }
        } else {
            i6 = 0;
        }
        this.B0 = i6;
        this.C0 = z5 && v81.h(this.h0.E);
        boolean z6 = this.i0;
        oy1 oy1Var2 = this.j0;
        jx2 jx2Var5 = this.h0;
        if ((jx2Var5.f & 16384) == 0 && ha0.l(i3, oy1Var2.B0) && (z6 || oy1Var2.w0)) {
            i14 = (!ha0.l(i3, false) || !this.k0 || !z6 || jx2Var5.j == -1 || oy1Var2.G || oy1Var2.F || (i13 & i3) == 0) ? 1 : 2;
        }
        this.x0 = i14;
    }

    public static int c(sy1 sy1Var, sy1 sy1Var2) {
        ad1 ad1VarD = ad1.a.d(sy1Var.l0, sy1Var2.l0);
        Integer numValueOf = Integer.valueOf(sy1Var.q0);
        Integer numValueOf2 = Integer.valueOf(sy1Var2.q0);
        ls5 ls5Var = ls5.Z;
        return ad1VarD.c(numValueOf, numValueOf2, ls5Var).a(sy1Var.r0, sy1Var2.r0).a(sy1Var.s0, sy1Var2.s0).c(Integer.valueOf(sy1Var.t0), Integer.valueOf(sy1Var2.t0), ls5Var).d(sy1Var.u0, sy1Var2.u0).a(sy1Var.v0, sy1Var2.v0).d(sy1Var.m0, sy1Var2.m0).d(sy1Var.i0, sy1Var2.i0).d(sy1Var.k0, sy1Var2.k0).c(Integer.valueOf(sy1Var.p0), Integer.valueOf(sy1Var2.p0), ls5Var).d(sy1Var.y0, sy1Var2.y0).d(sy1Var.A0, sy1Var2.A0).f();
    }

    @Override // defpackage.ry1
    public final int a() {
        return this.x0;
    }

    @Override // defpackage.ry1
    public final boolean b(ry1 ry1Var) {
        sy1 sy1Var = (sy1) ry1Var;
        if (!this.w0 && !Objects.equals(this.D0, sy1Var.D0)) {
            return false;
        }
        this.j0.getClass();
        return this.y0 == sy1Var.y0 && this.A0 == sy1Var.A0;
    }
}

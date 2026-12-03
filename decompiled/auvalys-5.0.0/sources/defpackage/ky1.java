package defpackage;

import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ky1 extends ry1 implements Comparable {
    public final boolean A0;
    public final boolean B0;
    public final boolean C0;
    public final int i0;
    public final boolean j0;
    public final String k0;
    public final oy1 l0;
    public final boolean m0;
    public final int n0;
    public final int o0;
    public final int p0;
    public final int q0;
    public final boolean r0;
    public final boolean s0;
    public final int t0;
    public final int u0;
    public final boolean v0;
    public final int w0;
    public final int x0;
    public final int y0;
    public final int z0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ky1(int i, sc9 sc9Var, int i2, oy1 oy1Var, int i3, boolean z, gy1 gy1Var, int i4) {
        int i5;
        int iG;
        boolean z2;
        int iG2;
        super(i, sc9Var, i2);
        this.l0 = oy1Var;
        boolean z3 = oy1Var.z0;
        fm3 fm3Var = oy1Var.v;
        fm3 fm3Var2 = oy1Var.q;
        int i6 = z3 ? 24 : 16;
        int i7 = 0;
        this.r0 = false;
        this.k0 = ty1.j(this.h0.d);
        this.m0 = ha0.l(i3, false);
        int i8 = 0;
        while (true) {
            i5 = Integer.MAX_VALUE;
            if (i8 >= fm3Var2.size()) {
                iG = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                iG = ty1.g(this.h0, (String) fm3Var2.get(i8), false);
                if (iG > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.o0 = i8;
        this.n0 = iG;
        int i9 = this.h0.f;
        int i10 = oy1Var.s;
        this.p0 = (i9 == 0 || i9 != i10) ? Integer.bitCount(i9 & i10) : Integer.MAX_VALUE;
        this.q0 = ty1.f(this.h0, oy1Var.r);
        jx2 jx2Var = this.h0;
        int i11 = jx2Var.f;
        this.s0 = i11 == 0 || (i11 & 1) != 0;
        this.v0 = (jx2Var.e & 1) != 0;
        String str = jx2Var.o;
        if (str != null) {
            switch (str) {
                case "audio/eac3-joc":
                case "audio/ac4":
                case "audio/iamf":
                    z2 = true;
                    break;
            }
        } else {
            z2 = false;
        }
        this.C0 = z2;
        int i12 = jx2Var.G;
        this.w0 = i12;
        this.x0 = jx2Var.H;
        int i13 = jx2Var.j;
        this.y0 = i13;
        this.j0 = (i13 == -1 || i13 <= oy1Var.u) && (i12 == -1 || i12 <= oy1Var.t) && gy1Var.apply(jx2Var);
        String[] strArrSplit = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            strArrSplit[i14] = ao9.M(strArrSplit[i14]);
        }
        int i15 = 0;
        while (true) {
            if (i15 < strArrSplit.length) {
                iG2 = ty1.g(this.h0, strArrSplit[i15], false);
                if (iG2 <= 0) {
                    i15++;
                }
            } else {
                iG2 = 0;
                i15 = Integer.MAX_VALUE;
            }
        }
        this.t0 = i15;
        this.u0 = iG2;
        int i16 = 0;
        while (true) {
            if (i16 < fm3Var.size()) {
                String str2 = this.h0.o;
                if (str2 == null || !str2.equals(fm3Var.get(i16))) {
                    i16++;
                } else {
                    i5 = i16;
                }
            }
        }
        this.z0 = i5;
        this.A0 = (i3 & 384) == 128;
        this.B0 = (i3 & 64) == 64;
        jx2 jx2Var2 = this.h0;
        boolean z4 = this.j0;
        oy1 oy1Var2 = this.l0;
        boolean z5 = oy1Var2.B0;
        zc9 zc9Var = oy1Var2.w;
        if (ha0.l(i3, z5) && ((z4 || oy1Var2.y0) && (zc9Var.a != 2 || ty1.l(oy1Var2, i3, jx2Var2)))) {
            i7 = (!ha0.l(i3, false) || !z4 || jx2Var2.j == -1 || oy1Var2.G || oy1Var2.F || (!oy1Var2.C0 && z) || zc9Var.a == 2 || (i6 & i3) == 0) ? 1 : 2;
        }
        this.i0 = i7;
    }

    @Override // defpackage.ry1
    public final int a() {
        return this.i0;
    }

    @Override // defpackage.ry1
    public final boolean b(ry1 ry1Var) {
        int i;
        String str;
        ky1 ky1Var = (ky1) ry1Var;
        jx2 jx2Var = ky1Var.h0;
        this.l0.getClass();
        jx2 jx2Var2 = this.h0;
        int i2 = jx2Var2.G;
        if (i2 == -1 || i2 != jx2Var.G) {
            return false;
        }
        return (this.r0 || ((str = jx2Var2.o) != null && TextUtils.equals(str, jx2Var.o))) && (i = jx2Var2.H) != -1 && i == jx2Var.H && this.A0 == ky1Var.A0 && this.B0 == ky1Var.B0;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ky1 ky1Var) {
        p26 p26Var;
        p26 p26VarA;
        boolean z = this.m0;
        boolean z2 = this.j0;
        if (z2 && z) {
            p26VarA = ty1.k;
            p26Var = p26VarA;
        } else {
            p26 p26Var2 = ty1.k;
            p26Var = p26Var2;
            p26VarA = p26Var2.a();
        }
        boolean z3 = ky1Var.m0;
        int i = ky1Var.y0;
        ad1 ad1VarD = ad1.a.d(z, z3);
        Integer numValueOf = Integer.valueOf(this.o0);
        Integer numValueOf2 = Integer.valueOf(ky1Var.o0);
        ls5 ls5Var = ls5.Z;
        ad1 ad1VarC = ad1VarD.c(numValueOf, numValueOf2, ls5Var).a(this.n0, ky1Var.n0).a(this.p0, ky1Var.p0).c(Integer.valueOf(this.q0), Integer.valueOf(ky1Var.q0), ls5Var).d(this.v0, ky1Var.v0).d(this.s0, ky1Var.s0).c(Integer.valueOf(this.t0), Integer.valueOf(ky1Var.t0), ls5Var).a(this.u0, ky1Var.u0).d(z2, ky1Var.j0).c(Integer.valueOf(this.z0), Integer.valueOf(ky1Var.z0), ls5Var);
        boolean z4 = this.l0.F;
        int i2 = this.y0;
        if (z4) {
            ad1VarC = ad1VarC.c(Integer.valueOf(i2), Integer.valueOf(i), p26Var.a());
        }
        ad1 ad1VarC2 = ad1VarC.d(this.A0, ky1Var.A0).d(this.B0, ky1Var.B0).d(this.C0, ky1Var.C0).c(Integer.valueOf(this.w0), Integer.valueOf(ky1Var.w0), p26VarA).c(Integer.valueOf(this.x0), Integer.valueOf(ky1Var.x0), p26VarA);
        if (Objects.equals(this.k0, ky1Var.k0)) {
            ad1VarC2 = ad1VarC2.c(Integer.valueOf(i2), Integer.valueOf(i), p26VarA);
        }
        return ad1VarC2.f();
    }
}

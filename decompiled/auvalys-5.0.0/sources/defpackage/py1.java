package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class py1 extends ry1 implements Comparable {
    public final int i0;
    public final boolean j0;
    public final boolean k0;
    public final boolean l0;
    public final int m0;
    public final int n0;
    public final int o0;
    public final int p0;
    public final int q0;
    public final boolean r0;

    public py1(int i, sc9 sc9Var, int i2, oy1 oy1Var, int i3, String str, String str2) {
        int iG;
        super(i, sc9Var, i2);
        int i4 = 0;
        this.j0 = ha0.l(i3, false);
        int i5 = this.h0.e;
        int i6 = oy1Var.C;
        fm3 fm3Var = oy1Var.y;
        int i7 = i5 & (~i6);
        this.k0 = (i7 & 1) != 0;
        this.l0 = (i7 & 2) != 0;
        fm3 fm3VarN = str2 != null ? fm3.n(str2) : fm3Var.isEmpty() ? fm3.n("") : fm3Var;
        int i8 = 0;
        while (true) {
            if (i8 >= fm3VarN.size()) {
                iG = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                iG = ty1.g(this.h0, (String) fm3VarN.get(i8), oy1Var.D);
                if (iG > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.m0 = i8;
        this.n0 = iG;
        int i9 = str2 != null ? 1088 : oy1Var.A;
        int i10 = this.h0.f;
        p26 p26Var = ty1.k;
        int iBitCount = (i10 == 0 || i10 != i9) ? Integer.bitCount(i9 & i10) : Integer.MAX_VALUE;
        this.o0 = iBitCount;
        jx2 jx2Var = this.h0;
        this.r0 = (1088 & jx2Var.f) != 0;
        int iF = ty1.f(jx2Var, oy1Var.z);
        this.p0 = iF;
        int iG2 = ty1.g(this.h0, str, ty1.j(str) == null);
        this.q0 = iG2;
        boolean z = iG > 0 || (fm3Var.isEmpty() && iBitCount > 0) || ((fm3Var.isEmpty() && iF != Integer.MAX_VALUE) || this.k0 || ((this.l0 && iG2 > 0) || oy1Var.x));
        if (ha0.l(i3, oy1Var.B0) && z) {
            i4 = 1;
        }
        this.i0 = i4;
    }

    @Override // defpackage.ry1
    public final int a() {
        return this.i0;
    }

    @Override // defpackage.ry1
    public final boolean b(ry1 ry1Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(py1 py1Var) {
        ad1 ad1VarD = ad1.a.d(this.j0, py1Var.j0);
        Integer numValueOf = Integer.valueOf(this.m0);
        Integer numValueOf2 = Integer.valueOf(py1Var.m0);
        ls5 ls5Var = ls5.Y;
        ls5 ls5Var2 = ls5.Z;
        ad1 ad1VarC = ad1VarD.c(numValueOf, numValueOf2, ls5Var2);
        int i = py1Var.n0;
        int i2 = this.n0;
        ad1 ad1VarA = ad1VarC.a(i2, i);
        int i3 = py1Var.o0;
        int i4 = this.o0;
        ad1 ad1VarD2 = ad1VarA.a(i4, i3).c(Integer.valueOf(this.p0), Integer.valueOf(py1Var.p0), ls5Var2).d(this.k0, py1Var.k0);
        Boolean boolValueOf = Boolean.valueOf(this.l0);
        Boolean boolValueOf2 = Boolean.valueOf(py1Var.l0);
        if (i2 != 0) {
            ls5Var = ls5Var2;
        }
        ad1 ad1VarA2 = ad1VarD2.c(boolValueOf, boolValueOf2, ls5Var).a(this.q0, py1Var.q0);
        if (i4 == 0) {
            ad1VarA2 = ad1VarA2.e(this.r0, py1Var.r0);
        }
        return ad1VarA2.f();
    }
}

package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ml1 implements b85 {
    public final /* synthetic */ rc4 a;
    public final /* synthetic */ b69 b;
    public final /* synthetic */ xy9 c;
    public final /* synthetic */ im1 d;
    public final /* synthetic */ h13 e;
    public final /* synthetic */ h69 f;
    public final /* synthetic */ gy5 g;
    public final /* synthetic */ r02 h;
    public final /* synthetic */ bf0 i;
    public final /* synthetic */ int j;

    public ml1(rc4 rc4Var, b69 b69Var, xy9 xy9Var, im1 im1Var, h13 h13Var, h69 h69Var, gy5 gy5Var, r02 r02Var, bf0 bf0Var, int i) {
        this.a = rc4Var;
        this.b = b69Var;
        this.c = xy9Var;
        this.d = im1Var;
        this.e = h13Var;
        this.f = h69Var;
        this.g = gy5Var;
        this.h = r02Var;
        this.i = bf0Var;
        this.j = i;
    }

    @Override // defpackage.b85
    public final int a(kt3 kt3Var, List list, int i) {
        rc4 rc4Var = this.a;
        rc4Var.a.a(kt3Var.getLayoutDirection());
        r81 r81Var = (r81) rc4Var.a.g;
        if (r81Var != null) {
            return hk8.b(r81Var.c());
        }
        qi0.p("layoutIntrinsics must be called first");
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0106  */
    @Override // defpackage.b85
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c85 b(e85 e85Var, List list, long j) {
        long j2;
        c79 c79Var;
        rc4 rc4Var;
        c79 c79Var2;
        d79 d79Var;
        c79 c79Var3;
        ml1 ml1Var;
        rc4 rc4Var2;
        b79 b79Var;
        rc4 rc4Var3 = this.a;
        z88 z88VarC = ww6.c();
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        try {
            d79 d79VarD = rc4Var3.d();
            c79 c79Var4 = d79VarD != null ? d79VarD.a : null;
            t12 t12Var = rc4Var3.a;
            y64 layoutDirection = e85Var.getLayoutDirection();
            boolean z = t12Var.a;
            int iB = Integer.MAX_VALUE;
            if (c79Var4 != null) {
                oo5 oo5Var = c79Var4.b;
                b79 b79Var2 = c79Var4.a;
                cp cpVar = (cp) t12Var.b;
                b89 b89Var = (b89) t12Var.c;
                List list2 = (List) t12Var.f;
                r02 r02Var = (r02) t12Var.d;
                zv2 zv2Var = (zv2) t12Var.e;
                if (oo5Var.a.a()) {
                    j2 = j;
                    c79Var = c79Var4;
                } else {
                    cp cpVar2 = b79Var2.a;
                    c79 c79Var5 = c79Var4;
                    long j3 = b79Var2.j;
                    if (tt3.o0(cpVar2, cpVar) && b79Var2.b.c(b89Var) && tt3.o0(b79Var2.c, list2) && b79Var2.d == Integer.MAX_VALUE && b79Var2.e == z && b79Var2.f == 1 && tt3.o0(b79Var2.g, r02Var) && b79Var2.h == layoutDirection && tt3.o0(b79Var2.i, zv2Var) && qi1.j(j) == qi1.j(j3) && (!z || (qi1.h(j) == qi1.h(j3) && qi1.g(j) == qi1.g(j3)))) {
                        c79Var3 = new c79(new b79(b79Var2.a, (b89) t12Var.c, b79Var2.c, b79Var2.d, b79Var2.e, b79Var2.f, b79Var2.g, b79Var2.h, b79Var2.i, j), oo5Var, ri1.d(j, (hk8.b(oo5Var.e) & 4294967295L) | (hk8.b(oo5Var.d) << 32)));
                        rc4Var = rc4Var3;
                        c79Var2 = c79Var5;
                        d79Var = d79VarD;
                    } else {
                        j2 = j;
                        c79Var = c79Var5;
                    }
                }
                t12Var.a(layoutDirection);
                int iJ = qi1.j(j2);
                if (z && qi1.d(j2)) {
                    iB = qi1.h(j2);
                }
                if (iJ != iB) {
                    r81 r81Var = (r81) t12Var.g;
                    if (r81Var == null) {
                        qi0.p("layoutIntrinsics must be called first");
                        return null;
                    }
                    iB = v62.B(hk8.b(r81Var.c()), iJ, iB);
                }
                r81 r81Var2 = (r81) t12Var.g;
                if (r81Var2 == null) {
                    qi0.p("layoutIntrinsics must be called first");
                    return null;
                }
                rc4Var = rc4Var3;
                c79Var2 = c79Var;
                d79Var = d79VarD;
                c79Var3 = new c79(new b79((cp) t12Var.b, (b89) t12Var.c, (List) t12Var.f, Integer.MAX_VALUE, t12Var.a, 1, (r02) t12Var.d, layoutDirection, (zv2) t12Var.e, j2), new oo5(r81Var2, s55.z(0, iB, 0, qi1.g(j2)), Integer.MAX_VALUE, 1), ri1.d(j2, (hk8.b(r22.d) << 32) | (hk8.b(r22.e) & 4294967295L)));
            }
            long j4 = c79Var3.c;
            Integer numValueOf = Integer.valueOf((int) (j4 >> 32));
            Integer numValueOf2 = Integer.valueOf((int) (j4 & 4294967295L));
            int iIntValue = numValueOf.intValue();
            int iIntValue2 = numValueOf2.intValue();
            oo5 oo5Var2 = c79Var3.b;
            oo5Var2.a.a();
            c79 c79Var6 = c79Var2;
            if (tt3.o0(c79Var6, c79Var3)) {
                ml1Var = this;
                rc4Var2 = rc4Var;
            } else {
                rc4Var2 = rc4Var;
                rc4Var2.i.setValue(new d79(c79Var3, d79Var != null ? d79Var.c : null));
                rc4Var2.p = false;
                ml1Var = this;
                b69 b69Var = ml1Var.b;
                if (b69Var.i() && b69Var.h() && ((hc4) ml1Var.c).a() && q79.c(((q79) rc4Var2.A.getValue()).a) && q79.c(((q79) rc4Var2.B.getValue()).a) && rc4Var2.b()) {
                    if (!tt3.o0((c79Var6 == null || (b79Var = c79Var6.a) == null) ? null : b79Var.a, c79Var3.a.a)) {
                        rr5.Y(ml1Var.d, null, null, new kh1(b69Var, ml1Var.i, null, (byte) 2), 3);
                    }
                }
                ml1Var.e.b(c79Var3);
                l80.j0(rc4Var2, ml1Var.f, ml1Var.g);
            }
            rc4Var2.g.setValue(new d72(ml1Var.h.j0(ml1Var.j == 1 ? hk8.b(oo5Var2.b(0)) : 0)));
            return e85Var.c0(iIntValue, iIntValue2, q65.i0(new g76(ud.a, Integer.valueOf(Math.round(c79Var3.d))), new g76(ud.b, Integer.valueOf(Math.round(c79Var3.e)))), new nj1((byte) 6));
        } finally {
            ww6.v(z88VarC, z88VarG, h13VarE);
        }
    }
}

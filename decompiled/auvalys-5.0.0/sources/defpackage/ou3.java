package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ou3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ um Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ um i0;
    public final /* synthetic */ String j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ List l0;
    public final /* synthetic */ k76 m0;

    public /* synthetic */ ou3(um umVar, boolean z, f13 f13Var, um umVar2, String str, String str2, List list, k76 k76Var, byte b) {
        this.X = b;
        this.Y = umVar;
        this.Z = z;
        this.h0 = f13Var;
        this.i0 = umVar2;
        this.j0 = str;
        this.k0 = str2;
        this.l0 = list;
        this.m0 = k76Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v24 */
    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        do3 do3Var;
        lb0 lb0Var;
        vs vsVar;
        Object obj3;
        fk7 fk7Var;
        ?? r15;
        k76 k76Var;
        boolean z;
        boolean z2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ne1 ne1Var = t.M0;
                ne1 ne1Var2 = t.P0;
                ne1 ne1Var3 = t.N0;
                ne1 ne1Var4 = t.O0;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                lb0 lb0Var2 = t.v0;
                vs vsVar2 = rw.e;
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    return dj9Var;
                }
                ll5 ll5VarP = e32.P(b33Var, l68.c);
                b85 b85VarC = de0.c(t.j0, false);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarP);
                ff1.l.getClass();
                b33Var.e0();
                boolean z3 = b33Var.T;
                do3 do3Var2 = p74.W0;
                if (z3) {
                    b33Var.l(do3Var2);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, b85VarC);
                nl8.B(b33Var, ne1Var3, sb6VarM);
                fo0.t(iHashCode, b33Var, ne1Var2, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB);
                um umVar = this.Y;
                boolean zI = b33Var.i(umVar);
                Object objP = b33Var.P();
                Object obj4 = kf1.a;
                if (zI || objP == obj4) {
                    objP = new l60(umVar, (byte) 2);
                    b33Var.k0(objP);
                }
                f13 f13Var = (f13) objP;
                boolean z4 = this.Z;
                float f = z4 ? 0.48f : 0.3f;
                f13 f13Var2 = this.h0;
                cw3.a(f13Var, f, false, f13Var2, b33Var, 0, 4);
                Object objP2 = b33Var.P();
                if (objP2 == obj4) {
                    objP2 = fo0.i(0, b33Var);
                }
                b86 b86Var = (b86) objP2;
                float fD0 = ((r02) b33Var.k(jg1.i)).D0(96.0f);
                um umVar2 = this.i0;
                boolean zI2 = b33Var.i(umVar2) | b33Var.d(fD0);
                Object objP3 = b33Var.P();
                if (zI2 || objP3 == obj4) {
                    objP3 = new pu3(umVar2, b86Var, fD0);
                    b33Var.k0(objP3);
                }
                f13 f13Var3 = (f13) objP3;
                fk7 fk7VarB = hk7.b(13.0f);
                nb0 nb0Var = t.q0;
                pe0 pe0Var = pe0.a;
                f13 f13Var4 = f13Var2;
                il5 il5Var = il5.b;
                ll5 ll5VarJ0 = rr5.j0(rr5.h0(bi1.O(l68.f(l68.q(pe0Var.a(il5Var, nb0Var), 0.0f, 520.0f, 1), 1.0f), bi1.k), 8.0f, 0.0f, 2), 0.0f, 40.0f, 0.0f, 8.0f, 5);
                Object objP4 = b33Var.P();
                if (objP4 == obj4) {
                    objP4 = new yn1(b86Var, (byte) 1);
                    b33Var.k0(objP4);
                }
                ll5 ll5VarF0 = tt3.F0(ll5VarJ0, (h13) objP4);
                boolean zG = b33Var.g(f13Var3);
                Object objP5 = b33Var.P();
                if (zG || objP5 == obj4) {
                    objP5 = new m60(f13Var3, (byte) 4);
                    b33Var.k0(objP5);
                }
                ll5 ll5VarG = cw3.g(yd5.C(ll5VarF0, (h13) objP5));
                ka1 ka1VarA = ia1.a(vsVar2, lb0Var2, b33Var, 0);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarG);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var2);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, ka1VarA);
                nl8.B(b33Var, ne1Var3, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var2, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB2);
                lq7 lq7VarE = st3.E(b33Var);
                ll5 ll5VarH = cw3.h(cw3.f(rr5.B(l68.f(il5Var, 1.0f).c(new e84(1.0f, false)), fk7VarB), fk7VarB, 0L, 0L, f13Var3, null, b33Var, 22), fk7VarB, b33Var, 0);
                ka1 ka1VarA2 = ia1.a(vsVar2, lb0Var2, b33Var, 0);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
                b33Var.e0();
                if (b33Var.T) {
                    do3Var = do3Var2;
                    b33Var.l(do3Var);
                } else {
                    do3Var = do3Var2;
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, ka1VarA2);
                nl8.B(b33Var, ne1Var3, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var2, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB3);
                String str = this.k0;
                k76 k76Var2 = this.m0;
                if (str == null) {
                    b33Var.b0(-752356538);
                    b33Var.q(false);
                    obj3 = obj4;
                    lb0Var = lb0Var2;
                    vsVar = vsVar2;
                    fk7Var = fk7VarB;
                } else {
                    b33Var.b0(-753159934);
                    lb0Var = lb0Var2;
                    ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, 1.0f), 16.0f, 14.0f);
                    boolean zG2 = b33Var.g(str);
                    Object objP6 = b33Var.P();
                    if (zG2 || objP6 == obj4) {
                        objP6 = new k52(str, (byte) 10);
                        b33Var.k0(objP6);
                    }
                    ll5 ll5VarB4 = nw7.b(ll5VarG0, false, (h13) objP6);
                    vsVar = vsVar2;
                    obj3 = obj4;
                    ka1 ka1VarA3 = ia1.a(new ys(2.0f, true, new qi0((byte) 6)), t.w0, b33Var, 54);
                    int iHashCode4 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM4 = b33Var.m();
                    ll5 ll5VarB5 = bi1.B(b33Var, ll5VarB4);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, ka1VarA3);
                    nl8.B(b33Var, ne1Var3, sb6VarM4);
                    fo0.t(iHashCode4, b33Var, ne1Var2, b33Var);
                    nl8.B(b33Var, ne1Var, ll5VarB5);
                    if (str != null) {
                        b33Var.b0(-194826434);
                        fk7Var = fk7VarB;
                        z69.b(str, null, k76Var2.f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(i89.b)).c, 0L, hk8.h(13), null, null, null, null, hk8.h(0), null, 0, hk8.h(18), null, 0, 16646013), b33Var, 0, 0, 130042);
                        r15 = 0;
                    } else {
                        fk7Var = fk7VarB;
                        r15 = 0;
                        b33Var.b0(-194740905);
                    }
                    b33Var.q(r15);
                    b33Var.b0(-194601033);
                    b33Var.q(r15);
                    b33Var.q(true);
                    de0.a(n62.R(z4 ? -9199635401877225472L : 5565389497983565824L, l68.h(l68.f(il5Var, 1.0f), n62.I(b33Var))), b33Var, r15);
                    b33Var.q(r15);
                }
                List list = this.l0;
                Iterator it = list.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                    } else if (!tt3.o0(((h38) it.next()).b, Boolean.TRUE)) {
                        i++;
                    }
                }
                float fD02 = ((r02) b33Var.k(jg1.i)).D0(57.0f);
                Integer numValueOf = Integer.valueOf(i);
                boolean zE = b33Var.e(i) | b33Var.g(lq7VarE) | b33Var.d(fD02);
                Object objP7 = b33Var.P();
                Object obj5 = obj3;
                if (zE || objP7 == obj5) {
                    k76Var = k76Var2;
                    objP7 = new uu3(i, lq7VarE, fD02, null);
                    b33Var.k0(objP7);
                } else {
                    k76Var = k76Var2;
                }
                mj7.W(b33Var, (v13) objP7, numValueOf);
                ll5 ll5VarZ = d6.Z(st3.N(l68.f(il5Var, 1.0f), lq7VarE, false, 14));
                ka1 ka1VarA4 = ia1.a(vsVar, lb0Var, b33Var, 0);
                int iHashCode5 = Long.hashCode(b33Var.U);
                sb6 sb6VarM5 = b33Var.m();
                ll5 ll5VarB6 = bi1.B(b33Var, ll5VarZ);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, ka1VarA4);
                nl8.B(b33Var, ne1Var3, sb6VarM5);
                fo0.t(iHashCode5, b33Var, ne1Var2, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB6);
                b33Var.b0(-741213433);
                int i2 = 0;
                for (Object obj6 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        r55.l0();
                        throw null;
                    }
                    h38 h38Var = (h38) obj6;
                    if (i2 > 0) {
                        b33Var.b0(-485310012);
                        z2 = false;
                        de0.a(n62.R(z4 ? -9199635401877225472L : 5565389497983565824L, l68.h(l68.f(il5Var, 1.0f), n62.I(b33Var))), b33Var, 0);
                    } else {
                        z2 = false;
                        b33Var.b0(2135335694);
                    }
                    b33Var.q(z2);
                    f13 f13Var5 = f13Var4;
                    boolean zG3 = b33Var.g(h38Var) | b33Var.g(f13Var5);
                    Object objP8 = b33Var.P();
                    if (zG3 || objP8 == obj5) {
                        objP8 = new by1(h38Var, f13Var5, (byte) 24);
                        b33Var.k0(objP8);
                    }
                    n62.n(h38Var, (f13) objP8, b33Var, 0);
                    i2 = i3;
                    f13Var4 = f13Var5;
                }
                f13 f13Var6 = f13Var4;
                u06.w(b33Var, false, true, true);
                String str2 = this.j0;
                if (str2 != null) {
                    fo0.C(8.0f, -1413998311, b33Var, b33Var, il5Var);
                    long j = z4 ? -59624118982541312L : -4294967296L;
                    Object objP9 = b33Var.P();
                    if (objP9 == obj5) {
                        objP9 = fo0.h(b33Var);
                    }
                    aq5 aq5Var = (aq5) objP9;
                    fk7 fk7Var2 = fk7Var;
                    ll5 ll5VarY = eh9.Y(cw3.e(cw3.h(cw3.f(rr5.B(l68.h(l68.f(il5Var, 1.0f), 57.0f), fk7Var), fk7Var2, j, p81.c(j, 0.86f), f13Var3, null, b33Var, 16), fk7Var2, b33Var, 0), aq5Var, b33Var, 48), aq5Var, null, false, null, new zi7(0), f13Var6, 12);
                    b85 b85VarC2 = de0.c(t.n0, false);
                    int iHashCode6 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM6 = b33Var.m();
                    ll5 ll5VarB7 = bi1.B(b33Var, ll5VarY);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, b85VarC2);
                    nl8.B(b33Var, ne1Var3, sb6VarM6);
                    fo0.t(iHashCode6, b33Var, ne1Var2, b33Var);
                    nl8.B(b33Var, ne1Var, ll5VarB7);
                    z69.b(str2, null, k76Var.h, 0L, null, 0L, null, 0L, 0, false, 1, 0, y32.a0(true, b33Var), b33Var, 0, 24576, 114682);
                    z = true;
                    b33Var.q(true);
                    b33Var.q(false);
                } else {
                    z = true;
                    b33Var.b0(-1413084400);
                    b33Var.q(false);
                }
                b33Var.q(z);
                b33Var.q(z);
                return dj9Var;
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    cw3.b(0, b33Var2);
                    st3.d(cw3.a.a(cw3.j(b33Var2)), rw.Y(1612392430, new ou3(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, (byte) 0), b33Var2), b33Var2, 56);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
        }
    }
}

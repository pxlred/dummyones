package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wu implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ wu(List list, long j) {
        this.X = (byte) 2;
        this.Z = list;
        this.Y = j;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        il5 il5Var = il5.b;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                fk7 fk7Var = (fk7) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ll5 ll5VarX = oz.X(l68.f(il5Var, 1.0f), 1.0f, false);
                    long j = ((k76) b33Var.k(i89.a)).e;
                    bf3 bf3Var = oz.z;
                    de0.a(bi1.h(ll5VarX, j, bf3Var), b33Var, 0);
                    ll5 ll5VarF0 = rr5.f0(il5Var, 16.0f);
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
                    ff1.l.getClass();
                    b33Var.e0();
                    boolean z = b33Var.T;
                    do3 do3Var = p74.W0;
                    if (z) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var, ne1Var, ka1VarA);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var, ne1Var2, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var, ne1Var3, numValueOf);
                    nl8.y(b33Var);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var, ne1Var4, ll5VarB);
                    ll5 ll5VarB2 = rr5.B(l68.h(l68.f(il5Var, 0.7f), 36.0f), hk7.b(8.0f));
                    long j2 = this.Y;
                    de0.a(bi1.h(ll5VarB2, j2, bf3Var), b33Var, 0);
                    d6.j(b33Var, l68.h(il5Var, 16.0f));
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                    int iHashCode2 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM2 = b33Var.m();
                    ll5 ll5VarB3 = bi1.B(b33Var, il5Var);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var, el7VarA);
                    nl8.B(b33Var, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB3);
                    de0.a(bi1.h(rr5.B(l68.n(il5Var, 120.0f, 40.0f), fk7Var), j2, bf3Var), b33Var, 0);
                    d6.j(b33Var, new e84(1.0f, true));
                    de0.a(bi1.h(rr5.B(l68.n(il5Var, 100.0f, 40.0f), fk7Var), j2, bf3Var), b33Var, 0);
                    d6.j(b33Var, l68.o(il5Var, 16.0f));
                    de0.a(bi1.h(rr5.B(l68.m(il5Var, 48.0f), hk7.a), j2, bf3Var), b33Var, 0);
                    b33Var.q(true);
                    b33Var.q(true);
                    for (int i = 0; i < 6; i++) {
                        gf8.u(0, b33Var);
                    }
                    break;
                } else {
                    b33Var.V();
                    break;
                }
            case 1:
                final b17 b17Var = (b17) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).h(zBooleanValue) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(1 & iIntValue2, (iIntValue2 & 19) != 18)) {
                    long j3 = this.Y;
                    if (zBooleanValue) {
                        b33Var2.b0(-499763759);
                        dz6.a(l68.m(il5Var, 16.0f), j3, 2.5f, 0, 0.0f, b33Var2, 6, 56);
                        b33Var2.q(false);
                        break;
                    } else {
                        b33Var2.b0(-499540745);
                        boolean zG = b33Var2.g(b17Var);
                        Object objP = b33Var2.P();
                        if (zG || objP == kf1.a) {
                            objP = new es2() { // from class: q07
                                @Override // defpackage.es2
                                public final float a() {
                                    return ((Number) b17Var.a.e()).floatValue();
                                }
                            };
                            b33Var2.k0(objP);
                        }
                        k02.b((es2) objP, j3, b33Var2, 0);
                        b33Var2.q(false);
                        break;
                    }
                } else {
                    b33Var2.V();
                    break;
                }
                break;
            default:
                List list = (List) obj4;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ut2) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        s22.h(s38.f1((String) it.next()), this.Y, null, b33Var3, 0);
                    }
                    break;
                } else {
                    b33Var3.V();
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ wu(byte b, long j, Object obj) {
        this.X = b;
        this.Y = j;
        this.Z = obj;
    }
}

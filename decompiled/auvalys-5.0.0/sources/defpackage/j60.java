package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class j60 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ j60(long j, Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = j;
        this.Z = obj;
        this.h0 = obj2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.h0;
        final long j = this.Y;
        Object obj3 = this.Z;
        switch (b) {
            case 0:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                qp1 qp1VarA = ((sp1) obj3).a();
                z63Var.N0(ut8.a(0.0f, 0.0f));
                z63Var.q(qp1VarA.a);
                z63Var.i(qp1VarA.a);
                z63Var.s(Float.intBitsToFloat((int) (j >> 32)) + qp1VarA.b);
                z63Var.f(Float.intBitsToFloat((int) (4294967295L & j)) + qp1VarA.c);
                z63Var.m(((Number) ((um) obj2).e()).floatValue());
                return dj9Var;
            case 1:
                xc7 xc7Var = (xc7) obj3;
                t0 t0Var = (t0) obj2;
                long jLongValue = ((Long) obj).longValue();
                if (j > 0) {
                    float fA = v62.A(jLongValue / j, 0.0f, 1.0f);
                    if (fA - xc7Var.X >= 0.01f) {
                        xc7Var.X = fA;
                        t0Var.b(Float.valueOf(fA));
                    }
                }
                return dj9Var;
            case 2:
                final c21 c21Var = (c21) obj3;
                final k76 k76Var = (k76) obj2;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                lb4.d0(lb4Var, ((List) c21Var.k.getValue()).size(), null, new ce1(1430333169, true, new y13() { // from class: v11
                    @Override // defpackage.y13
                    public final Object j(Object obj4, Object obj5, Object obj6, Object obj7) {
                        int iIntValue = ((Integer) obj5).intValue();
                        lf1 lf1Var = (lf1) obj6;
                        int iIntValue2 = ((Integer) obj7).intValue();
                        ((o94) obj4).getClass();
                        if ((iIntValue2 & 48) == 0) {
                            iIntValue2 |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                        }
                        b33 b33Var = (b33) lf1Var;
                        if (b33Var.S(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                            g76 g76Var = (g76) ((List) c21Var.k.getValue()).get(iIntValue);
                            String str = (String) g76Var.X;
                            py0 py0Var = (py0) g76Var.Y;
                            fk7 fk7VarB = hk7.b(16.0f);
                            boolean z = ((ez4) b33Var.k(i89.c)).a;
                            il5 il5Var = il5.b;
                            k76 k76Var2 = k76Var;
                            ll5 ll5VarG0 = rr5.g0(w43.a(il5Var, fk7VarB, k76Var2, z, false), 10.0f, 8.0f);
                            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
                            int iHashCode = Long.hashCode(b33Var.U);
                            sb6 sb6VarM = b33Var.m();
                            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
                            ff1.l.getClass();
                            b33Var.e0();
                            if (b33Var.T) {
                                b33Var.l(p74.W0);
                            } else {
                                b33Var.n0();
                            }
                            nl8.B(b33Var, t.O0, ka1VarA);
                            nl8.B(b33Var, t.N0, sb6VarM);
                            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                            nl8.y(b33Var);
                            nl8.B(b33Var, t.M0, ll5VarB);
                            b89 b89Var = ((dh9) b33Var.k(i89.b)).c;
                            long j2 = j;
                            z69.b(str, null, j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, 0, 0, 131066);
                            dt1.g(py0Var, k76Var2.e, j2, l68.n(il5Var, 64.0f, 76.0f), b33Var, 3072);
                            b33Var.q(true);
                        } else {
                            b33Var.V();
                        }
                        return dj9.a;
                    }
                }), 6);
                return dj9Var;
            case 3:
                ((th6) obj3).q((long) (((Float) obj).floatValue() * j));
                ((zq5) obj2).setValue(null);
                e86 e86Var = w05.a;
                w05.g.setValue(-1L);
                return dj9Var;
            case 4:
                ((th6) obj3).q((long) ((Float.intBitsToFloat((int) (((dy5) obj).a >> 32)) / ((int) (((cu8) ((vn6) obj2)).C0 >> 32))) * j));
                return dj9Var;
            case 5:
                c39 c39Var = (c39) obj3;
                zc7 zc7Var = (zc7) obj2;
                sc6 sc6Var = (sc6) obj;
                long jNanoTime = System.nanoTime();
                c39Var.a.i((jNanoTime - j) / 1.0E9f);
                c39Var.b.i(sc6Var.a);
                if (jNanoTime - zc7Var.X > 250000000) {
                    c39Var.c.i(sc6Var.b);
                    zc7Var.X = jNanoTime;
                }
                return dj9Var;
            case 6:
                zq5 zq5Var = (zq5) obj2;
                zq5Var.setValue(Long.valueOf((long) (((Float) obj).floatValue() * j)));
                ((it6) obj3).j0(((Number) zq5Var.getValue()).longValue(), false);
                return dj9Var;
            default:
                List list = (List) obj2;
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0((String) obj3);
                try {
                    rm7VarZ0.g(1, j);
                    Iterator it = list.iterator();
                    int i = 2;
                    while (it.hasNext()) {
                        rm7VarZ0.C(i, (String) it.next());
                        i++;
                    }
                    rm7VarZ0.u0();
                    rm7VarZ0.close();
                    return dj9Var;
                } catch (Throwable th) {
                    rm7VarZ0.close();
                    throw th;
                }
        }
    }

    public /* synthetic */ j60(Object obj, long j, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = j;
        this.h0 = obj2;
    }

    public /* synthetic */ j60(Object obj, Object obj2, long j, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = j;
    }
}

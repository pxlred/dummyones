package defpackage;

import ai.onnxruntime.R;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ge implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ ge(Object obj, Object obj2, boolean z, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = z;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        ll5 ll5VarG0;
        byte b = this.X;
        zh0 zh0Var = kf1.a;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.h0;
        boolean z = this.Y;
        Object obj5 = this.Z;
        switch (b) {
            case 0:
                th6 th6Var = (th6) obj5;
                b86 b86Var = (b86) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((jo) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Object objP = b33Var.P();
                    if (objP == zh0Var) {
                        objP = new he(b86Var, (byte) 0);
                        b33Var.k0(objP);
                    }
                    r55.u(th6Var, z, (f13) objP, b33Var, 440);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                dl7 dl7Var = (dl7) obj5;
                oc9 oc9Var = (oc9) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    Set set = dl7Var.a;
                    String str = oc9Var.a;
                    gf8.z(set.contains(str), oc9Var.g, z && dl7Var.b.contains(str), dl7Var.d.contains(str), dl7Var.c.contains(str), b33Var2, 0, 32);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            case 2:
                th6 th6Var2 = (th6) obj5;
                ai6 ai6Var = (ai6) obj4;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((jo) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, 0);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    il5 il5Var = il5.b;
                    ll5 ll5VarB = bi1.B(b33Var3, il5Var);
                    ff1.l.getClass();
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(p74.W0);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, t.O0, ka1VarA);
                    nl8.B(b33Var3, t.N0, sb6VarM);
                    nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var3);
                    nl8.B(b33Var3, t.M0, ll5VarB);
                    tt3.i0(th6Var2, ai6Var, z, b33Var3, 8);
                    u06.x(il5Var, z ? 14.0f : 10.0f, b33Var3, true);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
            case 3:
                k76 k76Var = (k76) obj5;
                zq5 zq5Var = (zq5) obj4;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((jo) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(1 & iIntValue4, (iIntValue4 & 17) != 16)) {
                    Object objP2 = b33Var4.P();
                    if (objP2 == zh0Var) {
                        objP2 = n62.N((g76) zq5Var.getValue());
                        b33Var4.k0(objP2);
                    }
                    zq5 zq5Var2 = (zq5) objP2;
                    if (((g76) zq5Var.getValue()) != null) {
                        zq5Var2.setValue((g76) zq5Var.getValue());
                    }
                    g76 g76Var = (g76) zq5Var2.getValue();
                    if (g76Var == null) {
                        g76Var = new g76(5, Boolean.TRUE);
                    }
                    String strJ = un9.j(((Boolean) g76Var.Y).booleanValue() ? R.string.core_seek_back : R.string.core_seek_forward, new Object[]{Integer.valueOf(((Number) g76Var.X).intValue())}, b33Var4);
                    b89 b89VarA = b89.a(((dh9) b33Var4.k(i89.b)).c, 0L, hk8.h(16), ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209);
                    long j = k76Var.e;
                    il5 il5Var2 = il5.b;
                    if (z) {
                        b33Var4.b0(-698933569);
                        ll5VarG0 = rr5.g0(w43.c(il5Var2, hk7.b(16.0f), m43.Z, null, b33Var4, 390, 124), 12.0f, 8.0f);
                        b33Var4.q(false);
                    } else {
                        b33Var4.b0(-698929217);
                        b33Var4.q(false);
                        ll5VarG0 = rr5.g0(bi1.h(rr5.B(il5Var2, hk7.b(8.0f)), k76Var.c, oz.z), 12.0f, 8.0f);
                    }
                    z69.b(strJ, ll5VarG0, j, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var4, 0, 0, 131064);
                } else {
                    b33Var4.V();
                }
                return dj9Var;
            case 4:
                gg4 gg4Var = (gg4) obj5;
                wp7 wp7Var = (wp7) obj4;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    String strJ2 = un9.j(R.string.library_auto_n_episodes, new Object[]{Integer.valueOf(gg4Var.d)}, b33Var5);
                    String strI = un9.i(R.string.library_episodes_later, b33Var5);
                    if (gg4Var.d <= 0) {
                        strJ2 = rp8.x0(strJ2, " •");
                    }
                    String str2 = strJ2;
                    boolean zI = b33Var5.i(wp7Var) | b33Var5.h(z);
                    Object objP3 = b33Var5.P();
                    if (zI || objP3 == zh0Var) {
                        objP3 = new tq(wp7Var, z, (byte) 4);
                        b33Var5.k0(objP3);
                    }
                    oz.x(strI, str2, null, 10.0f, (f13) objP3, null, b33Var5, 3456, 32);
                } else {
                    b33Var5.V();
                }
                return dj9Var;
            default:
                t59 t59Var = (t59) obj5;
                e86 e86Var = t59Var.f;
                aq5 aq5Var = (aq5) obj4;
                ((Integer) obj3).getClass();
                b33 b33Var6 = (b33) ((lf1) obj2);
                b33Var6.b0(-2137546592);
                boolean z2 = ((q26) e86Var.getValue()) == q26.X || !(b33Var6.k(jg1.o) == y64.Y);
                boolean zG = b33Var6.g(t59Var);
                Object objP4 = b33Var6.P();
                Object obj6 = objP4;
                if (zG || objP4 == zh0Var) {
                    gs7 gs7Var = new gs7(t59Var, (byte) 21);
                    b33Var6.k0(gs7Var);
                    obj6 = gs7Var;
                }
                zq5 zq5VarT = n62.T((h13) obj6, b33Var6);
                Object objP5 = b33Var6.P();
                if (objP5 == zh0Var) {
                    rx1 rx1Var = new rx1(new xq7(zq5VarT, false ? 1 : 0));
                    b33Var6.k0(rx1Var);
                    objP5 = rx1Var;
                }
                wq7 wq7Var = (wq7) objP5;
                boolean zG2 = b33Var6.g(wq7Var) | b33Var6.g(t59Var);
                Object objP6 = b33Var6.P();
                Object obj7 = objP6;
                if (zG2 || objP6 == zh0Var) {
                    s59 s59Var = new s59(wq7Var, t59Var);
                    b33Var6.k0(s59Var);
                    obj7 = s59Var;
                }
                ll5 ll5VarH0 = r55.h0((s59) obj7, (q26) e86Var.getValue(), z && t59Var.b.h() != 0.0f, z2, aq5Var);
                b33Var6.q(false);
                return ll5VarH0;
        }
    }

    public /* synthetic */ ge(Object obj, boolean z, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = z;
        this.h0 = obj2;
    }
}

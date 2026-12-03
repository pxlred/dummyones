package defpackage;

import ai.onnxruntime.R;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class uh2 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ uh2(b17 b17Var, boolean z) {
        this.X = (byte) 3;
        this.Z = b17Var;
        this.Y = z;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        b33 b33Var;
        boolean z;
        byte b = this.X;
        il5 il5Var = il5.b;
        zh0 zh0Var = kf1.a;
        boolean z2 = this.Y;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                List list = (List) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    mi2.h(R.string.sound_eq_tone, 26.6f, 6.4f, b33Var2, 432);
                    b33Var2.b0(354247796);
                    Iterator it = ac9.h0.iterator();
                    while (it.hasNext()) {
                        ac9 ac9Var = (ac9) it.next();
                        double dU0 = s22.u0(list, ac9Var);
                        ll5 ll5VarH0 = rr5.h0(l68.h(l68.f(il5Var, 1.0f), 48.0f), 24.0f, 0.0f, i);
                        el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
                        int iHashCode = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM = b33Var2.m();
                        ll5 ll5VarB = bi1.B(b33Var2, ll5VarH0);
                        ff1.l.getClass();
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(p74.W0);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, t.O0, el7VarA);
                        nl8.B(b33Var2, t.N0, sb6VarM);
                        nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var2);
                        nl8.B(b33Var2, t.M0, ll5VarB);
                        String strI = un9.i(ac9Var.Y, b33Var2);
                        rb2 rb2Var = i89.b;
                        b89 b89Var = ((dh9) b33Var2.k(rb2Var)).i;
                        rb2 rb2Var2 = i89.a;
                        b33 b33Var3 = b33Var2;
                        z69.b(strI, l68.o(il5Var, 86.0f), ((k76) b33Var2.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89Var, b33Var3, 48, 24576, 114680);
                        float fA = v62.A((float) dU0, -12.0f, 12.0f);
                        x31 x31Var = new x31(-12.0f, 12.0f);
                        e84 e84Var = new e84(1.0f, true);
                        list = list;
                        Iterator it2 = it;
                        boolean zE = b33Var3.e(ac9Var.ordinal()) | b33Var3.i(list);
                        Object objP = b33Var3.P();
                        if (zE || objP == zh0Var) {
                            objP = new p70((Object) list, (Object) ac9Var, (byte) 27);
                            b33Var3.k0(objP);
                        }
                        rw.b(fA, (h13) objP, e84Var, x31Var, 0, false, null, 0L, 0L, 0L, b33Var3, 0, 4080);
                        double dL0 = k75.l0(dU0 * 10.0d) / 10.0d;
                        double d = dL0 % 1.0d;
                        double dAbs = Math.abs(dL0);
                        z69.b(un9.j(R.string.sound_eq_db, new Object[]{u06.m(dL0 > 0.0d ? "+" : dL0 < 0.0d ? "-" : "", d == 0.0d ? String.valueOf((int) dAbs) : mi2.j(dAbs))}, b33Var3), l68.o(il5Var, 82.5f), ((k76) b33Var3.k(rb2Var2)).f, 0L, null, 0L, new k39(6), 0L, 0, false, 1, 0, b89.a(((dh9) b33Var3.k(rb2Var)).e, 0L, hk8.h(13), null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213), b33Var3, 48, 24576, 113656);
                        b33Var2 = b33Var3;
                        b33Var2.q(true);
                        it = it2;
                        i = 2;
                        z = false;
                    }
                    b33Var2.q(z);
                    if (!z2) {
                        b33 b33Var4 = b33Var2;
                        b33Var4.b0(-1901364054);
                        b33Var4.q(false);
                        break;
                    } else {
                        b33Var2.b0(-1901907019);
                        boolean zG = b33Var2.g(list);
                        Object objP2 = b33Var2.P();
                        if (zG || objP2 == zh0Var) {
                            objP2 = Double.valueOf(s22.l(s22.o0(list)));
                            b33Var2.k0(objP2);
                        }
                        double dDoubleValue = ((Number) objP2).doubleValue();
                        if (dDoubleValue <= -0.5d) {
                            b33Var2.b0(-1901737449);
                            b33 b33Var5 = b33Var2;
                            z69.b(un9.j(R.string.sound_eq_preamp_note, new Object[]{mi2.j(-dDoubleValue)}, b33Var2), rr5.g0(il5Var, 24.0f, 8.0f), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var5, 48, 0, 131064);
                            b33Var = b33Var5;
                            z = false;
                            b33Var.q(false);
                        } else {
                            b33Var = b33Var2;
                            z = false;
                            b33Var.b0(-1901385878);
                            b33Var.q(false);
                        }
                        b33Var.q(z);
                        break;
                    }
                }
            case 1:
                zq5 zq5Var = (zq5) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var6 = (b33) lf1Var2;
                if (!b33Var6.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var6.V();
                    break;
                } else {
                    String strI2 = un9.i(R.string.you_local, b33Var6);
                    boolean z3 = !((Boolean) zq5Var.getValue()).booleanValue();
                    Object objP3 = b33Var6.P();
                    if (objP3 == zh0Var) {
                        objP3 = new yh2(zq5Var, (byte) 9);
                        b33Var6.k0(objP3);
                    }
                    gf8.B(strI2, z3, null, (f13) objP3, b33Var6, 3072);
                    if (z2) {
                        b33Var6.b0(474166336);
                        String strI3 = un9.i(R.string.you_remote, b33Var6);
                        boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                        Object objP4 = b33Var6.P();
                        if (objP4 == zh0Var) {
                            objP4 = new yh2(zq5Var, (byte) 10);
                            b33Var6.k0(objP4);
                        }
                        gf8.B(strI3, zBooleanValue, null, (f13) objP4, b33Var6, 3072);
                    } else {
                        b33Var6.b0(1814322761);
                    }
                    b33Var6.q(false);
                    break;
                }
            case 2:
                fk6 fk6Var = (fk6) obj4;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var7 = (b33) lf1Var3;
                if (!b33Var7.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var7.V();
                    break;
                } else {
                    hl3 hl3Var = tq1.e;
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(hl3Var, "close");
                    String strI4 = un9.i(R.string.share_pl_stop, b33Var7);
                    boolean z4 = !z2;
                    boolean zI = b33Var7.i(fk6Var);
                    Object objP5 = b33Var7.P();
                    if (zI || objP5 == zh0Var) {
                        objP5 = new vy5(fk6Var, (byte) 7);
                        b33Var7.k0(objP5);
                    }
                    kz7.p(hl3VarF, strI4, null, z4, 0L, null, null, true, (f13) objP5, b33Var7, 100663296, 244);
                    break;
                }
            default:
                b17 b17Var = (b17) obj4;
                oe0 oe0Var = (oe0) obj;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((b33) lf1Var4).g(oe0Var) ? 4 : 2;
                }
                b33 b33Var8 = (b33) lf1Var4;
                if (!b33Var8.S(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    b33Var8.V();
                    break;
                } else {
                    s07.a.a(b17Var, this.Y, oe0Var.a(il5Var, t.k0), 0L, 0L, 0.0f, b33Var8, 1572864);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ uh2(boolean z, Object obj, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = obj;
    }
}

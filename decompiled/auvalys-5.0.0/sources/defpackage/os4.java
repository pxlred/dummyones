package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class os4 implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ im1 h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ pj8 n0;

    public /* synthetic */ os4(boolean z, im1 im1Var, Context context, js4 js4Var, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4, zq5 zq5Var5) {
        this.Y = z;
        this.h0 = im1Var;
        this.Z = context;
        this.i0 = js4Var;
        this.j0 = zq5Var;
        this.k0 = zq5Var2;
        this.l0 = zq5Var3;
        this.m0 = zq5Var4;
        this.n0 = zq5Var5;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        hl3 hl3Var;
        String str;
        Object qv4Var;
        Context context;
        im1 im1Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        pj8 pj8Var = this.n0;
        Object obj4 = this.m0;
        Object obj5 = this.l0;
        Object obj6 = this.k0;
        Object obj7 = this.j0;
        Object obj8 = this.i0;
        boolean z = false;
        switch (b) {
            case 0:
                final js4 js4Var = (js4) obj8;
                zq5 zq5Var = (zq5) obj7;
                zq5 zq5Var2 = (zq5) obj6;
                zq5 zq5Var3 = (zq5) obj5;
                zq5 zq5Var4 = (zq5) obj4;
                zq5 zq5Var5 = (zq5) pj8Var;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    if (this.Y) {
                        b33Var.b0(254924086);
                        String strI = un9.i(R.string.live_host_menu_name, b33Var);
                        Object objP = b33Var.P();
                        Object obj9 = objP;
                        if (objP == zh0Var) {
                            q71 q71Var = new q71(zq5Var, zq5Var2, (byte) 8);
                            b33Var.k0(q71Var);
                            obj9 = q71Var;
                        }
                        qv3.a(strI, (f13) obj9, l80.K(null, "edit"), null, null, false, false, false, 0L, null, null, null, b33Var, 48, 0, 4088);
                        String strI2 = un9.i(R.string.live_host_menu_public, b33Var);
                        final im1 im1Var2 = this.h0;
                        boolean zI = b33Var.i(im1Var2);
                        final Context context2 = this.Z;
                        boolean zI2 = zI | b33Var.i(context2) | b33Var.i(js4Var);
                        Object objP2 = b33Var.P();
                        Object obj10 = objP2;
                        if (zI2 || objP2 == zh0Var) {
                            final boolean z2 = z ? 1 : 0;
                            f13 f13Var = new f13() { // from class: rs4
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b2 = z2;
                                    dj9 dj9Var2 = dj9.a;
                                    js4 js4Var2 = js4Var;
                                    Context context3 = context2;
                                    im1 im1Var3 = im1Var2;
                                    switch (b2) {
                                        case 0:
                                            rr5.Y(im1Var3, null, null, new us4(context3, js4Var2, null, (byte) 0), 3);
                                            break;
                                        case 1:
                                            rr5.Y(im1Var3, null, null, new us4(context3, js4Var2, null, (byte) 1), 3);
                                            break;
                                        default:
                                            rr5.Y(im1Var3, null, null, new us4(context3, js4Var2, null, (byte) 2), 3);
                                            break;
                                    }
                                    return dj9Var2;
                                }
                            };
                            b33Var.k0(f13Var);
                            obj10 = f13Var;
                        }
                        qv3.a(strI2, (f13) obj10, null, null, Boolean.valueOf(js4Var.e), false, false, false, 0L, null, null, null, b33Var, 196608, 0, 4044);
                        String strI3 = un9.i(R.string.live_host_menu_control, b33Var);
                        boolean zI3 = b33Var.i(im1Var2) | b33Var.i(context2) | b33Var.i(js4Var);
                        Object objP3 = b33Var.P();
                        Object obj11 = objP3;
                        if (zI3 || objP3 == zh0Var) {
                            final byte b2 = 1;
                            f13 f13Var2 = new f13() { // from class: rs4
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b22 = b2;
                                    dj9 dj9Var2 = dj9.a;
                                    js4 js4Var2 = js4Var;
                                    Context context3 = context2;
                                    im1 im1Var3 = im1Var2;
                                    switch (b22) {
                                        case 0:
                                            rr5.Y(im1Var3, null, null, new us4(context3, js4Var2, null, (byte) 0), 3);
                                            break;
                                        case 1:
                                            rr5.Y(im1Var3, null, null, new us4(context3, js4Var2, null, (byte) 1), 3);
                                            break;
                                        default:
                                            rr5.Y(im1Var3, null, null, new us4(context3, js4Var2, null, (byte) 2), 3);
                                            break;
                                    }
                                    return dj9Var2;
                                }
                            };
                            b33Var.k0(f13Var2);
                            obj11 = f13Var2;
                        }
                        qv3.a(strI3, (f13) obj11, null, null, Boolean.valueOf(js4Var.a()), false, false, false, 0L, null, null, null, b33Var, 196608, 0, 4044);
                        String strI4 = un9.i(R.string.live_host_menu_suggest, b33Var);
                        boolean zI4 = b33Var.i(im1Var2) | b33Var.i(context2) | b33Var.i(js4Var);
                        Object objP4 = b33Var.P();
                        Object obj12 = objP4;
                        if (zI4 || objP4 == zh0Var) {
                            final byte b3 = 2;
                            f13 f13Var3 = new f13() { // from class: rs4
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b22 = b3;
                                    dj9 dj9Var2 = dj9.a;
                                    js4 js4Var2 = js4Var;
                                    Context context3 = context2;
                                    im1 im1Var3 = im1Var2;
                                    switch (b22) {
                                        case 0:
                                            rr5.Y(im1Var3, null, null, new us4(context3, js4Var2, null, (byte) 0), 3);
                                            break;
                                        case 1:
                                            rr5.Y(im1Var3, null, null, new us4(context3, js4Var2, null, (byte) 1), 3);
                                            break;
                                        default:
                                            rr5.Y(im1Var3, null, null, new us4(context3, js4Var2, null, (byte) 2), 3);
                                            break;
                                    }
                                    return dj9Var2;
                                }
                            };
                            b33Var.k0(f13Var3);
                            obj12 = f13Var3;
                        }
                        qv3.a(strI4, (f13) obj12, null, null, Boolean.valueOf(js4Var.g), false, false, false, 0L, null, null, null, b33Var, 196608, 0, 4044);
                        qv3.g(0, b33Var);
                        String strI5 = un9.i(R.string.live_host_menu_kick, b33Var);
                        Object objP5 = b33Var.P();
                        Object obj13 = objP5;
                        if (objP5 == zh0Var) {
                            q71 q71Var2 = new q71(zq5Var, zq5Var3, (byte) 9);
                            b33Var.k0(q71Var2);
                            obj13 = q71Var2;
                        }
                        qv3.a(strI5, (f13) obj13, l80.K(null, "user"), null, null, false, false, js4Var.i.size() > 1, 0L, null, null, null, b33Var, 48, 0, 3960);
                        String strI6 = un9.i(R.string.live_host_menu_code, b33Var);
                        boolean zI5 = b33Var.i(im1Var2) | b33Var.i(context2);
                        Object objP6 = b33Var.P();
                        Object obj14 = objP6;
                        if (zI5 || objP6 == zh0Var) {
                            v6 v6Var = new v6(im1Var2, zq5Var, context2);
                            b33Var.k0(v6Var);
                            obj14 = v6Var;
                        }
                        qv3.a(strI6, (f13) obj14, l80.K(null, "qr"), null, null, false, false, false, 0L, null, null, null, b33Var, 0, 0, 4088);
                        String strI7 = un9.i(R.string.live_host_menu_end, b33Var);
                        Object objP7 = b33Var.P();
                        Object obj15 = objP7;
                        if (objP7 == zh0Var) {
                            q71 q71Var3 = new q71(zq5Var, zq5Var4, (byte) 10);
                            b33Var.k0(q71Var3);
                            obj15 = q71Var3;
                        }
                        qv3.a(strI7, (f13) obj15, l80.K(tq1.e, "close"), null, null, false, true, false, 0L, null, null, null, b33Var, 1572912, 0, 4024);
                        qv3.g(0, b33Var);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(256600070);
                        b33Var.q(false);
                    }
                    String strI8 = un9.i(R.string.live_leave, b33Var);
                    Object objP8 = b33Var.P();
                    Object obj16 = objP8;
                    if (objP8 == zh0Var) {
                        q71 q71Var4 = new q71(zq5Var, zq5Var5, (byte) 11);
                        b33Var.k0(q71Var4);
                        obj16 = q71Var4;
                    }
                    f13 f13Var4 = (f13) obj16;
                    e86 e86Var = di3.a;
                    qv3.a(strI8, f13Var4, wl1.f(null, "logout"), null, null, false, true, false, 0L, null, null, null, b33Var, 1572912, 0, 4024);
                    break;
                }
            default:
                th6 th6Var = (th6) obj8;
                List list = (List) obj7;
                List list2 = (List) obj6;
                String str2 = (String) obj5;
                bq bqVar = (bq) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    ll5 ll5VarJ0 = rr5.j0(l68.f(il5.b, 1.0f), 20.0f, 16.0f, 20.0f, 0.0f, 8);
                    el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.t0, b33Var2, 54);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5VarJ0);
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
                    boolean z3 = this.Y;
                    String strI9 = un9.i((z3 && th6Var.e()) ? R.string.library_pause : R.string.library_play, b33Var2);
                    e84 e84Var = new e84(1.0f, true);
                    if (z3 && th6Var.e()) {
                        hl3Var = tq1.h;
                        e86 e86Var2 = di3.a;
                        str = "pause";
                    } else {
                        hl3Var = tq1.g;
                        e86 e86Var3 = di3.a;
                        str = "play";
                    }
                    hl3 hl3VarF = wl1.f(hl3Var, str);
                    boolean z4 = !list.isEmpty();
                    boolean zH = b33Var2.h(z3) | b33Var2.i(th6Var);
                    Context context3 = this.Z;
                    boolean zI6 = zH | b33Var2.i(context3);
                    im1 im1Var3 = this.h0;
                    boolean zI7 = zI6 | b33Var2.i(im1Var3) | b33Var2.i(list2) | b33Var2.g(str2);
                    Object objP9 = b33Var2.P();
                    if (zI7 || objP9 == zh0Var) {
                        qv4Var = new qv4(z3, th6Var, context3, im1Var3, list2, str2, (byte) 2);
                        context = context3;
                        im1Var = im1Var3;
                        b33Var2.k0(qv4Var);
                    } else {
                        qv4Var = objP9;
                        context = context3;
                        im1Var = im1Var3;
                    }
                    gf8.l(strI9, e84Var, hl3VarF, false, z4, 0.0f, 24.0f, (f13) qv4Var, b33Var2, 1572864, 40);
                    hl3 hl3VarF2 = wl1.f(tq1.k, "shuffle");
                    String strI10 = un9.i(R.string.library_shuffle, b33Var2);
                    boolean z5 = !list.isEmpty();
                    boolean zI8 = b33Var2.i(context) | b33Var2.i(im1Var) | b33Var2.i(th6Var) | b33Var2.i(list2) | b33Var2.g(str2);
                    Object objP10 = b33Var2.P();
                    if (zI8 || objP10 == zh0Var) {
                        rv4 rv4Var = new rv4(context, im1Var, th6Var, list2, str2, (byte) 2);
                        b33Var2.k0(rv4Var);
                        objP10 = rv4Var;
                    }
                    gf8.j(hl3VarF2, strI10, null, 0.0f, 24.0f, z5, (f13) objP10, b33Var2, 24576, 76);
                    hl3 hl3Var2 = cd4.q;
                    String strI11 = un9.i(R.string.local_scan_again, b33Var2);
                    boolean z6 = !(((ip7) pj8Var.getValue()) instanceof hp7);
                    boolean zI9 = b33Var2.i(context) | b33Var2.i(bqVar);
                    Object objP11 = b33Var2.P();
                    Object obj17 = objP11;
                    if (zI9 || objP11 == zh0Var) {
                        b20 b20Var = new b20(context, bqVar, (byte) 4);
                        b33Var2.k0(b20Var);
                        obj17 = b20Var;
                    }
                    gf8.j(hl3Var2, strI11, null, 0.0f, 24.0f, z6, (f13) obj17, b33Var2, 24576, 76);
                    b33Var2.q(true);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ os4(boolean z, th6 th6Var, List list, Context context, im1 im1Var, List list2, String str, bq bqVar, pj8 pj8Var) {
        this.Y = z;
        this.i0 = th6Var;
        this.j0 = list;
        this.Z = context;
        this.h0 = im1Var;
        this.k0 = list2;
        this.l0 = str;
        this.m0 = bqVar;
        this.n0 = pj8Var;
    }
}

package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dp1 implements x13 {
    public final /* synthetic */ byte X = 4;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ pj8 i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;

    public /* synthetic */ dp1(lo1 lo1Var, f13 f13Var, lq7 lq7Var, f13 f13Var2, f13 f13Var3, boolean z, mp1 mp1Var, f13 f13Var4, boolean z2, String str, zq5 zq5Var) {
        this.j0 = lo1Var;
        this.h0 = f13Var;
        this.n0 = lq7Var;
        this.k0 = f13Var2;
        this.l0 = f13Var3;
        this.Y = z;
        this.o0 = mp1Var;
        this.m0 = f13Var4;
        this.Z = z2;
        this.p0 = str;
        this.i0 = zq5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x036c  */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v23 */
    @Override // defpackage.x13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Object obj, Object obj2, Object obj3) {
        boolean z;
        ?? r11;
        final f13 f13Var;
        boolean z2;
        boolean z3;
        String strH;
        int i;
        int i2;
        il5 il5Var;
        long j;
        Object objP;
        boolean zI;
        Object objP2;
        f13 f13Var2;
        wp7 wp7Var;
        byte b = this.X;
        boolean z4 = this.Z;
        boolean z5 = this.Y;
        Object obj4 = kf1.a;
        pj8 pj8Var = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj5 = this.o0;
        Object obj6 = this.p0;
        Object obj7 = this.n0;
        Object obj8 = this.k0;
        Object obj9 = this.m0;
        Object obj10 = this.l0;
        Object obj11 = this.j0;
        switch (b) {
            case 0:
                lo1 lo1Var = (lo1) obj11;
                lq7 lq7Var = (lq7) obj7;
                f13 f13Var3 = (f13) obj8;
                f13 f13Var4 = (f13) obj10;
                mp1 mp1Var = (mp1) obj5;
                f13 f13Var5 = (f13) obj9;
                String str = (String) obj6;
                zq5 zq5Var = (zq5) pj8Var;
                qe0 qe0Var = (qe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                qe0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(qe0Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    boolean z6 = ((int) qe0Var.d()) >= 480 && ((int) qe0Var.c()) < 520;
                    ll5 ll5VarO = bi1.O(bi1.O(l68.c, bi1.k), bi1.l);
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarO);
                    ff1.l.getClass();
                    b33Var.e0();
                    boolean z7 = b33Var.T;
                    do3 do3Var = p74.W0;
                    if (z7) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var, ne1Var, ka1VarA);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var, ne1Var2, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    boolean z8 = z6;
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var, ne1Var3, numValueOf);
                    nl8.y(b33Var);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var, ne1Var4, ll5VarB);
                    sg0.h(lo1Var, this.h0, b33Var, 0);
                    ll5 ll5VarF = l68.f(new e84(1.0f, true), 1.0f);
                    b85 b85VarC = de0.c(t.k0, false);
                    int iHashCode2 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM2 = b33Var.m();
                    ll5 ll5VarB2 = bi1.B(b33Var, ll5VarF);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var, b85VarC);
                    nl8.B(b33Var, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB2);
                    il5 il5Var2 = il5.b;
                    ll5 ll5VarG0 = rr5.g0(st3.N(l68.f(l68.q(l68.c(il5Var2, 1.0f), 0.0f, 520.0f, 1), 1.0f), lq7Var, false, 14), 24.0f, 8.0f);
                    ka1 ka1VarA2 = ia1.a(rw.g, t.w0, b33Var, 54);
                    int iHashCode3 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM3 = b33Var.m();
                    ll5 ll5VarB3 = bi1.B(b33Var, ll5VarG0);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var, ka1VarA2);
                    nl8.B(b33Var, ne1Var2, sb6VarM3);
                    fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB3);
                    sg0.j(0, b33Var, z5);
                    String strK = wl1.k(20.0f, R.string.look_crash_title, b33Var, b33Var, il5Var2);
                    b89 b89Var = new b89(0L, hk8.h(24), ax2.l0, null, 0L, null, 0, hk8.h(30), null, 16646137);
                    long j2 = lo1Var.b;
                    Object objP3 = b33Var.P();
                    if (objP3 == obj4) {
                        objP3 = new nj1((byte) 19);
                        b33Var.k0(objP3);
                    }
                    z69.b(strK, nw7.b(il5Var2, false, (h13) objP3), j2, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, b89Var, b33Var, 0, 0, 130040);
                    z69.b(wl1.k(8.0f, R.string.look_crash_text, b33Var, b33Var, il5Var2), null, lo1Var.c, 0L, null, 0L, new k39(3), 0L, 2, false, 3, 0, new b89(0L, hk8.h(16), null, null, 0L, null, 0, hk8.h(22), null, 16646141), b33Var, 0, 12607872, 109562);
                    d6.j(b33Var, l68.h(il5Var2, 12.0f));
                    sg0.l(mp1Var, lo1Var, f13Var5, b33Var, 0);
                    if (!z4 || mp1Var == mp1.X) {
                        b33Var.b0(-2099532764);
                        b33Var.q(false);
                    } else {
                        fo0.C(4.0f, -2099882568, b33Var, b33Var, il5Var2);
                        z69.b(un9.i(R.string.crash_status_auto, b33Var), null, lo1Var.c, 0L, null, 0L, null, 0L, 0, false, 0, 0, new b89(0L, hk8.h(12), null, null, 0L, null, 3, hk8.h(16), null, 16613373), b33Var, 0, 0, 131066);
                        b33Var.q(false);
                    }
                    d6.j(b33Var, l68.h(il5Var2, 16.0f));
                    boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                    boolean zG = b33Var.g(zq5Var);
                    Object objP4 = b33Var.P();
                    if (zG || objP4 == obj4) {
                        objP4 = new za0(zq5Var, (byte) 25);
                        b33Var.k0(objP4);
                    }
                    sg0.i(str, zBooleanValue, (f13) objP4, lo1Var, b33Var, 0);
                    b33Var.q(true);
                    b33Var.q(true);
                    sg0.f(lo1Var, z8, lq7Var.d(), f13Var3, f13Var4, b33Var, 0);
                    b33Var.q(true);
                    break;
                }
                break;
            case 1:
                final yp4 yp4Var = (yp4) obj11;
                vl4 vl4Var = yp4Var.c;
                final Context context = (Context) obj8;
                final im1 im1Var = (im1) obj10;
                h13 h13Var = (h13) obj9;
                final qf1 qf1Var = (qf1) obj7;
                zq5 zq5Var2 = (zq5) pj8Var;
                final zq5 zq5Var3 = (zq5) obj5;
                final zq5 zq5Var4 = (zq5) obj6;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    String strI = un9.i(R.string.live_msg_reply, b33Var2);
                    boolean zI2 = b33Var2.i(yp4Var);
                    Object objP5 = b33Var2.P();
                    final f13 f13Var6 = this.h0;
                    if (zI2 || objP5 == obj4) {
                        final byte b2 = 0;
                        objP5 = new f13() { // from class: am4
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b3 = b2;
                                dj9 dj9Var2 = dj9.a;
                                yp4 yp4Var2 = yp4Var;
                                qf1 qf1Var2 = qf1Var;
                                f13 f13Var7 = f13Var6;
                                switch (b3) {
                                    case 0:
                                        f13Var7.a();
                                        b86 b86Var = qf1Var2.e;
                                        if (((yp4) qf1Var2.c.getValue()) != null) {
                                            qf1Var2.a(false);
                                        }
                                        qf1Var2.b.setValue(yp4Var2);
                                        b86Var.i(b86Var.h() + 1);
                                        break;
                                    default:
                                        f13Var7.a();
                                        qf1Var2.getClass();
                                        b86 b86Var2 = qf1Var2.e;
                                        e86 e86Var = qf1Var2.a;
                                        e86 e86Var2 = qf1Var2.c;
                                        if (((yp4) e86Var2.getValue()) == null) {
                                            qf1Var2.h = (h69) e86Var.getValue();
                                        }
                                        qf1Var2.b.setValue(null);
                                        e86Var2.setValue(yp4Var2);
                                        String str2 = yp4Var2.d;
                                        int length = str2.length();
                                        e86Var.setValue(new h69(or8.a(length, length), 4, str2));
                                        b86Var2.i(b86Var2.h() + 1);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var2.k0(objP5);
                    }
                    qv3.a(strI, (f13) objP5, (hl3) ex0.c.getValue(), null, null, false, false, false, 0L, null, null, null, b33Var2, 0, 0, 4088);
                    String strI2 = un9.i(R.string.live_msg_copy, b33Var2);
                    boolean zI3 = b33Var2.i(context) | b33Var2.i(yp4Var);
                    Object objP6 = b33Var2.P();
                    if (zI3 || objP6 == obj4) {
                        objP6 = new wz3(f13Var6, context, yp4Var, (byte) 8);
                        b33Var2.k0(objP6);
                    }
                    qv3.a(strI2, (f13) objP6, l80.K(null, "copy"), null, null, false, false, false, 0L, null, null, null, b33Var2, 0, 0, 4088);
                    if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                        b33Var2.b0(-888523974);
                        String strI3 = un9.i(R.string.live_chat_edit, b33Var2);
                        boolean zI4 = b33Var2.i(yp4Var);
                        Object objP7 = b33Var2.P();
                        if (zI4 || objP7 == obj4) {
                            final byte b3 = 1;
                            objP7 = new f13() { // from class: am4
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b32 = b3;
                                    dj9 dj9Var2 = dj9.a;
                                    yp4 yp4Var2 = yp4Var;
                                    qf1 qf1Var2 = qf1Var;
                                    f13 f13Var7 = f13Var6;
                                    switch (b32) {
                                        case 0:
                                            f13Var7.a();
                                            b86 b86Var = qf1Var2.e;
                                            if (((yp4) qf1Var2.c.getValue()) != null) {
                                                qf1Var2.a(false);
                                            }
                                            qf1Var2.b.setValue(yp4Var2);
                                            b86Var.i(b86Var.h() + 1);
                                            break;
                                        default:
                                            f13Var7.a();
                                            qf1Var2.getClass();
                                            b86 b86Var2 = qf1Var2.e;
                                            e86 e86Var = qf1Var2.a;
                                            e86 e86Var2 = qf1Var2.c;
                                            if (((yp4) e86Var2.getValue()) == null) {
                                                qf1Var2.h = (h69) e86Var.getValue();
                                            }
                                            qf1Var2.b.setValue(null);
                                            e86Var2.setValue(yp4Var2);
                                            String str2 = yp4Var2.d;
                                            int length = str2.length();
                                            e86Var.setValue(new h69(or8.a(length, length), 4, str2));
                                            b86Var2.i(b86Var2.h() + 1);
                                            break;
                                    }
                                    return dj9Var2;
                                }
                            };
                            b33Var2.k0(objP7);
                        }
                        qv3.a(strI3, (f13) objP7, l80.K(null, "edit"), null, null, false, false, false, 0L, null, null, null, b33Var2, 0, 0, 4088);
                        z = false;
                    } else {
                        z = false;
                        b33Var2.b0(-1774335628);
                    }
                    b33Var2.q(z);
                    if (z5) {
                        r11 = 0;
                        b33Var2.b0(-1773988428);
                        b33Var2.q(false);
                    } else {
                        b33Var2.b0(-1774301714);
                        String strI4 = un9.i(R.string.live_msg_report, b33Var2);
                        boolean zI5 = b33Var2.i(yp4Var);
                        Object objP8 = b33Var2.P();
                        if (zI5 || objP8 == obj4) {
                            final byte b4 = 0;
                            objP8 = new f13() { // from class: cm4
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b5 = b4;
                                    dj9 dj9Var2 = dj9.a;
                                    zq5 zq5Var5 = zq5Var3;
                                    yp4 yp4Var2 = yp4Var;
                                    f13 f13Var7 = f13Var6;
                                    switch (b5) {
                                        case 0:
                                            f13Var7.a();
                                            zq5Var5.setValue(yp4Var2);
                                            break;
                                        default:
                                            f13Var7.a();
                                            zq5Var5.setValue(yp4Var2);
                                            break;
                                    }
                                    return dj9Var2;
                                }
                            };
                            b33Var2.k0(objP8);
                        }
                        qv3.a(strI4, (f13) objP8, l80.K(null, "warning"), null, null, false, false, false, 0L, null, null, null, b33Var2, 0, 0, 4088);
                        String str2 = vl4Var.b;
                        if (str2 == null) {
                            str2 = vl4Var.c;
                        }
                        String strJ = un9.j(R.string.live_msg_block, new Object[]{str2}, b33Var2);
                        boolean zI6 = b33Var2.i(yp4Var);
                        Object objP9 = b33Var2.P();
                        if (zI6 || objP9 == obj4) {
                            final byte b5 = 1;
                            objP9 = new f13() { // from class: cm4
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b52 = b5;
                                    dj9 dj9Var2 = dj9.a;
                                    zq5 zq5Var5 = zq5Var4;
                                    yp4 yp4Var2 = yp4Var;
                                    f13 f13Var7 = f13Var6;
                                    switch (b52) {
                                        case 0:
                                            f13Var7.a();
                                            zq5Var5.setValue(yp4Var2);
                                            break;
                                        default:
                                            f13Var7.a();
                                            zq5Var5.setValue(yp4Var2);
                                            break;
                                    }
                                    return dj9Var2;
                                }
                            };
                            b33Var2.k0(objP9);
                        }
                        qv3.a(strJ, (f13) objP9, l80.K(null, "eye_off"), null, null, false, true, false, 0L, null, null, null, b33Var2, 1572864, 0, 4024);
                        r11 = 0;
                        b33Var2.q(false);
                    }
                    if (!z4) {
                        b33Var2.b0(-1772789100);
                        b33Var2.q(r11);
                        break;
                    } else {
                        b33Var2.b0(-1773927885);
                        qv3.g(r11, b33Var2);
                        String strI5 = un9.i(R.string.live_msg_delete, b33Var2);
                        boolean zI7 = b33Var2.i(context) | b33Var2.i(im1Var) | b33Var2.i(yp4Var) | b33Var2.g(h13Var);
                        Object objP10 = b33Var2.P();
                        if (zI7 || objP10 == obj4) {
                            f13Var = f13Var6;
                            qh qhVar = new qh(f13Var, (Object) context, (Object) im1Var, (Object) yp4Var, (Object) h13Var, (byte) 14);
                            b33Var2.k0(qhVar);
                            objP10 = qhVar;
                        } else {
                            f13Var = f13Var6;
                        }
                        qv3.a(strI5, (f13) objP10, l80.K(null, "trash"), null, null, false, true, false, 0L, null, null, null, b33Var2, 1572864, 0, 4024);
                        if (z5 || tt3.o0(vl4Var.d, "admin")) {
                            z2 = false;
                            b33Var2.b0(-1772802988);
                            b33Var2.q(false);
                        } else {
                            b33Var2.b0(-1773572749);
                            String strI6 = un9.i(R.string.live_msg_mute, b33Var2);
                            boolean zI8 = b33Var2.i(context) | b33Var2.i(im1Var) | b33Var2.i(yp4Var);
                            Object objP11 = b33Var2.P();
                            if (zI8 || objP11 == obj4) {
                                final byte b6 = 0;
                                f13 f13Var7 = new f13() { // from class: dm4
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b7 = b6;
                                        dj9 dj9Var2 = dj9.a;
                                        yp4 yp4Var2 = yp4Var;
                                        im1 im1Var2 = im1Var;
                                        Context context2 = context;
                                        f13 f13Var8 = f13Var;
                                        switch (b7) {
                                            case 0:
                                                f13Var8.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 1));
                                                break;
                                            case 1:
                                                f13Var8.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 2));
                                                break;
                                            case 2:
                                                f13Var8.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 3));
                                                break;
                                            default:
                                                f13Var8.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 0));
                                                break;
                                        }
                                        return dj9Var2;
                                    }
                                };
                                b33Var2.k0(f13Var7);
                                objP11 = f13Var7;
                            }
                            qv3.a(strI6, (f13) objP11, l80.K(null, "volume_off"), null, null, false, false, false, 0L, null, null, null, b33Var2, 0, 0, 4088);
                            String strI7 = un9.i(R.string.live_msg_ban_hour, b33Var2);
                            boolean zI9 = b33Var2.i(context) | b33Var2.i(im1Var) | b33Var2.i(yp4Var);
                            Object objP12 = b33Var2.P();
                            if (zI9 || objP12 == obj4) {
                                final byte b7 = 1;
                                f13 f13Var8 = new f13() { // from class: dm4
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b72 = b7;
                                        dj9 dj9Var2 = dj9.a;
                                        yp4 yp4Var2 = yp4Var;
                                        im1 im1Var2 = im1Var;
                                        Context context2 = context;
                                        f13 f13Var82 = f13Var;
                                        switch (b72) {
                                            case 0:
                                                f13Var82.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 1));
                                                break;
                                            case 1:
                                                f13Var82.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 2));
                                                break;
                                            case 2:
                                                f13Var82.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 3));
                                                break;
                                            default:
                                                f13Var82.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 0));
                                                break;
                                        }
                                        return dj9Var2;
                                    }
                                };
                                b33Var2.k0(f13Var8);
                                objP12 = f13Var8;
                            }
                            qv3.a(strI7, (f13) objP12, l80.P(), null, null, false, true, false, 0L, null, null, null, b33Var2, 1572864, 0, 4024);
                            String strI8 = un9.i(R.string.live_msg_ban_day, b33Var2);
                            boolean zI10 = b33Var2.i(context) | b33Var2.i(im1Var) | b33Var2.i(yp4Var);
                            Object objP13 = b33Var2.P();
                            if (zI10 || objP13 == obj4) {
                                final byte b8 = 2;
                                f13 f13Var9 = new f13() { // from class: dm4
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b72 = b8;
                                        dj9 dj9Var2 = dj9.a;
                                        yp4 yp4Var2 = yp4Var;
                                        im1 im1Var2 = im1Var;
                                        Context context2 = context;
                                        f13 f13Var82 = f13Var;
                                        switch (b72) {
                                            case 0:
                                                f13Var82.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 1));
                                                break;
                                            case 1:
                                                f13Var82.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 2));
                                                break;
                                            case 2:
                                                f13Var82.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 3));
                                                break;
                                            default:
                                                f13Var82.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 0));
                                                break;
                                        }
                                        return dj9Var2;
                                    }
                                };
                                b33Var2.k0(f13Var9);
                                objP13 = f13Var9;
                            }
                            qv3.a(strI8, (f13) objP13, l80.P(), null, null, false, true, false, 0L, null, null, null, b33Var2, 1572864, 0, 4024);
                            String strI9 = un9.i(R.string.live_msg_ban_perm, b33Var2);
                            boolean zI11 = b33Var2.i(context) | b33Var2.i(im1Var) | b33Var2.i(yp4Var);
                            Object objP14 = b33Var2.P();
                            if (zI11 || objP14 == obj4) {
                                final byte b9 = 3;
                                final f13 f13Var10 = f13Var;
                                f13 f13Var11 = new f13() { // from class: dm4
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b72 = b9;
                                        dj9 dj9Var2 = dj9.a;
                                        yp4 yp4Var2 = yp4Var;
                                        im1 im1Var2 = im1Var;
                                        Context context2 = context;
                                        f13 f13Var82 = f13Var10;
                                        switch (b72) {
                                            case 0:
                                                f13Var82.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 1));
                                                break;
                                            case 1:
                                                f13Var82.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 2));
                                                break;
                                            case 2:
                                                f13Var82.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 3));
                                                break;
                                            default:
                                                f13Var82.a();
                                                ym4.u(context2, im1Var2, new rm4(yp4Var2, null, (byte) 0));
                                                break;
                                        }
                                        return dj9Var2;
                                    }
                                };
                                b33Var2.k0(f13Var11);
                                objP14 = f13Var11;
                            }
                            qv3.a(strI9, (f13) objP14, l80.P(), null, null, false, true, false, 0L, null, null, null, b33Var2, 1572864, 0, 4024);
                            z2 = false;
                            b33Var2.q(false);
                        }
                        b33Var2.q(z2);
                        break;
                    }
                }
                break;
            case 2:
                kv2 kv2Var = (kv2) obj11;
                String str3 = (String) obj6;
                f13 f13Var12 = (f13) obj8;
                k76 k76Var = (k76) obj10;
                Context context2 = (Context) obj9;
                u55 u55Var = (u55) obj7;
                zq5 zq5Var5 = (zq5) pj8Var;
                zq5 zq5Var6 = (zq5) obj5;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else {
                    il5 il5Var3 = il5.b;
                    ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var3, 1.0f), 16.0f, 0.0f, 16.0f, 14.0f, 2);
                    ka1 ka1VarA3 = ia1.a(rw.e, t.v0, b33Var3, 0);
                    int iHashCode4 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM4 = b33Var3.m();
                    ll5 ll5VarB4 = bi1.B(b33Var3, ll5VarJ0);
                    ff1.l.getClass();
                    b33Var3.e0();
                    boolean z9 = b33Var3.T;
                    do3 do3Var2 = p74.W0;
                    if (z9) {
                        b33Var3.l(do3Var2);
                    } else {
                        b33Var3.n0();
                    }
                    ne1 ne1Var5 = t.O0;
                    nl8.B(b33Var3, ne1Var5, ka1VarA3);
                    ne1 ne1Var6 = t.N0;
                    nl8.B(b33Var3, ne1Var6, sb6VarM4);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    ne1 ne1Var7 = t.P0;
                    nl8.B(b33Var3, ne1Var7, numValueOf2);
                    nl8.y(b33Var3);
                    ne1 ne1Var8 = t.M0;
                    nl8.B(b33Var3, ne1Var8, ll5VarB4);
                    String str4 = (String) zq5Var5.getValue();
                    ll5 ll5VarO2 = bi1.o(il5Var3, kv2Var);
                    String strI10 = un9.i(R.string.live_join_hint, b33Var3);
                    k54 k54Var = new k54(1, 0, 7, 116);
                    boolean z10 = z5 || str3 != null;
                    f13 f13Var13 = this.h0;
                    boolean zG2 = b33Var3.g(f13Var13);
                    Object objP15 = b33Var3.P();
                    if (zG2 || objP15 == obj4) {
                        objP15 = new ip4(f13Var13, zq5Var5, (byte) 0);
                        b33Var3.k0(objP15);
                    }
                    c0a.a(str4, (h13) objP15, ll5VarO2, strI10, null, z10, false, k54Var, f13Var12, b33Var3, 12582912, 80);
                    if (!z4) {
                        z3 = false;
                        if (str3 != null) {
                            b33Var3.b0(-403398517);
                            b33Var3.q(false);
                            strH = str3;
                        } else if (z5) {
                            i = -403397296;
                            i2 = R.string.temu_code_invalid;
                        } else {
                            b33Var3.b0(379654967);
                            b33Var3.q(false);
                            strH = null;
                        }
                        if (strH == null) {
                            strH = "";
                        }
                        rb2 rb2Var = i89.b;
                        b89 b89Var2 = ((dh9) b33Var3.k(rb2Var)).e;
                        if (!z4 || (str3 == null && !z5)) {
                            il5Var = il5Var3;
                            j = k76Var.f;
                        } else {
                            il5Var = il5Var3;
                            j = k76Var.m;
                        }
                        z69.b(strH, rr5.j0(l68.j(l68.f(il5Var, 1.0f), 22.0f, 0.0f, 2), 0.0f, 6.0f, 0.0f, 0.0f, 13), j, 0L, null, 0L, new k39(3), 0L, 0, false, 2, 0, b89Var2, b33Var3, 48, 24576, 113656);
                        ll5 ll5VarJ = l68.j(new ue3(t.w0), 40.0f, 0.0f, 2);
                        objP = b33Var3.P();
                        if (objP == obj4) {
                            objP = fo0.h(b33Var3);
                        }
                        aq5 aq5Var = (aq5) objP;
                        boolean z11 = !z4;
                        zi7 zi7Var = new zi7(0);
                        zI = b33Var3.i(context2) | b33Var3.i(u55Var);
                        objP2 = b33Var3.P();
                        if (!zI || objP2 == obj4) {
                            objP2 = new wz3(context2, u55Var, zq5Var6, (byte) 12);
                            b33Var3.k0(objP2);
                        }
                        ll5 ll5VarH0 = rr5.h0(eh9.Y(ll5VarJ, aq5Var, null, z11, null, zi7Var, (f13) objP2, 8), 12.0f, 0.0f, 2);
                        el7 el7VarA = cl7.a(rw.g, t.t0, b33Var3, 54);
                        int iHashCode5 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM5 = b33Var3.m();
                        ll5 ll5VarB5 = bi1.B(b33Var3, ll5VarH0);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.n0();
                        } else {
                            b33Var3.l(do3Var2);
                        }
                        nl8.B(b33Var3, ne1Var5, el7VarA);
                        nl8.B(b33Var3, ne1Var6, sb6VarM5);
                        fo0.t(iHashCode5, b33Var3, ne1Var7, b33Var3);
                        nl8.B(b33Var3, ne1Var8, ll5VarB5);
                        e86 e86Var = di3.a;
                        fi3.a(wl1.f(null, "qr"), null, l68.m(il5Var, 18.0f), k76Var.h, b33Var3, 432, 0);
                        z69.b(fo0.n(6.0f, R.string.temu_code_scan, b33Var3, b33Var3, il5Var), null, k76Var.h, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var)).i, b33Var3, 0, 0, 131066);
                        wl1.v(b33Var3, true, il5Var, 2.0f, b33Var3);
                        b33Var3.q(true);
                        break;
                    } else {
                        i = -403401071;
                        i2 = R.string.live_join_checking;
                        z3 = false;
                    }
                    strH = um2.h(b33Var3, i, i2, b33Var3, z3);
                    if (strH == null) {
                    }
                    rb2 rb2Var2 = i89.b;
                    b89 b89Var22 = ((dh9) b33Var3.k(rb2Var2)).e;
                    if (z4) {
                        il5Var = il5Var3;
                        j = k76Var.f;
                    }
                    z69.b(strH, rr5.j0(l68.j(l68.f(il5Var, 1.0f), 22.0f, 0.0f, 2), 0.0f, 6.0f, 0.0f, 0.0f, 13), j, 0L, null, 0L, new k39(3), 0L, 0, false, 2, 0, b89Var22, b33Var3, 48, 24576, 113656);
                    ll5 ll5VarJ2 = l68.j(new ue3(t.w0), 40.0f, 0.0f, 2);
                    objP = b33Var3.P();
                    if (objP == obj4) {
                    }
                    aq5 aq5Var2 = (aq5) objP;
                    boolean z112 = !z4;
                    zi7 zi7Var2 = new zi7(0);
                    zI = b33Var3.i(context2) | b33Var3.i(u55Var);
                    objP2 = b33Var3.P();
                    if (!zI) {
                        objP2 = new wz3(context2, u55Var, zq5Var6, (byte) 12);
                        b33Var3.k0(objP2);
                    }
                    ll5 ll5VarH02 = rr5.h0(eh9.Y(ll5VarJ2, aq5Var2, null, z112, null, zi7Var2, (f13) objP2, 8), 12.0f, 0.0f, 2);
                    el7 el7VarA2 = cl7.a(rw.g, t.t0, b33Var3, 54);
                    int iHashCode52 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM52 = b33Var3.m();
                    ll5 ll5VarB52 = bi1.B(b33Var3, ll5VarH02);
                    b33Var3.e0();
                    if (b33Var3.T) {
                    }
                    nl8.B(b33Var3, ne1Var5, el7VarA2);
                    nl8.B(b33Var3, ne1Var6, sb6VarM52);
                    fo0.t(iHashCode52, b33Var3, ne1Var7, b33Var3);
                    nl8.B(b33Var3, ne1Var8, ll5VarB52);
                    e86 e86Var2 = di3.a;
                    fi3.a(wl1.f(null, "qr"), null, l68.m(il5Var, 18.0f), k76Var.h, b33Var3, 432, 0);
                    z69.b(fo0.n(6.0f, R.string.temu_code_scan, b33Var3, b33Var3, il5Var), null, k76Var.h, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var2)).i, b33Var3, 0, 0, 131066);
                    wl1.v(b33Var3, true, il5Var, 2.0f, b33Var3);
                    b33Var3.q(true);
                }
            case 3:
                h13 h13Var2 = (h13) obj11;
                bq bqVar = (bq) obj10;
                ArrayList arrayList = (ArrayList) obj9;
                f13 f13Var14 = (f13) obj8;
                wp7 wp7Var2 = (wp7) obj7;
                String str5 = (String) obj6;
                ArrayList arrayList2 = (ArrayList) obj5;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    b33Var4.V();
                    break;
                } else {
                    hl3 hl3Var = cd4.a;
                    hl3 hl3VarI = cd4.i();
                    String strI11 = un9.i(R.string.menus_add_to_playlist, b33Var4);
                    boolean zG3 = b33Var4.g(h13Var2) | b33Var4.i(bqVar) | b33Var4.i(arrayList);
                    Object objP16 = b33Var4.P();
                    if (zG3 || objP16 == obj4) {
                        objP16 = new i56((Object) h13Var2, (Object) bqVar, (Object) arrayList, (byte) 20);
                        b33Var4.k0(objP16);
                    }
                    kz7.p(hl3VarI, strI11, null, false, 0L, null, null, false, (f13) objP16, b33Var4, 0, 508);
                    boolean z12 = this.Y;
                    hl3 hl3Var2 = z12 ? cd4.v : cd4.w;
                    String strI12 = un9.i(z12 ? R.string.menus_remove_library : R.string.menus_add_library, b33Var4);
                    boolean zI12 = b33Var4.i(bqVar) | b33Var4.i(arrayList) | b33Var4.h(z12);
                    f13 f13Var15 = this.h0;
                    boolean zG4 = zI12 | b33Var4.g(f13Var15) | b33Var4.g(f13Var14);
                    Object objP17 = b33Var4.P();
                    if (zG4 || objP17 == obj4) {
                        objP17 = new zv7(bqVar, arrayList, z12, f13Var15, f13Var14, (byte) 2);
                        f13Var2 = f13Var15;
                        b33Var4.k0(objP17);
                    } else {
                        f13Var2 = f13Var15;
                    }
                    kz7.p(hl3Var2, strI12, null, false, 0L, null, null, false, (f13) objP17, b33Var4, 0, 508);
                    boolean z13 = this.Z;
                    hl3 hl3VarF = z13 ? cd4.f() : cd4.g();
                    String strI13 = un9.i(z13 ? R.string.menus_unlike_all : R.string.menus_like_all, b33Var4);
                    boolean zI13 = b33Var4.i(bqVar) | b33Var4.i(wp7Var2) | b33Var4.i(arrayList) | b33Var4.h(z13) | b33Var4.g(f13Var2) | b33Var4.g(f13Var14);
                    Object objP18 = b33Var4.P();
                    if (zI13 || objP18 == obj4) {
                        objP18 = new pu(bqVar, wp7Var2, arrayList, z13, f13Var2, f13Var14);
                        wp7Var = wp7Var2;
                        b33Var4.k0(objP18);
                    } else {
                        wp7Var = wp7Var2;
                    }
                    kz7.p(hl3VarF, strI13, null, false, 0L, null, null, false, (f13) objP18, b33Var4, 0, 508);
                    kz7.k(wp7Var, str5, arrayList2, o42.S(arrayList2, (Map) pj8Var.getValue()), (Map) pj8Var.getValue(), h13Var2, false, null, b33Var4, 8, 192);
                    break;
                }
            default:
                final Context context3 = (Context) obj11;
                final wp7 wp7Var3 = (wp7) obj10;
                final ArrayList arrayList3 = (ArrayList) obj9;
                final f13 f13Var16 = (f13) obj8;
                final bq bqVar2 = (bq) obj7;
                final String str6 = (String) obj6;
                final ArrayList arrayList4 = (ArrayList) obj5;
                final h13 h13Var3 = (h13) obj;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                h13Var3.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((b33) lf1Var5).i(h13Var3) ? 4 : 2;
                }
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    b33Var5.V();
                    break;
                } else {
                    final f13 f13Var17 = this.h0;
                    final boolean z14 = this.Y;
                    final boolean z15 = this.Z;
                    final pj8 pj8Var2 = this.i0;
                    kz7.q(f13Var17, null, rw.Y(1570971952, new x13() { // from class: wv7
                        @Override // defpackage.x13
                        public final Object d(Object obj12, Object obj13, Object obj14) {
                            Object xv7Var;
                            Context context4;
                            wp7 wp7Var4;
                            Context context5;
                            wp7 wp7Var5;
                            lf1 lf1Var6 = (lf1) obj13;
                            int iIntValue6 = ((Integer) obj14).intValue();
                            ((la1) obj12).getClass();
                            b33 b33Var6 = (b33) lf1Var6;
                            if (b33Var6.S(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                                hl3 hl3Var3 = tq1.g;
                                e86 e86Var3 = di3.a;
                                hl3 hl3VarF2 = wl1.f(hl3Var3, "play");
                                String strI14 = un9.i(R.string.menus_play, b33Var6);
                                Context context6 = context3;
                                boolean zI14 = b33Var6.i(context6);
                                wp7 wp7Var6 = wp7Var3;
                                boolean zI15 = zI14 | b33Var6.i(wp7Var6);
                                ArrayList arrayList5 = arrayList3;
                                boolean zI16 = zI15 | b33Var6.i(arrayList5);
                                f13 f13Var18 = f13Var17;
                                boolean zG5 = zI16 | b33Var6.g(f13Var18);
                                f13 f13Var19 = f13Var16;
                                boolean zG6 = zG5 | b33Var6.g(f13Var19);
                                Object objP19 = b33Var6.P();
                                zh0 zh0Var = kf1.a;
                                if (zG6 || objP19 == zh0Var) {
                                    xv7Var = new xv7(context6, wp7Var6, arrayList5, f13Var18, f13Var19, (byte) 0);
                                    context4 = context6;
                                    wp7Var4 = wp7Var6;
                                    b33Var6.k0(xv7Var);
                                } else {
                                    xv7Var = objP19;
                                    context4 = context6;
                                    wp7Var4 = wp7Var6;
                                }
                                b57 b57Var = new b57(hl3VarF2, strI14, false, (f13) xv7Var, 12);
                                hl3 hl3VarF3 = wl1.f(tq1.k, "shuffle");
                                String strI15 = un9.i(R.string.menus_shuffle, b33Var6);
                                boolean zI17 = b33Var6.i(context4) | b33Var6.i(wp7Var4) | b33Var6.i(arrayList5) | b33Var6.g(f13Var18) | b33Var6.g(f13Var19);
                                Object objP20 = b33Var6.P();
                                if (zI17 || objP20 == zh0Var) {
                                    context5 = context4;
                                    wp7Var5 = wp7Var4;
                                    xv7 xv7Var2 = new xv7(context5, wp7Var5, arrayList5, f13Var18, f13Var19, (byte) 1);
                                    b33Var6.k0(xv7Var2);
                                    objP20 = xv7Var2;
                                } else {
                                    context5 = context4;
                                    wp7Var5 = wp7Var4;
                                }
                                b57 b57Var2 = new b57(hl3VarF3, strI15, false, (f13) objP20, 12);
                                hl3 hl3VarF4 = wl1.f(tq1.n, "queue");
                                String strI16 = un9.i(R.string.menus_add_to_queue, b33Var6);
                                boolean zI18 = b33Var6.i(context5) | b33Var6.i(wp7Var5) | b33Var6.i(arrayList5) | b33Var6.g(f13Var18) | b33Var6.g(f13Var19);
                                Object objP21 = b33Var6.P();
                                if (zI18 || objP21 == zh0Var) {
                                    xv7 xv7Var3 = new xv7(context5, wp7Var5, arrayList5, f13Var18, f13Var19, (byte) 2);
                                    b33Var6.k0(xv7Var3);
                                    objP21 = xv7Var3;
                                }
                                kz7.y(r55.Z(b57Var, b57Var2, new b57(hl3VarF4, strI16, false, (f13) objP21, 12)), 0, b33Var6, 0);
                                kz7.m(rw.Y(1125444267, new dp1(h13Var3, bqVar2, arrayList5, z14, f13Var18, f13Var19, z15, wp7Var5, str6, arrayList4, pj8Var2), b33Var6), b33Var6, 6);
                            } else {
                                b33Var6.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var5), b33Var5, 384, 2);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ dp1(kv2 kv2Var, boolean z, String str, f13 f13Var, f13 f13Var2, boolean z2, k76 k76Var, Context context, u55 u55Var, zq5 zq5Var, zq5 zq5Var2) {
        this.j0 = kv2Var;
        this.Y = z;
        this.p0 = str;
        this.h0 = f13Var;
        this.k0 = f13Var2;
        this.Z = z2;
        this.l0 = k76Var;
        this.m0 = context;
        this.n0 = u55Var;
        this.i0 = zq5Var;
        this.o0 = zq5Var2;
    }

    public /* synthetic */ dp1(f13 f13Var, Context context, wp7 wp7Var, ArrayList arrayList, f13 f13Var2, bq bqVar, boolean z, boolean z2, String str, ArrayList arrayList2, pj8 pj8Var) {
        this.h0 = f13Var;
        this.j0 = context;
        this.l0 = wp7Var;
        this.m0 = arrayList;
        this.k0 = f13Var2;
        this.n0 = bqVar;
        this.Y = z;
        this.Z = z2;
        this.p0 = str;
        this.o0 = arrayList2;
        this.i0 = pj8Var;
    }

    public /* synthetic */ dp1(h13 h13Var, bq bqVar, ArrayList arrayList, boolean z, f13 f13Var, f13 f13Var2, boolean z2, wp7 wp7Var, String str, ArrayList arrayList2, pj8 pj8Var) {
        this.j0 = h13Var;
        this.l0 = bqVar;
        this.m0 = arrayList;
        this.Y = z;
        this.h0 = f13Var;
        this.k0 = f13Var2;
        this.Z = z2;
        this.n0 = wp7Var;
        this.p0 = str;
        this.o0 = arrayList2;
        this.i0 = pj8Var;
    }

    public /* synthetic */ dp1(yp4 yp4Var, Context context, boolean z, boolean z2, im1 im1Var, h13 h13Var, f13 f13Var, qf1 qf1Var, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3) {
        this.j0 = yp4Var;
        this.k0 = context;
        this.Y = z;
        this.Z = z2;
        this.l0 = im1Var;
        this.m0 = h13Var;
        this.h0 = f13Var;
        this.n0 = qf1Var;
        this.i0 = zq5Var;
        this.o0 = zq5Var2;
        this.p0 = zq5Var3;
    }
}

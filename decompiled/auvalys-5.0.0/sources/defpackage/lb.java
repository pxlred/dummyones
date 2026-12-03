package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Build;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lb implements v13 {
    public final /* synthetic */ byte X = 3;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    public /* synthetic */ lb(q7 q7Var, wp7 wp7Var, bq bqVar, Context context, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4) {
        this.h0 = q7Var;
        this.i0 = wp7Var;
        this.j0 = bqVar;
        this.Y = context;
        this.Z = zq5Var;
        this.k0 = zq5Var2;
        this.l0 = zq5Var3;
        this.m0 = zq5Var4;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0307 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0309  */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        byte b;
        String str;
        boolean zI;
        Object objP;
        int i;
        int i2;
        String strJ;
        boolean zI2;
        Object obj3;
        boolean zI3;
        Object objP2;
        aj0 aj0Var;
        long j;
        byte b2 = this.X;
        Object obj4 = kf1.a;
        dj9 dj9Var = dj9.a;
        Object obj5 = this.Z;
        Object obj6 = this.m0;
        Object obj7 = this.l0;
        Object obj8 = this.k0;
        Object obj9 = this.j0;
        Object obj10 = this.i0;
        Object obj11 = this.h0;
        Object obj12 = this.Y;
        byte b3 = 3;
        switch (b2) {
            case 0:
                byte b4 = 1;
                Context context = (Context) obj12;
                zq5 zq5Var = (zq5) obj11;
                pj8 pj8Var = (pj8) obj5;
                Object obj13 = (im1) obj7;
                Map map = (Map) obj6;
                zq5 zq5Var2 = (zq5) obj10;
                zq5 zq5Var3 = (zq5) obj9;
                zq5 zq5Var4 = (zq5) obj8;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(null, "add_circle");
                    Object objP3 = b33Var.P();
                    if (objP3 == obj4) {
                        objP3 = new p(zq5Var, (byte) 5);
                        b33Var.k0(objP3);
                    }
                    am7.a(R.string.playback_alarm_add, null, hl3VarF, false, null, null, (f13) objP3, b33Var, 100663296, 250);
                    if (((List) pj8Var.getValue()).isEmpty()) {
                        b33Var.b0(531161792);
                        am7.e(un9.i(R.string.playback_alarm_empty, b33Var), null, wl1.f(null, "moon"), null, false, b33Var, 0, 26);
                    } else {
                        b33Var.b0(-713781555);
                    }
                    b33Var.q(false);
                    b33Var.b0(531166733);
                    for (qp5 qp5Var : i81.k1((List) pj8Var.getValue(), new vv2((byte) 6))) {
                        String str2 = qp5Var.e;
                        String str3 = str2 != null ? (String) map.get(str2) : null;
                        boolean z = !((List) zq5Var2.getValue()).isEmpty();
                        boolean zI4 = b33Var.i(qp5Var);
                        Object objP4 = b33Var.P();
                        if (zI4 || objP4 == obj4) {
                            objP4 = new r4(qp5Var, zq5Var, b3);
                            b33Var.k0(objP4);
                        }
                        f13 f13Var = (f13) objP4;
                        boolean zI5 = b33Var.i(obj13) | b33Var.i(context) | b33Var.i(qp5Var);
                        Object objP5 = b33Var.P();
                        if (zI5 || objP5 == obj4) {
                            objP5 = new s4(obj13, (Object) context, (Object) qp5Var, (byte) 2);
                            b33Var.k0(objP5);
                        }
                        h13 h13Var = (h13) objP5;
                        boolean zI6 = b33Var.i(obj13) | b33Var.i(context) | b33Var.i(qp5Var);
                        Object objP6 = b33Var.P();
                        if (zI6 || objP6 == obj4) {
                            b = b4;
                            objP6 = new eb(obj13, context, (Object) qp5Var, b);
                            b33Var.k0(objP6);
                        } else {
                            b = b4;
                        }
                        f13 f13Var2 = (f13) objP6;
                        pp5 pp5Var = qp5.Companion;
                        y06.b(qp5Var, str3, z, f13Var, h13Var, f13Var2, b33Var, 8);
                        b4 = b;
                    }
                    b33Var.q(false);
                    if (Build.VERSION.SDK_INT < 31 || ((Boolean) zq5Var3.getValue()).booleanValue()) {
                        b33Var.b0(-712387795);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(-712627084);
                        e86 e86Var2 = di3.a;
                        hl3 hl3VarF2 = wl1.f(null, "warning");
                        boolean zI7 = b33Var.i(context);
                        Object objP7 = b33Var.P();
                        if (zI7 || objP7 == obj4) {
                            objP7 = new l(context, (byte) 6);
                            b33Var.k0(objP7);
                        }
                        am7.a(R.string.playback_alarm_exact, null, hl3VarF2, false, null, null, (f13) objP7, b33Var, 0, 250);
                        b33Var.q(false);
                    }
                    if (((Boolean) zq5Var4.getValue()).booleanValue()) {
                        b33Var.b0(-712082259);
                        b33Var.q(false);
                        break;
                    } else {
                        b33Var.b0(-712350378);
                        String strI = un9.i(R.string.playback_alarm_battery_desc, b33Var);
                        e86 e86Var3 = di3.a;
                        hl3 hl3VarF3 = wl1.f(null, "warning");
                        boolean zI8 = b33Var.i(context);
                        Object objP8 = b33Var.P();
                        if (zI8 || objP8 == obj4) {
                            objP8 = new l(context, (byte) 5);
                            b33Var.k0(objP8);
                        }
                        am7.a(R.string.playback_alarm_battery, strI, hl3VarF3, false, null, null, (f13) objP8, b33Var, 0, 248);
                        b33Var.q(false);
                        break;
                    }
                } else {
                    b33Var.V();
                    break;
                }
                break;
            case 1:
                q7 q7Var = (q7) obj11;
                wp7 wp7Var = (wp7) obj10;
                bq bqVar = (bq) obj9;
                Context context2 = (Context) obj12;
                pj8 pj8Var2 = (pj8) obj5;
                pj8 pj8Var3 = (pj8) obj8;
                pj8 pj8Var4 = (pj8) obj7;
                pj8 pj8Var5 = (pj8) obj6;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else if (q7Var == null) {
                    b33Var2.b0(-1817098134);
                    y06.i((k50) pj8Var2.getValue(), ((Boolean) pj8Var3.getValue()).booleanValue(), b33Var2, 0);
                    b33Var2.q(false);
                    break;
                } else {
                    long j2 = q7Var.h;
                    b33Var2.b0(-1817002716);
                    hb8 hb8Var = (hb8) pj8Var4.getValue();
                    if (hb8Var == null || (str = hb8Var.b) == null) {
                        str = q7Var.b;
                        if (rp8.e0(str)) {
                            str = null;
                        }
                        hb8 hb8Var2 = (hb8) pj8Var4.getValue();
                        String str4 = hb8Var2 == null ? hb8Var2.e : null;
                        hb8 hb8Var3 = (hb8) pj8Var4.getValue();
                        String str5 = hb8Var3 == null ? hb8Var3.g : null;
                        zI = b33Var2.i(wp7Var);
                        objP = b33Var2.P();
                        if (!zI || objP == obj4) {
                            objP = new i8(wp7Var, b3);
                            b33Var2.k0(objP);
                        }
                        y06.g(q7Var, str, str4, str5, (f13) objP, b33Var2, 0);
                        if (!((Boolean) pj8Var5.getValue()).booleanValue()) {
                            i = -1317569471;
                            i2 = R.string.account_auvalys_backing_up;
                        } else if (j2 > 0) {
                            b33Var2.b0(-1317566820);
                            strJ = un9.j(R.string.account_auvalys_last_backup, new Object[]{y06.r0(j2, b33Var2)}, b33Var2);
                            b33Var2.q(false);
                            String str6 = strJ;
                            e86 e86Var4 = di3.a;
                            hl3 hl3VarF4 = wl1.f(null, "cloud_upload");
                            boolean z2 = !((Boolean) pj8Var5.getValue()).booleanValue();
                            ce1 ce1Var = ((Boolean) pj8Var5.getValue()).booleanValue() ? yd5.f : null;
                            zI2 = b33Var2.i(bqVar) | b33Var2.i(context2);
                            Object objP9 = b33Var2.P();
                            if (!zI2) {
                                obj3 = obj4;
                                if (objP9 == obj3) {
                                }
                                am7.a(R.string.account_auvalys_backup_now, str6, hl3VarF4, z2, null, ce1Var, (f13) objP9, b33Var2, 0, 104);
                                hl3 hl3VarF5 = wl1.f(null, "restore");
                                zI3 = b33Var2.i(bqVar);
                                objP2 = b33Var2.P();
                                if (!zI3 || objP2 == obj3) {
                                    objP2 = new p8(bqVar, b3);
                                    b33Var2.k0(objP2);
                                }
                                am7.a(R.string.account_auvalys_restore, null, hl3VarF5, false, null, null, (f13) objP2, b33Var2, 0, 250);
                                b33Var2.q(false);
                                break;
                            } else {
                                obj3 = obj4;
                            }
                            objP9 = new b20(bqVar, context2, (byte) 2);
                            b33Var2.k0(objP9);
                            am7.a(R.string.account_auvalys_backup_now, str6, hl3VarF4, z2, null, ce1Var, (f13) objP9, b33Var2, 0, 104);
                            hl3 hl3VarF52 = wl1.f(null, "restore");
                            zI3 = b33Var2.i(bqVar);
                            objP2 = b33Var2.P();
                            if (!zI3) {
                                objP2 = new p8(bqVar, b3);
                                b33Var2.k0(objP2);
                                am7.a(R.string.account_auvalys_restore, null, hl3VarF52, false, null, null, (f13) objP2, b33Var2, 0, 250);
                                b33Var2.q(false);
                            }
                        } else {
                            i = -1317563812;
                            i2 = R.string.account_auvalys_never;
                        }
                        strJ = um2.h(b33Var2, i, i2, b33Var2, false);
                        String str62 = strJ;
                        e86 e86Var42 = di3.a;
                        hl3 hl3VarF42 = wl1.f(null, "cloud_upload");
                        boolean z22 = !((Boolean) pj8Var5.getValue()).booleanValue();
                        if (((Boolean) pj8Var5.getValue()).booleanValue()) {
                        }
                        zI2 = b33Var2.i(bqVar) | b33Var2.i(context2);
                        Object objP92 = b33Var2.P();
                        if (!zI2) {
                        }
                        objP92 = new b20(bqVar, context2, (byte) 2);
                        b33Var2.k0(objP92);
                        am7.a(R.string.account_auvalys_backup_now, str62, hl3VarF42, z22, null, ce1Var, (f13) objP92, b33Var2, 0, 104);
                        hl3 hl3VarF522 = wl1.f(null, "restore");
                        zI3 = b33Var2.i(bqVar);
                        objP2 = b33Var2.P();
                        if (!zI3) {
                        }
                    } else {
                        if (rp8.e0(str)) {
                            str = null;
                        }
                        if (str == null) {
                        }
                        hb8 hb8Var22 = (hb8) pj8Var4.getValue();
                        if (hb8Var22 == null) {
                        }
                        hb8 hb8Var32 = (hb8) pj8Var4.getValue();
                        if (hb8Var32 == null) {
                        }
                        zI = b33Var2.i(wp7Var);
                        objP = b33Var2.P();
                        if (!zI) {
                            objP = new i8(wp7Var, b3);
                            b33Var2.k0(objP);
                            y06.g(q7Var, str, str4, str5, (f13) objP, b33Var2, 0);
                            if (!((Boolean) pj8Var5.getValue()).booleanValue()) {
                            }
                            strJ = um2.h(b33Var2, i, i2, b33Var2, false);
                            String str622 = strJ;
                            e86 e86Var422 = di3.a;
                            hl3 hl3VarF422 = wl1.f(null, "cloud_upload");
                            boolean z222 = !((Boolean) pj8Var5.getValue()).booleanValue();
                            if (((Boolean) pj8Var5.getValue()).booleanValue()) {
                            }
                            zI2 = b33Var2.i(bqVar) | b33Var2.i(context2);
                            Object objP922 = b33Var2.P();
                            if (!zI2) {
                            }
                            objP922 = new b20(bqVar, context2, (byte) 2);
                            b33Var2.k0(objP922);
                            am7.a(R.string.account_auvalys_backup_now, str622, hl3VarF422, z222, null, ce1Var, (f13) objP922, b33Var2, 0, 104);
                            hl3 hl3VarF5222 = wl1.f(null, "restore");
                            zI3 = b33Var2.i(bqVar);
                            objP2 = b33Var2.P();
                            if (!zI3) {
                            }
                        }
                    }
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                kz7.A((zf2) obj12, (qk7) obj11, (aj0) obj10, (ny3) obj9, (h13) obj8, (f13) obj5, (z46) obj7, (wp7) obj6, (lf1) obj, o42.t0(16777225));
                break;
            case 3:
                aj0 aj0Var2 = (aj0) obj8;
                im1 im1Var = (im1) obj7;
                Context context3 = (Context) obj12;
                bq bqVar2 = (bq) obj6;
                zq5 zq5Var5 = (zq5) obj11;
                pj8 pj8Var6 = (pj8) obj5;
                zq5 zq5Var6 = (zq5) obj10;
                zq5 zq5Var7 = (zq5) obj9;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    du6 du6Var = r62.b;
                    e86 e86Var5 = di3.a;
                    am7.m(aj0Var2, du6Var, R.string.downloads_cache_enabled, null, wl1.f(null, "cached"), false, false, null, false, null, b33Var3, 0, 8168);
                    du6 du6Var2 = r62.c;
                    hl3 hl3VarF6 = wl1.f(null, "cached");
                    List list = r62.e;
                    long j3 = ((q68) zq5Var5.getValue()).b;
                    boolean zBooleanValue = ((Boolean) pj8Var6.getValue()).booleanValue();
                    boolean zI9 = b33Var3.i(aj0Var2) | b33Var3.i(im1Var) | b33Var3.i(context3) | b33Var3.i(bqVar2);
                    Object objP10 = b33Var3.P();
                    if (zI9 || objP10 == obj4) {
                        aj0Var = aj0Var2;
                        j = j3;
                        Object ckVar = new ck((Object) aj0Var, (Object) im1Var, (Object) context3, (Object) bqVar2, (Object) zq5Var5, (Object) zq5Var6, (byte) 11);
                        b33Var3.k0(ckVar);
                        objP10 = ckVar;
                    } else {
                        j = j3;
                        aj0Var = aj0Var2;
                    }
                    ym8.b(aj0Var, du6Var2, R.string.downloads_cache_max, hl3VarF6, list, j, zBooleanValue, (h13) objP10, b33Var3, 0);
                    hl3 hl3VarG = wl1.g("clear_all", "clear_all");
                    Object objP11 = b33Var3.P();
                    if (objP11 == obj4) {
                        objP11 = new y68(zq5Var7, (byte) 26);
                        b33Var3.k0(objP11);
                    }
                    am7.a(R.string.downloads_cache_clear, null, hl3VarG, false, null, null, (f13) objP11, b33Var3, 100663296, 250);
                    break;
                } else {
                    b33Var3.V();
                    break;
                }
            default:
                b91 b91Var = (b91) obj12;
                rh9 rh9Var = (rh9) obj11;
                k76 k76Var = (k76) obj10;
                dh9 dh9Var = (dh9) obj9;
                ez4 ez4Var = (ez4) obj8;
                j46 j46Var = (j46) obj7;
                ce1 ce1Var2 = (ce1) obj6;
                pj8 pj8Var7 = (pj8) obj5;
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    j75.c(b91Var, sy.b, rh9Var, rw.Y(1065781214, new kx3((Object) k76Var, (Object) dh9Var, (Object) ez4Var, (Object) j46Var, (Object) ce1Var2, (Object) pj8Var7, (byte) 9), b33Var4), b33Var4, 3072);
                    break;
                } else {
                    b33Var4.V();
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ lb(aj0 aj0Var, im1 im1Var, Context context, bq bqVar, zq5 zq5Var, pj8 pj8Var, zq5 zq5Var2, zq5 zq5Var3) {
        this.k0 = aj0Var;
        this.l0 = im1Var;
        this.Y = context;
        this.m0 = bqVar;
        this.h0 = zq5Var;
        this.Z = pj8Var;
        this.i0 = zq5Var2;
        this.j0 = zq5Var3;
    }

    public /* synthetic */ lb(b91 b91Var, rh9 rh9Var, k76 k76Var, dh9 dh9Var, ez4 ez4Var, j46 j46Var, ce1 ce1Var, pj8 pj8Var) {
        this.Y = b91Var;
        this.h0 = rh9Var;
        this.i0 = k76Var;
        this.j0 = dh9Var;
        this.k0 = ez4Var;
        this.l0 = j46Var;
        this.m0 = ce1Var;
        this.Z = pj8Var;
    }

    public /* synthetic */ lb(zf2 zf2Var, qk7 qk7Var, aj0 aj0Var, ny3 ny3Var, h13 h13Var, f13 f13Var, z46 z46Var, wp7 wp7Var, int i) {
        this.Y = zf2Var;
        this.h0 = qk7Var;
        this.i0 = aj0Var;
        this.j0 = ny3Var;
        this.k0 = h13Var;
        this.Z = f13Var;
        this.l0 = z46Var;
        this.m0 = wp7Var;
    }

    public /* synthetic */ lb(Context context, zq5 zq5Var, zq5 zq5Var2, im1 im1Var, Map map, zq5 zq5Var3, zq5 zq5Var4, zq5 zq5Var5) {
        this.Y = context;
        this.h0 = zq5Var;
        this.Z = zq5Var2;
        this.l0 = im1Var;
        this.m0 = map;
        this.i0 = zq5Var3;
        this.j0 = zq5Var4;
        this.k0 = zq5Var5;
    }
}

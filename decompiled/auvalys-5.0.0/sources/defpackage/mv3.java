package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.RectF;
import android.os.Handler;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mv3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    public /* synthetic */ mv3(ud6 ud6Var, ah5 ah5Var, yc7 yc7Var, yc7 yc7Var2, yc7 yc7Var3, ud6 ud6Var2, yc7 yc7Var4) {
        this.X = (byte) 0;
        this.Y = ud6Var;
        this.h0 = ah5Var;
        this.i0 = yc7Var;
        this.j0 = yc7Var2;
        this.k0 = yc7Var3;
        this.Z = ud6Var2;
        this.l0 = yc7Var4;
    }

    /* JADX WARN: Type inference failed for: r13v10, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v9 */
    @Override // defpackage.h13
    public final Object b(Object obj) {
        float f;
        cg6 cg6VarD;
        boolean z;
        dj9 dj9Var;
        wp7 wp7Var;
        final byte b;
        ?? r13;
        final byte b2;
        byte b3 = this.X;
        ek1 ek1Var = null;
        final byte b4 = 0;
        dj9 dj9Var2 = dj9.a;
        Object obj2 = this.l0;
        Object obj3 = this.k0;
        Object obj4 = this.j0;
        Object obj5 = this.i0;
        Object obj6 = this.h0;
        Object obj7 = this.Z;
        Object obj8 = this.Y;
        switch (b3) {
            case 0:
                ud6 ud6Var = (ud6) obj8;
                ah5 ah5Var = (ah5) obj6;
                yc7 yc7Var = (yc7) obj5;
                yc7 yc7Var2 = (yc7) obj4;
                yc7 yc7Var3 = (yc7) obj3;
                ud6 ud6Var2 = (ud6) obj7;
                yc7 yc7Var4 = (yc7) obj2;
                td6 td6Var = (td6) obj;
                td6Var.getClass();
                if (ud6Var != null) {
                    if (ah5Var == null) {
                        yc7Var = yc7Var2;
                    }
                    f = 0.0f;
                    td6Var.x(ud6Var, yc7Var.X, yc7Var3.X, 0.0f);
                } else {
                    f = 0.0f;
                }
                td6Var.x(ud6Var2, yc7Var2.X, yc7Var4.X, f);
                break;
            case 1:
                vn6 vn6Var = (vn6) obj8;
                zw3 zw3Var = (zw3) obj7;
                ji8 ji8Var = (ji8) obj6;
                zq5 zq5Var = (zq5) obj4;
                zq5 zq5Var2 = (zq5) obj3;
                c86 c86Var = (c86) obj2;
                dy5 dy5Var = (dy5) obj;
                ArrayList arrayList = ky3.a;
                uw3 uw3Var = (uw3) ((zq5) obj5).getValue();
                float fCenterX = uw3Var.q.centerX() + ((Float.intBitsToFloat((int) (dy5Var.a >> 32)) - (((int) (((cu8) vn6Var).C0 >> 32)) / 2.0f)) / ((Number) zq5Var.getValue()).floatValue());
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (dy5Var.a & 4294967295L)) - (((int) (((cu8) vn6Var).C0 & 4294967295L)) / 2.0f)) / ((Number) zq5Var.getValue()).floatValue();
                RectF rectF = uw3Var.q;
                float fCenterY = rectF.centerY() + fIntBitsToFloat;
                if (!zw3Var.O.contains(fCenterX, fCenterY) && (ji8Var.g <= 0.5f || !rectF.contains(fCenterX, fCenterY))) {
                    if (!zw3Var.M.contains(fCenterX, fCenterY)) {
                        if (zw3Var.L.contains(fCenterX, fCenterY) || zw3Var.N.contains(fCenterX, fCenterY)) {
                            c86Var.i(0L);
                            break;
                        }
                    } else {
                        zq5Var2.setValue(Boolean.valueOf(!((Boolean) zq5Var2.getValue()).booleanValue()));
                        break;
                    }
                } else {
                    ji8.a(ji8Var, ji8Var.g > 0.5f ? 0.0f : 1.0f);
                    break;
                }
                break;
            case 2:
                im1 im1Var = (im1) obj8;
                zq5 zq5Var3 = (zq5) obj7;
                zq5 zq5Var4 = (zq5) obj6;
                bq bqVar = (bq) obj5;
                wp7 wp7Var2 = (wp7) obj4;
                Context context = (Context) obj3;
                zq5 zq5Var5 = (zq5) obj2;
                m24 m24Var = (m24) obj;
                m24Var.getClass();
                if (!((Boolean) zq5Var3.getValue()).booleanValue()) {
                    zq5Var3.setValue(Boolean.TRUE);
                    zq5Var4.setValue(null);
                    rr5.Y(im1Var, null, null, new pv(bqVar, m24Var, wp7Var2, context, zq5Var5, zq5Var4, zq5Var3, null), 3);
                    break;
                }
                break;
            case 3:
                u45 u45Var = (u45) obj8;
                th6 th6Var = (th6) obj7;
                ad7 ad7Var = (ad7) obj6;
                vc7 vc7Var = (vc7) obj5;
                zq5 zq5Var6 = (zq5) obj3;
                zq5 zq5Var7 = (zq5) obj2;
                long jLongValue = ((Long) obj).longValue();
                u45Var.d = jLongValue;
                c86 c86Var2 = u45Var.a;
                c86 c86Var3 = u45Var.c;
                if (!((Boolean) ((f13) ((zq5) obj4).getValue()).a()).booleanValue()) {
                    long jLongValue2 = ((Number) w05.g.getValue()).longValue();
                    y95 y95VarB = th6Var.b();
                    long jA = jLongValue2 >= 0 ? ((x05) ad7Var.X).a(jLongValue, jLongValue2, false, 1.0f) : ((x05) ad7Var.X).a(jLongValue, th6Var.m(), th6Var.e(), (y95VarB == null || (cg6VarD = y95VarB.d()) == null) ? 1.0f : cg6VarD.a);
                    if (((x05) ad7Var.X).f) {
                        c86Var3.i(c86Var3.h() + 1);
                    }
                    long jLongValue3 = ((Number) zq5Var6.getValue()).longValue() + jA;
                    if (jLongValue3 != c86Var2.h()) {
                        c86Var2.i(jLongValue3);
                    }
                }
                if (vc7Var.X) {
                    vc7Var.X = false;
                    p05 p05Var = u45Var.h;
                    if (p05Var != null) {
                        p05Var.a();
                    }
                }
                if (((Boolean) ((f13) zq5Var7.getValue()).a()).booleanValue()) {
                    u45Var.a(jLongValue);
                    break;
                }
                break;
            case 4:
                Context context2 = (Context) obj8;
                f13 f13Var = (f13) obj7;
                bq bqVar2 = (bq) obj6;
                f13 f13Var2 = (f13) obj5;
                zq5 zq5Var8 = (zq5) obj3;
                zq5 zq5Var9 = (zq5) obj2;
                pm6 pm6Var = (pm6) obj;
                pm6Var.getClass();
                List list = (List) ((zq5) obj4).getValue();
                if (list != null) {
                    if (!list.isEmpty()) {
                        if (!pm6Var.equals(nm6.a)) {
                            if (!(pm6Var instanceof mm6)) {
                                k91.d();
                                break;
                            } else {
                                zq5Var8.setValue(Boolean.TRUE);
                                rr5.Y(bqVar2.b, null, null, new un(bqVar2, pm6Var, list, zq5Var8, f13Var2, context2, zq5Var9, null, (byte) 9), 3);
                            }
                        } else {
                            rr5.Y(bqVar2.b, null, null, new k04(bqVar2, list, ek1Var, (byte) 1), 3);
                            Handler handler = io5.a;
                            io5.a(context2, R.string.playlists_liked_n, new Object[]{Integer.valueOf(list.size())}, false);
                            f13Var2.a();
                        }
                    } else {
                        f13Var.a();
                    }
                } else {
                    Handler handler2 = io5.a;
                    io5.a(context2, R.string.library_msg_wait, new Object[0], false);
                }
                break;
            case 5:
                x12 x12Var = (x12) obj8;
                p12 p12Var = (p12) obj7;
                List list2 = (List) obj6;
                final tr7 tr7Var = (tr7) obj5;
                ny3 ny3Var = (ny3) obj4;
                ny3 ny3Var2 = (ny3) obj3;
                wp7 wp7Var3 = (wp7) obj2;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                List list3 = x12Var.a;
                List list4 = x12Var.d;
                List list5 = x12Var.c;
                List list6 = x12Var.b;
                if (list3.isEmpty() && list6.isEmpty() && list5.isEmpty() && list4.isEmpty()) {
                    lb4.b0(lb4Var, "none", s38.p, 2);
                }
                boolean z2 = p12Var == p12.X;
                int i = z2 ? 3 : Integer.MAX_VALUE;
                if ((z2 || p12Var == p12.Y) && !list2.isEmpty()) {
                    if (z2) {
                        z = z2;
                        lb4.b0(lb4Var, "hs", new ce1(-1867321283, true, new x13() { // from class: es7
                            @Override // defpackage.x13
                            public final Object d(Object obj9, Object obj10, Object obj11) {
                                byte b5 = b4;
                                dj9 dj9Var3 = dj9.a;
                                zh0 zh0Var = kf1.a;
                                tr7 tr7Var2 = tr7Var;
                                o94 o94Var = (o94) obj9;
                                lf1 lf1Var = (lf1) obj10;
                                int iIntValue = ((Integer) obj11).intValue();
                                switch (b5) {
                                    case 0:
                                        o94Var.getClass();
                                        b33 b33Var = (b33) lf1Var;
                                        if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var.V();
                                            break;
                                        } else {
                                            String strI = un9.i(R.string.search_chip_songs, b33Var);
                                            boolean zI = b33Var.i(tr7Var2);
                                            Object objP = b33Var.P();
                                            if (zI || objP == zh0Var) {
                                                objP = new zr7(tr7Var2, (byte) 4);
                                                b33Var.k0(objP);
                                            }
                                            ps7.b(strI, (f13) objP, b33Var, 0);
                                            break;
                                        }
                                    case 1:
                                        o94Var.getClass();
                                        b33 b33Var2 = (b33) lf1Var;
                                        if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var2.V();
                                            break;
                                        } else {
                                            String strI2 = un9.i(R.string.search_chip_albums, b33Var2);
                                            boolean zI2 = b33Var2.i(tr7Var2);
                                            Object objP2 = b33Var2.P();
                                            if (zI2 || objP2 == zh0Var) {
                                                objP2 = new zr7(tr7Var2, (byte) 2);
                                                b33Var2.k0(objP2);
                                            }
                                            ps7.b(strI2, (f13) objP2, b33Var2, 0);
                                            break;
                                        }
                                    case 2:
                                        o94Var.getClass();
                                        b33 b33Var3 = (b33) lf1Var;
                                        if (!b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var3.V();
                                            break;
                                        } else {
                                            String strI3 = un9.i(R.string.search_chip_artists, b33Var3);
                                            boolean zI3 = b33Var3.i(tr7Var2);
                                            Object objP3 = b33Var3.P();
                                            if (zI3 || objP3 == zh0Var) {
                                                objP3 = new zr7(tr7Var2, (byte) 5);
                                                b33Var3.k0(objP3);
                                            }
                                            ps7.b(strI3, (f13) objP3, b33Var3, 0);
                                            break;
                                        }
                                    default:
                                        o94Var.getClass();
                                        b33 b33Var4 = (b33) lf1Var;
                                        if (!b33Var4.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var4.V();
                                            break;
                                        } else {
                                            String strI4 = un9.i(R.string.search_device_playlists, b33Var4);
                                            boolean zI4 = b33Var4.i(tr7Var2);
                                            Object objP4 = b33Var4.P();
                                            if (zI4 || objP4 == zh0Var) {
                                                objP4 = new zr7(tr7Var2, (byte) 3);
                                                b33Var4.k0(objP4);
                                            }
                                            ps7.b(strI4, (f13) objP4, b33Var4, 0);
                                            break;
                                        }
                                }
                                return dj9Var3;
                            }
                        }), 2);
                    } else {
                        z = z2;
                    }
                    List listM1 = i81.m1(list2, i);
                    dj9Var = dj9Var2;
                    wp7Var = wp7Var3;
                    lb4Var.c0(listM1.size(), new ls7(new uo7((byte) 29), listM1, (byte) 5), new vv4(listM1, (byte) 15), new ce1(2039820996, true, new z56(listM1, ny3Var, list2, (byte) 1)));
                } else {
                    z = z2;
                    dj9Var = dj9Var2;
                    wp7Var = wp7Var3;
                }
                if ((z || p12Var == p12.Z) && !list6.isEmpty()) {
                    if (z) {
                        final byte b5 = 1;
                        lb4.b0(lb4Var, "ha", new ce1(1426590142, true, new x13() { // from class: es7
                            @Override // defpackage.x13
                            public final Object d(Object obj9, Object obj10, Object obj11) {
                                byte b52 = b5;
                                dj9 dj9Var3 = dj9.a;
                                zh0 zh0Var = kf1.a;
                                tr7 tr7Var2 = tr7Var;
                                o94 o94Var = (o94) obj9;
                                lf1 lf1Var = (lf1) obj10;
                                int iIntValue = ((Integer) obj11).intValue();
                                switch (b52) {
                                    case 0:
                                        o94Var.getClass();
                                        b33 b33Var = (b33) lf1Var;
                                        if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var.V();
                                            break;
                                        } else {
                                            String strI = un9.i(R.string.search_chip_songs, b33Var);
                                            boolean zI = b33Var.i(tr7Var2);
                                            Object objP = b33Var.P();
                                            if (zI || objP == zh0Var) {
                                                objP = new zr7(tr7Var2, (byte) 4);
                                                b33Var.k0(objP);
                                            }
                                            ps7.b(strI, (f13) objP, b33Var, 0);
                                            break;
                                        }
                                    case 1:
                                        o94Var.getClass();
                                        b33 b33Var2 = (b33) lf1Var;
                                        if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var2.V();
                                            break;
                                        } else {
                                            String strI2 = un9.i(R.string.search_chip_albums, b33Var2);
                                            boolean zI2 = b33Var2.i(tr7Var2);
                                            Object objP2 = b33Var2.P();
                                            if (zI2 || objP2 == zh0Var) {
                                                objP2 = new zr7(tr7Var2, (byte) 2);
                                                b33Var2.k0(objP2);
                                            }
                                            ps7.b(strI2, (f13) objP2, b33Var2, 0);
                                            break;
                                        }
                                    case 2:
                                        o94Var.getClass();
                                        b33 b33Var3 = (b33) lf1Var;
                                        if (!b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var3.V();
                                            break;
                                        } else {
                                            String strI3 = un9.i(R.string.search_chip_artists, b33Var3);
                                            boolean zI3 = b33Var3.i(tr7Var2);
                                            Object objP3 = b33Var3.P();
                                            if (zI3 || objP3 == zh0Var) {
                                                objP3 = new zr7(tr7Var2, (byte) 5);
                                                b33Var3.k0(objP3);
                                            }
                                            ps7.b(strI3, (f13) objP3, b33Var3, 0);
                                            break;
                                        }
                                    default:
                                        o94Var.getClass();
                                        b33 b33Var4 = (b33) lf1Var;
                                        if (!b33Var4.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var4.V();
                                            break;
                                        } else {
                                            String strI4 = un9.i(R.string.search_device_playlists, b33Var4);
                                            boolean zI4 = b33Var4.i(tr7Var2);
                                            Object objP4 = b33Var4.P();
                                            if (zI4 || objP4 == zh0Var) {
                                                objP4 = new zr7(tr7Var2, (byte) 3);
                                                b33Var4.k0(objP4);
                                            }
                                            ps7.b(strI4, (f13) objP4, b33Var4, 0);
                                            break;
                                        }
                                }
                                return dj9Var3;
                            }
                        }), 2);
                    }
                    List listM12 = i81.m1(list6, i);
                    lb4Var.c0(listM12.size(), new ls7(new vo7((byte) 29), listM12, (byte) 0), new ls7(new fs7((byte) 0), listM12, (byte) 1), new ce1(802480018, true, new xc(listM12, ny3Var2, (byte) 2)));
                }
                if ((z || p12Var == p12.h0) && !list5.isEmpty()) {
                    if (z) {
                        b = 2;
                        r13 = 1;
                        lb4.b0(lb4Var, "hr", new ce1(425534271, true, new x13() { // from class: es7
                            @Override // defpackage.x13
                            public final Object d(Object obj9, Object obj10, Object obj11) {
                                byte b52 = b;
                                dj9 dj9Var3 = dj9.a;
                                zh0 zh0Var = kf1.a;
                                tr7 tr7Var2 = tr7Var;
                                o94 o94Var = (o94) obj9;
                                lf1 lf1Var = (lf1) obj10;
                                int iIntValue = ((Integer) obj11).intValue();
                                switch (b52) {
                                    case 0:
                                        o94Var.getClass();
                                        b33 b33Var = (b33) lf1Var;
                                        if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var.V();
                                            break;
                                        } else {
                                            String strI = un9.i(R.string.search_chip_songs, b33Var);
                                            boolean zI = b33Var.i(tr7Var2);
                                            Object objP = b33Var.P();
                                            if (zI || objP == zh0Var) {
                                                objP = new zr7(tr7Var2, (byte) 4);
                                                b33Var.k0(objP);
                                            }
                                            ps7.b(strI, (f13) objP, b33Var, 0);
                                            break;
                                        }
                                    case 1:
                                        o94Var.getClass();
                                        b33 b33Var2 = (b33) lf1Var;
                                        if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var2.V();
                                            break;
                                        } else {
                                            String strI2 = un9.i(R.string.search_chip_albums, b33Var2);
                                            boolean zI2 = b33Var2.i(tr7Var2);
                                            Object objP2 = b33Var2.P();
                                            if (zI2 || objP2 == zh0Var) {
                                                objP2 = new zr7(tr7Var2, (byte) 2);
                                                b33Var2.k0(objP2);
                                            }
                                            ps7.b(strI2, (f13) objP2, b33Var2, 0);
                                            break;
                                        }
                                    case 2:
                                        o94Var.getClass();
                                        b33 b33Var3 = (b33) lf1Var;
                                        if (!b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var3.V();
                                            break;
                                        } else {
                                            String strI3 = un9.i(R.string.search_chip_artists, b33Var3);
                                            boolean zI3 = b33Var3.i(tr7Var2);
                                            Object objP3 = b33Var3.P();
                                            if (zI3 || objP3 == zh0Var) {
                                                objP3 = new zr7(tr7Var2, (byte) 5);
                                                b33Var3.k0(objP3);
                                            }
                                            ps7.b(strI3, (f13) objP3, b33Var3, 0);
                                            break;
                                        }
                                    default:
                                        o94Var.getClass();
                                        b33 b33Var4 = (b33) lf1Var;
                                        if (!b33Var4.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var4.V();
                                            break;
                                        } else {
                                            String strI4 = un9.i(R.string.search_device_playlists, b33Var4);
                                            boolean zI4 = b33Var4.i(tr7Var2);
                                            Object objP4 = b33Var4.P();
                                            if (zI4 || objP4 == zh0Var) {
                                                objP4 = new zr7(tr7Var2, (byte) 3);
                                                b33Var4.k0(objP4);
                                            }
                                            ps7.b(strI4, (f13) objP4, b33Var4, 0);
                                            break;
                                        }
                                }
                                return dj9Var3;
                            }
                        }), 2);
                    } else {
                        b = 2;
                        r13 = 1;
                    }
                    List listM13 = i81.m1(list5, i);
                    lb4Var.c0(listM13.size(), new ls7(new fs7((byte) r13), listM13, b), new ls7(new fs7(b), listM13, (byte) 3), new ce1(802480018, r13, new xc(listM13, ny3Var2, (byte) 3)));
                }
                if ((z || p12Var == p12.i0) && !list4.isEmpty()) {
                    if (z) {
                        b2 = 3;
                        lb4.b0(lb4Var, "hp", new ce1(-575521600, true, new x13() { // from class: es7
                            @Override // defpackage.x13
                            public final Object d(Object obj9, Object obj10, Object obj11) {
                                byte b52 = b2;
                                dj9 dj9Var3 = dj9.a;
                                zh0 zh0Var = kf1.a;
                                tr7 tr7Var2 = tr7Var;
                                o94 o94Var = (o94) obj9;
                                lf1 lf1Var = (lf1) obj10;
                                int iIntValue = ((Integer) obj11).intValue();
                                switch (b52) {
                                    case 0:
                                        o94Var.getClass();
                                        b33 b33Var = (b33) lf1Var;
                                        if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var.V();
                                            break;
                                        } else {
                                            String strI = un9.i(R.string.search_chip_songs, b33Var);
                                            boolean zI = b33Var.i(tr7Var2);
                                            Object objP = b33Var.P();
                                            if (zI || objP == zh0Var) {
                                                objP = new zr7(tr7Var2, (byte) 4);
                                                b33Var.k0(objP);
                                            }
                                            ps7.b(strI, (f13) objP, b33Var, 0);
                                            break;
                                        }
                                    case 1:
                                        o94Var.getClass();
                                        b33 b33Var2 = (b33) lf1Var;
                                        if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var2.V();
                                            break;
                                        } else {
                                            String strI2 = un9.i(R.string.search_chip_albums, b33Var2);
                                            boolean zI2 = b33Var2.i(tr7Var2);
                                            Object objP2 = b33Var2.P();
                                            if (zI2 || objP2 == zh0Var) {
                                                objP2 = new zr7(tr7Var2, (byte) 2);
                                                b33Var2.k0(objP2);
                                            }
                                            ps7.b(strI2, (f13) objP2, b33Var2, 0);
                                            break;
                                        }
                                    case 2:
                                        o94Var.getClass();
                                        b33 b33Var3 = (b33) lf1Var;
                                        if (!b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var3.V();
                                            break;
                                        } else {
                                            String strI3 = un9.i(R.string.search_chip_artists, b33Var3);
                                            boolean zI3 = b33Var3.i(tr7Var2);
                                            Object objP3 = b33Var3.P();
                                            if (zI3 || objP3 == zh0Var) {
                                                objP3 = new zr7(tr7Var2, (byte) 5);
                                                b33Var3.k0(objP3);
                                            }
                                            ps7.b(strI3, (f13) objP3, b33Var3, 0);
                                            break;
                                        }
                                    default:
                                        o94Var.getClass();
                                        b33 b33Var4 = (b33) lf1Var;
                                        if (!b33Var4.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            b33Var4.V();
                                            break;
                                        } else {
                                            String strI4 = un9.i(R.string.search_device_playlists, b33Var4);
                                            boolean zI4 = b33Var4.i(tr7Var2);
                                            Object objP4 = b33Var4.P();
                                            if (zI4 || objP4 == zh0Var) {
                                                objP4 = new zr7(tr7Var2, (byte) 3);
                                                b33Var4.k0(objP4);
                                            }
                                            ps7.b(strI4, (f13) objP4, b33Var4, 0);
                                            break;
                                        }
                                }
                                return dj9Var3;
                            }
                        }), 2);
                    } else {
                        b2 = 3;
                    }
                    List listM14 = i81.m1(list4, i);
                    lb4Var.c0(listM14.size(), new ls7(new fs7(b2), listM14, (byte) 4), new vv4(listM14, (byte) 14), new ce1(802480018, true, new lr6(listM14, ny3Var2, wp7Var, (byte) 5)));
                    break;
                }
                break;
            case 6:
                g48 g48Var = (g48) obj8;
                im1 im1Var2 = (im1) obj7;
                zq5 zq5Var10 = (zq5) obj6;
                bq bqVar3 = (bq) obj5;
                Context context3 = (Context) obj4;
                wp7 wp7Var4 = (wp7) obj3;
                zq5 zq5Var11 = (zq5) obj2;
                t5 t5Var = (t5) obj;
                t5Var.getClass();
                String str = t5Var.i;
                if (!t5Var.e && str != null) {
                    zq5Var10.setValue(k48.a);
                    WebView webView = (WebView) zq5Var11.getValue();
                    if (webView != null) {
                        webView.loadUrl(str);
                        break;
                    }
                } else {
                    pu0 pu0Var = g48Var.b;
                    zq5Var10.setValue(i48.a);
                    rr5.Y(im1Var2, null, null, new v20(bqVar3, pu0Var, t5Var, context3, wp7Var4, zq5Var11, zq5Var10, null, (byte) 3), 3);
                    break;
                }
                break;
            default:
                pj8 pj8Var = (pj8) obj7;
                k76 k76Var = (k76) obj6;
                im1 im1Var3 = (im1) obj5;
                bq bqVar4 = (bq) obj4;
                l0 l0Var = (l0) obj3;
                pj8 pj8Var2 = (pj8) obj2;
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                lb4.b0(lb4Var2, "buttons", new ce1(-1269212140, true, new yf0(obj8, (byte) 28)), 2);
                List list7 = ((x19) pj8Var.getValue()).a;
                if (list7 != null || ((x19) pj8Var.getValue()).c != null) {
                    if ((list7 == null || list7.isEmpty()) && ((x19) pj8Var.getValue()).c != null && ((x19) pj8Var.getValue()).c != gb8.h0) {
                        lb4.b0(lb4Var2, "problem", new ce1(-1761559435, true, new zk8(k76Var, im1Var3, bqVar4, pj8Var, (byte) 2)), 2);
                        break;
                    } else if (list7 != null && !list7.isEmpty()) {
                        if (((x19) pj8Var.getValue()).c == gb8.X || ((x19) pj8Var.getValue()).c == gb8.Y) {
                            lb4.b0(lb4Var2, "stale", new ce1(-836060496, true, new vm3(k76Var, (byte) 7)), 2);
                        }
                        lb4.b0(lb4Var2, "gap", rr5.w, 2);
                        lb4Var2.c0(list7.size(), new ls7(new mu8((byte) 21), list7, (byte) 28), new r29(list7, (byte) 0), new ce1(802480018, true, new lr6(list7, l0Var, pj8Var2, (byte) 9)));
                        break;
                    } else {
                        lb4.b0(lb4Var2, "empty", new ce1(660194324, true, new vm3(k76Var, (byte) 6)), 2);
                        break;
                    }
                } else {
                    lb4.b0(lb4Var2, "loading", rr5.v, 2);
                    break;
                }
                break;
        }
        return dj9Var2;
    }

    public /* synthetic */ mv3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = obj5;
        this.k0 = obj6;
        this.l0 = obj7;
    }
}

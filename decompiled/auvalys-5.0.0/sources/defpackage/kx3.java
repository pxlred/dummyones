package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kx3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ kx3(aj0 aj0Var, Context context, im1 im1Var, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3) {
        this.X = (byte) 8;
        this.Z = aj0Var;
        this.h0 = context;
        this.i0 = im1Var;
        this.j0 = zq5Var;
        this.k0 = zq5Var2;
        this.Y = zq5Var3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v55 */
    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        String strJ;
        int i;
        int i2;
        ?? r4;
        aj0 aj0Var;
        String strJ2;
        int i3;
        byte b = this.X;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        ek1 ek1Var = null;
        Object obj3 = kf1.a;
        dj9 dj9Var = dj9.a;
        byte b2 = 2;
        Object obj4 = this.k0;
        Object obj5 = this.j0;
        Object obj6 = this.i0;
        Object obj7 = this.h0;
        Object obj8 = this.Z;
        Object obj9 = this.Y;
        switch (b) {
            case 0:
                ew3 ew3Var = (ew3) obj9;
                aj0 aj0Var2 = (aj0) obj8;
                Context context = (Context) obj7;
                im1 im1Var = (im1) obj6;
                zq5 zq5Var = (zq5) obj5;
                zq5 zq5Var2 = (zq5) obj4;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                byte b3 = 1;
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    String strI = un9.i(R.string.island_place_sub, b33Var);
                    hl3 hl3VarK = l80.K(null, "island");
                    Object objP = b33Var.P();
                    if (objP == obj3) {
                        objP = new ay3(zq5Var, b3);
                        b33Var.k0(objP);
                    }
                    am7.a(R.string.island_place, strI, hl3VarK, false, null, null, (f13) objP, b33Var, 100663296, 248);
                    float f = ew3Var.O;
                    if (Math.abs(f) < 0.005f) {
                        strJ = um2.h(b33Var, 1889428600, R.string.island_center, b33Var, false);
                    } else if (f < 0.0f) {
                        b33Var.b0(1889430935);
                        strJ = un9.j(R.string.island_left_pct, new Object[]{Integer.valueOf(k75.m0((-f) * 100.0f))}, b33Var);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(1889434071);
                        strJ = un9.j(R.string.island_right_pct, new Object[]{Integer.valueOf(k75.m0(f * 100.0f))}, b33Var);
                        b33Var.q(false);
                    }
                    String str = strJ;
                    float f2 = ew3Var.O;
                    x31 x31Var = new x31(-1.0f, 1.0f);
                    hl3 hl3VarK2 = l80.K(null, "drag");
                    boolean zI = b33Var.i(ew3Var);
                    Object objP2 = b33Var.P();
                    if (zI || objP2 == obj3) {
                        objP2 = new zx3(ew3Var, zq5Var2, (byte) 5);
                        b33Var.k0(objP2);
                    }
                    h13 h13Var = (h13) objP2;
                    boolean zI2 = b33Var.i(aj0Var2);
                    Object objP3 = b33Var.P();
                    if (zI2 || objP3 == obj3) {
                        objP3 = new wx3(aj0Var2, zq5Var2, (byte) 5);
                        b33Var.k0(objP3);
                    }
                    ky3.m(R.string.island_horizontal, f2, x31Var, 0, str, null, hl3VarK2, h13Var, (h13) objP3, b33Var, 3072);
                    float f3 = ew3Var.P;
                    x31 x31Var2 = new x31(-80.0f, 80.0f);
                    String strJ3 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f3))}, b33Var);
                    hl3 hl3VarK3 = l80.K(null, "drag");
                    boolean zI3 = b33Var.i(ew3Var);
                    Object objP4 = b33Var.P();
                    byte b4 = 6;
                    if (zI3 || objP4 == obj3) {
                        objP4 = new zx3(ew3Var, zq5Var2, b4);
                        b33Var.k0(objP4);
                    }
                    h13 h13Var2 = (h13) objP4;
                    boolean zI4 = b33Var.i(aj0Var2);
                    Object objP5 = b33Var.P();
                    if (zI4 || objP5 == obj3) {
                        objP5 = new wx3(aj0Var2, zq5Var2, b4);
                        b33Var.k0(objP5);
                    }
                    ky3.m(R.string.island_shift, f3, x31Var2, 0, strJ3, null, hl3VarK3, h13Var2, (h13) objP5, b33Var, 3072);
                    float f4 = ew3Var.Q;
                    float f5 = (f4 / (f4 <= 0.0f ? 120.0f : 1400.0f)) + 0.5f;
                    x31 x31Var3 = new x31(0.0f, 1.0f);
                    String strJ4 = un9.j(R.string.island_dp, new Object[]{Integer.valueOf(k75.m0(f4))}, b33Var);
                    hl3 hl3VarK4 = l80.K(null, "tune");
                    boolean zI5 = b33Var.i(ew3Var);
                    Object objP6 = b33Var.P();
                    byte b5 = 7;
                    if (zI5 || objP6 == obj3) {
                        objP6 = new zx3(ew3Var, zq5Var2, b5);
                        b33Var.k0(objP6);
                    }
                    h13 h13Var3 = (h13) objP6;
                    boolean zI6 = b33Var.i(aj0Var2);
                    Object objP7 = b33Var.P();
                    if (zI6 || objP7 == obj3) {
                        objP7 = new wx3(aj0Var2, zq5Var2, b5);
                        b33Var.k0(objP7);
                    }
                    ky3.m(R.string.island_distance, f5, x31Var3, 0, strJ4, null, hl3VarK4, h13Var3, (h13) objP7, b33Var, 3072);
                    List listZ = r55.Z(Float.valueOf(0.85f), Float.valueOf(1.0f), Float.valueOf(1.15f));
                    Iterator it = listZ.iterator();
                    int i4 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                        } else if (Math.abs(((Number) it.next()).floatValue() - ew3Var.T) < 0.01f) {
                            i = i4;
                        } else {
                            i4++;
                        }
                    }
                    if (i < 0) {
                        i = 1;
                    }
                    String strI2 = un9.i(((Number) r55.Z(Integer.valueOf(R.string.island_size_small), Integer.valueOf(R.string.island_size_normal), Integer.valueOf(R.string.island_size_large)).get(i)).intValue(), b33Var);
                    float f6 = i;
                    x31 x31Var4 = new x31(0.0f, 2.0f);
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(null, "island");
                    boolean zI7 = b33Var.i(ew3Var);
                    Object objP8 = b33Var.P();
                    if (zI7 || objP8 == obj3) {
                        objP8 = new xx3(ew3Var, listZ, zq5Var2, (byte) 1);
                        b33Var.k0(objP8);
                    }
                    h13 h13Var4 = (h13) objP8;
                    boolean zI8 = b33Var.i(aj0Var2);
                    Object objP9 = b33Var.P();
                    if (zI8 || objP9 == obj3) {
                        objP9 = new yx3(listZ, aj0Var2, zq5Var2, (byte) 1);
                        b33Var.k0(objP9);
                    }
                    ky3.m(R.string.island_size, f6, x31Var4, 1, strI2, null, hl3VarF, h13Var4, (h13) objP9, b33Var, 3072);
                    String strI3 = un9.i(R.string.island_fit_front_camera_sub, b33Var);
                    hl3 hl3VarF2 = wl1.f(null, "island");
                    boolean zI9 = b33Var.i(context) | b33Var.i(aj0Var2) | b33Var.i(ew3Var);
                    Object objP10 = b33Var.P();
                    if (zI9 || objP10 == obj3) {
                        objP10 = new eb((Object) context, (Object) aj0Var2, (Object) ew3Var, (byte) 27);
                        b33Var.k0(objP10);
                    }
                    am7.a(R.string.island_fit_front_camera, strI3, hl3VarF2, false, null, null, (f13) objP10, b33Var, 0, 248);
                    String strI4 = un9.i(R.string.island_reset_position_sub, b33Var);
                    hl3 hl3VarF3 = wl1.f(null, "restore");
                    boolean zI10 = b33Var.i(im1Var) | b33Var.i(aj0Var2);
                    Object objP11 = b33Var.P();
                    if (zI10 || objP11 == obj3) {
                        objP11 = new cy3(im1Var, aj0Var2, (byte) 0);
                        b33Var.k0(objP11);
                    }
                    am7.a(R.string.island_reset_position, strI4, hl3VarF3, false, null, null, (f13) objP11, b33Var, 0, 248);
                    break;
                }
            case 1:
                fk6 fk6Var = (fk6) obj9;
                ArrayList arrayList = (ArrayList) obj8;
                File file = (File) obj7;
                pj8 pj8Var = (pj8) obj6;
                bq bqVar = (bq) obj5;
                f13 f13Var = (f13) obj4;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    kz7.n(rw.Y(-1797899079, new z6((Object) file, (Object) fk6Var, (Object) pj8Var, (byte) 13), b33Var2), fk6Var.b, un9.h(R.plurals.library_n_songs, arrayList.size(), new Object[]{Integer.valueOf(arrayList.size())}, b33Var2), 0.0f, rw.Y(2059870484, new t4((Object) fk6Var, (Object) bqVar, (Object) f13Var, (byte) 22), b33Var2), b33Var2, 24582, 8);
                    break;
                }
            case 2:
                u55 u55Var = (u55) obj9;
                bq bqVar2 = (bq) obj8;
                wp7 wp7Var = (wp7) obj7;
                fk6 fk6Var2 = (fk6) obj6;
                f13 f13Var2 = (f13) obj4;
                zq5 zq5Var3 = (zq5) obj5;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, 0);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    ll5 ll5VarB = bi1.B(b33Var3, il5Var);
                    ff1.l.getClass();
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, t.O0, ka1VarA);
                    nl8.B(b33Var3, t.N0, sb6VarM);
                    nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var3);
                    nl8.B(b33Var3, t.M0, ll5VarB);
                    boolean zI11 = b33Var3.i(u55Var);
                    Object objP12 = b33Var3.P();
                    if (zI11 || objP12 == obj3) {
                        objP12 = new wh2(u55Var, zq5Var3, b2);
                        b33Var3.k0(objP12);
                    }
                    eh9.K((f13) objP12, null, false, null, null, null, y76.d, b33Var3, 805306368, 510);
                    boolean zI12 = b33Var3.i(bqVar2) | b33Var3.i(wp7Var) | b33Var3.i(fk6Var2) | b33Var3.g(f13Var2);
                    Object objP13 = b33Var3.P();
                    if (zI12 || objP13 == obj3) {
                        objP13 = new y40((Object) bqVar2, (Object) f13Var2, (Object) wp7Var, (Object) fk6Var2, (byte) 24);
                        b33Var3.k0(objP13);
                    }
                    eh9.K((f13) objP13, null, false, null, null, null, y76.e, b33Var3, 805306368, 510);
                    b33Var3.q(true);
                    break;
                }
            case 3:
                yz7 yz7Var = (yz7) obj9;
                aj0 aj0Var3 = (aj0) obj8;
                pj8 pj8Var2 = (pj8) obj7;
                zq5 zq5Var4 = (zq5) obj5;
                zq5 zq5Var5 = (zq5) obj4;
                pj8 pj8Var3 = (pj8) obj6;
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    hl3 hl3VarK5 = l80.K(null, "contrast");
                    boolean zI13 = b33Var4.i(yz7Var);
                    Object objP14 = b33Var4.P();
                    if (zI13 || objP14 == obj3) {
                        objP14 = new s(yz7Var, (byte) 1);
                        b33Var4.k0(objP14);
                    }
                    am7.a(R.string.look_page_theme, null, hl3VarK5, false, null, null, (f13) objP14, b33Var4, 0, 250);
                    du6 du6Var = cz4.g;
                    rf4 rf4Var = new rf4(b);
                    hl3 hl3VarK6 = l80.K(null, "palette");
                    boolean zI14 = b33Var4.i(aj0Var3);
                    Object objP15 = b33Var4.P();
                    if (zI14 || objP15 == obj3) {
                        objP15 = new wx3(aj0Var3, zq5Var4, (byte) 16);
                        b33Var4.k0(objP15);
                    }
                    am7.c(aj0Var3, du6Var, R.string.look_color, x81.i0, rf4Var, hl3VarK6, false, false, null, (h13) objP15, b33Var4, 0, 1984);
                    if (((Boolean) zq5Var4.getValue()).booleanValue()) {
                        b33Var4.b0(-1463917588);
                        boolean zI15 = b33Var4.i(yz7Var);
                        Object objP16 = b33Var4.P();
                        if (zI15 || objP16 == obj3) {
                            objP16 = new vs4(yz7Var, zq5Var4, ek1Var, (byte) 4);
                            b33Var4.k0(objP16);
                        }
                        mj7.W(b33Var4, (v13) objP16, dj9Var);
                        b33Var4.q(false);
                    } else {
                        b33Var4.b0(-1463664845);
                        b33Var4.q(false);
                    }
                    du6 du6Var2 = cz4.a;
                    List listZ2 = r55.Z(e42.X, e42.Y);
                    rf4 rf4Var2 = new rf4((byte) 9);
                    hl3 hl3VarK7 = l80.K(null, "layers");
                    boolean zG = b33Var4.g(pj8Var2) | b33Var4.i(aj0Var3);
                    Object objP17 = b33Var4.P();
                    if (zG || objP17 == obj3) {
                        objP17 = new yy4(aj0Var3, pj8Var2, (byte) 0);
                        b33Var4.k0(objP17);
                    }
                    am7.c(aj0Var3, du6Var2, R.string.look_display_style, listZ2, rf4Var2, hl3VarK7, false, false, null, (h13) objP17, b33Var4, 3072, 1984);
                    am7.c(aj0Var3, cz4.b, R.string.look_icon_style, r55.Z(gi3.X, gi3.Y, gi3.Z), new rf4((byte) 10), l80.K(null, "grid"), false, false, null, null, b33Var4, 3072, 4032);
                    am7.m(aj0Var3, cz4.e, R.string.look_ios_motion, null, l80.K(null, "graphic_eq"), false, false, null, false, null, b33Var4, 0, 8168);
                    boolean zI16 = b33Var4.i(yz7Var);
                    Object objP18 = b33Var4.P();
                    if (zI16 || objP18 == obj3) {
                        objP18 = new s(yz7Var, (byte) 2);
                        b33Var4.k0(objP18);
                    }
                    n72.c((f13) objP18, b33Var4, 0);
                    String strI5 = un9.i(R.string.look_density, b33Var4);
                    hl3 hl3VarK8 = l80.K(null, "scale");
                    Object objP19 = b33Var4.P();
                    if (objP19 == obj3) {
                        objP19 = new yv4(zq5Var5, (byte) 5);
                        b33Var4.k0(objP19);
                    }
                    f13 f13Var3 = (f13) objP19;
                    zy4 zy4Var = zy4.a;
                    qi9 qi9Var = (qi9) pj8Var3.getValue();
                    qi9Var.getClass();
                    switch (qi9Var.ordinal()) {
                        case 0:
                            i2 = R.string.look_density_large;
                            break;
                        case 1:
                            i2 = R.string.look_density_slightly_large;
                            break;
                        case 2:
                            i2 = R.string.look_density_native;
                            break;
                        case 3:
                            i2 = R.string.look_density_slightly_compact;
                            break;
                        case 4:
                            i2 = R.string.look_density_compact;
                            break;
                        case 5:
                            i2 = R.string.look_density_very_compact;
                            break;
                        case 6:
                            i2 = R.string.look_density_ultra_compact;
                            break;
                        default:
                            k91.d();
                            break;
                    }
                    am7.i(strI5, null, hl3VarK8, false, f13Var3, un9.i(i2, b33Var4), null, null, 0, 0, 0L, false, null, b33Var4, 24576, 0, 65450);
                } else {
                    b33Var4.V();
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((js5) obj9).i((wp7) obj8, (e56) obj7, (String) obj6, (ArrayList) obj5, (f13) obj4, (lf1) obj, o42.t0(221241));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ((js5) obj9).j((wp7) obj8, (fk6) obj7, (ArrayList) obj6, (f13) obj5, (f13) obj4, (lf1) obj, o42.t0(199689));
                break;
            case 6:
                Boolean bool = (Boolean) obj9;
                h13 h13Var5 = (h13) obj8;
                f13 f13Var4 = (f13) obj7;
                oc9 oc9Var = (oc9) obj6;
                ny3 ny3Var = (ny3) obj4;
                zq5 zq5Var6 = (zq5) obj5;
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    b33Var5.V();
                    break;
                } else if (bool == null) {
                    b33Var5.b0(548757214);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode2 = Long.hashCode(b33Var5.U);
                    sb6 sb6VarM2 = b33Var5.m();
                    ll5 ll5VarB2 = bi1.B(b33Var5, il5Var);
                    ff1.l.getClass();
                    b33Var5.e0();
                    if (b33Var5.T) {
                        b33Var5.l(do3Var);
                    } else {
                        b33Var5.n0();
                    }
                    nl8.B(b33Var5, t.O0, b85VarC);
                    nl8.B(b33Var5, t.N0, sb6VarM2);
                    nl8.B(b33Var5, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var5);
                    nl8.B(b33Var5, t.M0, ll5VarB2);
                    boolean zI17 = b33Var5.i(oc9Var);
                    Object objP20 = b33Var5.P();
                    if (zI17 || objP20 == obj3) {
                        objP20 = new nb1(oc9Var, zq5Var6, (byte) 2);
                        b33Var5.k0(objP20);
                    }
                    gf8.s(0, b33Var5, (f13) objP20, false);
                    boolean zBooleanValue = ((Boolean) zq5Var6.getValue()).booleanValue();
                    Object objP21 = b33Var5.P();
                    if (objP21 == obj3) {
                        objP21 = new o56(zq5Var6, (byte) 1);
                        b33Var5.k0(objP21);
                    }
                    nc1.k(zBooleanValue, (f13) objP21, oc9Var, ny3Var, b33Var5, 48);
                    b33Var5.q(true);
                    b33Var5.q(false);
                    break;
                } else {
                    b33Var5.b0(548668275);
                    boolean zBooleanValue2 = bool.booleanValue();
                    if (h13Var5 == null) {
                        b33Var5.b0(548716821);
                        boolean zG2 = b33Var5.g(f13Var4);
                        Object objP22 = b33Var5.P();
                        if (zG2 || objP22 == obj3) {
                            objP22 = new m60(f13Var4, (byte) 15);
                            b33Var5.k0(objP22);
                        }
                        h13Var5 = (h13) objP22;
                        r4 = 0;
                    } else {
                        r4 = 0;
                        b33Var5.b0(-1644867815);
                    }
                    b33Var5.q(r4);
                    a66.m(zBooleanValue2, h13Var5, b33Var5, r4);
                    b33Var5.q(r4);
                    break;
                }
            case 7:
                ((Integer) obj2).getClass();
                gb6.d((ib6) obj9, (g39) obj8, (c39) obj7, (h13) obj6, (f13) obj5, (f13) obj4, (lf1) obj, o42.t0(224641));
                break;
            case 8:
                aj0 aj0Var4 = (aj0) obj8;
                Context context2 = (Context) obj7;
                im1 im1Var2 = (im1) obj6;
                zq5 zq5Var7 = (zq5) obj5;
                zq5 zq5Var8 = (zq5) obj4;
                zq5 zq5Var9 = (zq5) obj9;
                lf1 lf1Var6 = (lf1) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    b33Var6.V();
                    break;
                } else {
                    du6 du6Var3 = r62.d;
                    e86 e86Var2 = di3.a;
                    hl3 hl3VarF4 = wl1.f(null, "manage_search");
                    List list = r62.f;
                    long j = ((q68) zq5Var7.getValue()).c;
                    boolean zI18 = b33Var6.i(aj0Var4) | b33Var6.i(context2) | b33Var6.i(im1Var2);
                    Object objP23 = b33Var6.P();
                    if (zI18 || objP23 == obj3) {
                        objP23 = new aa(aj0Var4, context2, im1Var2, zq5Var7, zq5Var8);
                        aj0Var = aj0Var4;
                        b33Var6.k0(objP23);
                    } else {
                        aj0Var = aj0Var4;
                    }
                    ym8.b(aj0Var, du6Var3, R.string.downloads_image_max, hl3VarF4, list, j, true, (h13) objP23, b33Var6, 1572864);
                    hl3 hl3VarG = wl1.g("clear_all", "clear_all");
                    Object objP24 = b33Var6.P();
                    if (objP24 == obj3) {
                        objP24 = new y68(zq5Var9, (byte) 27);
                        b33Var6.k0(objP24);
                    }
                    am7.a(R.string.downloads_image_clear, null, hl3VarG, false, null, null, (f13) objP24, b33Var6, 100663296, 250);
                    break;
                }
            case 9:
                k76 k76Var = (k76) obj9;
                dh9 dh9Var = (dh9) obj8;
                ez4 ez4Var = (ez4) obj7;
                Object obj10 = (j46) obj6;
                ce1 ce1Var = (ce1) obj5;
                pj8 pj8Var4 = (pj8) obj4;
                lf1 lf1Var7 = (lf1) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                b33 b33Var7 = (b33) lf1Var7;
                if (!b33Var7.S(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    b33Var7.V();
                    break;
                } else {
                    zz6 zz6VarA = i89.a.a(k76Var);
                    zz6 zz6VarA2 = i89.b.a(dh9Var);
                    zz6 zz6VarA3 = i89.c.a(ez4Var);
                    ng1 ng1Var = k46.a;
                    if (((Boolean) pj8Var4.getValue()).booleanValue()) {
                        obj10 = lm7.a;
                    }
                    st3.e(new zz6[]{zz6VarA, zz6VarA2, zz6VarA3, ng1Var.a(obj10)}, ce1Var, b33Var7, 0);
                    break;
                }
            default:
                String str2 = (String) obj9;
                String str3 = (String) obj8;
                ye9 ye9Var = (ye9) obj7;
                String str4 = (String) obj6;
                zq5 zq5Var10 = (zq5) obj5;
                pj8 pj8Var5 = (pj8) obj4;
                lf1 lf1Var8 = (lf1) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                b33 b33Var8 = (b33) lf1Var8;
                if (b33Var8.S(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    if (rp8.e0(str2)) {
                        strJ2 = str3;
                    } else {
                        int length = str2.length();
                        strJ2 = zp8.J(length <= 8 ? length : (byte) 8, "•");
                    }
                    if (ye9Var.i0 == xe9.X) {
                        b33Var8.b0(-908831917);
                        String strI6 = un9.i(R.string.lyrics_tr_ready, b33Var8);
                        String strI7 = un9.i(R.string.lyrics_tr_google_ready, b33Var8);
                        e86 e86Var3 = di3.a;
                        am7.e(strI6, strI7, wl1.f(null, "check"), null, false, b33Var8, 0, 24);
                        b33Var8.q(false);
                    } else if (ye9Var == ye9.m0) {
                        b33Var8.b0(1891156115);
                        String strI8 = un9.i(R.string.lyrics_tr_deepl_key, b33Var8);
                        e86 e86Var4 = di3.a;
                        hl3 hl3VarF5 = wl1.f(null, "key");
                        Object objP25 = b33Var8.P();
                        if (objP25 == obj3) {
                            objP25 = new xm8(zq5Var10, (byte) 25);
                            b33Var8.k0(objP25);
                        }
                        am7.i(strI8, null, hl3VarF5, false, (f13) objP25, strJ2, null, null, 0, 0, 0L, false, null, b33Var8, 24576, 0, 65450);
                        String strI9 = un9.i(R.string.lyrics_tr_formality, b33Var8);
                        hl3 hl3VarF6 = wl1.f(null, "tune");
                        Object objP26 = b33Var8.P();
                        if (objP26 == obj3) {
                            objP26 = new xm8(zq5Var10, (byte) 26);
                            b33Var8.k0(objP26);
                        }
                        f13 f13Var5 = (f13) objP26;
                        int iOrdinal = ((bu1) pj8Var5.getValue()).ordinal();
                        if (iOrdinal == 0) {
                            i3 = R.string.lyrics_tr_formality_default;
                        } else if (iOrdinal == 1) {
                            i3 = R.string.lyrics_tr_formality_more;
                        } else if (iOrdinal != 2) {
                            k91.d();
                            break;
                        } else {
                            i3 = R.string.lyrics_tr_formality_less;
                        }
                        am7.i(strI9, null, hl3VarF6, false, f13Var5, un9.i(i3, b33Var8), null, null, 0, 0, 0L, false, null, b33Var8, 24576, 0, 65450);
                        b33Var8.q(false);
                    } else {
                        b33Var8.b0(1891510600);
                        String strI10 = un9.i(R.string.lyrics_tr_key, b33Var8);
                        e86 e86Var5 = di3.a;
                        hl3 hl3VarF7 = wl1.f(null, "key");
                        Object objP27 = b33Var8.P();
                        if (objP27 == obj3) {
                            objP27 = new xm8(zq5Var10, (byte) 27);
                            b33Var8.k0(objP27);
                        }
                        am7.i(strI10, null, hl3VarF7, false, (f13) objP27, strJ2, null, null, 0, 0, 0L, false, null, b33Var8, 24576, 0, 65450);
                        String strI11 = un9.i(R.string.lyrics_tr_model, b33Var8);
                        String str5 = rp8.e0(str4) ? str3 : str4;
                        hl3 hl3VarF8 = wl1.f(null, "discover_tune");
                        Object objP28 = b33Var8.P();
                        if (objP28 == obj3) {
                            objP28 = new xm8(zq5Var10, (byte) 28);
                            b33Var8.k0(objP28);
                        }
                        am7.i(strI11, str5, hl3VarF8, false, (f13) objP28, null, null, null, 0, 0, 0L, false, null, b33Var8, 24576, 0, 65512);
                        b33Var8.q(false);
                    }
                } else {
                    b33Var8.V();
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ kx3(yz7 yz7Var, aj0 aj0Var, pj8 pj8Var, zq5 zq5Var, zq5 zq5Var2, pj8 pj8Var2) {
        this.X = (byte) 3;
        this.Y = yz7Var;
        this.Z = aj0Var;
        this.h0 = pj8Var;
        this.j0 = zq5Var;
        this.k0 = zq5Var2;
        this.i0 = pj8Var2;
    }

    public /* synthetic */ kx3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = obj5;
        this.k0 = f13Var;
    }

    public /* synthetic */ kx3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.k0 = obj5;
        this.j0 = zq5Var;
    }

    public /* synthetic */ kx3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = obj5;
        this.k0 = obj6;
    }
}

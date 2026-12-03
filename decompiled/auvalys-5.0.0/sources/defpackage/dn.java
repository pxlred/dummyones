package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dn implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;

    public /* synthetic */ dn(zf2 zf2Var, ik7 ik7Var, aj0 aj0Var, ny3 ny3Var, h13 h13Var, h13 h13Var2, f13 f13Var, z46 z46Var, String str, wp7 wp7Var, int i) {
        this.X = (byte) 1;
        this.h0 = zf2Var;
        this.i0 = ik7Var;
        this.j0 = aj0Var;
        this.k0 = ny3Var;
        this.Y = h13Var;
        this.Z = h13Var2;
        this.l0 = f13Var;
        this.m0 = z46Var;
        this.n0 = str;
        this.o0 = wp7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x036a  */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        byte b;
        Integer num;
        Object obj3;
        dj9 dj9Var;
        zq5 zq5Var;
        zq5 zq5Var2;
        int size;
        zq5 zq5Var3;
        ce1 ce1Var;
        ce1 ce1VarY;
        zq5 zq5Var4;
        boolean z;
        String strConcat;
        ce1 ce1Var2;
        String str;
        String strJ;
        String strJ2;
        String strJ3;
        int i;
        int i2;
        String strH;
        byte b2 = this.X;
        Object obj4 = kf1.a;
        Object obj5 = this.h0;
        dj9 dj9Var2 = dj9.a;
        Object obj6 = this.o0;
        Object obj7 = this.n0;
        Object obj8 = this.Z;
        Object obj9 = this.Y;
        Object obj10 = this.m0;
        Object obj11 = this.l0;
        Object obj12 = this.k0;
        Object obj13 = this.j0;
        Object obj14 = this.i0;
        switch (b2) {
            case 0:
                oe9 oe9Var = (oe9) obj13;
                tp5 tp5Var = (tp5) obj12;
                r98 r98Var = (r98) obj11;
                ta6 ta6Var = (ta6) obj10;
                h13 h13Var = (h13) obj9;
                pn pnVar = (pn) obj7;
                h13 h13Var2 = (h13) obj8;
                ce1 ce1Var3 = (ce1) obj6;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e86 e86Var = oe9Var.e;
                    e86 e86Var2 = oe9Var.d;
                    Object value = e86Var.getValue();
                    Object obj15 = this.h0;
                    boolean zH = b33Var.h(tt3.o0(obj15, value));
                    Object objP = b33Var.P();
                    if (zH || objP == obj4) {
                        objP = (!tt3.o0(obj15, e86Var.getValue()) || ta6Var == null) ? (tt3.o0(obj15, oe9Var.f().b()) || tt3.o0(obj15, oe9Var.f().d())) ? (pj1) h13Var.b(pnVar) : (pj1) h13Var.b(new ta6(pnVar, oe9Var.f().b(), obj15)) : (pj1) h13Var.b(ta6Var);
                        b33Var.k0(objP);
                    }
                    pj1 pj1Var = (pj1) objP;
                    boolean zH2 = b33Var.h(tt3.o0(oe9Var.f().d(), obj15)) | b33Var.h(tt3.o0(obj15, e86Var.getValue()));
                    Object objP2 = b33Var.P();
                    if (zH2 || objP2 == obj4) {
                        objP2 = (tt3.o0(oe9Var.f().d(), obj15) || (tt3.o0(obj15, e86Var.getValue()) && ta6Var != null)) ? zj2.b : (tt3.o0(obj15, oe9Var.f().b()) || tt3.o0(obj15, oe9Var.f().d())) ? ((pj1) h13Var.b(pnVar)).b : ((pj1) h13Var.b(new ta6(pnVar, obj15, oe9Var.f().b()))).b;
                        b33Var.k0(objP2);
                    }
                    zj2 zj2Var = (zj2) objP2;
                    Object objP3 = b33Var.P();
                    if (objP3 == obj4) {
                        objP3 = new kn(tt3.o0(obj15, e86Var2.getValue()));
                        b33Var.k0(objP3);
                    }
                    kn knVar = (kn) objP3;
                    vf2 vf2Var = pj1Var.a;
                    q5a q5aVar = new q5a(pj1Var.c.h(), obj15);
                    knVar.b.setValue(Boolean.valueOf(tt3.o0(obj15, e86Var2.getValue())));
                    Object objB = h13Var2.b(obj15);
                    knVar.c.setValue(Boolean.valueOf((obj14 == null || !tt3.o0(objB, h13Var2.b(obj14)) || tt3.o0(objB, h13Var2.b(e86Var2.getValue())) || tt3.o0(objB, h13Var2.b(oe9Var.c()))) ? false : true));
                    ll5 ll5VarC = q5aVar.c(knVar);
                    r24 r24Var = tp5Var != null ? tt3.o0(obj15, e86Var.getValue()) ? tp5Var.a : tt3.o0(obj15, e86Var2.getValue()) ? tp5Var.b : null : null;
                    boolean zI = b33Var.i(obj15);
                    Object objP4 = b33Var.P();
                    if (zI || objP4 == obj4) {
                        b = 0;
                        objP4 = new fn(obj15, b);
                        b33Var.k0(objP4);
                    } else {
                        b = 0;
                    }
                    h13 h13Var3 = (h13) objP4;
                    boolean zG = b33Var.g(zj2Var);
                    Object objP5 = b33Var.P();
                    if (zG || objP5 == obj4) {
                        objP5 = new w0(zj2Var, (byte) 3);
                        b33Var.k0(objP5);
                    }
                    mj7.F(oe9Var, h13Var3, ll5VarC, vf2Var, zj2Var, (v13) objP5, r24Var, b, rw.Y(-519005224, new la4(obj15, (Object) r98Var, (Object) pnVar, (Object) ce1Var3, (byte) 1), b33Var), b33Var, 805306368, 64);
                    break;
                } else {
                    b33Var.V();
                    break;
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                kz7.b((zf2) obj5, (ik7) obj14, (aj0) obj13, (ny3) obj12, (h13) obj9, (h13) obj8, (f13) obj11, (z46) obj10, (String) obj7, (wp7) obj6, (lf1) obj, o42.t0(1073741833));
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj5;
                wp7 wp7Var = (wp7) obj14;
                th6 th6Var = wp7Var.b;
                fk6 fk6Var = (fk6) obj13;
                Integer num2 = fk6Var.k;
                dm6 dm6Var = (dm6) obj12;
                Context context = (Context) obj11;
                pj8 pj8Var = (pj8) obj10;
                String str2 = (String) obj9;
                pj8 pj8Var2 = (pj8) obj8;
                zq5 zq5Var5 = (zq5) obj7;
                zq5 zq5Var6 = (zq5) obj6;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    boolean zG2 = b33Var2.g(arrayList);
                    Object objP6 = b33Var2.P();
                    if (zG2 || objP6 == obj4) {
                        HashSet hashSet = new HashSet();
                        int size2 = arrayList.size();
                        num = num2;
                        for (int i3 = 0; i3 < size2; i3++) {
                            hashSet.add(((xb8) arrayList.get(i3)).a);
                        }
                        b33Var2.k0(hashSet);
                        obj3 = hashSet;
                    } else {
                        num = num2;
                        obj3 = objP6;
                    }
                    HashSet hashSet2 = (HashSet) obj3;
                    th6Var.getClass();
                    hashSet2.getClass();
                    fc5 fc5VarC = th6Var.c();
                    boolean zContains = (fc5VarC == null || (str = fc5VarC.a) == null) ? false : hashSet2.contains(str);
                    Object objP7 = b33Var2.P();
                    if (objP7 == obj4) {
                        objP7 = mj7.s0(b33Var2);
                        b33Var2.k0(objP7);
                    }
                    im1 im1Var = (im1) objP7;
                    boolean zG3 = b33Var2.g(arrayList);
                    Object objP8 = b33Var2.P();
                    if (zG3 || objP8 == obj4) {
                        int size3 = arrayList.size();
                        dj9Var = dj9Var2;
                        long jIntValue = 0;
                        int i4 = 0;
                        while (i4 < size3) {
                            Object obj16 = arrayList.get(i4);
                            i4++;
                            jIntValue += ((xb8) obj16).g != null ? r4.intValue() : 0;
                            size3 = size3;
                            zq5Var5 = zq5Var5;
                            zq5Var6 = zq5Var6;
                        }
                        zq5Var = zq5Var6;
                        zq5Var2 = zq5Var5;
                        objP8 = Long.valueOf(jIntValue);
                        b33Var2.k0(objP8);
                    } else {
                        dj9Var = dj9Var2;
                        zq5Var = zq5Var6;
                        zq5Var2 = zq5Var5;
                    }
                    long jLongValue = ((Number) objP8).longValue();
                    if (!arrayList.isEmpty()) {
                        size = arrayList.size();
                    } else if ((num != null ? num.intValue() : 0) > 0) {
                        num.getClass();
                        size = num.intValue();
                    }
                    pk6 pk6Var = (pk6) pj8Var.getValue();
                    if (fk6Var.d != null) {
                        b33Var2.b0(1351645714);
                        ce1 ce1VarY2 = rw.Y(1795202993, new w(fk6Var, str2, (byte) 17), b33Var2);
                        b33Var2.q(false);
                        zq5 zq5Var7 = zq5Var2;
                        ce1Var = ce1VarY2;
                        zq5Var3 = zq5Var7;
                    } else {
                        byte b3 = 0;
                        if (((List) pj8Var2.getValue()).size() >= 2) {
                            b33Var2.b0(1351649581);
                            ce1VarY = rw.Y(2015199130, new zv4(pj8Var2, b3), b33Var2);
                            b33Var2.q(false);
                        } else if (((List) pj8Var2.getValue()).size() == 1) {
                            b33Var2.b0(1351652333);
                            ce1VarY = rw.Y(978082553, new w(str2, pj8Var2, (byte) 18), b33Var2);
                            b33Var2.q(false);
                        } else {
                            b33Var2.b0(-1048349514);
                            b33Var2.q(false);
                            zq5Var3 = zq5Var2;
                            ce1Var = null;
                        }
                        zq5Var3 = zq5Var2;
                        ce1Var = ce1VarY;
                    }
                    String str3 = fk6Var.b;
                    String strH2 = un9.h(R.plurals.library_n_songs, size, new Object[]{Integer.valueOf(size)}, b33Var2);
                    String str4 = "";
                    if (jLongValue > 0) {
                        b33Var2.b0(1351661604);
                        String strR = y76.r(jLongValue);
                        if (strR == null) {
                            strR = "0:00";
                        }
                        strConcat = " • ".concat(strR);
                        zq5Var4 = zq5Var3;
                        z = false;
                        b33Var2.q(false);
                    } else {
                        zq5Var4 = zq5Var3;
                        z = false;
                        b33Var2.b0(-1048129353);
                        b33Var2.q(false);
                        strConcat = "";
                    }
                    if (dm6Var != null) {
                        b33Var2.b0(1351664349);
                        str4 = " • " + un9.i(R.string.share_pl_shared_badge, b33Var2);
                    } else {
                        b33Var2.b0(-1048020233);
                    }
                    b33Var2.q(z);
                    String strJ4 = um2.j(strH2, strConcat, str4);
                    boolean z2 = zContains && th6Var.e();
                    boolean z3 = !arrayList.isEmpty();
                    boolean zH3 = b33Var2.h(zContains) | b33Var2.i(wp7Var) | b33Var2.i(context) | b33Var2.i(im1Var) | b33Var2.i(arrayList) | b33Var2.i(fk6Var);
                    Object objP9 = b33Var2.P();
                    if (zH3 || objP9 == obj4) {
                        objP9 = new pu(zContains, wp7Var, context, im1Var, arrayList, (Object) fk6Var, (byte) 4);
                        b33Var2.k0(objP9);
                    }
                    f13 f13Var = (f13) objP9;
                    boolean zI2 = b33Var2.i(context) | b33Var2.i(im1Var) | b33Var2.i(wp7Var) | b33Var2.i(arrayList) | b33Var2.i(fk6Var);
                    Object objP10 = b33Var2.P();
                    if (zI2 || objP10 == obj4) {
                        objP10 = new qh((Object) context, (Object) im1Var, (Object) wp7Var, (Object) arrayList, (Object) fk6Var, (byte) 16);
                        b33Var2.k0(objP10);
                    }
                    f13 f13Var2 = (f13) objP10;
                    Object objP11 = b33Var2.P();
                    if (objP11 == obj4) {
                        objP11 = new yv4(zq5Var4, (byte) 1);
                        b33Var2.k0(objP11);
                    }
                    f13 f13Var3 = (f13) objP11;
                    fv fvVar = pk6Var != null ? pk6Var.a.c : null;
                    if (fvVar == null) {
                        b33Var2.b0(-1047539143);
                        b33Var2.q(false);
                        ce1Var2 = null;
                    } else {
                        b33Var2.b0(-1047539142);
                        ce1 ce1VarY3 = rw.Y(-31451165, new aw4(fvVar, wp7Var, (byte) 0), b33Var2);
                        b33Var2.q(false);
                        ce1Var2 = ce1VarY3;
                    }
                    dt1.n(ce1Var, str3, strJ4, z2, z3, f13Var, f13Var2, f13Var3, null, ce1Var2, pk6Var != null ? pk6Var.b : null, rw.Y(-930643855, new z6((Object) fk6Var, (Object) pj8Var2, (Object) zq5Var, (byte) 18), b33Var2), null, null, b33Var2, 12582912, 48, 12544);
                    break;
                } else {
                    b33Var2.V();
                    break;
                }
            default:
                cz czVar = (cz) obj5;
                String str5 = (String) obj14;
                zq5 zq5Var8 = (zq5) obj13;
                String str6 = (String) obj12;
                Context context2 = (Context) obj11;
                pj8 pj8Var3 = (pj8) obj10;
                pj8 pj8Var4 = (pj8) obj9;
                zq5 zq5Var9 = (zq5) obj8;
                Locale locale = (Locale) obj7;
                zq5 zq5Var10 = (zq5) obj6;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    w02.i(str6, context2, l80.K(tq1.o, "radio"), un9.i(R.string.menus_d_format, b33Var3), w02.j(str5, zq5Var8, czVar != null ? czVar.a : null), b33Var3, 0);
                    hl3 hl3VarS = l80.S("bitrate");
                    String strI = un9.i(R.string.menus_d_bitrate, b33Var3);
                    Integer num3 = czVar != null ? czVar.e : null;
                    if (num3 == null) {
                        b33Var3.b0(-899365516);
                        b33Var3.q(false);
                        strJ = null;
                    } else {
                        b33Var3.b0(-899365515);
                        strJ = un9.j(R.string.menus_d_kbps, new Object[]{Integer.valueOf((num3.intValue() + 500) / 1000)}, b33Var3);
                        b33Var3.q(false);
                    }
                    w02.i(str6, context2, hl3VarS, strI, w02.j(str5, zq5Var8, strJ), b33Var3, 0);
                    hl3 hl3VarK = l80.K(null, "contrast");
                    String strI2 = un9.i(R.string.menus_d_sample_rate, b33Var3);
                    Integer num4 = czVar != null ? czVar.b : null;
                    if (num4 == null) {
                        b33Var3.b0(-899188475);
                        b33Var3.q(false);
                        strJ2 = null;
                    } else {
                        b33Var3.b0(-899188474);
                        strJ2 = un9.j(R.string.menus_d_hz, new Object[]{Integer.valueOf(num4.intValue())}, b33Var3);
                        b33Var3.q(false);
                    }
                    w02.i(str6, context2, hl3VarK, strI2, w02.j(str5, zq5Var8, strJ2), b33Var3, 0);
                    hl3 hl3VarK2 = l80.K(null, "graphic_eq");
                    String strI3 = un9.i(R.string.menus_d_bit_depth, b33Var3);
                    Integer num5 = czVar != null ? czVar.c : null;
                    if (num5 == null) {
                        b33Var3.b0(-899030685);
                        b33Var3.q(false);
                        strJ3 = null;
                    } else {
                        b33Var3.b0(-899030684);
                        strJ3 = un9.j(R.string.menus_d_bits, new Object[]{Integer.valueOf(num5.intValue())}, b33Var3);
                        b33Var3.q(false);
                    }
                    w02.i(str6, context2, hl3VarK2, strI3, w02.j(str5, zq5Var8, strJ3), b33Var3, 0);
                    hl3 hl3VarK3 = l80.K(null, "speaker");
                    String strI4 = un9.i(R.string.menus_d_channels, b33Var3);
                    Integer num6 = czVar != null ? czVar.d : null;
                    if (num6 == null) {
                        b33Var3.b0(-898762969);
                        b33Var3.q(false);
                        strH = null;
                    } else {
                        b33Var3.b0(-898762968);
                        int iIntValue4 = num6.intValue();
                        if (iIntValue4 == 1) {
                            i = -189588;
                            i2 = R.string.menus_d_mono;
                        } else if (iIntValue4 != 2) {
                            b33Var3.b0(-184362);
                            strH = un9.j(R.string.menus_d_channels_n, new Object[]{Integer.valueOf(iIntValue4)}, b33Var3);
                            b33Var3.q(false);
                            b33Var3.q(false);
                        } else {
                            i = -187058;
                            i2 = R.string.menus_d_stereo;
                        }
                        strH = um2.h(b33Var3, i, i2, b33Var3, false);
                        b33Var3.q(false);
                    }
                    w02.i(str6, context2, hl3VarK3, strI4, w02.j(str5, zq5Var8, strH), b33Var3, 0);
                    w02.i(str6, context2, l80.Z(), un9.i(R.string.menus_d_level, b33Var3), un9.i(((rz4) pj8Var3.getValue()).Y, b33Var3), b33Var3, 0);
                    w02.i(str6, context2, l80.S("volume_down"), un9.i(R.string.menus_d_volume, b33Var3), fo0.o(k75.m0(((Number) pj8Var4.getValue()).floatValue() * 100.0f), "%"), b33Var3, 0);
                    w02.i(str6, context2, l80.K(null, "copy"), un9.i(R.string.menus_d_size, b33Var3), ((Long) zq5Var9.getValue()) != null ? String.format(locale, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(r1.longValue() / 1048576.0d)}, 1)) : null, b33Var3, 0);
                    w02.i(str6, context2, l80.K(null, "storage"), un9.i(R.string.menus_d_location, b33Var3), w02.j(str5, zq5Var8, (String) zq5Var10.getValue()), b33Var3, 0);
                    break;
                } else {
                    b33Var3.V();
                    break;
                }
        }
        return dj9Var2;
    }

    public /* synthetic */ dn(Object obj, oe9 oe9Var, tp5 tp5Var, r98 r98Var, ta6 ta6Var, h13 h13Var, pn pnVar, h13 h13Var2, Object obj2, ce1 ce1Var) {
        this.X = (byte) 0;
        this.h0 = obj;
        this.j0 = oe9Var;
        this.k0 = tp5Var;
        this.l0 = r98Var;
        this.m0 = ta6Var;
        this.Y = h13Var;
        this.n0 = pnVar;
        this.Z = h13Var2;
        this.i0 = obj2;
        this.o0 = ce1Var;
    }

    public /* synthetic */ dn(Object obj, Object obj2, Object obj3, Object obj4, Context context, pj8 pj8Var, Object obj5, zq5 zq5Var, Object obj6, zq5 zq5Var2, byte b) {
        this.X = b;
        this.h0 = obj;
        this.i0 = obj2;
        this.j0 = obj3;
        this.k0 = obj4;
        this.l0 = context;
        this.m0 = pj8Var;
        this.Y = obj5;
        this.Z = zq5Var;
        this.n0 = obj6;
        this.o0 = zq5Var2;
    }
}

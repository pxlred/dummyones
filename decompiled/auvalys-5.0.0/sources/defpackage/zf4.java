package defpackage;

import android.content.Context;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zf4 implements y13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ List Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    public zf4(List list, wp7 wp7Var, Context context, im1 im1Var, List list2, String str, pj8 pj8Var, pj8 pj8Var2) {
        this.Y = list;
        this.i0 = wp7Var;
        this.j0 = context;
        this.k0 = im1Var;
        this.h0 = list2;
        this.Z = str;
        this.l0 = pj8Var;
        this.m0 = pj8Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e0  */
    @Override // defpackage.y13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        String str;
        String str2;
        boolean zG;
        Object objP;
        h13 h13Var;
        f13 f13Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj5 = this.m0;
        Object obj6 = this.i0;
        List list = this.Y;
        Object obj7 = this.Z;
        Object obj8 = this.l0;
        Object obj9 = kf1.a;
        Object obj10 = this.j0;
        Object obj11 = this.h0;
        Object obj12 = this.k0;
        switch (b) {
            case 0:
                o94 o94Var = (o94) obj;
                int iIntValue = ((Number) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                wp7 wp7Var = (wp7) obj6;
                th6 th6Var = wp7Var.b;
                pj8 pj8Var = (pj8) obj8;
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((b33) lf1Var).g(o94Var) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                }
                boolean z = (i & 147) != 146;
                int i3 = i & 1;
                int i4 = i;
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(i3, z)) {
                    b33Var.V();
                    break;
                } else {
                    xb8 xb8Var = (xb8) list.get(iIntValue);
                    b33Var.b0(1087004107);
                    fc5 fc5VarC = th6Var.c();
                    boolean zO0 = tt3.o0(fc5VarC != null ? fc5VarC.a : null, xb8Var.a);
                    boolean zE = th6Var.e();
                    x42 x42Var = (x42) ((Map) ((pj8) obj5).getValue()).get(xb8Var.a);
                    if (x42Var == null) {
                        x42Var = x42.X;
                    }
                    x42 x42Var2 = x42Var;
                    boolean z2 = ((zb8) pj8Var.getValue()) != zb8.h0;
                    boolean zI = b33Var.i((Context) obj10) | b33Var.i((im1) obj12) | b33Var.i(wp7Var) | b33Var.i((List) obj11) | ((((i4 & 112) ^ 48) > 32 && b33Var.e(iIntValue)) || (i4 & 48) == 32) | b33Var.g(obj7);
                    Object objP2 = b33Var.P();
                    if (zI || objP2 == obj9) {
                        objP2 = new uf4((Context) obj10, (im1) obj12, wp7Var, (List) obj11, iIntValue, this.Z, (byte) 1);
                        b33Var.k0(objP2);
                    }
                    f13 f13Var2 = (f13) objP2;
                    boolean zI2 = b33Var.i(xb8Var) | b33Var.g(pj8Var);
                    Object objP3 = b33Var.P();
                    if (zI2 || objP3 == obj9) {
                        objP3 = new xf4(xb8Var, pj8Var, (byte) 0);
                        b33Var.k0(objP3);
                    }
                    f13 f13Var3 = (f13) objP3;
                    boolean zI3 = b33Var.i(xb8Var) | b33Var.g(pj8Var);
                    Object objP4 = b33Var.P();
                    if (zI3 || objP4 == obj9) {
                        objP4 = new xf4(xb8Var, pj8Var, (byte) 1);
                        b33Var.k0(objP4);
                    }
                    o42.E(xb8Var, null, zO0, zE, x42Var2, z2, true, null, false, false, false, false, null, false, f13Var2, f13Var3, (f13) objP4, b33Var, 1572864, 0, 32642);
                    b33Var.q(false);
                    break;
                }
                break;
            default:
                o94 o94Var2 = (o94) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                h13 h13Var2 = (h13) obj8;
                String str3 = (String) obj12;
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((b33) lf1Var2).g(o94Var2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((b33) lf1Var2).e(iIntValue3) ? 32 : 16;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
                    b33Var2.V();
                    break;
                } else {
                    np4 np4Var = (np4) list.get(iIntValue3);
                    b33Var2.b0(-928760188);
                    String str4 = np4Var.a;
                    if (!tt3.o0(str4, obj7)) {
                        if (!tt3.o0(str4, (String) obj6)) {
                            str = null;
                            boolean zO02 = tt3.o0(str4, str3);
                            boolean zO03 = tt3.o0(str4, obj7);
                            zG = b33Var2.g(h13Var2) | b33Var2.i(np4Var);
                            objP = b33Var2.P();
                            if (!zG || objP == obj9) {
                                objP = new vp4(h13Var2, np4Var, (byte) 0);
                                b33Var2.k0(objP);
                            }
                            f13 f13Var4 = (f13) objP;
                            h13Var = (h13) obj5;
                            if (h13Var != null || tt3.o0(str4, str3)) {
                                h13Var = null;
                            }
                            if (h13Var != null) {
                                b33Var2.b0(-928453662);
                                b33Var2.q(false);
                                f13Var = null;
                            } else {
                                b33Var2.b0(-928453661);
                                boolean zG2 = b33Var2.g(h13Var) | b33Var2.i(np4Var);
                                Object objP5 = b33Var2.P();
                                if (zG2 || objP5 == obj9) {
                                    objP5 = new vp4(h13Var, np4Var, (byte) 1);
                                    b33Var2.k0(objP5);
                                }
                                b33Var2.q(false);
                                f13Var = (f13) objP5;
                            }
                            q42.e(np4Var, str, zO02, zO03, f13Var4, f13Var, b33Var2, 0);
                            b33Var2.q(false);
                            break;
                        } else {
                            str2 = (String) obj10;
                        }
                    } else {
                        str2 = (String) obj11;
                    }
                    str = str2;
                    boolean zO022 = tt3.o0(str4, str3);
                    boolean zO032 = tt3.o0(str4, obj7);
                    zG = b33Var2.g(h13Var2) | b33Var2.i(np4Var);
                    objP = b33Var2.P();
                    if (!zG) {
                        objP = new vp4(h13Var2, np4Var, (byte) 0);
                        b33Var2.k0(objP);
                        f13 f13Var42 = (f13) objP;
                        h13Var = (h13) obj5;
                        if (h13Var != null) {
                            h13Var = null;
                            if (h13Var != null) {
                            }
                            q42.e(np4Var, str, zO022, zO032, f13Var42, f13Var, b33Var2, 0);
                            b33Var2.q(false);
                        }
                    }
                }
        }
        return dj9Var;
    }

    public zf4(List list, String str, String str2, String str3, String str4, String str5, h13 h13Var, h13 h13Var2) {
        this.Y = list;
        this.Z = str;
        this.h0 = str2;
        this.i0 = str3;
        this.j0 = str4;
        this.k0 = str5;
        this.l0 = h13Var;
        this.m0 = h13Var2;
    }
}

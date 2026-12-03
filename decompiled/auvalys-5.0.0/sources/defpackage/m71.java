package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class m71 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ ArrayList h0;
    public final /* synthetic */ zq5 i0;

    public /* synthetic */ m71(wp7 wp7Var, String str, ArrayList arrayList, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = wp7Var;
        this.Z = str;
        this.h0 = arrayList;
        this.i0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        zq5 zq5Var = this.i0;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    ArrayList arrayList = this.h0;
                    xb8 xb8Var = (xb8) i81.L0(arrayList);
                    String str = xb8Var != null ? xb8Var.h : null;
                    Object objP = b33Var.P();
                    if (objP == zh0Var) {
                        objP = new za0(zq5Var, (byte) 10);
                        b33Var.k0(objP);
                    }
                    wp7 wp7Var = this.Y;
                    String str2 = this.Z;
                    tt3.j(wp7Var, str2, arrayList, str2, str, (f13) objP, false, b33Var, 196616, 64);
                    break;
                }
            case 1:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    ArrayList arrayList2 = this.h0;
                    xb8 xb8Var2 = (xb8) i81.L0(arrayList2);
                    String str3 = xb8Var2 != null ? xb8Var2.h : null;
                    Object objP2 = b33Var2.P();
                    if (objP2 == zh0Var) {
                        objP2 = new za0(zq5Var, (byte) 11);
                        b33Var2.k0(objP2);
                    }
                    wp7 wp7Var2 = this.Y;
                    String str4 = this.Z;
                    tt3.j(wp7Var2, str4, arrayList2, str4, str3, (f13) objP2, false, b33Var2, 1769480, 0);
                    break;
                }
            default:
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    ArrayList arrayList3 = this.h0;
                    xb8 xb8Var3 = (xb8) i81.L0(arrayList3);
                    String str5 = xb8Var3 != null ? xb8Var3.h : null;
                    Object objP3 = b33Var3.P();
                    if (objP3 == zh0Var) {
                        objP3 = new za0(zq5Var, (byte) 9);
                        b33Var3.k0(objP3);
                    }
                    wp7 wp7Var3 = this.Y;
                    String str6 = this.Z;
                    tt3.j(wp7Var3, str6, arrayList3, str6, str5, (f13) objP3, false, b33Var3, 196616, 64);
                    break;
                }
        }
        return dj9Var;
    }
}

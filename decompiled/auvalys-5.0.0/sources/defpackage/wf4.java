package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wf4 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ im1 h0;
    public final /* synthetic */ String i0;
    public final /* synthetic */ pj8 j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ List l0;

    public /* synthetic */ wf4(List list, Object obj, Context context, im1 im1Var, List list2, String str, pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = list;
        this.k0 = obj;
        this.Z = context;
        this.h0 = im1Var;
        this.l0 = list2;
        this.i0 = str;
        this.j0 = pj8Var;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        List list = this.l0;
        Object obj5 = this.h0;
        Object obj6 = this.Z;
        x42 x42Var = x42.X;
        pj8 pj8Var = this.j0;
        List list2 = this.Y;
        Object obj7 = kf1.a;
        Object obj8 = this.k0;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) list;
                o94 o94Var = (o94) obj;
                int iIntValue = ((Number) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                wp7 wp7Var = (wp7) obj8;
                th6 th6Var = wp7Var.b;
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((b33) lf1Var).g(o94Var) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(i & 1, (i & 147) != 146)) {
                    b33Var.V();
                    break;
                } else {
                    xb8 xb8Var = (xb8) list2.get(iIntValue);
                    b33Var.b0(-1621217062);
                    fc5 fc5VarC = th6Var.c();
                    boolean zO0 = tt3.o0(fc5VarC != null ? fc5VarC.a : null, xb8Var.a);
                    boolean zE = th6Var.e();
                    x42 x42Var2 = (x42) ((Map) pj8Var.getValue()).get(xb8Var.a);
                    if (x42Var2 != null) {
                        x42Var = x42Var2;
                    }
                    boolean zI = ((((i & 112) ^ 48) > 32 && b33Var.e(iIntValue)) || (i & 48) == 32) | b33Var.i(obj5) | b33Var.i(obj6) | b33Var.i(wp7Var) | b33Var.i(arrayList) | b33Var.g(this.i0);
                    Object objP = b33Var.P();
                    if (zI || objP == obj7) {
                        objP = new uf4(this.Z, this.h0, wp7Var, arrayList, iIntValue, this.i0, (byte) 0);
                        b33Var.k0(objP);
                    }
                    f13 f13Var = (f13) objP;
                    boolean zI2 = b33Var.i(xb8Var);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == obj7) {
                        objP2 = new vf4(xb8Var, (byte) 0);
                        b33Var.k0(objP2);
                    }
                    f13 f13Var2 = (f13) objP2;
                    boolean zI3 = b33Var.i(xb8Var);
                    Object objP3 = b33Var.P();
                    if (zI3 || objP3 == obj7) {
                        objP3 = new vf4(xb8Var, (byte) 1);
                        b33Var.k0(objP3);
                    }
                    o42.E(xb8Var, null, zO0, zE, x42Var, false, false, null, false, false, false, false, null, false, f13Var, f13Var2, (f13) objP3, b33Var, 0, 384, 28642);
                    b33Var.q(false);
                    break;
                }
                break;
            default:
                o94 o94Var2 = (o94) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                th6 th6Var2 = (th6) obj8;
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
                    xb8 xb8Var2 = (xb8) list2.get(iIntValue3);
                    b33Var2.b0(475777691);
                    fc5 fc5VarC2 = th6Var2.c();
                    String str = fc5VarC2 != null ? fc5VarC2.a : null;
                    String str2 = xb8Var2.a;
                    boolean zO02 = tt3.o0(str, str2);
                    boolean zE2 = th6Var2.e();
                    x42 x42Var3 = (x42) ((Map) pj8Var.getValue()).get(str2);
                    x42 x42Var4 = x42Var3 == null ? x42Var : x42Var3;
                    boolean z = !(str2 != null && zp8.N(str2, "local:", false));
                    boolean zI4 = b33Var2.i(list) | b33Var2.i(obj5) | b33Var2.i(obj6) | b33Var2.i(th6Var2) | ((((i2 & 112) ^ 48) > 32 && b33Var2.e(iIntValue3)) || (i2 & 48) == 32);
                    String str3 = this.i0;
                    boolean zG = zI4 | b33Var2.g(str3);
                    Object objP4 = b33Var2.P();
                    if (zG || objP4 == obj7) {
                        objP4 = new tv4(this.Z, this.h0, (th6) obj8, this.l0, iIntValue3, str3, (byte) 1);
                        b33Var2.k0(objP4);
                    }
                    f13 f13Var3 = (f13) objP4;
                    boolean zI5 = b33Var2.i(xb8Var2);
                    Object objP5 = b33Var2.P();
                    if (zI5 || objP5 == obj7) {
                        objP5 = new vf4(xb8Var2, (byte) 3);
                        b33Var2.k0(objP5);
                    }
                    o42.E(xb8Var2, null, zO02, zE2, x42Var4, z, false, null, false, false, false, false, null, false, f13Var3, null, (f13) objP5, b33Var2, 0, 0, 98242);
                    b33Var2.q(false);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}

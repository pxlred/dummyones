package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uv4 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ th6 Z;
    public final /* synthetic */ Context h0;
    public final /* synthetic */ im1 i0;
    public final /* synthetic */ List j0;
    public final /* synthetic */ String k0;

    public /* synthetic */ uv4(List list, th6 th6Var, Context context, im1 im1Var, List list2, String str, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = th6Var;
        this.h0 = context;
        this.i0 = im1Var;
        this.j0 = list2;
        this.k0 = str;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj5 = this.j0;
        Object obj6 = this.i0;
        Object obj7 = this.h0;
        List list = this.Y;
        th6 th6Var = this.Z;
        Object obj8 = kf1.a;
        switch (b) {
            case 0:
                o94 o94Var = (o94) obj;
                int iIntValue = ((Number) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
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
                    xb8 xb8Var = (xb8) list.get(iIntValue);
                    b33Var.b0(-1649338537);
                    fc5 fc5VarC = th6Var.c();
                    boolean zO0 = tt3.o0(fc5VarC != null ? fc5VarC.a : null, xb8Var.a);
                    boolean zE = th6Var.e();
                    Integer numValueOf = Integer.valueOf(iIntValue + 1);
                    boolean zI = b33Var.i(obj5) | b33Var.i(obj6) | b33Var.i(obj7) | b33Var.i(th6Var) | ((((i & 112) ^ 48) > 32 && b33Var.e(iIntValue)) || (i & 48) == 32);
                    String str = this.k0;
                    boolean zG = zI | b33Var.g(str);
                    Object objP = b33Var.P();
                    if (zG || objP == obj8) {
                        objP = new tv4(this.h0, this.i0, this.Z, this.j0, iIntValue, str, (byte) 0);
                        b33Var.k0(objP);
                    }
                    f13 f13Var = (f13) objP;
                    boolean zI2 = b33Var.i(xb8Var);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == obj8) {
                        objP2 = new vf4(xb8Var, (byte) 2);
                        b33Var.k0(objP2);
                    }
                    o42.E(xb8Var, null, zO0, zE, null, false, false, numValueOf, false, false, false, false, null, false, f13Var, null, (f13) objP2, b33Var, 196608, 0, 98130);
                    b33Var.q(false);
                    break;
                }
                break;
            default:
                o94 o94Var2 = (o94) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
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
                    xb8 xb8Var2 = (xb8) list.get(iIntValue3);
                    b33Var2.b0(1785347791);
                    fc5 fc5VarC2 = th6Var.c();
                    boolean zO02 = tt3.o0(fc5VarC2 != null ? fc5VarC2.a : null, xb8Var2.a);
                    boolean zE2 = th6Var.e();
                    boolean zI3 = b33Var2.i(obj5) | b33Var2.i(obj6) | b33Var2.i(obj7) | b33Var2.i(th6Var) | ((((i2 & 112) ^ 48) > 32 && b33Var2.e(iIntValue3)) || (i2 & 48) == 32) | b33Var2.g(this.k0);
                    Object objP3 = b33Var2.P();
                    if (zI3 || objP3 == obj8) {
                        objP3 = new tv4(this.h0, this.i0, this.Z, this.j0, iIntValue3, this.k0, (byte) 2);
                        b33Var2.k0(objP3);
                    }
                    f13 f13Var2 = (f13) objP3;
                    boolean zI4 = b33Var2.i(xb8Var2);
                    Object objP4 = b33Var2.P();
                    if (zI4 || objP4 == obj8) {
                        objP4 = new vf4(xb8Var2, (byte) 4);
                        b33Var2.k0(objP4);
                    }
                    o42.E(xb8Var2, null, zO02, zE2, null, false, false, null, false, false, false, false, null, true, f13Var2, null, (f13) objP4, b33Var2, 196608, 24576, 81874);
                    b33Var2.q(false);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}

package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n45 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ pj8 Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;

    public /* synthetic */ n45(List list, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = list;
        this.h0 = obj;
        this.i0 = obj2;
        this.j0 = obj3;
        this.k0 = obj4;
        this.l0 = obj5;
        this.m0 = obj6;
        this.n0 = obj7;
        this.o0 = obj8;
        this.Z = pj8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0261  */
    @Override // defpackage.y13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        boolean z;
        Object obj5;
        String strH;
        int i2;
        fc5 fc5Var;
        ce1 ce1Var;
        int i3;
        byte b = this.X;
        Object obj6 = this.i0;
        List list = this.Y;
        pj8 pj8Var = this.Z;
        Object obj7 = kf1.a;
        Object obj8 = this.n0;
        Object obj9 = this.l0;
        Object obj10 = this.h0;
        Object obj11 = this.o0;
        Object obj12 = this.j0;
        Object obj13 = this.m0;
        Object obj14 = this.k0;
        switch (b) {
            case 0:
                Context context = (Context) obj8;
                fc5 fc5Var2 = (fc5) obj9;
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
                if (b33Var.S(i & 1, (i & 147) != 146)) {
                    fe8 fe8Var = (fe8) list.get(iIntValue);
                    b33Var.b0(1299618741);
                    yc8 yc8Var = (yc8) ((zq5) obj11).getValue();
                    ml7 ml7Var = (ml7) ((t98) obj10).get(fe8Var);
                    jl7 jl7Var = jl7.a;
                    ml7 ml7Var2 = ml7Var == null ? jl7Var : ml7Var;
                    boolean z2 = (yc8Var == null || kz7.O(fe8Var, yc8Var)) ? false : true;
                    rc8 rc8Var = (rc8) obj6;
                    boolean z3 = (rc8Var == null || !tt3.o0(rc8Var.d, fe8Var.X) || tt3.o0((String) pj8Var.getValue(), "previous")) ? false : true;
                    boolean z4 = ml7Var2 instanceof hl7;
                    hl7 hl7Var = z4 ? (hl7) ml7Var2 : null;
                    k67 k67Var = hl7Var != null ? hl7Var.b : null;
                    c67 c67Var = c67.k0;
                    boolean z5 = k67Var != null && k67Var.b == c67Var && k67Var.c == sd7.Y;
                    if (k67Var != null) {
                        c67 c67Var2 = k67Var.b;
                        c67Var2.getClass();
                        boolean z6 = c67Var2 != c67Var;
                        il7 il7Var = il7.a;
                        if (z2) {
                            z = z4;
                            obj5 = obj10;
                            strH = um2.h(b33Var, 1011770472, R.string.lyrics_state_no_device, b33Var, false);
                        } else {
                            z = z4;
                            obj5 = obj10;
                            if (ml7Var2.equals(il7Var)) {
                                strH = um2.h(b33Var, 1011773672, R.string.lyrics_state_searching, b33Var, false);
                            } else if (ml7Var2.equals(jl7Var) || ml7Var2.equals(kl7.a)) {
                                strH = um2.h(b33Var, 1011777858, R.string.lyrics_state_tap, b33Var, false);
                            } else if (z5) {
                                strH = um2.h(b33Var, 1011780492, R.string.lyrics_state_other_version, b33Var, false);
                            } else if (z6) {
                                b33Var.b0(1011783219);
                                k67Var.getClass();
                                int iOrdinal = k67Var.a.b.b.ordinal();
                                if (iOrdinal == 0) {
                                    i2 = R.string.lyrics_state_word;
                                } else if (iOrdinal == 1) {
                                    i2 = R.string.lyrics_state_line;
                                } else if (iOrdinal != 2) {
                                    k91.d();
                                    break;
                                } else {
                                    i2 = R.string.lyrics_state_plain;
                                }
                                strH = un9.i(i2, b33Var);
                                b33Var.q(false);
                            } else {
                                strH = um2.h(b33Var, 1011785123, R.string.lyrics_state_none, b33Var, false);
                            }
                        }
                        String str = strH;
                        String strP0 = rr5.p0(fe8Var, b33Var);
                        boolean z7 = z2 || !(!z || z6 || z5);
                        boolean zEquals = ml7Var2.equals(il7Var);
                        if (z5) {
                            b33Var.b0(1301019041);
                            fc5Var = fc5Var2;
                            ce1 ce1VarY = rw.Y(887612376, new k45((im1) obj12, (k35) obj14, fc5Var2, k67Var, (f13) obj13), b33Var);
                            b33Var.q(false);
                            ce1Var = ce1VarY;
                        } else {
                            fc5Var = fc5Var2;
                            b33Var.b0(1301465069);
                            b33Var.q(false);
                            ce1Var = null;
                        }
                        boolean zI = b33Var.i(yc8Var) | b33Var.h(z2) | b33Var.h(z6) | b33Var.i((im1) obj12) | b33Var.i((k35) obj14) | b33Var.i(fc5Var) | b33Var.i(k67Var) | b33Var.g((f13) obj13) | b33Var.i(ml7Var2) | b33Var.i(context) | b33Var.e(fe8Var.ordinal());
                        Object objP = b33Var.P();
                        if (zI || objP == obj7) {
                            Object l45Var = new l45(yc8Var, z2, z6, (im1) obj12, ml7Var2, fe8Var, (k35) obj14, fc5Var, k67Var, (f13) obj13, (t98) obj5, context);
                            b33Var.k0(l45Var);
                            objP = l45Var;
                        }
                        y12.l(strP0, str, z3, z7, zEquals, ce1Var, (f13) objP, b33Var, 0, 0);
                        b33Var.q(false);
                    }
                } else {
                    b33Var.V();
                }
                break;
            default:
                o94 o94Var2 = (o94) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                List list2 = (List) obj8;
                Object obj15 = (String) obj14;
                mu7 mu7Var = (mu7) obj11;
                if ((iIntValue4 & 6) == 0) {
                    i3 = iIntValue4 | (((b33) lf1Var2).g(o94Var2) ? 4 : 2);
                } else {
                    i3 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i3 |= ((b33) lf1Var2).e(iIntValue3) ? 32 : 16;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
                    int iIntValue5 = ((Number) list.get(iIntValue3)).intValue();
                    b33Var2.b0(115346253);
                    oc9 oc9Var = (oc9) ((r98) obj10).get(iIntValue5);
                    boolean z8 = (((bj1) obj6).a && oc9Var.g) ? false : true;
                    ny3 ny3Var = (ny3) obj12;
                    boolean zE = b33Var2.e(iIntValue5) | b33Var2.i(oc9Var) | b33Var2.g(obj15) | b33Var2.i((b66) obj9) | b33Var2.i((List) obj13);
                    Object objP2 = b33Var2.P();
                    if (zE || objP2 == obj7) {
                        objP2 = new uf4((mu7) obj11, iIntValue5, oc9Var, (String) obj14, (b66) obj9, (List) obj13);
                        b33Var2.k0(objP2);
                    }
                    f13 f13Var = (f13) objP2;
                    boolean zE2 = b33Var2.e(iIntValue5) | b33Var2.i(list2);
                    Object objP3 = b33Var2.P();
                    if (zE2 || objP3 == obj7) {
                        objP3 = new r06(mu7Var, iIntValue5, list2);
                        b33Var2.k0(objP3);
                    }
                    f13 f13Var2 = (f13) objP3;
                    String str2 = oc9Var.a;
                    a66.l(oc9Var, ny3Var, f13Var, f13Var2, null, tt3.o0(str2, obj15), ((s65) pj8Var.getValue()).a.contains(str2), ((s65) pj8Var.getValue()).b.contains(str2), ((s65) pj8Var.getValue()).c.contains(str2), mu7Var.a() ? Boolean.valueOf(mu7Var.b().contains(Integer.valueOf(iIntValue5))) : null, z8, null, false, false, null, b33Var2, 0, 0, 63504);
                    b33Var2.q(false);
                } else {
                    b33Var2.V();
                }
                break;
        }
        return dj9.a;
    }
}

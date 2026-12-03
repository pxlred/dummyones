package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class jf4 implements y13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ pj8 l0;

    public /* synthetic */ jf4(f13 f13Var, xa7 xa7Var, im1 im1Var, v13 v13Var, f13 f13Var2, Context context, zq5 zq5Var) {
        this.h0 = f13Var;
        this.i0 = xa7Var;
        this.Y = im1Var;
        this.j0 = v13Var;
        this.k0 = f13Var2;
        this.Z = context;
        this.l0 = zq5Var;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        Integer numValueOf;
        String str;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj5 = kf1.a;
        pj8 pj8Var = this.l0;
        Object obj6 = this.k0;
        Object obj7 = this.j0;
        Object obj8 = this.i0;
        Object obj9 = this.h0;
        final byte b2 = 0;
        boolean z = true;
        switch (b) {
            case 0:
                dg4 dg4Var = (dg4) obj9;
                wp7 wp7Var = (wp7) obj8;
                th6 th6Var = wp7Var.b;
                Object obj10 = (List) obj7;
                Object obj11 = (String) obj6;
                int iIntValue = ((Integer) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((s84) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                }
                int i = iIntValue2;
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(i & 1, (i & 145) != 144)) {
                    final xb8 xb8Var = (xb8) dg4Var.c.get(iIntValue);
                    fc5 fc5VarC = th6Var.c();
                    boolean zO0 = tt3.o0(fc5VarC != null ? fc5VarC.a : null, xb8Var.a);
                    boolean zE = th6Var.e();
                    x42 x42Var = (x42) ((Map) pj8Var.getValue()).get(xb8Var.a);
                    if (x42Var == null) {
                        x42Var = x42.X;
                    }
                    Context context = this.Z;
                    boolean zI = b33Var.i(context);
                    Object obj12 = this.Y;
                    boolean zI2 = zI | b33Var.i(obj12) | b33Var.i(wp7Var) | b33Var.i(obj10) | ((i & 112) == 32) | b33Var.g(obj11);
                    Object objP = b33Var.P();
                    if (zI2 || objP == obj5) {
                        objP = new om(context, obj12, wp7Var, obj10, iIntValue, obj11, (byte) 2);
                        b33Var.k0(objP);
                    }
                    f13 f13Var = (f13) objP;
                    boolean zI3 = b33Var.i(xb8Var);
                    Object objP2 = b33Var.P();
                    if (zI3 || objP2 == obj5) {
                        objP2 = new f13() { // from class: he4
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b3 = b2;
                                dj9 dj9Var2 = dj9.a;
                                xb8 xb8Var2 = xb8Var;
                                switch (b3) {
                                    case 0:
                                        u02.n(xb8Var2);
                                        break;
                                    default:
                                        u02.n(xb8Var2);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var.k0(objP2);
                    }
                    f13 f13Var2 = (f13) objP2;
                    boolean zI4 = b33Var.i(xb8Var);
                    Object objP3 = b33Var.P();
                    if (zI4 || objP3 == obj5) {
                        final byte b3 = 1;
                        objP3 = new f13() { // from class: he4
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b32 = b3;
                                dj9 dj9Var2 = dj9.a;
                                xb8 xb8Var2 = xb8Var;
                                switch (b32) {
                                    case 0:
                                        u02.n(xb8Var2);
                                        break;
                                    default:
                                        u02.n(xb8Var2);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var.k0(objP3);
                    }
                    o42.E(xb8Var, null, zO0, zE, x42Var, false, false, null, false, false, false, false, null, false, f13Var, f13Var2, (f13) objP3, b33Var, 0, 0, 32738);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            default:
                f13 f13Var3 = (f13) obj9;
                xa7 xa7Var = (xa7) obj8;
                v13 v13Var = (v13) obj7;
                f13 f13Var4 = (f13) obj6;
                zq5 zq5Var = (zq5) pj8Var;
                qb7 qb7Var = (qb7) obj2;
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((in) obj).getClass();
                qb7Var.getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= (iIntValue3 & 64) == 0 ? ((b33) lf1Var2).g(qb7Var) : ((b33) lf1Var2).i(qb7Var) ? 32 : 16;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    b33Var2.V();
                    return dj9Var;
                }
                if (qb7Var.equals(ob7.a)) {
                    b33Var2.b0(1096972277);
                    Object objP4 = b33Var2.P();
                    if (objP4 == obj5) {
                        objP4 = new e87((byte) 13);
                        b33Var2.k0(objP4);
                    }
                    ah.i(false, 0.0f, f13Var3, (f13) objP4, b33Var2, 3126);
                    b33Var2.q(false);
                    return dj9Var;
                }
                byte b4 = 14;
                if (qb7Var.equals(lb7.a)) {
                    b33Var2.b0(1096976305);
                    float fH = xa7Var.e.h();
                    Object objP5 = b33Var2.P();
                    if (objP5 == obj5) {
                        objP5 = new e87((byte) 14);
                        b33Var2.k0(objP5);
                    }
                    f13 f13Var5 = (f13) objP5;
                    boolean zI5 = b33Var2.i(xa7Var);
                    Object objP6 = b33Var2.P();
                    if (zI5 || objP6 == obj5) {
                        objP6 = new ir6(0, xa7Var, xa7.class, "reset", "reset()V", 0, (byte) 5);
                        b33Var2.k0(objP6);
                    }
                    ah.i(true, fH, f13Var5, (f13) ((h23) objP6), b33Var2, 390);
                    b33Var2.q(false);
                    return dj9Var;
                }
                if (qb7Var.equals(nb7.a)) {
                    b33Var2.b0(1096981147);
                    ah.n(0, b33Var2);
                    b33Var2.q(false);
                    return dj9Var;
                }
                if (qb7Var instanceof pb7) {
                    b33Var2.b0(1096984321);
                    za7 za7Var = ((pb7) qb7Var).a;
                    im1 im1Var = this.Y;
                    boolean zI6 = b33Var2.i(im1Var) | b33Var2.i(v13Var);
                    if ((iIntValue3 & 112) != 32 && ((iIntValue3 & 64) == 0 || !b33Var2.i(qb7Var))) {
                        z = false;
                    }
                    boolean z2 = zI6 | z;
                    Object objP7 = b33Var2.P();
                    if (z2 || objP7 == obj5) {
                        objP7 = new i56(im1Var, v13Var, qb7Var, b4);
                        b33Var2.k0(objP7);
                    }
                    ah.s(za7Var, (f13) objP7, f13Var3, f13Var4, b33Var2, 0);
                    b33Var2.q(false);
                    return dj9Var;
                }
                if (qb7Var.equals(mb7.a)) {
                    b33Var2.b0(1096994448);
                    ah.j(un9.i(R.string.recognition_no_match, b33Var2), un9.i(R.string.recognition_no_match_hint, b33Var2), un9.i(R.string.recognition_try_again, b33Var2), f13Var3, b33Var2, 0);
                    b33Var2.q(false);
                    return dj9Var;
                }
                if (!(qb7Var instanceof kb7)) {
                    throw yf9.c(b33Var2, 1096972509, false);
                }
                b33Var2.b0(-352661858);
                db7 db7Var = ((kb7) qb7Var).a;
                int iOrdinal = db7Var.ordinal();
                if (iOrdinal == 0) {
                    numValueOf = Integer.valueOf(R.string.recognition_error_permission);
                } else if (iOrdinal == 1) {
                    numValueOf = Integer.valueOf(R.string.recognition_error_microphone);
                } else if (iOrdinal == 2) {
                    numValueOf = Integer.valueOf(R.string.recognition_error_network);
                } else if (iOrdinal == 3) {
                    numValueOf = Integer.valueOf(R.string.recognition_error_busy);
                } else if (iOrdinal == 4) {
                    numValueOf = Integer.valueOf(R.string.recognition_error_unavailable);
                } else {
                    if (iOrdinal != 5) {
                        k91.d();
                        return null;
                    }
                    numValueOf = null;
                }
                if (db7Var == db7.X && ((Boolean) zq5Var.getValue()).booleanValue()) {
                    b33Var2.b0(-351929917);
                    String strI = un9.i(R.string.recognition_error, b33Var2);
                    numValueOf.getClass();
                    String strI2 = un9.i(numValueOf.intValue(), b33Var2);
                    String strI3 = un9.i(R.string.recognition_open_settings, b33Var2);
                    Context context2 = this.Z;
                    boolean zI7 = b33Var2.i(context2);
                    Object objP8 = b33Var2.P();
                    if (zI7 || objP8 == obj5) {
                        objP8 = new l(context2, (byte) 13);
                        b33Var2.k0(objP8);
                    }
                    ah.j(strI, strI2, strI3, (f13) objP8, b33Var2, 0);
                    b33Var2.q(false);
                } else {
                    b33Var2.b0(-351652529);
                    String strI4 = un9.i(R.string.recognition_error, b33Var2);
                    if (numValueOf == null) {
                        b33Var2.b0(-351566660);
                        b33Var2.q(false);
                        str = null;
                    } else {
                        b33Var2.b0(-351566659);
                        String strI5 = un9.i(numValueOf.intValue(), b33Var2);
                        b33Var2.q(false);
                        str = strI5;
                    }
                    ah.j(strI4, str, un9.i(R.string.recognition_try_again, b33Var2), f13Var3, b33Var2, 0);
                    b33Var2.q(false);
                }
                b33Var2.q(false);
                return dj9Var;
        }
    }

    public /* synthetic */ jf4(dg4 dg4Var, wp7 wp7Var, Context context, im1 im1Var, List list, String str, pj8 pj8Var) {
        this.h0 = dg4Var;
        this.i0 = wp7Var;
        this.Z = context;
        this.Y = im1Var;
        this.j0 = list;
        this.k0 = str;
        this.l0 = pj8Var;
    }
}

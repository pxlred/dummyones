package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pq4 implements y13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ zq5 Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ pq4(bq bqVar, f13 f13Var, zq5 zq5Var, th6 th6Var, List list, Map map) {
        this.Z = bqVar;
        this.h0 = list;
        this.i0 = map;
        this.Y = zq5Var;
        this.j0 = th6Var;
        this.k0 = f13Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        byte b = this.X;
        zq5 zq5Var = this.Y;
        fk6 fk6Var = null;
        f13 f13Var = null;
        Object obj5 = null;
        fk6Var = null;
        zh0 zh0Var = kf1.a;
        dj9 dj9Var = dj9.a;
        Object[] objArr = 0;
        Object obj6 = this.k0;
        Object obj7 = this.j0;
        Object obj8 = this.i0;
        Object obj9 = this.h0;
        Object obj10 = this.Z;
        boolean z = true;
        switch (b) {
            case 0:
                bq bqVar = (bq) obj10;
                List list = (List) obj9;
                Map map = (Map) obj8;
                th6 th6Var = (th6) obj7;
                f13 f13Var2 = (f13) obj6;
                String str = (String) obj2;
                lf1 lf1Var = (lf1) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((in) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= ((b33) lf1Var).g(str) ? 32 : 16;
                }
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 145) != 144)) {
                    if (str != null && list != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (tt3.o0(((fk6) next).a, str)) {
                                    obj5 = next;
                                }
                            }
                        }
                        fk6Var = (fk6) obj5;
                    }
                    if (fk6Var == null) {
                        b33Var.b0(520078527);
                        boolean zG = b33Var.g(zq5Var);
                        Object objP = b33Var.P();
                        if (zG || objP == zh0Var) {
                            objP = new mq4(zq5Var, objArr == true ? 1 : 0);
                            b33Var.k0(objP);
                        }
                        uq4.c(bqVar, list, map, (h13) objP, b33Var, 8);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(520169698);
                        boolean zG2 = b33Var.g(zq5Var);
                        Object objP2 = b33Var.P();
                        if (zG2 || objP2 == zh0Var) {
                            objP2 = new aq4(zq5Var, (byte) 1);
                            b33Var.k0(objP2);
                        }
                        uq4.d(bqVar, th6Var, fk6Var, (f13) objP2, f13Var2, b33Var, 72);
                        b33Var.q(false);
                    }
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                String str2 = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                str2.getClass();
                Boolean bool = Boolean.TRUE;
                zq5 zq5Var2 = this.Y;
                zq5Var2.setValue(bool);
                rr5.Y((im1) obj9, null, null, new at4((bq) obj10, str2, zBooleanValue, zBooleanValue2, zBooleanValue3, (wp7) obj8, (Context) obj7, zq5Var2, (zq5) obj6, null), 3);
                return dj9Var;
            case 2:
                f13 f13Var3 = (f13) obj6;
                f13 f13Var4 = (f13) obj10;
                f13 f13Var5 = (f13) obj9;
                b86 b86Var = (b86) obj8;
                String str3 = (String) obj7;
                hx6 hx6Var = (hx6) obj2;
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((in) obj).getClass();
                hx6Var.getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= (iIntValue2 & 64) == 0 ? ((b33) lf1Var2).g(hx6Var) : ((b33) lf1Var2).i(hx6Var) ? 32 : 16;
                }
                int i = iIntValue2;
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(i & 1, (i & 145) != 144)) {
                    b33Var2.V();
                } else if (hx6Var.equals(ex6.a)) {
                    b33Var2.b0(2124045631);
                    ll5 ll5VarH = l68.h(l68.f(il5.b, 1.0f), 320.0f);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5VarH);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(p74.W0);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, b85VarC);
                    nl8.B(b33Var2, t.N0, sb6VarM);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB);
                    r55.b(null, 36.0f, 0L, b33Var2, 48, 5);
                    b33Var2.q(true);
                    b33Var2.q(false);
                } else if (hx6Var.equals(gx6.a)) {
                    b33Var2.b0(2124050510);
                    String strI = un9.i(R.string.profile_unavailable, b33Var2);
                    Object objP3 = b33Var2.P();
                    if (objP3 == zh0Var) {
                        objP3 = new yi6((byte) 23);
                        b33Var2.k0(objP3);
                    }
                    k07.f(strI, null, (f13) objP3, b33Var2, 432);
                    b33Var2.q(false);
                } else if (hx6Var instanceof dx6) {
                    b33Var2.b0(2124053832);
                    String strI2 = un9.i(((dx6) hx6Var).a, b33Var2);
                    String strI3 = un9.i(R.string.profile_retry, b33Var2);
                    Object objP4 = b33Var2.P();
                    if (objP4 == zh0Var) {
                        objP4 = new he(b86Var, (byte) 1);
                        b33Var2.k0(objP4);
                    }
                    k07.f(strI2, strI3, (f13) objP4, b33Var2, 384);
                    b33Var2.q(false);
                } else {
                    if (!(hx6Var instanceof fx6)) {
                        throw yf9.c(b33Var2, 2124044393, false);
                    }
                    b33Var2.b0(2124059104);
                    h07 h07Var = ((fx6) hx6Var).a;
                    if (f13Var5 == null) {
                        b33Var2.b0(1421571932);
                        b33Var2.q(false);
                    } else {
                        b33Var2.b0(1421571933);
                        boolean zG3 = b33Var2.g(f13Var5) | b33Var2.g(str3);
                        zq5 zq5Var3 = this.Y;
                        boolean zG4 = zG3 | b33Var2.g(zq5Var3);
                        if ((i & 112) != 32 && ((i & 64) == 0 || !b33Var2.i(hx6Var))) {
                            z = false;
                        }
                        boolean z2 = zG4 | z;
                        Object objP5 = b33Var2.P();
                        if (z2 || objP5 == zh0Var) {
                            objP5 = new ii6((Object) f13Var5, (Object) str3, (Object) hx6Var, (Object) zq5Var3, (byte) 5);
                            b33Var2.k0(objP5);
                        }
                        f13Var = (f13) objP5;
                        b33Var2.q(false);
                    }
                    k07.g(h07Var, f13Var3, f13Var4, f13Var, b33Var2, 48);
                    b33Var2.q(false);
                }
                return dj9Var;
            default:
                ta7 ta7Var = (ta7) obj10;
                List list2 = (List) obj9;
                im1 im1Var = (im1) obj8;
                Context context = (Context) obj7;
                pj8 pj8Var = (pj8) obj6;
                int iIntValue3 = ((Integer) obj2).intValue();
                lf1 lf1Var3 = (lf1) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((in) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= ((b33) lf1Var3).e(iIntValue3) ? 32 : 16;
                }
                int i2 = iIntValue4;
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(i2 & 1, (i2 & 145) != 144)) {
                    v87 v87Var = (v87) list2.get(iIntValue3);
                    lj3 lj3Var = (lj3) pj8Var.getValue();
                    boolean zBooleanValue4 = ((Boolean) zq5Var.getValue()).booleanValue();
                    boolean zI = b33Var3.i(im1Var) | b33Var3.i(context) | b33Var3.i(ta7Var);
                    Object objP6 = b33Var3.P();
                    if (zI || objP6 == zh0Var) {
                        objP6 = new s04(im1Var, zq5Var, context, ta7Var);
                        b33Var3.k0(objP6);
                    }
                    s38.U(ta7Var, v87Var, lj3Var, zBooleanValue4, (f13) ((h23) objP6), b33Var3, ta7.h);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
        }
    }

    public /* synthetic */ pq4(im1 im1Var, zq5 zq5Var, bq bqVar, wp7 wp7Var, Context context, zq5 zq5Var2) {
        this.h0 = im1Var;
        this.Y = zq5Var;
        this.Z = bqVar;
        this.i0 = wp7Var;
        this.j0 = context;
        this.k0 = zq5Var2;
    }

    public /* synthetic */ pq4(f13 f13Var, f13 f13Var2, f13 f13Var3, zq5 zq5Var, b86 b86Var, String str) {
        this.k0 = f13Var;
        this.Z = f13Var2;
        this.h0 = f13Var3;
        this.i0 = b86Var;
        this.j0 = str;
        this.Y = zq5Var;
    }

    public /* synthetic */ pq4(ta7 ta7Var, List list, im1 im1Var, Context context, pj8 pj8Var, zq5 zq5Var) {
        this.Z = ta7Var;
        this.h0 = list;
        this.i0 = im1Var;
        this.j0 = context;
        this.k0 = pj8Var;
        this.Y = zq5Var;
    }
}

package defpackage;

import ai.onnxruntime.R;
import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class as7 implements x13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ as7(boolean z, f13 f13Var, Context context, wp7 wp7Var, xb8 xb8Var, boolean z2) {
        this.Y = z;
        this.h0 = f13Var;
        this.i0 = context;
        this.j0 = wp7Var;
        this.k0 = xb8Var;
        this.Z = z2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        zh0 zh0Var;
        b33 b33Var;
        ll5 ll5VarH;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var2 = kf1.a;
        Object obj4 = this.k0;
        Object obj5 = this.j0;
        Object obj6 = this.i0;
        Object obj7 = this.h0;
        boolean z = this.Y;
        switch (b) {
            case 0:
                bf3 bf3Var = oz.z;
                k76 k76Var = (k76) obj7;
                p08 p08Var = (p08) obj6;
                pj8 pj8Var = (pj8) obj5;
                h13 h13Var = (h13) obj4;
                qe0 qe0Var = (qe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                qe0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(qe0Var) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else {
                    float fD = (qe0Var.d() / 2.0f) + 0.0f;
                    float fAbs = z ? ((1.0f - Math.abs((((Number) pj8Var.getValue()).floatValue() * 2.0f) - 1.0f)) * 0.1f) + 1.0f : 1.0f;
                    float fFloatValue = (((Number) pj8Var.getValue()).floatValue() * fD) + 0.0f;
                    il5 il5Var = il5.b;
                    ll5 ll5VarC0 = sg0.c0(il5Var, fFloatValue, 0.0f, 2);
                    boolean zD = b33Var2.d(fAbs);
                    Object objP = b33Var2.P();
                    if (zD || objP == zh0Var2) {
                        objP = new mq6(fAbs, (byte) 10);
                        b33Var2.k0(objP);
                    }
                    ll5 ll5VarN = l68.n(yd5.C(ll5VarC0, (h13) objP), fD, qe0Var.c());
                    if (k76Var.n) {
                        zh0Var = zh0Var2;
                        ll5VarH = bi1.j(bi1.h(rr5.B(il5Var, p08Var), p81.c(-4294967296L, 0.14f), bf3Var), 0.8f, p81.c(-4294967296L, 0.12f), p08Var);
                        b33Var = b33Var2;
                    } else {
                        zh0Var = zh0Var2;
                        b33Var = b33Var2;
                        ll5VarH = bi1.h(rr5.B(t32.N(il5Var, 3.0f, p08Var, p81.c(-72057594037927936L, 0.08f), p81.c(-72057594037927936L, 0.14f), 4), p08Var), k76Var.b, bf3Var);
                    }
                    de0.a(ll5VarN.c(ll5VarH), b33Var, 0);
                    mp2 mp2Var = l68.c;
                    el7 el7VarA = cl7.a(rw.c, t.s0, b33Var, 0);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, mp2Var);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, el7VarA);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    String strI = un9.i(R.string.search_source_youtube, b33Var);
                    boolean z2 = this.Z;
                    boolean z3 = !z2;
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    e84 e84Var = new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    boolean zG = b33Var.g(h13Var);
                    Object objP2 = b33Var.P();
                    if (zG || objP2 == zh0Var) {
                        objP2 = new ep1(h13Var, (byte) 16);
                        b33Var.k0(objP2);
                    }
                    ps7.s(strI, z3, e84Var, (f13) objP2, b33Var, 0);
                    String strI2 = un9.i(R.string.search_source_device, b33Var);
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    e84 e84Var2 = new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    boolean zG2 = b33Var.g(h13Var);
                    Object objP3 = b33Var.P();
                    if (zG2 || objP3 == zh0Var) {
                        objP3 = new ep1(h13Var, (byte) 17);
                        b33Var.k0(objP3);
                    }
                    ps7.s(strI2, z2, e84Var2, (f13) objP3, b33Var, 0);
                    b33Var.q(true);
                    break;
                }
            default:
                final f13 f13Var = (f13) obj7;
                final Context context = (Context) obj6;
                final wp7 wp7Var = (wp7) obj5;
                final xb8 xb8Var = (xb8) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var3 = (b33) lf1Var2;
                if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else {
                    if (z) {
                        b33Var3.b0(1627902043);
                        b33Var3.q(false);
                    } else {
                        b33Var3.b0(1627646417);
                        hl3 hl3Var = tq1.o;
                        e86 e86Var = di3.a;
                        hl3 hl3VarF = wl1.f(hl3Var, "radio");
                        String strI3 = un9.i(R.string.menus_start_radio, b33Var3);
                        String strI4 = un9.i(R.string.menus_desc_radio, b33Var3);
                        boolean zG3 = b33Var3.g(f13Var) | b33Var3.i(context) | b33Var3.i(wp7Var) | b33Var3.i(xb8Var);
                        Object objP4 = b33Var3.P();
                        if (zG3 || objP4 == zh0Var2) {
                            final byte b2 = 0;
                            f13 f13Var2 = new f13() { // from class: b04
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b3 = b2;
                                    dj9 dj9Var2 = dj9.a;
                                    xb8 xb8Var2 = xb8Var;
                                    f13 f13Var3 = f13Var;
                                    switch (b3) {
                                        case 0:
                                            f13Var3.a();
                                            oc9 oc9VarD0 = n72.d0(xb8Var2);
                                            Context context2 = context;
                                            context2.getClass();
                                            rr5.Y(qh5.a, null, null, new i53(wp7Var, context2, oc9VarD0, (ek1) null, (byte) 28), 3);
                                            break;
                                        case 1:
                                            f13Var3.a();
                                            t04 t04Var = new t04(xb8Var2, null, (byte) 0);
                                            Context context3 = context;
                                            context3.getClass();
                                            rr5.Y(qh5.a, null, null, new rg5(context3, wp7Var, t04Var, null, (byte) 1), 3);
                                            break;
                                        default:
                                            f13Var3.a();
                                            t04 t04Var2 = new t04(xb8Var2, null, (byte) 1);
                                            Context context4 = context;
                                            context4.getClass();
                                            rr5.Y(qh5.a, null, null, new rg5(context4, wp7Var, t04Var2, null, (byte) 0), 3);
                                            break;
                                    }
                                    return dj9Var2;
                                }
                            };
                            b33Var3.k0(f13Var2);
                            objP4 = f13Var2;
                        }
                        kz7.p(hl3VarF, strI3, strI4, false, 0L, null, null, false, (f13) objP4, b33Var3, 0, 504);
                        b33Var3.q(false);
                    }
                    if (this.Z) {
                        b33Var3.b0(1627937228);
                        hl3 hl3VarD = n72.D();
                        e86 e86Var2 = di3.a;
                        hl3 hl3VarD2 = um2.d(hl3VarD, "playlist_play");
                        String strI5 = un9.i(R.string.menus_play_next, b33Var3);
                        boolean zG4 = b33Var3.g(f13Var) | b33Var3.i(context) | b33Var3.i(wp7Var) | b33Var3.i(xb8Var);
                        Object objP5 = b33Var3.P();
                        if (zG4 || objP5 == zh0Var2) {
                            final byte b3 = 1;
                            f13 f13Var3 = new f13() { // from class: b04
                                @Override // defpackage.f13
                                public final Object a() {
                                    byte b32 = b3;
                                    dj9 dj9Var2 = dj9.a;
                                    xb8 xb8Var2 = xb8Var;
                                    f13 f13Var32 = f13Var;
                                    switch (b32) {
                                        case 0:
                                            f13Var32.a();
                                            oc9 oc9VarD0 = n72.d0(xb8Var2);
                                            Context context2 = context;
                                            context2.getClass();
                                            rr5.Y(qh5.a, null, null, new i53(wp7Var, context2, oc9VarD0, (ek1) null, (byte) 28), 3);
                                            break;
                                        case 1:
                                            f13Var32.a();
                                            t04 t04Var = new t04(xb8Var2, null, (byte) 0);
                                            Context context3 = context;
                                            context3.getClass();
                                            rr5.Y(qh5.a, null, null, new rg5(context3, wp7Var, t04Var, null, (byte) 1), 3);
                                            break;
                                        default:
                                            f13Var32.a();
                                            t04 t04Var2 = new t04(xb8Var2, null, (byte) 1);
                                            Context context4 = context;
                                            context4.getClass();
                                            rr5.Y(qh5.a, null, null, new rg5(context4, wp7Var, t04Var2, null, (byte) 0), 3);
                                            break;
                                    }
                                    return dj9Var2;
                                }
                            };
                            b33Var3.k0(f13Var3);
                            objP5 = f13Var3;
                        }
                        kz7.p(hl3VarD2, strI5, null, false, 0L, null, null, false, (f13) objP5, b33Var3, 0, 508);
                        b33Var3.q(false);
                    } else {
                        b33Var3.b0(1628197659);
                        b33Var3.q(false);
                    }
                    hl3 hl3Var2 = tq1.n;
                    e86 e86Var3 = di3.a;
                    hl3 hl3VarF2 = wl1.f(hl3Var2, "queue");
                    String strI6 = un9.i(R.string.menus_add_to_queue, b33Var3);
                    boolean zG5 = b33Var3.g(f13Var) | b33Var3.i(context) | b33Var3.i(wp7Var) | b33Var3.i(xb8Var);
                    Object objP6 = b33Var3.P();
                    if (zG5 || objP6 == zh0Var2) {
                        final byte b4 = 2;
                        f13 f13Var4 = new f13() { // from class: b04
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b32 = b4;
                                dj9 dj9Var2 = dj9.a;
                                xb8 xb8Var2 = xb8Var;
                                f13 f13Var32 = f13Var;
                                switch (b32) {
                                    case 0:
                                        f13Var32.a();
                                        oc9 oc9VarD0 = n72.d0(xb8Var2);
                                        Context context2 = context;
                                        context2.getClass();
                                        rr5.Y(qh5.a, null, null, new i53(wp7Var, context2, oc9VarD0, (ek1) null, (byte) 28), 3);
                                        break;
                                    case 1:
                                        f13Var32.a();
                                        t04 t04Var = new t04(xb8Var2, null, (byte) 0);
                                        Context context3 = context;
                                        context3.getClass();
                                        rr5.Y(qh5.a, null, null, new rg5(context3, wp7Var, t04Var, null, (byte) 1), 3);
                                        break;
                                    default:
                                        f13Var32.a();
                                        t04 t04Var2 = new t04(xb8Var2, null, (byte) 1);
                                        Context context4 = context;
                                        context4.getClass();
                                        rr5.Y(qh5.a, null, null, new rg5(context4, wp7Var, t04Var2, null, (byte) 0), 3);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var3.k0(f13Var4);
                        objP6 = f13Var4;
                    }
                    kz7.p(hl3VarF2, strI6, null, false, 0L, null, null, false, (f13) objP6, b33Var3, 0, 508);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ as7(boolean z, k76 k76Var, p08 p08Var, vm vmVar, boolean z2, h13 h13Var) {
        this.Y = z;
        this.h0 = k76Var;
        this.i0 = p08Var;
        this.j0 = vmVar;
        this.Z = z2;
        this.k0 = h13Var;
    }
}

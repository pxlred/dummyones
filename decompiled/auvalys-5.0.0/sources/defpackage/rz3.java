package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rz3 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ rz3(k76 k76Var, lm5 lm5Var, boolean z, it6 it6Var, fp6 fp6Var, jp6 jp6Var) {
        this.X = (byte) 2;
        this.Z = k76Var;
        this.h0 = lm5Var;
        this.Y = z;
        this.i0 = it6Var;
        this.j0 = fp6Var;
        this.k0 = jp6Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        hl3 hl3VarJ;
        zq5 zq5Var;
        zq5 zq5Var2;
        tm5 tm5Var;
        jp6 jp6Var;
        boolean z;
        int i;
        or6 or6Var;
        rb2 rb2Var;
        fk7 fk7Var;
        ll5 ll5VarJ;
        byte b = this.X;
        il5 il5Var = il5.b;
        boolean z2 = this.Y;
        do3 do3Var = p74.W0;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        Object obj4 = this.k0;
        Object obj5 = this.j0;
        Object obj6 = this.i0;
        Object obj7 = this.h0;
        Object obj8 = this.Z;
        switch (b) {
            case 0:
                boolean z3 = false;
                bq bqVar = (bq) obj8;
                String str = (String) obj7;
                String str2 = (String) obj6;
                String str3 = (String) obj5;
                yt ytVar = (yt) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                if ((iIntValue & 17) != 16) {
                    z3 = true;
                }
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, z3)) {
                    boolean z4 = this.Y;
                    hl3 hl3Var = cd4.a;
                    if (z4) {
                        e86 e86Var = di3.a;
                        hl3VarJ = di3.a("check", new do3((byte) 27));
                    } else {
                        hl3VarJ = cd4.j();
                    }
                    String strI = un9.i(z4 ? R.string.menus_subscribed : R.string.menus_subscribe, b33Var);
                    boolean zI = b33Var.i(bqVar) | b33Var.g(str) | b33Var.g(str2) | b33Var.g(str3) | b33Var.i(ytVar) | b33Var.h(z4);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        pu puVar = new pu((byte) 2, (Object) bqVar, (Object) str, (Object) str2, (Object) str3, (Object) ytVar, z4);
                        b33Var.k0(puVar);
                        objP = puVar;
                    }
                    kz7.p(hl3VarJ, strI, null, false, 0L, null, null, false, (f13) objP, b33Var, 0, 508);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                y13 y13Var = (y13) obj8;
                zq5 zq5Var3 = (zq5) obj7;
                zq5 zq5Var4 = (zq5) obj6;
                zq5 zq5Var5 = (zq5) obj5;
                zq5 zq5Var6 = (zq5) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 4.0f, 0.0f, 20.0f, 5);
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5VarJ0);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var2, ne1Var, ka1VarA);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var2, ne1Var2, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var2, ne1Var3, numValueOf);
                    nl8.y(b33Var2);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var2, ne1Var4, ll5VarB);
                    k02.k(un9.i(R.string.live_create_title, b33Var2), b33Var2, 0);
                    d6.j(b33Var2, l68.h(il5Var, 14.0f));
                    ll5 ll5VarH0 = rr5.h0(il5Var, 20.0f, 0.0f, 2);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH0);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var, b85VarC);
                    nl8.B(b33Var2, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                    nl8.B(b33Var2, ne1Var4, ll5VarB2);
                    String str4 = (String) zq5Var3.getValue();
                    boolean zG = b33Var2.g(zq5Var3);
                    Object objP2 = b33Var2.P();
                    if (zG || objP2 == zh0Var) {
                        objP2 = new mq4(zq5Var3, (byte) 8);
                        b33Var2.k0(objP2);
                    }
                    s22.b(str4, (h13) objP2, null, un9.i(R.string.live_room_name, b33Var2), null, false, 0, new k54(3, 0, 7, 118), false, null, b33Var2, 12582912, 3956);
                    wl1.v(b33Var2, true, il5Var, 8.0f, b33Var2);
                    String strI2 = un9.i(R.string.live_room_public, b33Var2);
                    boolean zBooleanValue = ((Boolean) zq5Var4.getValue()).booleanValue();
                    Object objP3 = b33Var2.P();
                    if (objP3 == zh0Var) {
                        objP3 = new mq4(zq5Var4, (byte) 9);
                        b33Var2.k0(objP3);
                    }
                    k02.j(strI2, zBooleanValue, (h13) objP3, b33Var2, 384);
                    String strI3 = un9.i(R.string.live_room_control_all, b33Var2);
                    boolean zBooleanValue2 = ((Boolean) zq5Var5.getValue()).booleanValue();
                    Object objP4 = b33Var2.P();
                    if (objP4 == zh0Var) {
                        zq5Var = zq5Var5;
                        objP4 = new mq4(zq5Var, (byte) 6);
                        b33Var2.k0(objP4);
                    } else {
                        zq5Var = zq5Var5;
                    }
                    k02.j(strI3, zBooleanValue2, (h13) objP4, b33Var2, 384);
                    String strI4 = un9.i(R.string.live_room_suggest, b33Var2);
                    boolean zBooleanValue3 = ((Boolean) zq5Var6.getValue()).booleanValue();
                    Object objP5 = b33Var2.P();
                    if (objP5 == zh0Var) {
                        zq5Var2 = zq5Var6;
                        objP5 = new mq4(zq5Var2, (byte) 7);
                        b33Var2.k0(objP5);
                    } else {
                        zq5Var2 = zq5Var6;
                    }
                    k02.j(strI4, zBooleanValue3, (h13) objP5, b33Var2, 384);
                    String strK = wl1.k(16.0f, R.string.live_create_button, b33Var2, b33Var2, il5Var);
                    boolean z5 = !rp8.e0((String) zq5Var3.getValue());
                    ll5 ll5VarH02 = rr5.h0(il5Var, 20.0f, 0.0f, 2);
                    boolean zG2 = b33Var2.g(y13Var) | b33Var2.g(zq5Var3);
                    Object objP6 = b33Var2.P();
                    if (zG2 || objP6 == zh0Var) {
                        qh qhVar = new qh((Object) y13Var, (Object) zq5Var3, (Object) zq5Var4, (Object) zq5Var, (Object) zq5Var2, (byte) 15);
                        b33Var2.k0(qhVar);
                        objP6 = qhVar;
                    }
                    l80.o(strK, this.Y, z5, ll5VarH02, (f13) objP6, b33Var2, 3072, 0);
                    b33Var2.q(true);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            case 2:
                k76 k76Var = (k76) obj8;
                lm5 lm5Var = (lm5) obj7;
                it6 it6Var = (it6) obj6;
                fp6 fp6Var = (fp6) obj5;
                jp6 jp6Var2 = (jp6) obj4;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var3.V();
                    return dj9Var;
                }
                ll5 ll5VarJ02 = rr5.j0(rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 20.0f, 7);
                ka1 ka1VarA2 = ia1.a(rw.e, t.v0, b33Var3, 0);
                int iHashCode3 = Long.hashCode(b33Var3.U);
                sb6 sb6VarM3 = b33Var3.m();
                ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarJ02);
                ff1.l.getClass();
                b33Var3.e0();
                if (b33Var3.T) {
                    b33Var3.l(do3Var);
                } else {
                    b33Var3.n0();
                }
                ne1 ne1Var5 = t.O0;
                nl8.B(b33Var3, ne1Var5, ka1VarA2);
                ne1 ne1Var6 = t.N0;
                nl8.B(b33Var3, ne1Var6, sb6VarM3);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                ne1 ne1Var7 = t.P0;
                nl8.B(b33Var3, ne1Var7, numValueOf2);
                nl8.y(b33Var3);
                ne1 ne1Var8 = t.M0;
                nl8.B(b33Var3, ne1Var8, ll5VarB3);
                String strI5 = un9.i(R.string.poster_sheet_title, b33Var3);
                rb2 rb2Var2 = i89.b;
                z69.b(strI5, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var2)).b, b33Var3, 0, 0, 131066);
                d6.j(b33Var3, l68.h(il5Var, 12.0f));
                tm5 tm5Var2 = tm5.Y;
                tm5 tm5Var3 = tm5.Z;
                tm5 tm5Var4 = tm5.h0;
                List listZ = r55.Z(tm5Var2, tm5Var3, tm5Var4);
                tm5 tm5Var5 = lm5Var.a;
                boolean zH = b33Var3.h(z2) | b33Var3.i(it6Var);
                Object objP7 = b33Var3.P();
                if (zH || objP7 == zh0Var) {
                    objP7 = new pr6(z2, it6Var, (byte) 5);
                    b33Var3.k0(objP7);
                }
                cv3.b(listZ, tm5Var5, (h13) objP7, null, false, new oq6((byte) 8), b33Var3, 6, 24);
                if (tm5Var5 == tm5Var4) {
                    b33Var3.b0(663156540);
                    v62.s(R.string.poster_format, 0, b33Var3);
                    im2 im2Var = im2.Y;
                    im2 im2Var2 = im2.Z;
                    List listZ2 = r55.Z(im2Var, im2Var2);
                    im2 im2Var3 = fp6Var.l;
                    int i2 = fp6Var.m;
                    tm5Var = tm5Var5;
                    or6 or6Var2 = fp6Var.a;
                    boolean zH2 = b33Var3.h(z2) | b33Var3.i(it6Var);
                    jp6Var = jp6Var2;
                    Object objP8 = b33Var3.P();
                    if (zH2 || objP8 == zh0Var) {
                        or6Var = or6Var2;
                        objP8 = new pr6(z2, it6Var, (byte) 6);
                        b33Var3.k0(objP8);
                    } else {
                        or6Var = or6Var2;
                    }
                    cv3.b(listZ2, im2Var3, (h13) objP8, null, false, new oq6((byte) 9), b33Var3, 6, 24);
                    if (fp6Var.l == im2Var2) {
                        b33Var3.b0(663649254);
                        v62.s(R.string.poster_quality, 0, b33Var3);
                        el7 el7VarA = cl7.a(rw.c, t.t0, b33Var3, 48);
                        int iHashCode4 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM4 = b33Var3.m();
                        ll5 ll5VarB4 = bi1.B(b33Var3, il5Var);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(do3Var);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, ne1Var5, el7VarA);
                        nl8.B(b33Var3, ne1Var6, sb6VarM4);
                        fo0.t(iHashCode4, b33Var3, ne1Var7, b33Var3);
                        nl8.B(b33Var3, ne1Var8, ll5VarB4);
                        rb2Var = rb2Var2;
                        z69.b(i2 + "%", l68.o(il5Var, 52.0f), k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var)).c, b33Var3, 48, 0, 131064);
                        float fA = v62.A((i2 - 50) / 50.0f, 0.0f, 1.0f);
                        e84 e84Var = new e84(1.0f, true);
                        boolean z6 = !z2;
                        boolean zI2 = b33Var3.i(it6Var);
                        Object objP9 = b33Var3.P();
                        if (zI2 || objP9 == zh0Var) {
                            objP9 = new uq6(it6Var, (byte) 11);
                            b33Var3.k0(objP9);
                        }
                        h13 h13Var = (h13) objP9;
                        boolean zI3 = b33Var3.i(it6Var);
                        Object objP10 = b33Var3.P();
                        if (zI3 || objP10 == zh0Var) {
                            objP10 = new iq6(it6Var, (byte) 14);
                            b33Var3.k0(objP10);
                        }
                        rw.b(fA, h13Var, e84Var, null, 0, z6, (f13) objP10, 0L, 0L, 0L, b33Var3, 0, 3992);
                        b33Var3.q(true);
                        b33Var3.q(false);
                    } else {
                        rb2Var = rb2Var2;
                        b33Var3.b0(664368082);
                        b33Var3.q(false);
                    }
                    d6.j(b33Var3, l68.h(il5Var, 8.0f));
                    or6 or6Var3 = or6Var;
                    z69.b(un9.j(R.string.poster_size_info, new Object[]{Integer.valueOf(or6Var3.X), Integer.valueOf(or6Var3.Y), tt3.L0(or6Var3, b33Var3)}, b33Var3), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var)).e, b33Var3, 0, 0, 131066);
                    z = false;
                    b33Var3.q(false);
                    i = 8;
                } else {
                    tm5Var = tm5Var5;
                    jp6Var = jp6Var2;
                    z = false;
                    b33Var3.b0(664569272);
                    i = 8;
                    v62.l(it6Var, z2, b33Var3, 8);
                    b33Var3.q(false);
                }
                d6.j(b33Var3, l68.h(il5Var, 16.0f));
                jp6 jp6Var3 = jp6Var;
                if (jp6Var3 instanceof ip6) {
                    b33Var3.b0(-394198782);
                    v62.k(it6Var, (ip6) jp6Var3, b33Var3, i);
                    b33Var3.q(z);
                } else if (jp6Var3 instanceof gp6) {
                    b33Var3.b0(-394196893);
                    v62.u(it6Var, (gp6) jp6Var3, b33Var3, 72);
                    b33Var3.q(z);
                } else {
                    if (!tt3.o0(jp6Var3, hp6.a)) {
                        throw yf9.c(b33Var3, -394200475, z);
                    }
                    b33Var3.b0(-394195064);
                    v62.j(it6Var, tm5Var, b33Var3, 8);
                    b33Var3.q(z);
                }
                b33Var3.q(true);
                return dj9Var;
            default:
                k76 k76Var2 = (k76) obj8;
                ta7 ta7Var = (ta7) obj7;
                im1 im1Var = (im1) obj6;
                Context context = (Context) obj5;
                zq5 zq5Var7 = (zq5) obj4;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    Object objP11 = b33Var4.P();
                    if (objP11 == zh0Var) {
                        objP11 = fo0.h(b33Var4);
                    }
                    aq5 aq5Var = (aq5) objP11;
                    il5 il5Var2 = il5.b;
                    ll5 ll5VarQ = t32.Q(l68.m(rr5.j0(il5Var2, 0.0f, 0.0f, 8.0f, 0.0f, 11), 40.0f), aq5Var, 0.92f, b33Var4, 438);
                    if (z2) {
                        b33Var4.b0(1518273750);
                        fk7Var = hk7.a;
                        ll5VarJ = t32.o(il5Var2, fk7Var, b33Var4, 2);
                        b33Var4.q(false);
                    } else {
                        b33Var4.b0(1518275038);
                        b33Var4.q(false);
                        long j = k76Var2.d;
                        fk7Var = hk7.a;
                        ll5VarJ = bi1.j(il5Var2, 1.0f, j, fk7Var);
                    }
                    ll5 ll5VarB5 = rr5.B(ll5VarQ.c(ll5VarJ), fk7Var);
                    xi7 xi7VarA = li7.a(false, 0.0f, k76Var2.e, null, 251);
                    boolean z7 = (((Boolean) zq5Var7.getValue()).booleanValue() || ta7Var == null) ? false : true;
                    boolean zI4 = b33Var4.i(ta7Var) | b33Var4.i(im1Var) | b33Var4.i(context);
                    Object objP12 = b33Var4.P();
                    if (zI4 || objP12 == zh0Var) {
                        objP12 = new ii6((Object) ta7Var, (Object) im1Var, (Object) zq5Var7, context, (byte) 8);
                        b33Var4.k0(objP12);
                    }
                    ll5 ll5VarY = eh9.Y(ll5VarB5, aq5Var, xi7VarA, z7, null, null, (f13) objP12, 24);
                    b85 b85VarC2 = de0.c(t.n0, false);
                    int iHashCode5 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM5 = b33Var4.m();
                    ll5 ll5VarB6 = bi1.B(b33Var4, ll5VarY);
                    ff1.l.getClass();
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, t.O0, b85VarC2);
                    nl8.B(b33Var4, t.N0, sb6VarM5);
                    nl8.B(b33Var4, t.P0, Integer.valueOf(iHashCode5));
                    nl8.y(b33Var4);
                    nl8.B(b33Var4, t.M0, ll5VarB6);
                    if (((Boolean) zq5Var7.getValue()).booleanValue()) {
                        b33Var4.b0(2147392060);
                        r55.b(null, 18.0f, 0L, b33Var4, 48, 5);
                    } else {
                        b33Var4.b0(2144677778);
                        hl3 hl3Var2 = y4a.a;
                        fi3.a(di3.a("share", new rx9((byte) 5)), un9.i(R.string.you_share_title, b33Var4), l68.m(il5Var2, 20.0f), k76Var2.e, b33Var4, 384, 0);
                    }
                    b33Var4.q(false);
                    b33Var4.q(true);
                } else {
                    b33Var4.V();
                }
                return dj9Var;
        }
    }

    public /* synthetic */ rz3(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.X = b;
        this.Y = z;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
        this.k0 = obj5;
    }
}

package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.net.Uri;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class mi2 {
    public static final List a = r55.Z("31", "62", "125", "250", "500", "1k", "2k", "4k", "8k", "16k");

    /* JADX WARN: Removed duplicated region for block: B:109:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x075e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(wp7 wp7Var, lf1 lf1Var, int i) {
        b33 b33Var;
        x46 x46Var;
        f13 f13Var;
        bf3 bf3Var;
        xu9 xu9Var;
        nb0 nb0Var;
        Object obj;
        a30 a30Var;
        Object obj2;
        il5 il5Var;
        i88 i88Var;
        ne1 ne1Var;
        Object aaVar;
        float f;
        ne1 ne1Var2;
        Object obj3;
        boolean z;
        i88 i88Var2;
        xu9 xu9Var2;
        pe0 pe0Var;
        ne1 ne1Var3;
        xz6 xz6Var;
        boolean z2;
        long j;
        wp7 wp7Var2;
        boolean z3;
        boolean z4;
        Object objP;
        f13 f13Var2;
        pe0 pe0Var2;
        il5 il5Var2;
        ne1 ne1Var4;
        xz6 xz6Var2;
        ne1 ne1Var5;
        float f2;
        int i2;
        long j2;
        Object obj4;
        i88 i88Var3;
        String str;
        b33 b33Var2;
        boolean z5;
        wp7 wp7Var3 = wp7Var;
        xu9 xu9Var3 = bi1.o;
        nb0 nb0Var2 = t.q0;
        nb0 nb0Var3 = t.n0;
        x46 x46Var2 = wp7Var3.h;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-274407693);
        byte b = 4;
        int i3 = i | (b33Var3.i(wp7Var3) ? 4 : 2);
        byte b2 = 0;
        if (b33Var3.S(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) b33Var3.k(ch.b);
            Context applicationContext = context.getApplicationContext();
            zf2 zf2Var = wp7Var3.g;
            int i4 = i3 & 14;
            boolean zI = b33Var3.i(applicationContext) | (i4 == 4 || b33Var3.i(wp7Var3));
            Object objP2 = b33Var3.P();
            Object obj5 = kf1.a;
            if (zI || objP2 == obj5) {
                objP2 = new qh2(applicationContext, wp7Var3, b2);
                b33Var3.k0(objP2);
            }
            a30 a30Var2 = (a30) zf2Var.a((h13) objP2, "autoeq_state");
            e86 e86Var = a30Var2.k;
            Object objP3 = b33Var3.P();
            if (objP3 == obj5) {
                objP3 = new i88();
                b33Var3.k0(objP3);
            }
            i88 i88Var4 = (i88) objP3;
            Object objP4 = b33Var3.P();
            if (objP4 == obj5) {
                objP4 = mj7.s0(b33Var3);
                b33Var3.k0(objP4);
            }
            Object obj6 = (im1) objP4;
            Object obj7 = (u20) a30Var2.i.getValue();
            boolean zI2 = b33Var3.i(a30Var2) | (i4 == 4 || b33Var3.i(wp7Var3));
            Object objP5 = b33Var3.P();
            if (zI2 || objP5 == obj5) {
                objP5 = new by1(a30Var2, wp7Var3, b);
                b33Var3.k0(objP5);
            }
            f13 f13Var3 = (f13) objP5;
            boolean z6 = obj7 != null;
            boolean zG = b33Var3.g(f13Var3);
            Object objP6 = b33Var3.P();
            if (zG || objP6 == obj5) {
                x46Var = x46Var2;
                objP6 = new u50(f13Var3, (byte) 2);
                b33Var3.k0(objP6);
            } else {
                x46Var = x46Var2;
            }
            sd0.a(z6, (f13) objP6, b33Var3, 0, 0);
            Object obj8 = (t20) a30Var2.e.getValue();
            String str2 = (String) a30Var2.g.getValue();
            boolean zI3 = b33Var3.i(obj8) | b33Var3.i(a30Var2);
            Object objP7 = b33Var3.P();
            ek1 ek1Var = null;
            if (zI3 || objP7 == obj5) {
                objP7 = new gb(obj8, (Object) a30Var2, ek1Var, (byte) 6);
                b33Var3.k0(objP7);
            }
            mj7.X(str2, obj8, (v13) objP7, b33Var3);
            String strI = un9.i(R.string.sound_eq_autoeq_err_db, b33Var3);
            String strI2 = un9.i(R.string.sound_eq_autoeq_err_all, b33Var3);
            to3 to3Var = to3.i0;
            boolean z7 = obj7 == null && (a30Var2.a() == to3.X || a30Var2.a() == to3Var);
            mp2 mp2Var = l68.c;
            boolean z8 = z7;
            long j3 = oz.n0(b33Var3).a;
            bf3 bf3Var2 = oz.z;
            ll5 ll5VarH = bi1.h(mp2Var, j3, bf3Var2);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, ll5VarH);
            ff1.l.getClass();
            b33Var3.e0();
            boolean z9 = b33Var3.T;
            f13 f13Var4 = p74.W0;
            if (z9) {
                b33Var3.l(f13Var4);
            } else {
                b33Var3.n0();
            }
            ne1 ne1Var6 = t.O0;
            nl8.B(b33Var3, ne1Var6, b85VarC);
            ne1 ne1Var7 = t.N0;
            nl8.B(b33Var3, ne1Var7, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var8 = t.P0;
            nl8.B(b33Var3, ne1Var8, numValueOf);
            nl8.y(b33Var3);
            ne1 ne1Var9 = t.M0;
            nl8.B(b33Var3, ne1Var9, ll5VarB);
            vs vsVar = rw.e;
            nb0 nb0Var4 = nb0Var2;
            ka1 ka1VarA = ia1.a(vsVar, t.v0, b33Var3, 0);
            int iHashCode2 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM2 = b33Var3.m();
            ll5 ll5VarB2 = bi1.B(b33Var3, mp2Var);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(f13Var4);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var6, ka1VarA);
            nl8.B(b33Var3, ne1Var7, sb6VarM2);
            fo0.t(iHashCode2, b33Var3, ne1Var8, b33Var3);
            nl8.B(b33Var3, ne1Var9, ll5VarB2);
            il5 il5Var3 = il5.b;
            ll5 ll5VarH0 = rr5.h0(l68.h(bi1.O(l68.f(il5Var3, 1.0f), bi1.m), 64.0f), 4.0f, 0.0f, 2);
            mb0 mb0Var = t.t0;
            us usVar = rw.c;
            el7 el7VarA = cl7.a(usVar, mb0Var, b33Var3, 48);
            int iHashCode3 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM3 = b33Var3.m();
            ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarH0);
            b33Var3.e0();
            if (b33Var3.T) {
                f13Var = f13Var4;
                b33Var3.l(f13Var);
            } else {
                f13Var = f13Var4;
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var6, el7VarA);
            nl8.B(b33Var3, ne1Var7, sb6VarM3);
            fo0.t(iHashCode3, b33Var3, ne1Var8, b33Var3);
            nl8.B(b33Var3, ne1Var9, ll5VarB3);
            Object obj9 = obj7;
            f13 f13Var5 = f13Var;
            ah.f(f13Var3, null, false, null, null, null, oz.k, b33Var3, 1572864, 62);
            String strI3 = un9.i(obj9 == null ? R.string.sound_eq_autoeq_step1 : R.string.sound_eq_autoeq_step2, b33Var3);
            xz6 xz6Var3 = i89.b;
            z69.b(strI3, rr5.j0(new e84(1.0f, true), 4.0f, 0.0f, 0.0f, 0.0f, 14), oz.n0(b33Var3).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var3.k(xz6Var3)).b, 0L, hk8.h(20), ax2.l0, null, null, null, 0L, null, 0, hk8.h(26), null, 0, 16646137), b33Var3, 0, 24960, 110584);
            b33Var3.q(true);
            de0.a(bi1.h(l68.h(l68.f(il5Var3, 1.0f), 1.0f), p81.c(oz.n0(b33Var3).e, 0.1f), bf3Var2), b33Var3, 0);
            if (z8) {
                b33Var3.b0(-406902555);
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                ll5 ll5VarO = bi1.O(l68.f(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), xu9Var3);
                b85 b85VarC2 = de0.c(nb0Var3, false);
                int iHashCode4 = Long.hashCode(b33Var3.U);
                sb6 sb6VarM4 = b33Var3.m();
                ll5 ll5VarB4 = bi1.B(b33Var3, ll5VarO);
                b33Var3.e0();
                nb0Var = nb0Var3;
                if (b33Var3.T) {
                    b33Var3.l(f13Var5);
                } else {
                    b33Var3.n0();
                }
                nl8.B(b33Var3, ne1Var6, b85VarC2);
                nl8.B(b33Var3, ne1Var7, sb6VarM4);
                fo0.t(iHashCode4, b33Var3, ne1Var8, b33Var3);
                nl8.B(b33Var3, ne1Var9, ll5VarB4);
                ka1 ka1VarA2 = ia1.a(vsVar, t.w0, b33Var3, 48);
                int iHashCode5 = Long.hashCode(b33Var3.U);
                sb6 sb6VarM5 = b33Var3.m();
                ll5 ll5VarB5 = bi1.B(b33Var3, il5Var3);
                b33Var3.e0();
                if (b33Var3.T) {
                    b33Var3.l(f13Var5);
                } else {
                    b33Var3.n0();
                }
                nl8.B(b33Var3, ne1Var6, ka1VarA2);
                nl8.B(b33Var3, ne1Var7, sb6VarM5);
                fo0.t(iHashCode5, b33Var3, ne1Var8, b33Var3);
                nl8.B(b33Var3, ne1Var9, ll5VarB5);
                ll5 ll5VarH2 = bi1.h(rr5.B(l68.h(il5Var3, 40.0f), hk7.a(50)), oz.n0(b33Var3).h, bf3Var2);
                boolean zI4 = b33Var3.i(a30Var2) | b33Var3.i(obj6) | b33Var3.g(strI);
                Object objP8 = b33Var3.P();
                if (zI4) {
                    obj2 = obj5;
                } else {
                    obj2 = obj5;
                    if (objP8 != obj2) {
                        str = strI;
                        i88Var3 = i88Var4;
                        obj4 = obj6;
                        a30Var = a30Var2;
                    }
                    f13 f13Var6 = (f13) objP8;
                    obj = obj4;
                    ll5 ll5VarJ0 = rr5.j0(eh9.Z(ll5VarH2, false, null, null, f13Var6, 15), 22.0f, 0.0f, 24.0f, 0.0f, 10);
                    i88Var = i88Var3;
                    bf3Var = bf3Var2;
                    xu9Var = xu9Var3;
                    el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var3, 48);
                    il5Var = il5Var3;
                    int iHashCode6 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM6 = b33Var3.m();
                    ll5 ll5VarB6 = bi1.B(b33Var3, ll5VarJ0);
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.n0();
                    } else {
                        b33Var3.l(f13Var5);
                    }
                    nl8.B(b33Var3, ne1Var6, el7VarA2);
                    nl8.B(b33Var3, ne1Var7, sb6VarM6);
                    fo0.t(iHashCode6, b33Var3, ne1Var8, b33Var3);
                    nl8.B(b33Var3, ne1Var9, ll5VarB6);
                    e86 e86Var2 = di3.a;
                    fi3.a(wl1.f(null, "download"), null, l68.m(il5Var, 24.0f), oz.n0(b33Var3).j, b33Var3, 432, 0);
                    z69.b(fo0.n(8.0f, R.string.sound_eq_autoeq_download, b33Var3, b33Var3, il5Var), null, oz.n0(b33Var3).j, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var3.k(xz6Var3)).k, b33Var3, 0, 24576, 114682);
                    b33Var3.q(true);
                    if (a30Var.a() != to3Var) {
                        fo0.C(12.0f, 2131381463, b33Var3, b33Var3, il5Var);
                        z69.b(str, rr5.h0(il5Var, 24.0f, 0.0f, 2), -7508242783535104L, 0L, null, 0L, k39.a(), 0L, 0, false, 0, 0, ((dh9) b33Var3.k(xz6Var3)).e, b33Var3, 432, 0, 130040);
                        b33Var2 = b33Var3;
                        z5 = false;
                        b33Var2.q(false);
                    } else {
                        b33Var2 = b33Var3;
                        z5 = false;
                        b33Var2.b0(2131607298);
                        b33Var2.q(false);
                    }
                    z = true;
                    u06.w(b33Var2, true, true, z5);
                    ne1Var = ne1Var7;
                    ne1Var2 = ne1Var9;
                    b33Var = b33Var2;
                    obj3 = context;
                    f = 0.0f;
                }
                objP8 = new y40((Object) a30Var2, obj6, (Object) i88Var4, (Object) strI, (byte) 8);
                a30Var = a30Var2;
                obj4 = obj6;
                i88Var3 = i88Var4;
                str = strI;
                b33Var3.k0(objP8);
                f13 f13Var62 = (f13) objP8;
                obj = obj4;
                ll5 ll5VarJ02 = rr5.j0(eh9.Z(ll5VarH2, false, null, null, f13Var62, 15), 22.0f, 0.0f, 24.0f, 0.0f, 10);
                i88Var = i88Var3;
                bf3Var = bf3Var2;
                xu9Var = xu9Var3;
                el7 el7VarA22 = cl7.a(usVar, mb0Var, b33Var3, 48);
                il5Var = il5Var3;
                int iHashCode62 = Long.hashCode(b33Var3.U);
                sb6 sb6VarM62 = b33Var3.m();
                ll5 ll5VarB62 = bi1.B(b33Var3, ll5VarJ02);
                b33Var3.e0();
                if (b33Var3.T) {
                }
                nl8.B(b33Var3, ne1Var6, el7VarA22);
                nl8.B(b33Var3, ne1Var7, sb6VarM62);
                fo0.t(iHashCode62, b33Var3, ne1Var8, b33Var3);
                nl8.B(b33Var3, ne1Var9, ll5VarB62);
                e86 e86Var22 = di3.a;
                fi3.a(wl1.f(null, "download"), null, l68.m(il5Var, 24.0f), oz.n0(b33Var3).j, b33Var3, 432, 0);
                z69.b(fo0.n(8.0f, R.string.sound_eq_autoeq_download, b33Var3, b33Var3, il5Var), null, oz.n0(b33Var3).j, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var3.k(xz6Var3)).k, b33Var3, 0, 24576, 114682);
                b33Var3.q(true);
                if (a30Var.a() != to3Var) {
                }
                z = true;
                u06.w(b33Var2, true, true, z5);
                ne1Var = ne1Var7;
                ne1Var2 = ne1Var9;
                b33Var = b33Var2;
                obj3 = context;
                f = 0.0f;
            } else {
                bf3Var = bf3Var2;
                xu9Var = xu9Var3;
                nb0Var = nb0Var3;
                obj = obj6;
                a30Var = a30Var2;
                obj2 = obj5;
                il5Var = il5Var3;
                i88Var = i88Var4;
                b33Var3.b0(2065132929);
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                ll5 ll5VarF = l68.f(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f);
                z46 z46VarJ = rr5.j(0.0f, 8.0f, 0.0f, x46Var.a() + 96.0f + 0.0f, 5);
                boolean zI5 = b33Var3.i(obj9) | b33Var3.i(a30Var) | b33Var3.i(obj) | b33Var3.i(context);
                ne1Var = ne1Var7;
                Object objP9 = b33Var3.P();
                if (zI5 || objP9 == obj2) {
                    f = 0.0f;
                    aaVar = new aa(obj9, (Object) a30Var, obj, (Object) context, (Object) i88Var, (byte) 3);
                    ne1Var2 = ne1Var9;
                    obj9 = obj9;
                    obj3 = context;
                    b33Var3.k0(aaVar);
                } else {
                    aaVar = objP9;
                    ne1Var2 = ne1Var9;
                    obj3 = context;
                    obj9 = obj9;
                    f = 0.0f;
                }
                e32.b(ll5VarF, null, z46VarJ, false, null, null, null, false, null, (h13) aaVar, b33Var3, 0, 506);
                b33Var = b33Var3;
                b33Var.q(false);
                z = true;
            }
            b33Var.q(z);
            pe0 pe0Var3 = pe0.a;
            if (obj9 != null) {
                b33Var.b0(-1052664290);
                boolean z10 = (a30Var.j.isEmpty() || ((Boolean) e86Var.getValue()).booleanValue()) ? false : z;
                xu9 xu9Var4 = xu9Var;
                ne1 ne1Var10 = ne1Var2;
                ll5 ll5VarB7 = rr5.B(l68.f(rr5.g0(bi1.O(rr5.j0(pe0Var3.a(il5Var, nb0Var4), 0.0f, 0.0f, 0.0f, x46Var.a(), 7), xu9Var4), 16.0f, 12.0f), 1.0f), hk7.b(16.0f));
                if (z10) {
                    b33Var.b0(658794323);
                    ne1Var3 = ne1Var8;
                    xz6Var = xz6Var3;
                    j = oz.n0(b33Var).h;
                    z2 = false;
                } else {
                    ne1Var3 = ne1Var8;
                    xz6Var = xz6Var3;
                    z2 = false;
                    b33Var.b0(658795032);
                    j = oz.n0(b33Var).c;
                }
                b33Var.q(z2);
                ll5 ll5VarH3 = bi1.h(ll5VarB7, j, bf3Var);
                boolean zI6 = b33Var.i(a30Var) | b33Var.i(obj) | b33Var.g(strI2) | b33Var.i(obj3);
                if (i4 != 4) {
                    wp7Var2 = wp7Var;
                    if (!b33Var.i(wp7Var2)) {
                        z3 = false;
                    }
                    z4 = zI6 | z3;
                    objP = b33Var.P();
                    if (!z4 || objP == obj2) {
                        a30 a30Var3 = a30Var;
                        f13Var2 = f13Var5;
                        pe0Var2 = pe0Var3;
                        nb0Var4 = nb0Var4;
                        il5Var2 = il5Var;
                        Object obj10 = obj;
                        ne1Var4 = ne1Var10;
                        xz6Var2 = xz6Var;
                        ne1Var5 = ne1Var;
                        f2 = f;
                        i2 = 1;
                        wp7Var3 = wp7Var2;
                        i88Var2 = i88Var;
                        Object dkVar = new dk((Object) a30Var3, obj10, obj3, (Object) wp7Var3, (Object) i88Var2, strI2, (byte) 2);
                        b33Var.k0(dkVar);
                        objP = dkVar;
                    } else {
                        wp7Var3 = wp7Var2;
                        f13Var2 = f13Var5;
                        pe0Var2 = pe0Var3;
                        nb0Var4 = nb0Var4;
                        il5Var2 = il5Var;
                        ne1Var4 = ne1Var10;
                        xz6Var2 = xz6Var;
                        ne1Var5 = ne1Var;
                        i88Var2 = i88Var;
                        f2 = f;
                        i2 = 1;
                    }
                    xu9Var2 = xu9Var4;
                    ll5 ll5VarH02 = rr5.h0(eh9.Z(ll5VarH3, z10, null, null, (f13) objP, 14), f2, 15.0f, i2);
                    b85 b85VarC3 = de0.c(nb0Var, false);
                    f = f2;
                    int iHashCode7 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM7 = b33Var.m();
                    ll5 ll5VarB8 = bi1.B(b33Var, ll5VarH02);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.n0();
                    } else {
                        b33Var.l(f13Var2);
                    }
                    nl8.B(b33Var, ne1Var6, b85VarC3);
                    nl8.B(b33Var, ne1Var5, sb6VarM7);
                    fo0.t(iHashCode7, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB8);
                    String strI4 = un9.i(!((Boolean) e86Var.getValue()).booleanValue() ? R.string.sound_eq_autoeq_saving : R.string.sound_eq_autoeq_save, b33Var);
                    b89 b89Var = ((dh9) b33Var.k(xz6Var2)).c;
                    if (z10) {
                        b33Var.b0(-375182511);
                        j2 = oz.n0(b33Var).g;
                    } else {
                        b33Var.b0(-375183276);
                        j2 = oz.n0(b33Var).j;
                    }
                    b33Var.q(false);
                    b33 b33Var4 = b33Var;
                    z69.b(strI4, null, j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var4, 0, 0, 131066);
                    b33Var = b33Var4;
                    b33Var.q(true);
                    b33Var.q(false);
                    pe0Var = pe0Var2;
                    il5Var = il5Var2;
                } else {
                    wp7Var2 = wp7Var;
                }
                z3 = true;
                z4 = zI6 | z3;
                objP = b33Var.P();
                if (z4) {
                    a30 a30Var32 = a30Var;
                    f13Var2 = f13Var5;
                    pe0Var2 = pe0Var3;
                    nb0Var4 = nb0Var4;
                    il5Var2 = il5Var;
                    Object obj102 = obj;
                    ne1Var4 = ne1Var10;
                    xz6Var2 = xz6Var;
                    ne1Var5 = ne1Var;
                    f2 = f;
                    i2 = 1;
                    wp7Var3 = wp7Var2;
                    i88Var2 = i88Var;
                    Object dkVar2 = new dk((Object) a30Var32, obj102, obj3, (Object) wp7Var3, (Object) i88Var2, strI2, (byte) 2);
                    b33Var.k0(dkVar2);
                    objP = dkVar2;
                    xu9Var2 = xu9Var4;
                    ll5 ll5VarH022 = rr5.h0(eh9.Z(ll5VarH3, z10, null, null, (f13) objP, 14), f2, 15.0f, i2);
                    b85 b85VarC32 = de0.c(nb0Var, false);
                    f = f2;
                    int iHashCode72 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM72 = b33Var.m();
                    ll5 ll5VarB82 = bi1.B(b33Var, ll5VarH022);
                    b33Var.e0();
                    if (b33Var.T) {
                    }
                    nl8.B(b33Var, ne1Var6, b85VarC32);
                    nl8.B(b33Var, ne1Var5, sb6VarM72);
                    fo0.t(iHashCode72, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB82);
                    String strI42 = un9.i(!((Boolean) e86Var.getValue()).booleanValue() ? R.string.sound_eq_autoeq_saving : R.string.sound_eq_autoeq_save, b33Var);
                    b89 b89Var2 = ((dh9) b33Var.k(xz6Var2)).c;
                    if (z10) {
                    }
                    b33Var.q(false);
                    b33 b33Var42 = b33Var;
                    z69.b(strI42, null, j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var2, b33Var42, 0, 0, 131066);
                    b33Var = b33Var42;
                    b33Var.q(true);
                    b33Var.q(false);
                    pe0Var = pe0Var2;
                    il5Var = il5Var2;
                }
            } else {
                wp7Var3 = wp7Var;
                i88Var2 = i88Var;
                xu9Var2 = xu9Var;
                b33Var.b0(-1051104587);
                b33Var.q(false);
                pe0Var = pe0Var3;
            }
            t32.g(i88Var2, bi1.O(rr5.j0(pe0Var.a(il5Var, nb0Var4), 0.0f, 0.0f, 0.0f, x46Var.a() + (obj9 != null ? 72.0f : f) + f, 7), xu9Var2), null, b33Var, 6);
            b33Var.q(true);
        } else {
            b33Var = b33Var3;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var3, i, (byte) 15);
        }
    }

    public static final void b(final String str, final double d, final double d2, final h13 h13Var, final ll5 ll5Var, lf1 lf1Var, final int i) {
        b33 b33Var;
        boolean z;
        long j;
        ll5 ll5Var2;
        final zq5 zq5Var;
        zh0 zh0Var;
        il5 il5Var;
        b33 b33Var2;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(581162239);
        int i2 = i | (b33Var3.g(str) ? 4 : 2) | (b33Var3.c(d) ? 32 : 16) | (b33Var3.c(d2) ? 256 : 128) | (b33Var3.i(h13Var) ? 2048 : 1024) | (b33Var3.g(ll5Var) ? 16384 : 8192);
        if (b33Var3.S(i2 & 1, (i2 & 9363) != 9362)) {
            z83 z83Var = (z83) b33Var3.k(jg1.m);
            final zq5 zq5VarT = n62.T(Double.valueOf(d2), b33Var3);
            zq5 zq5VarT2 = n62.T(h13Var, b33Var3);
            rb2 rb2Var = i89.a;
            final long j2 = ((k76) b33Var3.k(rb2Var)).h;
            final long j3 = ((k76) b33Var3.k(rb2Var)).d;
            final long jC = p81.c(((k76) b33Var3.k(rb2Var)).f, 0.6f);
            final long j4 = ((k76) b33Var3.k(rb2Var)).e;
            final String strJ = un9.j(R.string.sound_eq_band_hz, new Object[]{d % 1.0d == 0.0d ? String.valueOf((int) d) : String.valueOf(d)}, b33Var3);
            final String strJ2 = un9.j(R.string.sound_eq_db, new Object[]{m(d2)}, b33Var3);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var3, 48);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, ll5Var);
            ff1.l.getClass();
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(p74.W0);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, t.O0, ka1VarA);
            nl8.B(b33Var3, t.N0, sb6VarM);
            nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var3);
            nl8.B(b33Var3, t.M0, ll5VarB);
            String strM = m(d2);
            rb2 rb2Var2 = i89.b;
            b89 b89Var = ((dh9) b33Var3.k(rb2Var2)).f;
            if (Math.abs(d2) > 0.01d) {
                b33Var3.b0(-1656459251);
                j = ((k76) b33Var3.k(rb2Var)).e;
                z = false;
            } else {
                z = false;
                b33Var3.b0(-1656458610);
                j = ((k76) b33Var3.k(rb2Var)).g;
            }
            b33Var3.q(z);
            z69.b(strM, null, j, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89Var, b33Var3, 0, 24576, 114682);
            il5 il5Var2 = il5.b;
            ll5 ll5VarH = l68.h(wl1.h(il5Var2, 6.0f, b33Var3, il5Var2, 1.0f), 168.0f);
            boolean zG = b33Var3.g(strJ) | b33Var3.g(strJ2) | ((i2 & 896) == 256) | b33Var3.g(zq5VarT2);
            Object objP = b33Var3.P();
            zh0 zh0Var2 = kf1.a;
            if (zG || objP == zh0Var2) {
                ll5Var2 = ll5VarH;
                zq5Var = zq5VarT2;
                zh0Var = zh0Var2;
                h13 h13Var2 = new h13() { // from class: ci2
                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        ww7 ww7Var = (ww7) obj;
                        ww7Var.getClass();
                        uw7.f(ww7Var, strJ);
                        uw7.o(ww7Var, strJ2);
                        uw7.k(ww7Var, new ty6((float) d2, new x31(-12.0f, 12.0f), 47));
                        ww7Var.a(kw7.i, new u3(null, new q8(zq5Var, (byte) 18)));
                        return dj9.a;
                    }
                };
                b33Var3.k0(h13Var2);
                objP = h13Var2;
            } else {
                zq5Var = zq5VarT2;
                ll5Var2 = ll5VarH;
                zh0Var = zh0Var2;
            }
            ll5 ll5VarB2 = nw7.b(ll5Var2, false, (h13) objP);
            boolean zG2 = b33Var3.g(zq5VarT) | b33Var3.i(z83Var) | b33Var3.g(zq5Var);
            Object objP2 = b33Var3.P();
            if (zG2 || objP2 == zh0Var) {
                objP2 = new r01(zq5VarT, z83Var, zq5Var, (byte) 1);
                b33Var3.k0(objP2);
            }
            ll5 ll5VarB3 = xt8.b(ll5VarB2, dj9.a, (PointerInputEventHandler) objP2);
            boolean zF = b33Var3.f(j3) | b33Var3.f(jC) | b33Var3.g(zq5VarT) | b33Var3.f(j2) | b33Var3.f(j4);
            Object objP3 = b33Var3.P();
            if (zF || objP3 == zh0Var) {
                il5Var = il5Var2;
                b33Var2 = b33Var3;
                h13 h13Var3 = new h13() { // from class: di2
                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        float f;
                        n92 n92Var = (n92) obj;
                        n92Var.getClass();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32)) / 2.0f;
                        float fD0 = n92Var.D0(4.0f);
                        float fD02 = n92Var.D0(9.0f);
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) - fD02;
                        n92.b1(n92Var, j3, (Float.floatToRawIntBits(fD02) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), fD0, 1, null, 480);
                        double d3 = fD02;
                        double d4 = fIntBitsToFloat2 - fD02;
                        float f2 = (float) ((0.5d * d4) + d3);
                        n92.b1(n92Var, jC, (Float.floatToRawIntBits(fIntBitsToFloat - n92Var.D0(7.0f)) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(n92Var.D0(7.0f) + fIntBitsToFloat) << 32), n92Var.D0(1.5f), 0, null, 496);
                        float fDoubleValue = (float) ((((12.0d - ((Number) zq5VarT.getValue()).doubleValue()) / 24.0d) * d4) + d3);
                        float fAbs = Math.abs(fDoubleValue - f2);
                        long j5 = j2;
                        if (fAbs > 0.5f) {
                            f = fDoubleValue;
                            n92.b1(n92Var, j5, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fDoubleValue) & 4294967295L), fD0, 1, null, 480);
                        } else {
                            f = fDoubleValue;
                        }
                        n92.X0(n92Var, j4, n92Var.D0(7.0f), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), 0.0f, null, 0, 120);
                        n92.X0(n92Var, j5, n92Var.D0(3.0f), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), 0.0f, null, 0, 120);
                        return dj9.a;
                    }
                };
                b33Var2.k0(h13Var3);
                objP3 = h13Var3;
            } else {
                b33Var2 = b33Var3;
                il5Var = il5Var2;
            }
            de0.a(y06.K(ll5VarB3, (h13) objP3), b33Var2, 0);
            d6.j(b33Var2, l68.h(il5Var, 6.0f));
            b33 b33Var4 = b33Var2;
            z69.b(str, null, ((k76) b33Var2.k(rb2Var)).f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var2.k(rb2Var2)).f, b33Var4, i2 & 14, 24576, 114682);
            b33Var = b33Var4;
            b33Var.q(true);
        } else {
            b33Var = b33Var3;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(str, d, d2, h13Var, ll5Var, i) { // from class: ei2
                public final /* synthetic */ String X;
                public final /* synthetic */ double Y;
                public final /* synthetic */ double Z;
                public final /* synthetic */ h13 h0;
                public final /* synthetic */ ll5 i0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1);
                    mi2.b(this.X, this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void c(ce1 ce1Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(387479295);
        byte b = 0;
        if (b33Var.S(i & 1, (i & 3) != 2)) {
            ll5 ll5VarH = bi1.h(rr5.B(rr5.g0(l68.f(il5.b, 1.0f), 12.0f, 6.0f), hk7.b(18.0f)), ((k76) b33Var.k(i89.a)).b, oz.z);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            um2.p(6, ce1Var, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xh2(ce1Var, i, b);
        }
    }

    public static final void d(String str, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1760492914);
        int i2 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.i(f13Var2) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            String strI = un9.i(R.string.sound_eq_cancel, b33Var);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new dh2((byte) 5);
                b33Var.k0(objP);
            }
            s22.a(str, null, r55.Z(new d22(strI, false, false, (f13) objP, 62), new d22(un9.i(R.string.sound_eq_delete, b33Var), true, false, f13Var2, 88)), f13Var, null, false, null, b33Var, (i2 & 14) | 3120, 112);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh2(str, f13Var, f13Var2, i, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v19 */
    public static final void e(wp7 wp7Var, lf1 lf1Var, int i) {
        b33 b33Var;
        pg0 pg0Var;
        gh2 gh2Var;
        pg0 pg0Var2;
        oh2 oh2Var;
        String strH;
        zq5 zq5Var;
        zq5 zq5Var2;
        zh0 zh0Var;
        ?? r14;
        int i2;
        zq5 zq5Var3;
        zq5 zq5Var4;
        Object next;
        Object next2;
        Object next3;
        x46 x46Var = wp7Var.h;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2009555374);
        int i3 = i | (b33Var2.i(wp7Var) ? 4 : 2);
        byte b = 0;
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) b33Var2.k(ch.b);
            final zq5 zq5VarN = m52.n(kh2.h, b33Var2);
            final zq5 zq5VarN2 = m52.n(kh2.j, b33Var2);
            boolean zG = b33Var2.g(((yg2) zq5VarN.getValue()).a);
            Object objP = b33Var2.P();
            zh0 zh0Var2 = kf1.a;
            Object obj = objP;
            if (zG || objP == zh0Var2) {
                double[] dArr = ch2.a;
                ArrayList arrayList = new ArrayList(10);
                int i4 = 0;
                while (i4 < 10) {
                    List list = ((yg2) zq5VarN.getValue()).a;
                    arrayList.add(Double.valueOf(((Number) ((i4 < 0 || i4 >= list.size()) ? Double.valueOf(0.0d) : list.get(i4))).doubleValue()));
                    i4++;
                }
                b33Var2.k0(arrayList);
                obj = arrayList;
            }
            final List list2 = (List) obj;
            og2 og2Var = ((yg2) zq5VarN.getValue()).b;
            mg2 mg2Var = og2Var instanceof mg2 ? (mg2) og2Var : null;
            if (mg2Var != null) {
                Iterator it = ((yg2) zq5VarN.getValue()).d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        pg0Var = null;
                        next3 = null;
                        break;
                    } else {
                        next3 = it.next();
                        pg0Var = null;
                        if (tt3.o0(((gh2) next3).a, mg2Var.a)) {
                            break;
                        }
                    }
                }
                gh2Var = (gh2) next3;
            } else {
                pg0Var = null;
                gh2Var = null;
            }
            boolean z = ((yg2) zq5VarN.getValue()).b instanceof ng2;
            boolean z2 = ((Boolean) zq5VarN2.getValue()).booleanValue() && z;
            if (z) {
                Iterator it2 = ch2.b.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = pg0Var;
                        break;
                    } else {
                        next2 = it2.next();
                        if (l(rt.e1(((pg0) next2).b), list2)) {
                            break;
                        }
                    }
                }
                pg0Var2 = (pg0) next2;
            } else {
                pg0Var2 = pg0Var;
            }
            if (z) {
                Iterator it3 = ((yg2) zq5VarN.getValue()).c.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next = pg0Var;
                        break;
                    } else {
                        next = it3.next();
                        if (l(((oh2) next).b, list2)) {
                            break;
                        }
                    }
                }
                oh2Var = (oh2) next;
            } else {
                oh2Var = pg0Var;
            }
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var2) {
                objP2 = new i88();
                b33Var2.k0(objP2);
            }
            i88 i88Var = (i88) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var2) {
                objP3 = mj7.s0(b33Var2);
                b33Var2.k0(objP3);
            }
            im1 im1Var = (im1) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var2) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP4);
            }
            zq5 zq5Var5 = (zq5) objP4;
            Object objP5 = b33Var2.P();
            if (objP5 == zh0Var2) {
                objP5 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP5);
            }
            final zq5 zq5Var6 = (zq5) objP5;
            Object objP6 = b33Var2.P();
            if (objP6 == zh0Var2) {
                objP6 = n62.N(pg0Var);
                b33Var2.k0(objP6);
            }
            final zq5 zq5Var7 = (zq5) objP6;
            Object objP7 = b33Var2.P();
            if (objP7 == zh0Var2) {
                objP7 = n62.N(pg0Var);
                b33Var2.k0(objP7);
            }
            final zq5 zq5Var8 = (zq5) objP7;
            Object[] objArr = new Object[0];
            Object objP8 = b33Var2.P();
            byte b2 = 3;
            if (objP8 == zh0Var2) {
                objP8 = new dh2(b2);
                b33Var2.k0(objP8);
            }
            final zq5 zq5Var9 = (zq5) f72.T(objArr, (f13) objP8, b33Var2, 48);
            q9 q9Var = new q9(b);
            boolean zI = b33Var2.i(im1Var) | b33Var2.i(context);
            Object objP9 = b33Var2.P();
            if (zI || objP9 == zh0Var2) {
                objP9 = new s4((Object) im1Var, (Object) i88Var, (Object) context, (byte) 19);
                b33Var2.k0(objP9);
            }
            u55 u55VarI0 = k75.i0(q9Var, (h13) objP9, b33Var2, 0);
            if (!((Boolean) zq5VarN2.getValue()).booleanValue()) {
                strH = um2.h(b33Var2, -1552523014, R.string.sound_eq_status_off, b33Var2, false);
            } else if (gh2Var != null) {
                b33Var2.b0(-1552520366);
                strH = un9.j(R.string.sound_eq_status_profile, new Object[]{gh2Var.b}, b33Var2);
                b33Var2.q(false);
            } else if (pg0Var2 != null) {
                b33Var2.b0(-1552516991);
                strH = un9.j(R.string.sound_eq_status_preset, new Object[]{un9.i(pg0Var2.a, b33Var2)}, b33Var2);
                b33Var2.q(false);
            } else if (oh2Var != 0) {
                b33Var2.b0(-1552513267);
                strH = un9.j(R.string.sound_eq_status_preset, new Object[]{oh2Var.a}, b33Var2);
                b33Var2.q(false);
            } else {
                strH = um2.h(b33Var2, -1552510595, R.string.sound_eq_status_custom, b33Var2, false);
            }
            final String str = strH;
            mp2 mp2Var = l68.c;
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            final gh2 gh2Var2 = gh2Var;
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, mp2Var);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z3 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z3) {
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
            il5 il5Var = il5.b;
            ll5 ll5VarH0 = rr5.h0(l68.h(bi1.O(l68.f(il5Var, 1.0f), bi1.m), 64.0f), 4.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
            final oh2 oh2Var2 = oh2Var;
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH0);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, el7VarA);
            nl8.B(b33Var2, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB2);
            ah.f(wp7Var.f, null, false, null, null, null, oz.d, b33Var2, 1572864, 62);
            final boolean z4 = z2;
            z69.b(un9.i(R.string.sound_eq_title, b33Var2), rr5.j0(new e84(1.0f, true), 4.0f, 0.0f, 0.0f, 0.0f, 14), ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(i89.b)).b, 0L, hk8.h(20), ax2.l0, null, null, null, 0L, null, 0, hk8.h(26), null, 0, 16646137), b33Var2, 0, 0, 131064);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB3 = bi1.B(b33Var2, il5Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, b85VarC);
            nl8.B(b33Var2, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB3);
            Object objP10 = b33Var2.P();
            if (objP10 == zh0Var2) {
                objP10 = new yh2(zq5Var5, (byte) 2);
                b33Var2.k0(objP10);
            }
            ah.f((f13) objP10, null, false, null, null, null, oz.e, b33Var2, 1572870, 62);
            boolean zBooleanValue = ((Boolean) zq5Var5.getValue()).booleanValue();
            Object objP11 = b33Var2.P();
            if (objP11 == zh0Var2) {
                objP11 = new yh2(zq5Var5, (byte) 3);
                b33Var2.k0(objP11);
            }
            qv3.e(zBooleanValue, (f13) objP11, 0.0f, rw.Y(-1073310583, new z6((Object) wp7Var, (Object) u55VarI0, (Object) zq5Var5, (byte) 8), b33Var2), b33Var2, 3120);
            b33Var2.q(true);
            b33Var2.q(true);
            ll5 ll5VarF = l68.f(new e84(1.0f, true), 1.0f);
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode4 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM4 = b33Var2.m();
            ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarF);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, b85VarC2);
            nl8.B(b33Var2, ne1Var2, sb6VarM4);
            fo0.t(iHashCode4, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB4);
            z46 z46VarJ = rr5.j(0.0f, 8.1f, 0.0f, x46Var.a() + 24.0f + 0.0f, 5);
            boolean zG2 = b33Var2.g(zq5VarN2) | b33Var2.g(str) | b33Var2.i(gh2Var2) | b33Var2.i(list2) | b33Var2.h(z4) | b33Var2.g(zq5VarN) | b33Var2.i(oh2Var2) | b33Var2.g(zq5Var9);
            Object objP12 = b33Var2.P();
            if (zG2 || objP12 == zh0Var2) {
                objP12 = new h13() { // from class: ph2
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        lb4 lb4Var = (lb4) obj2;
                        lb4Var.getClass();
                        zq5 zq5Var10 = zq5VarN2;
                        lb4.b0(lb4Var, null, new ce1(-2066726401, true, new w(zq5Var10, str, (byte) 11)), 3);
                        gh2 gh2Var3 = gh2Var2;
                        List list3 = list2;
                        lb4.b0(lb4Var, null, new ce1(-350487242, true, new z6((Object) gh2Var3, (Object) list3, (Object) zq5Var10, (byte) 7)), 3);
                        boolean z5 = z4;
                        zq5 zq5Var11 = zq5VarN;
                        lb4.b0(lb4Var, null, new ce1(-744891081, true, new s8(z5, list3, zq5Var11, oh2Var2, zq5Var7)), 3);
                        lb4.b0(lb4Var, null, new ce1(-1139294920, true, new uh2(z5, list3, (byte) 0)), 3);
                        lb4.b0(lb4Var, null, new ce1(-1533698759, true, new vh2(zq5Var9, list3)), 3);
                        lb4.b0(lb4Var, null, new ce1(-1928102598, true, new o71(zq5Var6, (byte) 2)), 3);
                        lb4.b0(lb4Var, null, oz.h, 3);
                        if (((yg2) zq5Var11.getValue()).d.isEmpty()) {
                            lb4.b0(lb4Var, null, oz.i, 3);
                        } else {
                            lb4.b0(lb4Var, null, new ce1(1832077475, true, new la4(zq5Var11, (Object) gh2Var3, (Object) zq5Var10, zq5Var8, (byte) 8)), 3);
                        }
                        return dj9.a;
                    }
                };
                zq5Var = zq5Var7;
                zq5Var2 = zq5Var6;
                b33Var2.k0(objP12);
            } else {
                zq5Var = zq5Var7;
                zq5Var2 = zq5Var6;
            }
            e32.b(mp2Var, null, z46VarJ, false, null, null, null, false, null, (h13) objP12, b33Var2, 6, 506);
            b33 b33Var3 = b33Var2;
            t32.g(i88Var, bi1.O(rr5.j0(pe0.a.a(il5Var, t.q0), 0.0f, 0.0f, 0.0f, x46Var.a(), 7), bi1.o), null, b33Var3, 6);
            b33Var3.q(true);
            b33Var3.q(true);
            if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                b33Var3.b0(-869616077);
                Object objP13 = b33Var3.P();
                zh0Var = zh0Var2;
                if (objP13 == zh0Var) {
                    objP13 = n62.N("");
                    b33Var3.k0(objP13);
                }
                zq5 zq5Var10 = (zq5) objP13;
                String strI = un9.i(R.string.sound_eq_preset_saved, b33Var3);
                String strI2 = un9.i(R.string.sound_eq_save_preset, b33Var3);
                String strI3 = un9.i(R.string.sound_eq_cancel, b33Var3);
                Object objP14 = b33Var3.P();
                if (objP14 == zh0Var) {
                    objP14 = new dh2((byte) 4);
                    b33Var3.k0(objP14);
                }
                d22 d22Var = new d22(strI3, false, false, (f13) objP14, 62);
                String strI4 = un9.i(R.string.sound_eq_ok, b33Var3);
                boolean z5 = !rp8.e0((String) zq5Var10.getValue());
                boolean zI2 = b33Var3.i(im1Var) | b33Var3.g(strI);
                Object objP15 = b33Var3.P();
                if (zI2 || objP15 == zh0Var) {
                    objP15 = new y40(im1Var, zq5Var10, (Object) i88Var, (Object) strI, (byte) 7);
                    zq5Var4 = zq5Var10;
                    b33Var3.k0(objP15);
                } else {
                    zq5Var4 = zq5Var10;
                }
                List listZ = r55.Z(d22Var, new d22(strI4, false, z5, (f13) objP15, 108));
                Object objP16 = b33Var3.P();
                if (objP16 == zh0Var) {
                    objP16 = new za0(zq5Var2, (byte) 26);
                    b33Var3.k0(objP16);
                }
                s22.a(strI2, null, listZ, (f13) objP16, null, false, rw.Y(-1509460720, new o71(zq5Var4, (byte) 1), b33Var3), b33Var3, 1575984, 48);
                r14 = 0;
                b33Var3.q(false);
            } else {
                zh0Var = zh0Var2;
                r14 = 0;
                b33Var3.b0(-868754060);
                b33Var3.q(false);
            }
            oh2 oh2Var3 = (oh2) zq5Var.getValue();
            if (oh2Var3 == null) {
                b33Var3.b0(-868727122);
                b33Var3.q(r14);
                i2 = 48;
            } else {
                b33Var3.b0(-868727121);
                String strJ = un9.j(R.string.sound_eq_delete_preset_confirm, new Object[]{oh2Var3.a}, b33Var3);
                Object objP17 = b33Var3.P();
                if (objP17 == zh0Var) {
                    objP17 = new za0(zq5Var, (byte) 27);
                    b33Var3.k0(objP17);
                }
                f13 f13Var = (f13) objP17;
                boolean zI3 = b33Var3.i(oh2Var3);
                Object objP18 = b33Var3.P();
                if (zI3 || objP18 == zh0Var) {
                    objP18 = new th2(oh2Var3, zq5Var, r14);
                    b33Var3.k0(objP18);
                }
                i2 = 48;
                d(strJ, f13Var, (f13) objP18, b33Var3, 48);
                b33Var3.q(r14);
            }
            gh2 gh2Var3 = (gh2) zq5Var8.getValue();
            if (gh2Var3 == null) {
                b33Var3.b0(-868480176);
                b33Var3.q(r14);
                b33Var = b33Var3;
            } else {
                b33Var3.b0(-868480175);
                String strJ2 = un9.j(R.string.sound_eq_delete_profile_confirm, new Object[]{gh2Var3.b}, b33Var3);
                Object objP19 = b33Var3.P();
                if (objP19 == zh0Var) {
                    zq5Var3 = zq5Var8;
                    objP19 = new za0(zq5Var3, (byte) 28);
                    b33Var3.k0(objP19);
                } else {
                    zq5Var3 = zq5Var8;
                }
                f13 f13Var2 = (f13) objP19;
                boolean zI4 = b33Var3.i(gh2Var3);
                Object objP20 = b33Var3.P();
                if (zI4 || objP20 == zh0Var) {
                    objP20 = new zh2(gh2Var3, zq5Var3, r14);
                    b33Var3.k0(objP20);
                }
                d(strJ2, f13Var2, (f13) objP20, b33Var3, i2);
                b33Var3.q(r14);
                b33Var = b33Var3;
            }
        } else {
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var, i, (byte) 16);
        }
    }

    public static final void f(String str, boolean z, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        long j;
        long j2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1064977562);
        int i2 = i | (b33Var2.g(str) ? 4 : 2) | (b33Var2.h(z) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128);
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            ll5 ll5VarB = rr5.B(l68.h(il5.b, 32.0f), hk7.a(50));
            if (z) {
                b33Var2.b0(-1241213780);
                j = oz.n0(b33Var2).h;
            } else {
                b33Var2.b0(-1241213071);
                j = oz.n0(b33Var2).c;
            }
            b33Var2.q(false);
            ll5 ll5VarH0 = rr5.h0(eh9.Z(bi1.h(ll5VarB, j, oz.z), false, null, null, f13Var, 15), 16.0f, 0.0f, 2);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH0);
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
            nl8.B(b33Var2, t.M0, ll5VarB2);
            b89 b89VarA = b89.a(((dh9) b33Var2.k(i89.b)).e, 0L, hk8.h(13), null, null, null, null, hk8.g(0.1d), null, 0, 0L, null, 0, 16777085);
            if (z) {
                b33Var2.b0(-1462220972);
                j2 = oz.n0(b33Var2).j;
            } else {
                b33Var2.b0(-1462220207);
                j2 = oz.n0(b33Var2).f;
            }
            b33Var2.q(false);
            z69.b(str, null, j2, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89VarA, b33Var2, i2 & 14, 24576, 114682);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y10(str, z, f13Var, i, (byte) 2);
        }
    }

    public static final void g(int i, lf1 lf1Var, h13 h13Var, String str, String str2) {
        String str3;
        h13 h13Var2;
        boolean z;
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1769815868);
        int i3 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.g(str2) ? 32 : 16) | (b33Var.i(h13Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            il5 il5Var = il5.b;
            ll5 ll5VarB = rr5.B(l68.f(rr5.g0(il5Var, 16.0f, 8.0f), 1.0f), hk7.b(14.0f));
            rb2 rb2Var = i89.a;
            ll5 ll5VarG0 = rr5.g0(bi1.h(ll5VarB, ((k76) b33Var.k(rb2Var)).c, oz.z), 14.0f, 12.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            hl3 hl3Var = tq1.a;
            e86 e86Var = di3.a;
            fi3.a(wl1.f(hl3Var, "search"), null, l68.m(il5Var, 18.0f), ((k76) b33Var.k(rb2Var)).f, b33Var, 432, 0);
            b33 b33Var2 = b33Var;
            d6.j(b33Var2, l68.o(il5Var, 10.0f));
            e84 e84Var = new e84(1.0f, true);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB3 = bi1.B(b33Var2, e84Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, b85VarC);
            nl8.B(b33Var2, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB3);
            if (str.length() == 0) {
                b33Var2.b0(1042674125);
                z = false;
                i2 = i3;
                z69.b(str2, null, ((k76) b33Var2.k(rb2Var)).g, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var2.k(i89.b)).d, b33Var2, (i3 >> 3) & 14, 24576, 114682);
                b33Var2 = b33Var2;
            } else {
                z = false;
                i2 = i3;
                b33Var2.b0(1042742356);
            }
            b33Var2.q(z);
            int i4 = i2;
            b33 b33Var3 = b33Var2;
            s55.c(str, h13Var, l68.f(il5Var, 1.0f), false, false, b89.a(((dh9) b33Var2.k(i89.b)).d, ((k76) b33Var2.k(rb2Var)).e, 0L, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777214), null, null, true, 0, 0, null, null, null, new nb8(((k76) b33Var2.k(rb2Var)).h), null, b33Var3, (i4 & 14) | 100663680 | ((i4 >> 3) & 112), 0, 48856);
            str3 = str;
            h13Var2 = h13Var;
            b33Var = b33Var3;
            b33Var.q(true);
            if (str3.length() > 0) {
                b33Var.b0(574144365);
                hl3 hl3VarF = wl1.f(tq1.e, "close");
                long j = ((k76) b33Var.k(rb2Var)).f;
                ll5 ll5VarM = l68.m(il5Var, 18.0f);
                boolean z3 = (i4 & 896) == 256;
                Object objP = b33Var.P();
                if (z3 || objP == kf1.a) {
                    objP = new ep1(h13Var2, (byte) 4);
                    b33Var.k0(objP);
                }
                fi3.a(hl3VarF, null, eh9.Z(ll5VarM, false, null, null, (f13) objP, 15), j, b33Var, 48, 0);
                b33Var.q(false);
            } else {
                b33Var.b0(574259034);
                b33Var.q(false);
            }
            b33Var.q(true);
        } else {
            str3 = str;
            h13Var2 = h13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fi2(i, h13Var2, str3, str2);
        }
    }

    public static final void h(final int i, final float f, final float f2, lf1 lf1Var, final int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1488559494);
        int i3 = (b33Var2.e(i) ? 4 : 2) | i2;
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            b33Var = b33Var2;
            z69.b(un9.i(i, b33Var2), rr5.i0(il5.b, 24.0f, f, 24.0f, f2), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(i89.b)).e, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 0, 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(f, f2, i, i2) { // from class: bi2
                public final /* synthetic */ int X;
                public final /* synthetic */ float Y;
                public final /* synthetic */ float Z;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(433);
                    mi2.h(this.X, this.Y, this.Z, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void i(String str, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-819433365);
        int i2 = i | (b33Var.g(str) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            ll5 ll5VarB = rr5.B(il5.b, hk7.b(6.0f));
            rb2 rb2Var = i89.a;
            ll5 ll5VarG0 = rr5.g0(bi1.h(ll5VarB, ((k76) b33Var.k(rb2Var)).i, oz.z), 7.0f, 2.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB2);
            z69.b(str, null, ((k76) b33Var.k(rb2Var)).h, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).f, b33Var, i2 & 14, 0, 131066);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 4, i, str);
        }
    }

    public static final String j(double d) {
        return String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0088 A[Catch: Exception -> 0x0032, v76 -> 0x0035, CancellationException -> 0x00d0, TryCatch #0 {CancellationException -> 0x00d0, blocks: (B:13:0x002e, B:33:0x0084, B:35:0x0088, B:39:0x0096, B:41:0x009e, B:42:0x00a3, B:45:0x00b3, B:21:0x0041, B:29:0x0063, B:26:0x004f), top: B:66:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e A[Catch: Exception -> 0x0032, v76 -> 0x0035, CancellationException -> 0x00d0, TryCatch #0 {CancellationException -> 0x00d0, blocks: (B:13:0x002e, B:33:0x0084, B:35:0x0088, B:39:0x0096, B:41:0x009e, B:42:0x00a3, B:45:0x00b3, B:21:0x0041, B:29:0x0063, B:26:0x004f), top: B:66:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object k(Context context, Uri uri, fk1 fk1Var) {
        li2 li2Var;
        Context context2;
        v76 v76Var;
        String string;
        String str;
        String string2;
        String string3;
        if (fk1Var instanceof li2) {
            li2Var = (li2) fk1Var;
            int i = li2Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                li2Var.k0 = i - Integer.MIN_VALUE;
            } else {
                li2Var = new li2(fk1Var);
            }
        }
        Object objX0 = li2Var.j0;
        int i2 = li2Var.k0;
        byte b = 2;
        byte b2 = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            try {
                if (i2 == 0) {
                    x32.R(objX0);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    u10 u10Var = new u10(context, uri, ek1Var, b);
                    li2Var.h0 = context;
                    li2Var.k0 = 1;
                    objX0 = rr5.x0(mw1Var, u10Var, li2Var);
                    if (objX0 == jm1Var) {
                    }
                    return jm1Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = li2Var.i0;
                    context2 = li2Var.h0;
                    try {
                        x32.R(objX0);
                        x76 x76Var = (x76) objX0;
                        string2 = str == null ? rp8.D0(str).toString() : null;
                        if (string2 == null) {
                            string2 = "";
                        }
                        if (zp8.F(string2, ".txt", true)) {
                            string2 = rp8.U(4, string2);
                        }
                        string3 = rp8.D0(string2).toString();
                        if (string3.length() == 0) {
                            string3 = "custom_eq";
                        }
                        String str2 = string3;
                        p34 p34Var = kh2.a;
                        kh2.b(str2, x76Var.a, x76Var.b, "file", x76Var.c);
                        String string4 = context2.getString(R.string.sound_eq_imported, str2);
                        string4.getClass();
                        return string4;
                    } catch (v76 e) {
                        v76Var = e;
                        int iOrdinal = v76Var.X.ordinal();
                        int i3 = v76Var.Y;
                        switch (iOrdinal) {
                            case 0:
                                string = context2.getString(R.string.sound_eq_err_no_filters);
                                string.getClass();
                                break;
                            case 1:
                                string = context2.getString(R.string.sound_eq_err_too_many);
                                string.getClass();
                                break;
                            case 2:
                                string = context2.getString(R.string.sound_eq_err_preamp);
                                string.getClass();
                                break;
                            case 3:
                                string = context2.getString(R.string.sound_eq_err_frequency, Integer.valueOf(i3));
                                string.getClass();
                                break;
                            case 4:
                                string = context2.getString(R.string.sound_eq_err_gain, Integer.valueOf(i3));
                                string.getClass();
                                break;
                            case 5:
                                string = context2.getString(R.string.sound_eq_err_q, Integer.valueOf(i3));
                                string.getClass();
                                break;
                            case 6:
                                string = context2.getString(R.string.sound_eq_err_line, Integer.valueOf(i3));
                                string.getClass();
                                break;
                            case 7:
                                string = context2.getString(R.string.sound_eq_err_type, v76Var.Z);
                                string.getClass();
                                break;
                            default:
                                k91.d();
                                return null;
                        }
                        String string5 = context2.getString(R.string.sound_eq_import_failed, string);
                        string5.getClass();
                        return string5;
                    } catch (Exception unused) {
                        context = context2;
                        String string6 = context.getString(R.string.sound_eq_import_failed, context.getString(R.string.sound_eq_err_read));
                        string6.getClass();
                        return string6;
                    }
                }
                context = li2Var.h0;
                x32.R(objX0);
                g76 g76Var = (g76) objX0;
                String str3 = (String) g76Var.X;
                String str4 = (String) g76Var.Y;
                px1 px1Var2 = w32.a;
                y20 y20Var = new y20(str4, ek1Var, b2);
                li2Var.h0 = context;
                li2Var.i0 = str3;
                li2Var.k0 = 2;
                objX0 = rr5.x0(px1Var2, y20Var, li2Var);
                if (objX0 != jm1Var) {
                    context2 = context;
                    str = str3;
                    x76 x76Var2 = (x76) objX0;
                    if (str == null) {
                    }
                    if (string2 == null) {
                    }
                    if (zp8.F(string2, ".txt", true)) {
                    }
                    string3 = rp8.D0(string2).toString();
                    if (string3.length() == 0) {
                    }
                    String str22 = string3;
                    p34 p34Var2 = kh2.a;
                    kh2.b(str22, x76Var2.a, x76Var2.b, "file", x76Var2.c);
                    String string42 = context2.getString(R.string.sound_eq_imported, str22);
                    string42.getClass();
                    return string42;
                }
                return jm1Var;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (v76 e3) {
            context2 = context;
            v76Var = e3;
        } catch (Exception unused2) {
        }
    }

    public static final boolean l(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        Iterable iterableQ = r55.Q(list);
        if ((iterableQ instanceof Collection) && ((Collection) iterableQ).isEmpty()) {
            return true;
        }
        Iterator it = iterableQ.iterator();
        while (it.hasNext()) {
            int iNextInt = ((os3) it).nextInt();
            if (Math.abs(((Number) list.get(iNextInt)).doubleValue() - ((Number) list2.get(iNextInt)).doubleValue()) > 0.01d) {
                return false;
            }
        }
        return true;
    }

    public static final String m(double d) {
        double dL0 = k75.l0(d * 10.0d) / 10.0d;
        return (dL0 > 0.0d ? "+" : dL0 < 0.0d ? "-" : "").concat(j(Math.abs(dL0)));
    }
}

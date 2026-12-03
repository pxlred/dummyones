package defpackage;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ur8 {
    public static tr8 a() {
        return new tr8(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0442  */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(th6 th6Var, ai6 ai6Var, ll5 ll5Var, boolean z, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        ll5 ll5Var2;
        um umVar;
        im1 im1Var;
        ne1 ne1Var;
        Object obj;
        k76 k76Var;
        zq5 zq5Var;
        ?? r9;
        Object obj2;
        int i3;
        ai6 ai6Var2;
        float f;
        um umVar2;
        Object y37Var;
        k76 k76Var2;
        boolean zI;
        Object objP;
        Context context;
        Object obj3;
        do3 do3Var;
        boolean zI2;
        Object objP2;
        ai6 ai6Var3 = ai6Var;
        th6Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2044850851);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var2.g(th6Var) : b33Var2.i(th6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var2.g(ai6Var3) : b33Var2.i(ai6Var3) ? 32 : 16;
        }
        int i4 = i2 | 384;
        if ((i & 3072) == 0) {
            i4 |= b33Var2.h(z) ? 2048 : 1024;
        }
        int i5 = i4;
        if (b33Var2.S(i5 & 1, (i5 & 1171) != 1170)) {
            Context context2 = (Context) b33Var2.k(ch.b);
            z83 z83Var = (z83) b33Var2.k(jg1.m);
            k76 k76Var3 = (k76) b33Var2.k(i89.a);
            Object objP3 = b33Var2.P();
            Object obj4 = kf1.a;
            if (objP3 == obj4) {
                objP3 = mj7.s0(b33Var2);
                b33Var2.k0(objP3);
            }
            im1 im1Var2 = (im1) objP3;
            zq5 zq5VarN = m52.n(yf6.l, b33Var2);
            Object objP4 = b33Var2.P();
            if (objP4 == obj4) {
                objP4 = rr5.a(((kx8) zq5VarN.getValue()).a);
                b33Var2.k0(objP4);
            }
            um umVar3 = (um) objP4;
            Object objP5 = b33Var2.P();
            ek1 ek1Var = null;
            if (objP5 == obj4) {
                objP5 = n62.N(null);
                b33Var2.k0(objP5);
            }
            zq5 zq5Var2 = (zq5) objP5;
            Object objP6 = b33Var2.P();
            if (objP6 == obj4) {
                float f2 = ((kx8) zq5VarN.getValue()).a;
                Float fValueOf = Float.valueOf(f2);
                if (f2 < 0.05f) {
                    fValueOf = null;
                }
                objP6 = wl1.i(fValueOf != null ? fValueOf.floatValue() : 0.5f, b33Var2);
            }
            a86 a86Var = (a86) objP6;
            Object objP7 = b33Var2.P();
            if (objP7 == obj4) {
                objP7 = rr5.a(0.0f);
                b33Var2.k0(objP7);
            }
            um umVar4 = (um) objP7;
            kx8 kx8Var = (kx8) zq5VarN.getValue();
            boolean zI3 = b33Var2.i(umVar3) | b33Var2.g(zq5VarN);
            Object objP8 = b33Var2.P();
            if (zI3 || objP8 == obj4) {
                umVar = umVar3;
                objP8 = new qo8(umVar, zq5Var2, zq5VarN, ek1Var, (byte) 10);
                b33Var2.k0(objP8);
            } else {
                umVar = umVar3;
            }
            mj7.W(b33Var2, (v13) objP8, kx8Var);
            Float f3 = (Float) zq5Var2.getValue();
            float fFloatValue = f3 != null ? f3.floatValue() : ((Number) umVar.e()).floatValue();
            il5 il5Var = il5.b;
            ll5 ll5VarH = l68.h(l68.f(il5Var, 1.0f), 48.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarH);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z2 = b33Var2.T;
            do3 do3Var2 = p74.W0;
            if (z2) {
                b33Var2.l(do3Var2);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var2 = t.O0;
            nl8.B(b33Var2, ne1Var2, el7VarA);
            ne1 ne1Var3 = t.N0;
            nl8.B(b33Var2, ne1Var3, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var4 = t.P0;
            nl8.B(b33Var2, ne1Var4, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var5 = t.M0;
            nl8.B(b33Var2, ne1Var5, ll5VarB);
            ll5 ll5VarJ0 = rr5.j0(il5Var, 12.0f, 0.0f, 0.0f, 0.0f, 14);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarJ0);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var2);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var2, b85VarC);
            nl8.B(b33Var2, ne1Var3, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var4, b33Var2);
            nl8.B(b33Var2, ne1Var5, ll5VarB2);
            int i6 = i5 & 14;
            boolean zG = b33Var2.g(zq5VarN) | b33Var2.i(z83Var) | (i6 == 4 || ((i5 & 8) != 0 && b33Var2.i(th6Var))) | b33Var2.i(context2);
            Object objP9 = b33Var2.P();
            if (zG || objP9 == obj4) {
                im1Var = im1Var2;
                ne1Var = ne1Var3;
                obj = obj4;
                k76Var = k76Var3;
                zq5Var = zq5Var2;
                r9 = 1;
                dk dkVar = new dk((Object) z83Var, (Object) zq5Var, (Object) zq5VarN, (Object) a86Var, (Object) th6Var, (Object) context2, (byte) 20);
                b33Var2.k0(dkVar);
                objP9 = dkVar;
            } else {
                im1Var = im1Var2;
                ne1Var = ne1Var3;
                obj = obj4;
                k76Var = k76Var3;
                zq5Var = zq5Var2;
                r9 = 1;
            }
            um umVar5 = umVar;
            zq5 zq5Var3 = zq5Var;
            ah.f((f13) objP9, null, false, null, null, null, rw.Y(1093007259, new xc0(fFloatValue, ai6Var), b33Var2), b33Var2, 1572864, 62);
            b33Var2.q(r9);
            l79 l79VarH = qp8.h(0, 0, r9, b33Var2);
            b89 b89VarA = b89.a(((dh9) b33Var2.k(i89.b)).l, 0L, 0L, null, null, null, "tnum", 0L, null, 0, 0L, null, 0, 16777151);
            ll5 ll5VarH2 = l68.h(new e84(1.0f, r9), 48.0f);
            im1 im1Var3 = im1Var;
            boolean zI4 = ((i6 == 4 || ((i5 & 8) != 0 && b33Var2.i(th6Var))) ? r9 : false) | b33Var2.i(z83Var) | b33Var2.i(im1Var3) | b33Var2.i(umVar4) | b33Var2.i(context2) | b33Var2.i(umVar5);
            Object objP10 = b33Var2.P();
            if (zI4) {
                obj2 = obj;
            } else {
                obj2 = obj;
                if (objP10 != obj2) {
                    umVar2 = umVar4;
                    f = fFloatValue;
                    y37Var = objP10;
                    i3 = i5;
                    ai6Var2 = ai6Var;
                }
                ll5 ll5VarB3 = xt8.b(ll5VarH2, dj9.a, (PointerInputEventHandler) y37Var);
                k76Var2 = k76Var;
                zI = b33Var2.i(umVar2) | ((i3 & 7168) != 2048) | ((i3 & 112) != 32 || ((i3 & 64) != 0 && b33Var2.i(ai6Var2))) | b33Var2.d(f) | b33Var2.g(l79VarH) | b33Var2.g(b89VarA) | b33Var2.g(k76Var2);
                objP = b33Var2.P();
                if (!zI || objP == obj2) {
                    float f4 = f;
                    ai6 ai6Var4 = ai6Var2;
                    context = context2;
                    obj3 = obj2;
                    dw9 dw9Var = new dw9(umVar2, z, ai6Var4, f4, l79VarH, b89VarA, k76Var2, (byte) 0);
                    ai6Var3 = ai6Var4;
                    b33Var2.k0(dw9Var);
                    objP = dw9Var;
                } else {
                    context = context2;
                    obj3 = obj2;
                    ai6Var3 = ai6Var2;
                }
                de0.a(y06.L(ll5VarB3, (h13) objP), b33Var2, 0);
                ll5 ll5VarM = l68.m(il5Var, 48.0f);
                b85 b85VarC2 = de0.c(t.n0, false);
                int iHashCode3 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM3 = b33Var2.m();
                ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarM);
                b33Var2.e0();
                if (b33Var2.T) {
                    do3Var = do3Var2;
                    b33Var2.n0();
                } else {
                    do3Var = do3Var2;
                    b33Var2.l(do3Var);
                }
                nl8.B(b33Var2, ne1Var2, b85VarC2);
                ne1 ne1Var6 = ne1Var;
                nl8.B(b33Var2, ne1Var6, sb6VarM3);
                fo0.t(iHashCode3, b33Var2, ne1Var4, b33Var2);
                nl8.B(b33Var2, ne1Var5, ll5VarB4);
                e86 e86Var = di3.a;
                b33Var = b33Var2;
                fi3.a(wl1.f(null, "volume"), null, l68.m(il5Var, 24.0f), p81.c(ai6Var3.a, 0.72f), b33Var, 432, 0);
                b33Var.q(true);
                ll5 ll5VarJ02 = rr5.j0(il5Var, 0.0f, 0.0f, 12.0f, 0.0f, 11);
                ll5Var2 = il5Var;
                b85 b85VarC3 = de0.c(nb0Var, false);
                int iHashCode4 = Long.hashCode(b33Var.U);
                sb6 sb6VarM4 = b33Var.m();
                ll5 ll5VarB5 = bi1.B(b33Var, ll5VarJ02);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.n0();
                } else {
                    b33Var.l(do3Var);
                }
                nl8.B(b33Var, ne1Var2, b85VarC3);
                nl8.B(b33Var, ne1Var6, sb6VarM4);
                fo0.t(iHashCode4, b33Var, ne1Var4, b33Var);
                nl8.B(b33Var, ne1Var5, ll5VarB5);
                zI2 = b33Var.i(context);
                objP2 = b33Var.P();
                if (!zI2 || objP2 == obj3) {
                    objP2 = new l(context, (byte) 25);
                    b33Var.k0(objP2);
                }
                ah.f((f13) objP2, l68.m(ll5Var2, 40.0f), false, null, null, null, rw.Y(61805058, new lz2(ai6Var3, (byte) 4), b33Var), b33Var, 1572912, 60);
                b33Var.q(true);
                b33Var.q(true);
            }
            ai6Var2 = ai6Var;
            f = fFloatValue;
            i3 = i5;
            y37Var = new y37(im1Var3, umVar4, z83Var, zq5Var3, th6Var, context2, umVar5);
            umVar2 = umVar4;
            b33Var2.k0(y37Var);
            ll5 ll5VarB32 = xt8.b(ll5VarH2, dj9.a, (PointerInputEventHandler) y37Var);
            if ((i3 & 112) != 32) {
                k76Var2 = k76Var;
                zI = b33Var2.i(umVar2) | ((i3 & 7168) != 2048) | ((i3 & 112) != 32 || ((i3 & 64) != 0 && b33Var2.i(ai6Var2))) | b33Var2.d(f) | b33Var2.g(l79VarH) | b33Var2.g(b89VarA) | b33Var2.g(k76Var2);
                objP = b33Var2.P();
                if (zI) {
                    float f42 = f;
                    ai6 ai6Var42 = ai6Var2;
                    context = context2;
                    obj3 = obj2;
                    dw9 dw9Var2 = new dw9(umVar2, z, ai6Var42, f42, l79VarH, b89VarA, k76Var2, (byte) 0);
                    ai6Var3 = ai6Var42;
                    b33Var2.k0(dw9Var2);
                    objP = dw9Var2;
                    de0.a(y06.L(ll5VarB32, (h13) objP), b33Var2, 0);
                    ll5 ll5VarM2 = l68.m(il5Var, 48.0f);
                    b85 b85VarC22 = de0.c(t.n0, false);
                    int iHashCode32 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM32 = b33Var2.m();
                    ll5 ll5VarB42 = bi1.B(b33Var2, ll5VarM2);
                    b33Var2.e0();
                    if (b33Var2.T) {
                    }
                    nl8.B(b33Var2, ne1Var2, b85VarC22);
                    ne1 ne1Var62 = ne1Var;
                    nl8.B(b33Var2, ne1Var62, sb6VarM32);
                    fo0.t(iHashCode32, b33Var2, ne1Var4, b33Var2);
                    nl8.B(b33Var2, ne1Var5, ll5VarB42);
                    e86 e86Var2 = di3.a;
                    b33Var = b33Var2;
                    fi3.a(wl1.f(null, "volume"), null, l68.m(il5Var, 24.0f), p81.c(ai6Var3.a, 0.72f), b33Var, 432, 0);
                    b33Var.q(true);
                    ll5 ll5VarJ022 = rr5.j0(il5Var, 0.0f, 0.0f, 12.0f, 0.0f, 11);
                    ll5Var2 = il5Var;
                    b85 b85VarC32 = de0.c(nb0Var, false);
                    int iHashCode42 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM42 = b33Var.m();
                    ll5 ll5VarB52 = bi1.B(b33Var, ll5VarJ022);
                    b33Var.e0();
                    if (b33Var.T) {
                    }
                    nl8.B(b33Var, ne1Var2, b85VarC32);
                    nl8.B(b33Var, ne1Var62, sb6VarM42);
                    fo0.t(iHashCode42, b33Var, ne1Var4, b33Var);
                    nl8.B(b33Var, ne1Var5, ll5VarB52);
                    zI2 = b33Var.i(context);
                    objP2 = b33Var.P();
                    if (!zI2) {
                        objP2 = new l(context, (byte) 25);
                        b33Var.k0(objP2);
                        ah.f((f13) objP2, l68.m(ll5Var2, 40.0f), false, null, null, null, rw.Y(61805058, new lz2(ai6Var3, (byte) 4), b33Var), b33Var, 1572912, 60);
                        b33Var.q(true);
                        b33Var.q(true);
                    }
                }
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q11(th6Var, ai6Var3, ll5Var2, z, i);
        }
    }

    public static final void c(l73 l73Var, qo9 qo9Var) {
        ArrayList arrayList = qo9Var.n0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ro9 ro9Var = (ro9) arrayList.get(i);
            if (ro9Var instanceof to9) {
                x86 x86Var = new x86();
                to9 to9Var = (to9) ro9Var;
                x86Var.d = to9Var.Y;
                x86Var.n = true;
                x86Var.c();
                x86Var.s.l(to9Var.Z);
                x86Var.c();
                x86Var.c();
                x86Var.b = to9Var.h0;
                x86Var.c();
                x86Var.c = to9Var.i0;
                x86Var.c();
                x86Var.g = to9Var.j0;
                x86Var.c();
                x86Var.e = to9Var.k0;
                x86Var.c();
                x86Var.f = to9Var.l0;
                x86Var.o = true;
                x86Var.c();
                x86Var.h = to9Var.m0;
                x86Var.o = true;
                x86Var.c();
                x86Var.i = to9Var.n0;
                x86Var.o = true;
                x86Var.c();
                x86Var.j = to9Var.o0;
                x86Var.o = true;
                x86Var.c();
                x86Var.k = to9Var.p0;
                x86Var.p = true;
                x86Var.c();
                x86Var.l = to9Var.q0;
                x86Var.p = true;
                x86Var.c();
                x86Var.m = to9Var.r0;
                x86Var.p = true;
                x86Var.c();
                l73Var.e(i, x86Var);
            } else if (ro9Var instanceof qo9) {
                l73 l73Var2 = new l73();
                qo9 qo9Var2 = (qo9) ro9Var;
                l73Var2.k = qo9Var2.X;
                l73Var2.c();
                l73Var2.l = qo9Var2.Y;
                l73Var2.s = true;
                l73Var2.c();
                l73Var2.o = qo9Var2.i0;
                l73Var2.s = true;
                l73Var2.c();
                l73Var2.p = qo9Var2.j0;
                l73Var2.s = true;
                l73Var2.c();
                l73Var2.q = qo9Var2.k0;
                l73Var2.s = true;
                l73Var2.c();
                l73Var2.r = qo9Var2.l0;
                l73Var2.s = true;
                l73Var2.c();
                l73Var2.m = qo9Var2.Z;
                l73Var2.s = true;
                l73Var2.c();
                l73Var2.n = qo9Var2.h0;
                l73Var2.s = true;
                l73Var2.c();
                l73Var2.f = qo9Var2.m0;
                l73Var2.g = true;
                l73Var2.c();
                c(l73Var2, qo9Var2);
                l73Var.e(i, l73Var2);
            }
        }
    }

    public static final Object d(fo6 fo6Var, String str, fk1 fk1Var) {
        Object objA = fo6Var.a(str, new e59((byte) 24), fk1Var);
        return objA == jm1.X ? objA : dj9.a;
    }

    public static final long e(c79 c79Var, int i, boolean z, boolean z2) {
        oo5 oo5Var = c79Var.b;
        long j = c79Var.c;
        if (oo5Var.d(i) >= oo5Var.f) {
            return 9205357640488583168L;
        }
        return (Float.floatToRawIntBits(v62.A(c79Var.f(i, c79Var.a(((!z || z2) && (z || !z2)) ? Math.max(i + (-1), 0) : i) == c79Var.j(i)), 0.0f, (int) (j >> 32))) << 32) | (Float.floatToRawIntBits(v62.A(oo5Var.b(r3), 0.0f, (int) (j & 4294967295L))) & 4294967295L);
    }

    public static final boolean f(cp cpVar) {
        int length = cpVar.Y.length();
        List list = cpVar.X;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                bp bpVar = (bp) list.get(i);
                if ((bpVar.a instanceof nj4) && dp.b(0, length, bpVar.b, bpVar.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final so9 g(hl3 hl3Var, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        r02 r02Var = (r02) b33Var.k(jg1.i);
        float f = hl3Var.j;
        boolean zF = b33Var.f((Float.floatToRawIntBits(r02Var.a()) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
        Object objP = b33Var.P();
        if (zF || objP == kf1.a) {
            l73 l73Var = new l73();
            c(l73Var, hl3Var.f);
            float f2 = hl3Var.b;
            float f3 = hl3Var.c;
            long jFloatToRawIntBits = (Float.floatToRawIntBits(r02Var.D0(f2)) << 32) | (Float.floatToRawIntBits(r02Var.D0(f3)) & 4294967295L);
            float fIntBitsToFloat = hl3Var.d;
            float fIntBitsToFloat2 = hl3Var.e;
            if (Float.isNaN(fIntBitsToFloat)) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            }
            if (Float.isNaN(fIntBitsToFloat2)) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(fIntBitsToFloat2));
            so9 so9Var = new so9(l73Var);
            String str = hl3Var.a;
            long j = hl3Var.g;
            ad0 ad0Var = j != 16 ? new ad0(j, hl3Var.h) : null;
            boolean z = hl3Var.i;
            so9Var.j0.setValue(new f68(jFloatToRawIntBits));
            so9Var.k0.setValue(Boolean.valueOf(z));
            po9 po9Var = so9Var.l0;
            po9Var.g.setValue(ad0Var);
            po9Var.i.setValue(new f68(jFloatToRawIntBits2));
            po9Var.c = str;
            b33Var.k0(so9Var);
            objP = so9Var;
        }
        return (so9) objP;
    }

    public static final Object h(rp7 rp7Var, boolean z, Object obj, v13 v13Var) {
        Object hd1Var;
        Object objY;
        try {
            if (v13Var instanceof t90) {
                eh9.U(2, v13Var);
                hd1Var = v13Var.l(obj, rp7Var);
            } else {
                hd1Var = a52.h0(v13Var, obj, rp7Var);
            }
        } catch (p32 e) {
            Throwable th = e.X;
            rp7Var.X(new hd1(th, false));
            throw th;
        } catch (Throwable th2) {
            hd1Var = new hd1(th2, false);
        }
        jm1 jm1Var = jm1.X;
        if (hd1Var == jm1Var || (objY = rp7Var.Y(hd1Var)) == dt1.k) {
            return jm1Var;
        }
        rp7Var.t0();
        if (!(objY instanceof hd1)) {
            return dt1.q0(objY);
        }
        if (!z) {
            Throwable th3 = ((hd1) objY).a;
            if ((th3 instanceof pa9) && ((pa9) th3).X == rp7Var) {
                if (hd1Var instanceof hd1) {
                    throw ((hd1) hd1Var).a;
                }
                return hd1Var;
            }
        }
        throw ((hd1) objY).a;
    }

    public static final Object i(fk1 fk1Var) throws p32 {
        Object obj;
        zl1 zl1VarZ = fk1Var.z();
        y12.T(zl1VarZ);
        ek1 ek1VarN = a52.N(fk1Var);
        q32 q32Var = ek1VarN instanceof q32 ? (q32) ek1VarN : null;
        Object obj2 = jm1.X;
        Object obj3 = dj9.a;
        if (q32Var == null) {
            obj = obj3;
        } else {
            bm1 bm1Var = q32Var.h0;
            if (k75.p0(bm1Var, zl1VarZ)) {
                q32Var.j0 = obj3;
                q32Var.Z = 1;
                bm1Var.D0(zl1VarZ, q32Var);
            } else {
                e2a e2aVar = new e2a(e2a.Z);
                zl1 zl1VarF0 = zl1VarZ.f0(e2aVar);
                q32Var.j0 = obj3;
                q32Var.Z = 1;
                bm1Var.D0(zl1VarF0, q32Var);
                if (e2aVar.Y) {
                    yi2 yi2VarA = q89.a();
                    et etVar = yi2VarA.i0;
                    if (!(etVar != null ? etVar.isEmpty() : true)) {
                        if (yi2VarA.Z >= 4294967296L) {
                            q32Var.j0 = obj3;
                            q32Var.Z = 1;
                            yi2VarA.H0(q32Var);
                        } else {
                            yi2VarA.I0(true);
                            try {
                                q32Var.run();
                                do {
                                } while (yi2VarA.K0());
                            } finally {
                                try {
                                } finally {
                                }
                            }
                        }
                    }
                    obj = obj3;
                }
            }
            obj = obj2;
        }
        return obj == obj2 ? obj : obj3;
    }
}

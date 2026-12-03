package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class tt3 {
    public static volatile f13 a = new w6(9);
    public static final ww6 b = new ww6((byte) 4);
    public static final ce1 c = new ce1(-607823675, false, new je1(15));
    public static final ce1 d = new ce1(1218733037, false, new je1(16));
    public static final ce1 e = new ce1(2085052973, false, new wa1(15));
    public static final ce1 f = new ce1(-1151034782, false, new le1(2));
    public static final ce1 g = new ce1(641200809, false, new le1(29));
    public static final bf6 h = new bf6(null, new ne6());
    public static hl3 i;
    public static hl3 j;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A(th6 th6Var, fc5 fc5Var, lf1 lf1Var, int i2) throws Throwable {
        th6 th6Var2;
        char c2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1227679653);
        byte b2 = 2;
        int i3 = (b33Var.i(th6Var) ? 4 : 2) | i2 | (b33Var.i(fc5Var) ? 32 : 16);
        byte b3 = 1;
        byte b4 = 0;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            if (fc5Var == null) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new fx4(th6Var, fc5Var, i2, b3);
                    return;
                }
                return;
            }
            String str = fc5Var.a;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = k35.i.w(y76.D(context));
                b33Var.k0(objP);
            }
            k35 k35Var = (k35) objP;
            boolean zI = b33Var.i(k35Var) | b33Var.i(fc5Var);
            Object objP2 = b33Var.P();
            Object[] objArr = 0;
            if (zI || objP2 == zh0Var) {
                objP2 = new c7((Object) k35Var, (Object) fc5Var, (ek1) (objArr == true ? 1 : 0), (byte) 25);
                b33Var.k0(objP2);
            }
            mj7.W(b33Var, (v13) objP2, str);
            boolean zG = b33Var.g(str);
            Object objP3 = b33Var.P();
            if (zG || objP3 == zh0Var) {
                objP3 = k35Var.n(fc5Var, false);
                b33Var.k0(objP3);
            }
            t45 t45Var = (t45) m52.m((js2) objP3, p45.a, b33Var, 48, 6).getValue();
            s45 s45Var = t45Var instanceof s45 ? (s45) t45Var : null;
            rc8 rc8Var = s45Var != null ? s45Var.a : null;
            if (rc8Var != null) {
                b15 b15Var = rc8Var.b;
                if (b15Var.b()) {
                    b33Var.b0(2137871783);
                    b33Var.q(false);
                    q15 q15VarA = q15.a(rr5.l0(-4294967296L, b33Var, 6), 31743);
                    Object objP4 = b33Var.P();
                    if (objP4 == zh0Var) {
                        objP4 = Boolean.valueOf(f72.y(context));
                        b33Var.k0(objP4);
                    }
                    boolean zBooleanValue = ((Boolean) objP4).booleanValue();
                    Object objP5 = b33Var.P();
                    if (objP5 == zh0Var) {
                        objP5 = new v05[1];
                        b33Var.k0(objP5);
                    }
                    v05[] v05VarArr = (v05[]) objP5;
                    long j2 = rc8Var.e;
                    boolean zI2 = b33Var.i(v05VarArr);
                    Object objP6 = b33Var.P();
                    if (zI2 || objP6 == zh0Var) {
                        objP6 = new gx4(v05VarArr, b4);
                        b33Var.k0(objP6);
                    }
                    u45 u45VarY0 = w02.y0(th6Var, j2, null, (f13) objP6, null, b33Var, (i3 & 14) | 8, 20);
                    th6Var2 = th6Var;
                    b33Var = b33Var;
                    boolean zG2 = b33Var.g(rc8Var);
                    Object objP7 = b33Var.P();
                    if (zG2 || objP7 == zh0Var) {
                        String str2 = rc8Var.a;
                        v45 v45Var = rc8Var.c;
                        String str3 = rc8Var.d;
                        long j3 = rc8Var.e;
                        boolean z = rc8Var.f;
                        c2 = 0;
                        boolean z2 = rc8Var.g;
                        String str4 = rc8Var.i;
                        String str5 = rc8Var.j;
                        String str6 = rc8Var.k;
                        str2.getClass();
                        v45Var.getClass();
                        str3.getClass();
                        rc8 rc8Var2 = new rc8(str2, b15Var, v45Var, str3, j3, z, z2, null, str4, str5, str6);
                        b33Var.k0(rc8Var2);
                        objP7 = rc8Var2;
                    } else {
                        c2 = 0;
                    }
                    v05 v05VarE0 = v62.e0((rc8) objP7, q15VarA, u45VarY0, zBooleanValue, b33Var, 3080);
                    v05VarArr[c2] = v05VarE0;
                    boolean zG3 = b33Var.g(v05VarE0);
                    Object objP8 = b33Var.P();
                    if (zG3 || objP8 == zh0Var) {
                        objP8 = new jx4(th6Var2, rc8Var);
                        b33Var.k0(objP8);
                    }
                    v62.i(v05VarE0, (jx4) objP8, l68.c, false, b33Var, 3456, 0);
                }
            }
            b33Var.b0(2137482578);
            mp2 mp2Var = l68.c;
            b85 b85VarC = de0.c(t.n0, false);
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
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            k02.a(fc5Var.d.n, bi1.h(rr5.B(l68.m(il5.b, 270.0f), hk7.b(24.0f)), 2522015787032510464L, oz.z), kj1.a, b33Var, 1572912);
            b33Var.q(true);
            b33Var.q(false);
            zb7 zb7VarU2 = b33Var.u();
            if (zb7VarU2 != null) {
                zb7VarU2.d = new fx4(th6Var, fc5Var, i2, b2);
                return;
            }
            return;
        }
        th6Var2 = th6Var;
        b33Var.V();
        zb7 zb7VarU3 = b33Var.u();
        if (zb7VarU3 != null) {
            zb7VarU3.d = new fx4(th6Var2, fc5Var, i2, (byte) 3);
        }
    }

    public static final hl3 A0() {
        hl3 hl3Var = j;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.BarChart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(6.0f, 20.0f, 6.0f, 20.0f);
        w86VarG.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarG.n(-7.0f);
        w86VarG.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarG.g(0.0f);
        w86VarG.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarG.n(7.0f);
        w86VarG.d(4.0f, 19.1f, 4.9f, 20.0f, 6.0f, 20.0f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var2 = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(16.0f, 15.0f);
        w86Var.n(3.0f);
        w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86Var.g(0.0f);
        w86Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86Var.n(-3.0f);
        w86Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86Var.g(0.0f);
        w86Var.d(16.9f, 13.0f, 16.0f, 13.9f, 16.0f, 15.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var3 = new nb8(-72057594037927936L);
        w86 w86VarG2 = u06.g(12.0f, 20.0f, 12.0f, 20.0f);
        w86VarG2.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarG2.m(6.0f);
        w86VarG2.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarG2.g(0.0f);
        w86VarG2.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarG2.n(12.0f);
        w86VarG2.d(10.0f, 19.1f, 10.9f, 20.0f, 12.0f, 20.0f);
        w86VarG2.c();
        gl3.c(gl3Var, w86VarG2.a, 0, nb8Var3, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        j = hl3VarD;
        return hl3VarD;
    }

    public static final void B(th6 th6Var, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) throws Throwable {
        f13 f13Var3;
        th6 th6Var2;
        fc5 fc5Var;
        f13 f13Var4;
        um umVar;
        fc5 fc5Var2;
        float f2;
        dj9 dj9Var;
        byte b2;
        boolean z;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(6353225);
        int i3 = i2 | (b33Var.i(th6Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16) | (b33Var.i(f13Var2) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            r02 r02Var = (r02) b33Var.k(jg1.i);
            fc5 fc5VarC = th6Var.c();
            y95 y95VarB = th6Var.b();
            int i4 = i3 & 14;
            boolean zI = (i4 == 4 || b33Var.i(th6Var)) | b33Var.i(fc5VarC) | ((i3 & 896) == 256);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (zI || objP == obj) {
                fc5Var = fc5VarC;
                Object peVar = new pe(th6Var, fc5Var, f13Var2, null, (byte) 1);
                f13Var4 = f13Var2;
                b33Var.k0(peVar);
                objP = peVar;
            } else {
                fc5Var = fc5VarC;
                f13Var4 = f13Var2;
            }
            mj7.X(y95VarB, fc5Var, (v13) objP, b33Var);
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = rr5.a(0.0f);
                b33Var.k0(objP2);
            }
            um umVar2 = (um) objP2;
            float fD0 = r02Var.D0(140.0f);
            float fD02 = r02Var.D0(35.0f);
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = mj7.s0(b33Var);
                b33Var.k0(objP3);
            }
            im1 im1Var = (im1) objP3;
            sd0.a(false, f13Var4, b33Var, (i3 >> 3) & 112, 1);
            mp2 mp2Var = l68.c;
            ll5 ll5VarH = bi1.h(mp2Var, -72057594037927936L, oz.z);
            int i5 = i3 & 112;
            boolean zI2 = b33Var.i(umVar2) | b33Var.d(fD0) | b33Var.d(fD02) | (i5 == 32) | b33Var.i(im1Var);
            Object objP4 = b33Var.P();
            if (zI2 || objP4 == obj) {
                umVar = umVar2;
                fc5Var2 = fc5Var;
                f2 = fD0;
                th6Var2 = th6Var;
                Object xm4Var = new xm4(umVar, f2, fD02, f13Var, im1Var);
                b33Var.k0(xm4Var);
                objP4 = xm4Var;
            } else {
                th6Var2 = th6Var;
                umVar = umVar2;
                fc5Var2 = fc5Var;
                f2 = fD0;
            }
            dj9 dj9Var2 = dj9.a;
            ll5 ll5VarB = xt8.b(ll5VarH, dj9Var2, (PointerInputEventHandler) objP4);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            f13 f13Var5 = p74.W0;
            if (z2) {
                b33Var.l(f13Var5);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            z(fc5Var2, b33Var, 0);
            boolean zI3 = b33Var.i(umVar) | b33Var.d(f2);
            Object objP5 = b33Var.P();
            if (zI3 || objP5 == obj) {
                dj9Var = dj9Var2;
                b2 = 0;
                objP5 = new ex4(umVar, f2, b2);
                b33Var.k0(objP5);
            } else {
                dj9Var = dj9Var2;
                b2 = 0;
            }
            ll5 ll5VarO = bi1.O(bi1.O(yd5.C(mp2Var, (h13) objP5), bi1.m), bi1.o);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, b2);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarO);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(f13Var5);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            i(0, b33Var);
            ll5 ll5VarF = l68.f(new e84(1.0f, true), 1.0f);
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, ll5VarF);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(f13Var5);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB4);
            int i6 = 8 | i4;
            A(th6Var2, fc5Var2, b33Var, i6);
            b33Var.q(true);
            E(th6Var2, fc5Var2, b33Var, i6);
            ll5 ll5VarF2 = l68.f(il5.b, 1.0f);
            boolean z3 = i5 == 32;
            Object objP6 = b33Var.P();
            if (z3 || objP6 == obj) {
                f13Var3 = f13Var;
                z = true;
                objP6 = new wv3(f13Var3, 1 == true ? 1 : 0);
                b33Var.k0(objP6);
            } else {
                f13Var3 = f13Var;
                z = true;
            }
            k0(xt8.b(ll5VarF2, dj9Var, (PointerInputEventHandler) objP6), b33Var, 0);
            b33Var.q(z);
            b33Var.q(z);
        } else {
            f13Var3 = f13Var;
            th6Var2 = th6Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((byte) 0, i2, (Object) th6Var2, (Object) f13Var3, (Object) f13Var2);
        }
    }

    public static final void C(ai6 ai6Var, th6 th6Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-343847367);
        int i3 = (b33Var.g(ai6Var) ? 4 : 2) | i2 | (b33Var.i(th6Var) ? 32 : 16);
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            mb0 mb0Var = t.t0;
            il5 il5Var = il5.b;
            el7 el7VarA = cl7.a(rw.c, mb0Var, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, il5Var);
            ff1.l.getClass();
            do3 do3Var = p74.W0;
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            ce1 ce1Var = i52.g;
            byte b3 = 3;
            if (ce1Var == null) {
                b33Var.b0(-1957696747);
            } else {
                b33Var.b0(-63151508);
                ce1Var.j(th6Var, new p81(ai6Var.a), b33Var, Integer.valueOf(((i3 >> 3) & 14) | 8));
            }
            b33Var.q(false);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new dh2((byte) 15);
                b33Var.k0(objP);
            }
            ah.f((f13) objP, null, false, null, null, null, rw.Y(98886903, new lz2(ai6Var, b3), b33Var), b33Var, 1572870, 62);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new dh2((byte) 13);
                b33Var.k0(objP2);
            }
            e86 e86Var = w05.a;
            ah.f((f13) objP2, null, ((Boolean) w05.c.getValue()).booleanValue(), null, null, null, rw.Y(1869806496, new lz2(ai6Var, b2), b33Var), b33Var, 1572870, 58);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new mz2(ai6Var, th6Var, i2);
        }
    }

    public static final void C0(zl1 zl1Var, Throwable th) {
        if (th instanceof p32) {
            th = ((p32) th).X;
        }
        try {
            cm1 cm1Var = (cm1) zl1Var.k0(t.W0);
            if (cm1Var != null) {
                cm1Var.w(zl1Var, th);
            } else {
                st3.u(zl1Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                x32.e(runtimeException, th);
                th = runtimeException;
            }
            st3.u(zl1Var, th);
        }
    }

    public static final void D(th6 th6Var, y13 y13Var, u15 u15Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(63177643);
        byte b2 = 2;
        int i3 = i2 | (b33Var.i(th6Var) ? 4 : 2) | (b33Var.i(y13Var) ? 32 : 16);
        byte b3 = 0;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            mp2 mp2Var = l68.c;
            mp2Var.getClass();
            ll5 ll5VarO = y76.O(mp2Var, new v15(u15Var, b3));
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new oz2(u15Var, b2);
                b33Var.k0(objP);
            }
            ll5 ll5VarC = yd5.C(ll5VarO, (h13) objP);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarC);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarJ0 = rr5.j0(rr5.h0(rr5.B(mp2Var, hk7.b(12.0f)), 24.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 12.0f, 7);
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarJ0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            y13Var.j(th6Var, mp2Var, b33Var, Integer.valueOf(((i3 << 3) & 896) | (i3 & 14) | 56));
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 15, i2, (Object) th6Var, (Object) y13Var, (Object) u15Var);
        }
    }

    public static final ll5 D0(ll5 ll5Var, h13 h13Var) {
        return ll5Var.c(new d54(h13Var, null));
    }

    public static final void E(th6 th6Var, fc5 fc5Var, lf1 lf1Var, int i2) {
        th6 th6Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2120003708);
        byte b2 = 4;
        int i3 = (b33Var.i(th6Var) ? 4 : 2) | i2 | (b33Var.i(fc5Var) ? 32 : 16);
        if (!b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            th6Var2 = th6Var;
            b33Var.V();
        } else {
            if (fc5Var == null) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new fx4(th6Var, fc5Var, i2, b2);
                    return;
                }
                return;
            }
            wc5 wc5Var = fc5Var.d;
            wc5Var.getClass();
            il5 il5Var = il5.b;
            ll5 ll5VarG = bi1.g(rr5.B(l68.f(rr5.g0(il5Var, 16.0f, 8.0f), 1.0f), hk7.b(26.0f)), n69.F(r55.Z(new p81(3386706915487645696L), new p81(1513209470501519360L)), 0.0f, 0.0f, 14));
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new wr4((byte) 19);
                b33Var.k0(objP);
            }
            ll5 ll5VarI0 = rr5.i0(y06.M(ll5VarG, (h13) objP), 14.0f, 14.0f, 14.0f, 8.0f);
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarI0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            mb0 mb0Var = t.t0;
            el7 el7VarA = cl7.a(rw.c, mb0Var, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, il5Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            k02.a(wc5Var.n, bi1.j(bi1.h(rr5.B(l68.m(il5Var, 52.0f), hk7.b(12.0f)), 2522015787032510464L, oz.z), 0.5f, 2810246163184222208L, hk7.b(12.0f)), kj1.a, b33Var, 1572912);
            d6.j(b33Var, l68.o(il5Var, 12.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            CharSequence charSequence = wc5Var.a;
            String string = charSequence != null ? charSequence.toString() : null;
            if (string == null) {
                string = "";
            }
            z69.b(string, null, -4294967296L, 0L, null, 0L, null, 0L, 2, false, 1, 0, new b89(0L, hk8.h(16), ax2.l0, null, 0L, null, 0, 0L, null, 16777209), b33Var, 384, 12607872, 110586);
            CharSequence charSequence2 = wc5Var.b;
            String string2 = charSequence2 != null ? charSequence2.toString() : null;
            z69.b(string2 == null ? "" : string2, null, p81.c(-4294967296L, 0.62f), 0L, null, 0L, null, 0L, 2, false, 1, 0, new b89(0L, hk8.h(14), null, null, 0L, null, 0, 0L, null, 16777213), b33Var, 384, 12607872, 110586);
            b33Var = b33Var;
            b33Var.q(true);
            b33Var.q(true);
            d6.j(b33Var, l68.h(il5Var, 10.0f));
            int i4 = i3 & 14;
            th6Var2 = th6Var;
            L(th6Var2, b33Var, 8 | i4);
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 6.0f, 0.0f, 0.0f, 13);
            el7 el7VarA2 = cl7.a(rw.h, mb0Var, b33Var, 54);
            int iHashCode4 = Long.hashCode(b33Var.U);
            sb6 sb6VarM4 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, ll5VarJ0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM4);
            fo0.t(iHashCode4, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB4);
            hl3 hl3VarV = l80.V();
            boolean z2 = i4 == 4 || b33Var.i(th6Var2);
            Object objP2 = b33Var.P();
            if (z2 || objP2 == zh0Var) {
                objP2 = new gr(th6Var2, (byte) 10);
                b33Var.k0(objP2);
            }
            k(hl3VarV, 30.0f, true, (f13) objP2, b33Var, 432);
            hl3 hl3VarK = th6Var2.e() ? l80.K(tq1.h, "pause") : l80.U();
            boolean z3 = i4 == 4 || b33Var.i(th6Var2);
            Object objP3 = b33Var.P();
            if (z3 || objP3 == zh0Var) {
                objP3 = new gr(th6Var2, (byte) 11);
                b33Var.k0(objP3);
            }
            k(hl3VarK, 38.0f, true, (f13) objP3, b33Var, 432);
            hl3 hl3VarR = l80.R();
            boolean z4 = th6Var2.l.h() < r55.R(th6Var2.d());
            boolean z5 = i4 == 4 || b33Var.i(th6Var2);
            Object objP4 = b33Var.P();
            if (z5 || objP4 == zh0Var) {
                objP4 = new gr(th6Var2, (byte) 9);
                b33Var.k0(objP4);
            }
            k(hl3VarR, 30.0f, z4, (f13) objP4, b33Var, 48);
            b33Var.q(true);
            b33Var.q(true);
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            zb7VarU2.d = new fx4(th6Var2, fc5Var, i2, (byte) 0);
        }
    }

    public static final ll5 E0(ll5 ll5Var, h13 h13Var) {
        return ll5Var.c(new d54(null, h13Var));
    }

    public static final void F(String str, boolean z, List list, f13 f13Var, lf1 lf1Var, int i2) {
        boolean z2;
        bf3 bf3Var = oz.z;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(604908953);
        int i3 = (b33Var.g(str) ? 4 : 2) | i2 | (b33Var.h(z) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= b33Var.g(list) ? 256 : 128;
        }
        int i4 = i3 | (b33Var.i(f13Var) ? 2048 : 1024);
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            fk7 fk7VarB = hk7.b(8.0f);
            String strJ = un9.j(R.string.look_palette_a11y, new Object[]{str}, b33Var);
            il5 il5Var = il5.b;
            ll5 ll5VarZ = eh9.Z(bi1.j(rr5.B(l68.m(il5Var, 48.0f), fk7VarB), z ? 2.0f : 1.0f, z ? k76Var.e : k76Var.d, fk7VarB), false, null, null, f13Var, 15);
            boolean zG = b33Var.g(strJ);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                objP = new ub8(strJ, (byte) 13);
                b33Var.k0(objP);
            }
            ll5 ll5VarB = nw7.b(ll5VarZ, false, (h13) objP);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            if (list == null) {
                b33Var.b0(-593819649);
                ll5 ll5VarH = bi1.h(l68.c, -17343425833598976L, bf3Var);
                b85 b85VarC2 = de0.c(t.n0, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, b85VarC2);
                nl8.B(b33Var, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB3);
                e86 e86Var = di3.a;
                fi3.a(wl1.f(null, "palette"), null, l68.m(il5Var, 24.0f), -4294967296L, b33Var, 3504, 0);
                b33Var.q(true);
                b33Var.q(false);
                z2 = true;
            } else {
                b33Var.b0(-593582592);
                mp2 mp2Var = l68.c;
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB4 = bi1.B(b33Var, mp2Var);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, ka1VarA);
                nl8.B(b33Var, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB4);
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                de0.a(bi1.h(l68.f(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), ((p81) list.get(0)).a, bf3Var), b33Var, 0);
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                ll5 ll5VarF = l68.f(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f);
                el7 el7VarA = cl7.a(rw.c, t.s0, b33Var, 0);
                int iHashCode4 = Long.hashCode(b33Var.U);
                sb6 sb6VarM4 = b33Var.m();
                ll5 ll5VarB5 = bi1.B(b33Var, ll5VarF);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, el7VarA);
                nl8.B(b33Var, ne1Var2, sb6VarM4);
                fo0.t(iHashCode4, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB5);
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                de0.a(bi1.h(l68.c(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), ((p81) list.get(1)).a, bf3Var), b33Var, 0);
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                z2 = true;
                de0.a(bi1.h(l68.c(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), ((p81) list.get(2)).a, bf3Var), b33Var, 0);
                b33Var.q(true);
                b33Var.q(true);
                b33Var.q(false);
            }
            b33Var.q(z2);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x68(str, z, list, f13Var, i2, (byte) 2);
        }
    }

    public static final ll5 F0(ll5 ll5Var, h13 h13Var) {
        return ll5Var.c(new c06(h13Var));
    }

    public static final void G(int i2, lf1 lf1Var, boolean z) {
        b91 b91Var;
        float f2;
        float f3;
        int iIntValue;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1370760729);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            boolean z2 = ((ez4) b33Var.k(i89.c)).a;
            fk7 fk7VarB = hk7.b(z2 ? 22.0f : 12.0f);
            rb2 rb2Var = ch.b;
            pj8 pj8VarV1 = y76.D((Context) b33Var.k(rb2Var)).e.v1(cz4.h, b33Var, 0);
            Integer numValueOf = null;
            if (((x81) y76.D((Context) b33Var.k(rb2Var)).e.v1(cz4.g, b33Var, 0).getValue()) != x81.Y && (iIntValue = ((Number) pj8VarV1.getValue()).intValue()) != 0 && (16777215 & iIntValue) != 12739135) {
                numValueOf = Integer.valueOf(iIntValue);
            }
            if (numValueOf != null) {
                b33Var.b0(216722423);
                int iIntValue2 = numValueOf.intValue();
                boolean z3 = k76Var.n;
                boolean z4 = k76Var.o;
                b91 b91VarD = i89.d(iIntValue2, b33Var, z3);
                boolean zG = b33Var.g(b91VarD) | b33Var.h(z3) | b33Var.h(z4) | b33Var.h(z2);
                Object objP = b33Var.P();
                if (zG || objP == kf1.a) {
                    objP = i89.b(b91VarD, z3, z4, z2);
                    b33Var.k0(objP);
                }
                b91Var = (b91) objP;
                b33Var.q(false);
            } else {
                b33Var.b0(216890319);
                b91Var = ((h75) b33Var.k(j75.b)).a;
                b33Var.q(false);
            }
            il5 il5Var = il5.b;
            if (z) {
                f2 = 150.0f;
                f3 = 300.0f;
            } else {
                f2 = 120.0f;
                f3 = 240.0f;
            }
            ll5 ll5VarB = rr5.B(l68.n(il5Var, f2, f3), fk7VarB);
            long j2 = b91Var.p;
            long j3 = b91Var.f;
            long j4 = b91Var.a;
            bf3 bf3Var = oz.z;
            ll5 ll5VarJ = bi1.j(bi1.h(ll5VarB, j2, bf3Var), 1.0f, k76Var.d, fk7VarB);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarJ);
            ff1.l.getClass();
            b33Var.e0();
            boolean z5 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z5) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf2);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            mp2 mp2Var = l68.c;
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, mp2Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            ma1 ma1Var = ma1.b;
            ll5 ll5VarH0 = rr5.h0(bi1.h(ma1Var.a(l68.f(il5Var, 1.0f), 0.2f, true), b91Var.F, bf3Var), 10.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, ll5VarH0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB4);
            ll5 ll5VarM = l68.m(il5Var, 10.0f);
            fk7 fk7Var = hk7.a;
            de0.a(bi1.h(rr5.B(ll5VarM, fk7Var), j4, bf3Var), b33Var, 0);
            gl7 gl7Var = gl7.a;
            b91 b91Var2 = b91Var;
            d6.j(b33Var, gl7Var.a(il5Var, 1.0f, true));
            de0.a(bi1.h(rr5.B(l68.m(il5Var, 10.0f), fk7Var), j3, bf3Var), b33Var, 0);
            b33Var.q(true);
            ll5 ll5VarF0 = rr5.f0(ma1Var.a(il5Var, 0.8f, true), 10.0f);
            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode4 = Long.hashCode(b33Var.U);
            sb6 sb6VarM4 = b33Var.m();
            ll5 ll5VarB5 = bi1.B(b33Var, ll5VarF0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM4);
            fo0.t(iHashCode4, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB5);
            de0.a(bi1.h(rr5.B(ma1Var.a(l68.f(il5Var, 1.0f), 1.0f, true), hk7.b(8.0f)), j4, bf3Var), b33Var, 0);
            ll5 ll5VarA = ma1Var.a(wl1.h(il5Var, 8.0f, b33Var, il5Var, 1.0f), 0.6f, true);
            el7 el7VarA2 = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.s0, b33Var, 6);
            int iHashCode5 = Long.hashCode(b33Var.U);
            sb6 sb6VarM5 = b33Var.m();
            ll5 ll5VarB6 = bi1.B(b33Var, ll5VarA);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM5);
            fo0.t(iHashCode5, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB6);
            de0.a(bi1.h(rr5.B(l68.c(gl7Var.a(il5Var, 1.0f, true), 1.0f), hk7.b(8.0f)), j3, bf3Var), b33Var, 0);
            de0.a(bi1.h(rr5.B(l68.c(gl7Var.a(il5Var, 1.0f, true), 1.0f), hk7.b(8.0f)), b91Var2.j, bf3Var), b33Var, 0);
            wl1.v(b33Var, true, il5Var, 8.0f, b33Var);
            ll5 ll5VarA2 = ma1Var.a(l68.f(il5Var, 1.0f), 0.3f, true);
            b85 b85VarC2 = de0.c(t.o0, false);
            int iHashCode6 = Long.hashCode(b33Var.U);
            sb6 sb6VarM6 = b33Var.m();
            ll5 ll5VarB7 = bi1.B(b33Var, ll5VarA2);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM6);
            fo0.t(iHashCode6, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB7);
            de0.a(bi1.h(rr5.B(l68.m(il5Var, 22.0f), fk7Var), b91Var2.c, bf3Var), b33Var, 0);
            b33Var.q(true);
            b33Var.q(true);
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ap1(z, i2, (byte) 7);
        }
    }

    public static final void H(it6 it6Var, f13 f13Var, lf1 lf1Var, int i2) {
        it6 it6Var2;
        f13 f13Var2;
        byte b2;
        Object w14Var;
        ne1 ne1Var;
        rb2 rb2Var;
        Set set;
        boolean z;
        int i3;
        zh0 zh0Var;
        il5 il5Var;
        do3 do3Var;
        ne1 ne1Var2;
        ne1 ne1Var3;
        ne1 ne1Var4;
        float f2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1922386629);
        int i4 = i2 | (b33Var.i(it6Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            int i5 = i4 & 112;
            sd0.a(false, f13Var, b33Var, i5, 1);
            ll5 ll5VarO = bi1.O(bi1.O(l68.c, bi1.m), bi1.o);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarO);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var2 = p74.W0;
            if (z2) {
                b33Var.l(do3Var2);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var5 = t.O0;
            nl8.B(b33Var, ne1Var5, ka1VarA);
            ne1 ne1Var6 = t.N0;
            nl8.B(b33Var, ne1Var6, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var7 = t.P0;
            nl8.B(b33Var, ne1Var7, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var8 = t.M0;
            nl8.B(b33Var, ne1Var8, ll5VarB);
            e0(un9.i(R.string.poster_pick_title, b33Var), f13Var, null, b33Var, i5, 4);
            il5 il5Var2 = il5.b;
            ll5 ll5VarH = l68.h(rr5.i0(l68.f(il5Var2, 1.0f), 20.0f, 8.0f, 20.0f, 8.0f), 37.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var2);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var5, el7VarA);
            nl8.B(b33Var, ne1Var6, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var7, b33Var);
            nl8.B(b33Var, ne1Var8, ll5VarB2);
            String strJ = un9.j(R.string.poster_pick_count, new Object[]{Integer.valueOf(it6Var.z().size())}, b33Var);
            rb2 rb2Var2 = i89.b;
            b89 b89Var = ((dh9) b33Var.k(rb2Var2)).c;
            ax2 ax2Var = ax2.l0;
            z69.b(strJ, new e84(1.0f, true), -3671307979849728L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(b89Var, 0L, hk8.h(14), ax2Var, null, null, null, 0L, null, 0, hk8.h(20), null, 0, 16646137), b33Var, 0, 0, 131064);
            String strI = un9.i(R.string.poster_pick_first_five, b33Var);
            int i6 = i4 & 14;
            boolean z3 = i6 == 4 || b33Var.i(it6Var);
            Object objP = b33Var.P();
            zh0 zh0Var2 = kf1.a;
            byte b3 = 8;
            if (z3 || objP == zh0Var2) {
                objP = new iq6(it6Var, b3);
                b33Var.k0(objP);
            }
            f72.n(strI, null, false, false, null, (f13) objP, b33Var, 0, 30);
            b33Var.q(true);
            Set setZ = it6Var.z();
            boolean z4 = i6 == 4 || b33Var.i(it6Var);
            Object objP2 = b33Var.P();
            if (z4 || objP2 == zh0Var2) {
                ne1Var = ne1Var5;
                rb2Var = rb2Var2;
                set = setZ;
                z = true;
                i3 = i6;
                zh0Var = zh0Var2;
                il5Var = il5Var2;
                do3Var = do3Var2;
                ne1Var2 = ne1Var6;
                ne1Var3 = ne1Var8;
                ne1Var4 = ne1Var7;
                f2 = 1.0f;
                w14Var = new w14(1, it6Var, it6.class, "togglePick", "togglePick(Ljava/lang/String;)V", 0, (byte) 3);
                b33Var.k0(w14Var);
            } else {
                zh0Var = zh0Var2;
                do3Var = do3Var2;
                i3 = i6;
                rb2Var = rb2Var2;
                set = setZ;
                w14Var = objP2;
                il5Var = il5Var2;
                ne1Var2 = ne1Var6;
                ne1Var3 = ne1Var8;
                ne1Var4 = ne1Var7;
                f2 = 1.0f;
                z = true;
                ne1Var = ne1Var5;
            }
            b33Var = b33Var;
            U(it6Var, set, (h13) ((h23) w14Var), new e84(f2, z), b33Var, 8 | i3);
            it6Var2 = it6Var;
            boolean zIsEmpty = it6Var2.z().isEmpty();
            boolean z5 = !zIsEmpty;
            ll5 ll5VarH2 = bi1.h(rr5.B(l68.h(rr5.g0(l68.f(il5Var, f2), 20.0f, 12.0f), 37.0f), hk7.a(50)), ((p81) w58.a(!zIsEmpty ? -4294967296L : -55663575020077056L, null, "next", b33Var, 384, 10).getValue()).a, oz.z);
            boolean z6 = (i3 == 4 || b33Var.i(it6Var2)) ? z : false;
            Object objP3 = b33Var.P();
            if (z6 || objP3 == zh0Var) {
                objP3 = new iq6(it6Var2, (byte) 9);
                b33Var.k0(objP3);
            }
            ll5 ll5VarZ = eh9.Z(ll5VarH2, z5, null, null, (f13) objP3, 14);
            b2 = 0;
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarZ);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var4, b33Var);
            nl8.B(b33Var, ne1Var3, ll5VarB3);
            f13Var2 = f13Var;
            z69.b(un9.i(R.string.poster_next, b33Var), null, !zIsEmpty ? -68948110730067968L : -26272052956626944L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(rb2Var)).k, 0L, hk8.h(15), ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, 0, 0, 131066);
            b33Var.q(z);
            b33Var.q(z);
        } else {
            it6Var2 = it6Var;
            f13Var2 = f13Var;
            b2 = 0;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gr6(it6Var2, f13Var2, i2, b2);
        }
    }

    public static final Object H0(sb6 sb6Var, xz6 xz6Var) {
        xz6Var.getClass();
        Object objB = sb6Var.get(xz6Var);
        if (objB == null) {
            objB = xz6Var.b();
        }
        return ((jo9) objB).a(sb6Var);
    }

    public static final void I(th6 th6Var, ej6 ej6Var, lf1 lf1Var, int i2) {
        String str;
        boolean z;
        wc5 wc5Var;
        Uri uri;
        th6Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(791451190);
        int i3 = (b33Var.i(th6Var) ? 4 : 2) | i2 | (b33Var.g(ej6Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            boolean z2 = ((ez4) b33Var.k(i89.c)).a;
            fc5 fc5VarC = th6Var.c();
            mp2 mp2Var = l68.c;
            ll5 ll5VarH = bi1.h(mp2Var, k76Var.a, oz.z);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            f13 f13Var = p74.W0;
            if (z3) {
                b33Var.l(f13Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            b33Var.b0(2077730949);
            b33Var.b0(2077787430);
            b33Var.q(false);
            if (z2) {
                ek1 ek1Var = null;
                String string = (fc5VarC == null || (wc5Var = fc5VarC.d) == null || (uri = wc5Var.n) == null) ? null : uri.toString();
                Context context = (Context) b33Var.k(ch.b);
                Object objP = b33Var.P();
                Object obj = kf1.a;
                if (objP == obj) {
                    objP = n62.N(string != null ? (lj3) ym1.b.get(string) : null);
                    b33Var.k0(objP);
                }
                zq5 zq5Var = (zq5) objP;
                boolean zG = b33Var.g(string) | b33Var.i(context);
                String str2 = string;
                Object objP2 = b33Var.P();
                if (zG || objP2 == obj) {
                    objP2 = new zm1(str2, context, zq5Var, ek1Var, (byte) 0);
                    str = str2;
                    b33Var.k0(objP2);
                } else {
                    str = str2;
                }
                mj7.W(b33Var, (v13) objP2, str);
                lj3 lj3Var = (lj3) zq5Var.getValue();
                boolean z4 = (i3 & 112) == 32;
                Object objP3 = b33Var.P();
                if (z4 || objP3 == obj) {
                    objP3 = new ar(ej6Var, (byte) 1);
                    b33Var.k0(objP3);
                }
                ll5 ll5VarC = yd5.C(mp2Var, (h13) objP3);
                b85 b85VarC2 = de0.c(nb0Var, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(f13Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, b85VarC2);
                nl8.B(b33Var, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB2);
                if (lj3Var != null) {
                    b33Var.b0(-261353287);
                    l6a.e(lj3Var, null, rw.h0(600, 0, null, 6), "bg", sg0.h, b33Var, 28032, 2);
                    b33Var.q(false);
                } else {
                    b33Var.b0(-260916032);
                    b33Var.q(false);
                }
                de0.a(bi1.g(mp2Var, n69.F(k76Var.n ? r55.Z(new p81(p81.c(-72057594037927936L, 0.4f)), new p81(p81.c(-72057594037927936L, 0.62f))) : r55.Z(new p81(p81.c(-4294967296L, 0.5f)), new p81(p81.c(-4294967296L, 0.7f))), 0.0f, 0.0f, 14)), b33Var, 0);
                z = true;
                b33Var.q(true);
                b33Var.q(false);
            } else {
                b33Var.q(false);
                z = true;
            }
            b33Var.q(z);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cy1(th6Var, ej6Var, i2, (byte) 10);
        }
    }

    public static final fj6 I0(u15 u15Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        fj6 fj6Var = (fj6) b33Var.k(bo2.a);
        byte b2 = 1;
        boolean zG = ((((i2 & 14) ^ 6) > 4 && b33Var.g(u15Var)) || (i2 & 6) == 4) | b33Var.g(fj6Var);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = fj6Var != null ? new fj6(new b03(u15Var, fj6Var), o98.b(new b03(fj6Var, u15Var, b2)), o98.b(new b03(fj6Var, u15Var, (byte) 2))) : null;
            b33Var.k0(objP);
        }
        return (fj6) objP;
    }

    public static final void J(it6 it6Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1659797914);
        int i3 = (b33Var.i(it6Var) ? 4 : 2) | i2;
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            st3.c(l68.c, t.n0, rw.Y(-1191878064, new w(it6Var.s(), it6Var, b2), b33Var), b33Var, 3126, 4);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jf2(it6Var, i2, (byte) 16);
        }
    }

    public static void J0(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(stackTrace[i3].getClassName())) {
                i2 = i3;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i2 + 1, length));
    }

    public static final void K(it6 it6Var, f13 f13Var, lf1 lf1Var, int i2) {
        it6 it6Var2;
        f13 f13Var2;
        b33 b33Var;
        byte b2;
        mr6 mr6Var;
        zq5 zq5Var;
        boolean z;
        boolean z2;
        it6Var.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1225400892);
        int i3 = (b33Var2.i(it6Var) ? 4 : 2) | i2 | (b33Var2.i(f13Var) ? 32 : 16);
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) b33Var2.k(ch.b);
            int i4 = i3 & 14;
            boolean zI = (i4 == 4 || b33Var2.i(it6Var)) | b33Var2.i(context);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            ek1 ek1Var = null;
            if (zI || objP == zh0Var) {
                objP = new vs4(it6Var, context, ek1Var, (byte) 21);
                b33Var2.k0(objP);
            }
            int i5 = 8 | i4;
            mj7.W(b33Var2, (v13) objP, it6Var);
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(null);
                b33Var2.k0(objP2);
            }
            zq5 zq5Var2 = (zq5) objP2;
            mr6 mr6Var2 = it6Var.c;
            boolean zI2 = (i4 == 4 || b33Var2.i(it6Var)) | b33Var2.i(context);
            Object objP3 = b33Var2.P();
            if (zI2 || objP3 == zh0Var) {
                mr6Var = mr6Var2;
                objP3 = new as(it6Var, zq5Var2, context, ek1Var, (byte) 27);
                b33Var2.k0(objP3);
            } else {
                mr6Var = mr6Var2;
            }
            p34 p34Var = mr6.b;
            mj7.W(b33Var2, (v13) objP3, mr6Var);
            ll5 ll5VarH = bi1.h(l68.c, -68948110730067968L, oz.z);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarH);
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
            nl8.B(b33Var2, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            int iOrdinal = ((wr6) it6Var.d.getValue()).ordinal();
            if (iOrdinal == 0) {
                it6Var2 = it6Var;
                f13Var2 = f13Var;
                zq5Var = zq5Var2;
                b33Var = b33Var2;
                z = false;
                b33Var.b0(2067856202);
                g(k75.l, b33Var, 6);
                b33Var.q(false);
            } else if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    z2 = false;
                    b33Var2.b0(2067870291);
                    H(it6Var, f13Var, b33Var2, i5 | (i3 & 112));
                    b33Var2.q(false);
                } else {
                    if (iOrdinal != 3) {
                        throw yf9.c(b33Var2, 2067855030, false);
                    }
                    b33Var2.b0(2067872380);
                    Object objP4 = b33Var2.P();
                    if (objP4 == zh0Var) {
                        objP4 = new mq4(zq5Var2, (byte) 25);
                        b33Var2.k0(objP4);
                    }
                    r(it6Var, f13Var, (h13) objP4, b33Var2, 392 | i4 | (i3 & 112));
                    z2 = false;
                    b33Var2.q(false);
                }
                it6Var2 = it6Var;
                f13Var2 = f13Var;
                zq5Var = zq5Var2;
                b33Var = b33Var2;
                z = z2;
            } else {
                b33Var2.b0(-320813974);
                int i6 = i3 & 112;
                sd0.a(false, f13Var, b33Var2, i6, 1);
                g(k75.m, b33Var2, 6);
                ll5 ll5VarO = bi1.O(il5.b, bi1.m);
                b85 b85VarC2 = de0.c(nb0Var, false);
                zq5Var = zq5Var2;
                int iHashCode2 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM2 = b33Var2.m();
                ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarO);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, b85VarC2);
                nl8.B(b33Var2, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB2);
                it6Var2 = it6Var;
                f13Var2 = f13Var;
                b33Var = b33Var2;
                e0("", f13Var2, null, b33Var, i6 | 6, 4);
                b33Var.q(true);
                z = false;
                b33Var.q(false);
            }
            am8 am8Var = (am8) zq5Var.getValue();
            if (am8Var == null) {
                b33Var.b0(-320351951);
                b33Var.q(z);
            } else {
                b33Var.b0(-320351950);
                boolean z4 = i4 == 4 || b33Var.i(it6Var2);
                Object objP5 = b33Var.P();
                if (z4 || objP5 == zh0Var) {
                    objP5 = new w(zq5Var, it6Var2, (byte) 25);
                    b33Var.k0(objP5);
                }
                yd5.k(am8Var, (x13) objP5, b33Var, 8);
                b33Var.q(false);
            }
            b2 = 1;
            b33Var.q(true);
        } else {
            it6Var2 = it6Var;
            f13Var2 = f13Var;
            b33Var = b33Var2;
            b2 = 1;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gr6(it6Var2, f13Var2, i2, b2);
        }
    }

    public static final ll5 K0(ll5 ll5Var, wq7 wq7Var, q26 q26Var, i46 i46Var, boolean z, boolean z2, tr2 tr2Var, aq5 aq5Var, hf0 hf0Var) {
        q26 q26Var2 = q26.X;
        il5 il5Var = il5.b;
        return ll5Var.c(q26Var == q26Var2 ? rr5.B(il5Var, bf3.c) : rr5.B(il5Var, bf3.b)).c(new nq7(hf0Var, tr2Var, aq5Var, q26Var, i46Var, wq7Var, z, z2, false));
    }

    public static final void L(th6 th6Var, lf1 lf1Var, int i2) {
        boolean z;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2084766476);
        byte b2 = 2;
        int i3 = i2 | (b33Var.i(th6Var) ? 4 : 2);
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new c86(th6Var.m());
                b33Var.k0(objP);
            }
            c86 c86Var = (c86) objP;
            Object objP2 = b33Var.P();
            ek1 ek1Var = null;
            if (objP2 == zh0Var) {
                objP2 = n62.N(null);
                b33Var.k0(objP2);
            }
            zq5 zq5Var = (zq5) objP2;
            int i4 = i3 & 14;
            boolean z2 = i4 == 4 || b33Var.i(th6Var);
            Object objP3 = b33Var.P();
            if (z2 || objP3 == zh0Var) {
                objP3 = new vs4(th6Var, c86Var, ek1Var, (byte) 3);
                b33Var.k0(objP3);
            }
            mj7.W(b33Var, (v13) objP3, th6Var);
            long jH = th6Var.j.h();
            if (jH < 1) {
                jH = 1;
            }
            Float f2 = (Float) zq5Var.getValue();
            float fFloatValue = f2 != null ? f2.floatValue() : v62.A(c86Var.h() / jH, 0.0f, 1.0f);
            il5 il5Var = il5.b;
            ll5 ll5VarH = l68.h(l68.f(il5Var, 1.0f), 22.0f);
            Long lValueOf = Long.valueOf(jH);
            boolean zF = (i4 == 4 || b33Var.i(th6Var)) | b33Var.f(jH);
            Object objP4 = b33Var.P();
            if (zF || objP4 == zh0Var) {
                objP4 = new t60(b2, jH, th6Var);
                b33Var.k0(objP4);
            }
            ll5 ll5VarB = xt8.b(ll5VarH, lValueOf, (PointerInputEventHandler) objP4);
            Long lValueOf2 = Long.valueOf(jH);
            boolean zF2 = (i4 == 4 || b33Var.i(th6Var)) | b33Var.f(jH);
            Object objP5 = b33Var.P();
            if (zF2 || objP5 == zh0Var) {
                objP5 = new lx4(zq5Var, th6Var, jH);
                b33Var.k0(objP5);
            }
            ll5 ll5VarB2 = xt8.b(ll5VarB, lValueOf2, (PointerInputEventHandler) objP5);
            boolean zD = b33Var.d(fFloatValue);
            Object objP6 = b33Var.P();
            if (zD || objP6 == zh0Var) {
                z = true;
                objP6 = new o82(fFloatValue, (Object) zq5Var, (byte) (1 == true ? 1 : 0));
                b33Var.k0(objP6);
            } else {
                z = true;
            }
            de0.a(y06.K(ll5VarB2, (h13) objP6), b33Var, 0);
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            el7 el7VarA = cl7.a(rw.c, t.s0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarF);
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
            nl8.B(b33Var, t.M0, ll5VarB3);
            long j2 = (long) (fFloatValue * jH);
            b89 b89Var = new b89(0L, hk8.h(12), ax2.j0, null, 0L, null, 0, 0L, null, 16777145);
            boolean z3 = z;
            z69.b(z0(j2), null, p81.c(-4294967296L, 0.7f), 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, 384, 12582912, 131066);
            d6.j(b33Var, new e84(1.0f, z3));
            long j3 = jH - j2;
            if (j3 < 0) {
                j3 = 0;
            }
            z69.b("-".concat(z0(j3)), null, p81.c(-4294967296L, 0.7f), 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, 384, 12582912, 131066);
            b33Var = b33Var;
            b33Var.q(z3);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq(th6Var, i2, (byte) 2);
        }
    }

    public static final String L0(or6 or6Var, lf1 lf1Var) {
        int i2;
        or6Var.getClass();
        switch (or6Var.ordinal()) {
            case 0:
                i2 = R.string.poster_shape_tiktok;
                break;
            case 1:
                i2 = R.string.poster_shape_youtube;
                break;
            case 2:
                i2 = R.string.poster_shape_instagram;
                break;
            case 3:
                i2 = R.string.poster_shape_square;
                break;
            case 4:
                i2 = R.string.poster_shape_portrait;
                break;
            case 5:
                i2 = R.string.poster_shape_screen;
                break;
            case 6:
                i2 = R.string.poster_shape_pinterest;
                break;
            case 7:
                i2 = R.string.poster_shape_photo;
                break;
            default:
                k91.d();
                return null;
        }
        return un9.i(i2, lf1Var);
    }

    public static final void M(String str, float f2, f13 f13Var, ll5 ll5Var, lf1 lf1Var, int i2) {
        int i3;
        f13 f13Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1376444742);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            f13Var2 = f13Var;
            i3 |= b33Var.i(f13Var2) ? 256 : 128;
        } else {
            f13Var2 = f13Var;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.g(ll5Var) ? 2048 : 1024;
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            ll5 ll5VarI0 = rr5.i0(bi1.h(rr5.B(ll5Var, hk7.a(50)), -1866148167532150784L, oz.z), 14.0f, 4.0f, 4.0f, 4.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarI0);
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
            long jC = p81.c(-4294967296L, 0.22f);
            il5 il5Var = il5.b;
            ll5 ll5VarM = l68.m(il5Var, 17.0f);
            boolean z = (i3 & 112) == 32;
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new az4(f2);
                b33Var.k0(objP);
            }
            dz6.b((f13) objP, ll5VarM, -4294967296L, 2.0f, jC, 0, 0.0f, b33Var, 28080);
            d6.j(b33Var, l68.o(il5Var, 10.0f));
            rb2 rb2Var = i89.b;
            b89 b89Var = ((dh9) b33Var.k(rb2Var)).e;
            ax2 ax2Var = ax2.l0;
            z69.b(str, null, -3671307979849728L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(b89Var, 0L, hk8.h(15), ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, i3 & 14, 0, 131066);
            z69.b(un9.i(R.string.poster_cancel, b33Var), rr5.g0(eh9.Z(rr5.B(il5Var, hk7.a(50)), false, null, null, f13Var2, 15), 10.0f, 8.0f), -3671307979849728L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(rb2Var)).e, 0L, hk8.h(15), ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, 0, 0, 131064);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ue4(str, f2, f13Var, ll5Var, i2);
        }
    }

    public static final void M0(Context context, fc5 fc5Var) {
        context.getClass();
        fc5Var.getClass();
        Intent intentPutExtra = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", "https://music.youtube.com/watch?v=" + fc5Var.a);
        intentPutExtra.getClass();
        try {
            context.startActivity(Intent.createChooser(intentPutExtra, null).addFlags(268435456));
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void N(final th6 th6Var, final fc5 fc5Var, lf1 lf1Var, final int i2) {
        int i3;
        zb7 zb7VarU;
        v13 v13Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1414443238);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var.g(th6Var) : b33Var.i(th6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(fc5Var) ? 32 : 16;
        }
        final byte b2 = 1;
        final byte b3 = 0;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            fj6 fj6Var = (fj6) b33Var.k(bo2.a);
            if (fj6Var != null && ((Boolean) fj6Var.c.getValue()).booleanValue()) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    v13Var = new v13() { // from class: sz2
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b4 = b3;
                            dj9 dj9Var = dj9.a;
                            int i4 = i2;
                            fc5 fc5Var2 = fc5Var;
                            th6 th6Var2 = th6Var;
                            lf1 lf1Var2 = (lf1) obj;
                            ((Integer) obj2).intValue();
                            switch (b4) {
                                case 0:
                                    tt3.N(th6Var2, fc5Var2, lf1Var2, o42.t0(i4 | 1));
                                    break;
                                default:
                                    tt3.N(th6Var2, fc5Var2, lf1Var2, o42.t0(i4 | 1));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            boolean zG = b33Var.g(fc5Var != null ? fc5Var.a : null);
            Object objP = b33Var.P();
            if (!zG) {
                Object obj = objP;
                if (objP == kf1.a) {
                    boolean[] zArr = {false};
                    b33Var.k0(zArr);
                    obj = zArr;
                }
                boolean[] zArr2 = (boolean[]) obj;
                if (fj6Var == null || ((Boolean) fj6Var.b.getValue()).booleanValue()) {
                    zArr2[0] = true;
                }
                if (zArr2[0]) {
                    b33Var.b0(2070295702);
                    s38.j0(th6Var, fc5Var, l68.c, b33Var, (i3 & 112) | (i3 & 14) | 392);
                } else {
                    b33Var.b0(-245296548);
                }
                b33Var.q(false);
            }
            zb7VarU.d = v13Var;
        }
        b33Var.V();
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            v13Var = new v13() { // from class: sz2
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj22) {
                    byte b4 = b2;
                    dj9 dj9Var = dj9.a;
                    int i4 = i2;
                    fc5 fc5Var2 = fc5Var;
                    th6 th6Var2 = th6Var;
                    lf1 lf1Var2 = (lf1) obj2;
                    ((Integer) obj22).intValue();
                    switch (b4) {
                        case 0:
                            tt3.N(th6Var2, fc5Var2, lf1Var2, o42.t0(i4 | 1));
                            break;
                        default:
                            tt3.N(th6Var2, fc5Var2, lf1Var2, o42.t0(i4 | 1));
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    public static void N0(String str) {
        id1 id1Var = new id1(u06.n("lateinit property ", str, " has not been initialized"));
        J0(id1Var, tt3.class.getName());
        throw id1Var;
    }

    public static final void O(final hl3 hl3Var, final String str, final long j2, final float f2, final f13 f13Var, lf1 lf1Var, final int i2) {
        hl3Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1995572165);
        int i3 = i2 | (b33Var.g(hl3Var) ? 4 : 2) | (b33Var.g(str) ? 32 : 16) | (b33Var.f(j2) ? 256 : 128) | (b33Var.i(f13Var) ? 131072 : 65536);
        if (b33Var.S(i3 & 1, (74899 & i3) != 74898)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            il5 il5Var = il5.b;
            ll5 ll5VarY = eh9.Y(rr5.B(k02.F(l68.m(il5Var, f2), aq5Var, b33Var, 48), hk7.a), aq5Var, li7.a(false, 0.0f, 0L, null, 254), false, null, null, f13Var, 28);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarY);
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
            nl8.B(b33Var, t.M0, ll5VarB);
            fi3.a(hl3Var, str, l68.m(il5Var, 22.0f), j2, b33Var, ((i3 << 3) & 7168) | (i3 & 126), 0);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(str, j2, f2, f13Var, i2) { // from class: rz2
                public final /* synthetic */ String Y;
                public final /* synthetic */ long Z;
                public final /* synthetic */ float h0;
                public final /* synthetic */ f13 i0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(27649);
                    tt3.O(this.X, this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final Bitmap.Config O0(int i2) {
        return i2 == 0 ? Bitmap.Config.ARGB_8888 : i2 == 1 ? Bitmap.Config.ALPHA_8 : i2 == 2 ? Bitmap.Config.RGB_565 : i2 == 3 ? Bitmap.Config.RGBA_F16 : i2 == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final void P(zz7 zz7Var, String str, boolean z, e84 e84Var, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        long jI;
        lb0 lb0Var;
        vs vsVar;
        long j2;
        bf3 bf3Var = oz.z;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        lb0 lb0Var2 = t.v0;
        vs vsVar2 = rw.e;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1700337057);
        int i3 = i2 | (b33Var2.e(zz7Var.ordinal()) ? 4 : 2) | (b33Var2.g(str) ? 32 : 16) | (b33Var2.h(z) ? 256 : 128) | (b33Var2.g(e84Var) ? 2048 : 1024) | (b33Var2.i(f13Var) ? 16384 : 8192);
        if (b33Var2.S(i3 & 1, (i3 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            fn1 fn1Var = fn1.a;
            p81 p81Var = (p81) fn1.b.getValue();
            if (p81Var != null) {
                long j3 = p81Var.a;
                u02 u02Var = u02.q0;
                boolean z2 = k76Var.n;
                jI = u02Var.i(z2 ? 0.3f : 0.42f, z2 ? 0.5f : 0.62f, 0.6f, j3);
            } else {
                jI = -58718486473474048L;
            }
            boolean z3 = k76Var.n;
            long j4 = jI;
            long j5 = k76Var.e;
            float fM = e32.M(zz7Var, z3, k76Var.o) * (p81Var != null ? e32.Q(p81Var.a) : 1.0f);
            fk7 fk7VarB = hk7.b(12.0f);
            ll5 ll5VarZ = eh9.Z(e84Var, false, null, null, f13Var, 15);
            ka1 ka1VarA = ia1.a(vsVar2, t.w0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarZ);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z4 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z4) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, ka1VarA);
            nl8.B(b33Var2, ne1Var3, sb6VarM);
            fo0.t(iHashCode, b33Var2, ne1Var2, b33Var2);
            nl8.B(b33Var2, ne1Var, ll5VarB);
            il5 il5Var = il5.b;
            ll5 ll5VarH = bi1.h(rr5.B(oz.X(l68.f(il5Var, 1.0f), 0.62f, false), fk7VarB), k76Var.a, bf3Var);
            float f2 = z ? 1.5f : 1.0f;
            if (z) {
                lb0Var = lb0Var2;
                vsVar = vsVar2;
                j2 = j5;
            } else {
                lb0Var = lb0Var2;
                vsVar = vsVar2;
                j2 = k76Var.d;
            }
            ll5 ll5VarJ = bi1.j(ll5VarH, f2, j2, fk7VarB);
            b85 b85VarC = de0.c(t.j0, false);
            lb0 lb0Var3 = lb0Var;
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarJ);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, b85VarC);
            nl8.B(b33Var2, ne1Var3, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var2, b33Var2);
            nl8.B(b33Var2, ne1Var, ll5VarB2);
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            float fG = e32.G(zz7Var);
            if (fG < 0.01f) {
                fG = 0.01f;
            }
            de0.a(bi1.g(l68.c(ll5VarF, fG), n69.F(r55.Z(new p81(p81.c(j4, fM)), new p81(0L)), 0.0f, 0.0f, 14)), b33Var2, 0);
            ll5 ll5VarF0 = rr5.f0(il5Var, 8.0f);
            vs vsVar3 = vsVar;
            ka1 ka1VarA2 = ia1.a(vsVar3, lb0Var3, b33Var2, 0);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarF0);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, ka1VarA2);
            nl8.B(b33Var2, ne1Var3, sb6VarM3);
            fo0.t(iHashCode3, b33Var2, ne1Var2, b33Var2);
            nl8.B(b33Var2, ne1Var, ll5VarB3);
            float f3 = 3.0f;
            ne1 ne1Var5 = ne1Var4;
            long j6 = j5;
            de0.a(bi1.h(rr5.B(l68.n(il5Var, 36.0f, 6.0f), hk7.b(3.0f)), j6, bf3Var), b33Var2, 0);
            d6.j(b33Var2, l68.h(il5Var, 8.0f));
            b33Var2.b0(-1512025305);
            int i4 = 0;
            while (i4 < 4) {
                int i5 = i4;
                ne1 ne1Var6 = ne1Var5;
                ll5 ll5VarH0 = rr5.h0(il5Var, 0.0f, f3, 1);
                float f4 = f3;
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
                int iHashCode4 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM4 = b33Var2.m();
                ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarH0);
                ff1.l.getClass();
                b33Var2.e0();
                long j7 = j6;
                if (b33Var2.T) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var6, el7VarA);
                nl8.B(b33Var2, ne1Var3, sb6VarM4);
                fo0.t(iHashCode4, b33Var2, ne1Var2, b33Var2);
                nl8.B(b33Var2, ne1Var, ll5VarB4);
                de0.a(bi1.h(rr5.B(l68.m(il5Var, 12.0f), hk7.b(f4)), k76Var.c, bf3Var), b33Var2, 0);
                d6.j(b33Var2, l68.o(il5Var, 5.0f));
                ka1 ka1VarA3 = ia1.a(vsVar3, lb0Var3, b33Var2, 0);
                int iHashCode5 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM5 = b33Var2.m();
                ll5 ll5VarB5 = bi1.B(b33Var2, il5Var);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var6, ka1VarA3);
                nl8.B(b33Var2, ne1Var3, sb6VarM5);
                fo0.t(iHashCode5, b33Var2, ne1Var2, b33Var2);
                nl8.B(b33Var2, ne1Var, ll5VarB5);
                de0.a(bi1.h(rr5.B(l68.n(il5Var, 30.0f, 4.0f), hk7.b(2.0f)), p81.c(j7, 0.7f), bf3Var), b33Var2, 0);
                d6.j(b33Var2, l68.h(il5Var, 2.0f));
                de0.a(bi1.h(rr5.B(l68.n(il5Var, 20.0f, f4), hk7.b(2.0f)), p81.c(k76Var.f, 0.5f), bf3Var), b33Var2, 0);
                b33Var2.q(true);
                b33Var2.q(true);
                i4 = i5 + 1;
                ne1Var = ne1Var;
                ne1Var2 = ne1Var2;
                f3 = 3.0f;
                ne1Var5 = ne1Var6;
                j6 = j7;
            }
            u06.w(b33Var2, false, true, true);
            d6.j(b33Var2, l68.h(il5Var, 6.0f));
            z69.b(str, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(i89.b)).l, 0L, 0L, z ? ax2.l0 : ax2.j0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var2, (i3 >> 3) & 14, 0, 131066);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new b60((Object) zz7Var, (Object) str, z, (Object) e84Var, f13Var, i2, (byte) 12);
        }
    }

    public static final sb6 P0(zz6[] zz6VarArr, sb6 sb6Var, sb6 sb6Var2) {
        rb6 rb6VarA = sb6.h0.a();
        for (zz6 zz6Var : zz6VarArr) {
            xz6 xz6Var = zz6Var.a;
            if (zz6Var.g || !sb6Var.containsKey(xz6Var)) {
                rb6VarA.put(xz6Var, xz6Var.d(zz6Var, (jo9) sb6Var2.get(xz6Var)));
            }
        }
        return rb6VarA.a();
    }

    public static final void Q(it6 it6Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1522217254);
        int i3 = i2 | (b33Var2.i(it6Var) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            or6 or6Var = it6Var.s().a;
            ll5 ll5VarH = l68.h(rr5.i0(l68.f(il5.b, 1.0f), 14.0f, 4.0f, 14.0f, 6.0f), 42.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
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
            nl8.B(b33Var2, t.O0, el7VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            dg2 dg2Var = or6.k0;
            int i4 = i3 & 14;
            boolean z = i4 == 4 || b33Var2.i(it6Var);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = new uq6(it6Var, (byte) 9);
                b33Var2.k0(objP);
            }
            h13 h13Var = (h13) objP;
            oq6 oq6Var = new oq6((byte) 3);
            Object objP2 = b33Var2.P();
            byte b2 = 10;
            if (objP2 == zh0Var) {
                objP2 = new vq6(b2);
                b33Var2.k0(objP2);
            }
            h13 h13Var2 = (h13) objP2;
            b33Var = b33Var2;
            cv3.a(dg2Var, or6Var, h13Var, oq6Var, null, h13Var2, true, false, null, b33Var, 1769472, 400);
            d6.j(b33Var, new e84(1.0f, true));
            String strI = un9.i(R.string.poster_shuffle_design, b33Var);
            hl3 hl3Var = vp6.a;
            hl3 hl3VarF = wl1.f(tq1.k, "shuffle");
            boolean z2 = i4 == 4 || b33Var.i(it6Var);
            Object objP3 = b33Var.P();
            if (z2 || objP3 == zh0Var) {
                objP3 = new iq6(it6Var, (byte) 10);
                b33Var.k0(objP3);
            }
            f72.n(strI, hl3VarF, false, false, null, (f13) objP3, b33Var, 0, 28);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jf2(it6Var, i2, (byte) 17);
        }
    }

    public static final void R(ej6 ej6Var, th6 th6Var, boolean z, boolean z2, boolean z3, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-582628865);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ej6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b3 = 16;
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var.g(th6Var) : b33Var.i(th6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.h(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.h(z3) ? 16384 : 8192;
        }
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z4 = ((Number) ej6Var.b.f.getValue()).floatValue() >= 0.5f && !z3;
            boolean z5 = (i3 & 14) == 4;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z5 || objP == zh0Var) {
                objP = new kh1(ej6Var, (ek1) null, b3);
                b33Var.k0(objP);
            }
            y12.n(z4, (v13) objP, b33Var, 0);
            View view = (View) b33Var.k(ch.f);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = o98.b(new gq(ej6Var, b2));
                b33Var.k0(objP2);
            }
            pj8 pj8Var = (pj8) objP2;
            boolean z6 = z && ((Boolean) pj8Var.getValue()).booleanValue() && th6Var.e();
            Boolean boolValueOf = Boolean.valueOf(z6);
            boolean zI = b33Var.i(view) | b33Var.h(z6);
            Object objP3 = b33Var.P();
            if (zI || objP3 == zh0Var) {
                objP3 = new tz2(view, z6);
                b33Var.k0(objP3);
            }
            mj7.R(boolValueOf, (h13) objP3, b33Var);
            Context context = (Context) b33Var.k(ch.b);
            boolean zG = b33Var.g(context);
            Object objP4 = b33Var.P();
            if (zG || objP4 == zh0Var) {
                objP4 = eh9.f0(context);
                b33Var.k0(objP4);
            }
            Activity activity = (Activity) objP4;
            boolean z7 = z2 && ((Boolean) pj8Var.getValue()).booleanValue() && !(((Configuration) b33Var.k(ch.a)).orientation == 2);
            Boolean boolValueOf2 = Boolean.valueOf(z7);
            boolean zI2 = b33Var.i(activity) | b33Var.h(z7) | b33Var.i(view);
            Object objP5 = b33Var.P();
            if (zI2 || objP5 == zh0Var) {
                objP5 = new yo1((Object) activity, z7, (Object) view, (byte) 3);
                b33Var.k0(objP5);
            }
            mj7.R(boolValueOf2, (h13) objP5, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new uz2(ej6Var, th6Var, z, z2, z3, i2);
        }
    }

    public static final void S(wc5 wc5Var, boolean z, boolean z2, ai6 ai6Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-296039292);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.i(wc5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.h(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.g(ai6Var) ? 2048 : 1024;
        }
        if (!b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            b33Var.V();
        } else if (z) {
            b33Var.b0(-1738545194);
            fi3.b(o42.i0(R.drawable.ic_notification, b33Var), null, l68.m(il5.b, 32.0f), ai6Var.b, b33Var, 440);
            b33Var.q(false);
        } else {
            b33Var.b0(-1738419241);
            k02.a(wc5Var != null ? wc5Var.n : null, l68.c, z2 ? kj1.a : kj1.b, b33Var, 432);
            b33Var.q(false);
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kr2(wc5Var, z, z2, ai6Var, i2, (byte) 1);
        }
    }

    public static final void T(th6 th6Var, u15 u15Var, boolean z, f13 f13Var, lf1 lf1Var, int i2) {
        int i3;
        boolean z2;
        zh0 zh0Var = kf1.a;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1828652138);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var.g(th6Var) : b33Var.i(th6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(u15Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.i(f13Var) ? 2048 : 1024;
        }
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            e86 e86Var = w05.a;
            vm vmVarA = wm.a(((Boolean) w05.d.getValue()).booleanValue() ? 0.0f : 20.0f, rw.h0(220, 0, null, 6), "gap", b33Var, 432, 8);
            int i4 = i3 & 112;
            boolean z3 = i4 == 32;
            Object objP = b33Var.P();
            if (z3 || objP == zh0Var) {
                objP = o98.b(new nz2(u15Var, (byte) 7));
                b33Var.k0(objP);
            }
            pj8 pj8Var = (pj8) objP;
            boolean zG = (i4 == 32) | b33Var.g(pj8Var);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                objP2 = new hk(u15Var, pj8Var, b2);
                b33Var.k0(objP2);
            }
            b85 b85Var = (b85) objP2;
            il5 il5Var = il5.b;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, il5Var);
            ff1.l.getClass();
            do3 do3Var = p74.W0;
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85Var);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            boolean z4 = i4 == 32;
            Object objP3 = b33Var.P();
            if (z4 || objP3 == zh0Var) {
                objP3 = new oz2(u15Var, (byte) 9);
                b33Var.k0(objP3);
            }
            ll5 ll5VarC = yd5.C(il5Var, (h13) objP3);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            if (z) {
                b33Var.b0(1388788490);
                ce1 ce1Var = i52.f;
                if (ce1Var == null) {
                    b33Var.b0(102770231);
                } else {
                    b33Var.b0(1388788490);
                    ce1Var.m(th6Var, f13Var, rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2), b33Var, Integer.valueOf((i3 & 14) | 392 | ((i3 >> 6) & 112)));
                }
                z2 = false;
                b33Var.q(false);
            } else {
                z2 = false;
                b33Var.b0(102848073);
            }
            b33Var.q(z2);
            b33Var.q(true);
            u06.x(il5Var, ((d72) vmVarA.getValue()).X, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q11((byte) 3, i2, f13Var, (Object) th6Var, (Object) u15Var, z);
        }
    }

    public static final void U(it6 it6Var, Set set, h13 h13Var, ll5 ll5Var, lf1 lf1Var, int i2) {
        it6Var.getClass();
        set.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1023356242);
        int i3 = i2 | (b33Var.i(it6Var) ? 4 : 2) | (b33Var.g(set) ? 32 : 16) | (b33Var.i(h13Var) ? 256 : 128) | (b33Var.g(ll5Var) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            z46 z46VarJ = rr5.j(0.0f, 0.0f, 0.0f, 8.0f, 7);
            boolean z = ((i3 & 14) == 4 || b33Var.i(it6Var)) | ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new ox3((Object) it6Var, (Object) set, h13Var, (byte) 19);
                b33Var.k0(objP);
            }
            e32.b(ll5Var, null, z46VarJ, false, null, null, null, false, null, (h13) objP, b33Var, ((i3 >> 9) & 14) | 384, 506);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq6(it6Var, set, h13Var, ll5Var, i2);
        }
    }

    public static final ce1 V(wp7 wp7Var, lf1 lf1Var) {
        aj0 aj0Var = wp7Var.a.e;
        return rw.Y(-986807533, new z6((Object) aj0Var, (Object) aj0Var.v1(ce4.i, lf1Var, 0), (Object) aj0Var.v1(ce4.h, lf1Var, 0), (byte) 5), lf1Var);
    }

    public static final void W(f13 f13Var, ll5 ll5Var, lf1 lf1Var, int i2) {
        String strH;
        String strH2;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1020103687);
        int i3 = (b33Var.i(f13Var) ? 4 : 2) | i2 | (b33Var.g(ll5Var) ? 32 : 16);
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            ig8 ig8Var = k.e;
            if (ig8Var == null) {
                qi0.p("Spotify not started");
                return;
            }
            y67 y67Var = ig8Var.a.e;
            zq5 zq5VarM = m52.m(y67Var, y67Var.getValue(), b33Var, 0, 0);
            zq5 zq5VarN = m52.n(ig8Var.u, b33Var);
            String strI = un9.i(R.string.spotify_title, b33Var);
            if (((Boolean) zq5VarM.getValue()).booleanValue()) {
                b33Var.b0(-1279186107);
                th8 th8Var = (th8) zq5VarN.getValue();
                String strJ = null;
                String str = th8Var != null ? th8Var.a : null;
                if (str == null) {
                    b33Var.b0(-1279173119);
                } else {
                    b33Var.b0(-1279173118);
                    strJ = un9.j(R.string.account_connected_as, new Object[]{str}, b33Var);
                }
                b33Var.q(false);
                if (strJ == null) {
                    strH = um2.h(b33Var, 1067116945, R.string.spotify_connected, b33Var, false);
                } else {
                    b33Var.b0(1067114589);
                    b33Var.q(false);
                    strH = strJ;
                }
                b33Var.q(false);
                strH2 = strH;
            } else {
                strH2 = um2.h(b33Var, 1067112562, R.string.spotify_tile_pitch, b33Var, false);
            }
            dt1.c(-63691049284927488L, strI, strH2, un9.i(((Boolean) zq5VarM.getValue()).booleanValue() ? R.string.polish_manage : R.string.polish_connect, b33Var), !((Boolean) zq5VarM.getValue()).booleanValue(), ((Boolean) zq5VarM.getValue()).booleanValue(), ll5Var, 0L, rw.Y(-1846555057, new kl6((Object) zq5VarM, (Object) zq5VarN, (byte) 28), b33Var), f13Var, b33Var, ((i3 << 15) & 3670016) | 100663302 | ((i3 << 27) & 1879048192));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new pg8(f13Var, ll5Var, i2, b2);
        }
    }

    public static final void X(f13 f13Var, ll5 ll5Var, lf1 lf1Var, int i2) {
        f13 f13Var2;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-363373626);
        int i3 = (b33Var.i(f13Var) ? 4 : 2) | i2;
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            ll5Var = il5.b;
            ig8 ig8Var = k.e;
            if (ig8Var == null) {
                qi0.p("Spotify not started");
                return;
            }
            y67 y67Var = ig8Var.a.e;
            byte b3 = 12;
            if (!((Boolean) m52.m(y67Var, y67Var.getValue(), b33Var, 0, 0).getValue()).booleanValue()) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new x(f13Var, i2, b3);
                    return;
                }
                return;
            }
            f13Var2 = f13Var;
            o42.f(((i3 << 12) & 57344) | 3456, 0, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u), b33Var, f13Var2, ah1.a, un9.i(R.string.spotify_title, b33Var), true);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            zb7VarU2.d = new pg8(f13Var2, ll5Var, i2, b2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x034e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Y(wp7 wp7Var, x46 x46Var, lf1 lf1Var, int i2) {
        il5 il5Var;
        k76 k76Var;
        zq5 zq5Var;
        int i3;
        rb2 rb2Var;
        Object obj;
        zq5 zq5Var2;
        float f2;
        b33 b33Var;
        do3 do3Var;
        wp7 wp7Var2;
        boolean z;
        Object objP;
        bf3 bf3Var = oz.z;
        nb0 nb0Var = t.n0;
        lb0 lb0Var = t.v0;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1880145413);
        int i4 = i2 | (b33Var2.i(wp7Var) ? 4 : 2) | (b33Var2.g(x46Var) ? 32 : 16);
        if (b33Var2.S(i4 & 1, (i4 & 19) != 18)) {
            ig8 ig8Var = k.e;
            if (ig8Var == null) {
                qi0.p("Spotify not started");
                return;
            }
            y67 y67Var = ig8Var.a.e;
            zq5 zq5VarM = m52.m(y67Var, y67Var.getValue(), b33Var2, 0, 0);
            zq5 zq5VarN = m52.n(ig8Var.u, b33Var2);
            Object objP2 = b33Var2.P();
            Object obj2 = kf1.a;
            if (objP2 == obj2) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP2);
            }
            zq5 zq5Var3 = (zq5) objP2;
            Boolean bool = (Boolean) zq5VarM.getValue();
            bool.getClass();
            boolean zG = b33Var2.g(zq5VarM) | b33Var2.i(ig8Var);
            Object objP3 = b33Var2.P();
            ek1 ek1Var = null;
            if (zG || objP3 == obj2) {
                objP3 = new qd6(ig8Var, zq5VarM, ek1Var, (byte) 27);
                b33Var2.k0(objP3);
            }
            mj7.W(b33Var2, (v13) objP3, bool);
            k76 k76Var2 = (k76) b33Var2.k(i89.a);
            rb2 rb2Var2 = i89.b;
            b89 b89VarA = b89.a(((dh9) b33Var2.k(rb2Var2)).b, 0L, hk8.h(20), ax2.k0, null, null, null, 0L, null, 0, hk8.h(26), null, 0, 16646137);
            il5 il5Var2 = il5.b;
            ll5 ll5VarG0 = rr5.g0(rr5.e0(st3.N(l68.c, st3.E(b33Var2), false, 14), x46Var), 20.0f, 12.0f);
            lb0 lb0Var2 = t.w0;
            vs vsVar = rw.e;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var2, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarG0);
            ff1.l.getClass();
            do3 do3Var2 = p74.W0;
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var2);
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
            d6.j(b33Var2, l68.h(il5Var2, 12.0f));
            hl3 hl3Var = ah1.a;
            di7 di7Var = l91.u;
            fi3.a(hl3Var, null, l68.m(il5Var2, 72.0f), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), b33Var2, 3504, 0);
            d6.j(b33Var2, l68.h(il5Var2, 16.0f));
            if (((Boolean) zq5VarM.getValue()).booleanValue()) {
                il5Var = il5Var2;
                b33Var2.b0(-532320040);
                z69.b(un9.i(R.string.spotify_title, b33Var2), null, k76Var2.e, 0L, null, 0L, k39.a(), 0L, 0, false, 0, 0, b89VarA, b33Var2, 0, 0, 130042);
                ll5 ll5VarF0 = rr5.f0(bi1.g(bi1.h(rr5.B(wl1.h(il5Var, 18.0f, b33Var2, il5Var, 1.0f), hk7.b(16.0f)), k76Var2.b, bf3Var), n69.q(r55.Z(new p81(p81.c(-63691049284927488L, k76Var2.n ? 0.12f : 0.08f)), new p81(0L)), 0.0f, 14)), 16.0f);
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
                int iHashCode2 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM2 = b33Var2.m();
                ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarF0);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var2);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, el7VarA);
                nl8.B(b33Var2, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB2);
                ll5 ll5VarM = l68.m(il5Var, 52.0f);
                nb0 nb0Var2 = t.j0;
                b85 b85VarC = de0.c(nb0Var2, false);
                int iHashCode3 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM3 = b33Var2.m();
                ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarM);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var2);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, b85VarC);
                nl8.B(b33Var2, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB3);
                pe0 pe0Var = pe0.a;
                th8 th8Var = (th8) zq5VarN.getValue();
                c(th8Var != null ? th8Var.c : null, b33Var2, 48);
                ll5 ll5VarM2 = l68.m(pe0Var.a(il5Var, t.r0), 20.0f);
                fk7 fk7Var = hk7.a;
                ll5 ll5VarF02 = rr5.f0(bi1.h(rr5.B(ll5VarM2, fk7Var), k76Var2.b, bf3Var), 2.0f);
                b85 b85VarC2 = de0.c(nb0Var2, false);
                int iHashCode4 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM4 = b33Var2.m();
                ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarF02);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var2);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, b85VarC2);
                nl8.B(b33Var2, ne1Var2, sb6VarM4);
                fo0.t(iHashCode4, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB4);
                fi3.a(hl3Var, null, l68.m(il5Var, 16.0f), k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var), b33Var2, 3504, 0);
                b33Var2.q(true);
                b33Var2.q(true);
                d6.j(b33Var2, l68.o(il5Var, 14.0f));
                e84 e84Var = new e84(1.0f, true);
                ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var2, 0);
                int iHashCode5 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM5 = b33Var2.m();
                ll5 ll5VarB5 = bi1.B(b33Var2, e84Var);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var2);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, ka1VarA2);
                nl8.B(b33Var2, ne1Var2, sb6VarM5);
                fo0.t(iHashCode5, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB5);
                th8 th8Var2 = (th8) zq5VarN.getValue();
                String strH = th8Var2 != null ? th8Var2.a : null;
                if (strH == null) {
                    strH = um2.h(b33Var2, 508610015, R.string.spotify_title, b33Var2, false);
                } else {
                    b33Var2.b0(508609488);
                    b33Var2.q(false);
                }
                z69.b(strH, null, k76Var2.e, 0L, null, 0L, null, 0L, 2, false, 2, 0, am7.q(b33Var2), b33Var2, 0, 24960, 110586);
                z69.b(un9.i(R.string.spotify_connected, b33Var2), null, k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, am7.p(b33Var2), b33Var2, 0, 0, 131066);
                b33Var2.q(true);
                ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var, 24.0f), fk7Var), -63691049284927488L, bf3Var);
                b85 b85VarC3 = de0.c(nb0Var, false);
                int iHashCode6 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM6 = b33Var2.m();
                ll5 ll5VarB6 = bi1.B(b33Var2, ll5VarH);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var2);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, b85VarC3);
                nl8.B(b33Var2, ne1Var2, sb6VarM6);
                fo0.t(iHashCode6, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB6);
                e86 e86Var = di3.a;
                k76Var = k76Var2;
                fi3.a(wl1.f(null, "check"), null, l68.m(il5Var, 16.0f), -4294967296L, b33Var2, 3504, 0);
                b33Var2.q(true);
                b33Var2.q(true);
                d6.j(b33Var2, l68.h(il5Var, 22.0f));
                ll5 ll5VarH2 = bi1.h(rr5.B(l68.h(l68.f(il5Var, 1.0f), 52.0f), hk7.b(12.0f)), p81.c(-7486179536535552L, 0.12f), bf3Var);
                Object objP4 = b33Var2.P();
                if (objP4 == obj2) {
                    zq5Var = zq5Var3;
                    objP4 = new y68(zq5Var, (byte) 14);
                    b33Var2.k0(objP4);
                } else {
                    zq5Var = zq5Var3;
                }
                ll5 ll5VarZ = eh9.Z(ll5VarH2, false, null, null, (f13) objP4, 15);
                b85 b85VarC4 = de0.c(nb0Var, false);
                int iHashCode7 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM7 = b33Var2.m();
                ll5 ll5VarB7 = bi1.B(b33Var2, ll5VarZ);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var2);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, b85VarC4);
                nl8.B(b33Var2, ne1Var2, sb6VarM7);
                fo0.t(iHashCode7, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB7);
                i3 = R.string.spotify_disconnect;
                rb2Var = rb2Var2;
                obj = obj2;
                zq5Var2 = zq5Var;
                f2 = 24.0f;
                z69.b(un9.i(R.string.spotify_disconnect, b33Var2), null, -7486179536535552L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).k, b33Var2, 384, 0, 131066);
                b33Var = b33Var2;
                b33Var.q(true);
                b33Var.q(false);
            } else {
                b33Var2.b0(-533511432);
                il5Var = il5Var2;
                z69.b(un9.i(R.string.spotify_connect_title, b33Var2), null, k76Var2.e, 0L, null, 0L, k39.a(), 0L, 0, false, 0, 0, b89VarA, b33Var2, 0, 0, 130042);
                z69.b(wl1.k(6.0f, R.string.spotify_connect_subtitle, b33Var2, b33Var2, il5Var), null, k76Var2.f, 0L, null, 0L, k39.a(), 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(rb2Var2)).d, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var2, 0, 0, 130042);
                ll5 ll5VarH3 = bi1.h(rr5.B(wl1.h(il5Var, 22.0f, b33Var2, il5Var, 1.0f), hk7.b(16.0f)), k76Var2.b, bf3Var);
                ka1 ka1VarA3 = ia1.a(vsVar, lb0Var, b33Var2, 0);
                int iHashCode8 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM8 = b33Var2.m();
                ll5 ll5VarB8 = bi1.B(b33Var2, ll5VarH3);
                b33Var2.e0();
                if (b33Var2.T) {
                    do3Var = do3Var2;
                    b33Var2.l(do3Var);
                } else {
                    do3Var = do3Var2;
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, ka1VarA3);
                nl8.B(b33Var2, ne1Var2, sb6VarM8);
                fo0.t(iHashCode8, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB8);
                hl3 hl3Var2 = tq1.b;
                e86 e86Var2 = di3.a;
                byte b2 = 0;
                d(di3.a("library", new qy(hl3Var2, b2)), R.string.spotify_benefit_library, b33Var2, 0);
                d(di3.a("play", new qy(tq1.g, b2)), R.string.spotify_benefit_youtube, b33Var2, 0);
                d(di3.a("gradient", new qy(null, b2)), R.string.spotify_benefit_canvas, b33Var2, 0);
                wl1.v(b33Var2, true, il5Var, 22.0f, b33Var2);
                ll5 ll5VarH4 = bi1.h(rr5.B(l68.h(l68.f(il5Var, 1.0f), 52.0f), hk7.b(12.0f)), k76Var2.h, bf3Var);
                if ((i4 & 14) != 4) {
                    wp7Var2 = wp7Var;
                    if (!b33Var2.i(wp7Var2)) {
                        z = false;
                    }
                    objP = b33Var2.P();
                    obj = obj2;
                    if (!z || objP == obj) {
                        objP = new i8(wp7Var2, (byte) 18);
                        b33Var2.k0(objP);
                    }
                    ll5 ll5VarZ2 = eh9.Z(ll5VarH4, false, null, null, (f13) objP, 15);
                    b85 b85VarC5 = de0.c(nb0Var, false);
                    int iHashCode9 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM9 = b33Var2.m();
                    ll5 ll5VarB9 = bi1.B(b33Var2, ll5VarZ2);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.n0();
                    } else {
                        b33Var2.l(do3Var);
                    }
                    nl8.B(b33Var2, ne1Var, b85VarC5);
                    nl8.B(b33Var2, ne1Var2, sb6VarM9);
                    fo0.t(iHashCode9, b33Var2, ne1Var3, b33Var2);
                    nl8.B(b33Var2, ne1Var4, ll5VarB9);
                    rb2Var = rb2Var2;
                    z69.b(un9.i(R.string.spotify_connect_title, b33Var2), null, k76Var2.j, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).k, b33Var2, 0, 0, 131066);
                    b33Var = b33Var2;
                    b33Var.q(true);
                    b33Var.q(false);
                    k76Var = k76Var2;
                    zq5Var2 = zq5Var3;
                    i3 = R.string.spotify_disconnect;
                    f2 = 24.0f;
                } else {
                    wp7Var2 = wp7Var;
                }
                z = true;
                objP = b33Var2.P();
                obj = obj2;
                if (!z) {
                    objP = new i8(wp7Var2, (byte) 18);
                    b33Var2.k0(objP);
                    ll5 ll5VarZ22 = eh9.Z(ll5VarH4, false, null, null, (f13) objP, 15);
                    b85 b85VarC52 = de0.c(nb0Var, false);
                    int iHashCode92 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM92 = b33Var2.m();
                    ll5 ll5VarB92 = bi1.B(b33Var2, ll5VarZ22);
                    b33Var2.e0();
                    if (b33Var2.T) {
                    }
                    nl8.B(b33Var2, ne1Var, b85VarC52);
                    nl8.B(b33Var2, ne1Var2, sb6VarM92);
                    fo0.t(iHashCode92, b33Var2, ne1Var3, b33Var2);
                    nl8.B(b33Var2, ne1Var4, ll5VarB92);
                    rb2Var = rb2Var2;
                    z69.b(un9.i(R.string.spotify_connect_title, b33Var2), null, k76Var2.j, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).k, b33Var2, 0, 0, 131066);
                    b33Var = b33Var2;
                    b33Var.q(true);
                    b33Var.q(false);
                    k76Var = k76Var2;
                    zq5Var2 = zq5Var3;
                    i3 = R.string.spotify_disconnect;
                    f2 = 24.0f;
                }
            }
            b33 b33Var3 = b33Var;
            z69.b(wl1.k(16.0f, R.string.spotify_privacy, b33Var, b33Var, il5Var), null, k76Var.f, 0L, null, 0L, k39.a(), 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(rb2Var)).e, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var3, 0, 0, 130042);
            b33Var2 = b33Var3;
            d6.j(b33Var2, l68.h(il5Var, f2));
            b33Var2.q(true);
            if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                b33Var2.b0(747953193);
                String strI = un9.i(R.string.spotify_disconnect_title, b33Var2);
                String strI2 = un9.i(R.string.spotify_disconnect_text, b33Var2);
                String strI3 = un9.i(R.string.spotify_cancel, b33Var2);
                Object objP5 = b33Var2.P();
                if (objP5 == obj) {
                    objP5 = new su7((byte) 29);
                    b33Var2.k0(objP5);
                }
                d22 d22Var = new d22(strI3, false, false, (f13) objP5, 126);
                String strI4 = un9.i(i3, b33Var2);
                boolean zI = b33Var2.i(ig8Var);
                Object objP6 = b33Var2.P();
                if (zI || objP6 == obj) {
                    objP6 = new qg8((Object) ig8Var, (byte) 0);
                    b33Var2.k0(objP6);
                }
                List listZ = r55.Z(d22Var, new d22(strI4, true, false, (f13) objP6, 120));
                Object objP7 = b33Var2.P();
                if (objP7 == obj) {
                    objP7 = new y68(zq5Var2, (byte) 15);
                    b33Var2.k0(objP7);
                }
                s22.a(strI, strI2, listZ, (f13) objP7, null, false, null, b33Var2, 3072, 112);
                b33Var2 = b33Var2;
                b33Var2.q(false);
            } else {
                b33Var2.b0(748464445);
                b33Var2.q(false);
            }
        } else {
            b33Var2.V();
        }
        zb7 zb7VarU = b33Var2.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(wp7Var, x46Var, i2);
        }
    }

    public static final void Z(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-316539283);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            n72.e(0, b33Var);
            ll5 ll5VarH = bi1.h(l68.c, ((k76) b33Var.k(i89.a)).a, oz.z);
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
            n62.i(un9.i(R.string.spotify_title, b33Var), wp7Var.f, null, null, null, b33Var, 0, 28);
            Y(wp7Var, wp7Var.h, b33Var, (i3 & 14) | 8);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wv4(wp7Var, i2, (byte) 19);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0252  */
    /* JADX WARN: Type inference failed for: r7v20, types: [ll5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final fc5 fc5Var, final ai6 ai6Var, final boolean z, final h13 h13Var, lf1 lf1Var, final int i2) {
        int i3;
        zb7 zb7VarU;
        v13 v13Var;
        wc5 wc5Var;
        Context context;
        boolean z2;
        il5 il5Var;
        wc5 wc5Var2;
        String str;
        z83 z83Var;
        boolean z3;
        String string;
        b89 b89VarA;
        Object objP;
        Object obj;
        boolean zI;
        Object objP2;
        boolean z4;
        Object objP3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1802800444);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.i(fc5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(ai6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.i(h13Var) ? 2048 : 1024;
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            Context context2 = (Context) b33Var.k(ch.b);
            z83 z83Var2 = (z83) b33Var.k(jg1.m);
            if (fc5Var == null || (wc5Var = fc5Var.d) == null) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b2 = 0;
                    v13Var = new v13() { // from class: q03
                        @Override // defpackage.v13
                        public final Object l(Object obj2, Object obj3) {
                            byte b3 = b2;
                            dj9 dj9Var = dj9.a;
                            int i4 = i2;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iT0 = o42.t0(i4 | 1);
                                    tt3.a(fc5Var, ai6Var, z, h13Var, (lf1) obj2, iT0);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iT02 = o42.t0(i4 | 1);
                                    tt3.a(fc5Var, ai6Var, z, h13Var, (lf1) obj2, iT02);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            Bundle bundle = wc5Var.J;
            String string2 = bundle != null ? bundle.getString("artist_id") : null;
            fj6 fj6Var = (fj6) b33Var.k(bo2.a);
            boolean z5 = fj6Var != null && ((Boolean) fj6Var.c.getValue()).booleanValue();
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            il5 il5Var2 = il5.b;
            ll5 ll5VarB = bi1.B(b33Var, il5Var2);
            ff1.l.getClass();
            b33Var.e0();
            boolean z6 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z6) {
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
            nl8.B(b33Var, ne1Var4, ll5VarB);
            if (bundle == null) {
                context = context2;
                z2 = true;
                il5Var = il5Var2;
                wc5Var2 = wc5Var;
                str = string2;
                z83Var = z83Var2;
                z3 = false;
            } else if (bundle.getBoolean("explicit")) {
                b33Var.b0(-138065174);
                ll5 ll5VarJ0 = rr5.j0(l68.m(il5Var2, 18.0f), 0.0f, 0.0f, 2.0f, 0.0f, 11);
                b85 b85VarC = de0.c(t.n0, false);
                il5Var = il5Var2;
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarJ0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, b85VarC);
                nl8.B(b33Var, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB2);
                e86 e86Var = di3.a;
                str = string2;
                z83Var = z83Var2;
                context = context2;
                wc5Var2 = wc5Var;
                z3 = false;
                fi3.a(wl1.g("explicit", "explicit"), null, l68.m(il5Var, 16.0f), ai6Var.b, b33Var, 432, 0);
                z2 = true;
                b33Var.q(true);
                b33Var.q(false);
                CharSequence charSequence = wc5Var2.b;
                string = charSequence != null ? charSequence.toString() : null;
                if (string == null) {
                    string = "";
                }
                if (z) {
                    b33Var.b0(-697178684);
                    b89VarA = ((dh9) b33Var.k(i89.b)).c;
                } else {
                    b33Var.b0(-697180252);
                    b89VarA = b89.a(((dh9) b33Var.k(i89.b)).c, 0L, 0L, ax2.j0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
                }
                b33Var.q(z3);
                b89 b89Var = b89VarA;
                long jC = !z ? p81.c(ai6Var.d, 0.8f) : ai6Var.b;
                il5 il5VarJ = !z5 ? il5Var : st3.j(22);
                objP = b33Var.P();
                obj = kf1.a;
                if (objP == obj) {
                    objP = fo0.h(b33Var);
                }
                aq5 aq5Var = (aq5) objP;
                zI = b33Var.i(z83Var) | b33Var.i(context) | b33Var.i(wc5Var2);
                objP2 = b33Var.P();
                if (!zI || objP2 == obj) {
                    objP2 = new eb((Object) z83Var, context, (Object) wc5Var2, (byte) 19);
                    b33Var.k0(objP2);
                }
                f13 f13Var = (f13) objP2;
                boolean zG = b33Var.g(str);
                if ((i3 & 7168) == 2048) {
                    z3 = z2;
                }
                z4 = zG | z3;
                objP3 = b33Var.P();
                if (!z4 || objP3 == obj) {
                    objP3 = new r03(str, h13Var);
                    b33Var.k0(objP3);
                }
                z69.b(string, eh9.a0(il5VarJ, aq5Var, null, false, null, null, f13Var, (f13) objP3, 444), jC, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var, 0, 24960, 110584);
                b33Var = b33Var;
                b33Var.q(z2);
            } else {
                context = context2;
                z2 = true;
                il5Var = il5Var2;
                wc5Var2 = wc5Var;
                str = string2;
                z3 = false;
                z83Var = z83Var2;
            }
            b33Var.b0(-137857598);
            b33Var.q(z3);
            CharSequence charSequence2 = wc5Var2.b;
            if (charSequence2 != null) {
            }
            if (string == null) {
            }
            if (z) {
            }
            b33Var.q(z3);
            b89 b89Var2 = b89VarA;
            long jC2 = !z ? p81.c(ai6Var.d, 0.8f) : ai6Var.b;
            if (!z5) {
            }
            objP = b33Var.P();
            obj = kf1.a;
            if (objP == obj) {
            }
            aq5 aq5Var2 = (aq5) objP;
            zI = b33Var.i(z83Var) | b33Var.i(context) | b33Var.i(wc5Var2);
            objP2 = b33Var.P();
            if (!zI) {
                objP2 = new eb((Object) z83Var, context, (Object) wc5Var2, (byte) 19);
                b33Var.k0(objP2);
                f13 f13Var2 = (f13) objP2;
                boolean zG2 = b33Var.g(str);
                if ((i3 & 7168) == 2048) {
                }
                z4 = zG2 | z3;
                objP3 = b33Var.P();
                if (!z4) {
                    objP3 = new r03(str, h13Var);
                    b33Var.k0(objP3);
                    z69.b(string, eh9.a0(il5VarJ, aq5Var2, null, false, null, null, f13Var2, (f13) objP3, 444), jC2, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var2, b33Var, 0, 24960, 110584);
                    b33Var = b33Var;
                    b33Var.q(z2);
                }
            }
            zb7VarU.d = v13Var;
        }
        b33Var.V();
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b3 = 1;
            v13Var = new v13() { // from class: q03
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    byte b32 = b3;
                    dj9 dj9Var = dj9.a;
                    int i4 = i2;
                    switch (b32) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iT0 = o42.t0(i4 | 1);
                            tt3.a(fc5Var, ai6Var, z, h13Var, (lf1) obj2, iT0);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iT02 = o42.t0(i4 | 1);
                            tt3.a(fc5Var, ai6Var, z, h13Var, (lf1) obj2, iT02);
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    public static final void a0(String str, float f2, lf1 lf1Var, int i2) {
        String str2;
        float f3;
        b33 b33Var;
        Float f4;
        zq5 zq5Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1530262637);
        int i3 = (b33Var2.g(str) ? 4 : 2) | i2 | (b33Var2.d(f2) ? 32 : 16);
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) b33Var2.k(ch.b);
            byte b2 = 6;
            int i4 = (i3 & 14) ^ 6;
            boolean z = (i4 > 4 && b33Var2.g(str)) || (i3 & 6) == 4;
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                if (str != null) {
                    f4 = (Float) ym1.c.get(str + "#" + (Math.round(f2 * 10.0f) / 10.0f));
                } else {
                    f4 = null;
                }
                objP = n62.N(f4);
                b33Var2.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            Integer numValueOf = Integer.valueOf(Math.round(f2 * 10.0f));
            boolean zG = ((((i3 & 112) ^ 48) > 32 && b33Var2.d(f2)) || (i3 & 48) == 32) | ((i4 > 4 && b33Var2.g(str)) || (i3 & 6) == 4) | b33Var2.g(zq5Var2) | b33Var2.i(context);
            Object objP2 = b33Var2.P();
            if (zG || objP2 == zh0Var) {
                zq5Var = zq5Var2;
                an1 an1Var = new an1(str, context, f2, zq5Var, null);
                str2 = str;
                f3 = f2;
                b33Var2.k0(an1Var);
                objP2 = an1Var;
            } else {
                str2 = str;
                f3 = f2;
                zq5Var = zq5Var2;
            }
            mj7.X(str2, numValueOf, (v13) objP2, b33Var2);
            Float f5 = (Float) zq5Var.getValue();
            b33Var = b33Var2;
            vm vmVarB = wm.b(((f5 != null ? f5.floatValue() : 0.35f) * 0.49f) + 0.16f, rw.h0(300, 0, null, 6), "scrim", b33Var, 3120, 20);
            ll5 ll5VarF = l68.f(il5.b, 1.0f);
            boolean zG2 = b33Var.g(vmVarB);
            Object objP3 = b33Var.P();
            if (zG2 || objP3 == zh0Var) {
                objP3 = new lq(vmVarB, b2);
                b33Var.k0(objP3);
            }
            ll5 ll5VarK = y06.K(ll5VarF, (h13) objP3);
            WeakHashMap weakHashMap = f0a.v;
            de0.a(l68.h(sg0.r0(ll5VarK, lp8.c(b33Var).f), 72.0f), b33Var, 0);
        } else {
            str2 = str;
            f3 = f2;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xc0(str2, f3, i2, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0214 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0255 A[LOOP:0: B:93:0x024f->B:95:0x0255, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0275  */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r3v61 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        int i3;
        String str;
        Object idVar;
        int i4;
        int iHashCode;
        String str2;
        boolean zG;
        Object obj;
        Object objP;
        Iterable iterable;
        Iterator it;
        boolean zG2;
        Object obj2;
        ?? r3;
        h13 h13Var;
        boolean z;
        boolean z2;
        Object obj3;
        wp7 wp7Var2 = wp7Var;
        Object obj4 = kf1.a;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1230394686);
        int i5 = i2 | (b33Var2.i(wp7Var2) ? 4 : 2);
        if (b33Var2.S(i5 & 1, (i5 & 3) != 2)) {
            bq bqVar = wp7Var2.a;
            String str3 = (String) wp7Var2.d.get("kind");
            String str4 = str3 == null ? "liked" : str3;
            aj0 aj0Var = bqVar.e;
            pj8 pj8VarV1 = aj0Var.v1(ce4.h, b33Var2, 0);
            pj8 pj8VarV12 = aj0Var.v1(ce4.i, b33Var2, 0);
            pj8 pj8VarV13 = aj0Var.v1(ce4.C, b33Var2, 0);
            pj8 pj8VarV14 = aj0Var.v1(ce4.D, b33Var2, 0);
            boolean zG3 = b33Var2.g(str4);
            Object objP2 = b33Var2.P();
            if (zG3 || objP2 == obj4) {
                vb8 vb8VarA = bqVar.a().A();
                int iHashCode2 = str4.hashCode();
                if (iHashCode2 == 102744716) {
                    i3 = i5;
                    str = "liked";
                    if (str4.equals("later")) {
                        idVar = new id(t32.r(vb8VarA.a, new String[]{"song"}, new tb8((byte) 4)), (byte) 2);
                    }
                    objP2 = idVar;
                    b33Var2.k0(objP2);
                } else if (iHashCode2 == 1563991648) {
                    i3 = i5;
                    str = "liked";
                    if (str4.equals("uploaded")) {
                        objP2 = new id(t32.r(vb8VarA.a, new String[]{"song"}, new tb8((byte) 7)), (byte) 1);
                        b33Var2.k0(objP2);
                    }
                } else if (iHashCode2 == 2039141159 && str4.equals("downloaded")) {
                    i3 = i5;
                    str = "liked";
                    byte b2 = 0;
                    objP2 = new lt2(vb8VarA.b(), bqVar.a().p().a(), new d81(3, null, b2), b2);
                    b33Var2.k0(objP2);
                } else {
                    i3 = i5;
                    str = "liked";
                }
                idVar = new id(t32.r(vb8VarA.a, new String[]{"song"}, new tb8((byte) 8)), (byte) 3);
                objP2 = idVar;
                b33Var2.k0(objP2);
            } else {
                i3 = i5;
                str = "liked";
            }
            zq5 zq5VarM = m52.m((js2) objP2, null, b33Var2, 48, 6);
            List list = (List) zq5VarM.getValue();
            jd8 jd8Var = (jd8) pj8VarV1.getValue();
            Boolean bool = (Boolean) pj8VarV12.getValue();
            bool.booleanValue();
            Boolean bool2 = (Boolean) pj8VarV13.getValue();
            bool2.booleanValue();
            Boolean bool3 = (Boolean) pj8VarV14.getValue();
            bool3.booleanValue();
            Object[] objArr = {list, jd8Var, bool, bool2, bool3};
            boolean zG4 = b33Var2.g(zq5VarM) | b33Var2.g(pj8VarV13) | b33Var2.g(pj8VarV14) | b33Var2.g(pj8VarV1) | b33Var2.g(pj8VarV12) | b33Var2.g(str4);
            Object objP3 = b33Var2.P();
            if (zG4 || objP3 == obj4) {
                Object zq0Var = new zq0(zq5VarM, str4, pj8VarV13, pj8VarV14, pj8VarV1, pj8VarV12, null);
                b33Var2.k0(zq0Var);
                objP3 = zq0Var;
            }
            zq5 zq5VarQ = i52.Q(objArr, (v13) objP3, b33Var2);
            int iHashCode3 = str4.hashCode();
            if (iHashCode3 == 102744716) {
                if (str4.equals("later")) {
                    i4 = R.string.library_episodes_later;
                }
                String strI = un9.i(i4, b33Var2);
                iHashCode = str4.hashCode();
                if (iHashCode == 102744716) {
                }
            } else if (iHashCode3 != 1563991648) {
                i4 = (iHashCode3 == 2039141159 && str4.equals("downloaded")) ? R.string.library_downloaded_songs : R.string.library_liked_songs;
                String strI2 = un9.i(i4, b33Var2);
                iHashCode = str4.hashCode();
                if (iHashCode == 102744716) {
                    if (str4.equals("later")) {
                        str2 = "later";
                    }
                    zG = b33Var2.g(str2);
                    Object objP4 = b33Var2.P();
                    obj = objP4;
                    if (zG) {
                    }
                } else if (iHashCode != 102974381) {
                    str2 = (iHashCode == 1563991648 && str4.equals("uploaded")) ? "uploads" : null;
                    zG = b33Var2.g(str2);
                    Object objP42 = b33Var2.P();
                    obj = objP42;
                    if (zG || objP42 == obj4) {
                        Object xnVar = new xn(str2, null, (byte) 1);
                        b33Var2.k0(xnVar);
                        obj = xnVar;
                    }
                    mj7.W(b33Var2, (v13) obj, str2);
                    objP = b33Var2.P();
                    Object obj5 = objP;
                    if (objP == obj4) {
                        Object objN = n62.N(Boolean.FALSE);
                        b33Var2.k0(objN);
                        obj5 = objN;
                    }
                    zq5 zq5Var = (zq5) obj5;
                    iterable = (List) zq5VarQ.getValue();
                    if (iterable == null) {
                        iterable = ge2.X;
                    }
                    ArrayList arrayList = new ArrayList(j81.r0(iterable, 10));
                    it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((rk4) it.next()).b);
                    }
                    List list2 = (List) zq5VarQ.getValue();
                    String strI3 = un9.i(R.string.playlists_empty_auto, b33Var2);
                    jv7 jv7Var = !str4.equals("uploaded") ? jv7.Z : jv7.X;
                    zG2 = b33Var2.g(str4);
                    Object objP5 = b33Var2.P();
                    obj2 = objP5;
                    if (!zG2 || objP5 == obj4) {
                        Object w5Var = new w5(str4, (byte) 28);
                        b33Var2.k0(w5Var);
                        obj2 = w5Var;
                    }
                    h13 h13Var2 = (h13) obj2;
                    ce1 ce1VarY = rw.Y(1717790869, new m71(wp7Var, strI2, arrayList, zq5Var, (byte) 2), b33Var2);
                    int i6 = i3 & 14;
                    ce1 ce1VarV = V(wp7Var, b33Var2);
                    if (str2 == null) {
                        r3 = 0;
                        h13Var = null;
                        b33Var2.b0(1440202367);
                        b33Var2.q(r3);
                        dt1.C(wp7Var, strI2, list2, strI2, strI3, jv7Var, null, h13Var2, ce1VarY, ce1VarV, false, null, null, null, h13Var, null, null, null, null, false, false, false, false, rw.Y(1196536102, new n71(str4, wp7Var, r3), b33Var2), b33Var2, 100663304 | i6, 0, 3072, 8371264);
                        b33Var = b33Var2;
                        if (((Boolean) zq5Var.getValue()).booleanValue()) {
                            z = false;
                            wp7Var2 = wp7Var;
                            b33Var.b0(1440530596);
                        } else {
                            b33Var.b0(1293392579);
                            e56 e56Var = e56.X;
                            Object objP6 = b33Var.P();
                            if (objP6 == obj4) {
                                objP6 = new za0(zq5Var, (byte) 8);
                                b33Var.k0(objP6);
                            }
                            wp7Var2 = wp7Var;
                            d6.d(wp7Var2, e56Var, strI2, arrayList, (f13) objP6, b33Var, 24632 | i6);
                            z = false;
                        }
                        b33Var.q(z);
                    } else {
                        v2a v2aVar = sd0.s;
                        if (v2aVar == null || !v2aVar.d()) {
                            v2aVar = null;
                        }
                        if (v2aVar == null) {
                            v2aVar = null;
                        }
                        if (v2aVar != null) {
                            b33Var2.b0(1440137640);
                            boolean zG5 = b33Var2.g(str2);
                            Object objP7 = b33Var2.P();
                            if (zG5 || objP7 == obj4) {
                                z2 = false;
                                Object u71Var = new u71(str2, null, false ? 1 : 0);
                                b33Var2.k0(u71Var);
                                obj3 = u71Var;
                            } else {
                                z2 = false;
                                obj3 = objP7;
                            }
                            h13Var = (h13) obj3;
                            r3 = z2;
                        }
                        b33Var2.q(r3);
                        dt1.C(wp7Var, strI2, list2, strI2, strI3, jv7Var, null, h13Var2, ce1VarY, ce1VarV, false, null, null, null, h13Var, null, null, null, null, false, false, false, false, rw.Y(1196536102, new n71(str4, wp7Var, r3), b33Var2), b33Var2, 100663304 | i6, 0, 3072, 8371264);
                        b33Var = b33Var2;
                        if (((Boolean) zq5Var.getValue()).booleanValue()) {
                        }
                        b33Var.q(z);
                    }
                } else {
                    String str5 = str;
                    if (str4.equals(str5)) {
                        str2 = str5;
                    }
                    zG = b33Var2.g(str2);
                    Object objP422 = b33Var2.P();
                    obj = objP422;
                    if (zG) {
                        Object xnVar2 = new xn(str2, null, (byte) 1);
                        b33Var2.k0(xnVar2);
                        obj = xnVar2;
                        mj7.W(b33Var2, (v13) obj, str2);
                        objP = b33Var2.P();
                        Object obj52 = objP;
                        if (objP == obj4) {
                        }
                        zq5 zq5Var2 = (zq5) obj52;
                        iterable = (List) zq5VarQ.getValue();
                        if (iterable == null) {
                        }
                        ArrayList arrayList2 = new ArrayList(j81.r0(iterable, 10));
                        it = iterable.iterator();
                        while (it.hasNext()) {
                        }
                        List list22 = (List) zq5VarQ.getValue();
                        String strI32 = un9.i(R.string.playlists_empty_auto, b33Var2);
                        jv7 jv7Var2 = !str4.equals("uploaded") ? jv7.Z : jv7.X;
                        zG2 = b33Var2.g(str4);
                        Object objP52 = b33Var2.P();
                        obj2 = objP52;
                        if (!zG2) {
                            Object w5Var2 = new w5(str4, (byte) 28);
                            b33Var2.k0(w5Var2);
                            obj2 = w5Var2;
                            h13 h13Var22 = (h13) obj2;
                            ce1 ce1VarY2 = rw.Y(1717790869, new m71(wp7Var, strI2, arrayList2, zq5Var2, (byte) 2), b33Var2);
                            int i62 = i3 & 14;
                            ce1 ce1VarV2 = V(wp7Var, b33Var2);
                            if (str2 == null) {
                            }
                        }
                    }
                }
            } else {
                if (str4.equals("uploaded")) {
                    i4 = R.string.library_uploaded_songs;
                }
                String strI22 = un9.i(i4, b33Var2);
                iHashCode = str4.hashCode();
                if (iHashCode == 102744716) {
                }
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var2, i2, (byte) 10);
        }
    }

    public static final void b0(it6 it6Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-208583194);
        int i3 = (b33Var.i(it6Var) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            Object objI0 = q65.i0(new g76(xr6.X, Integer.valueOf(R.string.poster_tab_photo)), new g76(xr6.Y, Integer.valueOf(R.string.poster_tab_card)), new g76(xr6.Z, Integer.valueOf(R.string.poster_tab_style)), new g76(xr6.h0, Integer.valueOf(R.string.poster_tab_background)), new g76(xr6.i0, Integer.valueOf(R.string.poster_tab_effects)), new g76(xr6.j0, Integer.valueOf(R.string.poster_tab_text)), new g76(xr6.k0, Integer.valueOf(R.string.poster_tab_stickers)), new g76(xr6.l0, Integer.valueOf(R.string.poster_tab_songs)), new g76(xr6.m0, Integer.valueOf(R.string.poster_tab_export)));
            wb4 wb4VarA = yb4.a(0, 3, b33Var);
            xr6 xr6VarB = it6Var.B();
            int i4 = i3 & 14;
            boolean zG = b33Var.g(wb4VarA) | (i4 == 4 || b33Var.i(it6Var));
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (zG || objP == obj) {
                objP = new vs4(wb4VarA, it6Var, null, (byte) 22);
                b33Var.k0(objP);
            }
            mj7.W(b33Var, (v13) objP, xr6VarB);
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5.b, 1.0f), 0.0f, 0.0f, 0.0f, 10.0f, 7);
            z46 z46VarI = rr5.i(14.0f, 2);
            boolean z = true;
            ys ysVar = new ys(8.0f, true, new qi0((byte) 6));
            boolean zG2 = b33Var.g(objI0);
            if (i4 != 4 && !b33Var.i(it6Var)) {
                z = false;
            }
            boolean z2 = zG2 | z;
            Object objP2 = b33Var.P();
            if (z2 || objP2 == obj) {
                objP2 = new z66(objI0, it6Var, (byte) 17);
                b33Var.k0(objP2);
            }
            e32.c(ll5VarJ0, wb4VarA, z46VarI, ysVar, null, null, false, null, (h13) objP2, b33Var, 24966, 488);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jf2(it6Var, i2, (byte) 13);
        }
    }

    public static final void c(String str, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-227833928);
        int i3 = (b33Var.g(str) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            il5 il5Var = il5.b;
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var, 52.0f), hk7.a), ((k76) b33Var.k(i89.a)).c, oz.z);
            b85 b85VarC = de0.c(t.n0, false);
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
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            if (str != null) {
                b33Var.b0(685280845);
                k02.a(str, l68.c, kj1.a, b33Var, (i3 & 14) | 1573296);
                b33Var.q(false);
            } else {
                b33Var.b0(685428343);
                fi3.a(ah1.a, null, l68.m(il5Var, 28.6f), k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u), b33Var, 3120, 0);
                b33Var.q(false);
            }
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 22, i2, str);
        }
    }

    public static final void c0(j89 j89Var, int i2, j89 j89Var2, h13 h13Var, lf1 lf1Var, int i3) throws Resources.NotFoundException {
        j89 j89Var3;
        k76 k76Var;
        boolean z;
        Object objE;
        TypedArray typedArrayObtainStyledAttributes;
        Object objE2;
        il5 il5Var;
        b91 b91Var;
        long j2;
        byte b2;
        byte b3;
        Object obj;
        il5 il5Var2;
        um umVar;
        boolean z2;
        long j3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-463114532);
        int i4 = i3 | (b33Var.e(i2) ? 32 : 16) | (b33Var.e(j89Var2.ordinal()) ? 256 : 128) | (b33Var.i(h13Var) ? 2048 : 1024);
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            Context context = (Context) b33Var.k(ch.b);
            j89Var3 = j89Var2;
            boolean z3 = j89Var == j89Var3;
            Object objP = b33Var.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = rr5.a(z3 ? 1.0f : 0.0f);
                b33Var.k0(objP);
            }
            um umVar2 = (um) objP;
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean zH = b33Var.h(z3) | b33Var.i(umVar2);
            Object objP2 = b33Var.P();
            byte b4 = 2;
            ek1 ek1Var = null;
            if (zH || objP2 == obj2) {
                objP2 = new r37(b4, umVar2, ek1Var, z3);
                b33Var.k0(objP2);
            }
            mj7.W(b33Var, (v13) objP2, boolValueOf);
            boolean zW = sg0.W(b33Var);
            boolean zH2 = b33Var.h(zW) | b33Var.g(context);
            Object objP3 = b33Var.P();
            if (zH2 || objP3 == obj2) {
                int iOrdinal = j89Var.ordinal();
                k76Var = k76Var2;
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        objE = i89.e(-17343425833598976L, false);
                    } else if (iOrdinal == 2) {
                        objE = i89.e(-17343425833598976L, true);
                    } else if (iOrdinal != 3) {
                        k91.d();
                        return;
                    } else {
                        z = z3;
                        objE = null;
                    }
                    z = z3;
                } else {
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 >= 31) {
                        int[] iArr = j57.b;
                        if (!zW) {
                            z = z3;
                            if (i5 >= 34) {
                                Resources.Theme theme = context.getTheme();
                                if (theme == null) {
                                    theme = context.getResources().newTheme();
                                }
                                typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(R.style.mc3_light_scheme, iArr);
                                try {
                                    objE2 = f91.e(typedArrayObtainStyledAttributes.getColor(21, 0) << 32, typedArrayObtainStyledAttributes.getColor(5, 0) << 32, typedArrayObtainStyledAttributes.getColor(22, 0) << 32, typedArrayObtainStyledAttributes.getColor(6, 0) << 32, typedArrayObtainStyledAttributes.getColor(2, 0) << 32, typedArrayObtainStyledAttributes.getColor(25, 0) << 32, typedArrayObtainStyledAttributes.getColor(9, 0) << 32, typedArrayObtainStyledAttributes.getColor(26, 0) << 32, typedArrayObtainStyledAttributes.getColor(10, 0) << 32, typedArrayObtainStyledAttributes.getColor(39, 0) << 32, typedArrayObtainStyledAttributes.getColor(15, 0) << 32, typedArrayObtainStyledAttributes.getColor(40, 0) << 32, typedArrayObtainStyledAttributes.getColor(16, 0) << 32, typedArrayObtainStyledAttributes.getColor(0, 0) << 32, typedArrayObtainStyledAttributes.getColor(4, 0) << 32, typedArrayObtainStyledAttributes.getColor(29, 0) << 32, typedArrayObtainStyledAttributes.getColor(13, 0) << 32, typedArrayObtainStyledAttributes.getColor(38, 0) << 32, typedArrayObtainStyledAttributes.getColor(14, 0) << 32, typedArrayObtainStyledAttributes.getColor(37, 0) << 32, typedArrayObtainStyledAttributes.getColor(3, 0) << 32, typedArrayObtainStyledAttributes.getColor(1, 0) << 32, 0L, 0L, 0L, 0L, typedArrayObtainStyledAttributes.getColor(19, 0) << 32, typedArrayObtainStyledAttributes.getColor(20, 0) << 32, 0L, typedArrayObtainStyledAttributes.getColor(30, 0) << 32, typedArrayObtainStyledAttributes.getColor(31, 0) << 32, typedArrayObtainStyledAttributes.getColor(32, 0) << 32, typedArrayObtainStyledAttributes.getColor(33, 0) << 32, typedArrayObtainStyledAttributes.getColor(34, 0) << 32, typedArrayObtainStyledAttributes.getColor(35, 0) << 32, typedArrayObtainStyledAttributes.getColor(36, 0) << 32, typedArrayObtainStyledAttributes.getColor(23, 0) << 32, typedArrayObtainStyledAttributes.getColor(24, 0) << 32, typedArrayObtainStyledAttributes.getColor(7, 0) << 32, typedArrayObtainStyledAttributes.getColor(8, 0) << 32, typedArrayObtainStyledAttributes.getColor(27, 0) << 32, typedArrayObtainStyledAttributes.getColor(28, 0) << 32, typedArrayObtainStyledAttributes.getColor(11, 0) << 32, typedArrayObtainStyledAttributes.getColor(12, 0) << 32, typedArrayObtainStyledAttributes.getColor(41, 0) << 32, typedArrayObtainStyledAttributes.getColor(42, 0) << 32, typedArrayObtainStyledAttributes.getColor(17, 0) << 32, typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 331350016, 0);
                                    objE = objE2;
                                } finally {
                                }
                            } else {
                                xb9 xb9VarT = q42.t(context);
                                long j4 = xb9VarT.y;
                                long j5 = xb9VarT.v;
                                long j6 = xb9VarT.w;
                                long j7 = xb9VarT.B;
                                long j8 = xb9VarT.x;
                                long j9 = xb9VarT.F;
                                long j10 = xb9VarT.C;
                                long j11 = xb9VarT.D;
                                long j12 = xb9VarT.I;
                                long j13 = xb9VarT.M;
                                long j14 = xb9VarT.J;
                                long j15 = xb9VarT.K;
                                long j16 = xb9VarT.P;
                                long j17 = xb9VarT.b;
                                long j18 = xb9VarT.r;
                                long j19 = xb9VarT.g;
                                objE = f91.e(j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j17, j18, j19, xb9VarT.l, j4, xb9VarT.o, xb9VarT.d, 0L, 0L, 0L, 0L, xb9VarT.k, xb9VarT.i, xb9VarT.u, j17, xb9VarT.e, xb9VarT.f, j19, xb9VarT.c, xb9VarT.a, xb9VarT.h, j6, j8, j7, xb9VarT.z, j11, xb9VarT.E, j12, xb9VarT.G, j15, xb9VarT.L, j16, xb9VarT.N, 62914560, 0);
                            }
                        } else if (i5 >= 34) {
                            Resources.Theme theme2 = context.getTheme();
                            if (theme2 == null) {
                                theme2 = context.getResources().newTheme();
                            }
                            typedArrayObtainStyledAttributes = theme2.obtainStyledAttributes(R.style.mc3_dark_scheme, iArr);
                            try {
                                z = z3;
                                objE2 = f91.b(typedArrayObtainStyledAttributes.getColor(21, 0) << 32, typedArrayObtainStyledAttributes.getColor(5, 0) << 32, typedArrayObtainStyledAttributes.getColor(22, 0) << 32, typedArrayObtainStyledAttributes.getColor(6, 0) << 32, typedArrayObtainStyledAttributes.getColor(2, 0) << 32, typedArrayObtainStyledAttributes.getColor(25, 0) << 32, typedArrayObtainStyledAttributes.getColor(9, 0) << 32, typedArrayObtainStyledAttributes.getColor(26, 0) << 32, typedArrayObtainStyledAttributes.getColor(10, 0) << 32, typedArrayObtainStyledAttributes.getColor(39, 0) << 32, typedArrayObtainStyledAttributes.getColor(15, 0) << 32, typedArrayObtainStyledAttributes.getColor(40, 0) << 32, typedArrayObtainStyledAttributes.getColor(16, 0) << 32, typedArrayObtainStyledAttributes.getColor(0, 0) << 32, typedArrayObtainStyledAttributes.getColor(4, 0) << 32, typedArrayObtainStyledAttributes.getColor(29, 0) << 32, typedArrayObtainStyledAttributes.getColor(13, 0) << 32, typedArrayObtainStyledAttributes.getColor(38, 0) << 32, typedArrayObtainStyledAttributes.getColor(14, 0) << 32, typedArrayObtainStyledAttributes.getColor(37, 0) << 32, typedArrayObtainStyledAttributes.getColor(3, 0) << 32, typedArrayObtainStyledAttributes.getColor(1, 0) << 32, 0L, 0L, 0L, 0L, typedArrayObtainStyledAttributes.getColor(19, 0) << 32, typedArrayObtainStyledAttributes.getColor(20, 0) << 32, 0L, typedArrayObtainStyledAttributes.getColor(30, 0) << 32, typedArrayObtainStyledAttributes.getColor(31, 0) << 32, typedArrayObtainStyledAttributes.getColor(32, 0) << 32, typedArrayObtainStyledAttributes.getColor(33, 0) << 32, typedArrayObtainStyledAttributes.getColor(34, 0) << 32, typedArrayObtainStyledAttributes.getColor(35, 0) << 32, typedArrayObtainStyledAttributes.getColor(36, 0) << 32, typedArrayObtainStyledAttributes.getColor(23, 0) << 32, typedArrayObtainStyledAttributes.getColor(24, 0) << 32, typedArrayObtainStyledAttributes.getColor(7, 0) << 32, typedArrayObtainStyledAttributes.getColor(8, 0) << 32, typedArrayObtainStyledAttributes.getColor(27, 0) << 32, typedArrayObtainStyledAttributes.getColor(28, 0) << 32, typedArrayObtainStyledAttributes.getColor(11, 0) << 32, typedArrayObtainStyledAttributes.getColor(12, 0) << 32, typedArrayObtainStyledAttributes.getColor(41, 0) << 32, typedArrayObtainStyledAttributes.getColor(42, 0) << 32, typedArrayObtainStyledAttributes.getColor(17, 0) << 32, typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 331350016, 0);
                                objE = objE2;
                            } finally {
                            }
                        } else {
                            z = z3;
                            xb9 xb9VarT2 = q42.t(context);
                            long j20 = xb9VarT2.x;
                            long j21 = xb9VarT2.A;
                            long j22 = xb9VarT2.z;
                            long j23 = xb9VarT2.w;
                            long j24 = xb9VarT2.y;
                            long j25 = xb9VarT2.E;
                            long j26 = xb9VarT2.H;
                            long j27 = xb9VarT2.G;
                            long j28 = xb9VarT2.D;
                            long j29 = xb9VarT2.L;
                            long j30 = xb9VarT2.O;
                            long j31 = xb9VarT2.N;
                            long j32 = xb9VarT2.K;
                            long j33 = xb9VarT2.s;
                            long j34 = xb9VarT2.g;
                            long j35 = xb9VarT2.l;
                            objE = f91.b(j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j33, j34, j35, xb9VarT2.i, j20, j34, xb9VarT2.o, 0L, 0L, 0L, 0L, xb9VarT2.j, j35, xb9VarT2.u, xb9VarT2.m, xb9VarT2.q, xb9VarT2.p, xb9VarT2.n, xb9VarT2.r, xb9VarT2.t, j33, j23, j20, xb9VarT2.B, j22, j28, j25, xb9VarT2.I, j27, j32, j29, xb9VarT2.P, j31, 62914560, 0);
                        }
                    } else {
                        z = z3;
                        objE = i89.e(-17343425833598976L, zW);
                    }
                }
                b33Var.k0(objE);
                objP3 = objE;
            } else {
                k76Var = k76Var2;
                z = z3;
            }
            b91 b91Var2 = (b91) objP3;
            long j36 = b91Var2 != null ? b91Var2.p : -72057594037927936L;
            String strI = un9.i(i2, b33Var);
            il5 il5Var3 = il5.b;
            ll5 ll5VarM = l68.m(il5Var3, 48.0f);
            fk7 fk7Var = hk7.a;
            ll5 ll5VarH = bi1.h(rr5.B(ll5VarM, fk7Var), j36, oz.z);
            float f2 = z ? 2.0f : 1.0f;
            if (z) {
                il5Var = il5Var3;
                b91Var = b91Var2;
                j2 = k76Var.e;
            } else {
                il5Var = il5Var3;
                b91Var = b91Var2;
                j2 = k76Var.d;
            }
            ll5 ll5VarJ = bi1.j(ll5VarH, f2, j2, fk7Var);
            boolean z4 = (i4 & 7168) == 2048;
            Object objP4 = b33Var.P();
            if (z4 || objP4 == obj2) {
                b2 = 20;
                objP4 = new w78(h13Var, j89Var, b2);
                b33Var.k0(objP4);
            } else {
                b2 = 20;
            }
            ll5 ll5VarZ = eh9.Z(ll5VarJ, false, null, null, (f13) objP4, 15);
            boolean zG = b33Var.g(strI);
            Object objP5 = b33Var.P();
            if (zG || objP5 == obj2) {
                objP5 = new ub8(strI, (byte) 12);
                b33Var.k0(objP5);
            }
            ll5 ll5VarB = nw7.b(ll5VarZ, false, (h13) objP5);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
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
            long j37 = b91Var != null ? b91Var.q : -4294967296L;
            if (j89Var != j89.X || z) {
                b3 = b2;
                obj = obj2;
                il5Var2 = il5Var;
                umVar = umVar2;
                z2 = false;
                j3 = j37;
                b33Var.b0(272898176);
            } else {
                b33Var.b0(272828984);
                e86 e86Var = di3.a;
                il5Var2 = il5Var;
                byte b5 = b2;
                j3 = j37;
                obj = obj2;
                umVar = umVar2;
                b3 = b5;
                fi3.a(wl1.f(null, "sync"), null, l68.m(il5Var2, 20.0f), j3, b33Var, 432, 0);
                z2 = false;
            }
            b33Var.q(z2);
            if (z) {
                b33Var.b0(272938910);
                e86 e86Var2 = di3.a;
                hl3 hl3VarF = wl1.f(null, "check");
                ll5 ll5VarM2 = l68.m(il5Var2, 22.0f);
                boolean zI = b33Var.i(umVar);
                Object objP6 = b33Var.P();
                if (zI || objP6 == obj) {
                    objP6 = new cc1(umVar, b3);
                    b33Var.k0(objP6);
                }
                fi3.a(hl3VarF, null, yd5.C(ll5VarM2, (h13) objP6), j3, b33Var, 48, 0);
                b33Var.q(false);
            } else {
                b33Var.b0(273073760);
                b33Var.q(false);
            }
            b33Var.q(true);
        } else {
            j89Var3 = j89Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh(j89Var, i2, j89Var3, h13Var, i3);
        }
    }

    public static final void d(hl3 hl3Var, int i2, lf1 lf1Var, int i3) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1398254821);
        int i4 = (b33Var.g(hl3Var) ? 4 : 2) | i3 | (b33Var.e(i2) ? 32 : 16);
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            il5 il5Var = il5.b;
            ll5 ll5VarH0 = rr5.h0(l68.j(l68.f(il5Var, 1.0f), 48.0f, 0.0f, 2), 16.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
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
            rb2 rb2Var = i89.a;
            fi3.a(hl3Var, null, l68.m(il5Var, 22.0f), ((k76) b33Var.k(rb2Var)).e, b33Var, (i4 & 14) | 432, 0);
            z69.b(fo0.n(16.0f, i2, b33Var, b33Var, il5Var), null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, 0, 0, 131066);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new tx3(hl3Var, i2, i3);
        }
    }

    public static final void d0(pj8 pj8Var, f13 f13Var, long j2, b89 b89Var, long j3, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1747957575);
        int i3 = i2 | (b33Var.g(pj8Var) ? 32 : 16) | (b33Var.f(j2) ? 2048 : 1024) | (b33Var.g(b89Var) ? 16384 : 8192) | (b33Var.f(j3) ? 131072 : 65536);
        if (b33Var.S(i3 & 1, (74899 & i3) != 74898)) {
            boolean z = (i3 & 7168) == 2048;
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = o98.b(new h03(f13Var, pj8Var, j2, (byte) 0));
                b33Var.k0(objP);
            }
            pj8 pj8Var2 = (pj8) objP;
            int i4 = (i3 >> 9) & 896;
            int i5 = (i3 << 9) & 29360128;
            z69.b((String) ((g76) pj8Var2.getValue()).X, null, j3, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, i4, i5, 131066);
            b33Var = b33Var;
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            d6.j(b33Var, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            String str = (String) ((g76) pj8Var2.getValue()).Y;
            if (str == null) {
                b33Var.b0(-1220058214);
                b33Var.q(false);
            } else {
                b33Var.b0(-1220058213);
                z69.b(str, null, j3, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, i4, i5, 131066);
                b33Var = b33Var;
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new i03(pj8Var, f13Var, j2, b89Var, j3, i2);
        }
    }

    public static final void e(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        zq5 zq5Var;
        boolean z;
        wp7 wp7Var2 = wp7Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1931142819);
        int i3 = i2 | (b33Var2.i(wp7Var2) ? 4 : 2);
        byte b2 = 1;
        byte b3 = 0;
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            bq bqVar = wp7Var2.a;
            Context context = (Context) b33Var2.k(ch.b);
            pj8 pj8VarV1 = bqVar.e.v1(ce4.h, b33Var2, 0);
            pj8 pj8VarV12 = bqVar.e.v1(ce4.i, b33Var2, 0);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var2.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            boolean zI = b33Var2.i(context) | b33Var2.i(bqVar);
            Object objP2 = b33Var2.P();
            ek1 ek1Var = null;
            if (zI || objP2 == zh0Var) {
                zq5Var = zq5Var2;
                yb ybVar = new yb((Object) context, (Object) bqVar, (Object) zq5Var, ek1Var, (byte) 4);
                b33Var2.k0(ybVar);
                objP2 = ybVar;
            } else {
                zq5Var = zq5Var2;
            }
            mj7.W(b33Var2, (v13) objP2, dj9.a);
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
                byte b4 = 9;
                lt2 lt2Var = new lt2(t32.r(bqVar.a().A().a, new String[]{"song", "cached_song"}, new tb8(b4)), t32.r(bqVar.a().p().a, new String[]{"cached_song"}, new o22(b4)), new d81(3, ek1Var, b2), b3);
                b33Var2.k0(lt2Var);
                objP3 = lt2Var;
            }
            zq5 zq5VarM = m52.m((js2) objP3, null, b33Var2, 48, 6);
            g76 g76Var = (g76) zq5VarM.getValue();
            jd8 jd8Var = (jd8) pj8VarV1.getValue();
            Boolean bool = (Boolean) pj8VarV12.getValue();
            bool.booleanValue();
            Boolean bool2 = (Boolean) zq5Var.getValue();
            bool2.booleanValue();
            Object[] objArr = {g76Var, jd8Var, bool, bool2};
            boolean zG = b33Var2.g(zq5VarM) | b33Var2.g(pj8VarV1) | b33Var2.g(pj8VarV12);
            Object objP4 = b33Var2.P();
            if (zG || objP4 == zh0Var) {
                f81 f81Var = new f81((Object) zq5VarM, (Object) zq5Var, (Object) pj8VarV1, (Object) pj8VarV12, (ek1) null, (byte) 0);
                b33Var2.k0(f81Var);
                objP4 = f81Var;
            }
            zq5 zq5VarQ = i52.Q(objArr, (v13) objP4, b33Var2);
            String strI = un9.i(R.string.library_cached_songs, b33Var2);
            Object objP5 = b33Var2.P();
            if (objP5 == zh0Var) {
                objP5 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP5);
            }
            zq5 zq5Var3 = (zq5) objP5;
            Iterable iterable = (List) zq5VarQ.getValue();
            if (iterable == null) {
                iterable = ge2.X;
            }
            ArrayList arrayList = new ArrayList(j81.r0(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((rk4) it.next()).b);
            }
            List list = (List) zq5VarQ.getValue();
            String strI2 = un9.i(R.string.playlists_empty_cached, b33Var2);
            Object objP6 = b33Var2.P();
            if (objP6 == zh0Var) {
                objP6 = new h11((byte) 16);
                b33Var2.k0(objP6);
            }
            int i4 = i3 & 14;
            dt1.C(wp7Var, strI, list, strI, strI2, jv7.Y, null, (h13) objP6, rw.Y(-256034316, new m71(wp7Var, strI, arrayList, zq5Var3, (byte) 1), b33Var2), V(wp7Var, b33Var2), false, null, null, null, null, null, null, null, null, false, false, false, false, null, b33Var2, 113442824 | i4, 0, 0, 16776256);
            b33Var = b33Var2;
            if (((Boolean) zq5Var3.getValue()).booleanValue()) {
                b33Var.b0(-402316540);
                Object objP7 = b33Var.P();
                if (objP7 == zh0Var) {
                    objP7 = new za0(zq5Var3, (byte) 13);
                    b33Var.k0(objP7);
                }
                wp7Var2 = wp7Var;
                d6.d(wp7Var2, e56.Z, strI, arrayList, (f13) objP7, b33Var, 24632 | i4);
                z = false;
            } else {
                z = false;
                wp7Var2 = wp7Var;
                b33Var.b0(413157381);
            }
            b33Var.q(z);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var2, i2, (byte) 12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e0(String str, f13 f13Var, v13 v13Var, lf1 lf1Var, int i2, int i3) {
        int i4;
        v13 v13Var2;
        v13 v13Var3;
        zb7 zb7VarU;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(915054783);
        if ((i2 & 6) == 0) {
            i4 = (b33Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i4 | (b33Var.i(f13Var) ? 32 : 16);
        int i6 = i3 & 4;
        if (i6 == 0) {
            if ((i2 & 384) == 0) {
                v13Var2 = v13Var;
                i5 |= b33Var.i(v13Var2) ? 256 : 128;
            }
            if (b33Var.S(i5 & 1, (i5 & 147) == 146)) {
                b33Var.V();
                v13Var3 = v13Var2;
            } else {
                v13Var3 = i6 != 0 ? k75.n : v13Var2;
                ll5 ll5VarJ0 = rr5.j0(l68.h(l68.f(il5.b, 1.0f), 56.0f), 4.0f, 0.0f, 12.0f, 0.0f, 10);
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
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
                ah.f(f13Var, null, false, null, null, null, k75.o, b33Var, ((i5 >> 3) & 14) | 1572864, 62);
                z69.b(str, rr5.j0(new e84(1.0f, true), 4.0f, 0.0f, 0.0f, 0.0f, 14), -3671307979849728L, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).b, 0L, hk8.h(16), ax2.l0, null, null, null, 0L, null, 0, hk8.h(22), null, 0, 16646137), b33Var, i5 & 14, 24960, 110584);
                b33Var = b33Var;
                v13Var3.l(b33Var, Integer.valueOf((i5 >> 6) & 14));
                b33Var.q(true);
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new j8(str, f13Var, v13Var3, i2, i3, (byte) 1);
                return;
            }
            return;
        }
        i5 |= 384;
        v13Var2 = v13Var;
        if (b33Var.S(i5 & 1, (i5 & 147) == 146)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void f(int i2, ce1 ce1Var, lf1 lf1Var, int i3) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1730605788);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5.b, 1.0f), 20.0f, i2, 20.0f, 0.0f, 8);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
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
            n62.f(null, 0L, null, ce1Var, b33Var, 3072);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kf4(i2, ce1Var, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014c  */
    /* JADX WARN: Type inference failed for: r0v16, types: [b33, lf1] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r1v3, types: [ll5] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v47 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f0(final th6 th6Var, final bq bqVar, final fc5 fc5Var, final ai6 ai6Var, final boolean z, final boolean z2, final h13 h13Var, f13 f13Var, final h13 h13Var2, final u15 u15Var, lf1 lf1Var, final int i2) {
        int i3;
        pj8 pj8Var;
        pj8 pj8Var2;
        ll5 ll5VarA;
        boolean z3;
        int i4;
        ne1 ne1Var;
        ne1 ne1Var2;
        wc5 wc5Var;
        boolean z4;
        ?? r0;
        ?? r8;
        il5 il5Var;
        Object objP;
        boolean z5;
        Object objP2;
        CharSequence charSequence;
        boolean z6;
        b33 b33Var;
        final f13 f13Var2 = f13Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1708368969);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var2.g(th6Var) : b33Var2.i(th6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var2.g(bqVar) : b33Var2.i(bqVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var2.i(fc5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var2.g(ai6Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var2.h(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= b33Var2.h(z2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= b33Var2.i(h13Var) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= b33Var2.i(f13Var2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= b33Var2.i(h13Var2) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= b33Var2.g(u15Var) ? 536870912 : 268435456;
        }
        if (b33Var2.S(i3 & 1, (i3 & 306783379) != 306783378)) {
            final Context context = (Context) b33Var2.k(ch.b);
            final z83 z83Var = (z83) b33Var2.k(jg1.m);
            aj0 aj0Var = bqVar.e;
            pj8 pj8VarV1 = aj0Var.v1(cz4.s, b33Var2, 0);
            pj8 pj8VarV12 = aj0Var.v1(cz4.q, b33Var2, 0);
            String string = null;
            wc5 wc5Var2 = fc5Var != null ? fc5Var.d : null;
            fj6 fj6Var = (fj6) b33Var2.k(bo2.a);
            if (fj6Var != null) {
                pj8Var = pj8VarV12;
                boolean z7 = ((Boolean) fj6Var.c.getValue()).booleanValue();
                final boolean z8 = z7;
                boolean z9 = b33Var2.k(jg1.o) != y64.Y;
                il5 il5Var2 = il5.b;
                zh0 zh0Var = kf1.a;
                if (u15Var != null) {
                    b33Var2.b0(-1341593447);
                    b33Var2.q(false);
                    pj8Var2 = pj8VarV1;
                    ll5VarA = il5Var2;
                } else {
                    b33Var2.b0(-1341548869);
                    int i5 = i3 & 1879048192;
                    boolean z10 = i5 == 536870912;
                    Object objP3 = b33Var2.P();
                    if (z10 || objP3 == zh0Var) {
                        pj8Var2 = pj8VarV1;
                        objP3 = new oz2(u15Var, (byte) 3);
                        b33Var2.k0(objP3);
                    } else {
                        pj8Var2 = pj8VarV1;
                    }
                    ll5 ll5VarA2 = st3.A(il5Var2, (h13) objP3);
                    boolean z11 = i5 == 536870912;
                    Object objP4 = b33Var2.P();
                    if (z11 || objP4 == zh0Var) {
                        objP4 = new oz2(u15Var, (byte) 4);
                        b33Var2.k0(objP4);
                    }
                    ll5 ll5VarC = yd5.C(ll5VarA2, (h13) objP4);
                    boolean z12 = i5 == 536870912;
                    Object objP5 = b33Var2.P();
                    if (z12 || objP5 == zh0Var) {
                        objP5 = new oz2(u15Var, (byte) 5);
                        b33Var2.k0(objP5);
                    }
                    ll5VarA = st3.A(ll5VarC, (h13) objP5);
                    b33Var2.q(false);
                }
                ll5 ll5VarC2 = rr5.h0(l68.f(il5Var2, 1.0f), 20.0f, 0.0f, 2).c(ll5VarA);
                vs vsVar = rw.e;
                lb0 lb0Var = t.v0;
                ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var2, 0);
                int iHashCode = Long.hashCode(b33Var2.U);
                sb6 sb6VarM = b33Var2.m();
                ll5 ll5VarB = bi1.B(b33Var2, ll5VarC2);
                ff1.l.getClass();
                b33Var2.e0();
                z3 = b33Var2.T;
                do3 do3Var = p74.W0;
                if (z3) {
                    b33Var2.n0();
                } else {
                    b33Var2.l(do3Var);
                }
                ne1 ne1Var3 = t.O0;
                nl8.B(b33Var2, ne1Var3, ka1VarA);
                ne1 ne1Var4 = t.N0;
                nl8.B(b33Var2, ne1Var4, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var5 = t.P0;
                nl8.B(b33Var2, ne1Var5, numValueOf);
                nl8.y(b33Var2);
                ne1 ne1Var6 = t.M0;
                nl8.B(b33Var2, ne1Var6, ll5VarB);
                il5 il5Var3 = il5Var2;
                int i6 = i3 >> 15;
                byte b2 = 6;
                boolean z13 = z9;
                sg0.q(rr5.j0(il5Var2, 0.0f, 0.0f, 0.0f, 6.0f, 7), h13Var, b33Var2, (i6 & 112) | 6, 0);
                if (z) {
                    b33Var2.b0(-370084785);
                    b33Var2.q(false);
                    ll5 ll5VarH = l68.h(l68.f(il5Var3, 1.0f), !z ? 48.0f : 52.0f);
                    wc5 wc5Var3 = wc5Var2;
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.n0();
                    } else {
                        b33Var2.l(do3Var);
                    }
                    nl8.B(b33Var2, ne1Var3, el7VarA);
                    nl8.B(b33Var2, ne1Var4, sb6VarM2);
                    fo0.t(iHashCode2, b33Var2, ne1Var5, b33Var2);
                    nl8.B(b33Var2, ne1Var6, ll5VarB2);
                    if (u15Var == null) {
                        b33Var2.b0(-1860326405);
                        if (z2) {
                            b33Var2.b0(-1860294165);
                            int i7 = i3 & 1879048192;
                            boolean z14 = i7 == 536870912;
                            Object objP6 = b33Var2.P();
                            if (z14 || objP6 == zh0Var) {
                                objP6 = new oz2(u15Var, b2);
                                b33Var2.k0(objP6);
                            }
                            ll5 ll5VarA3 = st3.A(il5Var3, (h13) objP6);
                            boolean z15 = i7 == 536870912;
                            Object objP7 = b33Var2.P();
                            if (z15 || objP7 == zh0Var) {
                                objP7 = new oz2(u15Var, (byte) 7);
                                b33Var2.k0(objP7);
                            }
                            ll5 ll5VarH2 = bi1.h(rr5.B(l68.m(yd5.C(ll5VarA3, (h13) objP7), 56.0f), hk7.b(12.0f)), ((k76) b33Var2.k(i89.a)).c, oz.z);
                            b85 b85VarC = de0.c(t.n0, false);
                            int iHashCode3 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM3 = b33Var2.m();
                            ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarH2);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var3, b85VarC);
                            nl8.B(b33Var2, ne1Var4, sb6VarM3);
                            fo0.t(iHashCode3, b33Var2, ne1Var5, b33Var2);
                            nl8.B(b33Var2, ne1Var6, ll5VarB3);
                            ne1Var2 = ne1Var4;
                            i4 = i3;
                            ne1Var = ne1Var6;
                            S(wc5Var3, ((Boolean) pj8Var.getValue()).booleanValue(), ((Boolean) pj8Var2.getValue()).booleanValue(), ai6Var, b33Var2, i3 & 7168);
                            wc5Var = wc5Var3;
                            b33 b33Var3 = b33Var2;
                            fo0.w(b33Var3, true, il5Var3, 12.0f, b33Var3);
                            z6 = false;
                            b33Var3.q(false);
                            b33Var = b33Var3;
                        } else {
                            i4 = i3;
                            ne1Var = ne1Var6;
                            b33 b33Var4 = b33Var2;
                            ne1Var2 = ne1Var4;
                            wc5Var = wc5Var3;
                            z6 = false;
                            b33Var4.b0(-1859394669);
                            b33Var4.q(false);
                            b33Var = b33Var4;
                        }
                        b33Var.q(z6);
                        r0 = b33Var;
                        z4 = z6;
                    } else {
                        i4 = i3;
                        ne1Var = ne1Var6;
                        ne1Var2 = ne1Var4;
                        wc5Var = wc5Var3;
                        b33Var2.b0(-1859355485);
                        b33 b33Var5 = b33Var2;
                        y76.b(Boolean.valueOf(z2), null, null, null, "lyricsThumb", null, rw.Y(-1401794584, new e03(wc5Var, ai6Var, pj8Var, pj8Var2, (byte) 0), b33Var5), b33Var5, (i6 & 14) | 1597440, 46);
                        z4 = false;
                        b33Var5.q(false);
                        r0 = b33Var5;
                    }
                    if (u15Var != null) {
                        r0.b0(-1858694813);
                        il5Var = il5Var3;
                        r8 = z4;
                    } else {
                        r0.b0(-1858634363);
                        boolean zH = ((i4 & 1879048192) == 536870912) | r0.h(z13);
                        Object objP8 = r0.P();
                        if (zH || objP8 == zh0Var) {
                            objP8 = new e60((Object) u15Var, z13, (byte) 5);
                            r0.k0(objP8);
                        }
                        ?? C = yd5.C(il5Var3, (h13) objP8);
                        r8 = 0;
                        il5Var = C;
                    }
                    r0.q(r8);
                    ll5 ll5VarJ0 = rr5.j0(new e84(1.0f, true).c(il5Var), 0.0f, 0.0f, 12.0f, 0.0f, 11);
                    ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, r0, r8);
                    int iHashCode4 = Long.hashCode(r0.U);
                    sb6 sb6VarM4 = r0.m();
                    ll5 ll5VarB4 = bi1.B(r0, ll5VarJ0);
                    r0.e0();
                    if (r0.T) {
                        r0.n0();
                    } else {
                        r0.l(do3Var);
                    }
                    nl8.B(r0, ne1Var3, ka1VarA2);
                    nl8.B(r0, ne1Var2, sb6VarM4);
                    fo0.t(iHashCode4, r0, ne1Var5, r0);
                    nl8.B(r0, ne1Var, ll5VarB4);
                    if (wc5Var != null && (charSequence = wc5Var.a) != null) {
                        string = charSequence.toString();
                    }
                    if (string == null) {
                        string = "";
                    }
                    String str = string;
                    objP = r0.P();
                    if (objP == zh0Var) {
                        objP = new ah2((byte) 20);
                        r0.k0(objP);
                    }
                    f13Var2 = f13Var;
                    final wc5 wc5Var4 = wc5Var;
                    b33 b33Var6 = r0;
                    y76.b(str, null, (h13) objP, null, "title", null, rw.Y(978276111, new y13() { // from class: f03
                        @Override // defpackage.y13
                        public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
                            b89 b89VarA;
                            String str2 = (String) obj2;
                            lf1 lf1Var2 = (lf1) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            ((in) obj).getClass();
                            str2.getClass();
                            if ((iIntValue & 48) == 0) {
                                iIntValue |= ((b33) lf1Var2).g(str2) ? 32 : 16;
                            }
                            b33 b33Var7 = (b33) lf1Var2;
                            if (b33Var7.S(iIntValue & 1, (iIntValue & 145) != 144)) {
                                if (z) {
                                    b33Var7.b0(-474491119);
                                    b89VarA = b89.a(((dh9) b33Var7.k(i89.b)).b, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
                                } else {
                                    b33Var7.b0(-474489603);
                                    b89VarA = ((dh9) b33Var7.k(i89.b)).h;
                                }
                                b33Var7.q(false);
                                b89 b89Var = b89VarA;
                                long j2 = ai6Var.a;
                                ll5 ll5VarJ = z8 ? il5.b : st3.j(22);
                                Object objP9 = b33Var7.P();
                                Object obj5 = kf1.a;
                                if (objP9 == obj5) {
                                    objP9 = fo0.h(b33Var7);
                                }
                                aq5 aq5Var = (aq5) objP9;
                                z83 z83Var2 = z83Var;
                                boolean zI = b33Var7.i(z83Var2);
                                Context context2 = context;
                                boolean zI2 = zI | b33Var7.i(context2) | ((iIntValue & 112) == 32);
                                Object objP10 = b33Var7.P();
                                if (zI2 || objP10 == obj5) {
                                    objP10 = new eb(z83Var2, context2, str2);
                                    b33Var7.k0(objP10);
                                }
                                f13 f13Var3 = (f13) objP10;
                                Object obj6 = wc5Var4;
                                boolean zI3 = b33Var7.i(obj6);
                                Object obj7 = f13Var2;
                                boolean zG = zI3 | b33Var7.g(obj7);
                                Object obj8 = h13Var;
                                boolean zG2 = zG | b33Var7.g(obj8);
                                Object objP11 = b33Var7.P();
                                if (zG2 || objP11 == obj5) {
                                    objP11 = new eb(obj6, obj7, obj8, (byte) 18);
                                    b33Var7.k0(objP11);
                                }
                                z69.b(str2, eh9.a0(ll5VarJ, aq5Var, null, false, null, null, f13Var3, (f13) objP11, 444), j2, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var7, (iIntValue >> 3) & 14, 24960, 110584);
                            } else {
                                b33Var7.V();
                            }
                            return dj9.a;
                        }
                    }, r0), b33Var6, 1597824, 42);
                    b33Var2 = b33Var6;
                    z5 = ((i4 & 3670016) != 1048576) | ((i4 & 29360128) != 8388608);
                    objP2 = b33Var2.P();
                    if (!z5 || objP2 == zh0Var) {
                        objP2 = new jr2(f13Var2, h13Var, (byte) 6);
                        b33Var2.k0(objP2);
                    }
                    a(fc5Var, ai6Var, z, (h13) objP2, b33Var2, (i4 >> 6) & 1022);
                    b33Var2.q(true);
                    if (u15Var == null) {
                        b33Var2.b0(-1856535105);
                        g0(u15Var, z2, rw.Y(-1600189563, new c03(fc5Var, bqVar, ai6Var, z, h13Var2), b33Var2), rw.Y(1240452452, new mz2(ai6Var, th6Var), b33Var2), b33Var2, ((i4 >> 27) & 14) | 3456 | ((i4 >> 12) & 112));
                        b33Var2.q(false);
                    } else {
                        b33Var2.b0(-1856343215);
                        y76.b(Boolean.valueOf(z2), null, null, null, "titleButtons", null, rw.Y(-903838959, new cv((byte) 1, ai6Var, th6Var, fc5Var, bqVar, h13Var2, z), b33Var2), b33Var2, (i6 & 14) | 1597440, 46);
                        b33Var2 = b33Var2;
                        b33Var2.q(false);
                    }
                    b33Var2.q(true);
                    b33Var2.q(true);
                } else {
                    CharSequence charSequence2 = wc5Var2 != null ? wc5Var2.c : null;
                    if (charSequence2 != null && !rp8.e0(charSequence2)) {
                        b33Var2.b0(-370266414);
                        z69.b(String.valueOf(wc5Var2 != null ? wc5Var2.c : null), null, ai6Var.d, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(i89.b)).l, b33Var2, 0, 24960, 110586);
                        u06.x(il5Var3, 4.0f, b33Var2, false);
                    }
                    ll5 ll5VarH3 = l68.h(l68.f(il5Var3, 1.0f), !z ? 48.0f : 52.0f);
                    wc5 wc5Var32 = wc5Var2;
                    el7 el7VarA2 = cl7.a(rw.c, t.t0, b33Var2, 48);
                    int iHashCode22 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM22 = b33Var2.m();
                    ll5 ll5VarB22 = bi1.B(b33Var2, ll5VarH3);
                    b33Var2.e0();
                    if (b33Var2.T) {
                    }
                    nl8.B(b33Var2, ne1Var3, el7VarA2);
                    nl8.B(b33Var2, ne1Var4, sb6VarM22);
                    fo0.t(iHashCode22, b33Var2, ne1Var5, b33Var2);
                    nl8.B(b33Var2, ne1Var6, ll5VarB22);
                    if (u15Var == null) {
                    }
                    if (u15Var != null) {
                    }
                    r0.q(r8);
                    ll5 ll5VarJ02 = rr5.j0(new e84(1.0f, true).c(il5Var), 0.0f, 0.0f, 12.0f, 0.0f, 11);
                    ka1 ka1VarA22 = ia1.a(vsVar, lb0Var, r0, r8);
                    int iHashCode42 = Long.hashCode(r0.U);
                    sb6 sb6VarM42 = r0.m();
                    ll5 ll5VarB42 = bi1.B(r0, ll5VarJ02);
                    r0.e0();
                    if (r0.T) {
                    }
                    nl8.B(r0, ne1Var3, ka1VarA22);
                    nl8.B(r0, ne1Var2, sb6VarM42);
                    fo0.t(iHashCode42, r0, ne1Var5, r0);
                    nl8.B(r0, ne1Var, ll5VarB42);
                    if (wc5Var != null) {
                        string = charSequence.toString();
                    }
                    if (string == null) {
                    }
                    String str2 = string;
                    objP = r0.P();
                    if (objP == zh0Var) {
                    }
                    f13Var2 = f13Var;
                    final wc5 wc5Var42 = wc5Var;
                    b33 b33Var62 = r0;
                    y76.b(str2, null, (h13) objP, null, "title", null, rw.Y(978276111, new y13() { // from class: f03
                        @Override // defpackage.y13
                        public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
                            b89 b89VarA;
                            String str22 = (String) obj2;
                            lf1 lf1Var2 = (lf1) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            ((in) obj).getClass();
                            str22.getClass();
                            if ((iIntValue & 48) == 0) {
                                iIntValue |= ((b33) lf1Var2).g(str22) ? 32 : 16;
                            }
                            b33 b33Var7 = (b33) lf1Var2;
                            if (b33Var7.S(iIntValue & 1, (iIntValue & 145) != 144)) {
                                if (z) {
                                    b33Var7.b0(-474491119);
                                    b89VarA = b89.a(((dh9) b33Var7.k(i89.b)).b, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
                                } else {
                                    b33Var7.b0(-474489603);
                                    b89VarA = ((dh9) b33Var7.k(i89.b)).h;
                                }
                                b33Var7.q(false);
                                b89 b89Var = b89VarA;
                                long j2 = ai6Var.a;
                                ll5 ll5VarJ = z8 ? il5.b : st3.j(22);
                                Object objP9 = b33Var7.P();
                                Object obj5 = kf1.a;
                                if (objP9 == obj5) {
                                    objP9 = fo0.h(b33Var7);
                                }
                                aq5 aq5Var = (aq5) objP9;
                                z83 z83Var2 = z83Var;
                                boolean zI = b33Var7.i(z83Var2);
                                Context context2 = context;
                                boolean zI2 = zI | b33Var7.i(context2) | ((iIntValue & 112) == 32);
                                Object objP10 = b33Var7.P();
                                if (zI2 || objP10 == obj5) {
                                    objP10 = new eb(z83Var2, context2, str22);
                                    b33Var7.k0(objP10);
                                }
                                f13 f13Var3 = (f13) objP10;
                                Object obj6 = wc5Var42;
                                boolean zI3 = b33Var7.i(obj6);
                                Object obj7 = f13Var2;
                                boolean zG = zI3 | b33Var7.g(obj7);
                                Object obj8 = h13Var;
                                boolean zG2 = zG | b33Var7.g(obj8);
                                Object objP11 = b33Var7.P();
                                if (zG2 || objP11 == obj5) {
                                    objP11 = new eb(obj6, obj7, obj8, (byte) 18);
                                    b33Var7.k0(objP11);
                                }
                                z69.b(str22, eh9.a0(ll5VarJ, aq5Var, null, false, null, null, f13Var3, (f13) objP11, 444), j2, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var7, (iIntValue >> 3) & 14, 24960, 110584);
                            } else {
                                b33Var7.V();
                            }
                            return dj9.a;
                        }
                    }, r0), b33Var62, 1597824, 42);
                    b33Var2 = b33Var62;
                    if ((i4 & 29360128) != 8388608) {
                    }
                    z5 = ((i4 & 3670016) != 1048576) | ((i4 & 29360128) != 8388608);
                    objP2 = b33Var2.P();
                    if (!z5) {
                        objP2 = new jr2(f13Var2, h13Var, (byte) 6);
                        b33Var2.k0(objP2);
                        a(fc5Var, ai6Var, z, (h13) objP2, b33Var2, (i4 >> 6) & 1022);
                        b33Var2.q(true);
                        if (u15Var == null) {
                        }
                        b33Var2.q(true);
                        b33Var2.q(true);
                    }
                }
            } else {
                pj8Var = pj8VarV12;
            }
            final boolean z82 = z7;
            if (b33Var2.k(jg1.o) != y64.Y) {
            }
            il5 il5Var22 = il5.b;
            zh0 zh0Var2 = kf1.a;
            if (u15Var != null) {
            }
            ll5 ll5VarC22 = rr5.h0(l68.f(il5Var22, 1.0f), 20.0f, 0.0f, 2).c(ll5VarA);
            vs vsVar2 = rw.e;
            lb0 lb0Var2 = t.v0;
            ka1 ka1VarA3 = ia1.a(vsVar2, lb0Var2, b33Var2, 0);
            int iHashCode5 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM5 = b33Var2.m();
            ll5 ll5VarB5 = bi1.B(b33Var2, ll5VarC22);
            ff1.l.getClass();
            b33Var2.e0();
            z3 = b33Var2.T;
            do3 do3Var2 = p74.W0;
            if (z3) {
            }
            ne1 ne1Var32 = t.O0;
            nl8.B(b33Var2, ne1Var32, ka1VarA3);
            ne1 ne1Var42 = t.N0;
            nl8.B(b33Var2, ne1Var42, sb6VarM5);
            Integer numValueOf2 = Integer.valueOf(iHashCode5);
            ne1 ne1Var52 = t.P0;
            nl8.B(b33Var2, ne1Var52, numValueOf2);
            nl8.y(b33Var2);
            ne1 ne1Var62 = t.M0;
            nl8.B(b33Var2, ne1Var62, ll5VarB5);
            il5 il5Var32 = il5Var22;
            int i62 = i3 >> 15;
            byte b22 = 6;
            boolean z132 = z9;
            sg0.q(rr5.j0(il5Var22, 0.0f, 0.0f, 0.0f, 6.0f, 7), h13Var, b33Var2, (i62 & 112) | 6, 0);
            if (z) {
            }
        } else {
            b33Var2.V();
        }
        zb7 zb7VarU = b33Var2.u();
        if (zb7VarU != null) {
            final f13 f13Var3 = f13Var2;
            zb7VarU.d = new v13() { // from class: d03
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    tt3.f0(th6Var, bqVar, fc5Var, ai6Var, z, z2, h13Var, f13Var3, h13Var2, u15Var, (lf1) obj, o42.t0(i2 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void g(ce1 ce1Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-967783127);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            mp2 mp2Var = l68.c;
            b85 b85VarC = de0.c(t.n0, false);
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
            nl8.B(b33Var, t.O0, b85VarC);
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
            zb7VarU.d = new xh2(ce1Var, i2, (byte) 5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v15, types: [ce1] */
    public static final void g0(u15 u15Var, boolean z, ce1 ce1Var, ce1 ce1Var2, lf1 lf1Var, int i2) {
        int i3;
        ce1 ce1Var3;
        byte b2;
        ce1 ce1Var4 = ce1Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1778162247);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(u15Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.i(ce1Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.i(ce1Var4) ? 2048 : 1024;
        }
        byte b3 = 0;
        byte b4 = 1;
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z2 || objP == zh0Var) {
                objP = o98.b(new nz2(u15Var, b3));
                b33Var.k0(objP);
            }
            pj8 pj8Var = (pj8) objP;
            boolean z3 = i4 == 4;
            Object objP2 = b33Var.P();
            if (z3 || objP2 == zh0Var) {
                objP2 = o98.b(new nz2(u15Var, b4));
                b33Var.k0(objP2);
            }
            pj8 pj8Var2 = (pj8) objP2;
            boolean zG = ((i3 & 112) == 32) | b33Var.g(pj8Var2) | b33Var.g(pj8Var);
            Object objP3 = b33Var.P();
            if (zG || objP3 == zh0Var) {
                objP3 = new d13(z, pj8Var2, pj8Var);
                b33Var.k0(objP3);
            }
            b85 b85Var = (b85) objP3;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            il5 il5Var = il5.b;
            ll5 ll5VarB = bi1.B(b33Var, il5Var);
            ff1.l.getClass();
            b33Var.e0();
            boolean z4 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z4) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85Var);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            boolean z5 = i4 == 4;
            Object objP4 = b33Var.P();
            if (z5 || objP4 == zh0Var) {
                objP4 = new oz2(u15Var, (byte) 0);
                b33Var.k0(objP4);
            }
            ll5 ll5VarC = yd5.C(il5Var, (h13) objP4);
            boolean z6 = i4 == 4;
            Object objP5 = b33Var.P();
            if (z6 || objP5 == zh0Var) {
                b2 = 2;
                objP5 = new nz2(u15Var, b2);
                b33Var.k0(objP5);
            } else {
                b2 = 2;
            }
            f13 f13Var = (f13) objP5;
            ll5VarC.getClass();
            f13Var.getClass();
            int i5 = i3;
            wv3 wv3Var = new wv3(f13Var, b2);
            dj9 dj9Var = dj9.a;
            ll5 ll5VarB2 = xt8.b(ll5VarC, dj9Var, wv3Var);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarB2);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            byte b5 = 1;
            um2.p((i5 >> 6) & 14, ce1Var, b33Var, true);
            boolean z7 = i4 == 4;
            Object objP6 = b33Var.P();
            if (z7 || objP6 == zh0Var) {
                objP6 = new oz2(u15Var, b5);
                b33Var.k0(objP6);
            }
            ll5 ll5VarC2 = yd5.C(il5Var, (h13) objP6);
            boolean z8 = i4 == 4;
            Object objP7 = b33Var.P();
            if (z8 || objP7 == zh0Var) {
                objP7 = new nz2(u15Var, (byte) 3);
                b33Var.k0(objP7);
            }
            f13 f13Var2 = (f13) objP7;
            ll5VarC2.getClass();
            f13Var2.getClass();
            ll5 ll5VarB4 = xt8.b(ll5VarC2, dj9Var, new wv3(f13Var2, (byte) 2));
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB5 = bi1.B(b33Var, ll5VarB4);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB5);
            ?? r4 = ce1Var2;
            r4.l(b33Var, Integer.valueOf((i5 >> 9) & 14));
            b33Var.q(true);
            b33Var.q(true);
            ce1Var3 = r4;
        } else {
            b33Var.V();
            ce1Var3 = ce1Var4;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q11((Object) u15Var, z, (Object) ce1Var, (Object) ce1Var3, i2, (byte) 2);
        }
    }

    public static final void h(v05 v05Var, long j2, lf1 lf1Var, int i2) {
        v05 v05Var2;
        b33 b33Var;
        zq5 zq5Var;
        Object[] objArr;
        zq5 zq5Var2;
        Object obj;
        zq5 zq5Var3;
        int i3;
        zq5 zq5Var4;
        boolean z;
        v05Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(597898215);
        int i4 = i2 | (b33Var2.g(v05Var) ? 4 : 2) | (b33Var2.f(j2) ? 32 : 16);
        if (b33Var2.S(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) b33Var2.k(ch.b);
            String str = v05Var.a.a;
            boolean zG = b33Var2.g(str);
            Object objP = b33Var2.P();
            Object obj2 = kf1.a;
            if (zG || objP == obj2) {
                vz0 vz0Var = vz0.a;
                objP = vz0.e(context, str);
                b33Var2.k0(objP);
            }
            rb8 rb8Var = (rb8) objP;
            sj8 sj8Var = rb8Var.b;
            zq5 zq5VarM = m52.m(sj8Var, sj8Var.getValue(), b33Var2, 0, 0);
            sj8 sj8Var2 = rb8Var.c;
            zq5 zq5VarM2 = m52.m(sj8Var2, sj8Var2.getValue(), b33Var2, 0, 0);
            long jV = s55.v(v05Var.b.i, b33Var2, 0);
            r02 r02Var = (r02) b33Var2.k(jg1.i);
            boolean zG2 = b33Var2.g(str);
            Object objP2 = b33Var2.P();
            Object obj3 = null;
            if (zG2 || objP2 == obj2) {
                objP2 = n62.N(null);
                b33Var2.k0(objP2);
            }
            zq5 zq5Var5 = (zq5) objP2;
            String[] strArr = {un9.i(R.string.chord_interlude, b33Var2), un9.i(R.string.chord_intro, b33Var2), un9.i(R.string.chord_outro, b33Var2), un9.i(R.string.chord_music, b33Var2), un9.i(R.string.chord_reff, b33Var2)};
            boolean zG3 = b33Var2.g(str);
            Object objP3 = b33Var2.P();
            if (zG3 || objP3 == obj2) {
                objP3 = n62.N(null);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var6 = (zq5) objP3;
            Object[] objArr2 = {v05Var, (ty0) zq5VarM.getValue(), (z11) zq5VarM2.getValue(), Long.valueOf(j2), new p81(jV), r02Var};
            int i5 = i4 & 14;
            boolean zG4 = b33Var2.g(zq5VarM) | b33Var2.g(zq5Var6) | (i5 == 4) | b33Var2.g(zq5VarM2) | ((i4 & 112) == 32) | b33Var2.f(jV) | b33Var2.g(r02Var) | b33Var2.i(strArr) | b33Var2.g(zq5Var5);
            Object objP4 = b33Var2.P();
            if (zG4 || objP4 == obj2) {
                zq5Var = zq5VarM2;
                objArr = objArr2;
                zq5Var2 = zq5Var6;
                obj = obj2;
                zq5Var3 = zq5Var5;
                i3 = i5;
                zq5Var4 = zq5VarM;
                Object c01Var = new c01(zq5Var2, zq5Var4, v05Var, j2, jV, r02Var, strArr, zq5Var, zq5Var3, null);
                v05Var2 = v05Var;
                b33Var2.k0(c01Var);
                objP4 = c01Var;
            } else {
                objArr = objArr2;
                zq5Var2 = zq5Var6;
                zq5Var = zq5VarM2;
                obj = obj2;
                zq5Var3 = zq5Var5;
                v05Var2 = v05Var;
                i3 = i5;
                zq5Var4 = zq5VarM;
            }
            mj7.Z(objArr, (v13) objP4, b33Var2);
            g76 g76Var = (g76) zq5Var2.getValue();
            if (g76Var != null) {
                if (g76Var.X != v05Var2) {
                    g76Var = null;
                }
                if (g76Var != null) {
                    obj3 = (f01) g76Var.Y;
                }
            }
            Object obj4 = obj3;
            boolean zI = b33Var2.i(obj4) | (i3 == 4);
            Object objP5 = b33Var2.P();
            Object obj5 = obj;
            if (zI || objP5 == obj5) {
                objP5 = new r4(v05Var2, obj4, (byte) 22);
                b33Var2.k0(objP5);
            }
            mj7.e0((f13) objP5, b33Var2);
            z01 z01Var = (z01) zq5Var3.getValue();
            ty0 ty0Var = (ty0) zq5Var4.getValue();
            if (z01Var == null || ty0Var == null) {
                b33Var = b33Var2;
                z = false;
                b33Var.b0(758334523);
            } else {
                b33Var2.b0(-945370750);
                c21 c21Var = new c21(ty0Var, (z11) zq5Var.getValue());
                boolean zG5 = b33Var2.g(zq5Var3);
                Object objP6 = b33Var2.P();
                if (zG5 || objP6 == obj5) {
                    objP6 = new za0(zq5Var3, (byte) 3);
                    b33Var2.k0(objP6);
                }
                b33Var = b33Var2;
                r55.e(rb8Var, c21Var, z01Var, (f13) objP6, b33Var, 72);
                z = false;
            }
            b33Var.q(z);
        } else {
            v05Var2 = v05Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jh(v05Var2, j2, i2, (byte) 1);
        }
    }

    public static final void h0(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        lt2 lt2VarR;
        boolean z;
        wp7 wp7Var2 = wp7Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(680022694);
        int i3 = i2 | (b33Var2.i(wp7Var2) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            bq bqVar = wp7Var2.a;
            pj8 pj8VarV1 = bqVar.e.v1(ce4.B, b33Var2, 0);
            pj8 pj8VarV12 = bqVar.e.v1(ce4.D, b33Var2, 0);
            Object objP = b33Var2.P();
            hc9 hc9Var = hc9.Z;
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(hc9Var);
                b33Var2.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            boolean zE = b33Var2.e(((hc9) zq5Var.getValue()).ordinal()) | b33Var2.e(((Number) pj8VarV1.getValue()).intValue()) | b33Var2.h(((Boolean) pj8VarV12.getValue()).booleanValue());
            Object objP2 = b33Var2.P();
            if (zE || objP2 == zh0Var) {
                final int iB = v62.B(((Number) pj8VarV1.getValue()).intValue(), 1, 100);
                vb8 vb8VarA = bqVar.a().A();
                if (((hc9) zq5Var.getValue()) == hc9Var) {
                    lt2VarR = t32.r(vb8VarA.a, new String[]{"song"}, new hd0(!((Boolean) pj8VarV12.getValue()).booleanValue(), iB));
                } else {
                    final long jCurrentTimeMillis = System.currentTimeMillis() - ((hc9) zq5Var.getValue()).Y;
                    final boolean z2 = !((Boolean) pj8VarV12.getValue()).booleanValue();
                    lt2VarR = t32.r(vb8VarA.a, new String[]{"play_event", "song"}, new h13() { // from class: sb8
                        @Override // defpackage.h13
                        public final Object b(Object obj) throws Exception {
                            int i4;
                            int i5;
                            Integer numValueOf;
                            long j2 = jCurrentTimeMillis;
                            boolean z3 = z2;
                            int i6 = iB;
                            pm7 pm7Var = (pm7) obj;
                            pm7Var.getClass();
                            rm7 rm7VarZ0 = pm7Var.z0("SELECT song.*, SUM(play_event.playedMs) AS periodMs FROM play_event JOIN song ON song.id = play_event.songId WHERE play_event.startedAt >= ? AND song.blocked = 0 AND (? OR song.isVideo = 0) GROUP BY play_event.songId ORDER BY periodMs DESC LIMIT ?");
                            try {
                                rm7VarZ0.g(1, j2);
                                rm7VarZ0.g(2, z3 ? 1L : 0L);
                                rm7VarZ0.g(3, i6);
                                int iD = d6.D(rm7VarZ0, "id");
                                int iD2 = d6.D(rm7VarZ0, "title");
                                int iD3 = d6.D(rm7VarZ0, "artistNames");
                                int iD4 = d6.D(rm7VarZ0, "artistIds");
                                int iD5 = d6.D(rm7VarZ0, "albumId");
                                int iD6 = d6.D(rm7VarZ0, "albumTitle");
                                int iD7 = d6.D(rm7VarZ0, "durationSec");
                                int iD8 = d6.D(rm7VarZ0, "thumbnailUrl");
                                int iD9 = d6.D(rm7VarZ0, "explicit");
                                int iD10 = d6.D(rm7VarZ0, "isVideo");
                                int iD11 = d6.D(rm7VarZ0, "likedAt");
                                int iD12 = d6.D(rm7VarZ0, "addedAt");
                                int iD13 = d6.D(rm7VarZ0, "playCount");
                                int iD14 = d6.D(rm7VarZ0, "totalPlayMs");
                                int iD15 = d6.D(rm7VarZ0, "lastPlayedAt");
                                int iD16 = d6.D(rm7VarZ0, "localUri");
                                int iD17 = d6.D(rm7VarZ0, "blocked");
                                int iD18 = d6.D(rm7VarZ0, "uploaded");
                                int iD19 = d6.D(rm7VarZ0, "episode");
                                int iD20 = d6.D(rm7VarZ0, "periodMs");
                                int i7 = iD14;
                                ArrayList arrayList = new ArrayList();
                                while (rm7VarZ0.u0()) {
                                    int i8 = iD13;
                                    ArrayList arrayList2 = arrayList;
                                    long j3 = rm7VarZ0.getLong(iD20);
                                    String strX = rm7VarZ0.X(iD);
                                    String strX2 = rm7VarZ0.X(iD2);
                                    String strX3 = rm7VarZ0.X(iD3);
                                    String strX4 = rm7VarZ0.X(iD4);
                                    String strX5 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                                    String strX6 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                                    if (rm7VarZ0.isNull(iD7)) {
                                        i4 = iD;
                                        i5 = iD2;
                                        numValueOf = null;
                                    } else {
                                        i4 = iD;
                                        i5 = iD2;
                                        numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                                    }
                                    String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                                    boolean z4 = ((int) rm7VarZ0.getLong(iD9)) != 0;
                                    int i9 = iD3;
                                    boolean z5 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                                    Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                                    Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                                    int i10 = (int) rm7VarZ0.getLong(i8);
                                    int i11 = i7;
                                    long j4 = rm7VarZ0.getLong(i11);
                                    int i12 = iD15;
                                    Long lValueOf3 = rm7VarZ0.isNull(i12) ? null : Long.valueOf(rm7VarZ0.getLong(i12));
                                    iD15 = i12;
                                    int i13 = iD16;
                                    String strX8 = rm7VarZ0.isNull(i13) ? null : rm7VarZ0.X(i13);
                                    iD16 = i13;
                                    int i14 = iD17;
                                    int i15 = iD18;
                                    int i16 = iD4;
                                    int i17 = iD19;
                                    arrayList2.add(new g67(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z4, z5, lValueOf, lValueOf2, i10, j4, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i14)) != 0, ((int) rm7VarZ0.getLong(i15)) != 0, ((int) rm7VarZ0.getLong(i17)) != 0), j3));
                                    arrayList = arrayList2;
                                    iD13 = i8;
                                    iD = i4;
                                    iD2 = i5;
                                    i7 = i11;
                                    iD17 = i14;
                                    iD4 = i16;
                                    iD18 = i15;
                                    iD19 = i17;
                                    iD3 = i9;
                                }
                                return arrayList;
                            } finally {
                                rm7VarZ0.close();
                            }
                        }
                    });
                }
                objP2 = lt2VarR;
                b33Var2.k0(objP2);
            }
            ArrayList arrayList = null;
            zq5 zq5VarM = m52.m((js2) objP2, null, b33Var2, 48, 6);
            boolean zG = b33Var2.g((List) zq5VarM.getValue());
            Object objP3 = b33Var2.P();
            if (zG || objP3 == zh0Var) {
                List list = (List) zq5VarM.getValue();
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
                    int i4 = 0;
                    for (Object obj : list) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            r55.l0();
                            throw null;
                        }
                        xb8 xb8Var = ((g67) obj).a;
                        arrayList2.add(new rk4(xb8Var.a, xb8Var, 0, Integer.valueOf(i5), 4));
                        i4 = i5;
                    }
                    arrayList = arrayList2;
                }
                b33Var2.k0(arrayList);
                objP3 = arrayList;
            }
            List list2 = (List) objP3;
            String strJ = un9.j(R.string.library_my_top, new Object[]{Integer.valueOf(v62.B(((Number) pj8VarV1.getValue()).intValue(), 1, 100))}, b33Var2);
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP4);
            }
            zq5 zq5Var2 = (zq5) objP4;
            List list3 = list2 == null ? ge2.X : list2;
            ArrayList arrayList3 = new ArrayList(j81.r0(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList3.add(((rk4) it.next()).b);
            }
            int i6 = i3 & 14;
            dt1.C(wp7Var, strJ, list2, strJ, un9.i(R.string.playlists_empty_top, b33Var2), null, null, null, rw.Y(437440879, new m71(wp7Var, strJ, arrayList3, zq5Var2, (byte) 0), b33Var2), rw.Y(1752917798, new o71(zq5Var, (byte) 0), b33Var2), true, null, null, null, null, null, null, null, null, false, false, false, false, null, b33Var2, 905969672 | i6, 6, 0, 16775392);
            b33Var = b33Var2;
            if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                b33Var.b0(666830410);
                Object objP5 = b33Var.P();
                if (objP5 == zh0Var) {
                    objP5 = new za0(zq5Var2, (byte) 12);
                    b33Var.k0(objP5);
                }
                wp7Var2 = wp7Var;
                d6.d(wp7Var2, e56.Y, strJ, arrayList3, (f13) objP5, b33Var, 24632 | i6);
                z = false;
            } else {
                z = false;
                wp7Var2 = wp7Var;
                b33Var.b0(-803028420);
            }
            b33Var.q(z);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var2, i2, (byte) 11);
        }
    }

    public static final void i(int i2, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-131541544);
        if (b33Var.S(i2 & 1, i2 != 0)) {
            Context context = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new c86(System.currentTimeMillis());
                b33Var.k0(objP);
            }
            c86 c86Var = (c86) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new j9(c86Var, null, (byte) 21);
                b33Var.k0(objP2);
            }
            mj7.W(b33Var, (v13) objP2, dj9.a);
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = m15.a(context, "inter");
                b33Var.k0(objP3);
            }
            aw2 aw2Var = (aw2) objP3;
            boolean zF = b33Var.f(c86Var.h());
            Object objP4 = b33Var.P();
            if (zF || objP4 == zh0Var) {
                objP4 = DateFormat.getTimeFormat(context).format(new Date(c86Var.h()));
                b33Var.k0(objP4);
            }
            String str = (String) objP4;
            boolean zF2 = b33Var.f(c86Var.h());
            Object objP5 = b33Var.P();
            if (zF2 || objP5 == zh0Var) {
                objP5 = DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEEdMMMM"), c86Var.h()).toString();
                b33Var.k0(objP5);
            }
            String str2 = (String) objP5;
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 18.0f, 0.0f, 0.0f, 13);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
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
            fi3.a(o15.k, null, l68.m(il5Var, 20.0f), p81.c(-4294967296L, 0.85f), b33Var, 3504, 0);
            d6.j(b33Var, l68.h(il5Var, 6.0f));
            g08 g08Var = new g08(4611686018427387904L, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(2.0f) & 4294967295L), 18.0f);
            z69.b(str2, null, p81.c(-4294967296L, 0.9f), 0L, null, 0L, null, 0L, 0, false, 0, 0, new b89(0L, hk8.h(19), ax2.k0, aw2Var, 0L, g08Var, 0, 0L, null, 16768985), b33Var, 384, 12582912, 131066);
            str.getClass();
            z69.b(str, null, -4294967296L, 0L, null, 0L, null, 0L, 0, false, 1, 0, new b89(0L, hk8.h(96), ax2.l0, aw2Var, hk8.h(-3), g08Var, 0, 0L, null, 16768857), b33Var, 384, 12607488, 114682);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new o84(i2, (byte) 15);
        }
    }

    public static final void i0(th6 th6Var, ai6 ai6Var, boolean z, lf1 lf1Var, int i2) {
        vm vmVar;
        long j2;
        float f2;
        float f3;
        String str;
        hl3 hl3VarK;
        final ai6 ai6Var2 = ai6Var;
        final boolean z2 = z;
        bf3 bf3Var = oz.z;
        long j3 = ai6Var2.a;
        long j4 = ai6Var2.b;
        long j5 = ai6Var2.d;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-622655765);
        int i3 = i2 | (b33Var.i(th6Var) ? 4 : 2) | (b33Var.g(ai6Var2) ? 32 : 16) | (b33Var.h(z2) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            th6Var.getClass();
            boolean z3 = th6Var.i.h() == 4;
            b86 b86Var = th6Var.n;
            boolean z4 = z3;
            vm vmVarA = w58.a(((Boolean) th6Var.m.getValue()).booleanValue() ? j5 : j4, rw.h0(200, 0, null, 6), "shuffle", b33Var, 432, 8);
            vm vmVarA2 = w58.a(b86Var.h() == 0 ? j4 : j5, rw.h0(200, 0, null, 6), "repeat", b33Var, 432, 8);
            boolean z5 = ((Boolean) th6Var.t.getValue()).booleanValue() || th6Var.m() > 3000;
            boolean zBooleanValue = ((Boolean) th6Var.s.getValue()).booleanValue();
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF);
            ff1.l.getClass();
            b33Var.e0();
            boolean z6 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z6) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            if (z) {
                vmVar = vmVarA2;
                b33Var.b0(1508579053);
                b33Var.q(false);
            } else {
                b33Var.b0(1508429137);
                vmVar = vmVarA2;
                de0.a(bi1.h(l68.h(rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2), 1.0f), ai6Var2.c, bf3Var), b33Var, 0);
                u06.x(il5Var, 8.0f, b33Var, false);
            }
            ll5 ll5VarH = l68.h(rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2), z ? 72.0f : 76.0f);
            el7 el7VarA = cl7.a(rw.i, t.t0, b33Var, 54);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            hl3 hl3VarX = l80.X();
            String strI = un9.i(R.string.shuffle, b33Var);
            long j6 = ((p81) vmVarA.getValue()).a;
            int i4 = i3 & 14;
            boolean z7 = i4 == 4 || b33Var.i(th6Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z7 || objP == zh0Var) {
                j2 = j6;
                objP = new gr(th6Var, (byte) 2);
                b33Var.k0(objP);
            } else {
                j2 = j6;
            }
            boolean z8 = z5;
            j0(hl3VarX, strI, j2, 26.0f, 48.0f, 0.92f, (f13) objP, b33Var, 224256);
            hl3 hl3VarV = l80.V();
            String strI2 = un9.i(R.string.look_previous, b33Var);
            long jC = p81.c(j3, z8 ? 1.0f : 0.38f);
            float f4 = z ? 42.0f : 34.0f;
            if (z) {
                f2 = f4;
                f3 = 64.0f;
            } else {
                f2 = f4;
                f3 = 48.0f;
            }
            float f5 = z ? 0.86f : 0.92f;
            boolean z9 = i4 == 4 || b33Var.i(th6Var);
            Object objP2 = b33Var.P();
            if (z9 || objP2 == zh0Var) {
                str = strI2;
                objP2 = new gr(th6Var, (byte) 3);
                b33Var.k0(objP2);
            } else {
                str = strI2;
            }
            j0(hl3VarV, str, jC, f2, f3, f5, (f13) objP2, b33Var, 0);
            if (!z4) {
                hl3VarK = th6Var.e() ? l80.K(tq1.h, "pause") : l80.U();
            } else if (di3.b() != gi3.Z || (hl3VarK = n62.x("replay")) == null) {
                hl3VarK = tq1.s;
            }
            hl3 hl3Var = hl3VarK;
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP3;
            ll5 ll5VarC = rr5.B(k02.N(l68.m(il5Var, z ? 72.0f : 76.0f), aq5Var, z ? 0.88f : 0.92f, 0.0f, b33Var, 48, 4), z ? hk7.a : hk7.b(16.0f)).c(z ? il5Var : bi1.h(il5Var, j5, bf3Var));
            xi7 xi7VarA = li7.a(false, 0.0f, 0L, null, 255);
            boolean z10 = i4 == 4 || b33Var.i(th6Var);
            Object objP4 = b33Var.P();
            if (z10 || objP4 == zh0Var) {
                objP4 = new gr(th6Var, (byte) 4);
                b33Var.k0(objP4);
            }
            ll5 ll5VarY = eh9.Y(ll5VarC, aq5Var, xi7VarA, false, null, null, (f13) objP4, 28);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarY);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            Object objP5 = b33Var.P();
            if (objP5 == zh0Var) {
                objP5 = new ah2((byte) 19);
                b33Var.k0(objP5);
            }
            ai6Var2 = ai6Var;
            z2 = z;
            y76.b(hl3Var, null, (h13) objP5, null, "play", null, rw.Y(1925726418, new y13() { // from class: a03
                @Override // defpackage.y13
                public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
                    hl3 hl3Var2 = (hl3) obj2;
                    lf1 lf1Var2 = (lf1) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((in) obj).getClass();
                    hl3Var2.getClass();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= ((b33) lf1Var2).g(hl3Var2) ? 32 : 16;
                    }
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 145) != 144)) {
                        String strI3 = un9.i(R.string.look_play_pause, b33Var2);
                        boolean z11 = z2;
                        ai6 ai6Var3 = ai6Var2;
                        fi3.a(hl3Var2, strI3, l68.m(il5.b, z11 ? 56.0f : 38.0f), z11 ? ai6Var3.a : ai6Var3.e, b33Var2, (iIntValue >> 3) & 14, 0);
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, 1597824, 42);
            b33Var.q(true);
            hl3 hl3VarR = l80.R();
            String strI3 = un9.i(R.string.look_next, b33Var);
            long jC2 = p81.c(j3, zBooleanValue ? 1.0f : 0.38f);
            float f6 = z2 ? 42.0f : 34.0f;
            float f7 = z2 ? 64.0f : 48.0f;
            float f8 = z2 ? 0.86f : 0.92f;
            boolean z11 = i4 == 4 || b33Var.i(th6Var);
            Object objP6 = b33Var.P();
            if (z11 || objP6 == zh0Var) {
                objP6 = new gr(th6Var, (byte) 5);
                b33Var.k0(objP6);
            }
            j0(hl3VarR, strI3, jC2, f6, f7, f8, (f13) objP6, b33Var, 0);
            hl3 hl3VarK2 = b86Var.h() == 1 ? di3.b() == gi3.Y ? tq1.m : l80.K(tq1.m, "repeat_one") : l80.K(tq1.l, "repeat");
            String strI4 = un9.i(R.string.look_repeat, b33Var);
            long j7 = ((p81) vmVar.getValue()).a;
            boolean z12 = i4 == 4 || b33Var.i(th6Var);
            Object objP7 = b33Var.P();
            if (z12 || objP7 == zh0Var) {
                objP7 = new gr(th6Var, (byte) 6);
                b33Var.k0(objP7);
            }
            j0(hl3VarK2, strI4, j7, 26.0f, 48.0f, 0.92f, (f13) objP7, b33Var, 224256);
            b33Var = b33Var;
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new je((Object) th6Var, (Object) ai6Var2, z2, i2, (byte) 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(wp7 wp7Var, String str, ArrayList arrayList, String str2, String str3, f13 f13Var, boolean z, lf1 lf1Var, int i2, int i3) {
        boolean z2;
        int i4;
        boolean z3;
        zb7 zb7VarU;
        boolean z4;
        String strConcat;
        int i5;
        boolean z5;
        Object obj;
        Context context;
        String str4;
        int i6;
        Object obj2;
        String str5;
        wp7 wp7Var2 = wp7Var;
        th6 th6Var = wp7Var2.b;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-674370421);
        int i7 = i2 | (b33Var.i(wp7Var2) ? 4 : 2) | (b33Var.g(str) ? 32 : 16) | (b33Var.g(arrayList) ? 256 : 128) | (b33Var.g(str2) ? 2048 : 1024) | (b33Var.g(str3) ? 16384 : 8192);
        int i8 = i3 & 64;
        if (i8 == 0) {
            if ((i2 & 1572864) == 0) {
                z2 = z;
                i7 |= b33Var.h(z2) ? 1048576 : 524288;
            }
            i4 = i7;
            if (b33Var.S(i4 & 1, (599187 & i4) == 599186)) {
                b33Var.V();
                z3 = z2;
            } else {
                boolean z6 = i8 != 0 ? true : z2;
                Context context2 = (Context) b33Var.k(ch.b);
                Object objP = b33Var.P();
                Object obj3 = kf1.a;
                if (objP == obj3) {
                    objP = mj7.s0(b33Var);
                    b33Var.k0(objP);
                }
                im1 im1Var = (im1) objP;
                int i9 = i4 & 896;
                boolean z7 = i9 == 256;
                Object objP2 = b33Var.P();
                Object obj4 = objP2;
                if (z7 || objP2 == obj3) {
                    HashSet hashSet = new HashSet();
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj5 = arrayList.get(i10);
                        i10++;
                        hashSet.add(((xb8) obj5).a);
                    }
                    b33Var.k0(hashSet);
                    obj4 = hashSet;
                }
                HashSet hashSet2 = (HashSet) obj4;
                th6Var.getClass();
                hashSet2.getClass();
                fc5 fc5VarC = th6Var.c();
                boolean zContains = (fc5VarC == null || (str5 = fc5VarC.a) == null) ? false : hashSet2.contains(str5);
                boolean z8 = i9 == 256;
                Object objP3 = b33Var.P();
                if (z8 || objP3 == obj3) {
                    long jIntValue = 0;
                    int i11 = 0;
                    for (int size2 = arrayList.size(); i11 < size2; size2 = size2) {
                        Object obj6 = arrayList.get(i11);
                        i11++;
                        jIntValue += ((xb8) obj6).g != null ? r14.intValue() : 0;
                    }
                    objP3 = Long.valueOf(jIntValue);
                    b33Var.k0(objP3);
                }
                long jLongValue = ((Number) objP3).longValue();
                String strH = un9.h(R.plurals.library_n_songs, arrayList.size(), new Object[]{Integer.valueOf(arrayList.size())}, b33Var);
                if (!z6 || jLongValue <= 0) {
                    z4 = false;
                    b33Var.b0(1688522899);
                    b33Var.q(false);
                    strConcat = "";
                } else {
                    b33Var.b0(470109384);
                    String strR = y76.r(jLongValue);
                    if (strR == null) {
                        strR = "0:00";
                    }
                    strConcat = " • ".concat(strR);
                    z4 = false;
                    b33Var.q(false);
                }
                String strN = wl1.n(strH, strConcat);
                boolean z9 = (zContains && th6Var.e()) ? true : z4;
                boolean z10 = !arrayList.isEmpty();
                int i12 = i4 & 14;
                boolean zH = b33Var.h(zContains) | (i12 == 4 || b33Var.i(wp7Var2)) | b33Var.i(context2) | b33Var.i(im1Var) | (i9 == 256);
                int i13 = i4 & 7168;
                boolean z11 = zH | (i13 == 2048);
                Object objP4 = b33Var.P();
                if (z11 || objP4 == obj3) {
                    boolean z12 = zContains;
                    i5 = i9;
                    z5 = z9;
                    obj = obj3;
                    context = context2;
                    str4 = strN;
                    i6 = i13;
                    objP4 = new s71(z12, wp7Var2, context, im1Var, arrayList, str2, (byte) 0);
                    wp7Var2 = wp7Var2;
                    obj2 = im1Var;
                    b33Var.k0(objP4);
                } else {
                    context = context2;
                    obj2 = im1Var;
                    str4 = strN;
                    i5 = i9;
                    i6 = i13;
                    z5 = z9;
                    obj = obj3;
                }
                f13 f13Var2 = (f13) objP4;
                boolean zI = b33Var.i(context) | b33Var.i(obj2) | (i12 == 4 || b33Var.i(wp7Var2)) | (i5 == 256) | (i6 == 2048);
                Object objP5 = b33Var.P();
                if (zI || objP5 == obj) {
                    Object qhVar = new qh((Object) context, obj2, (Object) wp7Var2, (Object) arrayList, (Object) str2, (byte) 2);
                    b33Var.k0(qhVar);
                    objP5 = qhVar;
                }
                dt1.n(null, str, str4, z5, z10, f13Var2, (f13) objP5, f13Var, str3, null, null, null, null, null, b33Var, (i4 & 112) | 12582918 | ((i4 << 12) & 234881024), 0, 15872);
                z3 = z6;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new t71(wp7Var, str, arrayList, str2, str3, f13Var, z3, i2, i3);
                return;
            }
            return;
        }
        i7 |= 1572864;
        z2 = z;
        i4 = i7;
        if (b33Var.S(i4 & 1, (599187 & i4) == 599186)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void j0(final hl3 hl3Var, final String str, final long j2, final float f2, final float f3, final float f4, final f13 f13Var, lf1 lf1Var, final int i2) {
        float f5;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-249511817);
        int i3 = (b33Var.g(hl3Var) ? 4 : 2) | i2 | (b33Var.g(str) ? 32 : 16) | (b33Var.f(j2) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.d(f2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.d(f3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            f5 = f4;
            i3 |= b33Var.d(f5) ? 131072 : 65536;
        } else {
            f5 = f4;
        }
        int i4 = i3 | (b33Var.i(f13Var) ? 1048576 : 524288);
        if (b33Var.S(i4 & 1, (599187 & i4) != 599186)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            il5 il5Var = il5.b;
            ll5 ll5VarY = eh9.Y(rr5.B(k02.F(k02.N(l68.m(il5Var, f3), aq5Var, f5, 0.0f, b33Var, ((i4 >> 9) & 896) | 48, 4), aq5Var, b33Var, 48), hk7.a), aq5Var, li7.a(false, 0.0f, 0L, null, 254), false, null, null, f13Var, 28);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarY);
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
            nl8.B(b33Var, t.M0, ll5VarB);
            fi3.a(hl3Var, str, l68.m(il5Var, f2), j2, b33Var, (i4 & 126) | ((i4 << 3) & 7168), 0);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: p03
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    tt3.j0(hl3Var, str, j2, f2, f3, f4, f13Var, (lf1) obj, o42.t0(i2 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void k(hl3 hl3Var, float f2, boolean z, f13 f13Var, lf1 lf1Var, int i2) {
        float f3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1628299771);
        int i3 = (b33Var.g(hl3Var) ? 4 : 2) | i2;
        if ((i2 & 384) == 0) {
            i3 |= b33Var.h(z) ? 256 : 128;
        }
        int i4 = i3 | (b33Var.i(f13Var) ? 2048 : 1024);
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            il5 il5Var = il5.b;
            ll5 ll5VarZ = eh9.Z(rr5.B(l68.m(il5Var, 52.0f), hk7.a(50)), z, null, null, f13Var, 14);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarZ);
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
            nl8.B(b33Var, t.M0, ll5VarB);
            f3 = f2;
            fi3.a(hl3Var, null, l68.m(il5Var, f3), p81.c(-4294967296L, z ? 1.0f : 0.35f), b33Var, (i4 & 14) | 48, 0);
            b33Var.q(true);
        } else {
            f3 = f2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ix4(hl3Var, f3, z, f13Var, i2);
        }
    }

    public static final void k0(ll5 ll5Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(639419258);
        int i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            wp3 wp3VarP = k02.P("hint", b33Var, 0);
            up3 up3VarL = k02.l(wp3VarP, 0.0f, 1.0f, rw.J(rw.h0(2200, 0, ec2.c, 2), null, 0L, 6), "shimmer", b33Var, 29112, 0);
            up3 up3VarL2 = k02.l(wp3VarP, 0.0f, 1.0f, rw.J(rw.h0(1400, 0, null, 6), ve7.Y, 0L, 4), "bob", b33Var, 29112, 0);
            ll5 ll5VarJ0 = rr5.j0(ll5Var, 0.0f, 6.0f, 0.0f, 10.0f, 5);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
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
            String strI = un9.i(R.string.lyrics_lock_swipe, b33Var);
            b89 b89Var = new b89(0L, hk8.h(14), ax2.j0, null, 0L, null, 0, 0L, null, 16777209);
            boolean zG = b33Var.g(up3VarL);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                objP = new lq(up3VarL, (byte) 12);
                b33Var.k0(objP);
            }
            il5 il5Var = il5.b;
            z69.b(strI, yd5.C(il5Var, (h13) objP), -4294967296L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, 384, 12582912, 131064);
            b33Var = b33Var;
            d6.j(b33Var, l68.h(il5Var, 8.0f));
            boolean zG2 = b33Var.g(up3VarL2);
            Object objP2 = b33Var.P();
            if (zG2 || objP2 == zh0Var) {
                objP2 = new lq(up3VarL2, (byte) 13);
                b33Var.k0(objP2);
            }
            de0.a(bi1.h(rr5.B(l68.n(yd5.C(il5Var, (h13) objP2), 120.0f, 5.0f), hk7.a(50)), p81.c(-4294967296L, 0.8f), oz.z), b33Var, 0);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new z(ll5Var, i2, (byte) 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(final th6 th6Var, final bq bqVar, final fc5 fc5Var, final ai6 ai6Var, j78 j78Var, boolean z, final boolean z2, final boolean z3, final h13 h13Var, final f13 f13Var, final h13 h13Var2, final boolean z4, final f13 f13Var2, u15 u15Var, boolean z5, lf1 lf1Var, final int i2, final int i3, final int i4) {
        int i5;
        fc5 fc5Var2;
        int i6;
        h13 h13Var3;
        f13 f13Var3;
        int i7;
        int i8;
        int i9;
        int i10;
        j78 j78Var2;
        boolean z6;
        b33 b33Var;
        final u15 u15Var2;
        final boolean z7;
        zb7 zb7VarU;
        u15 u15Var3;
        boolean z8;
        th6 th6Var2;
        b33 b33Var2;
        long j2;
        long j3;
        zh0 zh0Var;
        b33 b33Var3;
        long j4;
        float f2;
        b89 b89VarA;
        ai6 ai6Var2;
        long jC;
        byte b2;
        il5 il5Var = il5.b;
        ma1 ma1Var = ma1.b;
        b33 b33Var4 = (b33) lf1Var;
        b33Var4.c0(1799470846);
        if ((i2 & 6) == 0) {
            i5 = (b33Var4.g(ma1Var) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= (i2 & 64) == 0 ? b33Var4.g(th6Var) : b33Var4.i(th6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= (i2 & 512) == 0 ? b33Var4.g(bqVar) : b33Var4.i(bqVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            fc5Var2 = fc5Var;
            i5 |= b33Var4.i(fc5Var2) ? 2048 : 1024;
        } else {
            fc5Var2 = fc5Var;
        }
        if ((i2 & 24576) == 0) {
            i5 |= b33Var4.g(ai6Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i6 = 196608;
            i5 |= b33Var4.e(j78Var.ordinal()) ? 131072 : 65536;
        } else {
            i6 = 196608;
        }
        if ((1572864 & i2) == 0) {
            i5 |= b33Var4.h(z) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i5 |= b33Var4.h(z2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i5 |= b33Var4.h(z3) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            h13Var3 = h13Var;
            i5 |= b33Var4.i(h13Var3) ? 536870912 : 268435456;
        } else {
            h13Var3 = h13Var;
        }
        int i11 = i5;
        if ((i3 & 6) == 0) {
            f13Var3 = f13Var;
            i7 = (b33Var4.i(f13Var3) ? 4 : 2) | i3;
        } else {
            f13Var3 = f13Var;
            i7 = i3;
        }
        if ((i3 & 48) == 0) {
            i7 |= b33Var4.i(h13Var2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i7 |= b33Var4.h(z4) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i7 |= b33Var4.i(f13Var2) ? 2048 : 1024;
        }
        int i12 = i4 & 8192;
        if (i12 != 0) {
            i7 |= 24576;
            i8 = i12;
        } else {
            i8 = i12;
            if ((i3 & 24576) == 0) {
                i7 |= b33Var4.g(u15Var) ? 16384 : 8192;
            }
            i9 = i4 & 16384;
            if (i9 != 0) {
                if ((i3 & i6) == 0) {
                    i10 = i9;
                    i7 |= b33Var4.h(z5) ? 131072 : 65536;
                }
                if (b33Var4.S(i11 & 1, ((i11 & 306783379) == 306783378 && (74899 & i7) == 74898) ? false : true)) {
                    u15 u15Var4 = i8 != 0 ? null : u15Var;
                    boolean z9 = i10 != 0 ? true : z5;
                    int i13 = i11 >> 3;
                    int i14 = i13 & 14;
                    int i15 = 8 | i14;
                    u15 u15Var5 = u15Var4;
                    int i16 = i11 >> 6;
                    int i17 = i11 >> 9;
                    int i18 = (i13 & 7168) | i14 | 72 | (i13 & 112) | (i13 & 896) | (i16 & 57344) | (i16 & 458752) | (i17 & 3670016);
                    int i19 = i7 << 21;
                    int i20 = i7;
                    f0(th6Var, bqVar, fc5Var2, ai6Var, z, z2, h13Var3, f13Var3, h13Var2, u15Var5, b33Var4, i18 | (i19 & 29360128) | (i19 & 234881024) | ((i7 << 15) & 1879048192));
                    if (u15Var5 != null) {
                        b33Var4.b0(-1745274689);
                        T(th6Var, u15Var5, z4, f13Var2, b33Var4, ((i20 >> 9) & 112) | i15 | (i20 & 896) | (i20 & 7168));
                        u15Var3 = u15Var5;
                        b33Var4.q(false);
                        th6Var2 = th6Var;
                        b33Var2 = b33Var4;
                    } else {
                        u15Var3 = u15Var5;
                        b33Var4.b0(-1745189408);
                        if (z2 || !z4) {
                            z8 = false;
                            th6Var2 = th6Var;
                            b33Var4.b0(-1744955420);
                        } else {
                            b33Var4.b0(-1580312049);
                            ce1 ce1Var = i52.f;
                            if (ce1Var == null) {
                                b33Var4.b0(-1745033262);
                                z8 = false;
                                b33Var4.q(false);
                                th6Var2 = th6Var;
                            } else {
                                b33Var4.b0(-1580312049);
                                ce1Var.m(th6Var, f13Var2, rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2), b33Var4, Integer.valueOf(392 | i14 | ((i20 >> 6) & 112)));
                                th6Var2 = th6Var;
                                z8 = false;
                                b33Var4.q(false);
                            }
                        }
                        b33Var4.q(z8);
                        if (!z2) {
                            e86 e86Var = w05.a;
                            float f3 = ((Boolean) w05.d.getValue()).booleanValue() ? 0.0f : 20.0f;
                            b33Var2 = b33Var4;
                            u06.x(il5Var, ((d72) wm.a(f3, rw.h0(220, 0, null, 6), "gap", b33Var4, 432, 8).getValue()).X, b33Var2, false);
                        }
                    }
                    fj6 fj6Var = (fj6) b33Var2.k(bo2.a);
                    c86 c86VarN = m52.N(th6Var2, fj6Var != null ? fj6Var.c : null, b33Var2, i15, 2);
                    Object objP = b33Var2.P();
                    zh0 zh0Var2 = kf1.a;
                    if (objP == zh0Var2) {
                        objP = n62.N(null);
                        b33Var2.k0(objP);
                    }
                    zq5 zq5Var = (zq5) objP;
                    long jH = th6Var2.j.h();
                    boolean zF = b33Var2.f(jH) | b33Var2.g(c86VarN);
                    Object objP2 = b33Var2.P();
                    if (zF || objP2 == zh0Var2) {
                        objP2 = new ol(jH, c86VarN);
                        b33Var2.k0(objP2);
                    }
                    f13 f13Var4 = (f13) objP2;
                    long j5 = z ? ai6Var.a : ai6Var.d;
                    long jC2 = z ? p81.c(-4294967296L, 0.25f) : ai6Var.c;
                    if (z) {
                        j2 = j5;
                        j3 = -4294967296L;
                    } else {
                        j2 = j5;
                        j3 = ai6Var.d;
                    }
                    long j6 = j3;
                    boolean z10 = jH > 0;
                    boolean zF2 = b33Var2.f(jH);
                    Object objP3 = b33Var2.P();
                    if (zF2 || objP3 == zh0Var2) {
                        objP3 = new s60((byte) 2, jH, zq5Var);
                        b33Var2.k0(objP3);
                    }
                    h13 h13Var4 = (h13) objP3;
                    boolean zF3 = ((i11 & 112) == 32 || ((i11 & 64) != 0 && b33Var2.i(th6Var2))) | b33Var2.f(jH);
                    Object objP4 = b33Var2.P();
                    if (zF3 || objP4 == zh0Var2) {
                        zh0Var = zh0Var2;
                        b33Var3 = b33Var2;
                        j60 j60Var = new j60((Object) th6Var2, jH, (Object) zq5Var, (byte) 3);
                        j4 = jH;
                        f2 = 0.0f;
                        b33Var3.k0(j60Var);
                        objP4 = j60Var;
                    } else {
                        j4 = jH;
                        b33Var3 = b33Var2;
                        zh0Var = zh0Var2;
                        f2 = 0.0f;
                    }
                    int i21 = i11 >> 12;
                    zh0 zh0Var3 = zh0Var;
                    b33 b33Var5 = b33Var3;
                    w02.l(f13Var4, j78Var, z, j2, jC2, j6, z10, h13Var4, (h13) objP4, rr5.h0(il5Var, 20.0f, f2, 2), b33Var5, (i21 & 112) | 805306368 | (i21 & 896));
                    z6 = z;
                    ll5 ll5VarH0 = rr5.h0(wl1.h(il5Var, z6 ? 2.0f : 4.0f, b33Var5, il5Var, 1.0f), z6 ? 24.0f : 20.0f, 0.0f, 2);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var5.U);
                    sb6 sb6VarM = b33Var5.m();
                    ll5 ll5VarB = bi1.B(b33Var5, ll5VarH0);
                    ff1.l.getClass();
                    do3 do3Var = p74.W0;
                    b33Var5.e0();
                    if (b33Var5.T) {
                        b33Var5.l(do3Var);
                    } else {
                        b33Var5.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var5, ne1Var, b85VarC);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var5, ne1Var2, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var5, ne1Var3, numValueOf);
                    nl8.y(b33Var5);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var5, ne1Var4, ll5VarB);
                    pe0 pe0Var = pe0.a;
                    if (z6) {
                        b33Var5.b0(1548973528);
                        b89VarA = b89.a(((dh9) b33Var5.k(i89.b)).f, 0L, 0L, ax2.l0, null, null, "tnum", 0L, null, 0, 0L, null, 0, 16777147);
                        b33Var5.q(false);
                    } else {
                        b33Var5.b0(1548976538);
                        b89VarA = b89.a(((dh9) b33Var5.k(i89.b)).l, 0L, 0L, null, null, null, "tnum", 0L, null, 0, 0L, null, 0, 16777151);
                        b33Var5.q(false);
                    }
                    b89 b89Var = b89VarA;
                    if (z6) {
                        ai6Var2 = ai6Var;
                        jC = p81.c(ai6Var2.a, 0.6f);
                    } else {
                        ai6Var2 = ai6Var;
                        jC = ai6Var2.b;
                    }
                    long j7 = jC;
                    ll5 ll5VarF = l68.f(il5Var, 1.0f);
                    el7 el7VarA = cl7.a(rw.c, t.s0, b33Var5, 0);
                    int iHashCode2 = Long.hashCode(b33Var5.U);
                    sb6 sb6VarM2 = b33Var5.m();
                    ll5 ll5VarB2 = bi1.B(b33Var5, ll5VarF);
                    b33Var5.e0();
                    if (b33Var5.T) {
                        b33Var5.l(do3Var);
                    } else {
                        b33Var5.n0();
                    }
                    nl8.B(b33Var5, ne1Var, el7VarA);
                    nl8.B(b33Var5, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var5, ne1Var3, b33Var5);
                    nl8.B(b33Var5, ne1Var4, ll5VarB2);
                    Object objP5 = b33Var5.P();
                    if (objP5 == zh0Var3) {
                        objP5 = new yh2(zq5Var, (byte) 5);
                        b33Var5.k0(objP5);
                    }
                    d0(c86VarN, (f13) objP5, j4, b89Var, j7, b33Var5, 390);
                    b33Var5.q(true);
                    y12.o(th6Var, j4, b89Var, j7, p81.c(j7, p81.d(j7) * 0.4f), pe0Var.b(), b33Var5, i15);
                    b33Var = b33Var5;
                    wl1.v(b33Var, true, il5Var, 16.0f, b33Var);
                    boolean z11 = !z3;
                    Object objP6 = b33Var.P();
                    if (objP6 == zh0Var3) {
                        b2 = 6;
                        objP6 = new n15(b2);
                        b33Var.k0(objP6);
                    } else {
                        b2 = 6;
                    }
                    vf2 vf2VarA = qf2.h((h13) objP6).a(qf2.c(null, 0.0f, 3));
                    zj2 zj2VarG = qf2.g(null, 13);
                    Object objP7 = b33Var.P();
                    if (objP7 == zh0Var3) {
                        objP7 = new n15(b2);
                        b33Var.k0(objP7);
                    }
                    mj7.I(z11, null, vf2VarA, zj2VarG.a(qf2.i((h13) objP7)).a(qf2.d(null, 0.0f, 3)), null, rw.Y(1299841318, new ge((Object) th6Var, (Object) ai6Var2, z6, (byte) 2), b33Var), b33Var, (i11 & 14) | 1600512);
                    if (z9) {
                        b33Var.b0(-1742708943);
                        j78Var2 = j78Var;
                        ur8.b(th6Var, ai6Var2, null, j78Var2 == j78.i0, b33Var, i15 | (i17 & 112));
                        u06.x(il5Var, 30.0f, b33Var, false);
                    } else {
                        j78Var2 = j78Var;
                        b33Var.b0(-1742598428);
                        b33Var.q(false);
                    }
                    z7 = z9;
                    u15Var2 = u15Var3;
                } else {
                    j78Var2 = j78Var;
                    z6 = z;
                    b33Var = b33Var4;
                    b33Var.V();
                    u15Var2 = u15Var;
                    z7 = z5;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final j78 j78Var3 = j78Var2;
                    final boolean z12 = z6;
                    zb7VarU.d = new v13() { // from class: wz2
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT0 = o42.t0(i2 | 1);
                            int iT02 = o42.t0(i3);
                            tt3.l(th6Var, bqVar, fc5Var, ai6Var, j78Var3, z12, z2, z3, h13Var, f13Var, h13Var2, z4, f13Var2, u15Var2, z7, (lf1) obj, iT0, iT02, i4);
                            return dj9.a;
                        }
                    };
                    return;
                }
                return;
            }
            i7 |= i6;
            i10 = i9;
            if (b33Var4.S(i11 & 1, ((i11 & 306783379) == 306783378 && (74899 & i7) == 74898) ? false : true)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        i9 = i4 & 16384;
        if (i9 != 0) {
        }
        i10 = i9;
        if (b33Var4.S(i11 & 1, ((i11 & 306783379) == 306783378 && (74899 & i7) == 74898) ? false : true)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final void l0(oe0 oe0Var, wp7 wp7Var, boolean z, lf1 lf1Var, int i2) {
        int i3;
        boolean z2;
        zq5 zq5Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-470016173);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(oe0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var.g(wp7Var) : b33Var.i(wp7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            z2 = z;
            i3 |= b33Var.h(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        byte b2 = 1;
        byte b3 = 0;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            bq bqVar = wp7Var.a;
            Context context = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            String strH = null;
            Object obj = kf1.a;
            if (objP == obj) {
                objP = n62.N(null);
                b33Var.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = n62.N(null);
                b33Var.k0(objP2);
            }
            zq5 zq5Var3 = (zq5) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = n62.N(Float.valueOf(0.0f));
                b33Var.k0(objP3);
            }
            zq5 zq5Var4 = (zq5) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == obj) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var.k0(objP4);
            }
            zq5 zq5Var5 = (zq5) objP4;
            q9 q9Var = new q9(b2);
            boolean zI = b33Var.i(context) | b33Var.i(bqVar);
            Object objP5 = b33Var.P();
            if (zI || objP5 == obj) {
                ck ckVar = new ck((Object) context, (Object) bqVar, (Object) zq5Var3, (Object) zq5Var4, (Object) zq5Var5, (Object) zq5Var2, (byte) 4);
                zq5Var = zq5Var2;
                b33Var.k0(ckVar);
                objP5 = ckVar;
            } else {
                zq5Var = zq5Var2;
            }
            u55 u55VarI0 = k75.i0(q9Var, (h13) objP5, b33Var, 0);
            hl3 hl3Var = cd4.a;
            e86 e86Var = di3.a;
            hl3 hl3VarA = di3.a("upload", new bd4(b3));
            String strI = un9.i(R.string.playlists_upload, b33Var);
            float fA = wp7Var.h.a();
            boolean zI2 = b33Var.i(u55VarI0);
            Object objP6 = b33Var.P();
            if (zI2 || objP6 == obj) {
                objP6 = new p71(u55VarI0, b3);
                b33Var.k0(objP6);
            }
            o42.k(oe0Var, hl3VarA, strI, fA, z2, (f13) objP6, b33Var, (i3 & 14) | ((i3 << 6) & 57344));
            hg9 hg9Var = (hg9) zq5Var3.getValue();
            if (hg9Var == null) {
                b33Var.b0(-655478518);
                b33Var.q(false);
            } else {
                b33Var.b0(-655478517);
                int iIntValue = ((Number) hg9Var.X).intValue();
                int iIntValue2 = ((Number) hg9Var.Y).intValue();
                String str = (String) hg9Var.Z;
                Object objP7 = b33Var.P();
                if (objP7 == obj) {
                    objP7 = new q71(zq5Var, zq5Var3, b3);
                    b33Var.k0(objP7);
                }
                f13 f13Var = (f13) objP7;
                String strI2 = un9.i(((Boolean) zq5Var5.getValue()).booleanValue() ? R.string.playlists_upload_complete : R.string.playlists_uploading, b33Var);
                if (((Boolean) zq5Var5.getValue()).booleanValue()) {
                    b33Var.b0(-940293639);
                    b33Var.q(false);
                } else {
                    strH = um2.h(b33Var, 939499627, R.string.library_cancel, b33Var, false);
                }
                v62.f(strI2, f13Var, strH, false, f13Var, null, false, false, false, null, rw.Y(1831896526, new r71(iIntValue, iIntValue2, str, zq5Var5, zq5Var4), b33Var), b33Var, 24624, 2024);
                b33Var = b33Var;
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qq((Object) oe0Var, (Object) wp7Var, z, i2, (byte) 1);
        }
    }

    public static final void m(final th6 th6Var, final ej6 ej6Var, final fc5 fc5Var, final boolean z, final boolean z2, final ai6 ai6Var, final u15 u15Var, lf1 lf1Var, final int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1827913892);
        int i3 = i2 | (b33Var2.i(th6Var) ? 4 : 2) | (b33Var2.g(ej6Var) ? 32 : 16) | (b33Var2.i(fc5Var) ? 256 : 128) | (b33Var2.h(z) ? 2048 : 1024) | (b33Var2.h(z2) ? 16384 : 8192) | (b33Var2.g(ai6Var) ? 131072 : 65536) | (b33Var2.g(u15Var) ? 1048576 : 524288);
        if (b33Var2.S(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = i3 & 14;
            ri9 ri9VarX = o32.X(th6Var, b33Var2);
            boolean zI = ((i3 & 7168) == 2048) | ((3670016 & i3) == 1048576) | b33Var2.i(ri9VarX);
            Object objP = b33Var2.P();
            if (zI || objP == kf1.a) {
                objP = new xu((Object) u15Var, z, (Object) ri9VarX, (byte) 3);
                b33Var2.k0(objP);
            }
            mj7.e0((f13) objP, b33Var2);
            if (ri9VarX != null) {
                b33Var2.b0(507981688);
                mp2 mp2Var = l68.c;
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
                int iHashCode = Long.hashCode(b33Var2.U);
                sb6 sb6VarM = b33Var2.m();
                ll5 ll5VarB = bi1.B(b33Var2, mp2Var);
                ff1.l.getClass();
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(p74.W0);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, t.O0, ka1VarA);
                nl8.B(b33Var2, t.N0, sb6VarM);
                nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var2);
                nl8.B(b33Var2, t.M0, ll5VarB);
                WeakHashMap weakHashMap = f0a.v;
                d6.j(b33Var2, dt1.t0(lp8.c(b33Var2).f));
                o32.h(th6Var, ri9VarX, ai6Var, rr5.f0(mp2Var, 32.0f), b33Var2, ((i3 >> 9) & 896) | 3080 | i4);
                b33Var2.q(true);
                b33Var2.q(false);
                zb7 zb7VarU = b33Var2.u();
                if (zb7VarU != null) {
                    final byte b2 = 0;
                    zb7VarU.d = new v13(th6Var, ej6Var, fc5Var, z, z2, ai6Var, u15Var, i2, b2) { // from class: k03
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ th6 Y;
                        public final /* synthetic */ ej6 Z;
                        public final /* synthetic */ fc5 h0;
                        public final /* synthetic */ boolean i0;
                        public final /* synthetic */ boolean j0;
                        public final /* synthetic */ ai6 k0;
                        public final /* synthetic */ u15 l0;

                        {
                            this.X = b2;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b3 = this.X;
                            dj9 dj9Var = dj9.a;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT0 = o42.t0(9);
                                    tt3.m(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT02 = o42.t0(9);
                                    tt3.m(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT02);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            b33Var = b33Var2;
            b33Var.b0(508210406);
            b33Var.q(false);
            st3.c(l68.c, null, rw.Y(-622019534, new l03(z2, th6Var, ej6Var, fc5Var, z, u15Var, ai6Var), b33Var), b33Var, 3078, 6);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            final byte b3 = 1;
            zb7VarU2.d = new v13(th6Var, ej6Var, fc5Var, z, z2, ai6Var, u15Var, i2, b3) { // from class: k03
                public final /* synthetic */ byte X;
                public final /* synthetic */ th6 Y;
                public final /* synthetic */ ej6 Z;
                public final /* synthetic */ fc5 h0;
                public final /* synthetic */ boolean i0;
                public final /* synthetic */ boolean j0;
                public final /* synthetic */ ai6 k0;
                public final /* synthetic */ u15 l0;

                {
                    this.X = b3;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b32 = this.X;
                    dj9 dj9Var = dj9.a;
                    switch (b32) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT0 = o42.t0(9);
                            tt3.m(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT02 = o42.t0(9);
                            tt3.m(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT02);
                            break;
                    }
                    return dj9Var;
                }
            };
        }
    }

    public static final void m0(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-457461476);
        int i3 = (b33Var2.i(wp7Var) ? 4 : 2) | i2;
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            wb4 wb4VarA = yb4.a(0, 3, b33Var2);
            float fD0 = ((r02) b33Var2.k(jg1.i)).D0(56.0f);
            q64 q64VarT = sp8.t(b33Var2);
            mp2 mp2Var = l68.c;
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, mp2Var);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z = b33Var2.T;
            f13 f13Var = p74.W0;
            if (z) {
                b33Var2.l(f13Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            ll5 ll5VarG = il5.b;
            if (q64VarT != null) {
                ll5VarG = yd5.G(ll5VarG, q64VarT);
            }
            ll5 ll5VarC = mp2Var.c(ll5VarG);
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarC);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(f13Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, b85VarC2);
            nl8.B(b33Var2, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB2);
            z46 z46VarJ = rr5.j(0.0f, sp8.y(b33Var2), 0.0f, wp7Var.h.a() + 24.0f + 0.0f, 5);
            boolean zG = b33Var2.g(wb4VarA) | b33Var2.d(fD0) | ((i3 & 14) == 4 || b33Var2.i(wp7Var));
            Object objP = b33Var2.P();
            Object obj = kf1.a;
            if (zG || objP == obj) {
                objP = new mh((Object) wb4VarA, fD0, (Object) wp7Var, (byte) 7);
                b33Var2.k0(objP);
            }
            b33Var = b33Var2;
            e32.b(mp2Var, wb4VarA, z46VarJ, false, null, null, null, false, null, (h13) objP, b33Var, 6, 504);
            b33Var.q(true);
            String strI = un9.i(R.string.you_title, b33Var);
            boolean zG2 = b33Var.g(wb4VarA) | b33Var.d(fD0);
            Object objP2 = b33Var.P();
            if (zG2 || objP2 == obj) {
                objP2 = new lb3(wb4VarA, fD0, (byte) 9);
                b33Var.k0(objP2);
            }
            f13 f13Var2 = (f13) objP2;
            boolean zG3 = b33Var.g(wb4VarA);
            Object objP3 = b33Var.P();
            if (zG3 || objP3 == obj) {
                objP3 = new yv(wb4VarA, (byte) 15);
                b33Var.k0(objP3);
            }
            sp8.f(strI, f13Var2, (f13) objP3, q64VarT, b33Var, 6);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new o19(wp7Var, i2, (byte) 7);
        }
    }

    public static final void n(th6 th6Var, fc5 fc5Var, boolean z, boolean z2, ll5 ll5Var, u15 u15Var, lf1 lf1Var, int i2) {
        fc5 fc5Var2;
        ne1 ne1Var;
        boolean z3;
        boolean z4;
        wc5 wc5Var;
        th6 th6Var2 = th6Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1961424259);
        int i3 = i2 | (b33Var.i(th6Var2) ? 4 : 2) | (b33Var.i(fc5Var) ? 32 : 16) | (b33Var.h(z) ? 256 : 128) | (b33Var.h(z2) ? 2048 : 1024) | (b33Var.g(ll5Var) ? 16384 : 8192) | (b33Var.g(u15Var) ? 131072 : 65536);
        if (b33Var.S(i3 & 1, (74899 & i3) != 74898)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Context context = (Context) b33Var.k(ch.b);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5Var);
            ff1.l.getClass();
            do3 do3Var = p74.W0;
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var2 = t.O0;
            nl8.B(b33Var, ne1Var2, b85VarC);
            ne1 ne1Var3 = t.N0;
            nl8.B(b33Var, ne1Var3, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var4 = t.P0;
            nl8.B(b33Var, ne1Var4, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var5 = t.M0;
            nl8.B(b33Var, ne1Var5, ll5VarB);
            b33Var.b0(-1709671611);
            if (z) {
                b33Var.b0(-1709693467);
                il5 il5Var = il5.b;
                ll5 ll5VarH = bi1.h(l68.c, k76Var.c, oz.z);
                b85 b85VarC2 = de0.c(t.n0, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var2, b85VarC2);
                nl8.B(b33Var, ne1Var3, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var4, b33Var);
                nl8.B(b33Var, ne1Var5, ll5VarB2);
                fi3.b(o42.i0(R.drawable.ic_notification, b33Var), null, l68.m(il5Var, 120.0f), p81.c(k76Var.e, 0.7f), b33Var, 440);
                u06.w(b33Var, true, false, false);
                th6Var2 = th6Var;
                z4 = true;
                fc5Var2 = fc5Var;
            } else {
                b33Var.b0(-1709410933);
                b33Var.q(false);
                Uri uri = (fc5Var == null || (wc5Var = fc5Var.d) == null) ? null : wc5Var.n;
                Object objP = b33Var.P();
                zh0 zh0Var = kf1.a;
                if (objP == zh0Var) {
                    objP = rr5.a(1.0f);
                    b33Var.k0(objP);
                }
                um umVar = (um) objP;
                boolean zI = b33Var.i(umVar);
                Object objP2 = b33Var.P();
                if (zI || objP2 == zh0Var) {
                    ne1Var = ne1Var5;
                    objP2 = new ms0(umVar, (ek1) null, (byte) 1);
                    b33Var.k0(objP2);
                } else {
                    ne1Var = ne1Var5;
                }
                mj7.W(b33Var, (v13) objP2, uri);
                boolean zG = b33Var.g(uri);
                Object objP3 = b33Var.P();
                if (zG || objP3 == zh0Var) {
                    vk3 vk3Var = new vk3(context);
                    vk3Var.c = uri;
                    o4 o4Var = bl3.a;
                    vk3Var.b().a.put(bl3.a, new zp1(180));
                    objP3 = vk3Var.a();
                    b33Var.k0(objP3);
                }
                yk3 yk3Var = (yk3) objP3;
                mp2 mp2Var = l68.c;
                boolean zI2 = b33Var.i(umVar) | ((i3 & 7168) == 2048) | ((458752 & i3) == 131072);
                Object objP4 = b33Var.P();
                if (zI2 || objP4 == zh0Var) {
                    objP4 = new yo1((Object) umVar, z2, (Object) u15Var, (byte) 2);
                    b33Var.k0(objP4);
                }
                ll5 ll5VarC = yd5.C(mp2Var, (h13) objP4);
                b85 b85VarC3 = de0.c(nb0Var, false);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarC);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var2, b85VarC3);
                nl8.B(b33Var, ne1Var3, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var4, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB3);
                ce1 ce1Var = i52.d;
                if (!z2 || ce1Var == null) {
                    fc5Var2 = fc5Var;
                    b33Var.b0(-1023559629);
                    k02.a(yk3Var, mp2Var, kj1.a, b33Var, 1573296);
                    b33Var.q(false);
                } else {
                    b33Var.b0(-1023652660);
                    fc5Var2 = fc5Var;
                    ce1Var.j(fc5Var2, mp2Var, b33Var, Integer.valueOf(((i3 >> 3) & 14) | 48));
                    b33Var.q(false);
                }
                if (z2) {
                    b33Var.b0(-448655824);
                    th6Var2 = th6Var;
                    N(th6Var2, fc5Var2, b33Var, (i3 & 112) | (i3 & 14) | 8);
                    z3 = false;
                } else {
                    z3 = false;
                    th6Var2 = th6Var;
                    b33Var.b0(-1023398863);
                }
                b33Var.q(z3);
                z4 = true;
                b33Var.q(true);
                b33Var.q(z3);
            }
            b33Var.q(z4);
        } else {
            fc5Var2 = fc5Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w11(th6Var2, fc5Var2, z, z2, ll5Var, u15Var, i2, (byte) 1);
        }
    }

    public static void n0(StringBuilder sb, String str, Map map) {
        String strValueOf;
        if (map.isEmpty()) {
            sb.append(str.concat(": (None)\n"));
            return;
        }
        sb.append(str.concat("\n"));
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key instanceof CameraCharacteristics.Key) {
                strValueOf = ((CameraCharacteristics.Key) key).getName();
                strValueOf.getClass();
            } else if (key instanceof CaptureRequest.Key) {
                strValueOf = ((CaptureRequest.Key) key).getName();
                strValueOf.getClass();
            } else if (key instanceof CaptureResult.Key) {
                strValueOf = ((CaptureResult.Key) key).getName();
                strValueOf.getClass();
            } else {
                strValueOf = String.valueOf(key);
            }
            Object value = entry.getValue();
            arrayList.add(new g76(strValueOf, value instanceof Object[] ? rt.S0((Object[]) value, null, "[", "]", new ip1((byte) 26), 25) : String.valueOf(value)));
        }
        for (g76 g76Var : i81.k1(arrayList, new vv2((byte) 29))) {
            sb.append("  " + rp8.j0((String) g76Var.X, 50, ' ') + " " + g76Var.Y + "\n");
        }
    }

    public static final void o(th6 th6Var, ej6 ej6Var, fc5 fc5Var, boolean z, boolean z2, ai6 ai6Var, u15 u15Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1093992430);
        int i3 = i2 | (b33Var.i(th6Var) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(ej6Var) ? 32 : 16;
        }
        int i4 = i3 | (b33Var.i(fc5Var) ? 256 : 128) | (b33Var.h(z) ? 2048 : 1024) | (b33Var.h(z2) ? 16384 : 8192) | (b33Var.g(ai6Var) ? 131072 : 65536);
        if (b33Var.S(i4 & 1, (599187 & i4) != 599186)) {
            fj6 fj6VarI0 = I0(u15Var, b33Var, 6);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = o98.b(new nz2(u15Var, (byte) 5));
                b33Var.k0(objP);
            }
            st3.d(bo2.a.a(fj6VarI0), rw.Y(-1625984210, new yz2(u15Var, (pj8) objP, th6Var, ej6Var, fc5Var, z, z2, ai6Var), b33Var), b33Var, 56);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zz2(th6Var, ej6Var, fc5Var, z, z2, ai6Var, u15Var, i2);
        }
    }

    public static boolean o0(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v16, types: [aj0] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [b33, lf1] */
    public static final void p(final th6 th6Var, final ej6 ej6Var, final fc5 fc5Var, final boolean z, final boolean z2, final d72 d72Var, u15 u15Var, lf1 lf1Var, final int i2, final int i3) {
        u15 u15Var2;
        int i4;
        b33 b33Var;
        final u15 u15Var3;
        boolean z3;
        ek1 ek1Var;
        kx1 kx1Var;
        zq5 zq5Var;
        x03 x03Var;
        kx1 kx1Var2;
        boolean z4;
        int i5;
        ?? r7 = (b33) lf1Var;
        r7.c0(2124042997);
        int i6 = i2 | (r7.i(th6Var) ? 4 : 2) | (r7.g(ej6Var) ? 32 : 16) | (r7.i(fc5Var) ? 256 : 128) | (r7.h(z) ? 2048 : 1024);
        if ((i2 & 196608) == 0) {
            i6 |= r7.g(d72Var) ? 131072 : 65536;
        }
        int i7 = i3 & 64;
        if (i7 != 0) {
            i4 = i6 | 1572864;
            u15Var2 = u15Var;
        } else {
            u15Var2 = u15Var;
            i4 = i6 | (r7.g(u15Var2) ? 1048576 : 524288);
        }
        if (r7.S(i4 & 1, (599187 & i4) != 599186)) {
            final u15 u15Var4 = i7 != 0 ? null : u15Var2;
            pj8 pj8VarV1 = y76.D((Context) r7.k(ch.b)).e.v1(cz4.v, r7, 0);
            rb2 rb2Var = i89.c;
            final boolean z5 = ((ez4) r7.k(rb2Var)).a;
            boolean z6 = ((ez4) r7.k(rb2Var)).b;
            final k76 k76Var = (k76) r7.k(i89.a);
            final r02 r02Var = (r02) r7.k(jg1.i);
            boolean z7 = r7.k(jg1.o) == y64.Y;
            th6Var.getClass();
            List list = (List) th6Var.o.getValue();
            b86 b86Var = th6Var.l;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue >= 0) {
                    i5 = i4;
                    if (iIntValue < th6Var.d().size()) {
                        arrayList.add(obj);
                    }
                } else {
                    i5 = i4;
                }
                i4 = i5;
            }
            int i8 = i4;
            boolean zIsEmpty = arrayList.isEmpty();
            ArrayList arrayListY = arrayList;
            if (zIsEmpty) {
                int iH = b86Var.h();
                if (iH < 0) {
                    iH = 0;
                }
                arrayListY = r55.Y(Integer.valueOf(iH));
            }
            final ArrayList arrayList2 = arrayListY;
            int iIndexOf = arrayList2.indexOf(Integer.valueOf(b86Var.h()));
            int i9 = iIndexOf < 0 ? 0 : iIndexOf;
            boolean zI = r7.i(arrayList2);
            Object objP = r7.P();
            Object obj2 = kf1.a;
            if (zI || objP == obj2) {
                objP = new jx1(arrayList2, (byte) 1);
                r7.k0(objP);
            }
            kx1 kx1VarB = w66.b(i9, (f13) objP, r7, 2);
            int i10 = i8 & 112;
            boolean z8 = i10 == 32;
            Object objP2 = r7.P();
            if (z8 || objP2 == obj2) {
                z3 = z6;
                x03 x03Var2 = new x03(o98.b(new gq(ej6Var, (byte) 5)));
                r7.k0(x03Var2);
                objP2 = x03Var2;
            } else {
                z3 = z6;
            }
            x03 x03Var3 = (x03) objP2;
            fj6 fj6Var = (fj6) r7.k(bo2.a);
            Integer numValueOf = Integer.valueOf(i9);
            final boolean z9 = z7;
            Integer numValueOf2 = Integer.valueOf(arrayList2.size());
            boolean zG = r7.g(kx1VarB) | r7.e(i9) | r7.i(fj6Var);
            Object objP3 = r7.P();
            if (zG || objP3 == obj2) {
                objP3 = new jl0(kx1VarB, i9, fj6Var, (ek1) null);
                r7.k0(objP3);
            }
            mj7.X(numValueOf, numValueOf2, (v13) objP3, r7);
            int i11 = i8 & 14;
            boolean zG2 = r7.g(kx1VarB) | (i11 == 4 || r7.i(th6Var));
            Object objP4 = r7.P();
            if (zG2 || objP4 == obj2) {
                ek1Var = null;
                objP4 = new kh1(kx1VarB, th6Var, ek1Var, (byte) 15);
                r7.k0(objP4);
            } else {
                ek1Var = null;
            }
            mj7.W(r7, (v13) objP4, kx1VarB);
            Object objP5 = r7.P();
            if (objP5 == obj2) {
                objP5 = n62.N(ek1Var);
                r7.k0(objP5);
            }
            zq5 zq5Var2 = (zq5) objP5;
            g76 g76Var = (g76) zq5Var2.getValue();
            Object objP6 = r7.P();
            if (objP6 == obj2) {
                kx1Var = kx1VarB;
                objP6 = new te(zq5Var2, ek1Var, (byte) 2);
                r7.k0(objP6);
            } else {
                kx1Var = kx1VarB;
            }
            mj7.W(r7, (v13) objP6, g76Var);
            float f2 = z5 ? 32.0f : 12.0f;
            Object objP7 = r7.P();
            if (objP7 == obj2) {
                objP7 = new HashMap();
                r7.k0(objP7);
            }
            final HashMap map = (HashMap) objP7;
            zq5 zq5VarT = n62.T(Integer.valueOf(i9), r7);
            boolean zI2 = r7.i(map) | r7.g(zq5VarT) | (i10 == 32);
            Object objP8 = r7.P();
            if (zI2 || objP8 == obj2) {
                zq5Var = zq5Var2;
                objP8 = new s4((Object) ej6Var, (Object) map, (Object) zq5VarT, (byte) 21);
                r7.k0(objP8);
            } else {
                zq5Var = zq5Var2;
            }
            mj7.R(ej6Var, (h13) objP8, r7);
            boolean zG3 = (i10 == 32) | r7.g(r02Var) | r7.d(f2) | r7.h(z5);
            Object objP9 = r7.P();
            if (zG3 || objP9 == obj2) {
                final float f3 = f2;
                x03Var = x03Var3;
                kx1Var2 = kx1Var;
                z4 = true;
                f13 f13Var = new f13() { // from class: s03
                    @Override // defpackage.f13
                    public final Object a() {
                        boolean z10 = z2;
                        float fD0 = 0.0f;
                        float f4 = z10 ? 0.0f : f3;
                        r02 r02Var2 = r02Var;
                        float fD02 = r02Var2.D0(f4);
                        ej6 ej6Var2 = ej6Var;
                        ej6Var2.n = fD02;
                        if (!z10 && !z5) {
                            fD0 = r02Var2.D0(12.0f);
                        }
                        ej6Var2.m = fD0;
                        ej6Var2.o = z10;
                        return dj9.a;
                    }
                };
                r7.k0(f13Var);
                objP9 = f13Var;
            } else {
                x03Var = x03Var3;
                kx1Var2 = kx1Var;
                z4 = true;
            }
            mj7.e0((f13) objP9, r7);
            t88 t88VarF = s22.F(kx1Var2, new p66(), r7, 196608, 28);
            mp2 mp2Var = l68.c;
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(r7.U);
            sb6 sb6VarM = r7.m();
            ll5 ll5VarB = bi1.B(r7, mp2Var);
            ff1.l.getClass();
            r7.e0();
            if (r7.T) {
                r7.l(p74.W0);
            } else {
                r7.n0();
            }
            nl8.B(r7, t.O0, b85VarC);
            nl8.B(r7, t.N0, sb6VarM);
            nl8.B(r7, t.P0, Integer.valueOf(iHashCode));
            nl8.y(r7);
            nl8.B(r7, t.M0, ll5VarB);
            boolean zBooleanValue = ((Boolean) pj8VarV1.getValue()).booleanValue();
            ll5 ll5VarI0 = l80.i0(mp2Var, x03Var, null);
            boolean zI3 = r7.i(arrayList2) | ((i11 == 4 || r7.i(th6Var)) ? z4 : false);
            Object objP10 = r7.P();
            if (zI3 || objP10 == obj2) {
                objP10 = new jr2(arrayList2, th6Var, (byte) 7);
                r7.k0(objP10);
            }
            final int i12 = i9;
            final zq5 zq5Var3 = zq5Var;
            final boolean z10 = z3;
            y13 y13Var = new y13() { // from class: t03
                @Override // defpackage.y13
                public final Object j(Object obj3, Object obj4, Object obj5, Object obj6) {
                    fc5 fc5Var2;
                    th6 th6Var2;
                    boolean z11;
                    Integer num = (Integer) obj4;
                    final int iIntValue2 = num.intValue();
                    lf1 lf1Var2 = (lf1) obj5;
                    int iIntValue3 = ((Integer) obj6).intValue();
                    ((o66) obj3).getClass();
                    if ((iIntValue3 & 48) == 0) {
                        iIntValue3 |= ((b33) lf1Var2).e(iIntValue2) ? 32 : 16;
                    }
                    final byte b2 = 0;
                    b33 b33Var2 = (b33) lf1Var2;
                    boolean zS = b33Var2.S(iIntValue3 & 1, (iIntValue3 & 145) != 144);
                    dj9 dj9Var = dj9.a;
                    if (!zS) {
                        b33Var2.V();
                        return dj9Var;
                    }
                    Integer num2 = (Integer) i81.M0(iIntValue2, arrayList2);
                    th6 th6Var3 = th6Var;
                    if (num2 == null || (fc5Var2 = (fc5) i81.M0(num2.intValue(), th6Var3.d())) == null) {
                        fc5Var2 = fc5Var;
                    }
                    fc5 fc5Var3 = fc5Var2;
                    boolean z12 = iIntValue2 == i12;
                    final HashMap map2 = map;
                    int i13 = iIntValue3 & 112;
                    boolean zI4 = b33Var2.i(map2) | (i13 == 32);
                    Object objP11 = b33Var2.P();
                    zh0 zh0Var = kf1.a;
                    if (zI4 || objP11 == zh0Var) {
                        objP11 = new h13() { // from class: pz2
                            @Override // defpackage.h13
                            public final Object b(Object obj7) {
                                byte b3 = b2;
                                int i14 = iIntValue2;
                                HashMap map3 = map2;
                                switch (b3) {
                                    case 0:
                                        ((k42) obj7).getClass();
                                        return new y03(map3, i14);
                                    default:
                                        x64 x64Var = (x64) obj7;
                                        x64Var.getClass();
                                        map3.put(Integer.valueOf(i14), x64Var);
                                        return dj9.a;
                                }
                            }
                        };
                        b33Var2.k0(objP11);
                    }
                    mj7.R(num, (h13) objP11, b33Var2);
                    mp2 mp2Var2 = l68.c;
                    boolean z13 = z9;
                    boolean zH = b33Var2.h(z13) | b33Var2.i(th6Var3);
                    Object objP12 = b33Var2.P();
                    if (zH || objP12 == zh0Var) {
                        objP12 = new w03(z13, th6Var3, zq5Var3);
                        b33Var2.k0(objP12);
                    }
                    ll5 ll5VarB2 = xt8.b(mp2Var2, dj9Var, (PointerInputEventHandler) objP12);
                    b85 b85VarC2 = de0.c(t.n0, false);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarB2);
                    ff1.l.getClass();
                    b33Var2.e0();
                    boolean z14 = b33Var2.T;
                    do3 do3Var = p74.W0;
                    if (z14) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var2, ne1Var, b85VarC2);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var2, ne1Var2, sb6VarM2);
                    Integer numValueOf3 = Integer.valueOf(iHashCode2);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var2, ne1Var3, numValueOf3);
                    nl8.y(b33Var2);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var2, ne1Var4, ll5VarB3);
                    boolean zI5 = b33Var2.i(map2) | (i13 == 32);
                    Object objP13 = b33Var2.P();
                    if (zI5 || objP13 == zh0Var) {
                        final byte b3 = 1;
                        objP13 = new h13() { // from class: pz2
                            @Override // defpackage.h13
                            public final Object b(Object obj7) {
                                byte b32 = b3;
                                int i14 = iIntValue2;
                                HashMap map3 = map2;
                                switch (b32) {
                                    case 0:
                                        ((k42) obj7).getClass();
                                        return new y03(map3, i14);
                                    default:
                                        x64 x64Var = (x64) obj7;
                                        x64Var.getClass();
                                        map3.put(Integer.valueOf(i14), x64Var);
                                        return dj9.a;
                                }
                            }
                        };
                        b33Var2.k0(objP13);
                    }
                    il5 il5Var = il5.b;
                    ll5 ll5VarA = st3.A(il5Var, (h13) objP13);
                    d72 d72Var2 = d72Var;
                    ll5 ll5VarC = ll5VarA.c(d72Var2 != null ? l68.m(il5Var, d72Var2.X) : mp2Var2);
                    ej6 ej6Var2 = ej6Var;
                    boolean zG4 = b33Var2.g(ej6Var2);
                    boolean z15 = z10;
                    boolean zH2 = zG4 | b33Var2.h(z15) | b33Var2.h(z12);
                    Object objP14 = b33Var2.P();
                    if (zH2 || objP14 == zh0Var) {
                        th6Var2 = th6Var3;
                        objP14 = new tk((byte) 2, ej6Var2, z15, z12);
                        b33Var2.k0(objP14);
                    } else {
                        th6Var2 = th6Var3;
                    }
                    ll5 ll5VarC2 = yd5.C(ll5VarC, (h13) objP14);
                    boolean z16 = z2;
                    boolean z17 = z;
                    u15 u15Var5 = u15Var4;
                    if (z16) {
                        b33Var2.b0(-333650140);
                        ll5VarC2.getClass();
                        tt3.n(th6Var2, fc5Var3, z17, z12, y06.M(yd5.C(ll5VarC2, new ah2((byte) 17)), new ah2((byte) 18)), u15Var5, b33Var2, 8);
                        b33Var2.q(false);
                    } else {
                        th6 th6Var4 = th6Var2;
                        boolean z18 = z5;
                        k76 k76Var2 = k76Var;
                        if (!z18) {
                            b33Var2.b0(-332045642);
                            fk7 fk7VarB = hk7.b(16.0f);
                            boolean zG5 = b33Var2.g(k76Var2);
                            Object objP15 = b33Var2.P();
                            if (zG5 || objP15 == zh0Var) {
                                objP15 = new m(k76Var2, (byte) 1);
                                b33Var2.k0(objP15);
                            }
                            ll5 ll5VarF0 = rr5.f0(bi1.h(rr5.B(y06.K(ll5VarC2, (h13) objP15), fk7VarB), k76Var2.c, oz.z), 12.0f);
                            b85 b85VarC3 = de0.c(t.j0, false);
                            int iHashCode3 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM3 = b33Var2.m();
                            ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarF0);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var, b85VarC3);
                            nl8.B(b33Var2, ne1Var2, sb6VarM3);
                            fo0.t(iHashCode3, b33Var2, ne1Var3, b33Var2);
                            nl8.B(b33Var2, ne1Var4, ll5VarB4);
                            tt3.n(th6Var4, fc5Var3, z17, z12, rr5.B(mp2Var2, hk7.b(12.0f)), u15Var5, b33Var2, 8);
                            z11 = true;
                            b33Var2.q(true);
                            b33Var2.q(false);
                            b33Var2.q(z11);
                            return dj9Var;
                        }
                        b33Var2.b0(-333468294);
                        List listZ = k76Var2.n ? r55.Z(new p81(p81.c(-4294967296L, 0.48f)), new p81(p81.c(-4294967296L, 0.05f)), new p81(p81.c(-4294967296L, 0.05f)), new p81(p81.c(-4294967296L, 0.22f))) : r55.Z(new p81(p81.c(-4294967296L, 0.95f)), new p81(p81.c(-4294967296L, 0.25f)), new p81(p81.c(-4294967296L, 0.25f)), new p81(p81.c(-4294967296L, 0.65f)));
                        fk7 fk7VarB2 = hk7.b(32.0f);
                        ll5 ll5VarB5 = rr5.B(t32.M(ll5VarC2, 28.0f, fk7VarB2, false, p81.c(-72057594037927936L, 0.45f), p81.c(-72057594037927936L, 0.45f)), fk7VarB2);
                        boolean zI6 = b33Var2.i(listZ);
                        Object objP16 = b33Var2.P();
                        if (zI6 || objP16 == zh0Var) {
                            objP16 = new kc(listZ, (byte) 1);
                            b33Var2.k0(objP16);
                        }
                        tt3.n(th6Var4, fc5Var3, z17, z12, y06.M(ll5VarB5, (h13) objP16), u15Var5, b33Var2, 8);
                        b33Var2.q(false);
                    }
                    z11 = true;
                    b33Var2.q(z11);
                    return dj9Var;
                }
            };
            u15 u15Var5 = u15Var4;
            b33Var = r7;
            w22.a(0.0f, 24576, 31340, null, null, rw.Y(-1894301093, y13Var, b33Var), b33Var, (h13) objP10, ll5VarI0, null, null, null, null, kx1Var2, null, t88VarF, zBooleanValue);
            boolean z11 = ((g76) zq5Var.getValue()) != null;
            mj7.G(z11, pe0.a.a(il5.b, t.n0), qf2.c(null, 0.0f, 3), qf2.d(null, 0.0f, 3), null, rw.Y(-666648365, new ge((Object) k76Var, z5, (Object) zq5Var, (byte) 3), b33Var), b33Var, 200064);
            b33Var.q(true);
            u15Var3 = u15Var5;
        } else {
            b33Var = r7;
            b33Var.V();
            u15Var3 = u15Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: u03
                @Override // defpackage.v13
                public final Object l(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    tt3.p(th6Var, ej6Var, fc5Var, z, z2, d72Var, u15Var3, (lf1) obj3, o42.t0(i2 | 1), i3);
                    return dj9.a;
                }
            };
        }
    }

    public static final Bitmap p0(lj3 lj3Var) {
        if (lj3Var instanceof ti) {
            return ((ti) lj3Var).a;
        }
        w57.p("Unable to obtain android.graphics.Bitmap");
        return null;
    }

    public static final void q(float f2, f13 f13Var, ll5 ll5Var, lf1 lf1Var, int i2) {
        float f3;
        f13 f13Var2;
        ll5 ll5Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(856062932);
        int i3 = (b33Var.d(f2) ? 4 : 2) | i2 | (b33Var.i(f13Var) ? 32 : 16) | (b33Var.g(ll5Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            f3 = f2;
            f13Var2 = f13Var;
            ll5Var2 = ll5Var;
            M(un9.j(R.string.poster_cutout_running, new Object[]{Integer.valueOf((int) (100.0f * f2))}, b33Var), f3, f13Var2, ll5Var2, b33Var, (i3 << 3) & 8176);
        } else {
            f3 = f2;
            f13Var2 = f13Var;
            ll5Var2 = ll5Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cf2(f3, f13Var2, ll5Var2, i2);
        }
    }

    public static final Integer q0(int i2) {
        return new Integer(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void r(final it6 it6Var, final f13 f13Var, h13 h13Var, lf1 lf1Var, int i2) {
        h13 h13Var2;
        it6 it6Var2;
        b33 b33Var;
        int i3;
        byte b2;
        int i4;
        ne1 ne1Var;
        float f2;
        int i5;
        zh0 zh0Var;
        boolean z;
        ne1 ne1Var2;
        ne1 ne1Var3;
        ne1 ne1Var4;
        e86 e86Var;
        int i6;
        zh0 zh0Var2;
        String strJ;
        float f3;
        int i7;
        boolean z2;
        int i8;
        il5 il5Var;
        nb0 nb0Var;
        e86 e86Var2;
        ne1 ne1Var5;
        ne1 ne1Var6;
        ne1 ne1Var7;
        ne1 ne1Var8;
        boolean z3;
        nb0 nb0Var2 = t.k0;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1857734041);
        int i9 = i2 | (b33Var2.i(it6Var) ? 4 : 2) | (b33Var2.i(f13Var) ? 32 : 16);
        final byte b3 = 0;
        if (b33Var2.S(i9 & 1, (i9 & 147) != 146)) {
            Object objP = b33Var2.P();
            zh0 zh0Var3 = kf1.a;
            if (objP == zh0Var3) {
                objP = n62.N(Boolean.FALSE);
                b33Var2.k0(objP);
            }
            final zq5 zq5Var = (zq5) objP;
            int i10 = i9 & 14;
            int i11 = i9 & 112;
            boolean z4 = (i10 == 4 || b33Var2.i(it6Var)) | (i11 == 32);
            Object objP2 = b33Var2.P();
            if (z4 || objP2 == zh0Var3) {
                objP2 = new f13() { // from class: hr6
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b4 = b3;
                        dj9 dj9Var = dj9.a;
                        zq5 zq5Var2 = zq5Var;
                        f13 f13Var2 = f13Var;
                        it6 it6Var3 = it6Var;
                        switch (b4) {
                            case 0:
                                lu7 lu7VarA = it6Var3.A();
                                hu7 hu7Var = hu7.a;
                                if (!tt3.o0(lu7VarA, hu7Var)) {
                                    it6Var3.i0(hu7Var);
                                    break;
                                } else if (!it6Var3.y()) {
                                    f13Var2.a();
                                    break;
                                } else {
                                    zq5Var2.setValue(Boolean.TRUE);
                                    break;
                                }
                            default:
                                if (!it6Var3.y()) {
                                    f13Var2.a();
                                    break;
                                } else {
                                    zq5Var2.setValue(Boolean.TRUE);
                                    break;
                                }
                        }
                        return dj9Var;
                    }
                };
                b33Var2.k0(objP2);
            }
            sd0.a(false, (f13) objP2, b33Var2, 0, 1);
            byte b4 = 18;
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var2.b0(1194143584);
                String strI = un9.i(R.string.poster_leave_title, b33Var2);
                String strI2 = un9.i(R.string.poster_leave_text, b33Var2);
                String strI3 = un9.i(R.string.poster_leave, b33Var2);
                String strI4 = un9.i(R.string.poster_stay, b33Var2);
                boolean z5 = i11 == 32;
                Object objP3 = b33Var2.P();
                if (z5 || objP3 == zh0Var3) {
                    objP3 = new w40(f13Var, zq5Var, (byte) 9);
                    b33Var2.k0(objP3);
                }
                f13 f13Var2 = (f13) objP3;
                Object objP4 = b33Var2.P();
                if (objP4 == zh0Var3) {
                    objP4 = new o56(zq5Var, b4);
                    b33Var2.k0(objP4);
                }
                f13 f13Var3 = (f13) objP4;
                i3 = i10;
                b2 = 18;
                i4 = 0;
                f72.s(strI, strI2, strI3, strI4, f13Var2, f13Var3, false, null, b33Var2, 196608, 192);
                b33Var = b33Var2;
                b33Var.q(false);
            } else {
                i3 = i10;
                b2 = 18;
                b33Var = b33Var2;
                i4 = 0;
                b33Var.b0(1194569307);
                b33Var.q(false);
            }
            float fA = v62.A(((Configuration) b33Var.k(ch.a)).screenHeightDp * 0.34f, 200.0f, 330.0f) + 0.0f;
            ll5 ll5VarO = bi1.O(l68.c, bi1.m);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, i4);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarO);
            ff1.l.getClass();
            b33Var.e0();
            boolean z6 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z6) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var9 = t.O0;
            nl8.B(b33Var, ne1Var9, ka1VarA);
            ne1 ne1Var10 = t.N0;
            nl8.B(b33Var, ne1Var10, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var11 = t.P0;
            nl8.B(b33Var, ne1Var11, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var12 = t.M0;
            nl8.B(b33Var, ne1Var12, ll5VarB);
            String strI5 = un9.i(R.string.poster_editor_title, b33Var);
            boolean z7 = (i3 == 4 || b33Var.i(it6Var)) | (i11 == 32);
            Object objP5 = b33Var.P();
            if (z7 || objP5 == zh0Var3) {
                final byte b5 = 1;
                objP5 = new f13() { // from class: hr6
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b42 = b5;
                        dj9 dj9Var = dj9.a;
                        zq5 zq5Var2 = zq5Var;
                        f13 f13Var22 = f13Var;
                        it6 it6Var3 = it6Var;
                        switch (b42) {
                            case 0:
                                lu7 lu7VarA = it6Var3.A();
                                hu7 hu7Var = hu7.a;
                                if (!tt3.o0(lu7VarA, hu7Var)) {
                                    it6Var3.i0(hu7Var);
                                    break;
                                } else if (!it6Var3.y()) {
                                    f13Var22.a();
                                    break;
                                } else {
                                    zq5Var2.setValue(Boolean.TRUE);
                                    break;
                                }
                            default:
                                if (!it6Var3.y()) {
                                    f13Var22.a();
                                    break;
                                } else {
                                    zq5Var2.setValue(Boolean.TRUE);
                                    break;
                                }
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP5);
            }
            e0(strI5, (f13) objP5, rw.Y(1407693767, new jf2(it6Var, b2), b33Var), b33Var, 384, 0);
            ll5 ll5VarG0 = rr5.g0(l68.f(new e84(1.0f, true), 1.0f), 14.0f, 8.0f);
            nb0 nb0Var3 = t.j0;
            b85 b85VarC = de0.c(nb0Var3, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarG0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var9, b85VarC);
            nl8.B(b33Var, ne1Var10, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var11, b33Var);
            nl8.B(b33Var, ne1Var12, ll5VarB2);
            int i12 = 8 | i3;
            J(it6Var, b33Var, i12);
            Float fR = it6Var.r();
            e86 e86Var3 = it6Var.A;
            il5 il5Var2 = il5.b;
            pe0 pe0Var = pe0.a;
            if (fR == null) {
                b33Var.b0(-1131916550);
                b33Var.q(false);
                f2 = fA;
                ne1Var3 = ne1Var10;
                ne1Var4 = ne1Var11;
                ne1Var = ne1Var9;
                zh0Var = zh0Var3;
                ne1Var2 = ne1Var12;
                i5 = i12;
                z = false;
                e86Var = e86Var3;
                it6Var2 = it6Var;
                i6 = i3;
            } else {
                b33Var.b0(-1131916549);
                float fFloatValue = fR.floatValue();
                boolean z8 = i3 == 4 || b33Var.i(it6Var);
                Object objP6 = b33Var.P();
                if (z8 || objP6 == zh0Var3) {
                    ne1Var = ne1Var9;
                    f2 = fA;
                    i5 = i12;
                    zh0Var = zh0Var3;
                    z = false;
                    ne1Var2 = ne1Var12;
                    ne1Var3 = ne1Var10;
                    ne1Var4 = ne1Var11;
                    e86Var = e86Var3;
                    i6 = i3;
                    objP6 = new de(0, it6Var, it6.class, "cancelCutout", "cancelCutout()V", 0, (byte) 28);
                    it6Var2 = it6Var;
                    b33Var.k0(objP6);
                } else {
                    f2 = fA;
                    ne1Var3 = ne1Var10;
                    ne1Var4 = ne1Var11;
                    ne1Var = ne1Var9;
                    zh0Var = zh0Var3;
                    ne1Var2 = ne1Var12;
                    i5 = i12;
                    e86Var = e86Var3;
                    z = false;
                    it6Var2 = it6Var;
                    i6 = i3;
                }
                q(fFloatValue, (f13) ((h23) objP6), rr5.j0(pe0Var.a(il5Var2, nb0Var2), 0.0f, 10.0f, 0.0f, 0.0f, 13), b33Var, z ? 1 : 0);
                b33Var.q(z);
            }
            Float f4 = (Float) it6Var2.e0.f.getValue();
            if (f4 == null) {
                b33Var.b0(-1131655096);
                b33Var.q(z);
                zh0Var2 = zh0Var;
            } else {
                b33Var.b0(-1131655095);
                float fFloatValue2 = f4.floatValue();
                String strJ2 = un9.j(R.string.poster_enhance_running, new Object[]{Integer.valueOf((int) (fFloatValue2 * 100.0f))}, b33Var);
                sm8 sm8Var = it6Var2.e0;
                boolean zI = b33Var.i(sm8Var);
                Object objP7 = b33Var.P();
                zh0Var2 = zh0Var;
                if (zI || objP7 == zh0Var2) {
                    objP7 = new de(0, sm8Var, sm8.class, "cancel", "cancel()V", 0, (byte) 29);
                    b33Var.k0(objP7);
                }
                M(strJ2, fFloatValue2, (f13) ((h23) objP7), rr5.j0(pe0Var.a(il5Var2, nb0Var2), 0.0f, it6Var2.r() != null ? 62.0f : 10.0f, 0.0f, 0.0f, 13), b33Var, 0);
                b33Var.q(z);
            }
            jp6 jp6VarT = it6Var2.t();
            ip6 ip6Var = null;
            ip6 ip6Var2 = jp6VarT instanceof ip6 ? (ip6) jp6VarT : null;
            if (ip6Var2 != null && !((Boolean) e86Var.getValue()).booleanValue()) {
                ip6Var = ip6Var2;
            }
            if (ip6Var == null) {
                b33Var.b0(-1131241153);
                b33Var.q(z);
            } else {
                tm5 tm5Var = ip6Var.a;
                b33Var.b0(-1131241152);
                if (tm5Var == tm5.h0) {
                    strJ = um2.h(b33Var, 1856626663, R.string.poster_making_picture, b33Var, z);
                } else {
                    b33Var.b0(1856628430);
                    strJ = un9.j(tm5Var == tm5.Y ? R.string.poster_making_video : R.string.poster_making_motion_photo, new Object[]{Integer.valueOf((int) (ip6Var.b * 100.0f))}, b33Var);
                    b33Var.q(z);
                }
                String str = strJ;
                float f5 = ip6Var.b;
                boolean z9 = (i6 == 4 || b33Var.i(it6Var2)) ? true : z;
                Object objP8 = b33Var.P();
                if (z9 || objP8 == zh0Var2) {
                    f3 = f5;
                    ir6 ir6Var = new ir6(0, it6Var, it6.class, "cancelExport", "cancelExport()V", 0, (byte) 0);
                    it6Var2 = it6Var;
                    b33Var.k0(ir6Var);
                    objP8 = ir6Var;
                } else {
                    f3 = f5;
                }
                M(str, f3, (f13) ((h23) objP8), rr5.j0(pe0Var.a(il5Var2, nb0Var2), 0.0f, 10.0f, 0.0f, 0.0f, 13), b33Var, 0);
                b33Var.q(z);
            }
            if (it6Var2.p()) {
                b33Var.b0(102072252);
                ll5 ll5VarA = pe0Var.a(il5Var2, t.n0);
                nb0Var = nb0Var3;
                b85 b85VarC2 = de0.c(nb0Var, z);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarA);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                ne1Var5 = ne1Var;
                nl8.B(b33Var, ne1Var5, b85VarC2);
                ne1Var6 = ne1Var3;
                nl8.B(b33Var, ne1Var6, sb6VarM3);
                ne1Var7 = ne1Var4;
                fo0.t(iHashCode3, b33Var, ne1Var7, b33Var);
                ne1Var8 = ne1Var2;
                nl8.B(b33Var, ne1Var8, ll5VarB3);
                e86Var2 = e86Var;
                i8 = i6;
                b33 b33Var3 = b33Var;
                z2 = z;
                il5Var = il5Var2;
                i7 = i5;
                dz6.a(l68.m(il5Var2, 36.0f), -3671307979849728L, 2.5f, 0, 0.0f, b33Var3, 390, 56);
                b33Var = b33Var3;
                z3 = true;
                b33Var.q(true);
            } else {
                i7 = i5;
                z2 = z;
                i8 = i6;
                il5Var = il5Var2;
                nb0Var = nb0Var3;
                e86Var2 = e86Var;
                ne1Var5 = ne1Var;
                ne1Var6 = ne1Var3;
                ne1Var7 = ne1Var4;
                ne1Var8 = ne1Var2;
                z3 = true;
                b33Var.b0(-1130588137);
            }
            b33Var.q(z2);
            b33Var.q(z3);
            Q(it6Var2, b33Var, i7);
            b0(it6Var2, b33Var, i7);
            ll5 ll5VarH = l68.h(bi1.O(bi1.h(l68.f(il5Var, 1.0f), -66121214795448320L, oz.z), bi1.o), f2);
            b85 b85VarC3 = de0.c(nb0Var, z2);
            int iHashCode4 = Long.hashCode(b33Var.U);
            sb6 sb6VarM4 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var5, b85VarC3);
            nl8.B(b33Var, ne1Var6, sb6VarM4);
            fo0.t(iHashCode4, b33Var, ne1Var7, b33Var);
            nl8.B(b33Var, ne1Var8, ll5VarB4);
            h13Var2 = h13Var;
            yq6.l(it6Var2, h13Var2, b33Var, i8 | 56);
            b33Var.q(z3);
            b33Var.q(z3);
            if (((Boolean) e86Var2.getValue()).booleanValue()) {
                b33Var.b0(1424121723);
                v62.n(it6Var2, b33Var, i7);
            } else {
                b33Var.b0(1198119675);
            }
            b33Var.q(z2);
        } else {
            h13Var2 = h13Var;
            it6Var2 = it6Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((byte) 11, i2, (Object) it6Var2, (Object) f13Var, (Object) h13Var2);
        }
    }

    public static final Long r0(long j2) {
        return new Long(j2);
    }

    public static final void s(final th6 th6Var, final fc5 fc5Var, final ai6 ai6Var, final u15 u15Var, lf1 lf1Var, final int i2) {
        final th6 th6Var2;
        final fc5 fc5Var2;
        final ai6 ai6Var2;
        final u15 u15Var2;
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1105087611);
        byte b2 = 4;
        int i4 = (b33Var.i(th6Var) ? 4 : 2) | i2 | (b33Var.i(fc5Var) ? 32 : 16) | (b33Var.g(ai6Var) ? 256 : 128);
        if (!b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            th6Var2 = th6Var;
            fc5Var2 = fc5Var;
            ai6Var2 = ai6Var;
            u15Var2 = u15Var;
            i3 = i2;
            b33Var.V();
        } else {
            if (o32.X(th6Var, b33Var) != null) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b3 = 0;
                    zb7VarU.d = new v13(th6Var, fc5Var, ai6Var, u15Var, i2, b3) { // from class: xz2
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ th6 Y;
                        public final /* synthetic */ fc5 Z;
                        public final /* synthetic */ ai6 h0;
                        public final /* synthetic */ u15 i0;

                        {
                            this.X = b3;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b4 = this.X;
                            dj9 dj9Var = dj9.a;
                            switch (b4) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT0 = o42.t0(3081);
                                    tt3.s(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT02 = o42.t0(3081);
                                    tt3.s(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT02);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            i3 = i2;
            fj6 fj6VarI0 = I0(u15Var, b33Var, 6);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = o98.b(new nz2(u15Var, b2));
                b33Var.k0(objP);
            }
            th6Var2 = th6Var;
            u15Var2 = u15Var;
            fc5Var2 = fc5Var;
            ai6Var2 = ai6Var;
            st3.d(bo2.a.a(fj6VarI0), rw.Y(-615339963, new nq((pj8) objP, u15Var, fc5Var, th6Var, ai6Var), b33Var), b33Var, 56);
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            final byte b4 = 1;
            final int i5 = i3;
            zb7VarU2.d = new v13(th6Var2, fc5Var2, ai6Var2, u15Var2, i5, b4) { // from class: xz2
                public final /* synthetic */ byte X;
                public final /* synthetic */ th6 Y;
                public final /* synthetic */ fc5 Z;
                public final /* synthetic */ ai6 h0;
                public final /* synthetic */ u15 i0;

                {
                    this.X = b4;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b42 = this.X;
                    dj9 dj9Var = dj9.a;
                    switch (b42) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT0 = o42.t0(3081);
                            tt3.s(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT02 = o42.t0(3081);
                            tt3.s(this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT02);
                            break;
                    }
                    return dj9Var;
                }
            };
        }
    }

    public static int s0(int i2, int i3) {
        if (i2 < i3) {
            return -1;
        }
        return i2 == i3 ? 0 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(th6 th6Var, bq bqVar, ej6 ej6Var, h13 h13Var, f13 f13Var, lf1 lf1Var, int i2) {
        ej6 ej6Var2;
        b33 b33Var;
        pj8 pj8Var;
        boolean z;
        s47 s47Var;
        boolean z2;
        boolean z3;
        boolean z4;
        pe0 pe0Var;
        zq5 zq5Var;
        int i3;
        int i4;
        zq5 zq5Var2;
        do3 do3Var;
        Object obj;
        boolean z5;
        boolean z6;
        byte b2;
        Object obj2;
        ce1 ce1Var;
        boolean z7;
        boolean z8;
        u15 u15Var;
        float f2;
        il5 il5Var;
        boolean z9;
        fc5 fc5Var;
        b33 b33Var2;
        boolean z10;
        Object obj3;
        byte b3;
        u15 u15Var2;
        th6Var.getClass();
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(2127429618);
        int i5 = i2 | (b33Var3.i(th6Var) ? 4 : 2) | (b33Var3.i(bqVar) ? 32 : 16) | (b33Var3.g(ej6Var) ? 256 : 128) | (b33Var3.i(h13Var) ? 2048 : 1024) | (b33Var3.i(f13Var) ? 16384 : 8192);
        if (b33Var3.S(i5 & 1, (i5 & 9363) != 9362)) {
            fc5 fc5VarC = th6Var.c();
            aj0 aj0Var = bqVar.e;
            boolean z11 = ((ez4) b33Var3.k(i89.c)).a;
            boolean z12 = ((Configuration) b33Var3.k(ch.a)).orientation == 2;
            r02 r02Var = (r02) b33Var3.k(jg1.i);
            pj8 pj8VarV1 = aj0Var.v1(cz4.q, b33Var3, 0);
            pj8 pj8VarV12 = aj0Var.v1(cz4.r, b33Var3, 0);
            pj8 pj8VarV13 = aj0Var.v1(cz4.u, b33Var3, 0);
            pj8 pj8VarV14 = aj0Var.v1(cz4.A, b33Var3, 0);
            pj8 pj8VarV15 = aj0Var.v1(p25.g, b33Var3, 0);
            Object objP = b33Var3.P();
            Object obj4 = kf1.a;
            if (objP == obj4) {
                objP = new u15();
                b33Var3.k0(objP);
            }
            u15 u15Var3 = (u15) objP;
            boolean zA = u15Var3.a();
            Object objP2 = b33Var3.P();
            if (objP2 == obj4) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var3.k0(objP2);
            }
            zq5 zq5Var3 = (zq5) objP2;
            Object objP3 = b33Var3.P();
            if (objP3 == obj4) {
                objP3 = n62.N(null);
                b33Var3.k0(objP3);
            }
            zq5 zq5Var4 = (zq5) objP3;
            s47 s47Var2 = (s47) b33Var3.k(o47.b);
            if (s47Var2 == null) {
                b33Var3.b0(1488239908);
                Object objP4 = b33Var3.P();
                if (objP4 == obj4) {
                    objP4 = new s47();
                    b33Var3.k0(objP4);
                }
                s47Var2 = (s47) objP4;
                z = false;
                b33Var3.q(false);
                pj8Var = pj8VarV15;
            } else {
                pj8Var = pj8VarV15;
                z = false;
                b33Var3.b0(-921824423);
                b33Var3.q(false);
            }
            ce1 ce1Var2 = i52.e;
            boolean z13 = (!((Boolean) pj8VarV12.getValue()).booleanValue() || ((Boolean) pj8VarV1.getValue()).booleanValue() || z12) ? z : true;
            if (zA) {
                e86 e86Var = w05.a;
                boolean z14 = w05.a() ? true : z;
                k76 k76Var = (k76) b33Var3.k(i89.a);
                ai6 ai6Var = new ai6(k76Var.e, k76Var.f, k76Var.d, k76Var.h, k76Var.j);
                ej6Var.p = (z12 || ((Boolean) pj8VarV1.getValue()).booleanValue() || zA) ? false : true;
                int i6 = (i5 >> 3) & 112;
                int i7 = i6 | 6;
                yd5.h(u15Var3, ej6Var, z13, b33Var3, i7);
                Boolean boolValueOf = Boolean.valueOf(zA);
                boolean zH = b33Var3.h(zA);
                Object objP5 = b33Var3.P();
                if (zH || objP5 == obj4) {
                    objP5 = new b7(zA, null);
                    b33Var3.k0(objP5);
                }
                mj7.W(b33Var3, (v13) objP5, boolValueOf);
                fj6 fj6Var = (fj6) b33Var3.k(bo2.a);
                boolean zI = b33Var3.i(fj6Var) | b33Var3.g(s47Var2);
                Object objP6 = b33Var3.P();
                if (zI || objP6 == obj4) {
                    s47Var = s47Var2;
                    objP6 = new yb((Object) fj6Var, (Object) u15Var3, (Object) s47Var, (Object) zq5Var3, (ek1) null, (byte) 14);
                    b33Var3.k0(objP6);
                } else {
                    s47Var = s47Var2;
                }
                mj7.W(b33Var3, (v13) objP6, fj6Var);
                boolean zBooleanValue = ((Boolean) pj8VarV14.getValue()).booleanValue();
                if (z14 && ((Boolean) pj8Var.getValue()).booleanValue()) {
                    z2 = z11;
                    z3 = true;
                } else {
                    z2 = z11;
                    z3 = false;
                }
                int i8 = i5 << 3;
                int i9 = i8 & 112;
                boolean z15 = z13;
                boolean z16 = z2;
                ek1 ek1Var = null;
                R(ej6Var, th6Var, zBooleanValue, z3, ((Boolean) zq5Var3.getValue()).booleanValue(), b33Var3, ((i5 >> 6) & 14) | 64 | i9);
                Boolean boolValueOf2 = Boolean.valueOf(fc5VarC == null);
                Boolean boolValueOf3 = Boolean.valueOf(z12);
                Object objP7 = b33Var3.P();
                byte b4 = 6;
                if (objP7 == obj4) {
                    objP7 = new hr(zq5Var3, ek1Var, b4);
                    b33Var3.k0(objP7);
                }
                mj7.X(boolValueOf2, boolValueOf3, (v13) objP7, b33Var3);
                Object objP8 = b33Var3.P();
                if (objP8 == obj4) {
                    objP8 = new vb(zq5Var4, zq5Var3, (byte) 2);
                    b33Var3.k0(objP8);
                }
                h13 h13Var2 = (h13) objP8;
                int i10 = i5 & 896;
                boolean z17 = i10 == 256;
                Object objP9 = b33Var3.P();
                if (z17 || objP9 == obj4) {
                    objP9 = new ar(ej6Var, (byte) 2);
                    b33Var3.k0(objP9);
                }
                gv1 gv1VarB = b92.b((h13) objP9, b33Var3);
                vm vmVarA = wm.a(z14 ? 0.0f : 65.0f, null, "dock", b33Var3, 384, 10);
                b33Var3.b0(55523638);
                WeakHashMap weakHashMap = f0a.v;
                float fJ0 = r02Var.j0(lp8.c(b33Var3).e.e().d);
                b33Var3.q(false);
                il5 il5Var2 = il5.b;
                mp2 mp2Var = l68.c;
                boolean z18 = i10 == 256;
                Object objP10 = b33Var3.P();
                byte b5 = 3;
                if (z18 || objP10 == obj4) {
                    objP10 = new ar(ej6Var, b5);
                    b33Var3.k0(objP10);
                }
                ll5 ll5VarA = st3.A(mp2Var, (h13) objP10);
                Object objP11 = b33Var3.P();
                if (objP11 == obj4) {
                    objP11 = fo0.h(b33Var3);
                }
                aq5 aq5Var = (aq5) objP11;
                Object objP12 = b33Var3.P();
                if (objP12 == obj4) {
                    objP12 = new dh2((byte) 14);
                    b33Var3.k0(objP12);
                }
                ll5 ll5VarY = eh9.Y(ll5VarA, aq5Var, null, false, null, null, (f13) objP12, 28);
                boolean z19 = i10 == 256;
                Object objP13 = b33Var3.P();
                if (z19 || objP13 == obj4) {
                    z4 = false;
                    objP13 = new a13(ej6Var, null, false ? 1 : 0);
                    b33Var3.k0(objP13);
                } else {
                    z4 = false;
                }
                ll5 ll5VarA2 = b92.a(ll5VarY, gv1VarB, false, null, (x13) objP13, 188);
                nb0 nb0Var = t.j0;
                b85 b85VarC = de0.c(nb0Var, z4);
                int iHashCode = Long.hashCode(b33Var3.U);
                sb6 sb6VarM = b33Var3.m();
                ll5 ll5VarB = bi1.B(b33Var3, ll5VarA2);
                ff1.l.getClass();
                do3 do3Var2 = p74.W0;
                b33Var3.e0();
                if (b33Var3.T) {
                    b33Var3.l(do3Var2);
                } else {
                    b33Var3.n0();
                }
                ne1 ne1Var = t.O0;
                nl8.B(b33Var3, ne1Var, b85VarC);
                ne1 ne1Var2 = t.N0;
                nl8.B(b33Var3, ne1Var2, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var3 = t.P0;
                nl8.B(b33Var3, ne1Var3, numValueOf);
                nl8.y(b33Var3);
                ne1 ne1Var4 = t.M0;
                nl8.B(b33Var3, ne1Var4, ll5VarB);
                pe0 pe0Var2 = pe0.a;
                byte b6 = 8;
                if (z12) {
                    b33Var3.b0(269993693);
                    j78 j78Var = (j78) pj8VarV13.getValue();
                    boolean zBooleanValue2 = ((Boolean) pj8VarV1.getValue()).booleanValue();
                    Object objP14 = b33Var3.P();
                    if (objP14 == obj4) {
                        u15Var2 = u15Var3;
                        objP14 = new nz2(u15Var2, b6);
                        b33Var3.k0(objP14);
                    } else {
                        u15Var2 = u15Var3;
                    }
                    int i11 = i5 >> 9;
                    pe0Var = pe0Var2;
                    b33Var2 = b33Var3;
                    zq5Var = zq5Var4;
                    i3 = i5;
                    i4 = 8;
                    zq5Var2 = zq5Var3;
                    x(th6Var, bqVar, ej6Var, fc5VarC, ai6Var, j78Var, z16, zBooleanValue2, zA, ce1Var2, h13Var, f13Var, h13Var2, (f13) objP14, b33Var2, (i5 & 14) | 72 | (i5 & 112) | i10, (i11 & 112) | (i11 & 14) | 3456);
                    z8 = zA;
                    b33Var2.q(false);
                    ej6Var2 = ej6Var;
                    fc5Var = fc5VarC;
                    ce1Var = ce1Var2;
                    u15Var = u15Var2;
                    z7 = z14;
                    obj2 = obj4;
                    il5Var = il5Var2;
                    f2 = 0.0f;
                    z9 = true;
                } else {
                    pe0Var = pe0Var2;
                    zq5Var = zq5Var4;
                    i3 = i5;
                    i4 = 8;
                    zq5Var2 = zq5Var3;
                    b33Var3.b0(270198541);
                    ll5 ll5VarR0 = sg0.r0(mp2Var, new si4(lp8.c(b33Var3).e, 15));
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, 0);
                    int iHashCode2 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM2 = b33Var3.m();
                    ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarR0);
                    b33Var3.e0();
                    if (b33Var3.T) {
                        do3Var = do3Var2;
                        b33Var3.l(do3Var);
                    } else {
                        do3Var = do3Var2;
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, ne1Var, ka1VarA);
                    nl8.B(b33Var3, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
                    nl8.B(b33Var3, ne1Var4, ll5VarB2);
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    ll5 ll5VarF = l68.f(new e84(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f);
                    b85 b85VarC2 = de0.c(nb0Var, false);
                    int iHashCode3 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM3 = b33Var3.m();
                    ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarF);
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, ne1Var, b85VarC2);
                    nl8.B(b33Var3, ne1Var2, sb6VarM3);
                    fo0.t(iHashCode3, b33Var3, ne1Var3, b33Var3);
                    nl8.B(b33Var3, ne1Var4, ll5VarB3);
                    int i12 = i3 & 14;
                    o(th6Var, ej6Var, fc5VarC, ((Boolean) pj8VarV1.getValue()).booleanValue(), z15, ai6Var, u15Var3, b33Var3, 1572872 | i12 | i6);
                    if (ce1Var2 != null) {
                        b33Var3.b0(101194482);
                        Object objP15 = b33Var3.P();
                        obj = obj4;
                        if (objP15 == obj) {
                            z5 = false;
                            boolean[] zArr = {false};
                            b33Var3.k0(zArr);
                            obj3 = zArr;
                        } else {
                            z5 = false;
                            obj3 = objP15;
                        }
                        boolean[] zArr2 = (boolean[]) obj3;
                        if (zA) {
                            zArr2[z5 ? 1 : 0] = true;
                        }
                        e86 e86Var2 = hb6.a;
                        boolean z20 = (hb6.a().h || zArr2[z5 ? 1 : 0]) ? true : z5 ? 1 : 0;
                        b33Var3.q(z5);
                        z6 = z20;
                    } else {
                        obj = obj4;
                        z5 = false;
                        b33Var3.b0(-1157937117);
                        b33Var3.q(false);
                        z6 = false;
                    }
                    if (z6) {
                        b33Var3.b0(101195390);
                        D(th6Var, ce1Var2, u15Var3, b33Var3, 392 | i12);
                    } else {
                        b33Var3.b0(-1157873686);
                    }
                    b33Var3.q(z5);
                    b33Var3.q(true);
                    j78 j78Var2 = (j78) pj8VarV13.getValue();
                    boolean z21 = ce1Var2 != null ? true : z5;
                    Object objP16 = b33Var3.P();
                    if (objP16 == obj) {
                        b2 = 9;
                        objP16 = new nz2(u15Var3, b2);
                        b33Var3.k0(objP16);
                    } else {
                        b2 = 9;
                    }
                    obj2 = obj;
                    ce1Var = ce1Var2;
                    z7 = z14;
                    l(th6Var, bqVar, fc5VarC, ai6Var, j78Var2, z16, zA, z7, h13Var, f13Var, h13Var2, z21, (f13) objP16, u15Var3, false, b33Var3, i9 | 582 | (i8 & 896) | ((i3 << 18) & 1879048192), ((i3 >> 12) & 14) | 27696, 16384);
                    z8 = zA;
                    u15Var = u15Var3;
                    f2 = 0.0f;
                    il5Var = il5Var2;
                    d6.j(b33Var3, l68.h(il5Var, ((d72) vmVarA.getValue()).X + (z7 ? 0.0f : fJ0) + 0.0f));
                    z9 = true;
                    b33Var3.q(true);
                    ej6Var2 = ej6Var;
                    yd5.g(u15Var, ej6Var2, b33Var3, i7);
                    if (z15) {
                        b33Var3.b0(-961084098);
                        s(th6Var, fc5VarC, ai6Var, u15Var, b33Var3, 3080 | i12);
                        fc5Var = fc5VarC;
                        b33Var2 = b33Var3;
                        z10 = false;
                    } else {
                        fc5Var = fc5VarC;
                        b33Var2 = b33Var3;
                        z10 = false;
                        b33Var2.b0(271200554);
                    }
                    b33Var2.q(z10);
                    b33Var2.q(z10);
                }
                boolean z22 = !z7;
                Object objP17 = b33Var2.P();
                Object obj5 = obj2;
                if (objP17 == obj5) {
                    b3 = 6;
                    objP17 = new n15(b3);
                    b33Var2.k0(objP17);
                } else {
                    b3 = 6;
                }
                vf2 vf2VarA = qf2.h((h13) objP17).a(qf2.c(null, f2, 3));
                zj2 zj2VarG = qf2.g(null, 13);
                Object objP18 = b33Var2.P();
                if (objP18 == obj5) {
                    objP18 = new n15(b3);
                    b33Var2.k0(objP18);
                }
                zj2 zj2VarA = zj2VarG.a(qf2.i((h13) objP18)).a(qf2.d(null, f2, 3));
                b33 b33Var4 = b33Var2;
                mj7.G(z22, pe0Var.a(il5Var, t.q0), vf2VarA, zj2VarA, null, rw.Y(-1145648432, new iw(s47Var, th6Var, bqVar, ai6Var, z8, ce1Var, h13Var, u15Var, (byte) 3), b33Var2), b33Var4, 200064);
                int i13 = i3 & 14;
                o32.g(th6Var, b33Var4, i4 | i13);
                boolean zBooleanValue3 = ((Boolean) zq5Var2.getValue()).booleanValue();
                ah5 ah5Var = (ah5) zq5Var.getValue();
                Object objP19 = b33Var4.P();
                if (objP19 == obj5) {
                    objP19 = new yh2(zq5Var2, (byte) 4);
                    b33Var4.k0(objP19);
                }
                o42.y(th6Var, bqVar, fc5Var, zBooleanValue3, ah5Var, (f13) objP19, h13Var, b33Var4, i13 | 196680 | (i3 & 112) | (3670016 & (i3 << 9)));
                b33Var = b33Var4;
                b33Var.q(z9);
            }
        } else {
            ej6Var2 = ej6Var;
            b33Var = b33Var3;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nq(th6Var, bqVar, ej6Var2, h13Var, f13Var, i2, (byte) 3);
        }
    }

    public static int t0(long j2, long j3) {
        if (j2 < j3) {
            return -1;
        }
        return j2 == j3 ? 0 : 1;
    }

    public static final void u(f13 f13Var, ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i2, int i3) {
        ll5 ll5Var2;
        int i4;
        ce1 ce1Var2;
        ll5 ll5Var3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-680267572);
        int i5 = i2 | (b33Var.i(f13Var) ? 4 : 2);
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
            ll5Var2 = ll5Var;
        } else {
            ll5Var2 = ll5Var;
            i4 = i5 | (b33Var.g(ll5Var2) ? 32 : 16);
        }
        if (b33Var.S(i4 & 1, (i4 & 147) != 146)) {
            ll5 ll5Var4 = i6 != 0 ? il5.b : ll5Var2;
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            ll5 ll5VarF = k02.F(k02.N(l68.m(ll5Var4, 48.0f), aq5Var, 0.9f, 0.0f, b33Var, 432, 4), aq5Var, b33Var, 48);
            fk7 fk7Var = hk7.a;
            ll5 ll5VarY = eh9.Y(rr5.B(w43.c(ll5VarF, fk7Var, m43.Z, null, b33Var, 384, 124), fk7Var), aq5Var, li7.a(false, 0.0f, 0L, null, 255), false, null, null, f13Var, 28);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarY);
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
            nl8.B(b33Var, t.M0, ll5VarB);
            ce1Var2 = ce1Var;
            um2.p(6, ce1Var2, b33Var, true);
            ll5Var3 = ll5Var4;
        } else {
            ce1Var2 = ce1Var;
            b33Var.V();
            ll5Var3 = ll5Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new yj1(f13Var, ll5Var3, ce1Var2, i2, i3);
        }
    }

    public static void u0(long j2, i86 i86Var, vc9[] vc9VarArr) {
        int i2;
        while (true) {
            if (i86Var.a() <= 1) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i86Var.a() == 0) {
                    i2 = -1;
                    break;
                }
                int iA = i86Var.A();
                i3 += iA;
                if (iA != 255) {
                    i2 = i3;
                    break;
                }
            }
            int i4 = 0;
            while (true) {
                if (i86Var.a() == 0) {
                    i4 = -1;
                    break;
                }
                int iA2 = i86Var.A();
                i4 += iA2;
                if (iA2 != 255) {
                    break;
                }
            }
            int i5 = i86Var.b + i4;
            if (i4 == -1 || i4 > i86Var.a()) {
                r55.p0("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i5 = i86Var.c;
            } else if (i2 == 4 && i4 >= 8) {
                int iA3 = i86Var.A();
                int iH = i86Var.H();
                int iM = iH == 49 ? i86Var.m() : 0;
                int iA4 = i86Var.A();
                if (iH == 47) {
                    i86Var.O(1);
                }
                boolean z = iA3 == 181 && (iH == 49 || iH == 47) && iA4 == 3;
                if (iH == 49) {
                    z &= iM == 1195456820;
                }
                if (z) {
                    v0(j2, i86Var, vc9VarArr);
                }
            }
            i86Var.N(i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* JADX WARN: Type inference failed for: r0v7, types: [ll5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void v(th6 th6Var, long j2, boolean z, lf1 lf1Var, int i2) {
        b33 b33Var;
        wc5 wc5Var;
        CharSequence charSequence;
        boolean z2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1606069897);
        int i3 = i2 | (b33Var2.i(th6Var) ? 4 : 2) | (b33Var2.f(j2) ? 32 : 16);
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            fc5 fc5VarC = th6Var.c();
            e86 e86Var = th6Var.p;
            boolean zG = b33Var2.g(fc5VarC != null ? fc5VarC.a : null) | b33Var2.g((String) e86Var.getValue());
            Object objP = b33Var2.P();
            if (zG || objP == kf1.a) {
                String str = (String) e86Var.getValue();
                if (str == null) {
                    objP = (fc5VarC == null || (wc5Var = fc5VarC.d) == null || (charSequence = wc5Var.c) == null) ? null : charSequence.toString();
                    b33Var2.k0(objP);
                } else {
                    if (rp8.e0(str)) {
                        str = null;
                    }
                    if (str != null) {
                        objP = str;
                    }
                    b33Var2.k0(objP);
                }
            }
            String str2 = (String) objP;
            long j3 = z ? -4294967296L : j2;
            fj6 fj6Var = (fj6) b33Var2.k(bo2.a);
            boolean z3 = fj6Var != null && ((Boolean) fj6Var.c.getValue()).booleanValue();
            il5 il5Var = il5.b;
            ll5 ll5VarI0 = rr5.i0(l68.f(il5Var, 1.0f), 20.0f, 8.0f, 12.0f, 12.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarI0);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, ka1VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            String strI = un9.i(R.string.now_playing, b33Var2);
            rb2 rb2Var = i89.b;
            b89 b89Var = ((dh9) b33Var2.k(rb2Var)).l;
            long j4 = j3;
            il5 il5Var2 = il5Var;
            z69.b(strI, null, j4, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var2, 0, 24960, 110586);
            b33Var = b33Var2;
            if (str2 == null || rp8.e0(str2)) {
                z2 = true;
                b33Var.b0(-843300797);
                b33Var.q(false);
            } else {
                fo0.C(2.0f, -843790907, b33Var, b33Var, il5Var2);
                b89 b89VarA = b89.a(((dh9) b33Var.k(rb2Var)).g, 0L, 0L, null, new ww2(1), null, null, 0L, z ? new g08(p81.c(-72057594037927936L, 0.55f), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L), 6.0f) : null, 0, 0L, null, 0, 16769015);
                il5 il5VarJ = il5Var2;
                if (!z3) {
                    il5VarJ = st3.j(63);
                }
                il5 il5Var3 = il5VarJ;
                z2 = true;
                z69.b(str2, il5Var3, j4, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89VarA, b33Var, 0, 24576, 114680);
                b33Var = b33Var;
                b33Var.q(false);
            }
            b33Var.q(z2);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new j03(th6Var, j2, z, i2);
        }
    }

    public static void v0(long j2, i86 i86Var, vc9[] vc9VarArr) {
        int iA = i86Var.A();
        if ((iA & 64) != 0) {
            i86Var.O(1);
            int i2 = (iA & 31) * 3;
            int i3 = i86Var.b;
            for (vc9 vc9Var : vc9VarArr) {
                i86Var.N(i3);
                vc9Var.e(i2, i86Var);
                w02.L(j2 != -9223372036854775807L);
                vc9Var.a(j2, 1, i2, 0, null);
            }
        }
    }

    public static int[][] w(int i2, int i3) {
        return (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i2, i3);
    }

    public static ym0 w0(ym0... ym0VarArr) {
        List listAsList = Arrays.asList(ym0VarArr);
        return listAsList.isEmpty() ? new an0() : listAsList.size() == 1 ? (ym0) listAsList.get(0) : new zm0(listAsList);
    }

    public static final void x(final th6 th6Var, final bq bqVar, final ej6 ej6Var, final fc5 fc5Var, final ai6 ai6Var, final j78 j78Var, final boolean z, final boolean z2, final boolean z3, final y13 y13Var, final h13 h13Var, final f13 f13Var, final h13 h13Var2, final f13 f13Var2, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2064742488);
        int i5 = i2 | (b33Var2.i(th6Var) ? 4 : 2) | (b33Var2.i(bqVar) ? 32 : 16) | (b33Var2.g(ej6Var) ? 256 : 128) | (b33Var2.i(fc5Var) ? 2048 : 1024) | (b33Var2.g(ai6Var) ? 16384 : 8192) | (b33Var2.e(j78Var.ordinal()) ? 131072 : 65536) | (b33Var2.h(z) ? 1048576 : 524288) | (b33Var2.h(z2) ? 8388608 : 4194304) | (b33Var2.h(z3) ? 67108864 : 33554432) | (b33Var2.i(y13Var) ? 536870912 : 268435456);
        if ((i3 & 6) == 0) {
            i4 = i3 | (b33Var2.i(h13Var) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= b33Var2.i(f13Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= b33Var2.i(h13Var2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= b33Var2.i(f13Var2) ? 2048 : 1024;
        }
        int i6 = i4;
        if (b33Var2.S(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 1171) == 1170) ? false : true)) {
            r02 r02Var = (r02) b33Var2.k(jg1.i);
            b33Var2.b0(-57344011);
            WeakHashMap weakHashMap = f0a.v;
            float fJ0 = r02Var.j0(lp8.c(b33Var2).f.e().b);
            b33Var2.q(false);
            b33Var2.b0(-57341572);
            float fJ02 = r02Var.j0(lp8.c(b33Var2).e.e().d);
            b33Var2.q(false);
            d72 d72Var = new d72(fJ0);
            d72 d72Var2 = new d72(fJ02);
            d72 d72Var3 = d72Var.compareTo(d72Var2) >= 0 ? d72Var : d72Var2;
            vm vmVarB = wm.b(z3 ? 0.8f : 1.0f, null, "weight", b33Var2, 3072, 22);
            boolean z4 = ((Configuration) b33Var2.k(ch.a)).screenHeightDp >= 480;
            ll5 ll5VarR0 = sg0.r0(l68.c, new si4(new bj9(lp8.c(b33Var2).e, lp8.c(b33Var2).b), 15));
            float f2 = d72Var3.X;
            ll5 ll5VarJ0 = rr5.j0(ll5VarR0, 0.0f, f2, 0.0f, 24.0f + f2 + 0.0f + 65.0f + 0.0f, 5);
            el7 el7VarA = cl7.a(rw.c, t.s0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarJ0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z5 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z5) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            st3.c(l68.c(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), t.n0, rw.Y(-1391623586, new l03(z3, y13Var, th6Var, ai6Var, ej6Var, fc5Var, z2), b33Var2), b33Var2, 3120, 4);
            float fFloatValue = ((Number) vmVarB.getValue()).floatValue();
            if (fFloatValue <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            if (fFloatValue > Float.MAX_VALUE) {
                fFloatValue = Float.MAX_VALUE;
            }
            ll5 ll5VarJ02 = rr5.j0(l68.c(new e84(fFloatValue, true), 1.0f), 0.0f, fJ0, 0.0f, 0.0f, 13);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarJ02);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, ka1VarA);
            nl8.B(b33Var2, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB2);
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            d6.j(b33Var2, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            int i7 = i5 << 3;
            l(th6Var, bqVar, fc5Var, ai6Var, j78Var, z, z3, false, h13Var, f13Var, h13Var2, y13Var != null, f13Var2, null, z4, b33Var2, ((i5 >> 3) & 29360128) | (i7 & 896) | (i7 & 112) | 100663878 | (i5 & 7168) | (57344 & i5) | (458752 & i5) | (3670016 & i5) | ((i6 << 27) & 1879048192), ((i6 >> 3) & 126) | (i6 & 7168), 8192);
            b33Var = b33Var2;
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            d6.j(b33Var, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(bqVar, ej6Var, fc5Var, ai6Var, j78Var, z, z2, z3, y13Var, h13Var, f13Var, h13Var2, f13Var2, i2, i3) { // from class: vz2
                public final /* synthetic */ bq Y;
                public final /* synthetic */ ej6 Z;
                public final /* synthetic */ fc5 h0;
                public final /* synthetic */ ai6 i0;
                public final /* synthetic */ j78 j0;
                public final /* synthetic */ boolean k0;
                public final /* synthetic */ boolean l0;
                public final /* synthetic */ boolean m0;
                public final /* synthetic */ y13 n0;
                public final /* synthetic */ h13 o0;
                public final /* synthetic */ f13 p0;
                public final /* synthetic */ h13 q0;
                public final /* synthetic */ f13 r0;
                public final /* synthetic */ int s0;

                {
                    this.s0 = i3;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(73);
                    int iT02 = o42.t0(this.s0);
                    tt3.x(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, (lf1) obj, iT0, iT02);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v13 */
    public static final void y(bq bqVar, fc5 fc5Var, ai6 ai6Var, boolean z, h13 h13Var, lf1 lf1Var, int i2) {
        bq bqVar2;
        b33 b33Var;
        hl3 hl3VarF;
        ?? r5;
        Object obj;
        ?? r2;
        Object obj2;
        ai6 ai6Var2 = ai6Var;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        us usVar = rw.c;
        mb0 mb0Var = t.t0;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1531453819);
        int i3 = i2 | (b33Var2.i(bqVar) ? 4 : 2) | (b33Var2.i(fc5Var) ? 32 : 16) | (b33Var2.g(ai6Var2) ? 256 : 128) | (b33Var2.h(z) ? 2048 : 1024) | (b33Var2.i(h13Var) ? 16384 : 8192);
        if (b33Var2.S(i3 & 1, (i3 & 9363) != 9362)) {
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            Object obj3 = objP;
            if (objP == zh0Var) {
                x64[] x64VarArr = new x64[1];
                b33Var2.k0(x64VarArr);
                obj3 = x64VarArr;
            }
            x64[] x64VarArr2 = (x64[]) obj3;
            boolean zI = b33Var2.i(x64VarArr2) | ((i3 & 57344) == 16384);
            Object objP2 = b33Var2.P();
            Object obj4 = objP2;
            if (zI || objP2 == zh0Var) {
                by1 by1Var = new by1(x64VarArr2, h13Var, (byte) 12);
                b33Var2.k0(by1Var);
                obj4 = by1Var;
            }
            f13 f13Var = (f13) obj4;
            int i4 = i3 & 14;
            boolean zM = m52.M(bqVar, fc5Var, b33Var2);
            Object objP3 = b33Var2.P();
            Object obj5 = objP3;
            if (objP3 == zh0Var) {
                um umVarA = rr5.a(1.0f);
                b33Var2.k0(umVarA);
                obj5 = umVarA;
            }
            final um umVar = (um) obj5;
            boolean zG = b33Var2.g(fc5Var.a);
            Object objP4 = b33Var2.P();
            Object obj6 = objP4;
            if (zG || objP4 == zh0Var) {
                e86 e86VarN = n62.N(Boolean.valueOf(zM));
                b33Var2.k0(e86VarN);
                obj6 = e86VarN;
            }
            zq5 zq5Var = (zq5) obj6;
            Boolean boolValueOf = Boolean.valueOf(zM);
            boolean zH = b33Var2.h(zM) | b33Var2.g(zq5Var) | b33Var2.i(umVar);
            Object objP5 = b33Var2.P();
            Object obj7 = objP5;
            if (zH || objP5 == zh0Var) {
                r6 r6Var = new r6(zM, umVar, zq5Var, (ek1) null);
                b33Var2.k0(r6Var);
                obj7 = r6Var;
            }
            mj7.W(b33Var2, (v13) obj7, boolValueOf);
            if (zM) {
                e86 e86Var = di3.a;
                hl3VarF = wl1.f(null, "heart_filled");
            } else {
                e86 e86Var2 = di3.a;
                hl3VarF = wl1.f(null, "heart");
            }
            final hl3 hl3Var = hl3VarF;
            final long j2 = zM ? ai6Var2.d : ai6Var2.a;
            il5 il5Var = il5.b;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var2.b0(1897905243);
                ll5 ll5VarC0 = sg0.c0(il5Var, 3.0f, 0.0f, 2);
                el7 el7VarA = cl7.a(usVar, mb0Var, b33Var2, 48);
                int iHashCode = Long.hashCode(b33Var2.U);
                sb6 sb6VarM = b33Var2.m();
                ll5 ll5VarB = bi1.B(b33Var2, ll5VarC0);
                ff1.l.getClass();
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var4, el7VarA);
                nl8.B(b33Var2, ne1Var3, sb6VarM);
                fo0.t(iHashCode, b33Var2, ne1Var2, b33Var2);
                nl8.B(b33Var2, ne1Var, ll5VarB);
                bqVar2 = bqVar;
                boolean zI2 = (i4 == 4 || b33Var2.i(bqVar2)) | b33Var2.i(fc5Var) | b33Var2.h(zM);
                Object objP6 = b33Var2.P();
                if (zI2 || objP6 == zh0Var) {
                    r2 = 0;
                    m03 m03Var = new m03(bqVar2, fc5Var, zM, false ? 1 : 0);
                    b33Var2.k0(m03Var);
                    obj2 = m03Var;
                } else {
                    r2 = 0;
                    obj2 = objP6;
                }
                final byte b2 = 0;
                byte b3 = 1;
                u((f13) obj2, null, rw.Y(-1988485835, new v13() { // from class: n03
                    @Override // defpackage.v13
                    public final Object l(Object obj8, Object obj9) {
                        byte b4 = b2;
                        dj9 dj9Var = dj9.a;
                        zh0 zh0Var2 = kf1.a;
                        il5 il5Var2 = il5.b;
                        um umVar2 = umVar;
                        byte b5 = 2;
                        switch (b4) {
                            case 0:
                                lf1 lf1Var2 = (lf1) obj8;
                                int iIntValue = ((Integer) obj9).intValue();
                                b33 b33Var3 = (b33) lf1Var2;
                                if (!b33Var3.S(1 & iIntValue, (iIntValue & 3) != 2)) {
                                    b33Var3.V();
                                    break;
                                } else {
                                    String strI = un9.i(R.string.look_like, b33Var3);
                                    ll5 ll5VarM = l68.m(il5Var2, 22.0f);
                                    boolean zI3 = b33Var3.i(umVar2);
                                    Object objP7 = b33Var3.P();
                                    if (zI3 || objP7 == zh0Var2) {
                                        objP7 = new cc1(umVar2, (byte) 3);
                                        b33Var3.k0(objP7);
                                    }
                                    fi3.a(hl3Var, strI, yd5.C(ll5VarM, (h13) objP7), j2, b33Var3, 0, 0);
                                    break;
                                }
                            default:
                                lf1 lf1Var3 = (lf1) obj8;
                                int iIntValue2 = ((Integer) obj9).intValue();
                                b33 b33Var4 = (b33) lf1Var3;
                                if (!b33Var4.S(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                                    b33Var4.V();
                                    break;
                                } else {
                                    String strI2 = un9.i(R.string.look_like, b33Var4);
                                    ll5 ll5VarM2 = l68.m(il5Var2, 26.0f);
                                    boolean zI4 = b33Var4.i(umVar2);
                                    Object objP8 = b33Var4.P();
                                    if (zI4 || objP8 == zh0Var2) {
                                        objP8 = new cc1(umVar2, b5);
                                        b33Var4.k0(objP8);
                                    }
                                    fi3.a(hl3Var, strI2, yd5.C(ll5VarM2, (h13) objP8), j2, b33Var4, 0, 0);
                                    break;
                                }
                        }
                        return dj9Var;
                    }
                }, b33Var2), b33Var2, 384, 2);
                d6.j(b33Var2, l68.o(il5Var, 2.0f));
                boolean zI3 = b33Var2.i(x64VarArr2);
                Object objP7 = b33Var2.P();
                Object obj8 = objP7;
                if (zI3 || objP7 == zh0Var) {
                    o03 o03Var = new o03(x64VarArr2, r2);
                    b33Var2.k0(o03Var);
                    obj8 = o03Var;
                }
                ai6Var2 = ai6Var;
                u(f13Var, dt1.f0(il5Var, (h13) obj8), rw.Y(-237550306, new lz2(ai6Var2, b3), b33Var2), b33Var2, 384, 0);
                b33Var2.q(true);
                b33Var2.q(r2);
                b33Var = b33Var2;
            } else {
                byte b4 = 2;
                bqVar2 = bqVar;
                b33Var2.b0(1898730680);
                el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var2, 48);
                int iHashCode2 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM2 = b33Var2.m();
                ll5 ll5VarB2 = bi1.B(b33Var2, il5Var);
                ff1.l.getClass();
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var4, el7VarA2);
                nl8.B(b33Var2, ne1Var3, sb6VarM2);
                fo0.t(iHashCode2, b33Var2, ne1Var2, b33Var2);
                nl8.B(b33Var2, ne1Var, ll5VarB2);
                boolean zI4 = (i4 == 4 || b33Var2.i(bqVar2)) | b33Var2.i(fc5Var) | b33Var2.h(zM);
                Object objP8 = b33Var2.P();
                if (zI4 || objP8 == zh0Var) {
                    r5 = 1;
                    m03 m03Var2 = new m03(bqVar2, fc5Var, zM, true ? 1 : 0);
                    b33Var2.k0(m03Var2);
                    obj = m03Var2;
                } else {
                    r5 = 1;
                    obj = objP8;
                }
                final byte b5 = 1;
                ah.f((f13) obj, null, false, null, null, null, rw.Y(1702429599, new v13() { // from class: n03
                    @Override // defpackage.v13
                    public final Object l(Object obj82, Object obj9) {
                        byte b42 = b5;
                        dj9 dj9Var = dj9.a;
                        zh0 zh0Var2 = kf1.a;
                        il5 il5Var2 = il5.b;
                        um umVar2 = umVar;
                        byte b52 = 2;
                        switch (b42) {
                            case 0:
                                lf1 lf1Var2 = (lf1) obj82;
                                int iIntValue = ((Integer) obj9).intValue();
                                b33 b33Var3 = (b33) lf1Var2;
                                if (!b33Var3.S(1 & iIntValue, (iIntValue & 3) != 2)) {
                                    b33Var3.V();
                                    break;
                                } else {
                                    String strI = un9.i(R.string.look_like, b33Var3);
                                    ll5 ll5VarM = l68.m(il5Var2, 22.0f);
                                    boolean zI32 = b33Var3.i(umVar2);
                                    Object objP72 = b33Var3.P();
                                    if (zI32 || objP72 == zh0Var2) {
                                        objP72 = new cc1(umVar2, (byte) 3);
                                        b33Var3.k0(objP72);
                                    }
                                    fi3.a(hl3Var, strI, yd5.C(ll5VarM, (h13) objP72), j2, b33Var3, 0, 0);
                                    break;
                                }
                            default:
                                lf1 lf1Var3 = (lf1) obj82;
                                int iIntValue2 = ((Integer) obj9).intValue();
                                b33 b33Var4 = (b33) lf1Var3;
                                if (!b33Var4.S(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                                    b33Var4.V();
                                    break;
                                } else {
                                    String strI2 = un9.i(R.string.look_like, b33Var4);
                                    ll5 ll5VarM2 = l68.m(il5Var2, 26.0f);
                                    boolean zI42 = b33Var4.i(umVar2);
                                    Object objP82 = b33Var4.P();
                                    if (zI42 || objP82 == zh0Var2) {
                                        objP82 = new cc1(umVar2, b52);
                                        b33Var4.k0(objP82);
                                    }
                                    fi3.a(hl3Var, strI2, yd5.C(ll5VarM2, (h13) objP82), j2, b33Var4, 0, 0);
                                    break;
                                }
                        }
                        return dj9Var;
                    }
                }, b33Var2), b33Var2, 1572864, 62);
                boolean zI5 = b33Var2.i(x64VarArr2);
                Object objP9 = b33Var2.P();
                Object obj9 = objP9;
                if (zI5 || objP9 == zh0Var) {
                    o03 o03Var2 = new o03(x64VarArr2, r5);
                    b33Var2.k0(o03Var2);
                    obj9 = o03Var2;
                }
                ai6Var2 = ai6Var;
                ah.f(f13Var, dt1.f0(il5Var, (h13) obj9), false, null, null, null, rw.Y(-1485068024, new lz2(ai6Var2, b4), b33Var2), b33Var2, 1572864, 60);
                b33 b33Var3 = b33Var2;
                b33Var3.q(r5);
                b33Var3.q(false);
                b33Var = b33Var3;
            }
        } else {
            bqVar2 = bqVar;
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new c03(bqVar2, fc5Var, ai6Var2, z, h13Var, i2);
        }
    }

    public static final String y0(long j2) {
        long j3 = j2 / 1000;
        if (j3 < 0) {
            j3 = 0;
        }
        long j4 = j3 / 86400;
        long j5 = (j3 % 86400) / 3600;
        long j6 = (j3 % 3600) / 60;
        long j7 = j3 % 60;
        return j4 > 0 ? String.format("%d:%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6), Long.valueOf(j7)}, 4)) : j5 > 0 ? String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j5), Long.valueOf(j6), Long.valueOf(j7)}, 3)) : String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j6), Long.valueOf(j7)}, 2));
    }

    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [dc2, ve7] */
    /* JADX WARN: Type inference failed for: r14v4 */
    public static final void z(fc5 fc5Var, lf1 lf1Var, int i2) {
        Uri uri;
        ?? r14;
        Object obj;
        int i3;
        g80 g80Var;
        h80 h80Var;
        wc5 wc5Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1027166910);
        int i4 = (b33Var.i(fc5Var) ? 4 : 2) | i2;
        if (b33Var.S(i4 & 1, (i4 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            ek1 ek1Var = null;
            Uri uri2 = (fc5Var == null || (wc5Var = fc5Var.d) == null) ? null : wc5Var.n;
            Object objP = b33Var.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = n62.N(null);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            boolean zI = b33Var.i(uri2) | b33Var.i(context);
            Object objP2 = b33Var.P();
            if (zI || objP2 == obj2) {
                gb gbVar = new gb(uri2, context, zq5Var, ek1Var, (byte) 13);
                uri = uri2;
                r14 = 0;
                b33Var.k0(gbVar);
                objP2 = gbVar;
            } else {
                uri = uri2;
                r14 = 0;
            }
            mj7.W(b33Var, (v13) objP2, uri);
            g80 g80Var2 = (g80) zq5Var.getValue();
            e86 e86Var = hb6.a;
            if (hb6.a().e) {
                b33Var.b0(735085818);
                wp3 wp3VarP = k02.P("backdrop", b33Var, 0);
                obj = obj2;
                up3 up3VarL = k02.l(wp3VarP, 0.0f, 360.0f, rw.J(rw.h0(80000, 0, ec2.c, 2), r14, 0L, 6), "turn", b33Var, 29112, 0);
                zg9 zg9VarH0 = rw.h0(12000, 0, r14, 6);
                ve7 ve7Var = ve7.Y;
                g80Var = g80Var2;
                up3 up3VarL2 = k02.l(wp3VarP, 1.0f, 1.14f, rw.J(zg9VarH0, ve7Var, 0L, 4), "breathe", b33Var, 29112, 0);
                up3 up3VarL3 = k02.l(wp3VarP, 0.0f, 1.0f, rw.J(rw.h0(23000, 0, r14, 6), ve7Var, 0L, 4), "drift", b33Var, 29112, 0);
                boolean zG = b33Var.g(up3VarL) | b33Var.g(up3VarL2) | b33Var.g(up3VarL3);
                Object objP3 = b33Var.P();
                if (zG || objP3 == obj) {
                    objP3 = new h80(up3VarL, up3VarL2, up3VarL3);
                    b33Var.k0(objP3);
                }
                i3 = 0;
                b33Var.q(false);
                h80Var = (h80) objP3;
            } else {
                obj = obj2;
                i3 = 0;
                g80Var = g80Var2;
                b33Var.b0(1312853019);
                b33Var.q(false);
                h80Var = r14;
            }
            g80 g80Var3 = g80Var;
            vm vmVarA = w58.a(g80Var != null ? g80Var3.b : -64425720620777472L, rw.h0(900, i3, r14, 6), "top", b33Var, 432, 8);
            vm vmVarA2 = w58.a(g80Var3 != null ? g80Var3.c : -70078425863290880L, rw.h0(900, i3, r14, 6), "bottom", b33Var, 432, 8);
            mp2 mp2Var = l68.c;
            boolean zG2 = b33Var.g(vmVarA) | b33Var.g(vmVarA2);
            Object objP4 = b33Var.P();
            if (zG2 || objP4 == obj) {
                objP4 = new bp1(vmVarA, vmVarA2, (byte) 1);
                b33Var.k0(objP4);
            }
            st3.c(y06.K(mp2Var, (h13) objP4), t.n0, rw.Y(1604208920, new w(g80Var3, h80Var, (byte) 19), b33Var), b33Var, 3120, 4);
            b33Var = b33Var;
            de0.a(bi1.g(mp2Var, n69.F(r55.Z(new p81(8286623314361712640L), new p81(-8358680908399640576L), new p81(-3386706919782612992L)), 0.0f, 0.0f, 14)), b33Var, 6);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w0(fc5Var, i2, (byte) 27);
        }
    }

    public static final String z0(long j2) {
        long j3 = j2 / 1000;
        long j4 = j3 / 3600;
        long j5 = (j3 / 60) % 60;
        long j6 = j3 % 60;
        return j4 > 0 ? String.format(Locale.ROOT, "%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)}, 3)) : String.format(Locale.ROOT, "%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j5), Long.valueOf(j6)}, 2));
    }

    public n69 B0(Context context, Object obj) {
        return null;
    }

    public abstract Object G0(Intent intent, int i2);

    public abstract Intent x0(Context context, Object obj);
}

package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Path;
import android.graphics.RectF;
import android.hardware.camera2.CameraCharacteristics;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import java.io.File;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class mj7 implements pt1, rf1 {
    public static final ce1 c;
    public static final ce1 d;
    public static final ce1 e;
    public static final ce1 f;
    public static final ce1 g;
    public static final jm8 l;
    public static final bh9 r;
    public static hl3 w;
    public static final short[][] a = {new short[]{10048, 7112, 4248}, new short[]{15200, 8784, 0}, new short[]{26208, 3280, 0}};
    public static final ce1 b = new ce1(-932571371, false, new de1(0));
    public static final k42 h = new k42();
    public static final float[][] i = {new float[]{1.0f, 0.0f, 0.0f, 1.0f}, new float[]{-1.0f, 0.0f, 0.0f, 1.0f}, new float[]{0.0f, 1.0f, 0.0f, 1.0f}, new float[]{0.0f, -1.0f, 0.0f, 1.0f}, new float[]{0.0f, 0.0f, 1.0f, 1.0f}, new float[]{0.0f, 0.0f, -1.0f, 1.0f}};
    public static final i76 j = new i76();
    public static final d87 k = new d87(m87.Z, 214.0f, 0.16f);
    public static final Object m = new Object();
    public static final bh9 n = new bh9(new nk9(6), new nk9(23));
    public static final bh9 o = new bh9(new nk9(7), new nk9(8));
    public static final bh9 p = new bh9(new nk9(9), new nk9(10));
    public static final bh9 q = new bh9(new nk9(11), new nk9(12));
    public static final bh9 s = new bh9(new nk9(15), new nk9(16));
    public static final bh9 t = new bh9(new nk9(17), new nk9(18));
    public static final bh9 u = new bh9(new nk9(19), new nk9(20));
    public static final bh9 v = new bh9(new nk9(21), new nk9(22));

    static {
        byte b2 = 1;
        c = new ce1(1670727465, false, new de1(b2));
        byte b3 = 2;
        d = new ce1(-1408202720, false, new he1(b3));
        byte b4 = 13;
        e = new ce1(886905571, false, new le1(b4));
        byte b5 = 14;
        f = new ce1(-331567534, false, new le1(b5));
        g = new ce1(1017140556, false, new oe1(b2));
        l = new jm8(b3);
        r = new bh9(new nk9(b4), new nk9(b5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final st A0(lp0 lp0Var) {
        lp0Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES;
        key.getClass();
        int[] iArr = {0};
        Object objH = ((uk0) lp0Var).h(key);
        if (objH != 0) {
            iArr = objH;
        }
        return new st(iArr);
    }

    public static final hl3 B0() {
        hl3 hl3Var = w;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(18.3f, 5.71f);
        w86VarD.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86VarD.h(12.0f, 10.59f);
        w86VarD.h(7.11f, 5.7f);
        w86VarD.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86VarD.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarD.h(10.59f, 12.0f);
        w86VarD.h(5.7f, 16.89f);
        w86VarD.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarD.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarD.h(12.0f, 13.41f);
        w86VarD.i(4.89f, 4.89f);
        w86VarD.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarD.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86VarD.h(13.41f, 12.0f);
        w86VarD.i(4.89f, -4.89f);
        w86VarD.e(0.38f, -0.38f, 0.38f, -1.02f, 0.0f, -1.4f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        w = hl3VarD;
        return hl3VarD;
    }

    public static Object C0(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return l4.e(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static final int D0(lp0 lp0Var, int i2) {
        lp0Var.getClass();
        return y0(lp0Var).contains(Integer.valueOf(i2)) ? i2 : y0(lp0Var).contains(1) ? 1 : 0;
    }

    public static void E0(List list) throws nz1 {
        if (list.isEmpty()) {
            return;
        }
        int i2 = 0;
        do {
            try {
                ((oz1) list.get(i2)).d();
                i2++;
            } catch (nz1 e2) {
                for (int i3 = i2 - 1; i3 >= 0; i3--) {
                    ((oz1) list.get(i3)).b();
                }
                throw e2;
            }
        } while (i2 < list.size());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0779  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x07d3  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0826  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0837  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0851  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x08c6  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0939  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x093f  */
    /* JADX WARN: Type inference failed for: r9v18, types: [ce1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void F(oe9 oe9Var, h13 h13Var, ll5 ll5Var, vf2 vf2Var, zj2 zj2Var, v13 v13Var, r24 r24Var, boolean z, ce1 ce1Var, lf1 lf1Var, int i2, int i3) {
        boolean z2;
        ll5 ll5Var2;
        boolean z3;
        ce1 ce1Var2;
        boolean z4;
        ek1 ek1Var;
        p28 p28Var;
        float f2;
        pv0 pv0Var;
        dp9 dp9Var;
        zj2 zj2Var2;
        zq5 zq5VarT;
        boolean zG;
        Object objP;
        boolean z5;
        Object objP2;
        Object objP3;
        dp9 dp9Var2;
        vf2 vf2Var2;
        p28 p28Var2;
        boolean z6;
        i78 i78Var;
        pv0 pv0Var2;
        boolean z7;
        boolean z8;
        boolean z9;
        p28 p28Var3;
        bh9 bh9Var;
        oe9 oe9Var2;
        zh0 zh0Var;
        boolean z10;
        byte b2;
        he9 he9Var;
        he9 he9Var2;
        he9 he9Var3;
        pv0 pv0Var3;
        h91 h91VarF;
        zj2 zj2Var3;
        ll5 ll5Var3;
        p28 p28Var4;
        vf2 vf2Var3;
        ll5 ll5Var4;
        boolean z11;
        boolean zBooleanValue;
        boolean z12;
        boolean z13;
        he9 he9Var4;
        boolean z14;
        he9 he9Var5;
        he9 he9Var6;
        boolean z15;
        he9 he9Var7;
        he9 he9VarK;
        boolean zI;
        Object objP4;
        p28 p28Var5;
        zj2 zj2Var4;
        vf2 vf2Var4;
        boolean zH;
        Object objP5;
        Object objP6;
        ce1 ce1Var3;
        kf2 kf2VarQ0;
        ce1 ce1Var4;
        ce1 ce1Var5 = ce1Var;
        e86 e86Var = oe9Var.e;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(978633943);
        int i4 = (i2 & 6) == 0 ? (b33Var.g(oe9Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= b33Var.i(h13Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= b33Var.g(vf2Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= b33Var.g(zj2Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= b33Var.i(v13Var) ? 131072 : 65536;
        }
        int i5 = i4 | 1572864;
        if ((12582912 & i2) == 0) {
            i5 |= b33Var.i(r24Var) ? 8388608 : 4194304;
        }
        int i6 = i3 & 256;
        if (i6 != 0) {
            i5 |= 100663296;
            z2 = z;
        } else {
            z2 = z;
            if ((i2 & 100663296) == 0) {
                i5 |= b33Var.h(z2) ? 67108864 : 33554432;
            }
        }
        if ((i2 & 805306368) == 0) {
            i5 |= b33Var.i(ce1Var5) ? 536870912 : 268435456;
        }
        if (b33Var.S(i5 & 1, (i5 & 306783379) != 306783378)) {
            boolean z16 = i6 != 0 ? false : z2;
            e86 e86Var2 = oe9Var.d;
            Object value = e86Var.getValue();
            if (z16 || ((Boolean) h13Var.b(e86Var2.getValue())).booleanValue() || ((Boolean) h13Var.b(oe9Var.c())).booleanValue() || ((value != null && ((Boolean) h13Var.b(value)).booleanValue()) || oe9Var.h() || oe9Var.d())) {
                b33Var.b0(246708267);
                int i7 = i5 & 14;
                int i8 = i7 | 48;
                z4 = z16;
                int i9 = i8 & 14;
                int i10 = i5;
                boolean z17 = ((i9 ^ 6) > 4 && b33Var.g(oe9Var)) || (i8 & 6) == 4;
                Object objP7 = b33Var.P();
                zh0 zh0Var2 = kf1.a;
                if (z17 || objP7 == zh0Var2) {
                    objP7 = oe9Var.c();
                    b33Var.k0(objP7);
                }
                if (oe9Var.h()) {
                    objP7 = oe9Var.c();
                }
                b33Var.b0(-1260162954);
                kf2 kf2VarQ02 = Q0(oe9Var, h13Var, objP7, b33Var);
                b33Var.q(false);
                Object value2 = e86Var2.getValue();
                b33Var.b0(-1260162954);
                kf2 kf2VarQ03 = Q0(oe9Var, h13Var, value2, b33Var);
                b33Var.q(false);
                int i11 = i9 | 3072;
                int i12 = (i11 & 14) ^ 6;
                boolean z18 = (i12 > 4 && b33Var.g(oe9Var)) || (i11 & 6) == 4;
                Object objP8 = b33Var.P();
                if (z18 || objP8 == zh0Var2) {
                    objP8 = new oe9(new cr5(kf2VarQ02), oe9Var, wl1.n(oe9Var.c, " > EnterExitTransition"));
                    b33Var.k0(objP8);
                }
                oe9 oe9Var3 = (oe9) objP8;
                boolean zG2 = ((i12 > 4 && b33Var.g(oe9Var)) || (i11 & 6) == 4) | b33Var.g(oe9Var3);
                Object objP9 = b33Var.P();
                if (zG2 || objP9 == zh0Var2) {
                    objP9 = new rm8((Object) oe9Var, (Object) oe9Var3, (byte) 19);
                    b33Var.k0(objP9);
                }
                R(oe9Var3, (h13) objP9, b33Var);
                if (oe9Var.h()) {
                    oe9Var3.k(kf2VarQ02, kf2VarQ03);
                } else {
                    oe9Var3.l(kf2VarQ03);
                    oe9Var3.l.setValue(Boolean.FALSE);
                }
                if (oe9Var.h()) {
                    b33Var.b0(782538635);
                    b33Var.q(false);
                } else {
                    b33Var.b0(782386797);
                    Object value3 = e86Var.getValue();
                    if (value3 == null) {
                        b33Var.b0(782437481);
                        b33Var.q(false);
                        kf2VarQ0 = null;
                    } else {
                        b33Var.b0(782437482);
                        b33Var.b0(-1260162954);
                        kf2VarQ0 = Q0(oe9Var, h13Var, value3, b33Var);
                        b33Var.q(false);
                        b33Var.q(false);
                    }
                    e86 e86Var3 = oe9Var3.d;
                    e86 e86Var4 = oe9Var3.e;
                    Object value4 = e86Var4.getValue();
                    boolean z19 = value4 != null && kf2VarQ0 == null && tt3.o0(e86Var3.getValue(), oe9Var3.c());
                    e86Var4.setValue(kf2VarQ0);
                    if (z19) {
                        oe9Var3.f.setValue(new ke9(value4, e86Var3.getValue()));
                        oe9Var3.a.b.setValue(value4);
                        if (oe9Var3.h.h() == Long.MIN_VALUE) {
                            oe9Var3.i.setValue(Boolean.TRUE);
                        }
                        r98 r98Var = oe9Var3.j;
                        int size = r98Var.size();
                        for (int i13 = 0; i13 < size; i13++) {
                            ((le9) r98Var.get(i13)).j0.i(-2.0f);
                        }
                    }
                    b33Var.q(false);
                }
                boolean z20 = i7 == 4;
                Object objP10 = b33Var.P();
                if (z20 || objP10 == zh0Var2) {
                    objP10 = new p28();
                    b33Var.k0(objP10);
                }
                p28 p28Var6 = (p28) objP10;
                if (r24Var != null) {
                    p28Var6.getClass();
                }
                p28Var6.b = r24Var;
                o22 o22Var = qf2.a;
                e86 e86Var5 = p28Var6.a;
                b33Var.b0(-31257052);
                b33Var.q(false);
                boolean z21 = (oe9Var3.e.getValue() == null || p28Var6.b == null) ? false : true;
                boolean z22 = oe9Var3.c() == oe9Var3.d.getValue();
                hr5 hr5VarA = p28Var6.a();
                hr5 hr5Var = hr5.Y;
                hr5 hr5Var2 = hr5.h0;
                hr5 hr5Var3 = hr5.i0;
                if (!z21) {
                    ek1Var = null;
                    if (hr5VarA == hr5Var || hr5VarA == hr5.Z || hr5VarA == hr5Var2) {
                        e86Var5.setValue(hr5Var3);
                        jp9 jp9Var = p28Var6.x;
                        if (jp9Var != null) {
                            float fB = gp9.b(jp9Var.b());
                            Float fValueOf = Float.valueOf(fB);
                            if (Float.isNaN(fB)) {
                                fValueOf = null;
                            }
                            float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
                            p28Var6.y = new so(fFloatValue);
                            float fB2 = gp9.b(0L);
                            Float fValueOf2 = Float.valueOf(fB2);
                            if (Float.isNaN(fB2)) {
                                fValueOf2 = null;
                            }
                            float fFloatValue2 = fValueOf2 != null ? fValueOf2.floatValue() : 0.0f;
                            float fC = gp9.c(0L);
                            Float fValueOf3 = Float.valueOf(fC);
                            if (Float.isNaN(fC)) {
                                fValueOf3 = null;
                            }
                            p28Var6.z = new to(fFloatValue2, fValueOf3 != null ? fValueOf3.floatValue() : 0.0f);
                        }
                    }
                } else if (hr5VarA == hr5.X || hr5VarA == hr5Var3) {
                    p28Var6.c.v();
                    if (z22) {
                        hr5Var = hr5Var2;
                    }
                    e86Var5.setValue(hr5Var);
                    ek1Var = null;
                    p28Var6.y = null;
                    p28Var6.z = null;
                } else {
                    ek1Var = null;
                }
                Boolean boolValueOf = Boolean.valueOf(z21);
                boolean zH2 = b33Var.h(z21) | b33Var.h(z22) | b33Var.i(p28Var6);
                Object objP11 = b33Var.P();
                if (zH2 || objP11 == zh0Var2) {
                    objP11 = new pf2(z21, z22, p28Var6, ek1Var, (byte) 0);
                    b33Var.k0(objP11);
                }
                W(b33Var, (v13) objP11, boolValueOf);
                boolean zI2 = b33Var.i(p28Var6);
                Object objP12 = b33Var.P();
                byte b3 = 5;
                if (zI2 || objP12 == zh0Var2) {
                    objP12 = new il1(p28Var6, b3);
                    b33Var.k0(objP12);
                }
                qf2.a(oe9Var3, (f13) objP12, b33Var, 0);
                e86 e86Var6 = oe9Var3.d;
                boolean zG3 = b33Var.g(oe9Var3);
                Object objP13 = b33Var.P();
                if (zG3 || objP13 == zh0Var2) {
                    objP13 = n62.N(vf2Var);
                    b33Var.k0(objP13);
                }
                zq5 zq5Var = (zq5) objP13;
                Object objC = oe9Var3.c();
                Object value5 = e86Var6.getValue();
                kf2 kf2Var = kf2.Z;
                kf2 kf2Var2 = kf2.Y;
                if (objC == value5 && oe9Var3.c() == kf2Var2) {
                    if (oe9Var3.h()) {
                        zq5Var.setValue(vf2Var);
                    } else {
                        zq5Var.setValue(vf2.b);
                    }
                } else if (e86Var6.getValue() != kf2Var) {
                    zq5Var.setValue(((vf2) zq5Var.getValue()).a(vf2.b.a(vf2Var)));
                }
                vf2 vf2Var5 = (vf2) zq5Var.getValue();
                boolean zG4 = b33Var.g(oe9Var3);
                Object objP14 = b33Var.P();
                if (zG4 || objP14 == zh0Var2) {
                    objP14 = n62.N(zj2Var);
                    b33Var.k0(objP14);
                }
                zq5 zq5Var2 = (zq5) objP14;
                if (oe9Var3.c() != e86Var6.getValue() || oe9Var3.c() != kf2Var2) {
                    if (e86Var6.getValue() != kf2Var2) {
                        if (p28Var6.c()) {
                            zj2Var2 = (zj2) zq5Var2.getValue();
                            p28Var = p28Var6;
                            f2 = 1.0f;
                        } else {
                            lf2 lf2Var = ((zj2) zq5Var2.getValue()).a;
                            kn2 kn2Var = ((zj2) zq5Var2.getValue()).a.a;
                            kn2 kn2Var2 = kn2Var != null ? new kn2(1.0f, kn2Var.b) : null;
                            bp7 bp7Var = ((zj2) zq5Var2.getValue()).a.d;
                            p28Var = p28Var6;
                            bp7 bp7Var2 = bp7Var != null ? new bp7(1.0f, bp7Var.b, bp7Var.c) : null;
                            i78 i78Var2 = ((zj2) zq5Var2.getValue()).a.b;
                            i78 i78Var3 = i78Var2 != null ? new i78(qf2.a, i78Var2.b) : null;
                            pv0 pv0Var4 = ((zj2) zq5Var2.getValue()).a.c;
                            if (pv0Var4 != null) {
                                f2 = 1.0f;
                                pv0Var = new pv0(pv0Var4.a, qf2.b, pv0Var4.c, pv0Var4.d);
                            } else {
                                f2 = 1.0f;
                                pv0Var = null;
                            }
                            dp9 dp9Var3 = ((zj2) zq5Var2.getValue()).a.e;
                            if (dp9Var3 != null) {
                                long j2 = dp9Var3.a;
                                dp9Var = new dp9(j2, j2, dp9Var3.c, dp9Var3.d);
                            } else {
                                dp9Var = null;
                            }
                            zj2Var2 = new zj2(new lf2(kn2Var2, i78Var3, pv0Var, bp7Var2, dp9Var, lf2Var.f, lf2Var.g));
                        }
                        zq5Var2.setValue(zj2Var2.a(zj2.b).a(zj2Var));
                    }
                    zj2 zj2Var5 = (zj2) zq5Var2.getValue();
                    zq5VarT = n62.T(v13Var, b33Var);
                    Object objL = v13Var.l(oe9Var3.c(), e86Var6.getValue());
                    zG = b33Var.g(oe9Var3) | b33Var.g(zq5VarT);
                    objP = b33Var.P();
                    if (!zG || objP == zh0Var2) {
                        objP = new m0((Object) oe9Var3, (Object) zq5VarT, (ek1) null, (byte) 5);
                        b33Var.k0(objP);
                    }
                    zq5 zq5VarO = i52.O(b33Var, (v13) objP, objL);
                    if (oe9Var3.c() != kf2Var && e86Var6.getValue() == kf2Var && ((Boolean) zq5VarO.getValue()).booleanValue()) {
                        b33Var.b0(250085035);
                        b33Var.q(false);
                        ll5Var2 = ll5Var;
                        ce1Var3 = ce1Var;
                        z10 = false;
                    } else {
                        b33Var.b0(248647379);
                        z5 = i7 != 4;
                        objP2 = b33Var.P();
                        if (!z5 || objP2 == zh0Var2) {
                            objP2 = new ko();
                            b33Var.k0(objP2);
                        }
                        ko koVar = (ko) objP2;
                        objP3 = b33Var.P();
                        if (objP3 == zh0Var2) {
                            objP3 = new un1((byte) 22);
                            b33Var.k0(objP3);
                        }
                        f13 f13Var = (f13) objP3;
                        b33Var.b0(1018346543);
                        b33Var.q(false);
                        b33Var.b0(1018554181);
                        b33Var.q(false);
                        b33Var.b0(1018736678);
                        b33Var.q(false);
                        lf2 lf2Var2 = vf2Var5.a;
                        dp9Var2 = lf2Var2.e;
                        if (dp9Var2 == null || zj2Var5.a.e != null) {
                            vf2Var2 = vf2Var5;
                            p28Var2 = p28Var;
                        } else {
                            vf2Var2 = vf2Var5;
                            p28Var2 = p28Var;
                            if (di9.a(p28Var2.e, 0L)) {
                                z6 = false;
                            }
                            i78Var = lf2Var2.b;
                            pv0Var2 = lf2Var2.c;
                            if (i78Var == null && zj2Var5.a.b == null) {
                                z7 = z6;
                                if (ms3.b(p28Var2.i, 0L)) {
                                    z8 = false;
                                }
                                z9 = (pv0Var2 == null && zj2Var5.a.c == null) ? false : true;
                                bh9 bh9Var2 = t;
                                if (z8) {
                                    p28Var3 = p28Var2;
                                    bh9Var = bh9Var2;
                                    oe9Var2 = oe9Var3;
                                    zh0Var = zh0Var2;
                                    z10 = false;
                                    b2 = 2;
                                    b33Var.b0(1019392390);
                                    b33Var.q(false);
                                    he9Var = null;
                                } else {
                                    b33Var.b0(1019286587);
                                    Object objP15 = b33Var.P();
                                    if (objP15 == zh0Var2) {
                                        objP15 = "Built-in slide";
                                        b33Var.k0("Built-in slide");
                                    }
                                    String str = (String) objP15;
                                    zh0Var = zh0Var2;
                                    p28Var3 = p28Var2;
                                    oe9Var2 = oe9Var3;
                                    b2 = 2;
                                    z10 = false;
                                    he9 he9VarK2 = kl8.k(oe9Var2, bh9Var2, str, b33Var, 384, 0);
                                    bh9Var = bh9Var2;
                                    b33Var.q(false);
                                    he9Var = he9VarK2;
                                }
                                if (z9) {
                                    b33Var.b0(1019595005);
                                    b33Var.q(z10);
                                    he9Var2 = null;
                                } else {
                                    b33Var.b0(1019484181);
                                    Object objP16 = b33Var.P();
                                    if (objP16 == zh0Var) {
                                        objP16 = "Built-in shrink/expand";
                                        b33Var.k0("Built-in shrink/expand");
                                    }
                                    he9 he9VarK3 = kl8.k(oe9Var2, u, (String) objP16, b33Var, 384, 0);
                                    b33Var.q(z10);
                                    he9Var2 = he9VarK3;
                                }
                                if (z9) {
                                    b33Var.b0(1019839037);
                                    b33Var.q(z10);
                                    he9Var3 = null;
                                } else {
                                    b33Var.b0(1019668631);
                                    Object objP17 = b33Var.P();
                                    if (objP17 == zh0Var) {
                                        objP17 = "Built-in InterruptionHandlingOffset";
                                        b33Var.k0("Built-in InterruptionHandlingOffset");
                                    }
                                    he9 he9VarK4 = kl8.k(oe9Var2, bh9Var, (String) objP17, b33Var, 384, 0);
                                    b33Var.q(z10);
                                    he9Var3 = he9VarK4;
                                }
                                boolean z23 = ((pv0Var2 != null || pv0Var2.d) && ((pv0Var3 = zj2Var5.a.c) == null || pv0Var3.d) && z9) ? z10 : true;
                                if (dp9Var2 == null || (h91VarF = p81.f(dp9Var2.a)) == null) {
                                    if (dp9Var2 == null) {
                                        h91VarF = p81.f(dp9Var2.b);
                                    } else {
                                        dp9 dp9Var4 = zj2Var5.a.e;
                                        h91VarF = dp9Var4 != null ? p81.f(dp9Var4.a) : null;
                                        if (h91VarF == null) {
                                            dp9 dp9Var5 = zj2Var5.a.e;
                                            h91VarF = dp9Var5 != null ? p81.f(dp9Var5.b) : null;
                                            if (h91VarF == null) {
                                                h91VarF = l91.e;
                                            }
                                        }
                                    }
                                }
                                ll5 ll5Var5 = il5.b;
                                if (z7) {
                                    zj2Var3 = zj2Var5;
                                    ll5Var3 = ll5Var5;
                                    p28Var4 = p28Var3;
                                    vf2Var3 = vf2Var2;
                                    b33Var.b0(1020676162);
                                    b33Var.q(z10);
                                    ll5Var4 = ll5Var3;
                                } else {
                                    b33Var.b0(1020378035);
                                    jk jkVar = jk.Z;
                                    kk kkVar = new kk(h91VarF, b2);
                                    ll5Var3 = ll5Var5;
                                    bh9 bh9Var3 = new bh9(jkVar, kkVar);
                                    Object objP18 = b33Var.P();
                                    if (objP18 == zh0Var) {
                                        objP18 = "Built-in veil";
                                        b33Var.k0("Built-in veil");
                                    }
                                    p28 p28Var7 = p28Var3;
                                    ll5 ep9Var = new ep9(oe9Var2, kl8.k(oe9Var2, bh9Var3, (String) objP18, b33Var, 384, 0), vf2Var2, zj2Var5, p28Var7);
                                    vf2Var3 = vf2Var2;
                                    zj2Var3 = zj2Var5;
                                    p28Var4 = p28Var7;
                                    b33Var.q(z10);
                                    ll5Var4 = ep9Var;
                                }
                                if (dp9Var2 == null) {
                                    zBooleanValue = dp9Var2.d;
                                } else {
                                    dp9 dp9Var6 = zj2Var3.a.e;
                                    if (dp9Var6 != null) {
                                        zBooleanValue = dp9Var6.d;
                                    } else {
                                        Boolean bool = p28Var4.b != null ? Boolean.FALSE : null;
                                        if (bool != null) {
                                            zBooleanValue = bool.booleanValue();
                                        } else {
                                            z11 = z10;
                                            z12 = (lf2Var2.a == null && zj2Var3.a.a == null && p28Var4.f == f2) ? z10 : true;
                                            z13 = (lf2Var2.d != null && zj2Var3.a.d == null && p28Var4.g == f2) ? z10 : true;
                                            bh9 bh9Var4 = n;
                                            if (z12) {
                                                b33Var.b0(-1511688190);
                                                b33Var.q(z10);
                                                he9Var4 = null;
                                            } else {
                                                b33Var.b0(-1511857635);
                                                Object objP19 = b33Var.P();
                                                if (objP19 == zh0Var) {
                                                    objP19 = "Built-in alpha";
                                                    b33Var.k0("Built-in alpha");
                                                }
                                                he9 he9VarK5 = kl8.k(oe9Var2, bh9Var4, (String) objP19, b33Var, 384, 0);
                                                b33Var.q(z10);
                                                he9Var4 = he9VarK5;
                                            }
                                            if (z13) {
                                                z14 = z13;
                                                he9Var5 = he9Var4;
                                                b33Var.b0(-1511451102);
                                                b33Var.q(z10);
                                                he9Var6 = null;
                                            } else {
                                                b33Var.b0(-1511620547);
                                                Object objP20 = b33Var.P();
                                                if (objP20 == zh0Var) {
                                                    objP20 = "Built-in scale";
                                                    b33Var.k0("Built-in scale");
                                                }
                                                z14 = z13;
                                                he9Var5 = he9Var4;
                                                he9 he9VarK6 = kl8.k(oe9Var2, bh9Var4, (String) objP20, b33Var, 384, 0);
                                                b33Var.q(z10);
                                                he9Var6 = he9VarK6;
                                            }
                                            if (z14) {
                                                z15 = z11;
                                                he9Var7 = he9Var6;
                                                b33Var.b0(-1511201118);
                                                b33Var.q(z10);
                                                he9VarK = null;
                                            } else {
                                                b33Var.b0(-1511373446);
                                                z15 = z11;
                                                he9Var7 = he9Var6;
                                                he9VarK = kl8.k(oe9Var2, qf2.c, "TransformOriginInterruptionHandling", b33Var, 384, 0);
                                                b33Var.q(z10);
                                            }
                                            zI = b33Var.i(he9Var5) | b33Var.g(vf2Var3) | b33Var.g(zj2Var3) | b33Var.i(p28Var4) | b33Var.i(he9Var7) | b33Var.g(oe9Var2) | b33Var.i(he9VarK);
                                            objP4 = b33Var.P();
                                            if (!zI || objP4 == zh0Var) {
                                                p28Var5 = p28Var4;
                                                vf2 vf2Var6 = vf2Var3;
                                                zj2Var4 = zj2Var3;
                                                objP4 = new nf2(he9Var5, p28Var5, he9Var7, oe9Var2, vf2Var6, zj2Var4, he9VarK);
                                                vf2Var4 = vf2Var6;
                                                b33Var.k0(objP4);
                                            } else {
                                                p28Var5 = p28Var4;
                                                vf2Var4 = vf2Var3;
                                                zj2Var4 = zj2Var3;
                                            }
                                            nf2 nf2Var = (nf2) objP4;
                                            ll5 ll5Var6 = !z15 ? ll5Var4 : ll5Var3;
                                            zH = b33Var.h(z23) | b33Var.g(f13Var);
                                            objP5 = b33Var.P();
                                            if (!zH || objP5 == zh0Var) {
                                                objP5 = new e60(z23, (Object) f13Var, (byte) 4);
                                                b33Var.k0(objP5);
                                            }
                                            ll5 ll5VarC = ll5Var6.c(yd5.C(ll5Var3, (h13) objP5)).c(new mf2(oe9Var2, he9Var2, he9Var3, he9Var, vf2Var4, zj2Var4, p28Var5, f13Var, nf2Var)).c(z15 ? ll5Var4 : ll5Var3);
                                            b33Var.b0(-130485473);
                                            b33Var.q(z10);
                                            ll5Var2 = ll5Var;
                                            ll5 ll5VarC2 = ll5Var2.c(ll5VarC.c(ll5Var3));
                                            objP6 = b33Var.P();
                                            if (objP6 == zh0Var) {
                                                objP6 = new bo(koVar);
                                                b33Var.k0(objP6);
                                            }
                                            bo boVar = (bo) objP6;
                                            int iHashCode = Long.hashCode(b33Var.U);
                                            sb6 sb6VarM = b33Var.m();
                                            ll5 ll5VarB = bi1.B(b33Var, ll5VarC2);
                                            ff1.l.getClass();
                                            b33Var.e0();
                                            if (b33Var.T) {
                                                b33Var.n0();
                                            } else {
                                                b33Var.l(p74.W0);
                                            }
                                            nl8.B(b33Var, t.O0, boVar);
                                            nl8.B(b33Var, t.N0, sb6VarM);
                                            nl8.s(b33Var, Integer.valueOf(iHashCode));
                                            nl8.y(b33Var);
                                            nl8.B(b33Var, t.M0, ll5VarB);
                                            ?? r9 = ce1Var;
                                            r9.d(koVar, b33Var, Integer.valueOf((i10 >> 24) & 112));
                                            b33Var.q(true);
                                            b33Var.q(z10);
                                            ce1Var3 = r9;
                                        }
                                    }
                                }
                                z11 = zBooleanValue;
                                if (lf2Var2.a == null) {
                                    if (lf2Var2.d != null) {
                                        bh9 bh9Var42 = n;
                                        if (z12) {
                                        }
                                        if (z13) {
                                        }
                                        if (z14) {
                                        }
                                        zI = b33Var.i(he9Var5) | b33Var.g(vf2Var3) | b33Var.g(zj2Var3) | b33Var.i(p28Var4) | b33Var.i(he9Var7) | b33Var.g(oe9Var2) | b33Var.i(he9VarK);
                                        objP4 = b33Var.P();
                                        if (zI) {
                                            p28Var5 = p28Var4;
                                            vf2 vf2Var62 = vf2Var3;
                                            zj2Var4 = zj2Var3;
                                            objP4 = new nf2(he9Var5, p28Var5, he9Var7, oe9Var2, vf2Var62, zj2Var4, he9VarK);
                                            vf2Var4 = vf2Var62;
                                            b33Var.k0(objP4);
                                            nf2 nf2Var2 = (nf2) objP4;
                                            if (!z15) {
                                            }
                                            zH = b33Var.h(z23) | b33Var.g(f13Var);
                                            objP5 = b33Var.P();
                                            if (!zH) {
                                                objP5 = new e60(z23, (Object) f13Var, (byte) 4);
                                                b33Var.k0(objP5);
                                                ll5 ll5VarC3 = ll5Var6.c(yd5.C(ll5Var3, (h13) objP5)).c(new mf2(oe9Var2, he9Var2, he9Var3, he9Var, vf2Var4, zj2Var4, p28Var5, f13Var, nf2Var2)).c(z15 ? ll5Var4 : ll5Var3);
                                                b33Var.b0(-130485473);
                                                b33Var.q(z10);
                                                ll5Var2 = ll5Var;
                                                ll5 ll5VarC22 = ll5Var2.c(ll5VarC3.c(ll5Var3));
                                                objP6 = b33Var.P();
                                                if (objP6 == zh0Var) {
                                                }
                                                bo boVar2 = (bo) objP6;
                                                int iHashCode2 = Long.hashCode(b33Var.U);
                                                sb6 sb6VarM2 = b33Var.m();
                                                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC22);
                                                ff1.l.getClass();
                                                b33Var.e0();
                                                if (b33Var.T) {
                                                }
                                                nl8.B(b33Var, t.O0, boVar2);
                                                nl8.B(b33Var, t.N0, sb6VarM2);
                                                nl8.s(b33Var, Integer.valueOf(iHashCode2));
                                                nl8.y(b33Var);
                                                nl8.B(b33Var, t.M0, ll5VarB2);
                                                ?? r92 = ce1Var;
                                                r92.d(koVar, b33Var, Integer.valueOf((i10 >> 24) & 112));
                                                b33Var.q(true);
                                                b33Var.q(z10);
                                                ce1Var3 = r92;
                                            }
                                        }
                                    }
                                }
                            } else {
                                z7 = z6;
                            }
                            z8 = true;
                            if (pv0Var2 == null) {
                                bh9 bh9Var22 = t;
                                if (z8) {
                                }
                                if (z9) {
                                }
                                if (z9) {
                                }
                                if (pv0Var2 != null) {
                                    if (dp9Var2 == null) {
                                        if (dp9Var2 == null) {
                                        }
                                        ll5 ll5Var52 = il5.b;
                                        if (z7) {
                                        }
                                        if (dp9Var2 == null) {
                                        }
                                        z11 = zBooleanValue;
                                        if (lf2Var2.a == null) {
                                        }
                                    }
                                } else if (dp9Var2 == null) {
                                }
                            }
                        }
                        z6 = true;
                        i78Var = lf2Var2.b;
                        pv0Var2 = lf2Var2.c;
                        if (i78Var == null) {
                            z7 = z6;
                            z8 = true;
                            if (pv0Var2 == null) {
                            }
                        }
                    }
                    b33Var.q(z10);
                    ce1Var4 = ce1Var3;
                } else if (oe9Var3.h()) {
                    zq5Var2.setValue(zj2Var);
                } else {
                    zq5Var2.setValue(zj2.b);
                }
                p28Var = p28Var6;
                f2 = 1.0f;
                zj2 zj2Var52 = (zj2) zq5Var2.getValue();
                zq5VarT = n62.T(v13Var, b33Var);
                Object objL2 = v13Var.l(oe9Var3.c(), e86Var6.getValue());
                zG = b33Var.g(oe9Var3) | b33Var.g(zq5VarT);
                objP = b33Var.P();
                if (!zG) {
                    objP = new m0((Object) oe9Var3, (Object) zq5VarT, (ek1) null, (byte) 5);
                    b33Var.k0(objP);
                    zq5 zq5VarO2 = i52.O(b33Var, (v13) objP, objL2);
                    if (oe9Var3.c() != kf2Var) {
                        b33Var.b0(248647379);
                        if (i7 != 4) {
                        }
                        objP2 = b33Var.P();
                        if (!z5) {
                            objP2 = new ko();
                            b33Var.k0(objP2);
                            ko koVar2 = (ko) objP2;
                            objP3 = b33Var.P();
                            if (objP3 == zh0Var2) {
                            }
                            f13 f13Var2 = (f13) objP3;
                            b33Var.b0(1018346543);
                            b33Var.q(false);
                            b33Var.b0(1018554181);
                            b33Var.q(false);
                            b33Var.b0(1018736678);
                            b33Var.q(false);
                            lf2 lf2Var22 = vf2Var5.a;
                            dp9Var2 = lf2Var22.e;
                            if (dp9Var2 == null) {
                                vf2Var2 = vf2Var5;
                                p28Var2 = p28Var;
                                z6 = true;
                                i78Var = lf2Var22.b;
                                pv0Var2 = lf2Var22.c;
                                if (i78Var == null) {
                                }
                            }
                        }
                    }
                }
            } else {
                b33Var.b0(250090987);
                b33Var.q(false);
                z4 = z16;
                ll5Var2 = ll5Var;
                ce1Var4 = ce1Var5;
            }
            z3 = z4;
            ce1Var2 = ce1Var4;
        } else {
            ll5Var2 = ll5Var;
            b33Var.V();
            z3 = z2;
            ce1Var2 = ce1Var5;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ho(oe9Var, h13Var, ll5Var2, vf2Var, zj2Var, v13Var, r24Var, z3, ce1Var2, i2, i3);
        }
    }

    public static final boolean F0(lp0 lp0Var) {
        lp0Var.getClass();
        return Build.VERSION.SDK_INT >= 28 && D0(lp0Var, 5) == 5;
    }

    public static final void G(boolean z, ll5 ll5Var, vf2 vf2Var, zj2 zj2Var, String str, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        String str2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1448730565);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.g(vf2Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.g(zj2Var) ? 2048 : 1024;
        }
        int i4 = i3 | 24576;
        if ((196608 & i2) == 0) {
            i4 |= b33Var.i(ce1Var) ? 131072 : 65536;
        }
        if (b33Var.S(i4 & 1, (74899 & i4) != 74898)) {
            str2 = "AnimatedVisibility";
            oe9 oe9VarA = kl8.A(Boolean.valueOf(z), "AnimatedVisibility", b33Var, (i4 & 14) | ((i4 >> 9) & 112), 0);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new gk((byte) 12);
                b33Var.k0(objP);
            }
            int i5 = i4 << 3;
            J(oe9VarA, (h13) objP, ll5Var, vf2Var, zj2Var, ce1Var, b33Var, (i5 & 896) | 48 | (i5 & 7168) | (57344 & i5) | (i5 & 3670016));
        } else {
            b33Var.V();
            str2 = str;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new go(z, ll5Var, vf2Var, zj2Var, str2, ce1Var, i2, (byte) 0);
        }
    }

    public static boolean G0(float[] fArr, float[] fArr2) {
        w02.z("Expecting 4 plane parameters", fArr2.length == 4);
        return (fArr2[2] * fArr[2]) + ((fArr2[1] * fArr[1]) + (fArr2[0] * fArr[0])) <= fArr2[3];
    }

    public static final void H(boolean z, ll5 ll5Var, vf2 vf2Var, zj2 zj2Var, String str, ce1 ce1Var, lf1 lf1Var, int i2) {
        ll5 ll5Var2;
        String str2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(234057107);
        int i3 = i2 | (b33Var.h(z) ? 32 : 16) | 196992;
        if (b33Var.S(i3 & 1, (599185 & i3) != 599184)) {
            oe9 oe9VarA = kl8.A(Boolean.valueOf(z), "AnimatedVisibility", b33Var, ((i3 >> 3) & 14) | 48, 0);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new gk((byte) 12);
                b33Var.k0(objP);
            }
            il5 il5Var = il5.b;
            J(oe9VarA, (h13) objP, il5Var, vf2Var, zj2Var, ce1Var, b33Var, 1600944);
            str2 = "AnimatedVisibility";
            ll5Var2 = il5Var;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
            str2 = str;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rb(z, ll5Var2, vf2Var, zj2Var, str2, ce1Var, i2);
        }
    }

    public static final ll5 H0(w94 w94Var, ye0 ye0Var, boolean z, q26 q26Var) {
        return new s94(w94Var, ye0Var, z, q26Var);
    }

    public static final void I(boolean z, ll5 ll5Var, vf2 vf2Var, zj2 zj2Var, String str, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        ll5 ll5Var2;
        String str2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1799879339);
        if ((i2 & 48) == 0) {
            i3 = (b33Var.h(z) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i4 |= b33Var.g(vf2Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= b33Var.g(zj2Var) ? 16384 : 8192;
        }
        int i5 = i4 | 196608;
        if ((1572864 & i2) == 0) {
            i5 |= b33Var.i(ce1Var) ? 1048576 : 524288;
        }
        if (b33Var.S(i5 & 1, (599185 & i5) != 599184)) {
            str2 = "AnimatedVisibility";
            oe9 oe9VarA = kl8.A(Boolean.valueOf(z), "AnimatedVisibility", b33Var, ((i5 >> 3) & 14) | ((i5 >> 12) & 112), 0);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new gk((byte) 12);
                b33Var.k0(objP);
            }
            il5 il5Var = il5.b;
            J(oe9VarA, (h13) objP, il5Var, vf2Var, zj2Var, ce1Var, b33Var, (i5 & 896) | 48 | (i5 & 7168) | (57344 & i5) | (i5 & 3670016));
            ll5Var2 = il5Var;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
            str2 = str;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new go(z, ll5Var2, vf2Var, zj2Var, str2, ce1Var, i2, (byte) 1);
        }
    }

    public static double I0(int i2) {
        return (J0(i2 & 255) * 0.0722d) + (J0((i2 >> 8) & 255) * 0.7152d) + (J0((i2 >> 16) & 255) * 0.2126d);
    }

    public static final void J(oe9 oe9Var, h13 h13Var, ll5 ll5Var, vf2 vf2Var, zj2 zj2Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        vf2 vf2Var2;
        ce1 ce1Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-497872534);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(oe9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(h13Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            vf2Var2 = vf2Var;
            i3 |= b33Var.g(vf2Var2) ? 2048 : 1024;
        } else {
            vf2Var2 = vf2Var;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.g(zj2Var) ? 16384 : 8192;
        }
        int i4 = i3 | 196608;
        if ((1572864 & i2) == 0) {
            ce1Var2 = ce1Var;
            i4 |= b33Var.i(ce1Var2) ? 1048576 : 524288;
        } else {
            ce1Var2 = ce1Var;
        }
        if (b33Var.S(i4 & 1, (599187 & i4) != 599186)) {
            int i5 = i4 & 112;
            int i6 = i4 & 14;
            boolean z = (i5 == 32) | (i6 == 4);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = new w(h13Var, oe9Var, (byte) 5);
                b33Var.k0(objP);
            }
            ll5 ll5VarO = y76.O(ll5Var, (x13) objP);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new n((byte) 17);
                b33Var.k0(objP2);
            }
            F(oe9Var, h13Var, ll5VarO, vf2Var2, zj2Var, (v13) objP2, null, false, ce1Var2, b33Var, 196608 | i6 | i5 | (i4 & 7168) | (57344 & i4) | (29360128 & (i4 << 6)) | ((i4 << 9) & 1879048192), 320);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new en((Object) oe9Var, (Object) h13Var, ll5Var, (Object) vf2Var, (Object) zj2Var, (w13) ce1Var, i2, (byte) 1);
        }
    }

    public static final double J0(int i2) {
        double d2 = i2 / 255.0d;
        return d2 <= 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
    }

    public static final void K(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        Map map = wp7Var.d;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-936942785);
        int i3 = i2 | (b33Var2.i(wp7Var) ? 4 : 2);
        byte b2 = 1;
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            String str = (String) map.get("id");
            if (str == null) {
                str = "";
            }
            String str2 = (String) map.get("title");
            String str3 = str2 == null ? "" : str2;
            boolean zG = b33Var2.g(str);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                a76 a76VarE = wp7Var.a.a().E();
                a76VarE.getClass();
                objP = t32.r(a76VarE.a, new String[]{"album"}, new y05(str, (byte) 18));
                b33Var2.k0(objP);
            }
            zq5 zq5VarM = m52.m((js2) objP, null, b33Var2, 48, 6);
            k94 k94VarA = m94.a(b33Var2);
            Context context = (Context) b33Var2.k(ch.b);
            boolean zG2 = b33Var2.g(k94VarA);
            Object objP2 = b33Var2.P();
            if (zG2 || objP2 == zh0Var) {
                objP2 = new zv(k94VarA, b2);
                b33Var2.k0(objP2);
            }
            b33Var = b33Var2;
            f0(wp7Var, str3, (f13) objP2, rw.Y(689646333, new la4((Object) k94VarA, (Object) wp7Var, (Object) context, (Object) zq5VarM, (byte) 3), b33Var2), b33Var, 3080 | (i3 & 14));
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var, i2, (byte) 3);
        }
    }

    public static int K0(float f2, int i2, int i3) {
        float fA = v62.A(f2, 0.0f, 1.0f);
        return L0(i2, i3, fA, 0) | (L0(i2, i3, fA, 16) << 16) | (-16777216) | (L0(i2, i3, fA, 8) << 8);
    }

    public static final void L(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        wp7 wp7Var2 = wp7Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-551984019);
        int i3 = (b33Var2.i(wp7Var2) ? 4 : 2) | i2;
        byte b2 = 1;
        byte b3 = 0;
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            zf2 zf2Var = wp7Var2.g;
            int i4 = i3 & 14;
            boolean z = i4 == 4 || b33Var2.i(wp7Var2);
            Object objP = b33Var2.P();
            Object obj = kf1.a;
            if (z || objP == obj) {
                objP = new hw(wp7Var2, b3);
                b33Var2.k0(objP);
            }
            e14 e14Var = (e14) zf2Var.a((h13) objP, "artist.items");
            e86 e86Var = e14Var.d;
            bj1 bj1VarU = yd5.u(wp7Var2.a.e, b33Var2);
            boolean zG = b33Var2.g((List) e86Var.getValue()) | b33Var2.g(bj1VarU);
            Object objP2 = b33Var2.P();
            if (zG || objP2 == obj) {
                objP2 = bj1VarU.a((List) e86Var.getValue());
                b33Var2.k0(objP2);
            }
            List list = (List) objP2;
            boolean zG2 = b33Var2.g(list);
            Object objP3 = b33Var2.P();
            Object obj2 = objP3;
            if (zG2 || objP3 == obj) {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (obj3 instanceof oc9) {
                        arrayList.add(obj3);
                    }
                }
                b33Var2.k0(arrayList);
                obj2 = arrayList;
            }
            List list2 = (List) obj2;
            fc5 fc5VarC = wp7Var2.b.c();
            String str = fc5VarC != null ? fc5VarC.a : null;
            wb4 wb4VarA = yb4.a(0, 3, b33Var2);
            k94 k94VarA = m94.a(b33Var2);
            boolean z2 = i81.L0(list) instanceof oc9;
            String str2 = (String) e14Var.c.getValue();
            if (str2 == null) {
                str2 = "";
            }
            boolean zH = b33Var2.h(z2) | b33Var2.g(wb4VarA) | b33Var2.g(k94VarA);
            Object objP4 = b33Var2.P();
            if (zH || objP4 == obj) {
                objP4 = new xu(z2, wb4VarA, k94VarA, b2);
                b33Var2.k0(objP4);
            }
            wp7Var2 = wp7Var;
            b33Var = b33Var2;
            f0(wp7Var2, str2, (f13) objP4, rw.Y(885959919, new iw(e14Var, z2, list, wb4VarA, list2, wp7Var, str, k94VarA), b33Var2), b33Var, 3080 | i4);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var2, i2, (byte) 4);
        }
    }

    public static final int L0(int i2, int i3, float f2, int i4) {
        int i5 = (i3 >> i4) & 255;
        return v62.B(k75.m0(((i5 - r1) * f2) + ((i2 >> i4) & 255)), 0, 255);
    }

    public static final void M(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        List listK1;
        wp7 wp7Var2 = wp7Var;
        Map map = wp7Var2.d;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1322927761);
        byte b2 = 2;
        int i3 = i2 | (b33Var2.i(wp7Var2) ? 4 : 2);
        byte b3 = 0;
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            bq bqVar = wp7Var2.a;
            String str = (String) map.get("id");
            if (str == null) {
                str = "";
            }
            String str2 = (String) map.get("title");
            String str3 = str2 == null ? "" : str2;
            aj0 aj0Var = bqVar.e;
            boolean zG = b33Var2.g(str);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                a76 a76VarE = bqVar.a().E();
                a76VarE.getClass();
                objP = t32.r(a76VarE.a, new String[]{"song"}, new y05(str, (byte) 17));
                b33Var2.k0(objP);
            }
            zq5 zq5VarM = m52.m((js2) objP, null, b33Var2, 48, 6);
            pj8 pj8VarV1 = aj0Var.v1(xv.b, b33Var2, 0);
            pj8 pj8VarV12 = aj0Var.v1(xv.c, b33Var2, 0);
            List list = (List) zq5VarM.getValue();
            wv wvVar = (wv) pj8VarV1.getValue();
            boolean zH = b33Var2.h(((Boolean) pj8VarV12.getValue()).booleanValue()) | b33Var2.g(list) | b33Var2.e(wvVar.ordinal());
            Object objP2 = b33Var2.P();
            byte b4 = 14;
            Object obj = objP2;
            if (zH || objP2 == zh0Var) {
                Iterable iterable = (List) zq5VarM.getValue();
                if (iterable == null) {
                    iterable = ge2.X;
                }
                int iOrdinal = ((wv) pj8VarV1.getValue()).ordinal();
                if (iOrdinal == 0) {
                    listK1 = i81.k1(iterable, new vv2(b4));
                } else if (iOrdinal == 1) {
                    listK1 = i81.k1(iterable, new vv2((byte) 15));
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        return;
                    }
                    listK1 = i81.k1(iterable, new vv2((byte) 16));
                }
                if (((Boolean) pj8VarV12.getValue()).booleanValue()) {
                    listK1 = i81.f1(listK1);
                }
                ArrayList arrayList = new ArrayList(j81.r0(listK1, 10));
                Iterator it = listK1.iterator();
                while (it.hasNext()) {
                    arrayList.add(xk1.k((xb8) it.next()));
                }
                b33Var2.k0(arrayList);
                obj = arrayList;
            }
            List list2 = (List) obj;
            fc5 fc5VarC = wp7Var2.b.c();
            String str4 = fc5VarC != null ? fc5VarC.a : null;
            wb4 wb4VarA = yb4.a(0, 3, b33Var2);
            boolean zG2 = b33Var2.g(wb4VarA);
            Object objP3 = b33Var2.P();
            if (zG2 || objP3 == zh0Var) {
                objP3 = new yv(wb4VarA, b3);
                b33Var2.k0(objP3);
            }
            wp7Var2 = wp7Var;
            b33Var = b33Var2;
            f0(wp7Var2, str3, (f13) objP3, rw.Y(115016177, new l37(wb4VarA, pj8VarV1, pj8VarV12, aj0Var, list2, wp7Var, str4, zq5VarM), b33Var2), b33Var, 3080 | (i3 & 14));
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var2, i2, b2);
        }
    }

    public static String M0(long j2) {
        return fo0.p(j2, "pending-", ".json");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    public static final void N(String str, h13 h13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        ll5 ll5VarO;
        kv2 kv2Var;
        il5 il5Var;
        ?? r0;
        b33 b33Var2;
        String str2 = str;
        str2.getClass();
        h13Var.getClass();
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-40872921);
        int i3 = i2 | (b33Var3.g(str2) ? 4 : 2);
        byte b2 = 0;
        if (b33Var3.S(i3 & 1, (i3 & 19) != 18)) {
            Object objP = b33Var3.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new kv2();
                b33Var3.k0(objP);
            }
            kv2 kv2Var2 = (kv2) objP;
            Object objP2 = b33Var3.P();
            if (objP2 == zh0Var) {
                objP2 = new mb3(kv2Var2, null, b2);
                b33Var3.k0(objP2);
            }
            W(b33Var3, (v13) objP2, dj9.a);
            il5 il5Var2 = il5.b;
            ll5 ll5VarH = l68.h(rr5.j0(l68.f(il5Var2, 1.0f), 0.0f, 0.0f, 12.0f, 0.0f, 11), 44.0f);
            if (((ez4) b33Var3.k(i89.c)).a) {
                b33Var3.b0(-624160356);
                ll5VarO = t32.o(il5Var2, sy.a, b33Var3, 2);
                b33Var3.q(false);
            } else {
                b33Var3.b0(-624158513);
                b33Var3.q(false);
                ll5VarO = il5Var2;
            }
            ll5 ll5VarH0 = rr5.h0(ll5VarH.c(ll5VarO), 14.0f, 0.0f, 2);
            b85 b85VarC = de0.c(t.m0, false);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, ll5VarH0);
            ff1.l.getClass();
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(p74.W0);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, t.O0, b85VarC);
            nl8.B(b33Var3, t.N0, sb6VarM);
            nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var3);
            nl8.B(b33Var3, t.M0, ll5VarB);
            if (str2.length() == 0) {
                b33Var3.b0(-1674323907);
                kv2Var = kv2Var2;
                r0 = 0;
                il5Var = il5Var2;
                z69.b(un9.i(R.string.you_search, b33Var3), null, ((k76) b33Var3.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var3.k(i89.b)).b, b33Var3, 0, 24576, 114682);
                b33Var2 = b33Var3;
            } else {
                kv2Var = kv2Var2;
                il5Var = il5Var2;
                r0 = 0;
                b33Var3.b0(-1674227807);
                b33Var2 = b33Var3;
            }
            b33Var2.q(r0);
            b89 b89Var = ((dh9) b33Var2.k(i89.b)).b;
            rb2 rb2Var = i89.a;
            b89 b89VarA = b89.a(b89Var, ((k76) b33Var2.k(rb2Var)).e, 0L, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777214);
            nb8 nb8Var = new nb8(((k76) b33Var2.k(rb2Var)).e);
            k54 k54Var = new k54(r0, r0, 3, 119);
            str2 = str;
            b33 b33Var4 = b33Var2;
            s55.c(str2, h13Var, bi1.o(l68.f(il5Var, 1.0f), kv2Var), false, false, b89VarA, k54Var, null, true, 0, 0, null, null, null, nb8Var, null, b33Var4, (i3 & 14) | 102236208, 0, 48792);
            b33 b33Var5 = b33Var4;
            b33Var5.q(true);
            b33Var = b33Var5;
        } else {
            b33Var3.V();
            b33Var = b33Var3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cy1(str2, h13Var, i2, (byte) 12);
        }
    }

    public static void N0(File file, long j2) {
        int i2 = 0;
        for (Object obj : j0(file)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                r55.l0();
                throw null;
            }
            File file2 = (File) obj;
            if (i2 >= 5 || j2 - P0(file2) > 604800000) {
                file2.delete();
            }
            i2 = i3;
        }
    }

    public static final void O(pv7 pv7Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-614342087);
        byte b2 = 4;
        int i3 = (b33Var.i(pv7Var) ? 4 : 2) | i2;
        byte b3 = 0;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            b33Var.b0(-1009319487);
            ek1 ek1Var = null;
            w22.d(dt1.m0(sd0.Y(new c07((Object) pv7Var, ek1Var, (byte) 5)), pv7Var.k0, new al0(pv7Var, ek1Var, (byte) 6), null, new uu7(pv7Var, b2)), ce1Var, b33Var, 48);
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new lb1(pv7Var, ce1Var, i2, b3);
        }
    }

    public static final void O0(TextPaint textPaint, float f2) {
        if (Float.isNaN(f2)) {
            return;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f2 * 255.0f));
    }

    public static final void P(b69 b69Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        ll5 ll5VarM0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1533506138);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (b33Var.i(b69Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(ce1Var) ? 32 : 16;
        }
        byte b3 = 1;
        byte b4 = 0;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            b33Var.b0(-885604480);
            if (b69Var.i()) {
                ek1 ek1Var = null;
                ll5VarM0 = dt1.m0(sd0.Y(new u59(b69Var, ek1Var, b4)), b69Var.x, new f9(b69Var, ek1Var, b3), new v59(b69Var, ek1Var, b4), new ll1(b69Var, b2));
            } else {
                ll5VarM0 = il5.b;
            }
            w22.d(ll5VarM0, ce1Var, b33Var, i3 & 112);
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new mb1(b69Var, ce1Var, i2, b4);
        }
    }

    public static long P0(File file) {
        Long lQ;
        file.getClass();
        String name = file.getName();
        name.getClass();
        String strN0 = rp8.n0(name, ".sending");
        return (zp8.N(strN0, "pending-", false) && zp8.F(strN0, ".json", false) && (lQ = zp8.Q(rp8.n0(rp8.m0(strN0, "pending-"), ".json"))) != null) ? lQ.longValue() : file.lastModified();
    }

    public static final void Q(String str, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-510518878);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            b89 b89Var = ((dh9) b33Var2.k(i89.b)).b;
            rb2 rb2Var = i89.a;
            long j2 = ((k76) b33Var2.k(rb2Var)).e;
            ll5 ll5VarH = il5.b;
            ll5 ll5VarF = l68.f(ll5VarH, 1.0f);
            if (((ez4) b33Var2.k(i89.c)).a) {
                b33Var2.b0(-982363222);
            } else {
                b33Var2.b0(-982364414);
                ll5VarH = bi1.h(ll5VarH, ((k76) b33Var2.k(rb2Var)).a, oz.z);
            }
            b33Var2.q(false);
            b33Var = b33Var2;
            z69.b(str, rr5.g0(ll5VarF.c(ll5VarH), 20.0f, 12.0f), j2, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89Var, b33Var, i3 & 14, 24576, 114680);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 7, i2, str);
        }
    }

    public static final kf2 Q0(oe9 oe9Var, h13 h13Var, Object obj, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.Z(-422486566, oe9Var);
        boolean zH = oe9Var.h();
        kf2 kf2Var = kf2.Z;
        kf2 kf2Var2 = kf2.Y;
        kf2 kf2Var3 = kf2.X;
        if (zH) {
            b33Var.b0(-212166497);
            b33Var.q(false);
            if (((Boolean) h13Var.b(obj)).booleanValue()) {
                kf2Var = kf2Var2;
            } else if (!((Boolean) h13Var.b(oe9Var.c())).booleanValue()) {
                kf2Var = kf2Var3;
            }
        } else {
            b33Var.b0(-211886815);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object value = oe9Var.e.getValue();
            if (((Boolean) h13Var.b(oe9Var.c())).booleanValue() || (value != null && ((Boolean) h13Var.b(value)).booleanValue())) {
                zq5Var.setValue(Boolean.TRUE);
            }
            if (((Boolean) h13Var.b(obj)).booleanValue()) {
                kf2Var = kf2Var2;
            } else if ((value != null && ((Boolean) h13Var.b(value)).booleanValue()) || !((Boolean) zq5Var.getValue()).booleanValue()) {
                kf2Var = kf2Var3;
            }
            b33Var.q(false);
        }
        b33Var.q(false);
        return kf2Var;
    }

    public static final void R(Object obj, h13 h13Var, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        boolean zG = b33Var.g(obj);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = new i42(h13Var);
            b33Var.k0(objP);
        }
    }

    public static jd7 R0(float[] fArr, fm3 fm3Var) {
        dt1.J(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i2 = 0;
        int i3 = 0;
        while (i2 < fm3Var.size()) {
            float[] fArr2 = new float[4];
            float[] fArr3 = fArr;
            Matrix.multiplyMV(fArr2, 0, fArr3, 0, (float[]) fm3Var.get(i2), 0);
            float f2 = fArr2[0];
            float f3 = fArr2[3];
            fArr2[0] = f2 / f3;
            fArr2[1] = fArr2[1] / f3;
            fArr2[2] = fArr2[2] / f3;
            fArr2[3] = 1.0f;
            int i4 = i3 + 1;
            int iB = yl3.b(objArrCopyOf.length, i4);
            if (iB > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
            }
            objArrCopyOf[i3] = fArr2;
            i2++;
            i3 = i4;
            fArr = fArr3;
        }
        return fm3.i(i3, objArrCopyOf);
    }

    public static final void S(Object obj, Object obj2, h13 h13Var, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        boolean zG = b33Var.g(obj) | b33Var.g(obj2);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = new i42(h13Var);
            b33Var.k0(objP);
        }
    }

    public static ArrayList S0(File file, long j2) {
        ArrayList arrayList = new ArrayList();
        for (File file2 : j0(file)) {
            String name = file2.getName();
            name.getClass();
            if (!zp8.F(name, ".sending", false)) {
                arrayList.add(file2);
            } else if (j2 - file2.lastModified() >= 120000) {
                File parentFile = file2.getParentFile();
                String name2 = file2.getName();
                name2.getClass();
                File file3 = new File(parentFile, rp8.n0(name2, ".sending"));
                if (file2.renameTo(file3)) {
                    arrayList.add(file3);
                }
            }
        }
        return arrayList;
    }

    public static final void T(Object[] objArr, h13 h13Var, lf1 lf1Var) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        b33 b33Var = (b33) lf1Var;
        boolean zE = b33Var.e(objArrCopyOf.length);
        for (Object obj : objArrCopyOf) {
            zE |= b33Var.g(obj);
        }
        Object objP = b33Var.P();
        if (zE || objP == kf1.a) {
            b33Var.k0(new i42(h13Var));
        }
    }

    public static final Object T0(lj7 lj7Var, h13 h13Var, ek1 ek1Var) {
        return U0(lj7Var, new ll(lj7Var, h13Var, null, (byte) 12), ek1Var);
    }

    public static final void U(final wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        th6 th6Var;
        String str;
        boolean z;
        zq5 zq5Var;
        pj8 pj8Var;
        zq5 zq5Var2;
        pj8 pj8Var2;
        String str2;
        th6 th6Var2;
        Iterator it;
        Object obj;
        pj8 pj8Var3;
        wp7 wp7Var2 = wp7Var;
        th6 th6Var3 = wp7Var2.b;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1954877810);
        int i3 = i2 | (b33Var2.i(wp7Var2) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            bq bqVar = wp7Var2.a;
            boolean zC = ((wq3) bqVar.f.X).c();
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var2.k0(objP);
            }
            zq5 zq5Var3 = (zq5) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP2);
            }
            final zq5 zq5Var4 = (zq5) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
                objP3 = n62.N("");
                b33Var2.k0(objP3);
            }
            final zq5 zq5Var5 = (zq5) objP3;
            pj8 pj8VarV1 = bqVar.e.v1(ij1.d, b33Var2, 0);
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var) {
                objP4 = t32.r(bqVar.a().G().a, new String[]{"play_event", "song"}, new xu9((byte) 15));
                b33Var2.k0(objP4);
            }
            zq5 zq5VarM = m52.m((js2) objP4, null, b33Var2, 48, 6);
            List listZ = r55.Z(un9.i(R.string.you_today, b33Var2), un9.i(R.string.you_yesterday, b33Var2), un9.i(R.string.you_this_week, b33Var2), un9.i(R.string.you_last_week, b33Var2));
            String lowerCase = rp8.D0((String) zq5Var5.getValue()).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            boolean zG = b33Var2.g((List) zq5VarM.getValue()) | b33Var2.h(((Boolean) pj8VarV1.getValue()).booleanValue()) | b33Var2.g(lowerCase);
            Object objP5 = b33Var2.P();
            if (zG || objP5 == zh0Var) {
                Iterable iterable = (List) zq5VarM.getValue();
                if (iterable == null) {
                    iterable = ge2.X;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    va3 va3Var = (va3) next;
                    if (((Boolean) pj8VarV1.getValue()).booleanValue() && va3Var.d.j) {
                        th6Var2 = th6Var3;
                        it = it2;
                    } else {
                        if (lowerCase.length() == 0) {
                            th6Var2 = th6Var3;
                            it = it2;
                        } else {
                            String str3 = va3Var.d.b;
                            th6Var2 = th6Var3;
                            Locale locale = Locale.ROOT;
                            String lowerCase2 = str3.toLowerCase(locale);
                            lowerCase2.getClass();
                            it = it2;
                            if (!rp8.R(lowerCase2, lowerCase, false)) {
                                String lowerCase3 = va3Var.d.c.toLowerCase(locale);
                                lowerCase3.getClass();
                                if (rp8.R(lowerCase3, lowerCase, false)) {
                                }
                            }
                        }
                        arrayList.add(next);
                    }
                    th6Var3 = th6Var2;
                    it2 = it;
                }
                th6Var = th6Var3;
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                zoneIdSystemDefault.getClass();
                LocalDate localDateNow = LocalDate.now(zoneIdSystemDefault);
                localDateNow.getClass();
                LocalDate localDateWith = localDateNow.with((TemporalAdjuster) DayOfWeek.MONDAY);
                localDateWith.getClass();
                LocalDate localDateMinusWeeks = localDateWith.minusWeeks(1L);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayList.size();
                str = lowerCase;
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    int i5 = i4 + 1;
                    va3 va3Var2 = (va3) obj2;
                    int i6 = size;
                    boolean z2 = zC;
                    Instant instantOfEpochMilli = Instant.ofEpochMilli(va3Var2.b);
                    ZoneId zoneIdSystemDefault2 = ZoneId.systemDefault();
                    zoneIdSystemDefault2.getClass();
                    LocalDate localDate = instantOfEpochMilli.atZone(zoneIdSystemDefault2).toLocalDate();
                    localDate.getClass();
                    if (localDate.equals(localDateNow)) {
                        str2 = (String) listZ.get(0);
                        zq5Var2 = zq5Var3;
                        pj8Var2 = pj8VarV1;
                    } else {
                        zq5Var2 = zq5Var3;
                        pj8Var2 = pj8VarV1;
                        str2 = localDate.equals(localDateNow.minusDays(1L)) ? (String) listZ.get(1) : !localDate.isBefore(localDateWith) ? (String) listZ.get(2) : !localDate.isBefore(localDateMinusWeeks) ? (String) listZ.get(3) : String.format("%04d/%02d", Arrays.copyOf(new Object[]{Integer.valueOf(localDate.getYear()), Integer.valueOf(localDate.getMonthValue())}, 2));
                    }
                    Object linkedHashMap2 = linkedHashMap.get(str2);
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap.put(str2, linkedHashMap2);
                    }
                    ((LinkedHashMap) linkedHashMap2).putIfAbsent(va3Var2.d.a, va3Var2);
                    zq5Var3 = zq5Var2;
                    zC = z2;
                    i4 = i5;
                    size = i6;
                    pj8VarV1 = pj8Var2;
                }
                z = zC;
                zq5Var = zq5Var3;
                pj8Var = pj8VarV1;
                ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str4 = (String) entry.getKey();
                    Collection collectionValues = ((LinkedHashMap) entry.getValue()).values();
                    collectionValues.getClass();
                    arrayList2.add(new lv4(str4, i81.s1(collectionValues)));
                }
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj3 = arrayList2.get(i7);
                    i7++;
                    if (!((lv4) obj3).b.isEmpty()) {
                        arrayList3.add(obj3);
                    }
                }
                b33Var2.k0(arrayList3);
                obj = arrayList3;
            } else {
                th6Var = th6Var3;
                str = lowerCase;
                z = zC;
                zq5Var = zq5Var3;
                pj8Var = pj8VarV1;
                obj = objP5;
            }
            final List list = (List) obj;
            Object objP6 = b33Var2.P();
            if (objP6 == zh0Var) {
                objP6 = n62.N(le2.X);
                b33Var2.k0(objP6);
            }
            final zq5 zq5Var6 = (zq5) objP6;
            Object objP7 = b33Var2.P();
            if (objP7 == zh0Var) {
                objP7 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP7);
            }
            final zq5 zq5Var7 = (zq5) objP7;
            fc5 fc5VarC = th6Var.c();
            final String str5 = fc5VarC != null ? fc5VarC.a : null;
            final boolean zE = th6Var.e();
            pj8 pj8VarO0 = o42.o0(bqVar, b33Var2);
            final wb4 wb4VarA = yb4.a(0, 3, b33Var2);
            final float fA = ((r02) b33Var2.k(jg1.i)).a();
            final boolean z3 = ((ez4) b33Var2.k(i89.c)).a;
            boolean z4 = !((Set) zq5Var6.getValue()).isEmpty() || ((Boolean) zq5Var4.getValue()).booleanValue();
            Object objP8 = b33Var2.P();
            if (objP8 == zh0Var) {
                pj8Var3 = pj8VarO0;
                objP8 = new eb((Object) zq5Var6, (Object) zq5Var4, (Object) zq5Var5, (byte) 21);
                b33Var2.k0(objP8);
            } else {
                pj8Var3 = pj8VarO0;
            }
            sd0.a(z4, (f13) objP8, b33Var2, 48, 0);
            final pj8 pj8Var4 = pj8Var3;
            final zq5 zq5Var8 = zq5Var;
            final String str6 = str;
            final boolean z5 = z;
            final pj8 pj8Var5 = pj8Var;
            v13 v13Var = new v13() { // from class: hb3
                @Override // defpackage.v13
                public final Object l(Object obj4, Object obj5) {
                    Object obj6;
                    List list2;
                    wp7 wp7Var3;
                    zq5 zq5Var9;
                    wb4 wb4Var;
                    b33 b33Var3;
                    lf1 lf1Var2 = (lf1) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    byte b2 = 1;
                    b33 b33Var4 = (b33) lf1Var2;
                    if (b33Var4.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        mp2 mp2Var = l68.c;
                        ll5 ll5VarH = bi1.h(mp2Var, ((k76) b33Var4.k(i89.a)).a, oz.z);
                        b85 b85VarC = de0.c(t.j0, false);
                        int iHashCode = Long.hashCode(b33Var4.U);
                        sb6 sb6VarM = b33Var4.m();
                        ll5 ll5VarB = bi1.B(b33Var4, ll5VarH);
                        ff1.l.getClass();
                        b33Var4.e0();
                        if (b33Var4.T) {
                            b33Var4.l(p74.W0);
                        } else {
                            b33Var4.n0();
                        }
                        nl8.B(b33Var4, t.O0, b85VarC);
                        nl8.B(b33Var4, t.N0, sb6VarM);
                        nl8.B(b33Var4, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var4);
                        nl8.B(b33Var4, t.M0, ll5VarB);
                        boolean z6 = z5;
                        zq5 zq5Var10 = zq5Var8;
                        final ce1 ce1VarY = rw.Y(1113627290, new lh(z6, (Object) zq5Var10, (byte) 6), b33Var4);
                        boolean zBooleanValue = ((Boolean) zq5Var10.getValue()).booleanValue();
                        final wp7 wp7Var4 = wp7Var;
                        wb4 wb4Var2 = wb4VarA;
                        final List list3 = list;
                        final zq5 zq5Var11 = zq5Var6;
                        Object obj7 = kf1.a;
                        if (zBooleanValue && z6) {
                            b33Var4.b0(-303852376);
                            wb4Var = wb4Var2;
                            obj6 = obj7;
                            mj7.a0(wp7Var4, str6, ((Boolean) pj8Var5.getValue()).booleanValue(), wb4Var, ce1VarY, b33Var4, 24584);
                            b33Var4.q(false);
                            wp7Var3 = wp7Var4;
                            list2 = list3;
                            zq5Var9 = zq5Var11;
                        } else {
                            obj6 = obj7;
                            b33Var4.b0(-303696415);
                            z46 z46VarR = sp8.r(wp7Var4.h, b33Var4, 2);
                            boolean zI = b33Var4.i(list3);
                            final boolean z7 = z3;
                            boolean zH = zI | b33Var4.h(z7);
                            final String str7 = str5;
                            boolean zG2 = zH | b33Var4.g(str7);
                            final boolean z8 = zE;
                            boolean zH2 = zG2 | b33Var4.h(z8);
                            final pj8 pj8Var6 = pj8Var4;
                            boolean zG3 = zH2 | b33Var4.g(pj8Var6) | b33Var4.i(wp7Var4);
                            Object objP9 = b33Var4.P();
                            if (zG3 || objP9 == obj6) {
                                objP9 = new h13() { // from class: kb3
                                    @Override // defpackage.h13
                                    public final Object b(Object obj8) {
                                        lb4 lb4Var = (lb4) obj8;
                                        lb4Var.getClass();
                                        lb4.b0(lb4Var, "chips", new ce1(-1097148380, true, new ib3(ce1VarY, (byte) 0)), 2);
                                        for (lv4 lv4Var : list3) {
                                            if (z7) {
                                                lb4.b0(lb4Var, u06.m("h:", lv4Var.a), new ce1(-159633759, true, new yf0(lv4Var, (byte) 6)), 2);
                                            } else {
                                                String strM = u06.m("h:", lv4Var.a);
                                                final ce1 ce1Var = new ce1(-1678533898, true, new qj((Object) lv4Var, (byte) 3));
                                                yy2 yy2Var = lb4Var.f;
                                                xp5 xp5Var = lb4Var.g;
                                                if (xp5Var == null) {
                                                    xp5Var = new xp5();
                                                    lb4Var.g = xp5Var;
                                                }
                                                xp5Var.a(yy2Var.Y);
                                                final int i8 = yy2Var.Y;
                                                lb4Var.a0(strM, null, new ce1(-1588696110, true, new x13() { // from class: kb4
                                                    @Override // defpackage.x13
                                                    public final Object d(Object obj9, Object obj10, Object obj11) {
                                                        o94 o94Var = (o94) obj9;
                                                        lf1 lf1Var3 = (lf1) obj10;
                                                        int iIntValue2 = ((Integer) obj11).intValue();
                                                        if ((iIntValue2 & 6) == 0) {
                                                            iIntValue2 |= ((b33) lf1Var3).g(o94Var) ? 4 : 2;
                                                        }
                                                        b33 b33Var5 = (b33) lf1Var3;
                                                        if (b33Var5.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                                            ce1Var.j(o94Var, Integer.valueOf(i8), b33Var5, Integer.valueOf(iIntValue2 & 14));
                                                        } else {
                                                            b33Var5.V();
                                                        }
                                                        return dj9.a;
                                                    }
                                                }));
                                            }
                                            List list4 = lv4Var.b;
                                            ArrayList arrayList4 = new ArrayList(j81.r0(list4, 10));
                                            Iterator it3 = list4.iterator();
                                            while (it3.hasNext()) {
                                                arrayList4.add(xk1.k(((va3) it3.next()).d));
                                            }
                                            lb4.d0(lb4Var, lv4Var.b.size(), new x41(lv4Var, (byte) 24), new ce1(75603855, true, new g03(lv4Var, str7, z8, wp7Var4, arrayList4, pj8Var6, zq5Var11)), 4);
                                        }
                                        return dj9.a;
                                    }
                                };
                                list2 = list3;
                                wp7Var3 = wp7Var4;
                                b33Var4.k0(objP9);
                            } else {
                                wp7Var3 = wp7Var4;
                                list2 = list3;
                            }
                            zq5Var9 = zq5Var11;
                            e32.b(mp2Var, wb4Var2, z46VarR, false, null, null, null, false, null, (h13) objP9, b33Var4, 6, 504);
                            wb4Var = wb4Var2;
                            b33Var4 = b33Var4;
                            b33Var4.q(false);
                        }
                        boolean zG4 = b33Var4.g(wb4Var);
                        float f2 = fA;
                        boolean zD = zG4 | b33Var4.d(f2);
                        Object objP10 = b33Var4.P();
                        if (zD || objP10 == obj6) {
                            objP10 = new lb3(wb4Var, f2, (byte) 0);
                            b33Var4.k0(objP10);
                        }
                        f13 f13Var = (f13) objP10;
                        if (((Set) zq5Var9.getValue()).isEmpty()) {
                            zq5 zq5Var12 = zq5Var4;
                            byte b3 = 4;
                            if (((Boolean) zq5Var12.getValue()).booleanValue()) {
                                b33Var4.b0(-425344156);
                                Object objP11 = b33Var4.P();
                                zq5 zq5Var13 = zq5Var5;
                                if (objP11 == obj6) {
                                    objP11 = new q71(zq5Var12, zq5Var13, (byte) 4);
                                    b33Var4.k0(objP11);
                                }
                                b33 b33Var5 = b33Var4;
                                sp8.e(null, (f13) objP11, f13Var, null, null, null, false, false, rw.Y(1080685752, new oh(zq5Var13, b2), b33Var4), null, b33Var5, 805503414, 0, 744);
                                b33Var3 = b33Var5;
                                b33Var3.q(false);
                            } else {
                                b33Var4.b0(-425337755);
                                b33 b33Var6 = b33Var4;
                                sp8.e(un9.i(R.string.you_history, b33Var4), wp7Var3.f, f13Var, null, null, null, false, false, null, rw.Y(1985887873, new o71(zq5Var12, b3), b33Var4), b33Var6, 6, 6, 504);
                                b33Var3 = b33Var6;
                                b33Var3.q(false);
                            }
                        } else {
                            b33Var4.b0(-301781328);
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it3 = list2.iterator();
                            while (it3.hasNext()) {
                                List list4 = ((lv4) it3.next()).b;
                                ArrayList arrayList5 = new ArrayList(j81.r0(list4, 10));
                                Iterator it4 = list4.iterator();
                                while (it4.hasNext()) {
                                    arrayList5.add(Long.valueOf(((va3) it4.next()).a));
                                }
                                n81.v0(arrayList4, arrayList5);
                            }
                            Set setX1 = i81.x1(arrayList4);
                            String strJ = un9.j(R.string.spec_n_selected, new Object[]{Integer.valueOf(((Set) zq5Var9.getValue()).size())}, b33Var4);
                            Object objP12 = b33Var4.P();
                            if (objP12 == obj6) {
                                objP12 = new yh2(zq5Var9, (byte) 11);
                                b33Var4.k0(objP12);
                            }
                            b33 b33Var7 = b33Var4;
                            sp8.e(strJ, (f13) objP12, f13Var, null, null, null, true, false, null, rw.Y(701385208, new z6((Object) setX1, (Object) zq5Var9, (Object) zq5Var7, (byte) 9), b33Var4), b33Var7, 12779910, 6, 424);
                            b33Var3 = b33Var7;
                            b33Var3.q(false);
                        }
                        b33Var3.q(true);
                    } else {
                        b33Var4.V();
                    }
                    return dj9.a;
                }
            };
            b33Var = b33Var2;
            bl7.a(bqVar, th6Var, rw.Y(-2015061147, v13Var, b33Var), b33Var, 456);
            if (((Boolean) zq5Var7.getValue()).booleanValue()) {
                b33Var.b0(1997309625);
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    n81.v0(arrayList4, ((lv4) it3.next()).b);
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayList4.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj4 = arrayList4.get(i8);
                    i8++;
                    if (((Set) zq5Var6.getValue()).contains(Long.valueOf(((va3) obj4).a))) {
                        arrayList5.add(obj4);
                    }
                }
                ArrayList arrayList6 = new ArrayList(j81.r0(arrayList5, 10));
                int size4 = arrayList5.size();
                int i9 = 0;
                while (i9 < size4) {
                    Object obj5 = arrayList5.get(i9);
                    i9++;
                    arrayList6.add(((va3) obj5).d);
                }
                Object objP9 = b33Var.P();
                if (objP9 == zh0Var) {
                    objP9 = new yh2(zq5Var7, (byte) 8);
                    b33Var.k0(objP9);
                }
                f13 f13Var = (f13) objP9;
                Object objP10 = b33Var.P();
                if (objP10 == zh0Var) {
                    objP10 = new q71(zq5Var7, zq5Var6, (byte) 5);
                    b33Var.k0(objP10);
                }
                wp7Var2 = wp7Var;
                t32.d(wp7Var2, arrayList6, jv7.h0, null, null, null, f13Var, (f13) objP10, b33Var, 14156168 | (i3 & 14), 56);
                b33Var.q(false);
            } else {
                wp7Var2 = wp7Var;
                b33Var.b0(1997612340);
                b33Var.q(false);
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var2, i2, (byte) 21);
        }
    }

    public static final Object U0(lj7 lj7Var, h13 h13Var, ek1 ek1Var) {
        kd9 kd9Var;
        wk6 wk6Var = new wk6(h13Var, null, (byte) 2);
        jd9 jd9Var = (jd9) ek1Var.z().k0(jd9.Y);
        bm1 bm1Var = jd9Var != null ? jd9Var.X : null;
        if (bm1Var != null) {
            return rr5.x0(bm1Var, wk6Var, ek1Var);
        }
        dt0 dt0Var = new dt0(1, a52.N(ek1Var));
        dt0Var.q();
        try {
            kd9Var = lj7Var.d;
        } catch (RejectedExecutionException e2) {
            dt0Var.D(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e2));
        }
        if (kd9Var != null) {
            kd9Var.execute(new mf7(dt0Var, lj7Var, wk6Var));
            return dt0Var.o();
        }
        tt3.N0("internalTransactionExecutor");
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void V(String str, int i2, f13 f13Var, lf1 lf1Var, int i3) {
        int i4;
        b33 b33Var;
        String strI;
        hl3 hl3VarF;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(709033519);
        if ((i3 & 6) == 0) {
            i4 = i3 | (b33Var2.g(str) ? 4 : 2);
        } else {
            i4 = i3;
        }
        int i5 = i4 | (b33Var2.e(i2) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128);
        if (b33Var2.S(i5 & 1, (i5 & 147) != 146)) {
            String strI2 = un9.i(i2, b33Var2);
            List list = bh3.a;
            str.getClass();
            Integer num = (Integer) bh3.c.get(str);
            if (num == null) {
                b33Var2.b0(168552408);
                b33Var2.q(false);
                strI = null;
            } else {
                b33Var2.b0(168552409);
                strI = un9.i(num.intValue(), b33Var2);
                b33Var2.q(false);
            }
            switch (str.hashCode()) {
                case -1480388560:
                    if (!str.equals("performance")) {
                        hl3 hl3Var = tq1.p;
                        e86 e86Var = di3.a;
                        hl3VarF = wl1.f(hl3Var, "settings");
                        break;
                    } else {
                        e86 e86Var2 = di3.a;
                        hl3VarF = wl1.f(null, "speed");
                        break;
                    }
                case -1179387371:
                    if (str.equals("island")) {
                        e86 e86Var3 = di3.a;
                        hl3VarF = wl1.f(null, "island");
                        break;
                    }
                    break;
                case -1087772684:
                    if (str.equals("lyrics")) {
                        hl3 hl3Var2 = tq1.q;
                        e86 e86Var4 = di3.a;
                        hl3VarF = wl1.f(hl3Var2, "lyrics");
                        break;
                    }
                    break;
                case -753236633:
                    if (str.equals("pc_sync")) {
                        e86 e86Var5 = di3.a;
                        hl3VarF = wl1.f(null, "qr");
                        break;
                    }
                    break;
                case -80148248:
                    if (str.equals("general")) {
                        hl3 hl3Var3 = tq1.p;
                        e86 e86Var6 = di3.a;
                        hl3VarF = wl1.f(hl3Var3, "settings");
                        break;
                    }
                    break;
                case 3076010:
                    if (str.equals("data")) {
                        e86 e86Var7 = di3.a;
                        hl3VarF = wl1.f(null, "storage");
                        break;
                    }
                    break;
                case 3327647:
                    if (str.equals("look")) {
                        e86 e86Var8 = di3.a;
                        hl3VarF = wl1.f(null, "palette");
                        break;
                    }
                    break;
                case 92611469:
                    if (str.equals("about")) {
                        e86 e86Var9 = di3.a;
                        hl3VarF = wl1.f(null, "info");
                        break;
                    }
                    break;
                case 1107165003:
                    if (str.equals("sound_playback")) {
                        hl3 hl3Var4 = tq1.g;
                        e86 e86Var10 = di3.a;
                        hl3VarF = wl1.f(hl3Var4, "play");
                        break;
                    }
                    break;
            }
            b33Var = b33Var2;
            am7.i(strI2, strI, hl3VarF, false, f13Var, null, null, null, 0, 1, 0L, false, null, b33Var, (i5 << 6) & 57344, 48, 63464);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rz7(str, i2, f13Var, i3);
        }
    }

    public static void V0(File file, mo1 mo1Var) {
        file.getClass();
        mo1Var.getClass();
        try {
            File file2 = new File(file, "crash");
            file2.mkdirs();
            File file3 = new File(file2, "consent.txt.tmp");
            kp2.B0(file3, mo1Var.name(), cx0.a);
            File file4 = new File(file2, "consent.txt");
            if (file3.renameTo(file4)) {
                return;
            }
            file4.delete();
            file3.renameTo(file4);
        } catch (Exception unused) {
        }
    }

    public static final void W(lf1 lf1Var, v13 v13Var, Object obj) {
        zl1 zl1Var = ((b33) lf1Var).S;
        b33 b33Var = (b33) lf1Var;
        boolean zG = b33Var.g(obj);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = new n64(zl1Var, v13Var);
            b33Var.k0(objP);
        }
    }

    public static final int W0(float f2, float[] fArr, int i2) {
        float f3 = f2 >= 0.0f ? f2 : 0.0f;
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        if (Math.abs(f3 - f2) > 1.05E-6f) {
            f3 = Float.NaN;
        }
        fArr[i2] = f3;
        return !Float.isNaN(f3) ? 1 : 0;
    }

    public static final void X(Object obj, Object obj2, v13 v13Var, lf1 lf1Var) {
        zl1 zl1Var = ((b33) lf1Var).S;
        b33 b33Var = (b33) lf1Var;
        boolean zG = b33Var.g(obj) | b33Var.g(obj2);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = new n64(zl1Var, v13Var);
            b33Var.k0(objP);
        }
    }

    public static final void Y(Object obj, Object obj2, Object obj3, v13 v13Var, lf1 lf1Var) {
        zl1 zl1Var = ((b33) lf1Var).S;
        b33 b33Var = (b33) lf1Var;
        boolean zG = b33Var.g(obj) | b33Var.g(obj2) | b33Var.g(obj3);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = new n64(zl1Var, v13Var);
            b33Var.k0(objP);
        }
    }

    public static final void Z(Object[] objArr, v13 v13Var, lf1 lf1Var) {
        zl1 zl1Var = ((b33) lf1Var).S;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        b33 b33Var = (b33) lf1Var;
        boolean zE = b33Var.e(objArrCopyOf.length);
        for (Object obj : objArrCopyOf) {
            zE |= b33Var.g(obj);
        }
        Object objP = b33Var.P();
        if (zE || objP == kf1.a) {
            b33Var.k0(new n64(zl1Var, v13Var));
        }
    }

    public static final void a0(wp7 wp7Var, String str, boolean z, wb4 wb4Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        List list;
        Object f81Var;
        boolean z2 = z;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2049649973);
        byte b2 = 4;
        int i3 = i2 | (b33Var.i(wp7Var) ? 4 : 2) | (b33Var.g(str) ? 32 : 16) | (b33Var.h(z2) ? 256 : 128) | (b33Var.g(wb4Var) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            bq bqVar = wp7Var.a;
            Object objP = b33Var.P();
            Object obj = kf1.a;
            ek1 ek1Var = null;
            if (objP == obj) {
                objP = n62.N(null);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = n62.N(null);
                b33Var.k0(objP2);
            }
            zq5 zq5Var2 = (zq5) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var.k0(objP3);
            }
            zq5 zq5Var3 = (zq5) objP3;
            boolean zI = b33Var.i(bqVar);
            Object objP4 = b33Var.P();
            if (zI || objP4 == obj) {
                Object xn1Var = new xn1(bqVar, zq5Var, zq5Var2, ek1Var, (byte) 1);
                zq5Var2 = zq5Var2;
                b33Var.k0(xn1Var);
                objP4 = xn1Var;
            }
            W(b33Var, (v13) objP4, dj9.a);
            Object objP5 = b33Var.P();
            if (objP5 == obj) {
                objP5 = o98.b(new yv(wb4Var, b2));
                b33Var.k0(objP5);
            }
            pj8 pj8Var = (pj8) objP5;
            Boolean bool = (Boolean) pj8Var.getValue();
            bool.booleanValue();
            List list2 = (List) zq5Var.getValue();
            boolean zI2 = b33Var.i(bqVar);
            Object objP6 = b33Var.P();
            if (zI2 || objP6 == obj) {
                list = list2;
                f81Var = new f81(zq5Var2, pj8Var, zq5Var3, bqVar, zq5Var, (ek1) null);
                zq5Var = zq5Var;
                b33Var.k0(f81Var);
            } else {
                f81Var = objP6;
                list = list2;
            }
            X(bool, list, (v13) f81Var, b33Var);
            boolean z3 = (i3 & 14) == 4 || b33Var.g(wp7Var);
            Object objP7 = b33Var.P();
            if (z3 || objP7 == obj) {
                h hVar = new h(wp7Var, (byte) 20);
                ny3 ny3Var = wp7Var.c;
                objP7 = new ny3(hVar, ny3Var.b, ny3Var.c, ny3Var.d);
                b33Var.k0(objP7);
            }
            Object obj2 = (ny3) objP7;
            Iterable<nb3> iterable = (List) zq5Var.getValue();
            if (iterable == null) {
                iterable = ge2.X;
            }
            ArrayList arrayList = new ArrayList(j81.r0(iterable, 10));
            for (nb3 nb3Var : iterable) {
                ArrayList arrayList2 = nb3Var.b;
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    int i5 = i3;
                    oc9 oc9Var = (oc9) obj3;
                    if (!z2 || !oc9Var.h) {
                        if (str.length() != 0) {
                            String str2 = oc9Var.b;
                            Locale locale = Locale.ROOT;
                            String lowerCase = str2.toLowerCase(locale);
                            lowerCase.getClass();
                            if (!rp8.R(lowerCase, str, false)) {
                                String lowerCase2 = oc9Var.c().toLowerCase(locale);
                                lowerCase2.getClass();
                                if (rp8.R(lowerCase2, str, false)) {
                                }
                            }
                        }
                        arrayList3.add(obj3);
                    }
                    z2 = z;
                    i3 = i5;
                }
                arrayList.add(new g76(nb3Var, arrayList3));
                z2 = z;
                i3 = i3;
            }
            int i6 = i3;
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj4 = arrayList.get(i7);
                i7++;
                if (!((Collection) ((g76) obj4).Y).isEmpty()) {
                    arrayList4.add(obj4);
                }
            }
            z46 z46VarR = sp8.r(wp7Var.h, b33Var, 2);
            mp2 mp2Var = l68.c;
            boolean zI3 = b33Var.i(arrayList4) | b33Var.i(obj2);
            Object objP8 = b33Var.P();
            if (zI3 || objP8 == obj) {
                objP8 = new s4((Object) arrayList4, (Object) ce1Var, obj2, (byte) 25);
                b33Var.k0(objP8);
            }
            e32.b(mp2Var, wb4Var, z46VarR, false, null, null, null, false, null, (h13) objP8, b33Var, ((i6 >> 6) & 112) | 6, 504);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new b60((Object) wp7Var, (Object) str, z, (Object) wb4Var, (Object) ce1Var, i2, (byte) 2);
        }
    }

    public static final void b0(String str, yq yqVar, f13 f13Var, f13 f13Var2, ce1 ce1Var, lf1 lf1Var, int i2, int i3) {
        f13 f13Var3;
        int i4;
        x13 x13Var;
        f13 f13Var4;
        f13 f13Var5;
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-41105117);
        int i5 = (b33Var.g(str) ? 4 : 2) | i2 | (b33Var.i(yqVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i5 |= b33Var.i(f13Var) ? 256 : 128;
        }
        int i6 = i3 & 8;
        if (i6 != 0) {
            i4 = i5 | 3072;
            f13Var3 = f13Var2;
        } else {
            f13Var3 = f13Var2;
            i4 = i5 | (b33Var.i(f13Var3) ? 2048 : 1024);
        }
        if (b33Var.S(i4 & 1, (i4 & 9363) != 9362)) {
            zh0 zh0Var = kf1.a;
            if (i6 != 0) {
                Object objP = b33Var.P();
                if (objP == zh0Var) {
                    objP = new bv4((byte) 12);
                    b33Var.k0(objP);
                }
                f13Var5 = (f13) objP;
            } else {
                f13Var5 = f13Var3;
            }
            k76 k76Var = (k76) b33Var.k(i89.a);
            boolean z = ((ez4) b33Var.k(i89.c)).a;
            WeakHashMap weakHashMap = f0a.v;
            float fD = sd0.y(lp8.c(b33Var).f, b33Var).d() + 64.0f + 0.0f;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = wl1.i(0.0f, b33Var);
            }
            a86 a86Var = (a86) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = new tz7(a86Var);
                b33Var.k0(objP3);
            }
            tz7 tz7Var = (tz7) objP3;
            mp2 mp2Var = l68.c;
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, mp2Var);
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
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarI0 = l80.i0(mp2Var, tz7Var, null);
            boolean zD = ((i4 & 7168) == 2048) | b33Var.d(fD);
            Object objP4 = b33Var.P();
            if (zD || objP4 == zh0Var) {
                objP4 = new re3(f13Var5, fD, (byte) 2);
                b33Var.k0(objP4);
            }
            ll5 ll5VarO = y76.O(ll5VarI0, (x13) objP4);
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarO);
            b33Var.e0();
            f13 f13Var6 = f13Var5;
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            x13Var = ce1Var;
            x13Var.d(new d72(fD), b33Var, 48);
            b33Var.q(true);
            long j2 = k76Var.a;
            ll5 ll5VarH = l68.h(l68.f(il5.b, 1.0f), fD);
            boolean zF = b33Var.f(j2) | b33Var.h(z);
            Object objP5 = b33Var.P();
            if (zF || objP5 == zh0Var) {
                objP5 = new al(j2, z, a86Var);
                b33Var.k0(objP5);
            }
            de0.a(y06.L(ll5VarH, (h13) objP5), b33Var, 0);
            n62.i(str, yqVar, f13Var, null, null, b33Var, i4 & 1022, 24);
            b33Var.q(true);
            f13Var4 = f13Var6;
        } else {
            x13Var = ce1Var;
            b33Var.V();
            f13Var4 = f13Var3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xp1(str, yqVar, f13Var, f13Var4, x13Var, i2, i3, (byte) 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c0(final wp7 wp7Var, final pk7 pk7Var, lf1 lf1Var, final int i2) {
        final wp7 wp7Var2;
        b33 b33Var;
        xz7 xz7Var;
        Object next;
        zq5 zq5Var;
        xu2 xu2Var;
        Iterator it;
        xu2 xu2Var2;
        zq5 zq5Var2;
        String strI;
        f13 f13Var;
        Object next2;
        yq yqVar = wp7Var.f;
        pk7Var.getClass();
        String str = pk7Var.a;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-102372231);
        int i3 = (b33Var2.i(wp7Var) ? 4 : 2) | i2 | (b33Var2.g(pk7Var) ? 32 : 16);
        final byte b2 = 0;
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            e86 e86Var = di3.a;
            boolean zE = b33Var2.e(di3.b().ordinal());
            Object objP = b33Var2.P();
            byte b3 = 10;
            zh0 zh0Var = kf1.a;
            Object obj = objP;
            if (zE || objP == zh0Var) {
                List listA = eo2.a();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = listA.iterator();
                while (it2.hasNext()) {
                    n81.v0(arrayList, ((qn2) it2.next()).d());
                }
                List listK1 = i81.k1(arrayList, eh9.c0(new ah2(b3), new ah2((byte) 11)));
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listK1) {
                    if (hashSet.add(((xz7) obj2).a)) {
                        arrayList2.add(obj2);
                    }
                }
                b33Var2.k0(arrayList2);
                obj = arrayList2;
            }
            List list = (List) obj;
            zt5 zt5Var = (zt5) b33Var2.k(cu5.a);
            if (str != null) {
                Iterator it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next2 = it3.next();
                        if (((xz7) next2).a.equals(str)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                xz7Var = (xz7) next2;
            } else {
                xz7Var = null;
            }
            if (str != null) {
                b33Var2.b0(-344019534);
                if (xz7Var == null) {
                    b33Var2.b0(-343977220);
                    b33Var2.q(false);
                    strI = null;
                } else {
                    b33Var2.b0(-343977219);
                    Integer num = (Integer) bh3.b.get(xz7Var.a);
                    strI = un9.i(num != null ? num.intValue() : xz7Var.c, b33Var2);
                    b33Var2.q(false);
                }
                String str2 = strI != null ? strI : "";
                if (tt3.o0(xz7Var != null ? xz7Var.a : null, "lyrics_translation")) {
                    b33Var2.b0(-343803868);
                    b33Var2.q(false);
                    f13Var = null;
                } else if (!tt3.o0(xz7Var != null ? xz7Var.a : null, "look_theme")) {
                    b33Var2.b0(-343792304);
                    boolean zI = b33Var2.i(zt5Var);
                    Object objP2 = b33Var2.P();
                    if (zI || objP2 == zh0Var) {
                        objP2 = new yq(zt5Var, (byte) 12);
                        b33Var2.k0(objP2);
                    }
                    f13Var = (f13) objP2;
                    b33Var2.q(false);
                }
                d0(str2, yqVar, f13Var, rw.Y(1636887628, new kl6((Object) xz7Var, (Object) wp7Var, (byte) 21), b33Var2), b33Var2, 3072);
                b33Var2.q(false);
                zb7 zb7VarU = b33Var2.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13(wp7Var, pk7Var, i2, b2) { // from class: qz7
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ wp7 Y;
                        public final /* synthetic */ pk7 Z;

                        {
                            this.X = b2;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj3, Object obj4) {
                            byte b4 = this.X;
                            dj9 dj9Var = dj9.a;
                            pk7 pk7Var2 = this.Z;
                            wp7 wp7Var3 = this.Y;
                            lf1 lf1Var2 = (lf1) obj3;
                            ((Integer) obj4).getClass();
                            switch (b4) {
                                case 0:
                                    mj7.c0(wp7Var3, pk7Var2, lf1Var2, o42.t0(9));
                                    break;
                                default:
                                    mj7.c0(wp7Var3, pk7Var2, lf1Var2, o42.t0(9));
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
            b33Var.b0(-343505399);
            b33Var.q(false);
            Object[] objArr = new Object[0];
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = new su7((byte) 5);
                b33Var.k0(objP3);
            }
            zq5 zq5Var3 = (zq5) f72.T(objArr, (f13) objP3, b33Var, 48);
            Context context = (Context) b33Var.k(ch.b);
            xu2 xu2Var3 = (xu2) b33Var.k(jg1.j);
            boolean zG = b33Var.g(list);
            Object objP4 = b33Var.P();
            if (zG || objP4 == zh0Var) {
                gd7 gd7Var = vz7.b;
                context.getClass();
                list.getClass();
                ArrayList arrayList3 = new ArrayList();
                Iterator it4 = list.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (((xz7) next).a.equals("pc_sync")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                xz7 xz7Var2 = (xz7) next;
                int i4 = 0;
                if (xz7Var2 != null) {
                    String str3 = xz7Var2.a;
                    String strO = d6.o(context, Integer.valueOf(xz7Var2.c));
                    if (strO != null) {
                        List list2 = bh3.a;
                        String strO2 = d6.o(context, (Integer) bh3.c.get(str3));
                        String strO3 = d6.o(context, (Integer) bh3.b.get("account"));
                        if (strO3 == null) {
                            strO3 = "";
                        }
                        gd7 gd7Var2 = vz7.b;
                        arrayList3.add(new uz7(0, str3, strO, strO2, d6.R(strO), d6.R(strO2 == null ? "" : strO2), "", d6.R(strO3)));
                        i4 = 1;
                    }
                }
                ArrayList arrayListS0 = j81.s0(bh3.a);
                int size = arrayListS0.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj3 = arrayListS0.get(i5);
                    i5++;
                    String str4 = (String) obj3;
                    if (list.isEmpty()) {
                        zq5Var2 = zq5Var3;
                    } else {
                        Iterator it5 = list.iterator();
                        while (it5.hasNext()) {
                            zq5Var2 = zq5Var3;
                            if (((xz7) it5.next()).a.equals(str4)) {
                                List list3 = bh3.a;
                                str4.getClass();
                                String strO4 = d6.o(context, (Integer) bh3.b.get(str4));
                                if (strO4 != null) {
                                    String strO5 = d6.o(context, (Integer) bh3.c.get(str4));
                                    arrayList3.add(new uz7(i4, str4, strO4, strO5, d6.R(strO4), d6.R(strO5 == null ? "" : strO5), "", d6.R(strO4)));
                                    i4++;
                                }
                            } else {
                                zq5Var3 = zq5Var2;
                            }
                        }
                        zq5Var2 = zq5Var3;
                    }
                    zq5Var3 = zq5Var2;
                }
                zq5Var = zq5Var3;
                Iterator it6 = i81.k1(list, new sp7((byte) 1)).iterator();
                while (it6.hasNext()) {
                    xz7 xz7Var3 = (xz7) it6.next();
                    List list4 = bh3.a;
                    String str5 = xz7Var3.a;
                    String str6 = (String) bh3.d.get(str5);
                    if (str6 != null) {
                        str5 = str6;
                    }
                    String strO6 = d6.o(context, (Integer) bh3.b.get(str5));
                    if (strO6 != null || (strO6 = d6.o(context, Integer.valueOf(xz7Var3.c))) != null) {
                        String strR = d6.R(strO6);
                        List<oz7> list5 = xz7Var3.f;
                        if (list5.isEmpty()) {
                            List list6 = xz7Var3.e;
                            it = it6;
                            xu2Var2 = xu2Var3;
                            ArrayList arrayList4 = new ArrayList(j81.r0(list6, 10));
                            for (Iterator it7 = list6.iterator(); it7.hasNext(); it7 = it7) {
                                arrayList4.add(new oz7(((Number) it7.next()).intValue(), null, null));
                            }
                            list5 = arrayList4;
                        } else {
                            it = it6;
                            xu2Var2 = xu2Var3;
                        }
                        int i6 = i4;
                        for (oz7 oz7Var : list5) {
                            String strO7 = d6.o(context, Integer.valueOf(oz7Var.a));
                            if (strO7 != null) {
                                String strO8 = d6.o(context, oz7Var.b);
                                String strO9 = d6.o(context, oz7Var.c);
                                String strN = (strO9 == null || strO9.equals(strO6)) ? strO6 : u06.n(strO6, "  ›  ", strO9);
                                String str7 = xz7Var3.a;
                                String strR2 = d6.R(strO7);
                                if (strO8 == null) {
                                    strO8 = "";
                                }
                                String strR3 = d6.R(strO8);
                                if (strO9 == null) {
                                    strO9 = "";
                                }
                                arrayList3.add(new uz7(i6, str7, strO7, strN, strR2, strR3, d6.R(strO9), strR));
                                i6++;
                            }
                        }
                        it6 = it;
                        xu2Var3 = xu2Var2;
                        i4 = i6;
                    }
                }
                xu2Var = xu2Var3;
                vz7 vz7Var = new vz7(arrayList3);
                b33Var.k0(vz7Var);
                objP4 = vz7Var;
            } else {
                zq5Var = zq5Var3;
                xu2Var = xu2Var3;
            }
            vz7 vz7Var2 = (vz7) objP4;
            k76 k76Var = (k76) b33Var.k(i89.a);
            String strI2 = un9.i(R.string.settings, b33Var);
            boolean zI2 = b33Var.i(zt5Var);
            Object objP5 = b33Var.P();
            if (zI2 || objP5 == zh0Var) {
                objP5 = new yq(zt5Var, (byte) 13);
                b33Var.k0(objP5);
            }
            wp7Var2 = wp7Var;
            b0(strI2, yqVar, (f13) objP5, null, rw.Y(1060542400, new sz7(wp7Var, k76Var, zq5Var, xu2Var, vz7Var2, list, (byte) 0), b33Var), b33Var, 24576, 8);
        } else {
            wp7Var2 = wp7Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            final byte b4 = 1;
            zb7VarU2.d = new v13(wp7Var2, pk7Var, i2, b4) { // from class: qz7
                public final /* synthetic */ byte X;
                public final /* synthetic */ wp7 Y;
                public final /* synthetic */ pk7 Z;

                {
                    this.X = b4;
                }

                @Override // defpackage.v13
                public final Object l(Object obj32, Object obj4) {
                    byte b42 = this.X;
                    dj9 dj9Var = dj9.a;
                    pk7 pk7Var2 = this.Z;
                    wp7 wp7Var3 = this.Y;
                    lf1 lf1Var2 = (lf1) obj32;
                    ((Integer) obj4).getClass();
                    switch (b42) {
                        case 0:
                            mj7.c0(wp7Var3, pk7Var2, lf1Var2, o42.t0(9));
                            break;
                        default:
                            mj7.c0(wp7Var3, pk7Var2, lf1Var2, o42.t0(9));
                            break;
                    }
                    return dj9Var;
                }
            };
        }
    }

    public static final void d0(String str, yq yqVar, f13 f13Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(301783306);
        int i3 = (b33Var.g(str) ? 4 : 2) | i2 | (b33Var.i(yqVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= b33Var.i(f13Var) ? 256 : 128;
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new iq2();
                b33Var.k0(objP);
            }
            iq2 iq2Var = (iq2) objP;
            boolean zI = b33Var.i(iq2Var);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new vy5(iq2Var, (byte) 26);
                b33Var.k0(objP2);
            }
            b0(str, yqVar, f13Var, (f13) objP2, rw.Y(-1025707933, new ds7(iq2Var, ce1Var, (byte) 3), b33Var), b33Var, (i3 & 14) | 24576 | (i3 & 112) | (i3 & 896), 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ri2((byte) 7, i2, str, yqVar, f13Var, ce1Var);
        }
    }

    public static final void e0(f13 f13Var, lf1 lf1Var) {
        h26 h26Var = ((b33) lf1Var).N.b.w;
        h26Var.Y(y16.d);
        t32.K(h26Var, 0, f13Var);
    }

    public static final void f0(wp7 wp7Var, String str, f13 f13Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(460414815);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2 | (b33Var.g(str) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            bl7.a(wp7Var.a, wp7Var.b, rw.Y(440712424, new aw(ce1Var, wp7Var, str, f13Var, ((r02) b33Var.k(jg1.i)).a(), (byte) 0), b33Var), b33Var, 456);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bw(wp7Var, str, f13Var, ce1Var, i2, (byte) 0);
        }
    }

    public static final void g0(ll5 ll5Var, v13 v13Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1298353104);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(v13Var) ? 32 : 16;
        }
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new uq8(js5.l0);
                b33Var.k0(objP);
            }
            h0((uq8) objP, ll5Var, v13Var, b33Var, (i3 << 3) & 1008);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qq8(ll5Var, v13Var, i2, b2);
        }
    }

    public static final void h0(uq8 uq8Var, ll5 ll5Var, v13 v13Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-511989831);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (b33Var.i(uq8Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.i(v13Var) ? 256 : 128;
        }
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            int iHashCode = Long.hashCode(b33Var.U);
            z23 z23VarL0 = oz.L0(b33Var);
            ll5 ll5VarB = bi1.B(b33Var, ll5Var);
            sb6 sb6VarM = b33Var.m();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, uq8Var.c, uq8Var);
            nl8.B(b33Var, uq8Var.d, z23VarL0);
            nl8.B(b33Var, uq8Var.e, v13Var);
            ff1.l.getClass();
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            b33Var.q(true);
            if (b33Var.E()) {
                b33Var.b0(-1259187287);
                b33Var.q(false);
            } else {
                b33Var.b0(-1259245908);
                boolean zI = b33Var.i(uq8Var);
                Object objP = b33Var.P();
                if (zI || objP == kf1.a) {
                    objP = new qg8(uq8Var, b2);
                    b33Var.k0(objP);
                }
                e0((f13) objP, b33Var);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) uq8Var, (Object) ll5Var, (w13) v13Var, i2, (byte) 26);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0011, code lost:
    
        if (r5 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0015, code lost:
    
        return r2 - r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0026 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int i0(int i2, int i3, int i4, boolean z) {
        if (i3 >= i4) {
            if (z) {
                return 0;
            }
            return i4 - i3;
        }
        if (z) {
            if (z) {
                if (z) {
                }
            } else if (z) {
            }
        } else {
            if (z ? i4 - i3 <= i2 : i3 > i2) {
                if (z) {
                    return i4 - i3;
                }
                return 0;
            }
            if (z) {
                return i2 - i3;
            }
        }
        return i2;
    }

    public static List j0(File file) {
        File[] fileArrListFiles = new File(file, "crash").listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            file2.getClass();
            String name = file2.getName();
            if (file2.isFile()) {
                name.getClass();
                if (zp8.N(name, "pending-", false) && (zp8.F(name, ".json", false) || zp8.F(name, ".json.sending", false))) {
                    arrayList.add(file2);
                }
            }
        }
        return i81.k1(arrayList, new vv2((byte) 28));
    }

    public static final ll5 k0(ll5 ll5Var, float f2) {
        return f2 == 1.0f ? ll5Var : yd5.D(ll5Var, 0.0f, 0.0f, f2, 0.0f, 0.0f, null, true, 1044475);
    }

    public static List l0(List list, String str, String str2, long j2, boolean z) {
        Long l2;
        list.getClass();
        str.getClass();
        str2.getClass();
        ps3 ps3Var = lx0.a;
        boolean z2 = false;
        String strSubstring = str2.codePointCount(0, str2.length()) <= 80 ? str2 : str2.substring(0, str2.offsetByCodePoints(0, 80));
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            yp4 yp4VarA = (yp4) it.next();
            String str3 = yp4VarA.a;
            mr4 mr4Var = yp4VarA.e;
            if (!tt3.o0(str3, str)) {
                if (tt3.o0(mr4Var != null ? mr4Var.a : null, str) && !tt3.o0(mr4Var.c, strSubstring)) {
                    String str4 = mr4Var.a;
                    String str5 = mr4Var.b;
                    str4.getClass();
                    yp4VarA = yp4.a(yp4VarA, null, new mr4(str4, str5, strSubstring), null, 111);
                    z2 = true;
                }
            } else if (!tt3.o0(yp4VarA.d, str2) || (!z && ((l2 = yp4VarA.g) == null || l2.longValue() != j2))) {
                yp4VarA = yp4.a(yp4VarA, str2, null, Long.valueOf(j2), 55);
                z2 = true;
            }
            arrayList.add(yp4VarA);
        }
        return z2 ? arrayList : list;
    }

    public static void m0(iv0 iv0Var, int[][] iArr, int[][] iArr2, int[] iArr3, int[] iArr4, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        iv0 iv0Var2 = iv0Var;
        byte b2 = iv0Var2.a;
        byte b3 = iv0Var2.b;
        byte b4 = iv0Var2.g;
        int i12 = b4 << i7;
        int[] iArr5 = new int[i12];
        int i13 = 1 << i7;
        int i14 = iv0Var2.f;
        if (i6 != 0) {
            i10 = b4;
            i11 = i13;
        } else {
            i14 -= i7;
            i10 = i12;
            i11 = 1;
        }
        int i15 = i14;
        if (i5 == 2 && i4 == 1) {
            int i16 = i11;
            dt1.S(iv0Var2, iArr[0], iArr5, 0, iArr4, 0, i2, i3, i13, i8, i9);
            int i17 = (b2 / 2) + iArr3[1];
            System.arraycopy(iArr5, 0, iArr2[1], i17, i12);
            int i18 = 0;
            while (i18 < i16) {
                byte b5 = b2;
                int i19 = i16;
                int i20 = i15;
                s22.u(iv0Var2.l, iArr2[1], i17 + i18, iArr2[0], (i10 * i18) + iArr3[0], iv0Var2.k, b5, i20, i19);
                i18++;
                i16 = i19;
                b2 = b5;
                i15 = i20;
            }
            int i21 = i16;
            int i22 = 0;
            while (true) {
                byte b6 = b2;
                int i23 = i15;
                if (i22 >= i21) {
                    return;
                }
                int i24 = i21;
                int i25 = i22;
                s22.u(iv0Var2.l, iArr5, i25, iArr2[1], (i10 * i22) + iArr3[1], iv0Var2.k, b6, i23, i24);
                b2 = b6;
                i15 = i23;
                i22 = i25 + 1;
                i21 = i24;
            }
        } else {
            if (i5 == 1 && i4 == 2) {
                int i26 = (b2 / 2) + iArr3[0];
                int i27 = i11;
                dt1.S(iv0Var2, iArr[0], iArr5, 0, iArr4, 0, i2, i3, i13, i8, i9);
                int[] iArr6 = iArr5;
                dt1.S(iv0Var, iArr[1], iArr2[0], i26, iArr4, b3, i2, i3, i13, i8, i9);
                for (int i28 = 0; i28 < i12; i28++) {
                    iArr6[i28] = (iArr6[i28] + iArr2[0][i26 + i28]) >> 1;
                }
                int i29 = 0;
                while (i29 < i27) {
                    int i30 = i29;
                    int i31 = i27;
                    int[] iArr7 = iArr6;
                    s22.u(iv0Var.l, iArr7, i30, iArr2[0], (i10 * i29) + iArr3[0], iv0Var.k, b2, i15, i31);
                    i29 = i30 + 1;
                    iArr6 = iArr7;
                    i27 = i31;
                }
                return;
            }
            int i32 = i11;
            int i33 = 0;
            while (true) {
                dt1.S(iv0Var2, iArr[i33], iArr5, 0, iArr4, i33 * b3, i2, i3, i13, i8, i9);
                iv0 iv0Var3 = iv0Var2;
                int i34 = i13;
                int i35 = 0;
                while (i35 < i32) {
                    int[] iArr8 = iArr5;
                    int i36 = i35;
                    int i37 = i32;
                    s22.u(iv0Var3.l, iArr8, i36, iArr2[i33], (i10 * i35) + iArr3[i33], iv0Var3.k, b2, i15, i37);
                    iArr5 = iArr8;
                    i35 = i36 + 1;
                    i32 = i37;
                }
                byte b7 = b2;
                int i38 = i32;
                int i39 = i15;
                i33++;
                if (i33 >= i5) {
                    return;
                }
                i32 = i38;
                b2 = b7;
                i15 = i39;
                iv0Var2 = iv0Var3;
                i13 = i34;
            }
        }
    }

    public static void n0(int[] iArr, int i2, int[] iArr2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int[] iArr3, int i11) {
        int i12 = i5;
        if (i7 == 0 && i8 == 0) {
            return;
        }
        short[][] sArr = a;
        int iM = sd0.m(i7, sArr[i9][0]);
        int iM2 = sd0.m(i7, sArr[i9][1]);
        char c2 = 2;
        int iM3 = sd0.m(i7, sArr[i9][2]);
        int iM4 = sd0.m(i8, sArr[i10][0]);
        int iM5 = sd0.m(i8, sArr[i10][1]);
        int iM6 = sd0.m(i8, sArr[i10][2]);
        int i13 = i3 - i12;
        int i14 = iArr2[i13 + 1];
        int i15 = iArr2[i13];
        int i16 = iArr2[i13 - 1];
        int i17 = iArr2[i13 - 2];
        int i18 = (i7 == i8 && i4 == i12 && i9 == i10) ? 0 : i11;
        int i19 = 0;
        int i20 = i15;
        while (i19 < i18) {
            int i21 = i3 + i19;
            int i22 = iArr2[(i21 - i12) + 2];
            int i23 = iArr3[i19];
            int iN = sd0.n(i23, i23);
            int i24 = iArr2[i21];
            char c3 = c2;
            short s2 = (short) (32767 - iN);
            int i25 = i21 - i4;
            iArr[i2 + i19] = sd0.o(sd0.n(iN, iM6), i22 + i17) + sd0.o(sd0.n(iN, iM5), i14 + i16) + sd0.o(sd0.n(iN, iM4), i20) + sd0.o(sd0.n(s2, iM3), iArr2[i25 + 2] + iArr2[i25 - 2]) + sd0.o(sd0.n(s2, iM2), iArr2[i25 + 1] + iArr2[i25 - 1]) + sd0.o(sd0.n(s2, iM), iArr2[i25]) + i24;
            i19++;
            i12 = i5;
            i17 = i16;
            c2 = c3;
            i16 = i20;
            i20 = i14;
            i14 = i22;
        }
        if (i8 == 0) {
            return;
        }
        int i26 = i2 + i19;
        int i27 = i3 + i19;
        int i28 = i6 - i19;
        int i29 = i27 - i5;
        int i30 = iArr2[i29 - 2];
        int i31 = iArr2[i29 - 1];
        int i32 = iArr2[i29];
        int i33 = iArr2[i29 + 1];
        int i34 = i30;
        int i35 = i31;
        int i36 = 0;
        while (i36 < i28) {
            int i37 = iArr2[i29 + i36 + 2];
            iArr[i26 + i36] = sd0.o(iM6, i34 + i37) + sd0.o(iM5, i33 + i35) + sd0.o(iM4, i32) + iArr2[i27 + i36];
            i36++;
            i34 = i35;
            i35 = i32;
            i32 = i33;
            i33 = i37;
        }
    }

    public static final Object o0(lj7 lj7Var, h13 h13Var, ek1 ek1Var) {
        return (lj7Var.i() && lj7Var.k() && lj7Var.j()) ? h13Var.b(ek1Var) : ek1Var.z().k0(gt0.Z) == null ? h13Var.b(ek1Var) : U0(lj7Var, h13Var, ek1Var);
    }

    public static float[] p0(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        w02.z("Expecting 4 plane parameters", fArr2.length == 4);
        float f2 = fArr[0];
        float f3 = fArr3[0];
        float f4 = fArr2[0];
        float f5 = fArr[1];
        float f6 = fArr3[1];
        float f7 = fArr2[1];
        float f8 = fArr[2];
        float f9 = fArr3[2];
        float f10 = fArr2[2];
        float f11 = ((f8 - f9) * f10) + ((f5 - f6) * f7) + ((f2 - f3) * f4);
        float f12 = fArr4[0] - f3;
        float f13 = fArr4[1] - f6;
        float f14 = fArr4[2] - f9;
        float f15 = f11 / ((f10 * f14) + ((f7 * f13) + (f4 * f12)));
        return new float[]{(f12 * f15) + f3, (f13 * f15) + f6, (f14 * f15) + f9, 1.0f};
    }

    public static d68 q0(int i2, int i3, List list) {
        w02.z("inputWidth must be positive", i2 > 0);
        w02.z("inputHeight must be positive", i3 > 0);
        d68 d68Var = new d68(i2, i3);
        for (int i4 = 0; i4 < list.size(); i4++) {
            d68Var = ((m75) list.get(i4)).a(d68Var.a, d68Var.b);
        }
        return d68Var;
    }

    public static double r0(int i2, int i3) {
        double dI0 = I0(i2);
        double dI02 = I0(i3);
        return (Math.max(dI0, dI02) + 0.05d) / (Math.min(dI0, dI02) + 0.05d);
    }

    public static final im1 s0(lf1 lf1Var) {
        return new je7(((b33) lf1Var).S);
    }

    public static void u0(int[][] iArr, int[] iArr2, short[] sArr, int i2, int i3, int i4, int i5, int[] iArr3, int[] iArr4, int i6) {
        int[] iArr5 = new int[i3];
        int i7 = 0;
        int i8 = iArr3[0];
        int i9 = i3 / i5;
        int i10 = 0;
        boolean z = false;
        while (true) {
            int iO = iArr4[i10];
            int[] iArr6 = iArr[i10];
            int i11 = iArr2[i10];
            int i12 = i2 + i10;
            if (i5 > 1) {
                for (int i13 = i7; i13 < i3; i13++) {
                    int i14 = iArr6[i11 + i13] + iO;
                    iO = sd0.o(i8, i14);
                    iArr5[i13] = i14;
                }
                z = true;
            } else if (i6 != 0) {
                for (int i15 = i7; i15 < i3; i15++) {
                    int i16 = iArr6[i11 + i15] + iO;
                    iO = sd0.o(i8, i16);
                    int i17 = (i15 * i4) + i12;
                    int iV = sd0.v(i16) + sArr[i17];
                    short s2 = Short.MAX_VALUE;
                    if (iV <= 32767) {
                        s2 = Short.MIN_VALUE;
                        if (iV >= -32768) {
                            s2 = (short) iV;
                        }
                    }
                    sArr[i17] = s2;
                }
            } else {
                for (int i18 = 0; i18 < i3; i18++) {
                    int i19 = iArr6[i11 + i18];
                    int i20 = i19 + iO;
                    if (i19 <= 0 || iO <= 0 || i20 >= 0) {
                        iO = sd0.o(i8, i20);
                    } else {
                        i20 = Integer.MAX_VALUE;
                        iO = Integer.MAX_VALUE;
                    }
                    sArr[(i18 * i4) + i12] = sd0.v(i20);
                }
            }
            iArr4[i10] = iO;
            if (z) {
                for (int i21 = 0; i21 < i9; i21++) {
                    sArr[(i21 * i4) + i12] = sd0.v(iArr5[i21 * i5]);
                }
            }
            i10++;
            if (i10 >= i4) {
                return;
            } else {
                i7 = 0;
            }
        }
    }

    public static void v0(File file) {
        try {
            Iterator it = j0(file).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void w0(n92 n92Var, q50 q50Var, float f2, long j2, float f3, float[] fArr, int i2) {
        float f4;
        char c2;
        int i3;
        float fFloatValue;
        float fB = (i2 & 2) != 0 ? f68.b(n92Var.b()) / 512.0f : f2;
        long jP0 = (i2 & 4) != 0 ? n92Var.P0() : j2;
        float f5 = (i2 & 8) != 0 ? 1.0f : f3;
        float[] fArr2 = (i2 & 16) != 0 ? null : fArr;
        n92Var.getClass();
        q50Var.getClass();
        float fA = v62.A(f5, 0.0f, 1.0f);
        float f6 = 238.0f * fA;
        eq eqVarH0 = n92Var.H0();
        long jF = eqVarH0.F();
        eqVarH0.z().i();
        try {
            n85 n85Var = (n85) eqVarH0.Y;
            n85Var.J(Float.intBitsToFloat((int) (jP0 >> 32)) - (fB * 256.0f), Float.intBitsToFloat((int) (jP0 & 4294967295L)) - (233.5f * fB));
            n85Var.I(fB, fB, 0L);
            if (fA > 0.0f) {
                sj sjVarA = vj.a();
                float f7 = 270.0f - (f6 / 2.0f);
                Path path = sjVarA.a;
                RectF rectF = sjVarA.b;
                if (rectF == null) {
                    rectF = new RectF();
                    sjVarA.b = rectF;
                }
                f4 = 2.0f;
                c2 = ' ';
                rectF.set(55.0f, 47.0f, 457.0f, 449.0f);
                RectF rectF2 = sjVarA.b;
                rectF2.getClass();
                path.arcTo(rectF2, f7, f6, true);
                float f8 = f7 + f6;
                double radians = Math.toRadians(f8);
                sjVarA.g((((float) Math.cos(radians)) * 155.0f) + 256.0f, (((float) Math.sin(radians)) * 155.0f) + 248.0f);
                float f9 = -f6;
                RectF rectF3 = sjVarA.b;
                if (rectF3 == null) {
                    rectF3 = new RectF();
                    sjVarA.b = rectF3;
                }
                rectF3.set(101.0f, 93.0f, 411.0f, 403.0f);
                RectF rectF4 = sjVarA.b;
                rectF4.getClass();
                i3 = 0;
                path.arcTo(rectF4, f8, f9, false);
                sjVarA.d();
                n92.d1(n92Var, sjVarA, q50Var.a, 1.0f, null, 56);
            } else {
                f4 = 2.0f;
                c2 = ' ';
                i3 = 0;
            }
            sj sjVarA2 = vj.a();
            int i4 = i3;
            while (i4 < 3) {
                float f10 = sd0.c[i4];
                if (fArr2 == null) {
                    fFloatValue = 1.0f;
                } else {
                    Float fValueOf = (i4 < 0 || i4 >= fArr2.length) ? null : Float.valueOf(fArr2[i4]);
                    if (fValueOf != null) {
                        fFloatValue = fValueOf.floatValue();
                    }
                }
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                float f11 = f10 * fFloatValue;
                if (f11 > 0.5f) {
                    float fMin = Math.min(7.0f, f11 / f4);
                    float f12 = sd0.b[i4];
                    sj.c(sjVarA2, m52.g(f12, 420.0f - f11, f12 + 46.0f, 420.0f, (Float.floatToRawIntBits(fMin) << c2) | (Float.floatToRawIntBits(fMin) & 4294967295L)));
                }
                i4++;
            }
            n92.d1(n92Var, sjVarA2, q50Var.b, 1.0f, null, 56);
            wl1.t(eqVarH0, jF);
        } catch (Throwable th) {
            wl1.t(eqVarH0, jF);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v5 */
    public static void x0(lt0 lt0Var) {
        final float fB = f68.b(lt0Var.b());
        final float fIntBitsToFloat = (Float.intBitsToFloat((int) (lt0Var.b() >> 32)) - fB) / 2.0f;
        final float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (lt0Var.b() & 4294967295L)) - fB) / 2.0f;
        final float f2 = fB / 1024.0f;
        h13 h13Var = new h13() { // from class: r50
            @Override // defpackage.h13
            public final Object b(Object obj) {
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                Float fValueOf = Float.valueOf(0.0f);
                List list = s50.a;
                g76[] g76VarArr = {new g76(fValueOf, new p81(-64145379515432960L)), new g76(Float.valueOf(1.0f), new p81(-68949223126597632L))};
                float f3 = fIntBitsToFloat2;
                ej4 ej4VarG = n69.G(g76VarArr, f3, f3 + fB, 8);
                float f4 = fIntBitsToFloat;
                n92.T0(n92Var, ej4VarG, (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), (Float.floatToRawIntBits(r3) << 32) | (Float.floatToRawIntBits(r3) & 4294967295L), 0.0f, null, 0, 120);
                mj7.w0(n92Var, new q50(-4294967296L, -4294967296L), 1.536f * f2, (Float.floatToRawIntBits((512.0f * r0) + f4) << 32) | (Float.floatToRawIntBits((r0 * 499.728f) + f3) & 4294967295L), 0.0f, null, 56);
                return dj9.a;
            }
        };
        sj sjVarA = vj.a();
        float f3 = 0.2237f * fB;
        float f4 = 1.6f * f3;
        double d2 = f3;
        float fSin = (float) (Math.sin(Math.toRadians(35.99999785423279d) / 2.0d) * d2 * Math.sqrt(2.0d));
        float fTan = (float) (d2 * Math.tan(Math.toRadians(27.000001072883606d) / 2.0d));
        double radians = Math.toRadians(27.000001072883606d);
        float fCos = (float) (fTan * Math.cos(radians));
        float fTan2 = (float) (fCos * Math.tan(radians));
        float f5 = (((f4 - fSin) - fCos) - fTan2) / 3.0f;
        float f6 = f5 * 2.0f;
        float f7 = fB - f4;
        float f8 = fB / 2.0f;
        int i2 = 1;
        ArrayList arrayList = new ArrayList();
        float f9 = f7 + f6;
        float f10 = f9 + f5;
        float f11 = f10 + fCos;
        float f12 = f11 + fSin;
        float f13 = fSin + fTan2;
        int i3 = 0;
        boolean z = 0;
        while (true) {
            float f14 = f5;
            if (i3 >= 4) {
                break;
            }
            float f15 = f13;
            g76 g76VarO0 = sd0.o0(f8, f7, 0.0f, i3);
            float f16 = f7;
            arrayList.add(new g76(0, new float[]{((Number) g76VarO0.X).floatValue(), ((Number) g76VarO0.Y).floatValue()}));
            g76 g76VarO02 = sd0.o0(f8, f9, 0.0f, i3);
            float fFloatValue = ((Number) g76VarO02.X).floatValue();
            float fFloatValue2 = ((Number) g76VarO02.Y).floatValue();
            g76 g76VarO03 = sd0.o0(f8, f10, 0.0f, i3);
            float f17 = f9;
            float fFloatValue3 = ((Number) g76VarO03.X).floatValue();
            float fFloatValue4 = ((Number) g76VarO03.Y).floatValue();
            g76 g76VarO04 = sd0.o0(f8, f11, fTan2, i3);
            float f18 = f10;
            arrayList.add(new g76(1, new float[]{fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, ((Number) g76VarO04.X).floatValue(), ((Number) g76VarO04.Y).floatValue()}));
            g76 g76VarO05 = sd0.o0(f8, fB - f3, f3, i3);
            float fFloatValue5 = ((Number) g76VarO05.X).floatValue();
            float fFloatValue6 = ((Number) g76VarO05.Y).floatValue();
            arrayList.add(new g76(2, new float[]{fFloatValue5 - f3, fFloatValue6 - f3, fFloatValue5 + f3, fFloatValue6 + f3, (i3 * 90.0f) - 63.0f, 35.999996f}));
            float f19 = f12 + fTan2;
            g76 g76VarO06 = sd0.o0(f8, f19, f15 + fCos, i3);
            float fFloatValue7 = ((Number) g76VarO06.X).floatValue();
            float fFloatValue8 = ((Number) g76VarO06.Y).floatValue();
            g76 g76VarO07 = sd0.o0(f8, f19, f15 + f14 + fCos, i3);
            float fFloatValue9 = ((Number) g76VarO07.X).floatValue();
            float fFloatValue10 = ((Number) g76VarO07.Y).floatValue();
            g76 g76VarO08 = sd0.o0(f8, f19, f15 + f6 + f14 + fCos, i3);
            arrayList.add(new g76(1, new float[]{fFloatValue7, fFloatValue8, fFloatValue9, fFloatValue10, ((Number) g76VarO08.X).floatValue(), ((Number) g76VarO08.Y).floatValue()}));
            i3++;
            f5 = f14;
            f13 = f15;
            f9 = f17;
            f7 = f16;
            f10 = f18;
        }
        int size = arrayList.size();
        boolean z2 = true;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            g76 g76Var = (g76) obj;
            int iIntValue = ((Number) g76Var.X).intValue();
            float[] fArr = (float[]) g76Var.Y;
            if (iIntValue != 0) {
                int i5 = i2;
                if (iIntValue != i5) {
                    float f20 = fIntBitsToFloat + fArr[z];
                    float f21 = fIntBitsToFloat2 + fArr[i5];
                    float f22 = fIntBitsToFloat + fArr[2];
                    float f23 = fIntBitsToFloat2 + fArr[3];
                    float f24 = fArr[4];
                    float f25 = fArr[5];
                    RectF rectF = sjVarA.b;
                    if (rectF == null) {
                        rectF = new RectF();
                        sjVarA.b = rectF;
                    }
                    rectF.set(f20, f21, f22, f23);
                    Path path = sjVarA.a;
                    RectF rectF2 = sjVarA.b;
                    rectF2.getClass();
                    path.arcTo(rectF2, f24, f25, z);
                    i2 = 1;
                } else {
                    sjVarA.e(fIntBitsToFloat + fArr[z], fIntBitsToFloat2 + fArr[1], fIntBitsToFloat + fArr[2], fIntBitsToFloat2 + fArr[3], fIntBitsToFloat + fArr[4], fIntBitsToFloat2 + fArr[5]);
                    i2 = 1;
                }
            } else if (z2) {
                z = 0;
                i2 = 1;
                sjVarA.h(fIntBitsToFloat + fArr[0], fIntBitsToFloat2 + fArr[1]);
                z2 = false;
            } else {
                i2 = 1;
                sjVarA.g(fIntBitsToFloat + fArr[0], fIntBitsToFloat2 + fArr[1]);
            }
            z = 0;
        }
        sjVarA.d();
        eq eqVar = lt0Var.Y;
        long jF = eqVar.F();
        eqVar.z().i();
        try {
            ((n85) eqVar.Y).w(sjVarA);
            h13Var.b(lt0Var);
            wl1.t(eqVar, jF);
            g76[] g76VarArr = (g76[]) s50.a.toArray(new g76[0]);
            n92.E0(lt0Var, sjVarA, n69.G((g76[]) Arrays.copyOf(g76VarArr, g76VarArr.length), fIntBitsToFloat2, fIntBitsToFloat2 + fB, 8), 0.0f, new bq8(f2 * 10.0f, 0.0f, 0, 0, null, 30), 0, 52);
        } catch (Throwable th) {
            wl1.t(eqVar, jF);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final st y0(lp0 lp0Var) {
        lp0Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES;
        key.getClass();
        int[] iArr = {0};
        Object objH = ((uk0) lp0Var).h(key);
        if (objH != 0) {
            iArr = objH;
        }
        return new st(iArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final st z0(lp0 lp0Var) {
        lp0Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
        key.getClass();
        int[] iArr = {0};
        Object objH = ((uk0) lp0Var).h(key);
        if (objH != 0) {
            iArr = objH;
        }
        return new st(iArr);
    }

    @Override // defpackage.rf1
    public double A(tx7 tx7Var, int i2) {
        tx7Var.getClass();
        return E();
    }

    @Override // defpackage.pt1
    public abstract short B();

    @Override // defpackage.pt1
    public float C() {
        t0();
        throw null;
    }

    @Override // defpackage.rf1
    public long D(tx7 tx7Var, int i2) {
        tx7Var.getClass();
        return u();
    }

    @Override // defpackage.pt1
    public double E() {
        t0();
        throw null;
    }

    @Override // defpackage.rf1
    public pt1 b(pv6 pv6Var, int i2) {
        return o(pv6Var.j(i2));
    }

    @Override // defpackage.pt1
    public boolean c() {
        t0();
        throw null;
    }

    @Override // defpackage.pt1
    public char d() {
        t0();
        throw null;
    }

    @Override // defpackage.rf1
    public float e(tx7 tx7Var, int i2) {
        tx7Var.getClass();
        return C();
    }

    @Override // defpackage.rf1
    public char g(pv6 pv6Var, int i2) {
        return d();
    }

    @Override // defpackage.rf1
    public byte i(pv6 pv6Var, int i2) {
        return z();
    }

    @Override // defpackage.rf1
    public String j(tx7 tx7Var, int i2) {
        tx7Var.getClass();
        return r();
    }

    @Override // defpackage.pt1
    public abstract int k();

    @Override // defpackage.rf1
    public short l(pv6 pv6Var, int i2) {
        return B();
    }

    public void m(tx7 tx7Var) {
        tx7Var.getClass();
    }

    @Override // defpackage.pt1
    public pt1 o(tx7 tx7Var) {
        tx7Var.getClass();
        return this;
    }

    public Object p(tx7 tx7Var, int i2, w44 w44Var, Object obj) {
        tx7Var.getClass();
        w44Var.getClass();
        return a(w44Var);
    }

    @Override // defpackage.rf1
    public int q(tx7 tx7Var, int i2) {
        tx7Var.getClass();
        return k();
    }

    @Override // defpackage.pt1
    public String r() {
        t0();
        throw null;
    }

    @Override // defpackage.pt1
    public rf1 s(tx7 tx7Var) {
        tx7Var.getClass();
        return this;
    }

    @Override // defpackage.pt1
    public int t(tx7 tx7Var) {
        tx7Var.getClass();
        t0();
        throw null;
    }

    public void t0() {
        throw new yx7(dd7.a(getClass()) + " can't retrieve untyped values");
    }

    @Override // defpackage.pt1
    public abstract long u();

    @Override // defpackage.pt1
    public boolean v() {
        return true;
    }

    @Override // defpackage.rf1
    public Object w(tx7 tx7Var, int i2, w44 w44Var, Object obj) {
        tx7Var.getClass();
        w44Var.getClass();
        if (w44Var.d().c() || v()) {
            return a(w44Var);
        }
        return null;
    }

    @Override // defpackage.rf1
    public boolean y(tx7 tx7Var, int i2) {
        tx7Var.getClass();
        return c();
    }

    @Override // defpackage.pt1
    public abstract byte z();
}

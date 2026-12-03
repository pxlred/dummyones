package com.materialkolor.ktx;

import defpackage.b2a;
import defpackage.di9;
import defpackage.eh9;
import defpackage.g93;
import defpackage.h13;
import defpackage.h91;
import defpackage.k75;
import defpackage.l57;
import defpackage.l83;
import defpackage.l91;
import defpackage.lf1;
import defpackage.li8;
import defpackage.o32;
import defpackage.p81;
import defpackage.pj8;
import defpackage.q57;
import defpackage.qo;
import defpackage.rp8;
import defpackage.rr5;
import defpackage.rw;
import defpackage.sm7;
import defpackage.w58;
import defpackage.wb9;
import defpackage.ww1;
import defpackage.y76;
import defpackage.yd5;
import defpackage.z54;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ColorKt {
    public static final li8 a = rw.f0(0.0f, 0.0f, null, 7);

    /* renamed from: animate-euL9pac, reason: not valid java name */
    public static final pj8 m18animateeuL9pac(long j, qo qoVar, String str, h13 h13Var, lf1 lf1Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            qoVar = a;
        }
        return w58.a(j, qoVar, null, lf1Var, i & 126, 12);
    }

    /* renamed from: darken-DxMtmZc, reason: not valid java name */
    public static final long m19darkenDxMtmZc(long j, float f) {
        g93 g93VarM49toHct8_81llA = HctKt.m49toHct8_81llA(j);
        double dE0 = eh9.e0(g93VarM49toHct8_81llA.d, f);
        Double dValueOf = Double.valueOf(dE0);
        if (dE0 <= -1.0d) {
            dValueOf = null;
        }
        if (dValueOf == null) {
            return j;
        }
        return HctKt.toColor(new g93(rr5.o0(g93VarM49toHct8_81llA.b, g93VarM49toHct8_81llA.c, dValueOf.doubleValue())));
    }

    /* renamed from: darken-DxMtmZc$default, reason: not valid java name */
    public static /* synthetic */ long m20darkenDxMtmZc$default(long j, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.1f;
        }
        return m19darkenDxMtmZc(j, f);
    }

    /* renamed from: fixIfDisliked-8_81llA, reason: not valid java name */
    public static final long m21fixIfDisliked8_81llA(long j) {
        return HctKt.toColor(o32.G(HctKt.m49toHct8_81llA(j)));
    }

    public static final String format(int i) {
        y76.q(16);
        String string = Integer.toString(i, 16);
        string.getClass();
        return rp8.k0(string, 2, '0');
    }

    public static final li8 getDefaultColorSpring() {
        return a;
    }

    /* renamed from: isDisliked-8_81llA, reason: not valid java name */
    public static final boolean m22isDisliked8_81llA(long j) {
        g93 g93VarM49toHct8_81llA = HctKt.m49toHct8_81llA(j);
        g93VarM49toHct8_81llA.getClass();
        double dRint = Math.rint(g93VarM49toHct8_81llA.b);
        return ((90.0d > dRint ? 1 : (90.0d == dRint ? 0 : -1)) <= 0 && (dRint > 111.0d ? 1 : (dRint == 111.0d ? 0 : -1)) <= 0) && ((Math.rint(g93VarM49toHct8_81llA.c) > 16.0d ? 1 : (Math.rint(g93VarM49toHct8_81llA.c) == 16.0d ? 0 : -1)) > 0) && ((Math.rint(g93VarM49toHct8_81llA.d) > 65.0d ? 1 : (Math.rint(g93VarM49toHct8_81llA.d) == 65.0d ? 0 : -1)) < 0);
    }

    /* renamed from: isLight-8_81llA, reason: not valid java name */
    public static final boolean m23isLight8_81llA(long j) {
        return !di9.a(j, 0L) && rw.i0(k75.v0(j))[1] / 100.0d > 0.5d;
    }

    /* renamed from: lighten-DxMtmZc, reason: not valid java name */
    public static final long m24lightenDxMtmZc(long j, float f) {
        g93 g93VarM49toHct8_81llA = HctKt.m49toHct8_81llA(j);
        double dP0 = eh9.p0(g93VarM49toHct8_81llA.d, f);
        Double dValueOf = Double.valueOf(dP0);
        if (dP0 <= -1.0d) {
            dValueOf = null;
        }
        if (dValueOf == null) {
            return j;
        }
        return HctKt.toColor(new g93(rr5.o0(g93VarM49toHct8_81llA.b, g93VarM49toHct8_81llA.c, dValueOf.doubleValue())));
    }

    /* renamed from: lighten-DxMtmZc$default, reason: not valid java name */
    public static /* synthetic */ long m25lightenDxMtmZc$default(long j, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return m24lightenDxMtmZc(j, f);
    }

    /* renamed from: matchSaturation--OWjLjI, reason: not valid java name */
    public static final long m26matchSaturationOWjLjI(long j, long j2) {
        l83 l83VarA = yd5.O(j).a();
        l83 l83VarA2 = yd5.O(j2).a();
        float f = l83VarA.a;
        float f2 = l83VarA2.b;
        float f3 = l83VarA2.c;
        l83 l83Var = new l83(f, f2, f3, 1.0f);
        ww1 ww1Var = l83.e;
        h91 h91Var = ww1Var == sm7.Y ? l91.e : ww1Var == q57.c ? l91.q : ww1Var == q57.d ? l91.r : ww1Var == q57.e ? l91.o : ww1Var == q57.f ? l91.j : ww1Var == q57.g ? l91.i : ww1Var == z54.a ? l91.t : ww1Var == b2a.b ? l91.s : ww1Var == q57.h ? l91.k : ww1Var == q57.i ? l91.l : ww1Var == q57.b ? l91.f : ww1Var == q57.j ? l91.p : null;
        if (h91Var == null) {
            l57 l57VarC = l83Var.c();
            return k75.e(l57VarC.a, l57VarC.b, l57VarC.c, l57VarC.d, 16);
        }
        float[] fArr = {f, f2, f3, 1.0f};
        return k75.d(fArr[0], fArr[1], fArr[2], fArr[3], h91Var);
    }

    /* renamed from: toHex-Iv8Zu3U, reason: not valid java name */
    public static final String m27toHexIv8Zu3U(long j, boolean z, String str, boolean z2) {
        str.getClass();
        int iM0 = k75.m0(p81.d(j) * 255.0f);
        int iM02 = k75.m0(p81.h(j) * 255.0f);
        int iM03 = k75.m0(p81.g(j) * 255.0f);
        int iM04 = k75.m0(p81.e(j) * 255.0f);
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(str);
        }
        if (z2 || iM0 < 255) {
            sb.append(format(iM0));
        }
        sb.append(format(iM02));
        sb.append(format(iM03));
        sb.append(format(iM04));
        String upperCase = sb.toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return upperCase;
    }

    /* renamed from: toHex-Iv8Zu3U$default, reason: not valid java name */
    public static /* synthetic */ String m28toHexIv8Zu3U$default(long j, boolean z, String str, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            str = "#";
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return m27toHexIv8Zu3U(j, z, str, z2);
    }

    /* renamed from: toTonalPalette-8_81llA, reason: not valid java name */
    public static final wb9 m29toTonalPalette8_81llA(long j) {
        return TonalPaletteKt.m60from4WTKRHQ(wb9.e, j);
    }
}

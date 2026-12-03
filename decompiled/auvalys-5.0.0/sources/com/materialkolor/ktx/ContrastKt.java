package com.materialkolor.ktx;

import defpackage.g93;
import defpackage.ik1;
import defpackage.k75;
import defpackage.rw;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ContrastKt {
    /* renamed from: contrastRatio--OWjLjI, reason: not valid java name */
    public static final double m30contrastRatioOWjLjI(long j, long j2) {
        double[] dArrI0 = rw.i0(k75.v0(j));
        double[] dArrI02 = rw.i0(k75.v0(j2));
        double d = dArrI0[1];
        double d2 = dArrI02[1];
        double dMax = Math.max(d, d2);
        if (dMax != d2) {
            d = d2;
        }
        return (dMax + 5.0d) / (d + 5.0d);
    }

    /* renamed from: hasEnoughContrast-jxsXWHM, reason: not valid java name */
    public static final boolean m31hasEnoughContrastjxsXWHM(long j, long j2, ik1 ik1Var) {
        ik1Var.getClass();
        return Double.compare(m30contrastRatioOWjLjI(j, j2), ik1Var.X) >= 0;
    }

    /* renamed from: hasEnoughContrast-jxsXWHM$default, reason: not valid java name */
    public static /* synthetic */ boolean m32hasEnoughContrastjxsXWHM$default(long j, long j2, ik1 ik1Var, int i, Object obj) {
        if ((i & 2) != 0) {
            ik1Var = ik1.WCAG_AA_NORMAL_TEXT;
        }
        return m31hasEnoughContrastjxsXWHM(j, j2, ik1Var);
    }

    /* renamed from: tonalContrastRatio--OWjLjI, reason: not valid java name */
    public static final double m33tonalContrastRatioOWjLjI(long j, long j2) {
        g93 g93VarM49toHct8_81llA = HctKt.m49toHct8_81llA(j);
        g93 g93VarM49toHct8_81llA2 = HctKt.m49toHct8_81llA(j2);
        double d = g93VarM49toHct8_81llA.d;
        double d2 = g93VarM49toHct8_81llA2.d;
        double dJ0 = rw.j0(d);
        double dJ02 = rw.j0(d2);
        double dMax = Math.max(dJ0, dJ02);
        if (dMax != dJ02) {
            dJ0 = dJ02;
        }
        return (dMax + 5.0d) / (dJ0 + 5.0d);
    }
}

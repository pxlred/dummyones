package com.materialkolor.ktx;

import defpackage.g93;
import defpackage.k75;
import defpackage.ub9;
import defpackage.wb9;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class TonalPaletteKt {
    public static final wb9 from(ub9 ub9Var, int i) {
        ub9Var.getClass();
        g93 g93Var = new g93(i);
        return new wb9(g93Var.b, g93Var.c, g93Var);
    }

    /* renamed from: from-4WTKRHQ, reason: not valid java name */
    public static final wb9 m60from4WTKRHQ(ub9 ub9Var, long j) {
        ub9Var.getClass();
        return from(ub9Var, k75.v0(j));
    }

    public static final long toneColor(wb9 wb9Var, int i) {
        wb9Var.getClass();
        return wb9Var.b(i) << 32;
    }

    public static final wb9 from(ub9 ub9Var, g93 g93Var) {
        ub9Var.getClass();
        g93Var.getClass();
        return new wb9(g93Var.b, g93Var.c, g93Var);
    }
}

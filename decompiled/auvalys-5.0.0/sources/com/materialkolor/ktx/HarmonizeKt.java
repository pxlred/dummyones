package com.materialkolor.ktx;

import defpackage.b91;
import defpackage.f93;
import defpackage.g93;
import defpackage.rr5;
import defpackage.zc0;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class HarmonizeKt {
    /* renamed from: harmonize-IbeAmgk, reason: not valid java name */
    public static final long m42harmonizeIbeAmgk(zc0 zc0Var, long j, long j2, boolean z) {
        zc0Var.getClass();
        if (z) {
            j = ColorKt.m26matchSaturationOWjLjI(j, j2);
        }
        f93 f93Var = g93.e;
        g93 g93VarM48from4WTKRHQ = HctKt.m48from4WTKRHQ(f93Var, j);
        g93 g93VarM48from4WTKRHQ2 = HctKt.m48from4WTKRHQ(f93Var, j2);
        g93VarM48from4WTKRHQ.getClass();
        g93VarM48from4WTKRHQ2.getClass();
        double d = g93VarM48from4WTKRHQ.b;
        double d2 = g93VarM48from4WTKRHQ2.b;
        double dMin = Math.min((180.0d - Math.abs(Math.abs(d - d2) - 180.0d)) * 0.5d, 15.0d);
        double d3 = (d2 - d) % 360.0d;
        if (d3 < 0.0d) {
            d3 += 360.0d;
        }
        double d4 = ((dMin * (d3 <= 180.0d ? 1.0d : -1.0d)) + d) % 360.0d;
        if (d4 < 0.0d) {
            d4 += 360.0d;
        }
        return HctKt.toColor(new g93(rr5.o0(d4, g93VarM48from4WTKRHQ.c, g93VarM48from4WTKRHQ.d)));
    }

    /* renamed from: harmonize-IbeAmgk$default, reason: not valid java name */
    public static /* synthetic */ long m43harmonizeIbeAmgk$default(zc0 zc0Var, long j, long j2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return m42harmonizeIbeAmgk(zc0Var, j, j2, z);
    }

    /* renamed from: harmonize-jxsXWHM, reason: not valid java name */
    public static final long m44harmonizejxsXWHM(long j, long j2, boolean z) {
        return m42harmonizeIbeAmgk(zc0.a, j, j2, z);
    }

    /* renamed from: harmonize-jxsXWHM$default, reason: not valid java name */
    public static /* synthetic */ long m45harmonizejxsXWHM$default(long j, long j2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m44harmonizejxsXWHM(j, j2, z);
    }

    /* renamed from: harmonizeWithPrimary-bw27NRU, reason: not valid java name */
    public static final long m46harmonizeWithPrimarybw27NRU(b91 b91Var, long j, boolean z) {
        b91Var.getClass();
        return m42harmonizeIbeAmgk(zc0.a, j, b91Var.a, z);
    }

    /* renamed from: harmonizeWithPrimary-bw27NRU$default, reason: not valid java name */
    public static /* synthetic */ long m47harmonizeWithPrimarybw27NRU$default(b91 b91Var, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m46harmonizeWithPrimarybw27NRU(b91Var, j, z);
    }
}

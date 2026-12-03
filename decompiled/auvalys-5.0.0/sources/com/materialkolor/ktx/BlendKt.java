package com.materialkolor.ktx;

import defpackage.dt1;
import defpackage.k75;
import defpackage.rr5;
import defpackage.rw;
import defpackage.zc0;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class BlendKt {
    /* renamed from: blend-IbeAmgk, reason: not valid java name */
    public static final long m12blendIbeAmgk(zc0 zc0Var, long j, long j2, float f) {
        zc0Var.getClass();
        return zc0.a(f, k75.v0(j), k75.v0(j2)) << 32;
    }

    /* renamed from: blend-jxsXWHM, reason: not valid java name */
    public static final long m13blendjxsXWHM(long j, long j2, float f) {
        return m12blendIbeAmgk(zc0.a, j, j2, f);
    }

    /* renamed from: blend-jxsXWHM$default, reason: not valid java name */
    public static /* synthetic */ long m14blendjxsXWHM$default(long j, long j2, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.5f;
        }
        return m13blendjxsXWHM(j, j2, f);
    }

    /* renamed from: blendHue-IbeAmgk, reason: not valid java name */
    public static final long m15blendHueIbeAmgk(zc0 zc0Var, long j, long j2, float f) {
        zc0Var.getClass();
        int iV0 = k75.v0(j);
        int iO0 = rr5.o0(dt1.W(zc0.a(f, iV0, k75.v0(j2))).a, dt1.W(iV0).b, rw.Q(iV0));
        dt1.W(iO0);
        rw.Q(iO0);
        return iO0 << 32;
    }

    /* renamed from: blendHue-jxsXWHM, reason: not valid java name */
    public static final long m16blendHuejxsXWHM(long j, long j2, float f) {
        return m15blendHueIbeAmgk(zc0.a, j, j2, f);
    }

    /* renamed from: blendHue-jxsXWHM$default, reason: not valid java name */
    public static /* synthetic */ long m17blendHuejxsXWHM$default(long j, long j2, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.5f;
        }
        return m16blendHuejxsXWHM(j, j2, f);
    }
}

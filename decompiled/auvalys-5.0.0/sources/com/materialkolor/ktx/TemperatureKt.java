package com.materialkolor.ktx;

import defpackage.xz8;
import defpackage.yz8;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class TemperatureKt {
    /* renamed from: TemperatureCache-8_81llA, reason: not valid java name */
    public static final yz8 m56TemperatureCache8_81llA(long j) {
        return new yz8(HctKt.m49toHct8_81llA(j));
    }

    /* renamed from: isCool-8_81llA, reason: not valid java name */
    public static final boolean m57isCool8_81llA(long j) {
        return m59temperature4WTKRHQ(yz8.f, j) < 0.0d;
    }

    /* renamed from: isWarm-8_81llA, reason: not valid java name */
    public static final boolean m58isWarm8_81llA(long j) {
        return m59temperature4WTKRHQ(yz8.f, j) > 0.0d;
    }

    /* renamed from: temperature-4WTKRHQ, reason: not valid java name */
    public static final double m59temperature4WTKRHQ(xz8 xz8Var, long j) {
        xz8Var.getClass();
        return xz8.a(HctKt.m49toHct8_81llA(j));
    }
}

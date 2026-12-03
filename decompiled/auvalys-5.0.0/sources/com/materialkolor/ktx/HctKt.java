package com.materialkolor.ktx;

import defpackage.f93;
import defpackage.g93;
import defpackage.j81;
import defpackage.k75;
import defpackage.p81;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class HctKt {
    /* renamed from: from-4WTKRHQ, reason: not valid java name */
    public static final g93 m48from4WTKRHQ(f93 f93Var, long j) {
        f93Var.getClass();
        return new g93(k75.v0(j));
    }

    public static final long toColor(g93 g93Var) {
        g93Var.getClass();
        return g93Var.a << 32;
    }

    public static final List<p81> toColors(List<g93> list) {
        list.getClass();
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new p81(toColor((g93) it.next())));
        }
        return arrayList;
    }

    /* renamed from: toHct-8_81llA, reason: not valid java name */
    public static final g93 m49toHct8_81llA(long j) {
        return m48from4WTKRHQ(g93.e, j);
    }

    public static final List<g93> toHcts(List<p81> list) {
        list.getClass();
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m49toHct8_81llA(((p81) it.next()).a));
        }
        return arrayList;
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ef7 {
    public final List a;
    public final Map b;
    public final Map c;
    public final List d;
    public final tf7 e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [he2] */
    public ef7(List list, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ArrayList arrayList, tf7 tf7Var, int i) {
        int i2 = i & 2;
        ?? r1 = he2.X;
        linkedHashMap = i2 != 0 ? r1 : linkedHashMap;
        linkedHashMap2 = (i & 4) != 0 ? r1 : linkedHashMap2;
        List list2 = (i & 8) != 0 ? ge2.X : arrayList;
        tf7Var = (i & 16) != 0 ? null : tf7Var;
        linkedHashMap.getClass();
        linkedHashMap2.getClass();
        list2.getClass();
        this.a = list;
        this.b = linkedHashMap;
        this.c = linkedHashMap2;
        this.d = list2;
        this.e = tf7Var;
    }

    public final String toString() {
        tf7 tf7Var = this.e;
        return "Request(streams=" + this.a + (tf7Var == null ? "" : ", template=".concat(tf7.b(tf7Var.a))) + ")@" + Integer.toHexString(hashCode());
    }
}

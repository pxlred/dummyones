package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d36 {
    public final ArrayList a;
    public final LinkedHashMap b;
    public final jj c;
    public final LinkedHashMap d;

    public d36(ArrayList arrayList, LinkedHashMap linkedHashMap, jj jjVar, LinkedHashMap linkedHashMap2) {
        this.a = arrayList;
        this.b = linkedHashMap;
        this.c = jjVar;
        this.d = linkedHashMap2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d36)) {
            return false;
        }
        d36 d36Var = (d36) obj;
        return this.a.equals(d36Var.a) && this.b.equals(d36Var.b) && tt3.o0(this.c, d36Var.c) && this.d.equals(d36Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        jj jjVar = this.c;
        return this.d.hashCode() + ((iHashCode + (jjVar == null ? 0 : jjVar.hashCode())) * 31);
    }

    public final String toString() {
        return "OutputConfigurations(all=" + this.a + ", deferred=" + this.b + ", postviewOutput=" + this.c + ", outputSurfaceMap=" + this.d + ")";
    }
}

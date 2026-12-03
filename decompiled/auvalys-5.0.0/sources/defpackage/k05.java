package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k05 {
    public final String a;
    public final long b;
    public final long c;
    public final List d;
    public final ya e;
    public final boolean f;

    public /* synthetic */ k05(String str, long j, long j2, ArrayList arrayList, ya yaVar, int i) {
        this(str, (i & 2) != 0 ? -1L : j, (i & 4) != 0 ? -1L : j2, (i & 8) != 0 ? ge2.X : arrayList, (i & 16) != 0 ? null : yaVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.List] */
    public static k05 a(k05 k05Var, long j, long j2, ArrayList arrayList, int i) {
        String str = k05Var.a;
        if ((i & 2) != 0) {
            j = k05Var.b;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = k05Var.c;
        }
        long j4 = j2;
        ArrayList arrayList2 = arrayList;
        if ((i & 8) != 0) {
            arrayList2 = k05Var.d;
        }
        ArrayList arrayList3 = arrayList2;
        ya yaVar = (i & 16) != 0 ? k05Var.e : ya.h0;
        boolean z = k05Var.f;
        k05Var.getClass();
        str.getClass();
        arrayList3.getClass();
        return new k05(str, j3, j4, arrayList3, yaVar, z);
    }

    public final boolean b() {
        return !this.d.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k05)) {
            return false;
        }
        k05 k05Var = (k05) obj;
        return tt3.o0(this.a, k05Var.a) && this.b == k05Var.b && this.c == k05Var.c && tt3.o0(this.d, k05Var.d) && this.e == k05Var.e && this.f == k05Var.f;
    }

    public final int hashCode() {
        int iF = fo0.f(wl1.c(this.c, wl1.c(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
        ya yaVar = this.e;
        return Boolean.hashCode(this.f) + ((iF + (yaVar == null ? 0 : yaVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbQ = wl1.q("LyricLine(text=", this.a, ", startMs=", this.b);
        u06.B(sbQ, ", endMs=", this.c, ", pieces=");
        sbQ.append(this.d);
        sbQ.append(", agent=");
        sbQ.append(this.e);
        sbQ.append(", background=");
        return u06.t(sbQ, this.f, ")");
    }

    public k05(String str, long j, long j2, List list, ya yaVar, boolean z) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = list;
        this.e = yaVar;
        this.f = z;
    }
}

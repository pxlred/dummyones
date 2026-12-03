package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class co7 {
    public static final bo7 Companion = new bo7();
    public static final g84[] f;
    public final List a;
    public final List b;
    public final String c;
    public final wn7 d;
    public final long e;

    static {
        e87 e87Var = new e87((byte) 24);
        fc4 fc4Var = fc4.X;
        f = new g84[]{q42.I(fc4Var, e87Var), q42.I(fc4Var, new e87((byte) 25)), null, null, null};
    }

    public /* synthetic */ co7(int i, List list, List list2, String str, wn7 wn7Var, long j) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, ao7.a.d());
            throw null;
        }
        this.a = list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = wn7Var;
        }
        if ((i & 16) == 0) {
            this.e = System.currentTimeMillis();
        } else {
            this.e = j;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof co7)) {
            return false;
        }
        co7 co7Var = (co7) obj;
        return tt3.o0(this.a, co7Var.a) && tt3.o0(this.b, co7Var.b) && tt3.o0(this.c, co7Var.c) && tt3.o0(this.d, co7Var.d) && this.e == co7Var.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        wn7 wn7Var = this.d;
        return Long.hashCode(this.e) + ((iHashCode3 + (wn7Var != null ? wn7Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedQueue(items=");
        sb.append(this.a);
        sb.append(", order=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", feed=");
        sb.append(this.d);
        sb.append(", savedAt=");
        return u06.q(sb, this.e, ")");
    }

    public co7(List list, ArrayList arrayList, String str, wn7 wn7Var, int i) {
        arrayList = (i & 2) != 0 ? null : arrayList;
        str = (i & 4) != 0 ? null : str;
        wn7Var = (i & 8) != 0 ? null : wn7Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = list;
        this.b = arrayList;
        this.c = str;
        this.d = wn7Var;
        this.e = jCurrentTimeMillis;
    }
}

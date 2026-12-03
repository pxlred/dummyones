package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oh2 {
    public static final nh2 Companion = new nh2();
    public static final g84[] d = {null, q42.I(fc4.X, new dh2(2)), null};
    public final String a;
    public final List b;
    public final long c;

    public /* synthetic */ oh2(int i, String str, List list, long j) {
        if (7 != (i & 7)) {
            kz7.F0(i, 7, mh2.a.d());
            throw null;
        }
        this.a = str;
        this.b = list;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oh2)) {
            return false;
        }
        oh2 oh2Var = (oh2) obj;
        return tt3.o0(this.a, oh2Var.a) && tt3.o0(this.b, oh2Var.b) && this.c == oh2Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + fo0.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EqUserPreset(name=");
        sb.append(this.a);
        sb.append(", gains=");
        sb.append(this.b);
        sb.append(", createdAt=");
        return u06.q(sb, this.c, ")");
    }

    public oh2(String str, List list, long j) {
        list.getClass();
        this.a = str;
        this.b = list;
        this.c = j;
    }
}

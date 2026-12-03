package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hh5 implements jh5 {
    public final String a;
    public final List b;
    public final boolean c;

    public hh5(String str, List list, boolean z) {
        str.getClass();
        this.a = str;
        this.b = list;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hh5)) {
            return false;
        }
        hh5 hh5Var = (hh5) obj;
        return tt3.o0(this.a, hh5Var.a) && this.b.equals(hh5Var.b) && this.c == hh5Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fo0.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Export(name=");
        sb.append(this.a);
        sb.append(", songs=");
        sb.append(this.b);
        sb.append(", online=");
        return u06.t(sb, this.c, ")");
    }
}

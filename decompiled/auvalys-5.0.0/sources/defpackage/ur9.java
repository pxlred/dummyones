package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ur9 {
    public final String a;
    public final long b;
    public final long c;
    public final List d;

    public ur9(String str, long j, long j2, List list) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur9)) {
            return false;
        }
        ur9 ur9Var = (ur9) obj;
        return tt3.o0(this.a, ur9Var.a) && this.b == ur9Var.b && this.c == ur9Var.c && tt3.o0(this.d, ur9Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + wl1.c(this.c, wl1.c(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbQ = wl1.q("VideoLine(text=", this.a, ", startMs=", this.b);
        u06.B(sbQ, ", endMs=", this.c, ", words=");
        sbQ.append(this.d);
        sbQ.append(")");
        return sbQ.toString();
    }

    public /* synthetic */ ur9(String str) {
        this(str, -1L, -1L, ge2.X);
    }
}

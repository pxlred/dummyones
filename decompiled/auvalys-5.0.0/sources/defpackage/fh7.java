package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fh7 implements hh7 {
    public final List a;
    public final String b;
    public final boolean c;

    public fh7(String str, List list, boolean z) {
        list.getClass();
        this.a = list;
        this.b = str;
        this.c = z;
    }

    public static fh7 a(fh7 fh7Var, boolean z, int i) {
        List list = fh7Var.a;
        String str = (i & 2) != 0 ? fh7Var.b : null;
        list.getClass();
        return new fh7(str, list, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fh7)) {
            return false;
        }
        fh7 fh7Var = (fh7) obj;
        return tt3.o0(this.a, fh7Var.a) && tt3.o0(this.b, fh7Var.b) && this.c == fh7Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Flat(items=");
        sb.append(this.a);
        sb.append(", continuation=");
        sb.append(this.b);
        sb.append(", loadingMore=");
        return u06.t(sb, this.c, ")");
    }
}

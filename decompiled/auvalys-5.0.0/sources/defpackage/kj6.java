package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kj6 {
    public final String a;
    public final List b;
    public final String c;
    public final Integer d;
    public final boolean e;

    public kj6(String str, List list, String str2, Integer num, boolean z) {
        this.a = str;
        this.b = list;
        this.c = str2;
        this.d = num;
        this.e = z;
    }

    public final String a() {
        String str = (String) i81.L0(this.b);
        String strK = str != null ? j79.k(str) : null;
        return strK == null ? "" : strK;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kj6)) {
            return false;
        }
        kj6 kj6Var = (kj6) obj;
        return this.a.equals(kj6Var.a) && this.b.equals(kj6Var.b) && tt3.o0(this.c, kj6Var.c) && tt3.o0(this.d, kj6Var.d) && this.e == kj6Var.e;
    }

    public final int hashCode() {
        int iF = fo0.f(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        return Boolean.hashCode(this.e) + ((iHashCode + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayingSong(title=");
        sb.append(this.a);
        sb.append(", artists=");
        sb.append(this.b);
        sb.append(", album=");
        sb.append(this.c);
        sb.append(", durationSec=");
        sb.append(this.d);
        sb.append(", isVideo=");
        return u06.t(sb, this.e, ")");
    }
}

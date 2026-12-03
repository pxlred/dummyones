package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gh2 {
    public static final fh2 Companion = new fh2();
    public static final g84[] h;
    public final String a;
    public final String b;
    public final double c;
    public final List d;
    public final String e;
    public final long f;
    public final Map g;

    static {
        dh2 dh2Var = new dh2((byte) 0);
        fc4 fc4Var = fc4.X;
        h = new g84[]{null, null, null, q42.I(fc4Var, dh2Var), null, null, q42.I(fc4Var, new dh2((byte) 1))};
    }

    public /* synthetic */ gh2(int i, String str, String str2, double d, List list, String str3, long j, Map map) {
        if (63 != (i & 63)) {
            kz7.F0(i, 63, eh2.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = list;
        this.e = str3;
        this.f = j;
        if ((i & 64) == 0) {
            this.g = he2.X;
        } else {
            this.g = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh2)) {
            return false;
        }
        gh2 gh2Var = (gh2) obj;
        return tt3.o0(this.a, gh2Var.a) && tt3.o0(this.b, gh2Var.b) && Double.compare(this.c, gh2Var.c) == 0 && tt3.o0(this.d, gh2Var.d) && tt3.o0(this.e, gh2Var.e) && this.f == gh2Var.f && tt3.o0(this.g, gh2Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + wl1.c(this.f, u06.c(fo0.f(u06.a(this.c, u06.c(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d), 31, this.e), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("EqProfile(id=", this.a, ", name=", this.b, ", preampDb=");
        sbO.append(this.c);
        sbO.append(", bands=");
        sbO.append(this.d);
        sbO.append(", origin=");
        sbO.append(this.e);
        sbO.append(", createdAt=");
        sbO.append(this.f);
        sbO.append(", meta=");
        sbO.append(this.g);
        sbO.append(")");
        return sbO.toString();
    }

    public gh2(String str, String str2, double d, ArrayList arrayList, String str3, long j, LinkedHashMap linkedHashMap) {
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = arrayList;
        this.e = str3;
        this.f = j;
        this.g = linkedHashMap;
    }
}

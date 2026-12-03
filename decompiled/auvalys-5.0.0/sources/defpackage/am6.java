package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class am6 {
    public static final zl6 Companion = new zl6();
    public static final g84[] c = {null, q42.I(fc4.X, new yi6((byte) 8))};
    public final String a;
    public final Map b;

    public /* synthetic */ am6(int i, String str, Map map) {
        this.a = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.b = he2.X;
        } else {
            this.b = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof am6)) {
            return false;
        }
        am6 am6Var = (am6) obj;
        return tt3.o0(this.a, am6Var.a) && tt3.o0(this.b, am6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Data(user=" + this.a + ", entries=" + this.b + ")";
    }

    public am6(String str, Map map) {
        str.getClass();
        map.getClass();
        this.a = str;
        this.b = map;
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b39 {
    public static final a39 Companion = new a39();
    public final String a;
    public final Integer b;

    public /* synthetic */ b39(int i, String str, Integer num) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, z29.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b39)) {
            return false;
        }
        b39 b39Var = (b39) obj;
        return tt3.o0(this.a, b39Var.a) && tt3.o0(this.b, b39Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "TemuSummary(key=" + this.a + ", match=" + this.b + ")";
    }

    public b39(Integer num, String str) {
        str.getClass();
        this.a = str;
        this.b = num;
    }
}

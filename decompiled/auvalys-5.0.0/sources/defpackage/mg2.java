package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mg2 implements og2 {
    public static final lg2 Companion = new lg2();
    public final String a;

    public /* synthetic */ mg2(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            kz7.F0(i, 1, kg2.a.d());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mg2) && tt3.o0(this.a, ((mg2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return u06.n("Profile(id=", this.a, ")");
    }

    public mg2(String str) {
        str.getClass();
        this.a = str;
    }
}

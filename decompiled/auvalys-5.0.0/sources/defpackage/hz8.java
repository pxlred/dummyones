package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hz8 {
    public static final gz8 Companion = new gz8();
    public final String a;
    public final int b;

    public /* synthetic */ hz8(int i, int i2, String str) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, fz8.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = 1;
        } else {
            this.b = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hz8)) {
            return false;
        }
        hz8 hz8Var = (hz8) obj;
        return tt3.o0(this.a, hz8Var.a) && this.b == hz8Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TasteLink(n=" + this.a + ", w=" + this.b + ")";
    }

    public hz8(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }
}

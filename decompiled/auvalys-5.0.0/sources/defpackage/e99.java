package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e99 {
    public static final d99 Companion = new d99();
    public final String a;
    public final int b;
    public final int c;

    public /* synthetic */ e99(int i, int i2, int i3, String str) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, c99.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i2;
        }
        if ((i & 4) == 0) {
            this.c = 0;
        } else {
            this.c = i3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e99)) {
            return false;
        }
        e99 e99Var = (e99) obj;
        return tt3.o0(this.a, e99Var.a) && this.b == e99Var.b && this.c == e99Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fo0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Thumbnail(url=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        return u06.p(sb, this.c, ")");
    }

    public e99(String str, int i, int i2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
    }
}

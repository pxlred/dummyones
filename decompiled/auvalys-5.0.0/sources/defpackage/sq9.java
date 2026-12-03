package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sq9 {
    public static final rq9 Companion = new rq9();
    public final int a;
    public final String b;
    public final int c;
    public final int d;
    public final String e;

    public /* synthetic */ sq9(int i, int i2, String str, int i3, int i4, String str2) {
        if (31 != (i & 31)) {
            kz7.F0(i, 31, qq9.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
        this.c = i3;
        this.d = i4;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sq9)) {
            return false;
        }
        sq9 sq9Var = (sq9) obj;
        return this.a == sq9Var.a && tt3.o0(this.b, sq9Var.b) && this.c == sq9Var.c && this.d == sq9Var.d && tt3.o0(this.e, sq9Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fo0.d(this.d, fo0.d(this.c, u06.c(Integer.hashCode(this.a) * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoFormat(itag=");
        sb.append(this.a);
        sb.append(", mimeType=");
        sb.append(this.b);
        sb.append(", width=");
        u06.v(this.c, this.d, ", height=", ", url=", sb);
        return u06.s(sb, this.e, ")");
    }

    public sq9(int i, int i2, int i3, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = i3;
        this.e = str2;
    }
}

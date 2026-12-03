package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dm6 {
    public static final cm6 Companion = new cm6();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ dm6(int i, int i2, long j, String str, String str2) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, bm6.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        this.c = (i & 4) == 0 ? 0 : i2;
        if ((i & 8) == 0) {
            this.d = 0L;
        } else {
            this.d = j;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dm6)) {
            return false;
        }
        dm6 dm6Var = (dm6) obj;
        return tt3.o0(this.a, dm6Var.a) && tt3.o0(this.b, dm6Var.b) && this.c == dm6Var.c && this.d == dm6Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + fo0.d(this.c, u06.c(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Entry(code=", this.a, ", title=", this.b, ", count=");
        sbO.append(this.c);
        sbO.append(", updated=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }

    public dm6(int i, long j, String str, String str2) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}

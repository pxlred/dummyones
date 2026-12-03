package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wa6 {
    public static final va6 Companion = new va6();
    public final String a;
    public final String b;
    public final long c;

    public /* synthetic */ wa6(int i, long j, String str, String str2) {
        if (7 != (i & 7)) {
            kz7.F0(i, 7, ua6.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wa6)) {
            return false;
        }
        wa6 wa6Var = (wa6) obj;
        return tt3.o0(this.a, wa6Var.a) && tt3.o0(this.b, wa6Var.b) && this.c == wa6Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u06.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u06.q(um2.o("PendingLogin(state=", this.a, ", verifier=", this.b, ", at="), this.c, ")");
    }

    public wa6(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }
}

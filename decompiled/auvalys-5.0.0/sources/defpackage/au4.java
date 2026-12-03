package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class au4 {
    public static final zt4 Companion = new zt4();
    public final String a;
    public final mt4 b;
    public final du4 c;
    public final long d;

    public /* synthetic */ au4(int i, String str, mt4 mt4Var, du4 du4Var, long j) {
        if (3 != (i & 3)) {
            kz7.F0(i, 3, yt4.a.d());
            throw null;
        }
        this.a = str;
        this.b = mt4Var;
        if ((i & 4) == 0) {
            this.c = new du4();
        } else {
            this.c = du4Var;
        }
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
        if (!(obj instanceof au4)) {
            return false;
        }
        au4 au4Var = (au4) obj;
        return tt3.o0(this.a, au4Var.a) && tt3.o0(this.b, au4Var.b) && tt3.o0(this.c, au4Var.c) && this.d == au4Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "LiveSuggestion(id=" + this.a + ", song=" + this.b + ", by=" + this.c + ", at=" + this.d + ")";
    }

    public au4(String str, mt4 mt4Var, du4 du4Var, long j) {
        mt4Var.getClass();
        this.a = str;
        this.b = mt4Var;
        this.c = du4Var;
        this.d = j;
    }
}

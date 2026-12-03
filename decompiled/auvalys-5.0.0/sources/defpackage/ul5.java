package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ul5 {
    public static final tl5 Companion = new tl5();
    public final String a;
    public final kj4 b;
    public final Long c;

    public /* synthetic */ ul5(int i, String str, kj4 kj4Var, Long l) {
        if (3 != (i & 3)) {
            kz7.F0(i, 3, sl5.a.d());
            throw null;
        }
        this.a = str;
        this.b = kj4Var;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ul5)) {
            return false;
        }
        ul5 ul5Var = (ul5) obj;
        return tt3.o0(this.a, ul5Var.a) && tt3.o0(this.b, ul5Var.b) && tt3.o0(this.c, ul5Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Long l = this.c;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Mood(title=" + this.a + ", link=" + this.b + ", color=" + this.c + ")";
    }

    public ul5(String str, kj4 kj4Var, Long l) {
        this.a = str;
        this.b = kj4Var;
        this.c = l;
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l5a {
    public final String a;
    public final m38 b;
    public final int c;
    public final boolean d;

    public l5a(String str, m38 m38Var, int i, boolean z) {
        m38Var.getClass();
        this.a = str;
        this.b = m38Var;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l5a)) {
            return false;
        }
        l5a l5aVar = (l5a) obj;
        return this.a.equals(l5aVar.a) && tt3.o0(this.b, l5aVar.b) && this.c == l5aVar.c && this.d == l5aVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + fo0.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "YtShelf(key=" + this.a + ", shelf=" + this.b + ", index=" + this.c + ", paged=" + this.d + ")";
    }
}

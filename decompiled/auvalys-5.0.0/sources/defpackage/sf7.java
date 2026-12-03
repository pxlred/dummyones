package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sf7 extends nq0 {
    public final uv9 a;
    public final List b;
    public final g63 c;
    public final jk0 d;

    public sf7(uv9 uv9Var, List list, g63 g63Var, jk0 jk0Var) {
        this.a = uv9Var;
        this.b = list;
        this.c = g63Var;
        this.d = jk0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sf7) {
            sf7 sf7Var = (sf7) obj;
            return this.a == sf7Var.a && this.b.equals(sf7Var.b) && this.c == sf7Var.c && this.d == sf7Var.d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + u06.d((this.c.hashCode() + fo0.f(this.a.hashCode() * 31, 31, this.b)) * 31, 31, false);
    }

    public final String toString() {
        return "RequestOpen(virtualCamera=" + this.a + ", sharedCameraIds=" + this.b + ", graphListener=" + this.c + ", isPrewarm=false, isForegroundObserver=" + this.d + ")";
    }
}

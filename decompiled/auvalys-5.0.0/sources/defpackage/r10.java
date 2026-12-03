package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r10 implements t10 {
    public final iz5 a;
    public final Set b;
    public final Set c;

    public r10(iz5 iz5Var, Set set, Set set2) {
        this.a = iz5Var;
        this.b = set;
        this.c = set2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r10)) {
            return false;
        }
        r10 r10Var = (r10) obj;
        return this.a.equals(r10Var.a) && this.b.equals(r10Var.b) && this.c.equals(r10Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Ready(summary=" + this.a + ", choices=" + this.b + ", movedBefore=" + this.c + ")";
    }
}

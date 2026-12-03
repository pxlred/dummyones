package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s65 {
    public static final s65 d;
    public final Set a;
    public final Set b;
    public final Set c;

    static {
        le2 le2Var = le2.X;
        d = new s65(le2Var, le2Var, le2Var);
    }

    public s65(Set set, Set set2, Set set3) {
        this.a = set;
        this.b = set2;
        this.c = set3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s65)) {
            return false;
        }
        s65 s65Var = (s65) obj;
        return this.a.equals(s65Var.a) && this.b.equals(s65Var.b) && this.c.equals(s65Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Marks(liked=" + this.a + ", library=" + this.b + ", downloaded=" + this.c + ")";
    }
}

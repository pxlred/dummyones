package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dl7 {
    public static final dl7 e;
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;

    static {
        le2 le2Var = le2.X;
        e = new dl7(le2Var, le2Var, le2Var, le2Var);
    }

    public dl7(Set set, Set set2, Set set3, Set set4) {
        this.a = set;
        this.b = set2;
        this.c = set3;
        this.d = set4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dl7)) {
            return false;
        }
        dl7 dl7Var = (dl7) obj;
        return this.a.equals(dl7Var.a) && this.b.equals(dl7Var.b) && this.c.equals(dl7Var.c) && this.d.equals(dl7Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RowMarks(liked=" + this.a + ", library=" + this.b + ", downloaded=" + this.c + ", downloading=" + this.d + ")";
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ft3 extends oi3 {
    public final String b;
    public final String c;
    public final String d;

    public ft3(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ft3.class != obj.getClass()) {
            return false;
        }
        ft3 ft3Var = (ft3) obj;
        return this.c.equals(ft3Var.c) && this.b.equals(ft3Var.b) && this.d.equals(ft3Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + u06.c(u06.c(527, 31, this.b), 31, this.c);
    }

    @Override // defpackage.oi3
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}

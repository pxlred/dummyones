package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g93 {
    public static final f93 e = new f93();
    public final int a;
    public final double b;
    public final double c;
    public final double d;

    public g93(int i) {
        this.a = i;
        yj0 yj0VarW = dt1.W(i);
        this.b = yj0VarW.a;
        this.c = yj0VarW.b;
        this.d = rw.Q(i);
    }

    public final boolean a() {
        double d = this.b;
        return d >= 170.0d && d < 207.0d;
    }

    public final boolean b() {
        double d = this.b;
        return d >= 105.0d && d < 125.0d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g93) && this.a == ((g93) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return u06.l("Hct(argb=", this.a, ")");
    }
}

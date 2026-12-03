package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ra3 implements sa3 {
    public final long b = p81.c(-4294967296L, 0.38f);

    @Override // defpackage.sa3
    public final long a() {
        return this.b;
    }

    @Override // defpackage.sa3
    public final sk b(n92 n92Var, r08 r08Var, om7 om7Var) {
        om7Var.getClass();
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ra3) && di9.a(this.b, ((ra3) obj).b);
    }

    public final int hashCode() {
        return Integer.hashCode(12) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return u06.o("Plain(color=", p81.i(this.b), ", blendMode=", ah.Q(12), ")");
    }

    @Override // defpackage.sa3
    public final int w() {
        return 12;
    }
}

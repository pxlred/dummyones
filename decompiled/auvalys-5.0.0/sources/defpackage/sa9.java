package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sa9 implements ph7 {
    public final long b;
    public final ph7 c;

    public sa9(long j, ph7 ph7Var) {
        d6.q("Timeout must be non-negative.", j >= 0);
        this.b = j;
        this.c = ph7Var;
    }

    @Override // defpackage.ph7
    public final long a() {
        return this.b;
    }

    @Override // defpackage.ph7
    public final oh7 b(iq0 iq0Var) {
        oh7 oh7VarB = this.c.b(iq0Var);
        long j = this.b;
        return (j <= 0 || iq0Var.b < j - ((long) oh7VarB.a)) ? oh7VarB : oh7.d;
    }
}

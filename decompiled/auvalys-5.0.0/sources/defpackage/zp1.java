package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zp1 implements ie9 {
    public final int b;

    public zp1(int i) {
        this.b = i;
        if (i > 0) {
            return;
        }
        qi0.n("durationMillis must be > 0.");
        throw null;
    }

    @Override // defpackage.ie9
    public final me9 a(pe9 pe9Var, cl3 cl3Var) {
        return !(cl3Var instanceof lr8) ? new kw5(pe9Var, cl3Var) : ((lr8) cl3Var).c == zr1.X ? new kw5(pe9Var, cl3Var) : new aq1(pe9Var, cl3Var, this.b);
    }
}

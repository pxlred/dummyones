package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cj1 {
    public final df0 a;
    public final dt0 b;

    public cj1(df0 df0Var, dt0 dt0Var) {
        this.a = df0Var;
        this.b = dt0Var;
    }

    public final String toString() {
        dt0 dt0Var = this.b;
        em1 em1Var = (em1) dt0Var.i0.k0(em1.Z);
        String str = em1Var != null ? em1Var.Y : null;
        int iHashCode = hashCode();
        y76.q(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        return "Request@" + string + (str != null ? u06.n("[", str, "](") : "(") + "currentBounds()=" + this.a.a() + ", continuation=" + dt0Var + ")";
    }
}

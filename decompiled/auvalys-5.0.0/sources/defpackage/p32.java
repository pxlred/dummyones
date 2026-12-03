package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p32 extends Exception {
    public final Throwable X;

    public p32(Throwable th, bm1 bm1Var, zl1 zl1Var) {
        super("Coroutine dispatcher " + bm1Var + " threw an exception, context = " + zl1Var, th);
        this.X = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.X;
    }
}

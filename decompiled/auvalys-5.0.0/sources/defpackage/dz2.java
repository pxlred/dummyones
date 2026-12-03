package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dz2 extends RuntimeException {
    public final ez2 X;
    public final Throwable Y;

    public dz2(ez2 ez2Var, Throwable th) {
        super(th);
        this.X = ez2Var;
        this.Y = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.Y;
    }
}

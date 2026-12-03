package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j77 implements AutoCloseable {
    public final l32 X;

    public j77(l32 l32Var) {
        this.X = l32Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.X.close();
    }
}

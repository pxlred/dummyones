package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zi2 extends bj2 {
    public final dt0 Z;
    public final /* synthetic */ dj2 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi2(dj2 dj2Var, long j, dt0 dt0Var) {
        super(j);
        this.h0 = dj2Var;
        this.Z = dt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws p32 {
        this.Z.E(this.h0);
    }

    @Override // defpackage.bj2
    public final String toString() {
        return super.toString() + this.Z;
    }
}

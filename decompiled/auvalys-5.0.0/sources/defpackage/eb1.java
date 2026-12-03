package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eb1 implements Runnable {
    public final /* synthetic */ za1 X;
    public final /* synthetic */ km0 Y;
    public final /* synthetic */ long Z;

    public eb1(za1 za1Var, km0 km0Var, long j) {
        this.X = za1Var;
        this.Y = km0Var;
        this.Z = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.X.a.j(this.Y, this.Z);
    }
}

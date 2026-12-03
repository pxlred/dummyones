package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fb1 implements Runnable {
    public final /* synthetic */ za1 X;
    public final /* synthetic */ km0 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long h0;

    public fb1(za1 za1Var, km0 km0Var, long j, long j2) {
        this.X = za1Var;
        this.Y = km0Var;
        this.Z = j;
        this.h0 = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.X.a.y(this.Y, this.Z, this.h0);
    }
}

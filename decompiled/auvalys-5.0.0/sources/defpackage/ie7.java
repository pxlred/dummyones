package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ie7 extends b1 implements cm1 {
    public final /* synthetic */ dg1 Y;
    public final /* synthetic */ je7 Z;

    /* JADX WARN: Illegal instructions before constructor call */
    public ie7(dg1 dg1Var, je7 je7Var) {
        t tVar = t.W0;
        this.Y = dg1Var;
        this.Z = je7Var;
        super(tVar);
    }

    @Override // defpackage.cm1
    public final void w(zl1 zl1Var, Throwable th) throws Throwable {
        dg1 dg1Var = this.Y;
        je7 je7Var = this.Z;
        sd0.t0(th, new r4(dg1Var, je7Var, (byte) 26));
        cm1 cm1Var = (cm1) je7Var.X.k0(t.W0);
        if (cm1Var == null) {
            throw th;
        }
        cm1Var.w(zl1Var, th);
    }
}

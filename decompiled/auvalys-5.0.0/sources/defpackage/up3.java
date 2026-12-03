package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class up3 implements pj8 {
    public Float X;
    public Float Y;
    public final e86 Z;
    public sy8 h0;
    public boolean i0;
    public boolean j0;
    public long k0;
    public final /* synthetic */ wp3 l0;

    public up3(wp3 wp3Var, Float f, Float f2, tp3 tp3Var) {
        this.l0 = wp3Var;
        this.X = f;
        this.Y = f2;
        this.Z = n62.N(f);
        this.h0 = new sy8(tp3Var, mj7.n, this.X, this.Y, null);
    }

    @Override // defpackage.pj8
    public final Object getValue() {
        return this.Z.getValue();
    }
}

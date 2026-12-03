package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fi7 extends r1 {
    public int Z;
    public int h0;
    public final /* synthetic */ gi7 i0;

    public fi7(gi7 gi7Var) {
        this.i0 = gi7Var;
        this.Z = gi7Var.h0;
        this.h0 = gi7Var.Z;
    }

    @Override // defpackage.r1
    public final void a() {
        int i = this.Z;
        if (i == 0) {
            this.X = (byte) 2;
            return;
        }
        gi7 gi7Var = this.i0;
        Object[] objArr = gi7Var.X;
        int i2 = this.h0;
        this.Y = objArr[i2];
        this.X = (byte) 1;
        this.h0 = (i2 + 1) % gi7Var.Y;
        this.Z = i - 1;
    }
}

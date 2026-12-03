package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ua5 implements bl4, ab5 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ db5 Y;
    public final /* synthetic */ boolean Z;

    public /* synthetic */ ua5(db5 db5Var, boolean z, byte b) {
        this.X = b;
        this.Y = db5Var;
        this.Z = z;
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        byte b = this.X;
        boolean z = this.Z;
        db5 db5Var = this.Y;
        lh6 lh6Var = (lh6) obj;
        switch (b) {
            case 0:
                lh6Var.B(db5Var.q.t, z);
                break;
            default:
                lh6Var.B(db5Var.q.t, z);
                break;
        }
    }

    @Override // defpackage.ab5
    public void d(ph3 ph3Var, int i) {
        byte b = this.X;
        boolean z = this.Z;
        db5 db5Var = this.Y;
        switch (b) {
            case 1:
                ph3Var.E0(db5Var.c, i, z);
                break;
            case 2:
                ph3Var.y0(db5Var.c, i, z);
                break;
            default:
                ph3Var.f0(db5Var.c, i, z);
                break;
        }
    }
}

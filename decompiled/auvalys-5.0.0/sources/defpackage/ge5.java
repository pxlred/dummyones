package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ge5 implements re5 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ se5 Y;
    public final /* synthetic */ long Z;

    public /* synthetic */ ge5(se5 se5Var, long j, byte b) {
        this.X = b;
        this.Y = se5Var;
        this.Z = j;
    }

    @Override // defpackage.re5
    public final void a(md5 md5Var) {
        byte b = this.X;
        long j = this.Z;
        se5 se5Var = this.Y;
        switch (b) {
            case 0:
                se5Var.g.t.W((int) j);
                break;
            default:
                se5Var.g.t.P(j);
                break;
        }
    }
}

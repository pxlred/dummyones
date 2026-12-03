package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qy implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ hl3 Y;

    public /* synthetic */ qy(hl3 hl3Var, byte b) {
        this.X = b;
        this.Y = hl3Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        hl3 hl3Var = this.Y;
        switch (b) {
            case 0:
                return hl3Var == null ? tq1.t : hl3Var;
            default:
                return hl3Var;
        }
    }
}

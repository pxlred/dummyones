package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class eu1 implements bl4 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ vf6 Y;

    public /* synthetic */ eu1(ye yeVar, vf6 vf6Var) {
        this.X = (byte) 0;
        this.Y = vf6Var;
    }

    @Override // defpackage.bl4
    public final void b(Object obj) {
        byte b = this.X;
        vf6 vf6Var = this.Y;
        switch (b) {
            case 0:
                ((ze) obj).d(vf6Var);
                break;
            case 1:
                ((lh6) obj).A(vf6Var);
                break;
            case 2:
                ((lh6) obj).d(vf6Var);
                break;
            case 3:
                ((lh6) obj).A(vf6Var);
                break;
            default:
                ((lh6) obj).d(vf6Var);
                break;
        }
    }

    public /* synthetic */ eu1(vf6 vf6Var, byte b) {
        this.X = b;
        this.Y = vf6Var;
    }
}

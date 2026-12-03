package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hf5 implements pf5 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ pf5 Y;

    public /* synthetic */ hf5(pf5 pf5Var, byte b) {
        this.X = b;
        this.Y = pf5Var;
    }

    @Override // defpackage.pf5
    public final Object i(tc5 tc5Var, md5 md5Var, int i) {
        byte b = this.X;
        pf5 pf5Var = this.Y;
        switch (b) {
            case 0:
                return rf5.J0(tc5Var, md5Var, i, pf5Var, new rv1(md5Var, i, (byte) 5));
            default:
                return rf5.J0(tc5Var, md5Var, i, pf5Var, new vk2(tc5Var, md5Var, i, (byte) 6));
        }
    }
}

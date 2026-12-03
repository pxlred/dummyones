package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mv0 implements zq9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g43 b;

    public /* synthetic */ mv0(g43 g43Var, byte b) {
        this.a = b;
        this.b = g43Var;
    }

    @Override // defpackage.zq9
    public final void run() {
        byte b = this.a;
        g43 g43Var = this.b;
        switch (b) {
            case 0:
                g43Var.flush();
                break;
            default:
                g43Var.b();
                break;
        }
    }
}

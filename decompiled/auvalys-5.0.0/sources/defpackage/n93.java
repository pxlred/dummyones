package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n93 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ o93 Y;

    public /* synthetic */ n93(o93 o93Var, byte b) {
        this.X = b;
        this.Y = o93Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        o93 o93Var = this.Y;
        switch (b) {
            case 0:
                qh9 qh9Var = o93Var.z0;
                if (qh9Var == null) {
                    throw um2.c("Font resolution state is not set.");
                }
                qh9Var.getValue();
                return dj9Var;
            default:
                qh9 qh9Var2 = o93Var.z0;
                if (qh9Var2 == null) {
                    throw um2.c("Font resolution state is not set.");
                }
                qh9Var2.getValue();
                return dj9Var;
        }
    }
}

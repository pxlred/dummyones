package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kl9 implements a07 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ll9 Y;

    public /* synthetic */ kl9(ll9 ll9Var, byte b) {
        this.X = b;
        this.Y = ll9Var;
    }

    @Override // defpackage.a07
    public final Object get() {
        byte b = this.X;
        ll9 ll9Var = this.Y;
        switch (b) {
            case 0:
                return (qo0) ll9Var.a.b(((y53) ll9Var.d.getValue()).a);
            default:
                return ((y53) ll9Var.d.getValue()).b;
        }
    }
}

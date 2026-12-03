package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o04 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ fw6 Y;

    public /* synthetic */ o04(fw6 fw6Var, byte b) {
        this.X = b;
        this.Y = fw6Var;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        fw6 fw6Var = this.Y;
        switch (b) {
            case 0:
                fw6Var.setValue(new g76(Boolean.TRUE, (fk6) obj));
                break;
            case 1:
                fw6Var.setValue(new g76(Boolean.TRUE, (fk6) obj));
                break;
            case 2:
                fw6Var.setValue(obj);
                break;
            default:
                fw6Var.setValue(obj);
                break;
        }
        return dj9Var;
    }
}

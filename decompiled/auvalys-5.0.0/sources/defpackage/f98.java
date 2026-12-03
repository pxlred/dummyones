package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class f98 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ h13 Z;

    public /* synthetic */ f98(h13 h13Var, h13 h13Var2, byte b) {
        this.X = b;
        this.Y = h13Var;
        this.Z = h13Var2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        h13 h13Var = this.Z;
        h13 h13Var2 = this.Y;
        switch (b) {
            case 0:
                h13Var2.b(obj);
                h13Var.b(obj);
                break;
            default:
                h13Var2.b(obj);
                h13Var.b(obj);
                break;
        }
        return dj9Var;
    }
}

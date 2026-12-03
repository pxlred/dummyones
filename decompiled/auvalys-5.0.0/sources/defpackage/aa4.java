package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class aa4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ v63 Y;
    public final /* synthetic */ ca4 Z;

    public /* synthetic */ aa4(v63 v63Var, ca4 ca4Var, byte b) {
        this.X = b;
        this.Y = v63Var;
        this.Z = ca4Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ca4 ca4Var = this.Z;
        v63 v63Var = this.Y;
        um umVar = (um) obj;
        switch (b) {
            case 0:
                v63Var.f(((Number) umVar.e()).floatValue());
                ca4Var.c.a();
                break;
            default:
                v63Var.f(((Number) umVar.e()).floatValue());
                ca4Var.c.a();
                break;
        }
        return dj9Var;
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ci6 implements f13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ oh6 Z;
    public final /* synthetic */ g9 h0;

    public /* synthetic */ ci6(f13 f13Var, oh6 oh6Var, g9 g9Var) {
        this.Y = f13Var;
        this.Z = oh6Var;
        this.h0 = g9Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        g9 g9Var = this.h0;
        oh6 oh6Var = this.Z;
        f13 f13Var = this.Y;
        switch (b) {
            case 0:
                f13Var.a();
                if (oh6Var != null) {
                    try {
                        oh6Var.d.b(g9Var);
                        break;
                    } catch (Throwable unused) {
                        break;
                    }
                }
                break;
            default:
                f13Var.a();
                try {
                    oh6Var.d.b(g9Var);
                    break;
                } catch (Throwable unused2) {
                    break;
                }
        }
        return dj9Var;
        return dj9Var;
    }

    public /* synthetic */ ci6(f13 f13Var, oh6 oh6Var, la1 la1Var, g9 g9Var) {
        this.Y = f13Var;
        this.Z = oh6Var;
        this.h0 = g9Var;
    }
}

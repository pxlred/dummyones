package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class b37 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ s47 Y;
    public final /* synthetic */ ej6 Z;
    public final /* synthetic */ byte h0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ b37(s47 s47Var, ej6 ej6Var, int i, byte b) {
        this.X = b;
        this.Y = s47Var;
        this.Z = ej6Var;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = this.h0;
        ej6 ej6Var = this.Z;
        s47 s47Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                o47.m(s47Var, ej6Var, lf1Var, o42.t0(b2 | 1));
                break;
            default:
                o47.b(s47Var, ej6Var, lf1Var, o42.t0(b2 | 1));
                break;
        }
        return dj9Var;
    }
}

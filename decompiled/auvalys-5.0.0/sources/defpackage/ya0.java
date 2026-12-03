package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ya0 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ g79 Y;

    public /* synthetic */ ya0(g79 g79Var, byte b) {
        this.X = b;
        this.Y = g79Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        b79 b79Var;
        byte b = this.X;
        byte b2 = 2;
        g79 g79Var = this.Y;
        switch (b) {
            case 0:
                return Boolean.valueOf(g79Var != null ? ((Boolean) new ya0(g79Var, b2).a()).booleanValue() : false);
            case 1:
                return Boolean.valueOf(g79Var != null ? ((Boolean) new ya0(g79Var, b2).a()).booleanValue() : false);
            default:
                cp cpVar = g79Var.b;
                c79 c79Var = (c79) g79Var.a.getValue();
                return Boolean.valueOf(tt3.o0(cpVar, (c79Var == null || (b79Var = c79Var.a) == null) ? null : b79Var.a));
        }
    }
}

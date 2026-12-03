package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xa0 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ g79 Y;
    public final /* synthetic */ h13 Z;

    public /* synthetic */ xa0(g79 g79Var, h13 h13Var, byte b) {
        this.X = b;
        this.Y = g79Var;
        this.Z = h13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        h13 h13Var = this.Z;
        g79 g79Var = this.Y;
        switch (b) {
            case 0:
                c79 c79Var = (c79) obj;
                if (g79Var != null) {
                    g79Var.a.setValue(c79Var);
                }
                if (h13Var != null) {
                    h13Var.b(c79Var);
                }
                return dj9.a;
            default:
                g79Var.c.add(h13Var);
                return new e0(g79Var, h13Var, (byte) 19);
        }
    }
}

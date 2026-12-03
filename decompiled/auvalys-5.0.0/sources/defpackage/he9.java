package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class he9 {
    public final bh9 a;
    public final e86 b = n62.N(null);
    public final /* synthetic */ oe9 c;

    public he9(oe9 oe9Var, bh9 bh9Var, String str) {
        this.c = oe9Var;
        this.a = bh9Var;
    }

    public final ge9 a(h13 h13Var, Object obj, wo woVar, h13 h13Var2) {
        e86 e86Var = this.b;
        ge9 ge9Var = (ge9) e86Var.getValue();
        oe9 oe9Var = this.c;
        if (ge9Var == null) {
            Object objB = h13Var2.b(oe9Var.c());
            Object objB2 = h13Var2.b(oe9Var.c());
            bh9 bh9Var = this.a;
            wo woVar2 = (wo) bh9Var.a.b(objB2);
            woVar2.d();
            le9 le9Var = new le9(oe9Var, objB, woVar2, bh9Var);
            ge9Var = new ge9(this, le9Var, h13Var, h13Var2);
            e86Var.setValue(ge9Var);
            oe9Var.j.add(le9Var);
        }
        ge9Var.Z = h13Var2;
        ge9Var.Y = h13Var;
        ge9Var.a(oe9Var.f(), obj, woVar);
        return ge9Var;
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rx1 implements wq7 {
    public final h13 a;
    public final qx1 b = new qx1(this);
    public final kr5 c = new kr5();
    public final e86 d;
    public final e86 e;
    public final e86 f;

    public rx1(h13 h13Var) {
        this.a = h13Var;
        Boolean bool = Boolean.FALSE;
        this.d = n62.N(bool);
        this.e = n62.N(bool);
        this.f = n62.N(bool);
    }

    @Override // defpackage.wq7
    public final boolean a() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // defpackage.wq7
    public final Object c(fr5 fr5Var, v13 v13Var, ek1 ek1Var) {
        Object objG = r55.G(new m0((Object) this, (Object) fr5Var, (Object) v13Var, (ek1) null, (byte) 23), ek1Var);
        return objG == jm1.X ? objG : dj9.a;
    }

    @Override // defpackage.wq7
    public final float e(float f) {
        return ((Number) this.a.b(Float.valueOf(f))).floatValue();
    }
}

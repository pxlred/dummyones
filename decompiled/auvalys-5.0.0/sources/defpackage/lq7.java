package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lq7 implements wq7 {
    public static final ya4 k = new ya4(new uo7(23), new vo7(20));
    public final b86 a;
    public float g;
    public final b86 b = new b86(0);
    public final b86 c = new b86(0);
    public final e86 d = n62.N(Boolean.FALSE);
    public final aq5 e = new aq5();
    public final b86 f = new b86(Integer.MAX_VALUE);
    public final rx1 h = new rx1(new xn6(this, 28));
    public final j12 i = o98.b(new gp1(this, (byte) 1));
    public final j12 j = o98.b(new gp1(this, (byte) 2));

    public lq7(int i) {
        this.a = new b86(i);
    }

    @Override // defpackage.wq7
    public final boolean a() {
        return this.h.a();
    }

    @Override // defpackage.wq7
    public final boolean b() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    @Override // defpackage.wq7
    public final Object c(fr5 fr5Var, v13 v13Var, ek1 ek1Var) {
        Object objC = this.h.c(fr5Var, v13Var, ek1Var);
        return objC == jm1.X ? objC : dj9.a;
    }

    @Override // defpackage.wq7
    public final boolean d() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    @Override // defpackage.wq7
    public final float e(float f) {
        return this.h.e(f);
    }
}

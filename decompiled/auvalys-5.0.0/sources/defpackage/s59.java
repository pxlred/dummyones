package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s59 implements wq7 {
    public final /* synthetic */ wq7 a;
    public final j12 b;
    public final j12 c;

    public s59(wq7 wq7Var, final t59 t59Var) {
        this.a = wq7Var;
        final byte b = 0;
        this.b = o98.b(new f13() { // from class: r59
            @Override // defpackage.f13
            public final Object a() {
                byte b2 = b;
                t59 t59Var2 = t59Var;
                switch (b2) {
                    case 0:
                        return Boolean.valueOf(t59Var2.a.h() < t59Var2.b.h());
                    default:
                        return Boolean.valueOf(t59Var2.a.h() > 0.0f);
                }
            }
        });
        final byte b2 = 1;
        this.c = o98.b(new f13() { // from class: r59
            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b2;
                t59 t59Var2 = t59Var;
                switch (b22) {
                    case 0:
                        return Boolean.valueOf(t59Var2.a.h() < t59Var2.b.h());
                    default:
                        return Boolean.valueOf(t59Var2.a.h() > 0.0f);
                }
            }
        });
    }

    @Override // defpackage.wq7
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.wq7
    public final boolean b() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // defpackage.wq7
    public final Object c(fr5 fr5Var, v13 v13Var, ek1 ek1Var) {
        return this.a.c(fr5Var, v13Var, ek1Var);
    }

    @Override // defpackage.wq7
    public final boolean d() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // defpackage.wq7
    public final float e(float f) {
        return this.a.e(f);
    }
}

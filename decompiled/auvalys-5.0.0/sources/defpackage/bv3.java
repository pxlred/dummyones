package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bv3 extends vt8 implements v13 {
    public boolean i0;
    public final /* synthetic */ int j0;
    public final /* synthetic */ um k0;
    public final /* synthetic */ boolean l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv3(int i, um umVar, ek1 ek1Var, boolean z) {
        super(2, ek1Var);
        this.j0 = i;
        this.k0 = umVar;
        this.l0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((bv3) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new bv3(this.j0, this.k0, ek1Var, this.l0);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        boolean z = this.i0;
        if (!z) {
            x32.R(obj);
            int i = this.j0;
            if (i >= 0) {
                Float f = new Float(i);
                e86 e86Var = po6.a;
                li8 li8VarF0 = rw.f0(this.l0 ? 0.7f : 0.82f, 520.0f, null, 4);
                this.i0 = true;
                Object objB = um.b(this.k0, f, li8VarF0, null, null, this, 12);
                jm1 jm1Var = jm1.X;
                if (objB == jm1Var) {
                    return jm1Var;
                }
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uu3 extends vt8 implements v13 {
    public boolean i0;
    public final /* synthetic */ int j0;
    public final /* synthetic */ lq7 k0;
    public final /* synthetic */ float l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu3(int i, lq7 lq7Var, float f, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = i;
        this.k0 = lq7Var;
        this.l0 = f;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((uu3) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new uu3(this.j0, this.k0, this.l0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        boolean z = this.i0;
        if (!z) {
            x32.R(obj);
            if (this.j0 > 2) {
                int i = (int) ((r0 - 2) * this.l0);
                this.i0 = true;
                Object objU = n62.U(this.k0, i - r0.a.h(), this);
                jm1 jm1Var = jm1.X;
                if (objU == jm1Var) {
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

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gy8 extends sg7 implements v13 {
    public boolean Z;
    public /* synthetic */ Object h0;
    public final /* synthetic */ im1 i0;
    public final /* synthetic */ ev6 j0;
    public final /* synthetic */ h13 k0;
    public final /* synthetic */ h13 l0;
    public final /* synthetic */ x13 m0;
    public final /* synthetic */ h13 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy8(im1 im1Var, ev6 ev6Var, h13 h13Var, h13 h13Var2, x13 x13Var, h13 h13Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = im1Var;
        this.j0 = ev6Var;
        this.k0 = h13Var;
        this.l0 = h13Var2;
        this.m0 = x13Var;
        this.n0 = h13Var3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((gy8) o((ek1) obj2, (bu8) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        gy8 gy8Var = new gy8(this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, ek1Var);
        gy8Var.h0 = obj;
        return gy8Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        boolean z = this.Z;
        if (!z) {
            x32.R(obj);
            bu8 bu8Var = (bu8) this.h0;
            this.Z = true;
            Object objH = ly8.h(bu8Var, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this);
            jm1 jm1Var = jm1.X;
            if (objH == jm1Var) {
                return jm1Var;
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

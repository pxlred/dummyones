package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n97 extends vt8 implements v13 {
    public byte i0;
    public final /* synthetic */ boolean j0;
    public final /* synthetic */ short k0;
    public final /* synthetic */ um l0;
    public final /* synthetic */ float m0;
    public final /* synthetic */ float n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n97(boolean z, int i, um umVar, float f, float f2, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = z;
        this.k0 = i;
        this.l0 = umVar;
        this.m0 = f;
        this.n0 = f2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((n97) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new n97(this.j0, this.k0, this.l0, this.m0, this.n0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            if (this.j0) {
                long j = this.k0;
                this.i0 = (byte) 1;
                if (s38.z0(j, this) != jm1Var) {
                }
            }
        }
        if (b != 1) {
            if (b == 2) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        Float f = new Float(1.0f);
        li8 li8VarF0 = rw.f0(this.m0, this.n0, null, 4);
        this.i0 = (byte) 2;
        return um.b(this.l0, f, li8VarF0, null, null, this, 12) == jm1Var ? jm1Var : dj9Var;
    }
}

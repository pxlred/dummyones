package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lt5 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ um k0;
    public final /* synthetic */ boolean l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lt5(byte b, um umVar, ek1 ek1Var, boolean z) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = umVar;
        this.l0 = z;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        boolean z = this.l0;
        um umVar = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new lt5((byte) 0, umVar, ek1Var, z).q(dj9Var);
            case 1:
                return new lt5((byte) 1, umVar, ek1Var, z).q(dj9Var);
            default:
                return new lt5((byte) 2, umVar, ek1Var, z).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        boolean z = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    Float f = new Float(z ? 1.0f : 0.0f);
                    li8 li8VarF0 = rw.f0(1.0f, 1000.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f, li8VarF0, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 1:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    Float f2 = new Float(z ? 1.3928572f : 1.0f);
                    li8 li8VarF02 = rw.f0(0.7f, 520.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f2, li8VarF02, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    Float f3 = new Float(z ? 1.3928572f : 1.0f);
                    li8 li8VarF03 = rw.f0(0.78f, 520.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f3, li8VarF03, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
        }
        return jm1Var;
    }
}

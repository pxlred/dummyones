package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dy3 extends vt8 implements v13 {
    public byte i0;
    public final /* synthetic */ aj0 j0;
    public final /* synthetic */ float k0;
    public final /* synthetic */ ew3 l0;
    public final /* synthetic */ float m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy3(aj0 aj0Var, float f, ew3 ew3Var, float f2, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = aj0Var;
        this.k0 = f;
        this.l0 = ew3Var;
        this.m0 = f2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((dy3) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new dy3(this.j0, this.k0, this.l0, this.m0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        if (r4.q1(r8, r0, r7) != r5) goto L23;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        byte b = this.i0;
        aj0 aj0Var = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            du6 du6Var = vw3.O;
            Float f = new Float(this.k0);
            this.i0 = (byte) 1;
            if (aj0Var.q1(du6Var, f, this) != jm1Var) {
            }
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
        } else {
            if (b != 2) {
                if (b == 3) {
                    x32.R(obj);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            du6 du6Var2 = vw3.P;
            Float f2 = new Float(0.0f);
            this.i0 = (byte) 3;
        }
        if (!this.l0.b()) {
            du6 du6Var3 = vw3.Q;
            Float f3 = new Float(this.m0);
            this.i0 = (byte) 2;
            if (aj0Var.q1(du6Var3, f3, this) != jm1Var) {
            }
            return jm1Var;
        }
        du6 du6Var22 = vw3.P;
        Float f22 = new Float(0.0f);
        this.i0 = (byte) 3;
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nw3 extends vt8 implements v13 {
    public aj0 i0;
    public byte j0;
    public final /* synthetic */ xc7 k0;
    public final /* synthetic */ float l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw3(xc7 xc7Var, float f, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = xc7Var;
        this.l0 = f;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((nw3) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new nw3(this.k0, this.l0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        if (r0.q1(r10, r2, r9) == r7) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0095, code lost:
    
        if (r0.q1(r10, r3, r9) == r7) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        aj0 aj0Var;
        byte b = this.j0;
        float f = this.l0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            bq bqVar = sw3.b;
            if (bqVar == null) {
                tt3.N0("graph");
                throw null;
            }
            aj0Var = bqVar.e;
            boolean z = sw3.F;
            xc7 xc7Var = this.k0;
            if (z) {
                du6 du6Var = vw3.R;
                Float f2 = new Float(xc7Var.X);
                this.i0 = aj0Var;
                this.j0 = (byte) 1;
                if (aj0Var.q1(du6Var, f2, this) != jm1Var) {
                    if (!sw3.g.b()) {
                    }
                    sw3.t0 = null;
                    sw3.u0 = null;
                    return dj9.a;
                }
            } else {
                du6 du6Var2 = vw3.O;
                Float f3 = new Float(xc7Var.X);
                this.i0 = aj0Var;
                this.j0 = (byte) 3;
                if (aj0Var.q1(du6Var2, f3, this) != jm1Var) {
                    if (!sw3.g.b()) {
                    }
                    sw3.t0 = null;
                    sw3.u0 = null;
                    return dj9.a;
                }
            }
            return jm1Var;
        }
        if (b == 1) {
            aj0Var = this.i0;
            x32.R(obj);
            if (!sw3.g.b()) {
                du6 du6Var3 = vw3.S;
                Float f4 = new Float(f);
                this.i0 = null;
                this.j0 = (byte) 2;
            }
            sw3.t0 = null;
            sw3.u0 = null;
            return dj9.a;
        }
        if (b != 2) {
            if (b == 3) {
                aj0Var = this.i0;
                x32.R(obj);
                if (!sw3.g.b()) {
                    du6 du6Var4 = vw3.Q;
                    Float f5 = new Float(f);
                    this.i0 = null;
                    this.j0 = (byte) 4;
                }
                sw3.t0 = null;
                sw3.u0 = null;
                return dj9.a;
            }
            if (b != 4) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }
        x32.R(obj);
        sw3.t0 = null;
        sw3.u0 = null;
        return dj9.a;
    }
}

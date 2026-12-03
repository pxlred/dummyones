package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vu3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ um l0;
    public final /* synthetic */ um m0;
    public final /* synthetic */ zq5 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vu3(um umVar, um umVar2, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = umVar;
        this.m0 = umVar2;
        this.n0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((vu3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                vu3 vu3Var = new vu3(this.l0, this.m0, this.n0, ek1Var, (byte) 0);
                vu3Var.k0 = obj;
                return vu3Var;
            case 1:
                vu3 vu3Var2 = new vu3(this.l0, this.m0, this.n0, ek1Var, (byte) 1);
                vu3Var2.k0 = obj;
                return vu3Var2;
            default:
                vu3 vu3Var3 = new vu3(this.l0, this.m0, this.n0, ek1Var, (byte) 2);
                vu3Var3.k0 = obj;
                return vu3Var3;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        byte b2 = 6;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.n0;
        um umVar = this.m0;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                im1 im1Var = (im1) this.k0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    rr5.Y(im1Var, null, null, new o60(umVar, ek1Var, b2), 3);
                    Float f = new Float(0.0f);
                    zg9 zg9VarH0 = rw.h0(240, 0, ec2.b, 2);
                    this.k0 = null;
                    this.j0 = true;
                    if (um.b(this.l0, f, zg9VarH0, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                ((f13) zq5Var.getValue()).a();
                break;
            case 1:
                im1 im1Var2 = (im1) this.k0;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    rr5.Y(im1Var2, null, null, new o60(umVar, ek1Var, (byte) 9), 3);
                    Float f2 = new Float(0.0f);
                    zg9 zg9VarH02 = rw.h0(150, 0, null, 6);
                    this.k0 = null;
                    this.j0 = true;
                    if (um.b(this.l0, f2, zg9VarH02, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                rb2 rb2Var = qv3.a;
                ((f13) zq5Var.getValue()).a();
                break;
            default:
                im1 im1Var3 = (im1) this.k0;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    rr5.Y(im1Var3, null, null, new o60(umVar, ek1Var, (byte) 27), 3);
                    Float f3 = new Float(0.0f);
                    zg9 zg9VarH03 = rw.h0(250, 0, ec2.b, 2);
                    this.k0 = null;
                    this.j0 = true;
                    if (um.b(this.l0, f3, zg9VarH03, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                ((f13) zq5Var.getValue()).a();
                break;
        }
        return dj9Var;
    }
}

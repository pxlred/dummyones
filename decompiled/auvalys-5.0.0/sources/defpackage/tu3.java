package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tu3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ um l0;
    public final /* synthetic */ boolean m0;
    public final /* synthetic */ um n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu3(um umVar, boolean z, um umVar2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = umVar;
        this.m0 = z;
        this.n0 = umVar2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((tu3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                tu3 tu3Var = new tu3(this.l0, this.m0, this.n0, ek1Var, (byte) 0);
                tu3Var.k0 = obj;
                return tu3Var;
            case 1:
                tu3 tu3Var2 = new tu3(this.l0, this.m0, this.n0, ek1Var, (byte) 1);
                tu3Var2.k0 = obj;
                return tu3Var2;
            case 2:
                tu3 tu3Var3 = new tu3(this.l0, this.m0, this.n0, ek1Var, (byte) 2);
                tu3Var3.k0 = obj;
                return tu3Var3;
            case 3:
                tu3 tu3Var4 = new tu3(this.l0, this.m0, this.n0, ek1Var, (byte) 3);
                tu3Var4.k0 = obj;
                return tu3Var4;
            default:
                tu3 tu3Var5 = new tu3(this.l0, this.m0, this.n0, ek1Var, (byte) 4);
                tu3Var5.k0 = obj;
                return tu3Var5;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        boolean z = this.m0;
        um umVar = this.n0;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                im1 im1Var = (im1) this.k0;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    rr5.Y(im1Var, null, null, new o60(umVar, ek1Var, (byte) 5), 3);
                    Float f = new Float(1.0f);
                    e86 e86Var = po6.a;
                    li8 li8VarF0 = rw.f0(z ? 0.84f : 0.96f, 380.0f, null, 4);
                    this.k0 = null;
                    this.j0 = true;
                    if (um.b(this.l0, f, li8VarF0, null, null, this, 12) == jm1Var) {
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
                im1 im1Var2 = (im1) this.k0;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    rr5.Y(im1Var2, null, null, new o60(umVar, ek1Var, (byte) 7), 3);
                    Float f2 = new Float(1.0f);
                    e86 e86Var2 = po6.a;
                    li8 li8VarF02 = rw.f0(z ? 0.74f : 0.9f, 620.0f, null, 4);
                    this.k0 = null;
                    this.j0 = true;
                    if (um.b(this.l0, f2, li8VarF02, null, null, this, 12) == jm1Var) {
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
            case 2:
                im1 im1Var3 = (im1) this.k0;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    rr5.Y(im1Var3, null, null, new o60(umVar, ek1Var, (byte) 8), 3);
                    Float f3 = new Float(1.0f);
                    e86 e86Var3 = po6.a;
                    li8 li8VarF03 = rw.f0(z ? 0.7f : 0.82f, 520.0f, null, 4);
                    this.k0 = null;
                    this.j0 = true;
                    if (um.b(this.l0, f3, li8VarF03, null, null, this, 12) == jm1Var) {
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
            case 3:
                im1 im1Var4 = (im1) this.k0;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    rr5.Y(im1Var4, null, null, new o60(umVar, ek1Var, (byte) 13), 3);
                    Float f4 = new Float(1.0f);
                    e86 e86Var4 = po6.a;
                    li8 li8VarF04 = rw.f0(z ? 0.74f : 0.9f, 620.0f, null, 4);
                    this.k0 = null;
                    this.j0 = true;
                    if (um.b(this.l0, f4, li8VarF04, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                im1 im1Var5 = (im1) this.k0;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    rr5.Y(im1Var5, null, null, new o60(umVar, ek1Var, (byte) 26), 3);
                    Float f5 = new Float(1.0f);
                    e86 e86Var5 = po6.a;
                    li8 li8VarF05 = rw.f0(z ? 0.84f : 0.96f, 380.0f, null, 4);
                    this.k0 = null;
                    this.j0 = true;
                    if (um.b(this.l0, f5, li8VarF05, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z6) {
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

package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vd4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public float k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vd4(Object obj, float f, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = f;
        this.m0 = obj2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((vd4) o((ek1) obj2, Float.valueOf(((Number) obj).floatValue()))).q(dj9Var);
            case 1:
                return ((vd4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((vd4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((vd4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((vd4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((vd4) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        switch (b) {
            case 0:
                vd4 vd4Var = new vd4((wb4) this.l0, (pj8) obj2, ek1Var);
                vd4Var.k0 = ((Number) obj).floatValue();
                return vd4Var;
            case 1:
                return new vd4(this.l0, obj2, this.k0, ek1Var, (byte) 1);
            case 2:
                return new vd4(this.l0, obj2, this.k0, ek1Var, (byte) 2);
            case 3:
                return new vd4(this.l0, this.k0, obj2, ek1Var, (byte) 3);
            case 4:
                return new vd4(this.l0, this.k0, obj2, ek1Var, (byte) 4);
            default:
                vd4 vd4Var2 = new vd4((ne9) obj2, ek1Var);
                vd4Var2.l0 = obj;
                return vd4Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        float fL;
        im1 im1Var;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.m0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                pj8 pj8Var = (pj8) obj2;
                float f = this.k0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    wb4 wb4Var = (wb4) this.l0;
                    int iB = v62.B(k75.m0((((Number) pj8Var.getValue()).intValue() - 1) * f), 0, ((Number) pj8Var.getValue()).intValue() - 1);
                    this.k0 = f;
                    this.j0 = true;
                    ya4 ya4Var = wb4.y;
                    if (wb4Var.f(iB, this) == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 1:
                u45 u45Var = (u45) obj2;
                v05 v05Var = (v05) this.l0;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    ro roVarE = oz.e(v05Var.o.e(u45Var.d), -this.k0, 28);
                    jt1 jt1Var = new jt1(new ut());
                    n05 n05Var = new n05(v05Var, u45Var);
                    this.j0 = true;
                    if (ut8.e(roVarE, jt1Var, false, n05Var, this) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                v05Var.X.i(System.nanoTime());
                break;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    w97 w97Var = w97.a;
                    Context context = (Context) this.l0;
                    float f2 = this.k0;
                    this.j0 = true;
                    Object objG = r55.G(new t97((ta7) obj2, f2, context, null), this);
                    if (objG == jm1Var) {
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
            case 3:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    this.j0 = true;
                    if (um.b(((rk) this.l0).y0, new Float(this.k0), (qo) obj2, null, null, this, 12) == jm1Var) {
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
            case 4:
                a86 a86Var = (a86) obj2;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    um umVar = (um) this.l0;
                    Float f3 = new Float(v62.A(((Number) umVar.e()).floatValue() + this.k0, -a86Var.h(), a86Var.h()));
                    this.j0 = true;
                    if (umVar.g(this, f3) == jm1Var) {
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
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    im1 im1Var2 = (im1) this.l0;
                    fL = ut8.l(im1Var2.H());
                    im1Var = im1Var2;
                } else if (!z6) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    fL = this.k0;
                    im1Var = (im1) this.l0;
                    x32.R(obj);
                }
                while (r55.X(im1Var)) {
                    o82 o82Var = new o82(obj2, fL, (byte) 4);
                    this.l0 = im1Var;
                    this.k0 = fL;
                    this.j0 = true;
                    zl1 zl1Var = this.Y;
                    zl1Var.getClass();
                    if (a52.H(zl1Var).o0(this, o82Var) == jm1Var) {
                        break;
                    }
                }
                break;
        }
        return jm1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd4(ne9 ne9Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 5;
        this.m0 = ne9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd4(wb4 wb4Var, pj8 pj8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.l0 = wb4Var;
        this.m0 = pj8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vd4(Object obj, Object obj2, float f, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
        this.k0 = f;
    }
}

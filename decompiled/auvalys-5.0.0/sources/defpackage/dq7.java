package defpackage;

import android.app.Application;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dq7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public boolean j0;
    public final /* synthetic */ float k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq7(a28 a28Var, ct9 ct9Var, Application application, float f, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = a28Var;
        this.m0 = ct9Var;
        this.n0 = application;
        this.k0 = f;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((dq7) o((ek1) obj2, (kq7) obj)).q(dj9Var);
            case 1:
                return ((dq7) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((dq7) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        float f = this.k0;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        switch (b) {
            case 0:
                dq7 dq7Var = new dq7(f, (qo) obj3, (xc7) obj2, ek1Var);
                dq7Var.l0 = obj;
                return dq7Var;
            case 1:
                return new dq7((a28) this.l0, (ct9) obj3, (Application) obj2, this.k0, ek1Var);
            default:
                dq7 dq7Var2 = new dq7((aq5) obj3, (um) obj2, f, ek1Var);
                dq7Var2.l0 = obj;
                return dq7Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        byte b = this.i0;
        float f = this.k0;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    kl6 kl6Var = new kl6(obj2, this.l0, (byte) 18);
                    this.j0 = true;
                    return ut8.d(0.0f, this.k0, (qo) obj3, kl6Var, this, 4) == jm1Var ? jm1Var : dj9Var;
                }
                if (z) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                a28 a28Var = (a28) this.l0;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    v97 v97Var = new v97((ct9) obj3, (Application) obj2, f, null);
                    this.j0 = true;
                    obj = rr5.x0(px1Var, v97Var, this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                File file = (File) obj;
                if (file != null) {
                    a28Var.u.setValue(file);
                    a28Var.v.setValue(Boolean.TRUE);
                    a28Var.k(iq8.Z);
                    return dj9Var;
                }
                a28Var.k(iq8.X);
                b86 b86Var = a28Var.x;
                int iH = b86Var.h();
                b86Var.i(iH + 1);
                tt3.q0(iH);
                return dj9Var;
            default:
                im1 im1Var = (im1) this.l0;
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                f28 f28Var = ((aq5) obj3).a;
                hf8 hf8Var = new hf8(im1Var, (um) obj2, f);
                this.l0 = null;
                this.j0 = true;
                f28Var.a(hf8Var, this);
                return jm1Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq7(aq5 aq5Var, um umVar, float f, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = aq5Var;
        this.n0 = umVar;
        this.k0 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq7(float f, qo qoVar, xc7 xc7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = f;
        this.m0 = qoVar;
        this.n0 = xc7Var;
    }
}

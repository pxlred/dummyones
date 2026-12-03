package defpackage;

import ai.onnxruntime.R;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xn1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ bq k0;
    public final /* synthetic */ zq5 l0;
    public final /* synthetic */ zq5 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xn1(bq bqVar, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = bqVar;
        this.l0 = zq5Var;
        this.m0 = zq5Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((xn1) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new xn1(this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            case 1:
                return new xn1(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
            default:
                return new xn1(this.k0, this.l0, this.m0, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object objP;
        Object objB0;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        bq bqVar = this.k0;
        zq5 zq5Var = this.m0;
        zq5 zq5Var2 = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                try {
                    if (!z) {
                        x32.R(obj);
                        hb8 hb8Var = (hb8) zq5Var2.getValue();
                        if (hb8Var == null || !hb8Var.a()) {
                            return dj9Var;
                        }
                        t tVar = t.X0;
                        this.j0 = true;
                        objP = tVar.p(bqVar, null, 50, this);
                        if (objP == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objP = obj;
                    }
                    xo1 xo1Var = (xo1) objP;
                    e86 e86Var = bo1.a;
                    bo1.a.setValue(xo1Var.a);
                    bo1.b.setValue(xo1Var.b);
                    zq5Var.setValue(null);
                    return dj9Var;
                } catch (va8 e) {
                    int[] iArr = on1.a;
                    gb8 gb8Var = e.X;
                    zq5Var.setValue(new Integer(iArr[gb8Var.ordinal()] == 1 ? R.string.crash_admin_forbidden : ua8.b(gb8Var)));
                    return dj9Var;
                }
            case 1:
                boolean z2 = this.j0;
                try {
                    if (!z2) {
                        x32.R(obj);
                        aj0 aj0Var = bqVar.f;
                        this.j0 = true;
                        objB0 = aj0Var.B0(null, this);
                        if (objB0 == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objB0 = obj;
                    }
                    gb3 gb3Var = (gb3) objB0;
                    zq5Var2.setValue(gb3Var.a);
                    zq5Var.setValue(gb3Var.b);
                    return dj9Var;
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception unused) {
                    zq5Var2.setValue(ge2.X);
                    return dj9Var;
                }
            default:
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                il6 il6Var = il6.a;
                String str = (String) zq5Var2.getValue();
                boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                this.j0 = true;
                Object objD = il6.d(this.k0, str, zBooleanValue, null, null, this, 56);
                return objD == jm1Var ? jm1Var : objD;
        }
    }
}

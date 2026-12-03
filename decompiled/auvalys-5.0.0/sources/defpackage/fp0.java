package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fp0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ gp0 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fp0(gp0 gp0Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = gp0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((fp0) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        gp0 gp0Var = this.k0;
        switch (b) {
            case 0:
                return new fp0(gp0Var, ek1Var, (byte) 0);
            default:
                return new fp0(gp0Var, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    sq0 sq0Var = this.k0.i0;
                    f30 f30Var = new f30(8);
                    synchronized (sq0Var.b) {
                        try {
                            if (!sq0Var.i) {
                                if (o32.P(3, "CXCP")) {
                                    Log.d("CXCP", "Camera is removed, forcing state to CLOSED.");
                                }
                                sq0Var.i = true;
                                dp0 dp0Var = dp0.X;
                                sq0Var.g = dp0Var;
                                sq0Var.h = f30Var;
                                sq0Var.c(dp0Var, f30Var);
                                sq0Var.e = null;
                                sq0Var.f = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    nm9 nm9Var = this.k0.X;
                    this.j0 = true;
                    if (nm9Var.d(this) == jm1Var) {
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
            default:
                gp0 gp0Var = this.k0;
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    nm9 nm9Var2 = gp0Var.X;
                    this.j0 = true;
                    if (nm9Var2.d(this) == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                r55.B(gp0Var.h0.a, null);
                return dj9.a;
        }
    }
}

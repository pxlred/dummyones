package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yl9 extends vt8 implements h13 {
    public int i0;
    public boolean j0;
    public final /* synthetic */ am9 k0;
    public final /* synthetic */ int l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl9(am9 am9Var, int i, ek1 ek1Var) {
        super(1, ek1Var);
        this.k0 = am9Var;
        this.l0 = i;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        return new yl9(this.k0, this.l0, (ek1) obj).q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        int i;
        ed1 ed1VarA;
        boolean z = this.j0;
        try {
            if (!z) {
                x32.R(obj);
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "UseCaseCameraRequestControlImpl#setTorchOffAsync");
                }
                am9 am9Var = this.k0;
                int i2 = this.l0;
                qo0 qo0VarA = am9Var.c.a();
                this.i0 = i2;
                this.j0 = true;
                obj = qo0VarA.j(this);
                jm1 jm1Var = jm1.X;
                if (obj == jm1Var) {
                    return jm1Var;
                }
                i = i2;
            } else {
                if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.i0;
                x32.R(obj);
            }
            AutoCloseable autoCloseable = (AutoCloseable) obj;
            try {
                to0 to0Var = (to0) autoCloseable;
                wa waVar = new wa(i);
                if (to0Var.X.a()) {
                    k91.e("Cannot call setTorchOff on ", to0Var, " after close.");
                    ed1VarA = null;
                } else {
                    jk1 jk1Var = to0Var.Z;
                    jk1Var.getClass();
                    ed1VarA = jk1Var.a(waVar, null, null, new pr2(0), null, null, null);
                }
                r55.D(autoCloseable, null);
                return ed1VarA;
            } finally {
            }
        } catch (CancellationException e) {
            if (o32.P(3, "CXCP")) {
                Log.d("CXCP", "Cannot acquire the CameraGraph.Session", e);
            }
            return am9.l;
        }
    }
}

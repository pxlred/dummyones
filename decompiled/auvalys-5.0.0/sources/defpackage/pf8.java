package defpackage;

import android.os.Process;
import android.os.SystemClock;
import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pf8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pf8(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                return ((pf8) o(ek1Var, im1Var)).q(dj9Var);
            default:
                ((pf8) o(ek1Var, im1Var)).q(dj9Var);
                return jm1.X;
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new pf8(2, ek1Var, (byte) 0);
            default:
                return new pf8(2, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    tb8 tb8Var = new tb8((byte) 24);
                    this.j0 = true;
                    zl1 zl1Var = this.Y;
                    zl1Var.getClass();
                    if (a52.H(zl1Var).o0(this, tb8Var) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                Log.i("AuvalysPerf", "page shown " + (SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime()) + " ms after process start");
                return dj9.a;
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    y67 y67Var = kh2.k;
                    a7 a7Var = a7.s0;
                    this.j0 = true;
                    if (y67Var.X.a(a7Var, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ju1.j();
                return null;
        }
    }
}

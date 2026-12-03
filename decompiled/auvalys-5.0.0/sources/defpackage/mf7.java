package defpackage;

import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mf7 implements Runnable {
    public final /* synthetic */ byte X = 1;
    public Object Y;
    public Object Z;
    public Object h0;

    public mf7(dt0 dt0Var, lj7 lj7Var, wk6 wk6Var) {
        this.Y = dt0Var;
        this.Z = lj7Var;
        this.h0 = wk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        switch (this.X) {
            case 0:
                try {
                    objCall = ((mw2) this.Y).call();
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.h0).post(new n23((ic2) this.Z, objCall, (byte) 3));
                break;
            default:
                dt0 dt0Var = (dt0) this.Y;
                try {
                    y06.f0(dt0Var.i0.K(t.U0), new ji6(this.Z, (Object) dt0Var, this.h0, (ek1) null, (byte) 7));
                    break;
                } catch (Throwable th) {
                    dt0Var.D(th);
                }
        }
    }
}

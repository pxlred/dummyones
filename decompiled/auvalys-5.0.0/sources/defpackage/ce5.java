package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ce5 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ tc5 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce5(tc5 tc5Var, Looper looper) {
        super(looper);
        this.c = tc5Var;
        this.a = true;
        this.b = true;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3 = false;
        this.a = this.a && z;
        if (this.b && z2) {
            z3 = true;
        }
        this.b = z3;
        if (hasMessages(1)) {
            return;
        }
        sendEmptyMessage(1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        md5 md5Var;
        int iD;
        zh6 zh6Var;
        tc5 tc5Var = this.c;
        rf5 rf5Var = tc5Var.g;
        if (message.what != 1) {
            w65.g(message.what, "Invalid message what=");
            return;
        }
        zh6 zh6VarN = tc5Var.s.n(tc5Var.t.X0(), tc5Var.t.V0(), tc5Var.s.k);
        tc5Var.s = zh6VarN;
        boolean z = this.a;
        boolean z2 = this.b;
        zh6 zh6VarQ0 = rf5Var.Q0(zh6VarN);
        aj0 aj0Var = rf5Var.h;
        fm3 fm3VarU0 = aj0Var.u0();
        for (int i = 0; i < fm3VarU0.size(); i++) {
            md5 md5Var2 = (md5) fm3VarU0.get(i);
            try {
                ar5 ar5VarY0 = aj0Var.y0(md5Var2);
                if (ar5VarY0 != null) {
                    iD = ar5VarY0.d();
                } else if (!tc5Var.h(md5Var2)) {
                    break;
                } else {
                    iD = 0;
                }
                zh6 zh6VarX0 = aj0Var.x0(md5Var2);
                if (zh6VarX0 == null) {
                    aj0Var.w0(md5Var2);
                    jh6 jh6VarD = kg5.d(aj0Var.t0(md5Var2), tc5Var.t.q());
                    try {
                        ld5 ld5Var = md5Var2.d;
                        ld5Var.getClass();
                        if (zh6VarX0 == null) {
                            md5Var = md5Var2;
                            zh6Var = zh6VarQ0;
                        } else {
                            md5Var = md5Var2;
                            zh6Var = zh6VarX0;
                        }
                        try {
                            ld5Var.l(iD, zh6Var, jh6VarD, z, z2);
                        } catch (DeadObjectException unused) {
                            rf5Var.h.k1(md5Var);
                        } catch (RemoteException e) {
                            e = e;
                            r55.q0("MediaSessionImpl", "Exception in " + md5Var, e);
                        }
                    } catch (DeadObjectException unused2) {
                        md5Var = md5Var2;
                    } catch (RemoteException e2) {
                        e = e2;
                        md5Var = md5Var2;
                    }
                }
            } catch (DeadObjectException unused3) {
                md5Var = md5Var2;
            } catch (RemoteException e3) {
                e = e3;
                md5Var = md5Var2;
            }
        }
        this.a = true;
        this.b = true;
    }
}

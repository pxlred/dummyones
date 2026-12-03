package defpackage;

import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Messenger;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m23 implements Runnable {
    public final /* synthetic */ byte X;
    public Object Y;
    public final Object Z;

    public /* synthetic */ m23(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws p32 {
        Throwable thN;
        int i = 0;
        switch (this.X) {
            case 0:
                j23 j23Var = (j23) this.Z;
                Future future = (Future) this.Y;
                if ((future instanceof p1) && (thN = ((p1) future).n()) != null) {
                    j23Var.i(thN);
                    return;
                }
                try {
                    j23Var.e(w22.u(future));
                    return;
                } catch (ExecutionException e) {
                    j23Var.i(e.getCause());
                    return;
                } catch (Throwable th) {
                    j23Var.i(th);
                    return;
                }
            case 1:
                return;
            case 2:
                ((za1) this.Y).a.b0((ef7) this.Z);
                return;
            case 3:
                ((za1) this.Y).a.s((km0) this.Z);
                return;
            case 4:
                break;
            case 5:
                IBinder binder = ((Messenger) ((cj4) this.Y).X).getBinder();
                q85 q85Var = (q85) ((oc5) ((cj4) this.Z).X).i0.remove(binder);
                if (q85Var != null) {
                    binder.unlinkToDeath(q85Var, 0);
                    return;
                }
                return;
            case 6:
                ((dt0) this.Z).E((nj2) this.Y);
                return;
            default:
                iq9 iq9Var = iq9.a;
                ad7 ad7Var = (ad7) this.Y;
                try {
                    zd9 zd9Var = (zd9) ad7Var.X;
                    if (zd9Var != null) {
                        zd9Var.b();
                    }
                } catch (Throwable unused) {
                }
                ad7Var.X = null;
                ((HandlerThread) this.Z).quitSafely();
                return;
        }
        while (true) {
            try {
                ((Runnable) this.Y).run();
            } catch (Throwable th2) {
                tt3.C0(de2.X, th2);
            }
            Runnable runnableG0 = ((ui4) this.Z).G0();
            if (runnableG0 == null) {
                return;
            }
            try {
                this.Y = runnableG0;
                i++;
                if (i >= 16) {
                    ui4 ui4Var = (ui4) this.Z;
                    if (k75.p0(ui4Var.h0, ui4Var)) {
                        ui4 ui4Var2 = (ui4) this.Z;
                        k75.o0(ui4Var2.h0, ui4Var2, this);
                        return;
                    }
                }
            } catch (Throwable th3) {
                ui4 ui4Var3 = (ui4) this.Z;
                synchronized (ui4Var3.k0) {
                    ui4.l0.decrementAndGet(ui4Var3);
                    throw th3;
                }
            }
        }
    }

    public String toString() {
        switch (this.X) {
            case 0:
                z44 z44Var = new z44(m23.class.getSimpleName(), (byte) 6);
                j23 j23Var = (j23) this.Z;
                ya4 ya4Var = new ya4();
                ((ya4) z44Var.h0).Y = ya4Var;
                z44Var.h0 = ya4Var;
                ya4Var.X = j23Var;
                return z44Var.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ m23(Object obj, Object obj2, boolean z, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }
}

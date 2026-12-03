package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class su4 extends Handler implements Runnable {
    public final int X;
    public final tu4 Y;
    public final long Z;
    public ru4 h0;
    public IOException i0;
    public int j0;
    public Thread k0;
    public boolean l0;
    public volatile boolean m0;
    public final /* synthetic */ eq n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su4(eq eqVar, Looper looper, tu4 tu4Var, ru4 ru4Var, int i, long j) {
        super(looper);
        this.n0 = eqVar;
        this.Y = tu4Var;
        this.h0 = ru4Var;
        this.X = i;
        this.Z = j;
    }

    public final void a(boolean z) {
        this.m0 = z;
        this.i0 = null;
        if (hasMessages(1)) {
            this.l0 = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.l0 = true;
                    this.Y.b();
                    Thread thread = this.k0;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            this.n0.Z = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ru4 ru4Var = this.h0;
            ru4Var.getClass();
            ru4Var.a(this.Y, jElapsedRealtime, jElapsedRealtime - this.Z, true);
            this.h0 = null;
        }
    }

    public final void b() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.Z;
        ru4 ru4Var = this.h0;
        ru4Var.getClass();
        ru4Var.i(this.Y, jElapsedRealtime, j, this.j0);
        this.i0 = null;
        eq eqVar = this.n0;
        ee7 ee7Var = (ee7) eqVar.Y;
        su4 su4Var = (su4) eqVar.Z;
        su4Var.getClass();
        ee7Var.execute(su4Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.m0) {
            return;
        }
        int i = message.what;
        if (i == 1) {
            b();
            return;
        }
        if (i == 4) {
            throw ((Error) message.obj);
        }
        this.n0.Z = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.Z;
        ru4 ru4Var = this.h0;
        ru4Var.getClass();
        if (this.l0) {
            ru4Var.a(this.Y, jElapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                ru4Var.e(this.Y, jElapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                r55.N("LoadTask", "Unexpected exception handling load completed", e);
                this.n0.h0 = new uu4(e);
                return;
            }
        }
        if (i2 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.i0 = iOException;
        int i3 = this.j0 + 1;
        this.j0 = i3;
        as3 as3VarP = ru4Var.p(this.Y, jElapsedRealtime, j, iOException, i3);
        int i4 = as3VarP.X;
        if (i4 == 3) {
            this.n0.h0 = this.i0;
            return;
        }
        if (i4 != 2) {
            if (i4 == 1) {
                this.j0 = 1;
            }
            long jMin = as3VarP.Y;
            if (jMin == -9223372036854775807L) {
                jMin = Math.min((this.j0 - 1) * 1000, 5000);
            }
            eq eqVar = this.n0;
            w02.L(((su4) eqVar.Z) == null);
            eqVar.Z = this;
            if (jMin > 0) {
                sendEmptyMessageDelayed(1, jMin);
            } else {
                b();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.l0;
                this.k0 = Thread.currentThread();
            }
            if (!z) {
                Trace.beginSection("load:".concat(this.Y.getClass().getSimpleName()));
                try {
                    this.Y.a();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.k0 = null;
                Thread.interrupted();
            }
            if (this.m0) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.m0) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Exception e2) {
            if (this.m0) {
                return;
            }
            r55.N("LoadTask", "Unexpected exception loading stream", e2);
            obtainMessage(3, new uu4(e2)).sendToTarget();
        } catch (OutOfMemoryError e3) {
            if (this.m0) {
                return;
            }
            r55.N("LoadTask", "OutOfMemory error loading stream", e3);
            obtainMessage(3, new uu4(e3)).sendToTarget();
        } catch (Error e4) {
            if (!this.m0) {
                r55.N("LoadTask", "Unexpected error loading stream", e4);
                obtainMessage(4, e4).sendToTarget();
            }
            throw e4;
        }
    }
}

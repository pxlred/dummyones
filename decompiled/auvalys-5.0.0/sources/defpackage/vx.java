package defpackage;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vx extends Thread {
    public final /* synthetic */ byte X = 1;

    public /* synthetic */ vx(Runnable runnable, String str) {
        super(runnable, str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        ReentrantLock reentrantLock;
        yx yxVarV;
        switch (this.X) {
            case 0:
                break;
            default:
                Process.setThreadPriority(10);
                super.run();
                return;
        }
        while (true) {
            try {
                reentrantLock = yx.j;
                reentrantLock.lock();
                try {
                    yxVarV = ah.v();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
                continue;
            }
            if (yxVarV == yx.i) {
                yx.i = null;
                reentrantLock.unlock();
                return;
            } else {
                reentrantLock.unlock();
                if (yxVarV != null) {
                    yxVarV.k();
                }
            }
        }
    }

    public /* synthetic */ vx(String str) {
        super(str);
    }
}

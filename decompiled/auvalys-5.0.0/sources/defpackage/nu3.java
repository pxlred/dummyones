package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nu3 implements Executor {
    public static volatile nu3 Z;
    public final /* synthetic */ byte X;
    public final Object Y;

    public nu3() {
        this.X = (byte) 0;
        this.Y = Executors.newFixedThreadPool(2, new do0((byte) 2));
    }

    public static Executor a() {
        if (Z != null) {
            return Z;
        }
        synchronized (nu3.class) {
            try {
                if (Z == null) {
                    Z = new nu3();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Z;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                ((ExecutorService) obj).execute(runnable);
                break;
            default:
                runnable.getClass();
                Handler handler = (Handler) obj;
                if (!handler.post(runnable)) {
                    ju1.l(handler);
                    break;
                }
                break;
        }
    }

    public nu3(Handler handler) {
        this.X = (byte) 1;
        handler.getClass();
        this.Y = handler;
    }
}

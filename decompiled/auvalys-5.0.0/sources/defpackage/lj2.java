package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lj2 implements Executor {
    public static volatile lj2 Z;
    public final /* synthetic */ byte X;
    public final Object Y;

    public lj2() {
        this.X = (byte) 2;
        this.Y = Executors.newSingleThreadExecutor(new ga3((byte) 0));
    }

    public static Executor a() {
        if (Z != null) {
            return Z;
        }
        synchronized (lj2.class) {
            try {
                if (Z == null) {
                    Z = new lj2();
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
                Handler handler = (Handler) obj;
                runnable.getClass();
                if (!handler.post(runnable)) {
                    ju1.l(handler);
                    break;
                }
                break;
            case 1:
                Handler handler2 = (Handler) obj;
                runnable.getClass();
                if (!handler2.post(runnable)) {
                    ju1.l(handler2);
                    break;
                }
                break;
            default:
                ((ExecutorService) obj).execute(runnable);
                break;
        }
    }

    public /* synthetic */ lj2(Handler handler, byte b) {
        this.X = b;
        this.Y = handler;
    }
}

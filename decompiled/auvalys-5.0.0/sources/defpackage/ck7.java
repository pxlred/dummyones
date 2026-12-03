package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.LinkedHashMap;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ck7 {
    public final Object a;
    public final Context b;
    public bk7 c;
    public final LinkedHashMap d;
    public volatile int e;
    public volatile boolean f;
    public HandlerThread g;
    public Handler h;
    public final sw8 i;

    public ck7(Context context) {
        context.getClass();
        this.a = new Object();
        this.d = new LinkedHashMap();
        this.e = -1;
        this.i = new sw8(new vy5(this, (byte) 18));
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.b = applicationContext;
    }

    public final void a(ScheduledExecutorService scheduledExecutorService, dp5 dp5Var) {
        scheduledExecutorService.getClass();
        dp5Var.getClass();
        synchronized (this.a) {
            try {
                if (this.f) {
                    return;
                }
                if (((Boolean) this.i.getValue()).booleanValue()) {
                    ak7 ak7Var = new ak7(dp5Var, scheduledExecutorService);
                    this.d.put(dp5Var, ak7Var);
                    if (this.e != -1) {
                        ak7Var.a(this.e);
                    }
                    if (this.d.size() == 1) {
                        if (this.g == null) {
                            HandlerThread handlerThread = new HandlerThread("CameraX-RotationProvider");
                            handlerThread.start();
                            this.g = handlerThread;
                            this.h = new Handler(handlerThread.getLooper());
                        }
                        Handler handler = this.h;
                        if (handler != null) {
                            handler.post(new zm2((Object) this, (byte) 20));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(dp5 dp5Var) {
        dp5Var.getClass();
        synchronized (this.a) {
            try {
                ak7 ak7Var = (ak7) this.d.get(dp5Var);
                if (ak7Var != null) {
                    ak7Var.c.set(false);
                    this.d.remove(dp5Var);
                }
                if (this.d.isEmpty()) {
                    HandlerThread handlerThread = this.g;
                    bk7 bk7Var = this.c;
                    Handler handler = this.h;
                    if (handler != null) {
                        handler.post(new zj7(bk7Var, handlerThread, (byte) 1));
                    }
                    this.g = null;
                    this.h = null;
                    this.c = null;
                    this.e = -1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

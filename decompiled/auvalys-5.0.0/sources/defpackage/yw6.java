package defpackage;

import ai.onnxruntime.R;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.util.LruCache;
import android.widget.RemoteViews;
import java.io.IOException;
import java.util.HashSet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yw6 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;

    public /* synthetic */ yw6(Context context, byte b) {
        this.X = b;
        this.Y = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws PackageManager.NameNotFoundException, IOException {
        Object tg7Var;
        int[] iArrR1;
        byte b = this.X;
        byte b2 = 1;
        Context context = this.Y;
        switch (b) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new yw6(context, b2));
                return;
            case 1:
                s55.S(context, new ss((byte) 6), s55.n, false);
                return;
            case 2:
                try {
                    Handler handler = vy9.a;
                    context.getClass();
                    vy9.a(context, true);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 3:
                Handler handler2 = vy9.a;
                context.getClass();
                vy9.d(context);
                return;
            case 4:
                Handler handler3 = vy9.a;
                context.getClass();
                vy9.d(context);
                return;
            default:
                context.getClass();
                synchronized (vy9.b) {
                    vy9.d = false;
                }
                try {
                    tg7Var = AppWidgetManager.getInstance(context);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                RemoteViews remoteViews = null;
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                AppWidgetManager appWidgetManager = (AppWidgetManager) tg7Var;
                if (appWidgetManager == null) {
                    return;
                }
                HashSet hashSet = vy9.h;
                synchronized (hashSet) {
                    iArrR1 = i81.r1(hashSet);
                }
                if (iArrR1.length == 0) {
                    return;
                }
                LruCache lruCache = qy9.a;
                Handler handler4 = fy9.a;
                zw5 zw5Var = fy9.d;
                RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.widget_beside);
                if (zw5Var != null) {
                    qy9.f(remoteViews2, zw5Var);
                    remoteViews = remoteViews2;
                }
                if (remoteViews == null) {
                    return;
                }
                try {
                    appWidgetManager.partiallyUpdateAppWidget(iArrR1, remoteViews);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
        }
    }
}

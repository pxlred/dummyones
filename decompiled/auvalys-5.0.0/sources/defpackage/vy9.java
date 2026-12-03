package defpackage;

import ai.onnxruntime.R;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.util.LruCache;
import android.util.SizeF;
import android.widget.RemoteViews;
import com.auvalys.music.feature.widget.Widget1x1Provider;
import com.auvalys.music.feature.widget.Widget2x2Provider;
import com.auvalys.music.feature.widget.Widget2x4Provider;
import com.auvalys.music.feature.widget.Widget4x1Provider;
import com.auvalys.music.feature.widget.Widget4x2Provider;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vy9 {
    public static final Handler a;
    public static final Object b;
    public static boolean c;
    public static boolean d;
    public static boolean e;
    public static HashSet f;
    public static volatile boolean g;
    public static final HashSet h;
    public static final List i;

    static {
        HandlerThread handlerThread = new HandlerThread("auvalys-widgets");
        handlerThread.start();
        a = new Handler(handlerThread.getLooper());
        b = new Object();
        g = true;
        h = new HashSet();
        i = r55.Z(Widget4x2Provider.class, Widget2x2Provider.class, Widget4x1Provider.class, Widget2x4Provider.class, Widget1x1Provider.class);
    }

    public static void a(Context context, boolean z) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        synchronized (b) {
            if (z) {
                try {
                    e = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            f = null;
            if (c) {
                return;
            }
            c = true;
            a.post(new yw6(applicationContext, (byte) 4));
        }
    }

    public static void b(Context context, int[] iArr) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        synchronized (b) {
            if (c) {
                HashSet hashSet = f;
                if (hashSet != null) {
                    hashSet.addAll(rt.f1(iArr));
                }
                return;
            }
            c = true;
            HashSet hashSet2 = new HashSet(r65.g0(iArr.length));
            for (int i2 : iArr) {
                hashSet2.add(Integer.valueOf(i2));
            }
            f = hashSet2;
            a.post(new yw6(applicationContext, (byte) 3));
        }
    }

    public static void c(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        synchronized (b) {
            if (!d && !c) {
                d = true;
                a.post(new yw6(applicationContext, (byte) 5));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v15, types: [tg7] */
    public static void d(Context context) {
        HashSet hashSet;
        ek1 ek1Var;
        Object tg7Var;
        Object tg7Var2;
        int[] iArrR1;
        Object tg7Var3;
        ?? arrayList;
        Object tg7Var4;
        Object tg7Var5;
        boolean z;
        RemoteViews tg7Var6;
        RemoteViews remoteViewsA;
        Object tg7Var7;
        vc7 vc7Var = new vc7();
        synchronized (b) {
            c = false;
            hashSet = f;
            ek1Var = null;
            f = null;
            vc7Var.X = e;
            e = false;
        }
        try {
            tg7Var = AppWidgetManager.getInstance(context);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        AppWidgetManager appWidgetManager = (AppWidgetManager) tg7Var;
        if (appWidgetManager == null) {
            return;
        }
        context.getClass();
        try {
            tg7Var2 = AppWidgetManager.getInstance(context);
        } catch (Throwable th2) {
            tg7Var2 = new tg7(th2);
        }
        if (tg7Var2 instanceof tg7) {
            tg7Var2 = null;
        }
        AppWidgetManager appWidgetManager2 = (AppWidgetManager) tg7Var2;
        if (appWidgetManager2 == null) {
            iArrR1 = new int[0];
        } else {
            List list = i;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    int[] appWidgetIds = appWidgetManager2.getAppWidgetIds(new ComponentName(context, (Class<?>) it.next()));
                    appWidgetIds.getClass();
                    tg7Var3 = rt.f1(appWidgetIds);
                } catch (Throwable th3) {
                    tg7Var3 = new tg7(th3);
                }
                Object obj = ge2.X;
                if (tg7Var3 instanceof tg7) {
                    tg7Var3 = obj;
                }
                n81.v0(arrayList2, (Iterable) tg7Var3);
            }
            iArrR1 = i81.r1(arrayList2);
        }
        if (hashSet == null) {
            arrayList = rt.f1(iArrR1);
        } else {
            arrayList = new ArrayList();
            for (int i2 : iArrR1) {
                if (hashSet.contains(Integer.valueOf(i2))) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
        }
        if (arrayList.isEmpty()) {
            if (hashSet == null) {
                g = false;
                return;
            }
            return;
        }
        Handler handler = fy9.a;
        zw5 zw5VarD = fy9.d;
        if (zw5VarD == null) {
            zw5VarD = fy9.d(context);
        }
        try {
            tg7Var4 = (dn8) y06.f0(de2.X, new xl9(context, vc7Var, ek1Var, (byte) 6));
        } catch (Throwable th4) {
            tg7Var4 = new tg7(th4);
        }
        if (tg7Var4 instanceof tg7) {
            tg7Var4 = null;
        }
        dn8 dn8Var = (dn8) tg7Var4;
        try {
            LruCache lruCache = qy9.a;
            tg7Var5 = qy9.c(context, zw5VarD != null ? zw5VarD.d : null);
        } catch (Throwable th5) {
            tg7Var5 = new tg7(th5);
        }
        if (tg7Var5 instanceof tg7) {
            tg7Var5 = null;
        }
        ay9 ay9Var = new ay9(zw5VarD, dn8Var, (Bitmap) tg7Var5);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            try {
                ky9 ky9VarG = zl8.g(iIntValue, context);
                g76 g76VarE = e(context, appWidgetManager.getAppWidgetOptions(iIntValue));
                remoteViewsA = qy9.a(context, ky9VarG, ((Number) g76VarE.X).floatValue(), ((Number) g76VarE.Y).floatValue(), ay9Var);
                HashSet hashSet2 = h;
                synchronized (hashSet2) {
                    try {
                        if (!ky9VarG.l || zw5VarD == null) {
                            hashSet2.remove(Integer.valueOf(iIntValue));
                        } else {
                            hashSet2.add(Integer.valueOf(iIntValue));
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            } catch (Throwable th7) {
                Log.w("AuvalysWidget", "widget " + iIntValue + " drawing failed", th7);
                try {
                    LruCache lruCache2 = qy9.a;
                    tg7Var6 = new RemoteViews(context.getPackageName(), R.layout.widget_fallback);
                    if (zw5VarD != null) {
                        tg7Var6.setTextViewText(R.id.widget_title, zw5VarD.b);
                        tg7Var6.setTextViewText(R.id.widget_artist, zw5VarD.c);
                    }
                    tg7Var6.setOnClickPendingIntent(R.id.widget_root, qy9.d(context));
                } catch (Throwable th8) {
                    tg7Var6 = new tg7(th8);
                }
                if (tg7Var6 instanceof tg7) {
                    tg7Var6 = null;
                }
                remoteViewsA = tg7Var6;
            }
            if (remoteViewsA != null) {
                try {
                    appWidgetManager.updateAppWidget(iIntValue, remoteViewsA);
                    tg7Var7 = dj9.a;
                } catch (Throwable th9) {
                    tg7Var7 = new tg7(th9);
                }
                Throwable thA = ug7.a(tg7Var7);
                if (thA != null) {
                    Log.w("AuvalysWidget", "update " + iIntValue + " failed", thA);
                }
            }
        }
        HashSet hashSet3 = h;
        synchronized (hashSet3) {
            hashSet3.retainAll(rt.h1(iArrR1));
            z = !hashSet3.isEmpty();
        }
        g = z;
        if (g) {
            fy9.a.post(new kg((byte) 15));
        }
    }

    public static g76 e(Context context, Bundle bundle) {
        Object tg7Var;
        Object next;
        SizeF sizeF;
        Object next2;
        Float fValueOf;
        context.getClass();
        if (bundle == null) {
            return qy9.e(250.0f, 110.0f);
        }
        boolean z = context.getResources().getConfiguration().orientation == 2;
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                tg7Var = bundle.getParcelableArrayList("appWidgetSizes");
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            ArrayList arrayList = (ArrayList) tg7Var;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (z) {
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (it.hasNext()) {
                            float width = ((SizeF) next2).getWidth();
                            do {
                                Object next3 = it.next();
                                float width2 = ((SizeF) next3).getWidth();
                                if (Float.compare(width, width2) < 0) {
                                    next2 = next3;
                                    width = width2;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next2 = null;
                    }
                    sizeF = (SizeF) next2;
                } else {
                    Iterator it2 = arrayList.iterator();
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (it2.hasNext()) {
                            float height = ((SizeF) next).getHeight();
                            do {
                                Object next4 = it2.next();
                                float height2 = ((SizeF) next4).getHeight();
                                if (Float.compare(height, height2) < 0) {
                                    next = next4;
                                    height = height2;
                                }
                            } while (it2.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    sizeF = (SizeF) next;
                }
                if (sizeF != null) {
                    LruCache lruCache = qy9.a;
                    return qy9.e(sizeF.getWidth(), sizeF.getHeight());
                }
            }
        }
        float fFloatValue = bundle.getInt("appWidgetMinWidth", 0);
        float fFloatValue2 = bundle.getInt("appWidgetMaxWidth", 0);
        float fFloatValue3 = bundle.getInt("appWidgetMinHeight", 0);
        float fFloatValue4 = bundle.getInt("appWidgetMaxHeight", 0);
        if (fFloatValue <= 0.0f && fFloatValue2 <= 0.0f) {
            return qy9.e(250.0f, 110.0f);
        }
        if (z) {
            LruCache lruCache2 = qy9.a;
            Float fValueOf2 = Float.valueOf(fFloatValue2);
            if (fFloatValue2 <= 0.0f) {
                fValueOf2 = null;
            }
            if (fValueOf2 != null) {
                fFloatValue = fValueOf2.floatValue();
            }
            fValueOf = fFloatValue3 > 0.0f ? Float.valueOf(fFloatValue3) : null;
            if (fValueOf != null) {
                fFloatValue4 = fValueOf.floatValue();
            }
            return qy9.e(fFloatValue, fFloatValue4);
        }
        LruCache lruCache3 = qy9.a;
        Float fValueOf3 = Float.valueOf(fFloatValue);
        if (fFloatValue <= 0.0f) {
            fValueOf3 = null;
        }
        if (fValueOf3 != null) {
            fFloatValue2 = fValueOf3.floatValue();
        }
        fValueOf = fFloatValue4 > 0.0f ? Float.valueOf(fFloatValue4) : null;
        if (fValueOf != null) {
            fFloatValue3 = fValueOf.floatValue();
        }
        return qy9.e(fFloatValue2, fFloatValue3);
    }
}

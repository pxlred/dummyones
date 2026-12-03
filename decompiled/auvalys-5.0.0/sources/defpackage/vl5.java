package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.media.metrics.EditingEndedEvent;
import android.media.metrics.EditingSession;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vl5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ vl5(Context context, Context context2, String str) {
        this.X = (byte) 11;
        this.Z = context2;
        this.Y = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0457  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object tg7Var;
        Object tg7Var2;
        EditingSession editingSession;
        Object tg7Var3;
        PowerManager.WakeLock wakeLock;
        byte b = 3;
        byte b2 = 7;
        boolean z = true;
        boolean z2 = false;
        switch (this.X) {
            case 0:
                String str = (String) this.Y;
                try {
                    tg7Var = ((am5) this.Z).a();
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                xc8 xc8Var = (xc8) (tg7Var instanceof tg7 ? null : tg7Var);
                if (xc8Var == null) {
                    return;
                }
                LinkedHashMap linkedHashMap = wl5.b;
                synchronized (linkedHashMap) {
                    linkedHashMap.remove(str);
                    linkedHashMap.put(str, Integer.valueOf(v62.B((int) (xc8Var.a * 1000.0f), 0, 1000)));
                    while (true) {
                        LinkedHashMap linkedHashMap2 = wl5.b;
                        if (linkedHashMap2.size() > 20000) {
                            Set setKeySet = linkedHashMap2.keySet();
                            setKeySet.getClass();
                            linkedHashMap2.remove(i81.I0(setKeySet));
                        }
                    }
                }
                String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(xc8Var.a)}, 1));
                int i = (int) xc8Var.b;
                String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(xc8Var.c)}, 1));
                StringBuilder sbO = um2.o("learned ", str, " energy ", str2, " bpm ");
                sbO.append(i);
                sbO.append(" pulse ");
                sbO.append(str3);
                Log.d("MoodBook", sbO.toString());
                ScheduledFuture scheduledFuture = wl5.d;
                if (scheduledFuture == null || scheduledFuture.isDone()) {
                    wl5.d = wl5.a.schedule(new kg((byte) 12), 5L, TimeUnit.SECONDS);
                    return;
                }
                return;
            case 1:
                ((lp5) this.Y).e.a((vq9) this.Z);
                return;
            case 2:
                ev5 ev5Var = (ev5) this.Y;
                Context context = (Context) this.Z;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new jf(ev5Var, b), intentFilter);
                return;
            case 3:
                jf jfVar = (jf) this.Y;
                Context context2 = (Context) this.Z;
                ev5 ev5Var2 = (ev5) jfVar.b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                if (connectivityManager == null) {
                    b = 0;
                } else {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            b = 1;
                        } else {
                            int type = activeNetworkInfo.getType();
                            if (type == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case DictionaryEntry.BASE_FORM /* 10 */:
                                    case DictionaryEntry.READING /* 11 */:
                                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                                    case 14:
                                    case 15:
                                    case 17:
                                        b = 4;
                                        break;
                                    case 13:
                                        b = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        b = 6;
                                        break;
                                    case 18:
                                        b = 2;
                                        break;
                                    case 20:
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            b = 9;
                                            break;
                                        }
                                        break;
                                }
                            } else if (type != 1) {
                                if (type != 4 && type != 5) {
                                    if (type != 6) {
                                        b = type != 9 ? (byte) 8 : (byte) 7;
                                    }
                                }
                            }
                        }
                    } catch (SecurityException unused) {
                    }
                }
                if (Build.VERSION.SDK_INT < 31 || b != 5) {
                    ev5Var2.d(b);
                    return;
                }
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context2.getSystemService("phone");
                    telephonyManager.getClass();
                    cv5 cv5Var = new cv5(ev5Var2);
                    telephonyManager.registerTelephonyCallback((Executor) ev5Var2.Z, cv5Var);
                    telephonyManager.unregisterTelephonyCallback(cv5Var);
                    return;
                } catch (RuntimeException unused2) {
                    ev5Var2.d(5);
                    return;
                }
            case 4:
                ((xt7) this.Y).j((f06) this.Z, dj9.a);
                return;
            case 5:
                ((et9) this.Y).a((it9) this.Z);
                return;
            case 6:
                tk4 tk4Var = (tk4) this.Y;
                h13 h13Var = (h13) this.Z;
                try {
                    tg7Var2 = (uy7) tk4Var.get();
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                boolean z3 = tg7Var2 instanceof tg7;
                Object obj = tg7Var2;
                if (z3) {
                    obj = null;
                }
                uy7 uy7Var = (uy7) obj;
                if (uy7Var != null) {
                    uy7 uy7Var2 = uy7Var.a == 0 ? uy7Var : null;
                    if (uy7Var2 != null) {
                        Bundle bundle = uy7Var2.b;
                        bundle.getClass();
                        h13Var.b(bundle);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ((kv6) this.Y).e((nt8) this.Z);
                return;
            case 8:
                ((lz6) this.Y).A((ht7) this.Z);
                return;
            case 9:
                ((z47) this.Y).f.a(vq9.a(-9223372036854775807L, (Exception) this.Z));
                return;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ComponentName componentName = (ComponentName) this.Y;
                Context context3 = (Context) this.Z;
                if (componentName != null) {
                    try {
                        context3.startActivity(Intent.makeRestartActivityTask(componentName));
                    } catch (Throwable unused3) {
                    }
                }
                Runtime.getRuntime().exit(0);
                return;
            case DictionaryEntry.READING /* 11 */:
                try {
                    Toast.makeText((Context) this.Z, (String) this.Y, 0).show();
                    return;
                } catch (Throwable unused4) {
                    return;
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((jx7) this.Y).j((Bitmap) this.Z);
                return;
            case 13:
                ((i58) ((uy0) this.Y).Y).d.a((vq9) this.Z);
                return;
            case 14:
                ((vi1) ((AtomicReference) this.Z).get()).accept(new b40((it8) this.Y));
                return;
            case 15:
                ck1 ck1Var = (ck1) this.Y;
                ck1 ck1Var2 = (ck1) this.Z;
                r55.B(ck1Var, null);
                r55.B(ck1Var2, null);
                return;
            case 16:
                zm2 zm2Var = (zm2) this.Y;
                CountDownLatch countDownLatch = (CountDownLatch) this.Z;
                try {
                    zm2Var.run();
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 17:
                Runnable runnable = (Runnable) this.Y;
                kd9 kd9Var = (kd9) this.Z;
                try {
                    runnable.run();
                    return;
                } finally {
                    kd9Var.a();
                }
            case 18:
                ce9 ce9Var = (ce9) this.Y;
                cm3 cm3Var = (cm3) this.Z;
                or1 or1Var = ce9Var.e;
                jd7 jd7VarF = cm3Var.f();
                eq eqVar = ce9Var.d;
                String str4 = (String) eqVar.Z;
                String str5 = (String) eqVar.h0;
                zv1 zv1Var = (zv1) or1Var.Y;
                jm2 jm2Var = zv1Var.s;
                k02.U(jm2Var, jd7VarF, str4, str5);
                tc7 tc7Var = zv1Var.j;
                lm2 lm2VarA = jm2Var.a();
                zd9 zd9Var = (zd9) tc7Var.Y;
                zd9Var.c();
                zd9Var.i.g(-1, new nv5(tc7Var, lm2VarA, b2));
                if (zd9Var.a()) {
                    ad2 ad2Var = zd9Var.y;
                    ad2Var.getClass();
                    zc2 zc2Var = ad2Var.e;
                    EditingEndedEvent.Builder finalProgressPercent = ad2Var.a(1).setFinalProgressPercent(100.0f);
                    ad2Var.f(finalProgressPercent, lm2VarA);
                    ArrayList arrayListC = ad2.c(lm2VarA.q);
                    for (int i2 = 0; i2 < arrayListC.size(); i2++) {
                        finalProgressPercent.addInputMediaItemInfo(up.k(arrayListC.get(i2)));
                    }
                    finalProgressPercent.setOutputMediaItemInfo(ad2.d(lm2VarA));
                    EditingEndedEvent editingEndedEventBuild = finalProgressPercent.build();
                    if (!zc2Var.Y && (editingSession = zc2Var.X) != null) {
                        editingSession.reportEditingEndedEvent(editingEndedEventBuild);
                        zc2Var.Y = true;
                    }
                    try {
                        fo0.y(zc2Var);
                    } catch (Exception e) {
                        r55.N("EditingMetricsCollector", "error while closing the metrics reporter", e);
                    }
                }
                zd9Var.u = null;
                return;
            case 19:
                try {
                    ((Context) this.Y).startActivity((Intent) this.Z);
                    tg7Var3 = dj9.a;
                } catch (Throwable th3) {
                    tg7Var3 = new tg7(th3);
                }
                if (ug7.a(tg7Var3) != null) {
                    Log.w("AuvalysUpdate", "install screen did not open");
                    return;
                }
                return;
            case 20:
                rm9 rm9Var = (rm9) this.Y;
                Runnable runnable2 = (Runnable) this.Z;
                ThreadLocal threadLocal = rm9Var.c;
                threadLocal.set(Boolean.TRUE);
                try {
                    runnable2.run();
                    return;
                } finally {
                    threadLocal.remove();
                }
            case 21:
                ar9 ar9Var = (ar9) this.Y;
                zq9 zq9Var = (zq9) this.Z;
                ar9Var.getClass();
                try {
                    zq9Var.run();
                    return;
                } catch (Exception e2) {
                    ar9Var.b(e2);
                    return;
                }
            case 22:
                pr9 pr9Var = (pr9) this.Y;
                HandlerThread handlerThread = (HandlerThread) this.Z;
                try {
                    ArrayList arrayList = new ArrayList();
                    int i3 = pr9Var.g;
                    Context context4 = pr9Var.a;
                    arrayList.add(new hy2(i3));
                    n81.v0(arrayList, pr9Var.i);
                    arrayList.add(new th0(new nt2(pr9Var)));
                    arrayList.add(av6.f(64, 64, 0));
                    xb5 xb5Var = new xb5();
                    List list = Collections.EMPTY_LIST;
                    xt2 xt2Var = fm3.Y;
                    jd7 jd7Var = jd7.i0;
                    zb5 zb5Var = new zb5();
                    cc5 cc5Var = cc5.d;
                    Uri uri = pr9Var.b;
                    ub5 ub5Var = new ub5();
                    ub5Var.c(pr9Var.c);
                    ub5Var.a(pr9Var.d);
                    ub5 ub5VarA = new vb5(ub5Var).a();
                    w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
                    uc2 uc2Var = new uc2(new fc5("", new wb5(ub5VarA), new bc5(uri, null, ((UUID) xb5Var.d) != null ? new yb5(xb5Var) : null, null, list, null, jd7Var, -9223372036854775807L), new ac5(zb5Var), wc5.L, cc5Var));
                    uc2Var.b = true;
                    uc2Var.f = new gd2(ge2.X, arrayList);
                    yf1 yf1Var = new yf1(r55.Y(wc2.c(r55.Y(new vc2(uc2Var)))));
                    yf1Var.f = (byte) 2;
                    yf1 yf1VarA = yf1Var.a();
                    or9 or9Var = new or9(pr9Var);
                    xd9 xd9Var = new xd9(context4.getApplicationContext());
                    Looper looper = handlerThread.getLooper();
                    xd9Var.q = looper;
                    mu2 mu2Var = xd9Var.k;
                    zw8 zw8Var = (zw8) mu2Var.c;
                    cl4 cl4Var = (cl4) mu2Var.f;
                    if (zw8Var == null && cl4Var != null) {
                        z = false;
                    }
                    w02.L(z);
                    mu2 mu2Var2 = new mu2((CopyOnWriteArraySet) mu2Var.g, looper, looper.getThread(), zw8Var, cl4Var, mu2Var.b);
                    xd9Var.k = mu2Var2;
                    mu2Var2.a(or9Var);
                    zd9 zd9VarX = v62.x(context4.getApplicationContext(), xd9Var.a());
                    pr9Var.w = zd9VarX;
                    zd9VarX.e(yf1VarA, pr9Var.z.getAbsolutePath());
                    return;
                } catch (Throwable th4) {
                    pr9Var.c(th4);
                    return;
                }
            case 23:
                pr9 pr9Var2 = (pr9) this.Y;
                Throwable th5 = (Throwable) this.Z;
                synchronized (pr9Var2.k) {
                    try {
                        if (th5 != null) {
                            pr9Var2.n = th5;
                        } else {
                            pr9Var2.m = true;
                        }
                        pr9Var2.k.notifyAll();
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                return;
            case 24:
                ya4 ya4Var = (ya4) this.Y;
                z61 z61Var = (z61) this.Z;
                yk2 yk2Var = (yk2) ya4Var.Y;
                String str6 = ao9.a;
                yk2Var.a.G.y(z61Var);
                return;
            case 25:
                ya4 ya4Var2 = (ya4) this.Y;
                it9 it9Var = (it9) this.Z;
                yk2 yk2Var2 = (yk2) ya4Var2.Y;
                String str7 = ao9.a;
                el2 el2Var = yk2Var2.a;
                el2Var.j0 = it9Var;
                el2Var.m.g(25, new hu1(it9Var));
                return;
            case 26:
                ya4 ya4Var3 = (ya4) this.Y;
                rt1 rt1Var = (rt1) this.Z;
                synchronized (rt1Var) {
                }
                yk2 yk2Var3 = (yk2) ya4Var3.Y;
                String str8 = ao9.a;
                ku1 ku1Var = yk2Var3.a.s;
                ye yeVarW = ku1Var.W((tf5) ku1Var.h0.e);
                ku1Var.a0(yeVarW, 1020, new vl1(yeVarW, rt1Var));
                return;
            case 27:
                yz4 yz4Var = (yz4) this.Y;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.Z;
                ka4 ka4Var = (ka4) yz4Var.d;
                if (atomicBoolean.get()) {
                    new Thread(new vl5((Object) ka4Var, (Object) atomicBoolean, (byte) 28), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 28:
                ka4 ka4Var2 = (ka4) this.Y;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.Z;
                synchronized (ka4Var2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) ka4Var2.Z) != null) {
                        wakeLock.release();
                    }
                }
                return;
            default:
                yz4 yz4Var2 = (yz4) this.Y;
                AtomicBoolean atomicBoolean3 = (AtomicBoolean) this.Z;
                ya4 ya4Var4 = (ya4) yz4Var2.d;
                if (atomicBoolean3.get()) {
                    new Thread(new wy9(ya4Var4, atomicBoolean3, z2 ? 1 : 0), "ExoPlayer:WifiLockManager").start();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ vl5(th6 th6Var, tk4 tk4Var, h13 h13Var) {
        this.X = (byte) 6;
        this.Y = tk4Var;
        this.Z = h13Var;
    }

    public /* synthetic */ vl5(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }
}

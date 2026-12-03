package defpackage;

import ai.onnxruntime.R;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.auvalys.music.AuvalysApp;
import com.auvalys.music.feature.about.CrashActivity;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k implements qn2 {
    public static volatile ig8 e;
    public final /* synthetic */ byte a;
    public static final k b = new k(0);
    public static final k c = new k(1);
    public static final k d = new k(2);
    public static final k f = new k(3);

    public /* synthetic */ k(byte b2) {
        this.a = b2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // defpackage.qn2
    public final void b(AuvalysApp auvalysApp, bq bqVar) {
        Object tg7Var;
        String processName;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Object next;
        ?? r0 = 0;
        r0 = 0;
        r0 = 0;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                final Context applicationContext = auvalysApp.getApplicationContext();
                applicationContext.getClass();
                if (Build.VERSION.SDK_INT >= 28) {
                    processName = Application.getProcessName();
                    processName.getClass();
                } else {
                    Object systemService = applicationContext.getSystemService("activity");
                    ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                    if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                        Iterator it = runningAppProcesses.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (((ActivityManager.RunningAppProcessInfo) next).pid == Process.myPid()) {
                                }
                            } else {
                                next = null;
                            }
                        }
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                        if (runningAppProcessInfo != null) {
                            r0 = runningAppProcessInfo.processName;
                        }
                    }
                    processName = r0 == 0 ? "" : r0;
                }
                if (!zp8.F(processName, ":crash", false)) {
                    final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                    Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: uo1
                        @Override // java.lang.Thread.UncaughtExceptionHandler
                        public final void uncaughtException(Thread thread, Throwable th) {
                            Object tg7Var2;
                            Context context = applicationContext;
                            try {
                                th.getClass();
                                StringWriter stringWriter = new StringWriter();
                                PrintWriter printWriter = new PrintWriter(stringWriter);
                                th.printStackTrace(printWriter);
                                printWriter.flush();
                                String string = stringWriter.toString();
                                string.getClass();
                                thread.getClass();
                                String strM0 = rr5.m0(context, thread, th, string);
                                try {
                                    tg7Var2 = rr5.A0(context, thread, string);
                                } catch (Throwable th2) {
                                    tg7Var2 = new tg7(th2);
                                }
                                if (tg7Var2 instanceof tg7) {
                                    tg7Var2 = null;
                                }
                                File file = (File) tg7Var2;
                                Intent intentAddFlags = new Intent(context, (Class<?>) CrashActivity.class).putExtra("report", rp8.A0(200000, strM0)).addFlags(268468224);
                                intentAddFlags.getClass();
                                if (file != null) {
                                    intentAddFlags.putExtra("pending", file.getAbsolutePath());
                                }
                                context.startActivity(intentAddFlags);
                                Process.killProcess(Process.myPid());
                                System.exit(10);
                                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                            } catch (Throwable unused) {
                                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                                if (uncaughtExceptionHandler != null) {
                                    uncaughtExceptionHandler.uncaughtException(thread, th);
                                }
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                try {
                    tg7Var = k5a.c(auvalysApp);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Throwable thA = ug7.a(tg7Var);
                if (thA != null) {
                    Log.w("Auvalys", "stored YouTube session unreadable; signing out", thA);
                    p34 p34Var = k5a.a;
                    auvalysApp.getSharedPreferences("yt_session", 0).edit().clear().apply();
                    tg7Var = null;
                }
                j5a j5aVar = (j5a) tg7Var;
                if (j5aVar == null || !rp8.R(j5aVar.a, "SAPISID", false)) {
                    j5aVar = null;
                }
                k5a.b.m(j5aVar);
                k5a.a(bqVar, j5aVar);
                sj8 sj8Var = xh1.a;
                byte b3 = 1;
                if (!xh1.c) {
                    xh1.c = true;
                    ConnectivityManager connectivityManager = (ConnectivityManager) auvalysApp.getSystemService(ConnectivityManager.class);
                    if (connectivityManager != null) {
                        try {
                            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                            sj8 sj8Var2 = xh1.a;
                            Boolean boolValueOf = Boolean.valueOf(networkCapabilities != null && networkCapabilities.hasCapability(16));
                            sj8Var2.getClass();
                            sj8Var2.n(null, boolValueOf);
                            connectivityManager.isActiveNetworkMetered();
                        } catch (Throwable unused) {
                        }
                        try {
                            connectivityManager.registerDefaultNetworkCallback(new wh1());
                        } catch (Throwable unused2) {
                        }
                    }
                }
                sd0.s = new v2a(bqVar);
                rr5.Y(bqVar.b, null, null, new i6(bqVar, r0, b2), 3);
                f6 f6VarC = bqVar.a().C();
                ck1 ck1Var = bqVar.b;
                px1 px1Var = w32.a;
                rr5.Y(ck1Var, mw1.Z, null, new o50(f6VarC, bqVar, (ek1) null), 2);
                fb3 fb3Var = fb3.a;
                Context context = bqVar.a;
                Application application = context instanceof Application ? (Application) context : null;
                if (application != null) {
                    application.registerActivityLifecycleCallbacks(new n40(bqVar, b3));
                }
                rr5.Y(bqVar.b, null, null, new n6(bqVar, r0, b2), 3);
                break;
            case 2:
                Context applicationContext2 = auvalysApp.getApplicationContext();
                applicationContext2.getClass();
                ig8 ig8Var = new ig8(bqVar, applicationContext2);
                ig8Var.B.add(new zg8((byte) 0));
                e = ig8Var;
                m52.d = sd0.g;
                break;
            default:
                if (hl8.b == null) {
                    hl8.b = new u52(auvalysApp.getApplicationContext(), bqVar, (ek1) r0, (byte) 4);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.qn2
    public final Map c() {
        switch (this.a) {
            case 0:
                return q65.i0(new g76("about", j.b), new g76("about_licence", j.c));
            case 1:
                Map map = n7.a;
                return n7.a;
            case 2:
                a65 a65Var = new a65();
                a65Var.put("spotify", gn6.h);
                a65Var.putAll(vh8.a);
                return a65Var.b();
            default:
                Map mapSingletonMap = Collections.singletonMap("pc_sync", gn6.l);
                mapSingletonMap.getClass();
                return mapSingletonMap;
        }
    }

    @Override // defpackage.qn2
    public final List d() {
        switch (this.a) {
            case 0:
                e86 e86Var = di3.a;
                hl3 hl3VarF = wl1.f(null, "info");
                List listZ = r55.Z(Integer.valueOf(R.string.update_check), Integer.valueOf(R.string.update_notify), Integer.valueOf(R.string.look_support));
                ce1 ce1Var = oz.b;
                pz7 pz7Var = pz7.l0;
                return r55.Z(new xz7("about", pz7Var, R.string.settings_part_about, hl3VarF, 1000, listZ, null, ce1Var, 64), new xz7("about_licences", pz7Var, R.string.look_licences, wl1.f(null, "info"), 1001, r55.Y(Integer.valueOf(R.string.look_licences)), null, oz.c, 64));
            case 1:
                return ge2.X;
            case 2:
                return r55.Y(new xz7("spotify", pz7.X, R.string.spotify_title, ah1.b, 20, r55.Z(Integer.valueOf(R.string.spotify_title), Integer.valueOf(R.string.spotify_connect_title), Integer.valueOf(R.string.spotify_disconnect)), null, sd0.h, 64));
            default:
                return r55.Y(new xz7("pc_sync", pz7.X, R.string.sync_title, ru8.a, 60, r55.Z(Integer.valueOf(R.string.sync_scan), Integer.valueOf(R.string.sync_paste)), null, r55.k, 64));
        }
    }

    @Override // defpackage.qn2
    public final String getId() {
        switch (this.a) {
            case 0:
                return "about";
            case 1:
                return "account";
            case 2:
                return "spotify";
            default:
                return "sync";
        }
    }
}

package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.media.MediaRouter2;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.playback.alarm.AlarmBootReceiver;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;

    public /* synthetic */ l(Context context, fu6 fu6Var) {
        this.X = (byte) 12;
        this.Y = context;
    }

    @Override // defpackage.f13
    public final Object a() {
        Object tg7Var;
        Object tg7Var2;
        Object tg7Var3;
        Object tg7Var4;
        int largeMemoryClass;
        Object tg7Var5;
        Object tg7Var6;
        Object tg7Var7;
        byte b = this.X;
        boolean zBooleanValue = false;
        Activity activity = null;
        dj9 dj9Var = dj9.a;
        Context context = this.Y;
        switch (b) {
            case 0:
                try {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/ryuzinetshh")).addFlags(268435456));
                    tg7Var = dj9Var;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (ug7.a(tg7Var) != null) {
                    e86 e86Var = jb9.a;
                    wl1.x(context, R.string.look_open_failed, null);
                    break;
                }
                break;
            case 1:
                try {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.tiktok.com/@dappxml29")).addFlags(268435456));
                    tg7Var2 = dj9Var;
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (ug7.a(tg7Var2) != null) {
                    e86 e86Var2 = jb9.a;
                    wl1.x(context, R.string.look_open_failed, null);
                    break;
                }
                break;
            case 2:
                try {
                    oz.N0(context);
                    break;
                } catch (Throwable unused) {
                    break;
                }
            case 3:
                if (Build.VERSION.SDK_INT >= 29) {
                    try {
                        tg7Var3 = Boolean.valueOf(oz.M0(context));
                    } catch (Throwable th3) {
                        tg7Var3 = new tg7(th3);
                    }
                    Object obj = Boolean.FALSE;
                    if (tg7Var3 instanceof tg7) {
                        tg7Var3 = obj;
                    }
                    boolean zBooleanValue2 = ((Boolean) tg7Var3).booleanValue();
                    e86 e86Var3 = jb9.a;
                    wl1.x(context, zBooleanValue2 ? R.string.look_qris_saved : R.string.look_qris_save_failed, null);
                    break;
                } else {
                    try {
                        oz.N0(context);
                        break;
                    } catch (Throwable unused2) {
                        break;
                    }
                }
            case 4:
                int i = AlarmBootReceiver.a;
                context.getClass();
                try {
                    Iterator it = jb.a.a(context).iterator();
                    while (it.hasNext()) {
                        t.u(context, (qp5) it.next());
                    }
                    break;
                } catch (Exception e) {
                    Log.w("AuvalysAlarm", "rescheduling failed", e);
                    break;
                }
            case 5:
                t.o(context, new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"));
                break;
            case 6:
                t.o(context, new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", Uri.parse("package:" + context.getPackageName())));
                break;
            case 7:
                break;
            case 8:
                context.getClass();
                try {
                    context.startActivity(new Intent("android.settings.APP_OPEN_BY_DEFAULT_SETTINGS", Uri.parse("package:" + context.getPackageName())));
                    tg7Var4 = dj9Var;
                } catch (Throwable th4) {
                    tg7Var4 = new tg7(th4);
                }
                if (ug7.a(tg7Var4) != null) {
                    e86 e86Var4 = jb9.a;
                    String string = context.getString(R.string.settings_links_failed);
                    string.getClass();
                    jb9.b(string, Boolean.TRUE);
                    break;
                }
                break;
            case 9:
                context.getClass();
                jd1 jd1Var = new jd1((byte) 7);
                try {
                    Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
                    systemService.getClass();
                    ActivityManager activityManager = (ActivityManager) systemService;
                    largeMemoryClass = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                } catch (Exception unused3) {
                    largeMemoryClass = 256;
                }
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                k02.K(context);
                break;
            case DictionaryEntry.READING /* 11 */:
                Intent intentAddFlags = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null)).addFlags(268435456);
                intentAddFlags.getClass();
                try {
                    context.startActivity(intentAddFlags);
                    tg7Var5 = dj9Var;
                } catch (Throwable th5) {
                    tg7Var5 = new tg7(th5);
                }
                if (ug7.a(tg7Var5) != null) {
                    Handler handler = io5.a;
                    io5.a(context, R.string.local_settings_failed, new Object[0], false);
                    break;
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                break;
            case 13:
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null));
                Object baseContext = context;
                while (true) {
                    if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                    } else if (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        baseContext.getClass();
                    }
                }
                if (activity == null) {
                    intent.addFlags(268435456);
                }
                try {
                    context.startActivity(intent);
                    break;
                } catch (Throwable unused4) {
                    break;
                }
            case 14:
                e86 e86Var5 = jb9.a;
                wl1.x(context, R.string.share_pl_save_failed, null);
                break;
            case 15:
                ek9 ek9Var = ek9.a;
                ek9.d(context);
                break;
            case 16:
                Activity activityF0 = eh9.f0(context);
                if (activityF0 != null) {
                    ek9 ek9Var2 = ek9.a;
                    try {
                        activityF0.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + activityF0.getPackageName())));
                        tg7Var6 = dj9Var;
                    } catch (Throwable th6) {
                        tg7Var6 = new tg7(th6);
                    }
                    Throwable thA = ug7.a(tg7Var6);
                    if (thA != null) {
                        Log.w("AuvalysUpdate", "install permission page did not open", thA);
                        break;
                    }
                }
                break;
            case 17:
                ek9 ek9Var3 = ek9.a;
                ek9.c(context);
                break;
            case 18:
                ek9 ek9Var4 = ek9.a;
                ek9.c(context);
                break;
            case 19:
                ek9 ek9Var5 = ek9.a;
                ek9.a(context);
                break;
            case 20:
                ek9 ek9Var6 = ek9.a;
                ek9.c(context);
                break;
            case 21:
                ek9 ek9Var7 = ek9.a;
                ek9.a(context);
                break;
            case 22:
                ek9 ek9Var8 = ek9.a;
                ek9.a(context);
                break;
            case 23:
                ek9 ek9Var9 = ek9.a;
                ek9.c(context);
                break;
            case 24:
                ek9 ek9Var10 = ek9.a;
                ek9.c(context);
                break;
            default:
                context.getClass();
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        tg7Var7 = Boolean.valueOf(MediaRouter2.getInstance(context).showSystemOutputSwitcher());
                    } catch (Throwable th7) {
                        tg7Var7 = new tg7(th7);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (tg7Var7 instanceof tg7) {
                        tg7Var7 = obj2;
                    }
                    zBooleanValue = ((Boolean) tg7Var7).booleanValue();
                }
                if (!zBooleanValue) {
                    try {
                        context.startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS").addFlags(268435456));
                        break;
                    } catch (Throwable unused5) {
                        break;
                    }
                }
                break;
        }
        return dj9Var;
        return dj9Var;
        return dj9Var;
        return dj9Var;
        return dj9Var;
    }

    public /* synthetic */ l(Context context, byte b) {
        this.X = b;
        this.Y = context;
    }
}

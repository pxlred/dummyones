package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import com.auvalys.music.playback.PlaybackService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class fy9 {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final ck1 b;
    public static volatile nh6 c;
    public static volatile zw5 d;
    public static Context e;
    public static yi8 f;
    public static boolean g;
    public static nx4 h;
    public static final kg i;
    public static final cy9 j;
    public static final td2 k;

    static {
        tr8 tr8VarA = ur8.a();
        px1 px1Var = w32.a;
        b = r55.h(bi1.I(tr8VarA, mw1.Z));
        g = true;
        i = new kg((byte) 14);
        j = new cy9();
        k = new td2((byte) 3);
    }

    public static void a(PlaybackService playbackService, nh6 nh6Var) {
        Object tg7Var;
        Context applicationContext = playbackService.getApplicationContext();
        e = applicationContext;
        c = nh6Var;
        nh6Var.x(j);
        try {
            Object systemService = applicationContext.getSystemService("power");
            systemService.getClass();
            tg7Var = Boolean.valueOf(((PowerManager) systemService).isInteractive());
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Object obj = Boolean.TRUE;
        if (tg7Var instanceof tg7) {
            tg7Var = obj;
        }
        g = ((Boolean) tg7Var).booleanValue();
        nx4 nx4Var = new nx4(applicationContext, (byte) 1);
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            st3.D(applicationContext, nx4Var, intentFilter);
            h = nx4Var;
        } catch (Throwable unused) {
        }
        e();
        applicationContext.getClass();
        g(applicationContext);
        Handler handler = vy9.a;
        vy9.a(applicationContext, false);
        f();
    }

    public static void b() {
        Context context = e;
        nh6 nh6Var = c;
        if (nh6Var != null) {
            nh6Var.p0(j);
        }
        c = null;
        Handler handler = a;
        handler.removeCallbacks(k);
        handler.removeCallbacks(i);
        nx4 nx4Var = h;
        if (nx4Var != null && context != null) {
            try {
                context.unregisterReceiver(nx4Var);
            } catch (Throwable unused) {
            }
        }
        h = null;
        yi8 yi8Var = f;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        zw5 zw5Var = d;
        d = zw5Var != null ? zw5.a(zw5Var, false, 239) : null;
        if (context != null) {
            c(context, d);
            Handler handler2 = vy9.a;
            vy9.a(context, false);
        }
    }

    public static void c(Context context, zw5 zw5Var) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("widget_state", 0).edit();
        if (zw5Var == null) {
            editorEdit.clear();
        } else {
            editorEdit.putString("id", zw5Var.a).putString("title", zw5Var.b).putString("artist", zw5Var.c).putString("art", zw5Var.d).putLong("pos", zw5Var.f).putLong("dur", zw5Var.g).putBoolean("liked", zw5Var.h);
        }
        editorEdit.apply();
    }

    public static zw5 d(Context context) {
        context.getClass();
        zw5 zw5Var = d;
        if (zw5Var != null) {
            return zw5Var;
        }
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("widget_state", 0);
        String string = sharedPreferences.getString("id", null);
        if (string == null) {
            return null;
        }
        String string2 = sharedPreferences.getString("title", null);
        if (string2 == null) {
            string2 = "";
        }
        String string3 = sharedPreferences.getString("artist", null);
        if (string3 == null) {
            string3 = "";
        }
        zw5 zw5Var2 = new zw5(string, string2, string3, sharedPreferences.getString("art", null), false, sharedPreferences.getLong("pos", 0L), sharedPreferences.getLong("dur", 0L), sharedPreferences.getBoolean("liked", false));
        d = zw5Var2;
        return zw5Var2;
    }

    public static void e() {
        Object tg7Var;
        nh6 nh6Var = c;
        if (nh6Var == null) {
            return;
        }
        try {
            tg7Var = nh6Var.a();
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        fc5 fc5Var = (fc5) tg7Var;
        if (fc5Var == null) {
            d = null;
            Context context = e;
            if (context != null) {
                c(context, null);
                return;
            }
            return;
        }
        wc5 wc5Var = fc5Var.d;
        wc5Var.getClass();
        zw5 zw5Var = d;
        long jLongValue = (wc5Var.J != null ? r5.getInt("duration_sec") : 0) * 1000;
        String str = fc5Var.a;
        str.getClass();
        CharSequence charSequence = wc5Var.a;
        String string = charSequence != null ? charSequence.toString() : null;
        String str2 = string == null ? "" : string;
        CharSequence charSequence2 = wc5Var.b;
        String string2 = charSequence2 != null ? charSequence2.toString() : null;
        String str3 = string2 == null ? "" : string2;
        Uri uri = wc5Var.n;
        String string3 = uri != null ? uri.toString() : null;
        boolean z = nh6Var.h0() || (nh6Var.s() && nh6Var.i() == 2);
        long jK0 = nh6Var.K0();
        if (jK0 < 0) {
            jK0 = 0;
        }
        long duration = nh6Var.getDuration();
        Long lValueOf = Long.valueOf(duration);
        if (duration <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        }
        d = new zw5(str, str2, str3, string3, z, jK0, jLongValue, tt3.o0(zw5Var != null ? zw5Var.a : null, fc5Var.a) ? zw5Var.h : false);
    }

    public static void f() {
        Handler handler = a;
        td2 td2Var = k;
        handler.removeCallbacks(td2Var);
        nh6 nh6Var = c;
        if (nh6Var != null && nh6Var.h0() && g) {
            handler.postDelayed(td2Var, 1000L);
        }
    }

    public static void g(Context context) {
        String str;
        zw5 zw5Var = d;
        if (zw5Var == null || (str = zw5Var.a) == null) {
            return;
        }
        yi8 yi8Var = f;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        f = rr5.Y(b, null, null, new k56(context, str, ek1Var, (byte) 1), 3);
    }
}

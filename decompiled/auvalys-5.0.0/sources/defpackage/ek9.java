package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import com.auvalys.music.feature.update.UpdateService;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ek9 {
    public static final ek9 a = new ek9();
    public static final sj8 b;
    public static final y67 c;
    public static final sj8 d;
    public static final y67 e;
    public static volatile int f;
    public static volatile yi8 g;
    public static volatile long h;
    public static volatile boolean i;
    public static volatile int j;
    public static volatile Intent k;
    public static volatile mk9 l;
    public static volatile String m;
    public static final ConcurrentHashMap n;

    static {
        sj8 sj8VarK = k75.k(tk9.a);
        b = sj8VarK;
        c = s22.k(sj8VarK);
        sj8 sj8VarK2 = k75.k(Boolean.FALSE);
        d = sj8VarK2;
        e = s22.k(sj8VarK2);
        j = -1;
        n = new ConcurrentHashMap();
    }

    public static void a(Context context) {
        g76 g76Var;
        Object tg7Var;
        context.getClass();
        sj8 sj8Var = b;
        zk9 zk9Var = (zk9) sj8Var.getValue();
        if (zk9Var instanceof xk9) {
            xk9 xk9Var = (xk9) zk9Var;
            g76Var = new g76(xk9Var.a, Boolean.valueOf(xk9Var.b));
        } else if (zk9Var instanceof wk9) {
            wk9 wk9Var = (wk9) zk9Var;
            g76Var = new g76(wk9Var.a, Boolean.valueOf(wk9Var.b));
        } else if (zk9Var instanceof rk9) {
            rk9 rk9Var = (rk9) zk9Var;
            g76Var = new g76(rk9Var.a, Boolean.valueOf(rk9Var.b));
        } else {
            if (!(zk9Var instanceof uk9)) {
                return;
            }
            uk9 uk9Var = (uk9) zk9Var;
            g76Var = new g76(uk9Var.a, Boolean.valueOf(uk9Var.b));
        }
        mk9 mk9Var = (mk9) g76Var.X;
        boolean zBooleanValue = ((Boolean) g76Var.Y).booleanValue();
        yi8 yi8Var = g;
        if (yi8Var == null || !yi8Var.d()) {
            if (!b(context)) {
                sj8Var.n(null, new wk9(mk9Var, zBooleanValue));
                return;
            }
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            sj8Var.n(null, new sk9(mk9Var, zBooleanValue, 0L, mk9Var.c, false));
            try {
                applicationContext.startForegroundService(new Intent(applicationContext, (Class<?>) UpdateService.class));
                tg7Var = dj9.a;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            Throwable thA = ug7.a(tg7Var);
            if (thA != null) {
                Log.i("AuvalysUpdate", "progress notification could not start: ".concat(thA.getClass().getSimpleName()));
            }
            g = rr5.Y(y76.D(applicationContext).b, null, null, new r6(applicationContext, mk9Var, zBooleanValue, (ek1) null), 3);
        }
    }

    public static boolean b(Context context) {
        Object tg7Var;
        context.getClass();
        try {
            tg7Var = Boolean.valueOf(context.getPackageManager().canRequestPackageInstalls());
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Object obj = Boolean.FALSE;
        if (tg7Var instanceof tg7) {
            tg7Var = obj;
        }
        return ((Boolean) tg7Var).booleanValue();
    }

    public static void c(Context context) {
        int i2;
        zk9 xk9Var = tk9.a;
        yi8 yi8Var = g;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        g = null;
        zk9 zk9Var = (zk9) b.getValue();
        boolean z = zk9Var instanceof yk9;
        if (z && ((yk9) zk9Var).c && context != null && (i2 = j) >= 0) {
            try {
                context.getPackageManager().getPackageInstaller().abandonSession(i2);
            } catch (Throwable unused) {
            }
        }
        if (z && context != null) {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("update_state", 0);
            sharedPreferences.getClass();
            sharedPreferences.edit().remove("pending_code").remove("session_id").commit();
        }
        j = -1;
        k = null;
        sj8 sj8Var = b;
        if (zk9Var instanceof xk9) {
            if (((xk9) zk9Var).b) {
                xk9Var = zk9Var;
            }
        } else if (zk9Var instanceof wk9) {
            wk9 wk9Var = (wk9) zk9Var;
            if (g(wk9Var.a, wk9Var.b, true)) {
                xk9Var = new xk9(wk9Var.a, true);
            }
        } else if (zk9Var instanceof sk9) {
            sk9 sk9Var = (sk9) zk9Var;
            if (sk9Var.b) {
                xk9Var = new xk9(sk9Var.a, true);
            }
        } else if (z) {
            yk9 yk9Var = (yk9) zk9Var;
            if (yk9Var.b) {
                xk9Var = new xk9(yk9Var.a, true);
            }
        } else if (zk9Var instanceof rk9) {
            rk9 rk9Var = (rk9) zk9Var;
            if (rk9Var.b) {
                xk9Var = new xk9(rk9Var.a, true);
            }
        } else if (zk9Var instanceof uk9) {
            uk9 uk9Var = (uk9) zk9Var;
            if (uk9Var.b) {
                xk9Var = new xk9(uk9Var.a, true);
            }
        } else if (zk9Var instanceof vk9) {
            vk9 vk9Var = (vk9) zk9Var;
            if (vk9Var.b) {
                xk9Var = new xk9(vk9Var.a, true);
            }
        } else if (!tt3.o0(zk9Var, xk9Var)) {
            k91.d();
            return;
        }
        sj8Var.getClass();
        sj8Var.n(null, xk9Var);
    }

    public static void d(Context context) {
        context.getClass();
        sj8 sj8Var = d;
        if (((Boolean) sj8Var.getValue()).booleanValue()) {
            return;
        }
        sj8Var.n(null, Boolean.TRUE);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        rr5.Y(y76.D(applicationContext).b, null, null, new bk9(applicationContext, null, (byte) 0), 3);
    }

    public static long e(Context context) {
        Object tg7Var;
        try {
            tg7Var = Long.valueOf(Build.VERSION.SDK_INT >= 28 ? context.getPackageManager().getPackageInfo(context.getPackageName(), 0).getLongVersionCode() : r2.versionCode);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = 500L;
        }
        return ((Number) tg7Var).longValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(Context context, mk9 mk9Var, long j2) {
        long j3;
        sj8 sj8Var;
        Object value;
        Object xk9Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        gd7 gd7Var = qk9.a;
        mk9Var.getClass();
        long j4 = mk9Var.f;
        long j5 = mk9Var.a;
        boolean z = false;
        if (j5 <= j2 || j4 <= j2) {
            j3 = 0;
        } else {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("update_state", 0);
            sharedPreferences.getClass();
            if (sharedPreferences.getLong("forced_min", -1L) == j4) {
                j3 = sharedPreferences.getLong("forced_since", 0L);
                if (j3 <= 0) {
                    sharedPreferences.edit().putLong("forced_min", j4).putLong("forced_since", jCurrentTimeMillis).apply();
                    j3 = jCurrentTimeMillis;
                }
            }
        }
        Integer num = (Integer) n.get(Long.valueOf(j5));
        int iIntValue = num != null ? num.intValue() : 0;
        if (j5 > j2 && j4 > j2) {
            if (j3 > 0) {
                long j6 = jCurrentTimeMillis - j3;
                if (0 <= j6 && j6 < 2592000000L) {
                    if (iIntValue < 2) {
                        z = true;
                    }
                }
            }
        }
        do {
            sj8Var = b;
            value = sj8Var.getValue();
            xk9Var = (zk9) value;
            if (tt3.o0(xk9Var, tk9.a) || (xk9Var instanceof xk9)) {
                xk9Var = new xk9(mk9Var, z);
            }
        } while (!sj8Var.l(value, xk9Var));
    }

    public static boolean g(mk9 mk9Var, boolean z, boolean z2) {
        int iIntValue;
        if (z) {
            ConcurrentHashMap concurrentHashMap = n;
            if (z2) {
                Long lValueOf = Long.valueOf(mk9Var.a);
                ck9 ck9Var = ck9.l0;
                Integer num = (Integer) concurrentHashMap.merge(lValueOf, 1, new fu((byte) 18));
                iIntValue = num != null ? num.intValue() : 1;
            } else {
                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(mk9Var.a));
                iIntValue = num2 != null ? num2.intValue() : 0;
            }
            gd7 gd7Var = qk9.a;
            if (iIntValue < 2) {
                return true;
            }
        }
        return false;
    }

    public static File h(Context context) {
        return new File(context.getCacheDir(), "updates");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e9, code lost:
    
        if (r0 == r10) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Context context, mk9 mk9Var, boolean z, File file, fk1 fk1Var) {
        dk9 dk9Var;
        Object obj;
        Context context2;
        Object obj2;
        File file2;
        ht6 ht6Var;
        mk9 mk9Var2 = mk9Var;
        dj9 dj9Var = dj9.a;
        if (fk1Var instanceof dk9) {
            dk9Var = (dk9) fk1Var;
            int i2 = dk9Var.n0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dk9Var.n0 = i2 - Integer.MIN_VALUE;
            } else {
                dk9Var = new dk9(this, fk1Var);
            }
        }
        dk9 dk9Var2 = dk9Var;
        Object objX0 = dk9Var2.l0;
        jm1 jm1Var = jm1.X;
        boolean z2 = dk9Var2.n0;
        ek1 ek1Var = null;
        try {
            if (z2 == 0) {
                x32.R(objX0);
                sj8 sj8Var = b;
                yk9 yk9Var = new yk9(mk9Var2, z, false);
                sj8Var.getClass();
                sj8Var.n(null, yk9Var);
                PackageManager packageManager = context.getPackageManager();
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                context2 = context;
                h71 h71Var = new h71(file, mk9Var2, context2, packageManager, null, (byte) 17);
                dk9Var2.h0 = context2;
                dk9Var2.i0 = mk9Var2;
                dk9Var2.j0 = file;
                dk9Var2.k0 = z;
                dk9Var2.n0 = 1;
                Object objX02 = rr5.x0(mw1Var, h71Var, dk9Var2);
                if (objX02 != jm1Var) {
                    obj2 = objX02;
                    file2 = file;
                    z2 = z;
                }
                return jm1Var;
            }
            if (z2 != 1) {
                if (z2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                boolean z3 = dk9Var2.k0;
                mk9Var2 = dk9Var2.i0;
                x32.R(objX0);
                obj = null;
                z2 = z3;
                j = ((Number) objX0).intValue();
                sj8 sj8Var2 = b;
                yk9 yk9Var2 = new yk9(mk9Var2, z2, true);
                sj8Var2.getClass();
                sj8Var2.n(obj, yk9Var2);
                return dj9Var;
            }
            boolean z4 = dk9Var2.k0;
            File file3 = dk9Var2.j0;
            mk9 mk9Var3 = dk9Var2.i0;
            Context context3 = dk9Var2.h0;
            x32.R(objX0);
            obj2 = objX0;
            file2 = file3;
            mk9Var2 = mk9Var3;
            context2 = context3;
            z2 = z4;
            lp9 lp9Var = (lp9) obj2;
            if (lp9Var != null) {
                Log.w("AuvalysUpdate", "update file refused: " + lp9Var);
                file2.delete();
                sj8 sj8Var3 = b;
                vk9 vk9Var = new vk9(mk9Var2, g(mk9Var2, z2, true));
                sj8Var3.getClass();
                sj8Var3.n(null, vk9Var);
                return dj9Var;
            }
            px1 px1Var2 = w32.a;
            mw1 mw1Var2 = mw1.Z;
            mk9 mk9Var4 = mk9Var2;
            try {
                ht6Var = new ht6(context2, file2, mk9Var4, ek1Var, (byte) 22);
                obj = null;
            } catch (Exception e2) {
                e = e2;
                mk9Var2 = mk9Var4;
                obj = null;
                Log.w("AuvalysUpdate", "install session failed: ".concat(e.getClass().getSimpleName()));
                sj8 sj8Var4 = b;
                uk9 uk9Var = new uk9(mk9Var2, g(mk9Var2, z2, true), !(e instanceof SecurityException) ? xr3.Y : xr3.l0, true);
                sj8Var4.getClass();
                sj8Var4.n(obj, uk9Var);
                return dj9Var;
            }
            try {
                dk9Var2.h0 = null;
                dk9Var2.i0 = mk9Var2;
                dk9Var2.j0 = null;
                dk9Var2.k0 = z2;
                dk9Var2.n0 = 2;
                objX0 = rr5.x0(mw1Var2, ht6Var, dk9Var2);
                z2 = z2;
            } catch (Exception e3) {
                e = e3;
                Log.w("AuvalysUpdate", "install session failed: ".concat(e.getClass().getSimpleName()));
                sj8 sj8Var42 = b;
                uk9 uk9Var2 = new uk9(mk9Var2, g(mk9Var2, z2, true), !(e instanceof SecurityException) ? xr3.Y : xr3.l0, true);
                sj8Var42.getClass();
                sj8Var42.n(obj, uk9Var2);
                return dj9Var;
            }
        } catch (Exception e4) {
            e = e4;
            obj = null;
        }
    }
}

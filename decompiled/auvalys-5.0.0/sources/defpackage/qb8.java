package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qb8 {
    public static volatile b58 b;
    public static volatile boolean f;
    public static final qb8 a = new qb8();
    public static final pb8 c = new pb8();
    public static volatile boolean d = true;
    public static volatile int e = 1024;

    public static Long b(String str) {
        Object tg7Var;
        str.getClass();
        b58 b58Var = b;
        if (b58Var == null) {
            return null;
        }
        String strF = f(str);
        try {
            long jA = fj1.a(b58Var.g(strF));
            tg7Var = (jA <= 0 || !b58Var.i(strF, jA)) ? null : Long.valueOf(jA);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        return (Long) (tg7Var instanceof tg7 ? null : tg7Var);
    }

    public static Long c(String str, String str2) {
        Object tg7Var;
        str.getClass();
        b58 b58Var = b;
        if (b58Var == null) {
            return null;
        }
        String strG = g(str, str2);
        try {
            long jA = fj1.a(b58Var.g(strG));
            tg7Var = (jA <= 0 || !b58Var.i(strG, jA)) ? null : Long.valueOf(jA);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        return (Long) (tg7Var instanceof tg7 ? null : tg7Var);
    }

    public static boolean e() {
        return d && e != 0;
    }

    public static String f(String str) {
        str.getClass();
        List list = md8.a;
        return "auvalys://song/".concat(str);
    }

    public static String g(String str, String str2) {
        str.getClass();
        String strF = f(str);
        return str2 == null ? strF : u06.n(strF, "#", str2);
    }

    public static void i(Context context) {
        context.getClass();
        if (f) {
            return;
        }
        f = true;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        bq bqVarD = y76.D(applicationContext);
        ck1 ck1Var = bqVarD.b;
        px1 px1Var = w32.a;
        mw1 mw1Var = mw1.Z;
        ek1 ek1Var = null;
        rr5.Y(ck1Var, mw1Var, null, new d48(bqVarD, ek1Var, (byte) 3), 2);
        rr5.Y(bqVarD.b, mw1Var, null, new u52(bqVarD, context, ek1Var, (byte) 2), 2);
    }

    public final void a(Context context) {
        Object tg7Var;
        Object tg7Var2;
        HashSet hashSet;
        context.getClass();
        try {
            tg7Var = d(context);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        b58 b58Var = (b58) tg7Var;
        if (b58Var == null) {
            return;
        }
        try {
            synchronized (b58Var) {
                hashSet = new HashSet(((HashMap) b58Var.c.a).keySet());
            }
            for (Object obj : i81.s1(hashSet)) {
                obj.getClass();
                b58Var.l((String) obj);
            }
            tg7Var2 = dj9.a;
        } catch (Throwable th2) {
            tg7Var2 = new tg7(th2);
        }
        Throwable thA = ug7.a(tg7Var2);
        if (thA != null) {
            Log.w("AuvalysCache", "clearing cache failed", thA);
        }
    }

    public final b58 d(Context context) {
        b58 b58Var;
        context.getClass();
        b58 b58Var2 = b;
        if (b58Var2 != null) {
            return b58Var2;
        }
        synchronized (this) {
            b58Var = b;
            if (b58Var == null) {
                b58Var = new b58(new File(context.getApplicationContext().getCacheDir(), "audio"), c, new zi8(context.getApplicationContext().getApplicationContext(), "exoplayer_internal.db", null, 1));
                b = b58Var;
                i(context);
            }
        }
        return b58Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(Context context, String str) {
        Object tg7Var;
        context.getClass();
        str.getClass();
        b58 b58VarD = b;
        if (b58VarD == null) {
            if (!new File(context.getCacheDir(), "audio").exists()) {
                return;
            } else {
                b58VarD = d(context);
            }
        }
        List listY = r55.Y(f(str));
        dg2 dg2Var = fa3.j0;
        ArrayList arrayList = new ArrayList(j81.r0(dg2Var, 10));
        int i = 0;
        u1 u1Var = new u1(dg2Var, 0 == true ? 1 : 0);
        while (u1Var.hasNext()) {
            arrayList.add(g(str, ((fa3) u1Var.next()).c()));
        }
        ArrayList arrayListB1 = i81.b1(listY, arrayList);
        int size = arrayListB1.size();
        while (i < size) {
            Object obj = arrayListB1.get(i);
            i++;
            try {
                b58VarD.l((String) obj);
                tg7Var = dj9.a;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            Throwable thA = ug7.a(tg7Var);
            if (thA != null) {
                wl1.A("removing ", str, " from cache failed", "AuvalysCache", thA);
            }
        }
    }
}

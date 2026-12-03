package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class wl1 implements rj0 {
    public static final /* synthetic */ int[] X = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14};

    public static void A(String str, String str2, String str3, String str4, Throwable th) {
        Log.w(str4, str + str2 + str3, th);
    }

    public static float B(float f, float f2, float f3, float f4) {
        return ((f - f2) / f3) + f4;
    }

    public static float C(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) / f4;
    }

    public static /* synthetic */ int D(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] E(int i) {
        int[] iArr = new int[i];
        System.arraycopy(X, 0, iArr, 0, i);
        return iArr;
    }

    public static /* synthetic */ boolean a(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static float b(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static int c(long j, int i, int i2) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static id1 d(Object obj) {
        x32.R(obj);
        return new id1();
    }

    public static id1 e(String str) {
        gq3.c(str);
        return new id1();
    }

    public static hl3 f(hl3 hl3Var, String str) {
        return di3.a(str, new qy(hl3Var, (byte) 0));
    }

    public static hl3 g(String str, String str2) {
        return di3.a(str2, new ry(str, (byte) 0));
    }

    public static ll5 h(il5 il5Var, float f, b33 b33Var, il5 il5Var2, float f2) {
        d6.j(b33Var, l68.h(il5Var, f));
        return l68.f(il5Var2, f2);
    }

    public static a86 i(float f, b33 b33Var) {
        a86 a86Var = new a86(f);
        b33Var.k0(a86Var);
        return a86Var;
    }

    public static Double j(long j, long j2, xa2 xa2Var) {
        return Double.valueOf(ta2.i(o32.c0(j - j2, xa2Var)));
    }

    public static String k(float f, int i, b33 b33Var, b33 b33Var2, il5 il5Var) {
        d6.j(b33Var, l68.h(il5Var, f));
        return un9.i(i, b33Var2);
    }

    public static String l(String str, int i, String str2, int i2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    public static String m(String str, qx8 qx8Var, String str2, qx8 qx8Var2) {
        return str + qx8Var + str2 + qx8Var2;
    }

    public static String n(String str, String str2) {
        return str + str2;
    }

    public static StringBuilder p(String str, float f, String str2, float f2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(f);
        sb.append(str2);
        sb.append(f2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder q(String str, String str2, String str3, long j) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(j);
        return sb;
    }

    public static LinkedHashSet r(LinkedHashMap linkedHashMap, String str, nx8 nx8Var) {
        linkedHashMap.put(str, nx8Var);
        return new LinkedHashSet();
    }

    public static void s(int i, int i2, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
    }

    public static void t(eq eqVar, long j) {
        eqVar.z().q();
        eqVar.R(j);
    }

    public static void u(ed1 ed1Var, String str) {
        ed1Var.q0(new m00(str));
    }

    public static void v(b33 b33Var, boolean z, il5 il5Var, float f, b33 b33Var2) {
        b33Var.q(z);
        d6.j(b33Var2, l68.h(il5Var, f));
    }

    public static void w(nz7 nz7Var, int i, Integer num, int i2, Integer num2) {
        nz7Var.getClass();
        nz7Var.b(i, num);
        nz7Var.b(i2, num2);
    }

    public static void x(Context context, int i, Boolean bool) {
        String string = context.getString(i);
        string.getClass();
        jb9.b(string, bool);
    }

    public static /* synthetic */ void y(Object obj) throws Exception {
        boolean zIsTerminated;
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (!(obj instanceof ExecutorService)) {
            if (obj instanceof TypedArray) {
                ((TypedArray) obj).recycle();
                return;
            }
            if (obj instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) obj).release();
                return;
            } else if (obj instanceof MediaDrm) {
                ((MediaDrm) obj).release();
                return;
            } else {
                w57.a();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) obj;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static void z(String str, int i, String str2) {
        r55.p0(str2, str + i);
    }
}

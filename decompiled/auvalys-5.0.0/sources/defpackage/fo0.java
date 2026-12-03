package defpackage;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.materialkolor.ktx.DynamicColorKt;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class fo0 {
    public static void A(String str, String str2, String str3, String str4) {
        Log.d(str4, str + str2 + str3);
    }

    public static void B(String str, String str2, String str3, String str4, String str5) {
        Log.w(str5, str + str2 + str3 + str4);
    }

    public static void C(float f, int i, b33 b33Var, b33 b33Var2, il5 il5Var) {
        b33Var.b0(i);
        d6.j(b33Var2, l68.h(il5Var, f));
    }

    public static /* synthetic */ String D(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "CLOSED" : "CLOSING" : "OPEN" : "OPENING" : "PENDING_OPEN";
    }

    public static boolean a(int i, int i2, int i3) {
        switch (i) {
            case 1:
                if (((i2 + i3) & 1) == 0) {
                }
                break;
            case 2:
                if ((i2 & 1) == 0) {
                }
                break;
            case 3:
                if (i3 % 3 == 0) {
                }
                break;
            case 4:
                if ((i2 + i3) % 3 == 0) {
                }
                break;
            case 5:
                if ((((i3 / 3) + (i2 / 2)) & 1) == 0) {
                }
                break;
            case 6:
                if ((i2 * i3) % 6 == 0) {
                }
                break;
            case 7:
                if ((i2 * i3) % 6 < 3) {
                }
                break;
            default:
                if (((((i2 * i3) % 3) + i2 + i3) & 1) == 0) {
                }
                break;
        }
        return true;
    }

    public static /* synthetic */ byte b(int i) {
        switch (i) {
            case 1:
                return (byte) 0;
            case 2:
                return (byte) 1;
            case 3:
                return (byte) 2;
            case 4:
                return (byte) 3;
            case 5:
                return (byte) 4;
            case 6:
                return (byte) 5;
            case 7:
                return (byte) 6;
            case 8:
                return (byte) 7;
            case 9:
                return (byte) 8;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return (byte) 9;
            case DictionaryEntry.READING /* 11 */:
                return (byte) 10;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return (byte) 11;
            case 13:
                return (byte) 12;
            case 14:
                return (byte) 13;
            default:
                throw null;
        }
    }

    public static double c(double d, double d2, double d3, double d4) {
        return (d3 - (d * d2)) / d4;
    }

    public static int d(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static int e(int i, int i2, int i3, int i4) {
        return (i * i2) + i3 + i4;
    }

    public static int f(int i, int i2, List list) {
        return (list.hashCode() + i) * i2;
    }

    public static long g(hb2 hb2Var, ib2 ib2Var, zb2 zb2Var) {
        return DynamicColorKt.getColor(hb2Var.a().b().b(ib2Var).a(), zb2Var);
    }

    public static aq5 h(b33 b33Var) {
        aq5 aq5Var = new aq5();
        b33Var.k0(aq5Var);
        return aq5Var;
    }

    public static b86 i(int i, b33 b33Var) {
        b86 b86Var = new b86(i);
        b33Var.k0(b86Var);
        return b86Var;
    }

    public static b07 j(ir1 ir1Var, kr1 kr1Var, int i) {
        return d52.a(new jr1(ir1Var, kr1Var, i, (byte) 0));
    }

    public static b07 k(rr1 rr1Var, int i) {
        return d52.a(new qr1(rr1Var, i));
    }

    public static Object l(b33 b33Var, int i, oe9 oe9Var) {
        b33Var.b0(i);
        b33Var.q(false);
        return oe9Var.c();
    }

    public static Object m(b33 b33Var, int i, boolean z, oe9 oe9Var) {
        b33Var.b0(i);
        b33Var.q(z);
        return oe9Var.c();
    }

    public static String n(float f, int i, b33 b33Var, b33 b33Var2, il5 il5Var) {
        d6.j(b33Var, l68.o(il5Var, f));
        return un9.i(i, b33Var2);
    }

    public static String o(int i, String str) {
        return i + str;
    }

    public static String p(long j, String str, String str2) {
        return str + j + str2;
    }

    public static String q(List list, StringBuilder sb, String str) {
        op8.c(list.size(), sb);
        sb.append(str);
        return sb.toString();
    }

    public static String r(Locale locale, String str, Locale locale2) {
        locale.getClass();
        String lowerCase = str.toLowerCase(locale2);
        lowerCase.getClass();
        return lowerCase;
    }

    public static void s(float f, int i, b33 b33Var, b33 b33Var2, il5 il5Var) {
        b33Var.b0(i);
        d6.j(b33Var2, l68.o(il5Var, f));
    }

    public static void t(int i, b33 b33Var, ne1 ne1Var, b33 b33Var2) {
        nl8.B(b33Var, ne1Var, Integer.valueOf(i));
        nl8.y(b33Var2);
    }

    public static void u(int i, HashMap map, String str, int i2, String str2) {
        map.put(str, Integer.valueOf(i));
        map.put(str2, Integer.valueOf(i2));
    }

    public static void v(ix2 ix2Var, vc9 vc9Var) {
        vc9Var.g(new jx2(ix2Var));
    }

    public static void w(b33 b33Var, boolean z, il5 il5Var, float f, b33 b33Var2) {
        b33Var.q(z);
        d6.j(b33Var2, l68.o(il5Var, f));
    }

    public static void x(w86 w86Var, float f, float f2, float f3, float f4) {
        w86Var.f(f);
        w86Var.j(f2, f3);
        w86Var.f(f4);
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

    public static void z(String str, String str2, String str3) {
        r55.p0(str3, str + str2);
    }
}

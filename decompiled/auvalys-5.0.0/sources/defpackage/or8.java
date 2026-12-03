package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class or8 {
    public static long a;
    public static Method b;
    public static Method c;
    public static hl3 d;

    public static final long a(int i, int i2) {
        if (i < 0 || i2 < 0) {
            hq3.a("start and end cannot be negative. [start: " + i + ", end: " + i2 + "]");
        }
        long j = (i2 & 4294967295L) | (i << 32);
        int i3 = q79.c;
        return j;
    }

    public static final long b(int i, long j) {
        int i2 = q79.c;
        int i3 = (int) (j >> 32);
        int i4 = i3 < 0 ? 0 : i3;
        if (i4 > i) {
            i4 = i;
        }
        int i5 = (int) (4294967295L & j);
        int i6 = i5 >= 0 ? i5 : 0;
        if (i6 <= i) {
            i = i6;
        }
        return (i4 == i3 && i == i5) ? j : a(i4, i);
    }

    public static File c(Context context) {
        return new File(context.getFilesDir(), "temu");
    }

    public static final boolean d(long j, long j2) {
        return j == j2;
    }

    public static String e(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    public static final hl3 f() {
        hl3 hl3Var = d;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("AutoMirrored.Rounded.VolumeOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(3.63f, 3.63f);
        w86VarD.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarD.h(7.29f, 8.7f);
        w86VarD.h(7.0f, 9.0f);
        w86VarD.h(4.0f, 9.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(4.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(3.0f);
        w86VarD.i(3.29f, 3.29f);
        w86VarD.e(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
        w86VarD.n(-4.17f);
        w86VarD.i(4.18f, 4.18f);
        w86VarD.e(-0.49f, 0.37f, -1.02f, 0.68f, -1.6f, 0.91f);
        w86VarD.e(-0.36f, 0.15f, -0.58f, 0.53f, -0.58f, 0.92f);
        w86VarD.e(0.0f, 0.72f, 0.73f, 1.18f, 1.39f, 0.91f);
        w86VarD.e(0.8f, -0.33f, 1.55f, -0.77f, 2.22f, -1.31f);
        w86VarD.i(1.34f, 1.34f);
        w86VarD.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarD.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86VarD.h(5.05f, 3.63f);
        w86VarD.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.42f, 0.0f);
        w86VarD.c();
        w86VarD.j(19.0f, 12.0f);
        w86VarD.e(0.0f, 0.82f, -0.15f, 1.61f, -0.41f, 2.34f);
        w86VarD.i(1.53f, 1.53f);
        w86VarD.e(0.56f, -1.17f, 0.88f, -2.48f, 0.88f, -3.87f);
        w86VarD.e(0.0f, -3.83f, -2.4f, -7.11f, -5.78f, -8.4f);
        w86VarD.e(-0.59f, -0.23f, -1.22f, 0.23f, -1.22f, 0.86f);
        w86VarD.n(0.19f);
        w86VarD.e(0.0f, 0.38f, 0.25f, 0.71f, 0.61f, 0.85f);
        w86VarD.d(17.18f, 6.54f, 19.0f, 9.06f, 19.0f, 12.0f);
        w86VarD.c();
        w86VarD.j(10.29f, 5.71f);
        w86VarD.i(-0.17f, 0.17f);
        w86VarD.h(12.0f, 7.76f);
        w86VarD.h(12.0f, 6.41f);
        w86VarD.e(0.0f, -0.89f, -1.08f, -1.33f, -1.71f, -0.7f);
        w86VarD.c();
        w86VarD.j(16.5f, 12.0f);
        w86VarD.e(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        w86VarD.n(1.79f);
        w86VarD.i(2.48f, 2.48f);
        w86VarD.e(0.01f, -0.08f, 0.02f, -0.16f, 0.02f, -0.24f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        d = hl3VarD;
        return hl3VarD;
    }

    public static void g(String str, Exception exc) throws Throwable {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = ((InvocationTargetException) exc).getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw cause;
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static final boolean h() throws Throwable {
        if (Build.VERSION.SDK_INT >= 29) {
            return fq.e();
        }
        try {
            Method method = b;
            if (method == null) {
                a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                method = Trace.class.getMethod("isTagEnabled", Long.TYPE);
                b = method;
            }
            if (method == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Object objInvoke = method.invoke(null, Long.valueOf(a));
            objInvoke.getClass();
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e) {
            g("isTagEnabled", e);
            return false;
        }
    }

    public static boolean i(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static boolean j(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static g76 k(Context context, String str) {
        String strR;
        String string;
        context.getClass();
        str.getClass();
        String str2 = null;
        if (!z09.b.d(str) || (strR = t.r(new File(c(context), u06.n("t_", str, ".json")))) == null) {
            return null;
        }
        String strR2 = t.r(new File(c(context), u06.n("t_", str, ".etag")));
        if (strR2 != null && (string = rp8.D0(strR2).toString()) != null && string.length() > 0) {
            str2 = string;
        }
        return new g76(strR, str2);
    }

    public static void l(bz bzVar, bz bzVar2, short[] sArr, int i, int i2) {
        int i3 = i2 - 1;
        int i4 = 0;
        int i5 = 0;
        int iB = 0;
        while (true) {
            if (i5 >= i3) {
                break;
            }
            int i6 = i + i5;
            short s = sArr[i6];
            int iH0 = sd0.h0(iB, s, s);
            short s2 = sArr[i6 + 1];
            iB = sd0.h0(iH0, s2, s2);
            if (iB < 0) {
                iB = (int) (sd0.b(iB) >> 2);
                i5 += 2;
                i4 = 2;
                break;
            }
            i5 += 2;
        }
        while (i5 < i3) {
            int i7 = i + i5;
            short s3 = sArr[i7];
            short s4 = sArr[i7 + 1];
            iB = (int) sd0.b(iB + (sd0.b(sd0.h0(s3 * s3, s4, s4)) >> i4));
            if (iB < 0) {
                iB = (int) (sd0.b(iB) >> 2);
                i4 += 2;
            }
            i5 += 2;
        }
        if (i5 == i3) {
            short s5 = sArr[i + i5];
            iB = (int) sd0.b(iB + (sd0.b(s5 * s5) >> i4));
        }
        if (((-1073741824) & iB) != 0) {
            iB = (int) (sd0.b(iB) >> 2);
            i4 += 2;
        }
        bzVar2.a = i4;
        bzVar.a = iB;
    }

    public static final yh9 m(String str) {
        int i;
        y76.q(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        int iDivideUnsigned = 119304647;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                if (iDivideUnsigned != 119304647) {
                    return null;
                }
                iDivideUnsigned = Integer.divideUnsigned(-1, 10);
                if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                    return null;
                }
            }
            int i3 = i2 * 10;
            int i4 = iDigit + i3;
            if (Integer.compareUnsigned(i4, i3) < 0) {
                return null;
            }
            i++;
            i2 = i4;
        }
        return new yh9(i2);
    }

    public static final di9 n(String str) {
        str.getClass();
        y76.q(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                if (jDivideUnsigned != 512409557603043100L) {
                    return null;
                }
                jDivideUnsigned = Long.divideUnsigned(-1L, 10L);
                if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                    return null;
                }
            }
            long j2 = j * 10;
            long j3 = (iDigit & 4294967295L) + j2;
            if (Long.compareUnsigned(j3, j2) < 0) {
                return null;
            }
            i++;
            j = j3;
        }
        return new di9(j);
    }

    public static String o(String str) {
        String str2 = str.length() <= 127 ? str : null;
        return str2 == null ? str.substring(0, 127) : str2;
    }
}

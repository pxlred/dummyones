package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class zn9 {
    public static final byte[] a;
    public static final i93 b = d6.T(new String[0]);
    public static final t77 c;
    public static final i26 d;
    public static final TimeZone e;
    public static final gd7 f;
    public static final String g;

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f4, code lost:
    
        continue;
     */
    static {
        byte[] bArr = new byte[0];
        a = bArr;
        tf0 tf0Var = new tf0();
        tf0Var.g0(0, bArr);
        c = new t77(null, 0L, tf0Var, (byte) 1);
        c(0L, 0L, 0L);
        ci0 ci0Var = ci0.h0;
        ci0[] ci0VarArr = {zh0.d("efbbbf"), zh0.d("feff"), zh0.d("fffe"), zh0.d("0000ffff"), zh0.d("ffff0000")};
        ArrayList arrayList = new ArrayList(new ct(ci0VarArr, false));
        m81.t0(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(-1);
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < 5) {
            arrayList2.set(r55.z(arrayList, ci0VarArr[i2]), Integer.valueOf(i3));
            i2++;
            i3++;
        }
        if (((ci0) arrayList.get(0)).d() <= 0) {
            qi0.n("the empty byte string is not a supported option");
            return;
        }
        int i4 = 0;
        while (i4 < arrayList.size()) {
            ci0 ci0Var2 = (ci0) arrayList.get(i4);
            int i5 = i4 + 1;
            int i6 = i5;
            while (i6 < arrayList.size()) {
                ci0 ci0Var3 = (ci0) arrayList.get(i6);
                ci0Var3.getClass();
                ci0Var2.getClass();
                if (ci0Var3.m(0, ci0Var2, ci0Var2.d())) {
                    if (ci0Var3.d() == ci0Var2.d()) {
                        w57.o("duplicate option: ", ci0Var3);
                        return;
                    } else if (((Number) arrayList2.get(i6)).intValue() > ((Number) arrayList2.get(i4)).intValue()) {
                        arrayList.remove(i6);
                        ((Number) arrayList2.remove(i6)).intValue();
                    } else {
                        i6++;
                    }
                }
            }
            i4 = i5;
        }
        tf0 tf0Var2 = new tf0();
        y32.o(0L, tf0Var2, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i7 = (int) (tf0Var2.Y / 4);
        int[] iArr = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            iArr[i8] = tf0Var2.readInt();
        }
        d = new i26((ci0[]) Arrays.copyOf(ci0VarArr, 5), iArr);
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        timeZone.getClass();
        e = timeZone;
        f = new gd7("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        g = rp8.n0(rp8.m0(sy5.class.getName(), "okhttp3."), "Client");
    }

    public static final boolean a(zg3 zg3Var, zg3 zg3Var2) {
        zg3Var.getClass();
        return tt3.o0(zg3Var.d, zg3Var2.d) && zg3Var.e == zg3Var2.e && tt3.o0(zg3Var.a, zg3Var2.a);
    }

    public static final int b(String str, long j, TimeUnit timeUnit) {
        if (j < 0) {
            w57.d(str.concat(" < 0"));
            return 0;
        }
        if (timeUnit == null) {
            qi0.p("unit == null");
            return 0;
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            qi0.m(str.concat(" too large."));
            return 0;
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        qi0.m(str.concat(" too small."));
        return 0;
    }

    public static final void c(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) throws IOException {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) throws IOException {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!tt3.o0(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(int i, int i2, String str, String str2) {
        str.getClass();
        while (i < i2) {
            if (rp8.S(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int g(String str, char c2, int i, int i2) {
        str.getClass();
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static /* synthetic */ int h(String str, char c2, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return g(str, c2, i, i2);
    }

    public static final String i(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0034, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean j(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                String str = strArr[i];
                int i2 = 0;
                while (true) {
                    if (i2 < strArr2.length) {
                        int i3 = i2 + 1;
                        try {
                            if (comparator.compare(str, strArr2[i2]) == 0) {
                                return true;
                            }
                            i2 = i3;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            w57.n(e2.getMessage());
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final long k(kg7 kg7Var) {
        String strA = kg7Var.j0.a("Content-Length");
        if (strA == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List l(Object... objArr) {
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(r55.Z(Arrays.copyOf(objArr2, objArr2.length)));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int m(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (tt3.s0(cCharAt, 31) <= 0 || tt3.s0(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int n(int i, int i2, String str) {
        str.getClass();
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int o(int i, int i2, String str) {
        str.getClass();
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    public static final String[] p(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean q(String str) {
        str.getClass();
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int r(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final Charset s(lg0 lg0Var, Charset charset) {
        lg0Var.getClass();
        charset.getClass();
        int iV = lg0Var.v(d);
        if (iV == -1) {
            return charset;
        }
        if (iV == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            charset2.getClass();
            return charset2;
        }
        if (iV == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            charset3.getClass();
            return charset3;
        }
        if (iV == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            charset4.getClass();
            return charset4;
        }
        if (iV == 3) {
            Charset charset5 = cx0.a;
            Charset charset6 = cx0.e;
            if (charset6 != null) {
                return charset6;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            charsetForName.getClass();
            cx0.e = charsetForName;
            return charsetForName;
        }
        if (iV != 4) {
            throw new AssertionError();
        }
        Charset charset7 = cx0.a;
        Charset charset8 = cx0.d;
        if (charset8 != null) {
            return charset8;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        charsetForName2.getClass();
        cx0.d = charsetForName2;
        return charsetForName2;
    }

    public static final int t(lg0 lg0Var) {
        return (lg0Var.readByte() & 255) | ((lg0Var.readByte() & 255) << 16) | ((lg0Var.readByte() & 255) << 8);
    }

    public static final boolean u(zd8 zd8Var, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jC = zd8Var.f().e() ? zd8Var.f().c() - jNanoTime : Long.MAX_VALUE;
        zd8Var.f().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            tf0 tf0Var = new tf0();
            while (zd8Var.M(tf0Var, 8192L) != -1) {
                tf0Var.skip(tf0Var.Y);
            }
            if (jC == Long.MAX_VALUE) {
                zd8Var.f().a();
                return true;
            }
            zd8Var.f().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                zd8Var.f().a();
                return false;
            }
            zd8Var.f().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                zd8Var.f().a();
            } else {
                zd8Var.f().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final i93 v(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h93 h93Var = (h93) it.next();
            ci0 ci0Var = h93Var.a;
            ci0 ci0Var2 = h93Var.b;
            String strQ = ci0Var.q();
            String strQ2 = ci0Var2.q();
            arrayList.add(strQ);
            arrayList.add(rp8.D0(strQ2).toString());
        }
        return new i93((String[]) arrayList.toArray(new String[0]));
    }

    public static final String w(zg3 zg3Var, boolean z) {
        zg3Var.getClass();
        int i = zg3Var.e;
        String strF = zg3Var.d;
        if (rp8.R(strF, ":", false)) {
            strF = yf9.f(']', "[", strF);
        }
        if (!z) {
            String str = zg3Var.a;
            str.getClass();
            if (i == (str.equals("http") ? 80 : str.equals("https") ? 443 : -1)) {
                return strF;
            }
        }
        return strF + ':' + i;
    }

    public static final List x(List list) {
        list.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int y(int i, String str) throws NumberFormatException {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}

package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class zh0 implements yl1, u31, lj1, e43, f43 {
    public final /* synthetic */ byte X;

    public zh0(String str, float f, float f2) {
        this.X = (byte) 9;
        str.getClass();
        if (f <= f2) {
            return;
        }
        qi0.n("min must be less than or equal to max");
        throw null;
    }

    public static ci0 d(String str) {
        if (str.length() % 2 != 0) {
            qi0.m("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (k75.E(str.charAt(i2 + 1)) + (k75.E(str.charAt(i2)) << 4));
        }
        return new ci0(bArr);
    }

    public static byte[] f(fm3 fm3Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(fm3Var.size());
        Iterator<E> it = fm3Var.iterator();
        while (it.hasNext()) {
            kq1 kq1Var = (kq1) it.next();
            Bundle bundleB = kq1Var.b();
            Bitmap bitmap = kq1Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                w02.L(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                bundleB.putByteArray(kq1.x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(bundleB);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    public static ci0 g(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(cx0.a);
        bytes.getClass();
        ci0 ci0Var = new ci0(bytes);
        ci0Var.Z = str;
        return ci0Var;
    }

    public static mo1 h(String str) {
        String string = rp8.D0(str).toString();
        Object obj = null;
        if (string == null) {
            return null;
        }
        String upperCase = string.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        if (upperCase.length() > 16) {
            upperCase = null;
        }
        if (upperCase == null) {
            return null;
        }
        dg2 dg2Var = mo1.j0;
        dg2Var.getClass();
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (true) {
            if (!u1Var.hasNext()) {
                break;
            }
            Object next = u1Var.next();
            if (tt3.o0(((mo1) next).name(), upperCase)) {
                obj = next;
                break;
            }
        }
        return (mo1) obj;
    }

    public static double i(double d, double d2, double d3, boolean z) {
        g93 g93Var = new g93(rr5.o0(d, d2, d3));
        double d4 = d3;
        while (true) {
            double d5 = g93Var.c;
            if (d5 >= d2 || 0.0d > d3 || d3 > 100.0d) {
                break;
            }
            d3 += z ? -1.0d : 1.0d;
            g93 g93Var2 = new g93(rr5.o0(d, d2, d3));
            if (d5 < g93Var2.c) {
                d4 = d3;
                g93Var = g93Var2;
            }
        }
        return d4;
    }

    public static hk1 n(double d) {
        return d == 1.5d ? new hk1(1.5d, 1.5d, 3.0d, 5.5d) : d == 3.0d ? new hk1(3.0d, 3.0d, 4.5d, 7.0d) : d == 4.5d ? new hk1(4.5d, 4.5d, 7.0d, 11.0d) : d == 6.0d ? new hk1(6.0d, 6.0d, 7.0d, 11.0d) : d == 7.0d ? new hk1(7.0d, 7.0d, 11.0d, 21.0d) : d == 9.0d ? new hk1(9.0d, 9.0d, 11.0d, 21.0d) : d == 11.0d ? new hk1(11.0d, 11.0d, 21.0d, 21.0d) : d == 21.0d ? new hk1(21.0d, 21.0d, 21.0d, 21.0d) : new hk1(d, d, 7.0d, 21.0d);
    }

    public static double o(g93 g93Var, boolean z, yb2 yb2Var) {
        double dP = p(g93Var);
        return yb2Var == yb2.Z ? z ? (dP < 105.0d || dP >= 125.0d) ? 14 : 6 : 18 : 12;
    }

    public static double p(g93 g93Var) {
        return o42.Q(g93Var, new double[]{0.0d, 71.0d, 124.0d, 253.0d, 278.0d, 300.0d, 360.0d}, new double[]{10.0d, 0.0d, 10.0d, 0.0d, 10.0d, 0.0d});
    }

    public static double r(g93 g93Var, yb2 yb2Var) {
        double dS = s(g93Var);
        int i = 28;
        if (yb2Var != yb2.Z && (dS < 250.0d || dS >= 270.0d)) {
            i = 20;
        }
        return i;
    }

    public static double s(g93 g93Var) {
        return o42.Q(g93Var, new double[]{0.0d, 38.0d, 105.0d, 140.0d, 333.0d, 360.0d}, new double[]{-14.0d, 10.0d, -14.0d, 10.0d, -14.0d});
    }

    public static g21 t(String str) {
        g21 g21Var = new g21(str);
        g21.d.put(str, g21Var);
        return g21Var;
    }

    public static ci0 u(byte[] bArr) {
        ci0 ci0Var = ci0.h0;
        int length = bArr.length;
        rr5.z(bArr.length, 0L, length);
        return new ci0(rt.C0(bArr, 0, length));
    }

    public static double w(wb9 wb9Var) {
        return x(wb9Var, 0.0d, 100.0d);
    }

    public static double x(wb9 wb9Var, double d, double d2) {
        return v62.z(i(wb9Var.a, wb9Var.b * 1.0d, 100.0d, true), d, d2);
    }

    public static double z(wb9 wb9Var, double d, double d2) {
        return v62.z(i(wb9Var.a, wb9Var.b, 0.0d, false), d, d2);
    }

    @Override // defpackage.lj1
    public long b(long j, long j2) {
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        long jFloatToRawIntBits3;
        int iFloatToRawIntBits;
        switch (this.X) {
            case 15:
                float fMax = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                jFloatToRawIntBits = Float.floatToRawIntBits(fMax) << 32;
                jFloatToRawIntBits2 = Float.floatToRawIntBits(fMax) & 4294967295L;
                break;
            case 16:
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat) << 32;
                jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L;
                break;
            case 17:
                float fD = rr5.D(j, j2);
                long jFloatToRawIntBits4 = Float.floatToRawIntBits(fD);
                long jFloatToRawIntBits5 = Float.floatToRawIntBits(fD);
                jFloatToRawIntBits = jFloatToRawIntBits4 << 32;
                jFloatToRawIntBits2 = jFloatToRawIntBits5 & 4294967295L;
                break;
            default:
                if (Float.intBitsToFloat((int) (j >> 32)) > Float.intBitsToFloat((int) (j2 >> 32)) || Float.intBitsToFloat((int) (j & 4294967295L)) > Float.intBitsToFloat((int) (j2 & 4294967295L))) {
                    float fD2 = rr5.D(j, j2);
                    jFloatToRawIntBits3 = Float.floatToRawIntBits(fD2);
                    iFloatToRawIntBits = Float.floatToRawIntBits(fD2);
                } else {
                    jFloatToRawIntBits3 = Float.floatToRawIntBits(1.0f);
                    iFloatToRawIntBits = Float.floatToRawIntBits(1.0f);
                }
                return (jFloatToRawIntBits3 << 32) | (iFloatToRawIntBits & 4294967295L);
        }
        return jFloatToRawIntBits | jFloatToRawIntBits2;
    }

    public synchronized g21 m(String str) {
        g21 g21Var;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = g21.d;
            g21Var = (g21) linkedHashMap.get(str);
            if (g21Var == null) {
                g21Var = (g21) linkedHashMap.get(zp8.N(str, "TLS_", false) ? "SSL_".concat(str.substring(4)) : zp8.N(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str);
                if (g21Var == null) {
                    g21Var = new g21(str);
                }
                linkedHashMap.put(str, g21Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return g21Var;
    }

    public Signature[] q(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public String toString() {
        switch (this.X) {
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return "Empty";
            case 13:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0081 -> B:25:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0084 -> B:25:0x0064). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object v(List list, ms1 ms1Var, fk1 fk1Var) throws Throwable {
        tr1 tr1Var;
        List list2;
        Iterator it;
        ad7 ad7Var;
        Throwable th;
        if (fk1Var instanceof tr1) {
            tr1Var = (tr1) fk1Var;
            int i = tr1Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                tr1Var.l0 = i - Integer.MIN_VALUE;
            } else {
                tr1Var = new tr1(this, fk1Var);
            }
        }
        Object obj = tr1Var.j0;
        int i2 = tr1Var.l0;
        ek1 ek1Var = null;
        byte b = 2;
        Object obj2 = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            ArrayList arrayList = new ArrayList();
            o50 o50Var = new o50(list, arrayList, ek1Var, b);
            tr1Var.h0 = arrayList;
            tr1Var.l0 = 1;
            if (ms1Var.a(o50Var, tr1Var) != obj2) {
                list2 = arrayList;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = tr1Var.i0;
            ad7Var = (ad7) tr1Var.h0;
            try {
                x32.R(obj);
            } catch (Throwable th2) {
                Object obj3 = ad7Var.X;
                if (obj3 == null) {
                    ad7Var.X = th2;
                } else {
                    x32.e((Throwable) obj3, th2);
                }
            }
            while (it.hasNext()) {
                h13 h13Var = (h13) it.next();
                tr1Var.h0 = ad7Var;
                tr1Var.i0 = it;
                tr1Var.l0 = 2;
                if (h13Var.b(tr1Var) == obj2) {
                    return obj2;
                }
            }
            th = (Throwable) ad7Var.X;
            if (th != null) {
                return dj9.a;
            }
            throw th;
        }
        list2 = (List) tr1Var.h0;
        x32.R(obj);
        ad7 ad7Var2 = new ad7();
        it = list2.iterator();
        ad7Var = ad7Var2;
        while (it.hasNext()) {
        }
        th = (Throwable) ad7Var.X;
        if (th != null) {
        }
    }

    public /* synthetic */ zh0(byte b) {
        this.X = b;
    }

    @Override // defpackage.u31
    public void a() {
    }

    @Override // defpackage.u31
    public void c() {
    }

    @Override // defpackage.u31
    public void close() {
    }
}

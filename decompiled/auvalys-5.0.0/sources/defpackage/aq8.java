package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class aq8 {
    public static hl3 a;

    public static final a2a a(xx9 xx9Var) {
        xx9Var.getClass();
        return xx9Var.equals(si3.b) ? b2a.a : xx9Var.equals(si3.a) ? b2a.b : new a2a(xx9Var);
    }

    public static boolean b(File file, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    try {
                        break;
                    } catch (IOException unused) {
                    }
                }
            }
            fileOutputStream.close();
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            return true;
        } catch (IOException e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            throw th;
        }
    }

    public static double c(r81 r81Var, lw6 lw6Var, lw6 lw6Var2, z44 z44Var) {
        double d;
        double[] dArr = (double[]) z44Var.h0;
        int[] iArr = lw6Var2.w;
        int length = iArr.length;
        int i = 0;
        while (true) {
            d = 1.0d;
            if (i >= length) {
                break;
            }
            dArr[iArr[i]] = 1.0d;
            i++;
        }
        int[] iArr2 = lw6Var.w;
        int length2 = iArr2.length;
        double dJ = 0.0d;
        int i2 = 0;
        while (i2 < length2) {
            int i3 = iArr2[i2];
            dJ = (lw6Var.j[i2] * (dArr[i3] > 0.0d ? d : r81Var.j(i3, dArr, (hs3) z44Var.Z) * 0.5d)) + dJ;
            i2++;
            d = 1.0d;
        }
        for (int i4 : lw6Var2.w) {
            dArr[i4] = 0.0d;
        }
        return v62.z(dJ, 0.0d, 1.0d);
    }

    public static void d(n92 n92Var, c79 c79Var, long j, long j2, int i) {
        long j3;
        long jD = (i & 2) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j;
        long j4 = (i & 4) != 0 ? 0L : j2;
        ke8 ke8Var = c79Var.a.b.a;
        g08 g08Var = ke8Var.n;
        l49 l49Var = ke8Var.m;
        o92 o92Var = ke8Var.p;
        eq eqVarH0 = n92Var.H0();
        long jF = eqVarH0.F();
        eqVarH0.z().i();
        try {
            n85 n85Var = (n85) eqVarH0.Y;
            n85Var.J(Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)));
            boolean zE = c79Var.e();
            oo5 oo5Var = c79Var.b;
            b79 b79Var = c79Var.a;
            if (!zE || b79Var.f == 3) {
                j3 = jD;
            } else {
                long j5 = c79Var.c;
                j3 = jD;
                n85.y(n85Var, (int) (j5 >> 32), (int) (j5 & 4294967295L), 16);
            }
            b89 b89Var = b79Var.b;
            nf0 nf0VarB = b89Var.a.a.b();
            if (nf0VarB == null || j3 != 16) {
                oo5Var.i(n92Var.H0().z(), hl8.n(j3 != 16 ? j3 : b89Var.b(), Float.NaN), g08Var, l49Var, o92Var);
            } else {
                k75.I(oo5Var, n92Var.H0().z(), nf0VarB, Float.isNaN(Float.NaN) ? b89Var.a.a.u() : Float.NaN, g08Var, l49Var, o92Var);
            }
            wl1.t(eqVarH0, jF);
        } catch (Throwable th) {
            wl1.t(eqVarH0, jF);
            throw th;
        }
    }

    public static final void e(long j, byte[] bArr, int i, int i2, int i3) {
        int i4 = 7 - i2;
        int i5 = 8 - i3;
        if (i5 > i4) {
            return;
        }
        while (true) {
            int i6 = w93.a[(int) ((j >> (i4 << 3)) & 255)];
            int i7 = i + 1;
            bArr[i] = (byte) (i6 >> 8);
            i += 2;
            bArr[i7] = (byte) i6;
            if (i4 == i5) {
                return;
            } else {
                i4--;
            }
        }
    }

    public static final String f(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.k(ch.a);
        return ((Resources) b33Var.k(ch.c)).getString(i);
    }

    public static File g(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, u06.k(i, str));
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public static final hl3 h() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("AutoMirrored.Rounded.VolumeDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(18.5f, 12.0f);
        w86VarD.e(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        w86VarD.n(8.05f);
        w86VarD.e(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        w86VarD.c();
        w86VarD.j(5.0f, 10.0f);
        w86VarD.n(4.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(3.0f);
        w86VarD.i(3.29f, 3.29f);
        w86VarD.e(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
        w86VarD.m(6.41f);
        w86VarD.e(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        w86VarD.h(9.0f, 9.0f);
        w86VarD.f(6.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static Integer i(ArrayList arrayList) {
        if (arrayList.size() < 2) {
            return null;
        }
        z44 z44Var = new z44(v62.Y(arrayList));
        int size = arrayList.size();
        int i = 0;
        long j = 0;
        int i2 = 0;
        while (i < size) {
            int i3 = i + 1;
            for (int i4 = i3; i4 < arrayList.size(); i4++) {
                j += l((lw6) arrayList.get(i), (lw6) arrayList.get(i4), z44Var).a;
                i2++;
            }
            i = i3;
        }
        return Integer.valueOf((int) Math.round(j / i2));
    }

    public static MappedByteBuffer j(Context context, Uri uri) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
        } catch (IOException unused) {
        }
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            }
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    public static long k(int i, int i2, int i3, int i4) {
        return ((i2 & 32767) << 15) | (i & 32767) | ((i3 & 32767) << 30) | ((i4 & 32767) << 45) | Long.MIN_VALUE;
    }

    public static bz l(lw6 lw6Var, lw6 lw6Var2, z44 z44Var) {
        double dZ;
        double d;
        double dZ2;
        double[] dArr;
        double[] dArr2;
        if (lw6Var.u || lw6Var2.u) {
            return new bz(0);
        }
        z44 z44Var2 = z44Var == null ? new z44(v62.Y(r55.Z(lw6Var, lw6Var2))) : z44Var;
        r81 r81Var = new r81((xd5) z44Var2.Y, r55.Z(lw6Var, lw6Var2));
        double dC = (c(r81Var, lw6Var2, lw6Var, z44Var2) + c(r81Var, lw6Var, lw6Var2, z44Var2)) / 2.0d;
        double[] dArr3 = lw6Var.p;
        if (dArr3 == null || (dArr2 = lw6Var2.p) == null) {
            dZ = 0.5d;
        } else {
            double dSqrt = Math.sqrt(l64.a(dArr2, dArr2) * l64.a(dArr3, dArr3));
            dZ = dSqrt <= 0.0d ? 0.0d : v62.z(l64.a(dArr3, dArr2) / dSqrt, 0.0d, 1.0d);
        }
        double[] dArr4 = lw6Var.s;
        if (dArr4 == null || (dArr = lw6Var2.s) == null) {
            d = dC;
            dZ2 = 0.6d;
        } else {
            int length = dArr4.length;
            double dMin = 0.0d;
            int i = 0;
            while (i < length) {
                dMin += Math.min(dArr4[i], dArr[i]);
                i++;
                dC = dC;
            }
            d = dC;
            dZ2 = v62.z(dMin, 0.0d, 1.0d);
        }
        String[] strArr = lw6Var.g;
        String[] strArr2 = lw6Var2.g;
        int i2 = 0;
        int i3 = 0;
        double dMin2 = 0.0d;
        while (i2 < strArr.length && i3 < strArr2.length) {
            int iCompareTo = strArr[i2].compareTo(strArr2[i3]);
            if (iCompareTo < 0) {
                i2++;
            } else if (iCompareTo > 0) {
                i3++;
            } else {
                dMin2 += Math.min(lw6Var.h[i2], lw6Var2.h[i3]);
                i2++;
                i3++;
                dZ2 = dZ2;
            }
        }
        double d2 = (dZ2 * 0.15d) + (dZ * 0.52d) + (d * 0.33d);
        return new bz(v62.B((int) Math.round(100.0d * v62.z(((1.0d - StrictMath.exp(v62.z(dMin2, 0.0d, 1.0d) * (-2.0d))) * (1.0d - d2)) + d2, 0.0d, 1.0d)), 0, 100));
    }

    public static final void m(String str, int i, String str2) {
        throw new IllegalArgumentException("Expected " + str2 + " at index " + i + ", but was '" + str.charAt(i) + '\'');
    }
}

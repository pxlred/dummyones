package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.auvalys.music.AuvalysApp;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class y76 {
    public static final ln0 a = new ln0(6, "RESUME_TOKEN", false);
    public static final ce1 b = new ce1(-1905240178, false, new je1(25));
    public static final ce1 c = new ce1(1173265323, false, new wa1(9));
    public static final ce1 d = new ce1(-365104265, false, new ke1(0 == true ? 1 : 0));
    public static final ce1 e = new ce1(-1957112402, false, new ke1(1));
    public static final ce1 f = new ce1(4150315, false, new ke1(20));
    public static final ce1 g = new ce1(-1804518428, false, new oe1(0 == true ? 1 : 0));
    public static final int[] h = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] i = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] j = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final int[] k = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};
    public static final int[] l = {5, 8, 10, 12};
    public static final int[] m = {6, 9, 12, 15};
    public static final int[] n = {2, 4, 6, 8};
    public static final int[] o = {9, 11, 13, 16};
    public static final int[] p = {5, 8, 10, 12};
    public static final int[][] q = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    public static final int[][] r = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    public static final int[][] s = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};
    public static final int[][] t = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};
    public static final byte[] u = {0, 8, 13, 16, 19, 21, 23, 24, 26, 27, 28, 29, 30, 31, 32, 32, 33, 34, 34, 35, 36, 36, 37, 37};
    public static final ww6 v = new ww6((byte) 18);
    public static final i72 w = new i72();
    public static final j00 x;
    public static hl3 y;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i2 = 0;
        x = new j00(i2, i2);
    }

    public static final k21 A(tx7 tx7Var) {
        tx7Var.getClass();
        if (tx7Var instanceof ux7) {
            return A(((ux7) tx7Var).a);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int B(byte[] bArr) {
        int i2;
        byte b2;
        int i3;
        int i4;
        byte b3;
        boolean z = false;
        byte b4 = bArr[0];
        if (b4 != -2) {
            if (b4 == -1) {
                i4 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b3 = bArr[9];
            } else if (b4 != 31) {
                i2 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b2 = bArr[7];
            } else {
                i4 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b3 = bArr[8];
            }
            i3 = (((b3 & 60) >> 2) | i4) + 1;
            z = true;
            return !z ? (i3 * 16) / 14 : i3;
        }
        i2 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b2 = bArr[6];
        i3 = (((b2 & 240) >> 4) | i2) + 1;
        if (!z) {
        }
    }

    public static int C(int i2) {
        if (i2 == 2147385345 || i2 == -25230976 || i2 == 536864768 || i2 == -14745368) {
            return 1;
        }
        if (i2 == 1683496997 || i2 == 622876772) {
            return 2;
        }
        if (i2 == 1078008818 || i2 == -233094848) {
            return 3;
        }
        return (i2 == 1908687592 || i2 == -398277519) ? 4 : 0;
    }

    public static final bq D(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        bq bqVar = ((AuvalysApp) applicationContext).X;
        if (bqVar != null) {
            return bqVar;
        }
        tt3.N0("graph");
        throw null;
    }

    public static bv0 E(byte[] bArr) {
        byte[] bArr2;
        byte b2 = bArr[0];
        if (b2 == 127 || b2 == 100 || b2 == 64 || b2 == 113) {
            return new bv0(bArr.length, bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b3 = bArrCopyOf[0];
        if (b3 == -2 || b3 == -1 || b3 == 37 || b3 == -14 || b3 == -24) {
            for (int i2 = 0; i2 < bArrCopyOf.length - 1; i2 += 2) {
                byte b4 = bArrCopyOf[i2];
                int i3 = i2 + 1;
                bArrCopyOf[i2] = bArrCopyOf[i3];
                bArrCopyOf[i3] = b4;
            }
        }
        bv0 bv0Var = new bv0(bArrCopyOf.length, bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            bv0 bv0Var2 = new bv0(bArrCopyOf.length, bArrCopyOf);
            while (bv0Var2.b() >= 16) {
                bv0Var2.o(2);
                int iG = bv0Var2.g(14) & 16383;
                int iMin = Math.min(8 - bv0Var.d, 14);
                int i4 = bv0Var.d;
                int i5 = (8 - i4) - iMin;
                byte[] bArr3 = bv0Var.b;
                int i6 = bv0Var.c;
                byte b5 = (byte) (((65280 >> i4) | ((1 << i5) - 1)) & bArr3[i6]);
                bArr3[i6] = b5;
                int i7 = 14 - iMin;
                bArr3[i6] = (byte) (b5 | ((iG >>> i7) << i5));
                int i8 = i6 + 1;
                while (true) {
                    bArr2 = bv0Var.b;
                    if (i7 > 8) {
                        bArr2[i8] = (byte) (iG >>> (i7 - 8));
                        i7 -= 8;
                        i8++;
                    }
                }
                int i9 = 8 - i7;
                byte b6 = (byte) (bArr2[i8] & ((1 << i9) - 1));
                bArr2[i8] = b6;
                bArr2[i8] = (byte) (((iG & ((1 << i7) - 1)) << i9) | b6);
                bv0Var.o(14);
                bv0Var.a();
            }
        }
        bv0Var.k(bArrCopyOf.length, bArrCopyOf);
        return bv0Var;
    }

    public static final w44 F(w44 w44Var) {
        w44Var.getClass();
        return w44Var.d().c() ? w44Var : new gx5(w44Var);
    }

    public static boolean G(int i2) {
        return i2 == -1;
    }

    public static boolean H() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Samsung")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Samsung")) {
                return false;
            }
        }
        return zp8.G(Build.DEVICE, "m55xq");
    }

    public static boolean I() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Samsung")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Samsung")) {
                return false;
            }
        }
        int i2 = Build.VERSION.SDK_INT;
        return i2 >= 31 && i2 <= 34;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean J() {
        List<String> listZ;
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Samsung")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (str2.equalsIgnoreCase("Samsung")) {
                String str3 = Build.HARDWARE;
                str3.getClass();
                if (!rp8.R(str3, "7570", true)) {
                    String str4 = Build.BOARD;
                    str4.getClass();
                    if (!rp8.R(str4, "7570", true)) {
                        if (!str.equalsIgnoreCase("Samsung")) {
                            String str5 = Build.BRAND;
                            str5.getClass();
                            if (str5.equalsIgnoreCase("Samsung")) {
                                String str6 = Build.HARDWARE;
                                str6.getClass();
                                if (!rp8.R(str6, "7870", true)) {
                                    String str7 = Build.BOARD;
                                    str7.getClass();
                                    if (!rp8.R(str7, "7870", true)) {
                                        if (!str.equalsIgnoreCase("Samsung")) {
                                            String str8 = Build.BRAND;
                                            str8.getClass();
                                            if (!str8.equalsIgnoreCase("Samsung")) {
                                                return false;
                                            }
                                        }
                                        List<String> listZ2 = r55.Z("starqlte", "star2qlte");
                                        if (listZ2.isEmpty()) {
                                            listZ = r55.Z("sm-g960u", "sm-g9600", "sm-g960w", "sm-g965u", "sm-g9650", "sm-g965w");
                                            if (!listZ.isEmpty()) {
                                                return false;
                                            }
                                            for (String str9 : listZ) {
                                                String str10 = Build.MODEL;
                                                str10.getClass();
                                                if (zp8.N(str10, str9, true)) {
                                                }
                                            }
                                            return false;
                                        }
                                        for (String str11 : listZ2) {
                                            String str12 = Build.DEVICE;
                                            str12.getClass();
                                            if (zp8.N(str12, str11, true)) {
                                                break;
                                            }
                                        }
                                        listZ = r55.Z("sm-g960u", "sm-g9600", "sm-g960w", "sm-g965u", "sm-g9650", "sm-g965w");
                                        if (!listZ.isEmpty()) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public static final boolean K(m38 m38Var) {
        m38Var.getClass();
        List<sp5> list = m38Var.b;
        if (list.isEmpty()) {
            return false;
        }
        if (list != null && list.isEmpty()) {
            return true;
        }
        for (sp5 sp5Var : list) {
            if (!(sp5Var instanceof oc9)) {
                return false;
            }
            oc9 oc9Var = (oc9) sp5Var;
            if (oc9Var.h || oc9Var.k) {
                return false;
            }
        }
        return true;
    }

    public static boolean L(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static boolean M() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Xiaomi")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Xiaomi")) {
                return false;
            }
        }
        String str3 = Build.DEVICE;
        str3.getClass();
        String lowerCase = str3.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return rt.v0(new String[]{"aurora", "houji"}, lowerCase);
    }

    public static String N(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            return "";
        }
        if (size == 1) {
            return (String) list.get(0);
        }
        return i81.Q0(i81.G0(1, list), ", ", null, null, null, 62) + " dan " + i81.R0(list);
    }

    public static final ll5 O(ll5 ll5Var, x13 x13Var) {
        return ll5Var.c(new z64(x13Var));
    }

    public static ll5 P(ll5 ll5Var, d76 d76Var, qd qdVar, lj1 lj1Var, float f2, s81 s81Var, int i2) {
        if ((i2 & 4) != 0) {
            qdVar = t.n0;
        }
        qd qdVar2 = qdVar;
        if ((i2 & 16) != 0) {
            f2 = 1.0f;
        }
        return ll5Var.c(new e76(d76Var, qdVar2, lj1Var, f2, s81Var));
    }

    public static int Q(bv0 bv0Var, int[] iArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < 3 && bv0Var.f(); i3++) {
            i2++;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 += 1 << iArr[i5];
        }
        return bv0Var.g(iArr[i2]) + i4;
    }

    public static final ml R(f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        View view = (View) b33Var.k(ch.f);
        boolean zG = b33Var.g(view);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = new ml(view, null, f13Var);
            b33Var.k0(objP);
        }
        ml mlVar = (ml) objP;
        boolean zI = b33Var.i(mlVar);
        Object objP2 = b33Var.P();
        if (zI || objP2 == zh0Var) {
            objP2 = new gl(mlVar, (byte) 3);
            b33Var.k0(objP2);
        }
        mj7.R(mlVar, (h13) objP2, b33Var);
        return mlVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a5 A[PHI: r0
      0x00a5: PHI (r0v11 int) = (r0v5 int), (r0v6 int), (r0v7 int), (r0v8 int) binds: [B:54:0x00a3, B:57:0x00a8, B:60:0x00ac, B:63:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object S(sv2 sv2Var, int i2, h13 h13Var) {
        int i3;
        int i4;
        Object objB;
        kl5 kl5VarT0;
        v94 v94VarV1;
        go0 go0Var;
        if (!sv2Var.X.r0) {
            gq3.b("visitAncestors called on an unattached node");
        }
        kl5 kl5Var = sv2Var.X.i0;
        p74 p74VarA0 = eh9.A0(sv2Var);
        loop0: while (true) {
            i3 = 0;
            i4 = 1;
            objB = null;
            if (p74VarA0 == null) {
                kl5VarT0 = null;
                break;
            }
            if ((((kl5) p74VarA0.J0.g).h0 & 1024) != 0) {
                while (kl5Var != null) {
                    if ((kl5Var.Z & 1024) != 0) {
                        kl5VarT0 = kl5Var;
                        dr5 dr5Var = null;
                        while (kl5VarT0 != null) {
                            if (kl5VarT0 instanceof sv2) {
                                break loop0;
                            }
                            if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                int i5 = 0;
                                for (kl5 kl5Var2 = ((c02) kl5VarT0).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                                    if ((kl5Var2.Z & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            kl5VarT0 = kl5Var2;
                                        } else {
                                            if (dr5Var == null) {
                                                dr5Var = new dr5(new kl5[16]);
                                            }
                                            if (kl5VarT0 != null) {
                                                dr5Var.b(kl5VarT0);
                                                kl5VarT0 = null;
                                            }
                                            dr5Var.b(kl5Var2);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            kl5VarT0 = eh9.t0(dr5Var);
                        }
                    }
                    kl5Var = kl5Var.i0;
                }
            }
            p74VarA0 = p74VarA0.u();
            kl5Var = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
        }
        sv2 sv2Var2 = (sv2) kl5VarT0;
        if ((sv2Var2 == null || !tt3.o0(sv2Var2.v1(), sv2Var.v1())) && (v94VarV1 = sv2Var.v1()) != null) {
            int i6 = 5;
            if (i2 == 5) {
                i4 = i6;
            } else {
                i6 = 6;
                if (i2 != 6) {
                    i6 = 3;
                    if (i2 != 3) {
                        i6 = 4;
                        if (i2 != 4) {
                            if (i2 == 1) {
                                i4 = 2;
                            } else if (i2 != 2) {
                                qi0.p("Unsupported direction for beyond bounds layout");
                            }
                        }
                    }
                }
            }
            if (v94VarV1.s0.a() <= 0 || !v94VarV1.s0.d() || !v94VarV1.r0) {
                return h13Var.b(v94.w0);
            }
            boolean zS1 = v94VarV1.s1(i4);
            w94 w94Var = v94VarV1.s0;
            int iB = zS1 ? w94Var.b() : w94Var.e();
            ad7 ad7Var = new ad7();
            ye0 ye0Var = v94VarV1.t0;
            ye0Var.getClass();
            r94 r94Var = new r94(iB, iB);
            ye0Var.a.b(r94Var);
            ad7Var.X = r94Var;
            int iC = v94VarV1.s0.c() * 2;
            int iA = v94VarV1.s0.a();
            if (iC > iA) {
                iC = iA;
            }
            while (objB == null && v94VarV1.r1((r94) ad7Var.X, i4) && i3 < iC) {
                r94 r94Var2 = (r94) ad7Var.X;
                int i7 = r94Var2.a;
                int i8 = r94Var2.b;
                if (v94VarV1.s1(i4)) {
                    i8++;
                } else {
                    i7--;
                }
                ye0 ye0Var2 = v94VarV1.t0;
                ye0Var2.getClass();
                r94 r94Var3 = new r94(i7, i8);
                ye0Var2.a.b(r94Var3);
                v94VarV1.t0.a.j((r94) ad7Var.X);
                ad7Var.X = r94Var3;
                i3++;
                eh9.A0(v94VarV1).k();
                objB = h13Var.b(new u94(v94VarV1, ad7Var, i4));
            }
            v94VarV1.t0.a.j((r94) ad7Var.X);
            eh9.A0(v94VarV1).k();
            return objB;
        }
        return null;
    }

    public static kp1 T(File file, long j2, lp1 lp1Var) {
        byte[] bArrY0;
        int length;
        kp1 kp1Var;
        kp1 kp1Var2 = kp1.Z;
        file.getClass();
        File file2 = null;
        try {
            File file3 = new File(file.getParentFile(), file.getName() + ".sending");
            if (file.exists() && file.renameTo(file3)) {
                file3.setLastModified(j2);
                file2 = file3;
            }
        } catch (Exception unused) {
        }
        if (file2 == null) {
            return kp1.h0;
        }
        try {
            try {
                bArrY0 = kp2.y0(file2);
                length = bArrY0.length;
                kp1Var = kp1.Y;
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            String name = file2.getName();
            name.getClass();
            if (zp8.F(name, ".sending", false)) {
                File parentFile = file2.getParentFile();
                String name2 = file2.getName();
                name2.getClass();
                file2.renameTo(new File(parentFile, rp8.n0(name2, ".sending")));
            }
        }
        if (length == 0 || bArrY0.length > 33024) {
            try {
                String name3 = file2.getName();
                name3.getClass();
                if (zp8.F(name3, ".sending", false)) {
                    File parentFile2 = file2.getParentFile();
                    String name4 = file2.getName();
                    name4.getClass();
                    file2.renameTo(new File(parentFile2, rp8.n0(name4, ".sending")));
                }
            } catch (Exception unused4) {
            }
            return kp1Var;
        }
        int iJ = lp1Var.j(bArrY0);
        if (200 <= iJ && iJ < 300) {
            file2.delete();
            kp1Var2 = kp1.X;
        } else if (iJ == 429 || iJ == 408 || iJ >= 500 || iJ < 200) {
            String name5 = file2.getName();
            name5.getClass();
            if (zp8.F(name5, ".sending", false)) {
                File parentFile3 = file2.getParentFile();
                String name6 = file2.getName();
                name6.getClass();
                file2.renameTo(new File(parentFile3, rp8.n0(name6, ".sending")));
            }
        } else {
            try {
                String name7 = file2.getName();
                name7.getClass();
                if (zp8.F(name7, ".sending", false)) {
                    File parentFile4 = file2.getParentFile();
                    String name8 = file2.getName();
                    name8.getClass();
                    file2.renameTo(new File(parentFile4, rp8.n0(name8, ".sending")));
                }
            } catch (Exception unused5) {
            }
            kp1Var2 = kp1Var;
        }
        return kp1Var2;
    }

    public static final ll5 U(boolean z, boolean z2, f13 f13Var) {
        ll5 mq8Var = il5.b;
        if (!z || !lq8.a) {
            return mq8Var;
        }
        if (z2) {
            mq8Var = new mq8(w);
        }
        return mq8Var.c(new jq8(f13Var));
    }

    public static String V(char c2, Locale locale) {
        locale.getClass();
        String strValueOf = String.valueOf(c2);
        strValueOf.getClass();
        String upperCase = strValueOf.toUpperCase(locale);
        upperCase.getClass();
        if (upperCase.length() <= 1) {
            String strValueOf2 = String.valueOf(c2);
            strValueOf2.getClass();
            String upperCase2 = strValueOf2.toUpperCase(Locale.ROOT);
            upperCase2.getClass();
            if (upperCase.equals(upperCase2)) {
                return String.valueOf(Character.toTitleCase(c2));
            }
        } else if (c2 != 329) {
            char cCharAt = upperCase.charAt(0);
            String lowerCase = upperCase.substring(1).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            return cCharAt + lowerCase;
        }
        return upperCase;
    }

    public static final iv W(lu luVar) {
        luVar.getClass();
        return new iv(luVar.a, luVar.b, luVar.c, luVar.d, luVar.e, luVar.f, luVar.g, luVar.h, luVar.i);
    }

    public static Object X(yo0 yo0Var) {
        if (yo0Var instanceof tj9) {
            return ((tj9) yo0Var).e(lp0.class);
        }
        if (!(yo0Var instanceof cp0)) {
            return null;
        }
        cp0 cp0Var = (cp0) yo0Var;
        if (cp0Var.m() == yo0Var) {
            return null;
        }
        cp0 cp0VarM = cp0Var.m();
        cp0VarM.getClass();
        return X(cp0VarM);
    }

    public static final void Y(int i2, int i3, int i4) {
        boolean z = false;
        if (i2 >= 0 && i2 <= i3) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbU = u06.u("OffsetMapping.originalToTransformed returned invalid mapping: ", i4, " -> ", i2, " is not in range of transformed text [0, ");
        sbU.append(i3);
        sbU.append("]");
        jq3.c(sbU.toString());
    }

    public static final void Z(int i2, int i3, int i4) {
        boolean z = false;
        if (i2 >= 0 && i2 <= i3) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbU = u06.u("OffsetMapping.transformedToOriginal returned invalid mapping: ", i4, " -> ", i2, " is not in range of original text [0, ");
        sbU.append(i3);
        sbU.append("]");
        jq3.c(sbU.toString());
    }

    public static final void a(oe9 oe9Var, ll5 ll5Var, h13 h13Var, h13 h13Var2, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        ce1 ce1Var2;
        h13 h13Var3;
        h13 h13Var4;
        ll5 ll5Var2;
        oe9 oe9Var2;
        nb0 nb0Var = t.j0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(511725103);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(oe9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.i(h13Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.g(nb0Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.i(h13Var2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i3 |= b33Var.i(ce1Var) ? 131072 : 65536;
        }
        if (b33Var.S(i3 & 1, (74899 & i3) != 74898)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new gk((byte) 9);
                b33Var.k0(objP);
            }
            c(oe9Var, ll5Var, h13Var, h13Var2, (h13) objP, ce1Var, b33Var, 196608 | (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | ((i3 << 3) & 3670016));
            oe9Var2 = oe9Var;
            ll5Var2 = ll5Var;
            h13Var4 = h13Var;
            h13Var3 = h13Var2;
            ce1Var2 = ce1Var;
        } else {
            ce1Var2 = ce1Var;
            h13Var3 = h13Var2;
            h13Var4 = h13Var;
            ll5Var2 = ll5Var;
            oe9Var2 = oe9Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new sb(oe9Var2, ll5Var2, h13Var4, h13Var3, ce1Var2, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(Object obj, ll5 ll5Var, h13 h13Var, qd qdVar, String str, h13 h13Var2, ce1 ce1Var, lf1 lf1Var, int i2, int i3) {
        int i4;
        ll5 ll5Var2;
        int i5;
        h13 h13Var3;
        int i6;
        int i7;
        h13 h13Var4;
        qd qdVar2;
        ll5 ll5Var3;
        h13 h13Var5;
        h13 h13Var6;
        zb7 zb7VarU;
        h13 h13Var7;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1501828832);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? b33Var.g(obj) : b33Var.i(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i8 = i3 & 2;
        if (i8 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                ll5Var2 = ll5Var;
                i4 |= b33Var.g(ll5Var2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else {
                if ((i2 & 384) == 0) {
                    h13Var3 = h13Var;
                    i4 |= b33Var.i(h13Var3) ? 256 : 128;
                }
                i6 = i4 | 3072;
                if ((i2 & 24576) == 0) {
                    i6 |= b33Var.g(str) ? 16384 : 8192;
                }
                i7 = i3 & 32;
                if (i7 == 0) {
                    if ((196608 & i2) == 0) {
                        h13Var4 = h13Var2;
                        i6 |= b33Var.i(h13Var4) ? 131072 : 65536;
                    }
                    if ((1572864 & i2) == 0) {
                        i6 |= b33Var.i(ce1Var) ? 1048576 : 524288;
                    }
                    if (b33Var.S(i6 & 1, (599187 & i6) == 599186)) {
                        b33Var.V();
                        qdVar2 = qdVar;
                        ll5Var3 = ll5Var2;
                        h13Var5 = h13Var3;
                        h13Var6 = h13Var4;
                    } else {
                        ll5 ll5Var4 = i8 != 0 ? il5.b : ll5Var2;
                        Object obj2 = kf1.a;
                        if (i5 != 0) {
                            Object objP = b33Var.P();
                            if (objP == obj2) {
                                objP = new gk((byte) 7);
                                b33Var.k0(objP);
                            }
                            h13Var7 = (h13) objP;
                        } else {
                            h13Var7 = h13Var3;
                        }
                        nb0 nb0Var = t.j0;
                        if (i7 != 0) {
                            Object objP2 = b33Var.P();
                            if (objP2 == obj2) {
                                objP2 = new gk((byte) 8);
                                b33Var.k0(objP2);
                            }
                            h13Var4 = (h13) objP2;
                        }
                        oe9 oe9VarA = kl8.A(obj, str, b33Var, (i6 & 14) | ((i6 >> 9) & 112), 0);
                        int i9 = i6 & 8176;
                        int i10 = i6 >> 3;
                        h13 h13Var8 = h13Var4;
                        a(oe9VarA, ll5Var4, h13Var7, h13Var8, ce1Var, b33Var, i9 | (57344 & i10) | (i10 & 458752));
                        qdVar2 = nb0Var;
                        ll5Var3 = ll5Var4;
                        h13Var5 = h13Var7;
                        h13Var6 = h13Var8;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new cn(obj, ll5Var3, h13Var5, qdVar2, str, h13Var6, ce1Var, i2, i3);
                        return;
                    }
                    return;
                }
                i6 |= 196608;
                h13Var4 = h13Var2;
                if ((1572864 & i2) == 0) {
                }
                if (b33Var.S(i6 & 1, (599187 & i6) == 599186)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            h13Var3 = h13Var;
            i6 = i4 | 3072;
            if ((i2 & 24576) == 0) {
            }
            i7 = i3 & 32;
            if (i7 == 0) {
            }
            h13Var4 = h13Var2;
            if ((1572864 & i2) == 0) {
            }
            if (b33Var.S(i6 & 1, (599187 & i6) == 599186)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        ll5Var2 = ll5Var;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        h13Var3 = h13Var;
        i6 = i4 | 3072;
        if ((i2 & 24576) == 0) {
        }
        i7 = i3 & 32;
        if (i7 == 0) {
        }
        h13Var4 = h13Var2;
        if ((1572864 & i2) == 0) {
        }
        if (b33Var.S(i6 & 1, (599187 & i6) == 599186)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(oe9 oe9Var, ll5 ll5Var, h13 h13Var, h13 h13Var2, h13 h13Var3, ce1 ce1Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        int i3;
        r98 r98Var;
        pn pnVar;
        tq5 tq5Var;
        h13 h13Var4;
        Object obj;
        Object obj2;
        he9 he9VarK;
        boolean z;
        int i4;
        int i5;
        h13 h13Var5 = h13Var;
        Object obj3 = t.j0;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1935038908);
        int i6 = (i2 & 6) == 0 ? (b33Var2.g(oe9Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i6 |= b33Var2.g(ll5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i6 |= b33Var2.i(h13Var5) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i6 |= b33Var2.g(obj3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i6 |= b33Var2.i(h13Var2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i6 |= b33Var2.i(h13Var3) ? 131072 : 65536;
        }
        ce1 ce1Var2 = ce1Var;
        if ((1572864 & i2) == 0) {
            i6 |= b33Var2.i(ce1Var2) ? 1048576 : 524288;
        }
        if (b33Var2.S(i6 & 1, (599187 & i6) != 599186)) {
            int i7 = i6 & 14;
            boolean z2 = i7 == 4;
            Object objP = b33Var2.P();
            Object obj4 = kf1.a;
            if (z2 || objP == obj4) {
                objP = new pn(oe9Var);
                b33Var2.k0(objP);
            }
            pn pnVar2 = (pn) objP;
            boolean z3 = i7 == 4;
            Object objP2 = b33Var2.P();
            Object obj5 = objP2;
            if (z3 || objP2 == obj4) {
                Object[] objArr = {oe9Var.c()};
                r98 r98Var2 = new r98();
                r98Var2.addAll(rt.g1(objArr));
                b33Var2.k0(r98Var2);
                obj5 = r98Var2;
            }
            r98 r98Var3 = (r98) obj5;
            e86 e86Var = oe9Var.e;
            e86 e86Var2 = oe9Var.d;
            boolean zG = (i7 == 4) | b33Var2.g(e86Var.getValue());
            Object objP3 = b33Var2.P();
            if (zG || objP3 == obj4) {
                long[] jArr = jp7.a;
                objP3 = new tq5();
                b33Var2.k0(objP3);
            }
            tq5 tq5Var2 = (tq5) objP3;
            if (!r98Var3.contains(oe9Var.c())) {
                r98Var3.clear();
                r98Var3.add(oe9Var.c());
            }
            if (tt3.o0(oe9Var.c(), e86Var2.getValue()) && e86Var.getValue() == null) {
                if (r98Var3.size() != 1 || !tt3.o0(r98Var3.get(0), oe9Var.c())) {
                    r98Var3.clear();
                    r98Var3.add(oe9Var.c());
                }
                if (tq5Var2.e != 1 || tq5Var2.c(oe9Var.c())) {
                    tq5Var2.a();
                }
                pnVar2.getClass();
            }
            Object value = e86Var.getValue();
            if (value == null || value.equals(oe9Var.c())) {
                i3 = i6;
            } else {
                Object objB = h13Var2.b(value);
                i3 = i6;
                if (!tt3.o0(objB, h13Var2.b(e86Var2.getValue()))) {
                    ListIterator listIterator = r98Var3.listIterator();
                    int i8 = 0;
                    while (true) {
                        uj8 uj8Var = (uj8) listIterator;
                        if (!uj8Var.hasNext()) {
                            i5 = -1;
                            break;
                        }
                        ListIterator listIterator2 = listIterator;
                        if (tt3.o0(h13Var2.b(uj8Var.next()), objB)) {
                            i5 = i8;
                            break;
                        } else {
                            i8++;
                            listIterator = listIterator2;
                        }
                    }
                    if (i5 == -1) {
                        r98Var3.add(value);
                    } else if (!tt3.o0(r98Var3.get(i5), value)) {
                        r98Var3.set(i5, value);
                    }
                }
            }
            if (!tt3.o0(oe9Var.c(), e86Var2.getValue())) {
                ListIterator listIterator3 = r98Var3.listIterator();
                int i9 = 0;
                while (true) {
                    uj8 uj8Var2 = (uj8) listIterator3;
                    if (!uj8Var2.hasNext()) {
                        i4 = -1;
                        break;
                    }
                    ListIterator listIterator4 = listIterator3;
                    if (tt3.o0(h13Var2.b(uj8Var2.next()), h13Var2.b(e86Var2.getValue()))) {
                        i4 = i9;
                        break;
                    } else {
                        i9++;
                        listIterator3 = listIterator4;
                    }
                }
                if (i4 == -1) {
                    r98Var3.add(e86Var2.getValue());
                } else if (!tt3.o0(r98Var3.get(i4), e86Var2.getValue()) || i4 != r98Var3.size() - 1) {
                    tt3.o0(e86Var2.getValue(), r98Var3.get(i4));
                    r98Var3.remove(i4);
                    r98Var3.add(e86Var2.getValue());
                }
            }
            Object value2 = e86Var.getValue();
            boolean zG2 = b33Var2.g(value2);
            Object objP4 = b33Var2.P();
            if (zG2 || objP4 == obj4) {
                objP4 = value2 != null ? new ta6(pnVar2, e86Var2.getValue(), value2) : null;
                b33Var2.k0(objP4);
            }
            ta6 ta6Var = (ta6) objP4;
            boolean zG3 = b33Var2.g(ta6Var) | ((i3 & 458752) == 131072);
            Object objP5 = b33Var2.P();
            if (zG3 || objP5 == obj4) {
                objP5 = ta6Var != 0 ? !tt3.o0(h13Var2.b(ta6Var.b), h13Var2.b(ta6Var.c)) ? (tp5) h13Var3.b(ta6Var) : new tp5() : null;
                b33Var2.k0(objP5);
            }
            tp5 tp5Var = (tp5) objP5;
            if (tq5Var2.b(e86Var2.getValue()) && tq5Var2.b(oe9Var.c()) && (value2 == null || tq5Var2.b(value2))) {
                b33Var2.b0(-296483994);
                b33Var2.q(false);
                r98Var = r98Var3;
                pnVar = pnVar2;
                tq5Var = tq5Var2;
                h13Var4 = h13Var5;
                obj = obj4;
                obj2 = ta6Var;
            } else {
                boolean z4 = false;
                b33Var2.b0(-301762767);
                tq5Var2.a();
                int size = r98Var3.size();
                int i10 = 0;
                pn pnVar3 = ta6Var;
                while (i10 < size) {
                    pn pnVar4 = pnVar2;
                    Object obj6 = value2;
                    Object obj7 = r98Var3.get(i10);
                    tq5 tq5Var3 = tq5Var2;
                    tp5 tp5Var2 = tp5Var;
                    h13 h13Var6 = h13Var5;
                    Object obj8 = obj4;
                    ta6 ta6Var2 = pnVar3;
                    r98 r98Var4 = r98Var3;
                    dn dnVar = new dn(obj7, oe9Var, tp5Var2, r98Var4, ta6Var2, h13Var6, pnVar4, h13Var2, obj6, ce1Var2);
                    value2 = obj6;
                    tq5Var3.m(obj7, rw.Y(427839334, dnVar, b33Var2));
                    pnVar2 = pnVar4;
                    r98Var3 = r98Var4;
                    ce1Var2 = ce1Var;
                    tp5Var = tp5Var2;
                    pnVar3 = ta6Var2;
                    obj4 = obj8;
                    h13Var5 = h13Var6;
                    tq5Var2 = tq5Var3;
                    i10++;
                    z4 = false;
                }
                pn pnVar5 = pnVar2;
                r98Var = r98Var3;
                pnVar = pnVar5;
                tq5Var = tq5Var2;
                h13Var4 = h13Var5;
                obj = obj4;
                obj2 = pnVar3;
                b33Var2.q(z4);
            }
            boolean zG4 = b33Var2.g(oe9Var.f()) | b33Var2.g(obj2) | b33Var2.g(pnVar);
            Object objP6 = b33Var2.P();
            if (zG4 || objP6 == obj) {
                if (obj2 == null) {
                    obj2 = pnVar;
                }
                objP6 = (pj1) h13Var4.b(obj2);
                b33Var2.k0(objP6);
            }
            pj1 pj1Var = (pj1) objP6;
            oe9 oe9Var2 = pnVar.a;
            boolean zG5 = b33Var2.g(pnVar);
            Object objP7 = b33Var2.P();
            if (zG5 || objP7 == obj) {
                objP7 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP7);
            }
            zq5 zq5Var = (zq5) objP7;
            zq5 zq5VarT = n62.T(pj1Var.d, b33Var2);
            if (tt3.o0(oe9Var2.c(), oe9Var2.d.getValue())) {
                zq5Var.setValue(Boolean.FALSE);
            } else if (zq5VarT.getValue() != null) {
                zq5Var.setValue(Boolean.TRUE);
            }
            boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
            ll5 ll5VarC = il5.b;
            if (zBooleanValue) {
                b33Var2.b0(1353077497);
                b33Var = b33Var2;
                he9VarK = kl8.k(pnVar.a, mj7.u, null, b33Var, 0, 2);
                boolean zG6 = b33Var.g(he9VarK);
                Object objP8 = b33Var.P();
                if (zG6 || objP8 == obj) {
                    o68 o68Var = (o68) zq5VarT.getValue();
                    if (o68Var == null || o68Var.a) {
                        ll5VarC = rr5.C(ll5VarC);
                    }
                    b33Var.k0(ll5VarC);
                    objP8 = ll5VarC;
                }
                ll5VarC = (ll5) objP8;
                b33Var.q(false);
            } else {
                b33Var = b33Var2;
                b33Var.b0(1353343539);
                b33Var.q(false);
                he9VarK = null;
            }
            ll5 ll5VarC2 = ll5Var.c(ll5VarC.c(new ln(he9VarK, zq5VarT, pnVar)));
            Object objP9 = b33Var.P();
            if (objP9 == obj) {
                objP9 = new hn(pnVar);
                b33Var.k0(objP9);
            }
            hn hnVar = (hn) objP9;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarC2);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, hnVar);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.s(b33Var, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            b33Var.b0(758586195);
            int size2 = r98Var.size();
            for (int i11 = 0; i11 < size2; i11++) {
                Object obj9 = r98Var.get(i11);
                b33Var.Z(1420119555, h13Var2.b(obj9));
                v13 v13Var = (v13) tq5Var.g(obj9);
                if (v13Var == null) {
                    b33Var.b0(1074069702);
                    z = false;
                } else {
                    z = false;
                    b33Var.b0(1420120731);
                    v13Var.l(b33Var, 0);
                }
                b33Var.q(z);
                b33Var.q(z);
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new en((Object) oe9Var, (Object) ll5Var, (Object) h13Var, (w13) h13Var2, (Object) h13Var3, (Object) ce1Var, i2, (byte) 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0256 A[LOOP:2: B:145:0x0250->B:147:0x0256, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02be A[LOOP:0: B:169:0x02b8->B:171:0x02be, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a8 A[PHI: r5
      0x01a8: PHI (r5v27 java.lang.String) = (r5v11 java.lang.String), (r5v30 java.lang.String) binds: [B:108:0x01bf, B:97:0x01a5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(zf2 zf2Var, final String str, final ny3 ny3Var, final h13 h13Var, final f13 f13Var, z46 z46Var, wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        String str2;
        List listD;
        Boolean bool;
        boolean zBooleanValue;
        boolean zG;
        Object objP;
        List list;
        String str3;
        Iterator it;
        List list2;
        boolean zG2;
        List<m38> list3;
        List list4;
        int size;
        int i3;
        iv ivVar;
        Object obj;
        int i4;
        final boolean z;
        th6 th6Var;
        yt ytVar;
        yt ytVar2;
        th6 th6Var2;
        fc5 fc5VarC;
        str.getClass();
        ny3Var.getClass();
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2097893752);
        int i5 = (i2 & 6) == 0 ? ((i2 & 8) == 0 ? b33Var2.g(zf2Var) : b33Var2.i(zf2Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i5 |= b33Var2.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= (i2 & 512) == 0 ? b33Var2.g(ny3Var) : b33Var2.i(ny3Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= b33Var2.i(h13Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= b33Var2.i(f13Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= b33Var2.g(z46Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i5 |= (2097152 & i2) == 0 ? b33Var2.g(wp7Var) : b33Var2.i(wp7Var) ? 1048576 : 524288;
        }
        byte b2 = 1;
        if (b33Var2.S(i5 & 1, (599187 & i5) != 599186)) {
            final Context context = (Context) b33Var2.k(ch.b);
            bq bqVarD = D(context);
            aj0 aj0Var = bqVarD.e;
            boolean zI = b33Var2.i(bqVarD) | ((i5 & 112) == 32);
            Object objP2 = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP2 == zh0Var) {
                objP2 = new hc(bqVarD, str, b2);
                b33Var2.k0(objP2);
            }
            final uv uvVar = (uv) zf2Var.a((h13) objP2, "pages.artist");
            final bj1 bj1VarU = yd5.u(aj0Var, b33Var2);
            boolean zI2 = b33Var2.i(uvVar) | b33Var2.i(bj1VarU);
            Object objP3 = b33Var2.P();
            ek1 ek1Var = null;
            if (zI2 || objP3 == zh0Var) {
                objP3 = new c7((Object) uvVar, (Object) bj1VarU, ek1Var, (byte) 2);
                b33Var2.k0(objP3);
            }
            mj7.W(b33Var2, (v13) objP3, bj1VarU);
            final zq5 zq5VarN = m52.n(uvVar.m, b33Var2);
            zq5 zq5VarN2 = m52.n(uvVar.n, b33Var2);
            final zq5 zq5VarN3 = m52.n(uvVar.o, b33Var2);
            final zq5 zq5VarN4 = m52.n(uvVar.p, b33Var2);
            final pj8 pj8VarV1 = aj0Var.v1(ij1.h, b33Var2, 0);
            final b66 b66VarU = a66.u(wp7Var, ny3Var, null, b33Var2, ((i5 >> 18) & 14) | 8 | ((i5 >> 3) & 112), 4);
            String str4 = (wp7Var == null || (th6Var2 = wp7Var.b) == null || (fc5VarC = th6Var2.c()) == null) ? null : fc5VarC.a;
            iv ivVar2 = (iv) uvVar.e.getValue();
            String strI = un9.i(R.string.pages_unknown_artist, b33Var2);
            du6 du6Var = zt.a;
            if (ivVar2 == null || (ytVar2 = ivVar2.a) == null || (str2 = ytVar2.b) == null) {
                bu buVar = (bu) zq5VarN.getValue();
                if (buVar == null || (str2 = buVar.b) == null || rp8.e0(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    strI = str2;
                }
                strI.getClass();
                final String strA = zt.a(zt.b(aj0Var), str, strI);
                if (ivVar2 == null || (ytVar = ivVar2.a) == null || (listD = ytVar.c) == null) {
                    bu buVar2 = (bu) zq5VarN.getValue();
                    listD = xk1.d(buVar2 != null ? buVar2.c : null);
                    bool = (Boolean) uvVar.i.getValue();
                    if (bool == null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        bu buVar3 = (bu) zq5VarN.getValue();
                        zBooleanValue = (buVar3 != null ? buVar3.e : null) != null || (ivVar2 != null && ivVar2.g);
                    }
                    zG = b33Var2.g((List) zq5VarN2.getValue());
                    objP = b33Var2.P();
                    if (!zG || objP == zh0Var) {
                        List list5 = (List) zq5VarN2.getValue();
                        list = listD;
                        str3 = str4;
                        ArrayList arrayList = new ArrayList(j81.r0(list5, 10));
                        it = list5.iterator();
                        while (it.hasNext()) {
                            arrayList.add(xk1.k((xb8) it.next()));
                        }
                        b33Var2.k0(arrayList);
                        objP = arrayList;
                    } else {
                        list = listD;
                        str3 = str4;
                    }
                    list2 = (List) objP;
                    boolean z2 = !uvVar.d || (((Boolean) uvVar.h.getValue()).booleanValue() && !list2.isEmpty());
                    zG2 = b33Var2.g(ivVar2) | b33Var2.g(bj1VarU);
                    Object objP4 = b33Var2.P();
                    if (!zG2 || objP4 == zh0Var) {
                        list3 = ivVar2 == null ? ivVar2.c : null;
                        if (list3 == null) {
                            list3 = ge2.X;
                        }
                        ArrayList arrayList2 = new ArrayList(j81.r0(list3, 10));
                        for (m38 m38Var : list3) {
                            arrayList2.add(m38.a(m38Var, bj1VarU.a(m38Var.b)));
                            list2 = list2;
                        }
                        list4 = list2;
                        ArrayList arrayList3 = new ArrayList();
                        size = arrayList2.size();
                        i3 = 0;
                        while (i3 < size) {
                            int i6 = size;
                            Object obj2 = arrayList2.get(i3);
                            i3++;
                            iv ivVar3 = ivVar2;
                            if (!((m38) obj2).b.isEmpty()) {
                                arrayList3.add(obj2);
                            }
                            size = i6;
                            ivVar2 = ivVar3;
                        }
                        ivVar = ivVar2;
                        b33Var2.k0(arrayList3);
                        obj = arrayList3;
                    } else {
                        list4 = list2;
                        ivVar = ivVar2;
                        obj = objP4;
                    }
                    final List list6 = (List) obj;
                    final wb4 wb4VarA = yb4.a(0, 3, b33Var2);
                    final f13 f13VarR = a66.r(wb4VarA, false, b33Var2, 48);
                    final float f2 = z46Var.d;
                    if (wp7Var == null && (th6Var = wp7Var.b) != null && th6Var.e()) {
                        z = true;
                        i4 = 0;
                    } else {
                        i4 = 0;
                        z = false;
                    }
                    final zq5 zq5VarK = gf8.K(wb4VarA, b33Var2, i4);
                    final iv ivVar4 = ivVar;
                    final boolean z3 = z2;
                    final List list7 = list;
                    final String str5 = str3;
                    final boolean z4 = zBooleanValue;
                    final List list8 = list4;
                    b33Var = b33Var2;
                    bl7.a(bqVarD, wp7Var == null ? wp7Var.b : null, rw.Y(-1307045873, new v13() { // from class: ou
                        /* JADX WARN: Removed duplicated region for block: B:22:0x0175  */
                        /* JADX WARN: Removed duplicated region for block: B:24:0x017b A[EDGE_INSN: B:61:0x017b->B:24:0x017b BREAK  A[LOOP:0: B:31:0x018c->B:62:?]] */
                        /* JADX WARN: Removed duplicated region for block: B:25:0x017d  */
                        /* JADX WARN: Removed duplicated region for block: B:26:0x017f  */
                        /* JADX WARN: Removed duplicated region for block: B:37:0x01a1  */
                        /* JADX WARN: Removed duplicated region for block: B:38:0x01a4  */
                        /* JADX WARN: Removed duplicated region for block: B:46:0x01b5  */
                        /* JADX WARN: Removed duplicated region for block: B:52:0x01cb  */
                        /* JADX WARN: Removed duplicated region for block: B:55:0x01e3  */
                        @Override // defpackage.v13
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object l(Object obj3, Object obj4) {
                            List list9;
                            b66 b66Var;
                            boolean z5;
                            List list10;
                            Object zuVar;
                            List list11;
                            String str6;
                            uv uvVar2;
                            iv ivVar5;
                            boolean z6;
                            d72 d72Var;
                            d72 d72Var2;
                            lf1 lf1Var2 = (lf1) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            b33 b33Var3 = (b33) lf1Var2;
                            if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                mp2 mp2Var = l68.c;
                                b85 b85VarC = de0.c(t.j0, false);
                                int iHashCode = Long.hashCode(b33Var3.U);
                                sb6 sb6VarM = b33Var3.m();
                                ll5 ll5VarB = bi1.B(b33Var3, mp2Var);
                                ff1.l.getClass();
                                b33Var3.e0();
                                if (b33Var3.T) {
                                    b33Var3.l(p74.W0);
                                } else {
                                    b33Var3.n0();
                                }
                                nl8.B(b33Var3, t.O0, b85VarC);
                                nl8.B(b33Var3, t.N0, sb6VarM);
                                nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                                nl8.y(b33Var3);
                                nl8.B(b33Var3, t.M0, ll5VarB);
                                float f3 = f2;
                                z46 z46VarJ = rr5.j(0.0f, 0.0f, 0.0f, f3, 7);
                                iv ivVar6 = ivVar4;
                                boolean zI3 = b33Var3.i(ivVar6);
                                pj8 pj8Var = zq5VarN;
                                boolean zG3 = zI3 | b33Var3.g(pj8Var);
                                uv uvVar3 = uvVar;
                                boolean zI4 = zG3 | b33Var3.i(uvVar3);
                                List list12 = list7;
                                boolean zI5 = zI4 | b33Var3.i(list12);
                                String str7 = strA;
                                boolean zG4 = zI5 | b33Var3.g(str7);
                                boolean z7 = z4;
                                boolean zH = zG4 | b33Var3.h(z7);
                                boolean z8 = z3;
                                boolean zH2 = zH | b33Var3.h(z8);
                                Context context2 = context;
                                boolean zI6 = zH2 | b33Var3.i(context2);
                                b66 b66Var2 = b66VarU;
                                boolean zI7 = zI6 | b33Var3.i(b66Var2);
                                List list13 = list8;
                                boolean zI8 = zI7 | b33Var3.i(list13);
                                h13 h13Var2 = h13Var;
                                boolean zG5 = zI8 | b33Var3.g(h13Var2);
                                String str8 = str;
                                boolean zG6 = zG5 | b33Var3.g(str8);
                                String str9 = str5;
                                boolean zG7 = zG6 | b33Var3.g(str9);
                                pj8 pj8Var2 = zq5VarN4;
                                boolean zG8 = zG7 | b33Var3.g(pj8Var2);
                                ny3 ny3Var2 = ny3Var;
                                boolean zI9 = zG8 | b33Var3.i(ny3Var2);
                                bj1 bj1Var = bj1VarU;
                                boolean zI10 = zI9 | b33Var3.i(bj1Var);
                                boolean z9 = z;
                                boolean zH3 = zI10 | b33Var3.h(z9);
                                pj8 pj8Var3 = zq5VarN3;
                                boolean zG9 = zH3 | b33Var3.g(pj8Var3);
                                pj8 pj8Var4 = pj8VarV1;
                                boolean zG10 = zG9 | b33Var3.g(pj8Var4);
                                List list14 = list6;
                                boolean zI11 = zG10 | b33Var3.i(list14);
                                Object objP5 = b33Var3.P();
                                if (zI11) {
                                    list9 = list13;
                                } else {
                                    list9 = list13;
                                    if (objP5 != kf1.a) {
                                        zuVar = objP5;
                                        b66Var = b66Var2;
                                        str6 = str7;
                                        ivVar5 = ivVar6;
                                        uvVar2 = uvVar3;
                                        z5 = z8;
                                        list10 = list9;
                                        list11 = list14;
                                    }
                                    e32.b(mp2Var, wb4VarA, z46VarJ, false, null, null, null, false, null, (h13) zuVar, b33Var3, 6, 504);
                                    if (!z5) {
                                        z6 = !list10.isEmpty();
                                    } else if (list11 == null || !list11.isEmpty()) {
                                        Iterator it2 = list11.iterator();
                                        while (it2.hasNext()) {
                                            if (y76.K((m38) it2.next())) {
                                                break;
                                            }
                                        }
                                        if ((ivVar5 == null ? ivVar5.d : null) == null) {
                                        }
                                    } else {
                                        if ((ivVar5 == null ? ivVar5.d : null) == null) {
                                        }
                                    }
                                    boolean z10 = uvVar2.d && !list10.isEmpty();
                                    boolean z11 = !((Boolean) zq5VarK.getValue()).booleanValue() && (z6 || z10);
                                    d72Var = new d72((f3 - 80.0f) + 0.0f);
                                    d72Var2 = new d72(0.0f);
                                    if (d72Var.compareTo(d72Var2) < 0) {
                                        d72Var = d72Var2;
                                    }
                                    uv uvVar4 = uvVar2;
                                    gf8.h(pe0.a, z11, d72Var.X, null, rw.Y(1865128985, new av(z6, z10, uvVar4, context2, b66Var, bj1Var, list10, z5), b33Var3), b33Var3, 24582, 4);
                                    f13 f13Var2 = f13VarR;
                                    a66.g(str6, f13Var2, f13Var, rw.Y(-1824053608, new la4((Object) uvVar4, (Object) f13Var2, (Object) context2, (Object) str8, (byte) 2), b33Var3), b33Var3, 3072, 0);
                                    b33Var3.q(true);
                                }
                                b66Var = b66Var2;
                                zuVar = new zu(ivVar6, uvVar3, z8, list9, list14, pj8Var, list12, str7, z7, context2, b66Var, h13Var2, str8, str9, ny3Var2, bj1Var, z9, pj8Var2, pj8Var3, pj8Var4);
                                ivVar5 = ivVar6;
                                uvVar2 = uvVar3;
                                list10 = list9;
                                list11 = list14;
                                str6 = str7;
                                z5 = z8;
                                b33Var3.k0(zuVar);
                                e32.b(mp2Var, wb4VarA, z46VarJ, false, null, null, null, false, null, (h13) zuVar, b33Var3, 6, 504);
                                if (!z5) {
                                }
                                if (uvVar2.d) {
                                    if (((Boolean) zq5VarK.getValue()).booleanValue()) {
                                        d72Var = new d72((f3 - 80.0f) + 0.0f);
                                        d72Var2 = new d72(0.0f);
                                        if (d72Var.compareTo(d72Var2) < 0) {
                                        }
                                        uv uvVar42 = uvVar2;
                                        gf8.h(pe0.a, z11, d72Var.X, null, rw.Y(1865128985, new av(z6, z10, uvVar42, context2, b66Var, bj1Var, list10, z5), b33Var3), b33Var3, 24582, 4);
                                        f13 f13Var22 = f13VarR;
                                        a66.g(str6, f13Var22, f13Var, rw.Y(-1824053608, new la4((Object) uvVar42, (Object) f13Var22, (Object) context2, (Object) str8, (byte) 2), b33Var3), b33Var3, 3072, 0);
                                        b33Var3.q(true);
                                    }
                                }
                            } else {
                                b33Var3.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var), b33Var, 456);
                } else {
                    if (listD.isEmpty()) {
                        listD = null;
                    }
                    if (listD == null) {
                    }
                    bool = (Boolean) uvVar.i.getValue();
                    if (bool == null) {
                    }
                    zG = b33Var2.g((List) zq5VarN2.getValue());
                    objP = b33Var2.P();
                    if (zG) {
                        List list52 = (List) zq5VarN2.getValue();
                        list = listD;
                        str3 = str4;
                        ArrayList arrayList4 = new ArrayList(j81.r0(list52, 10));
                        it = list52.iterator();
                        while (it.hasNext()) {
                        }
                        b33Var2.k0(arrayList4);
                        objP = arrayList4;
                        list2 = (List) objP;
                        if (uvVar.d) {
                            zG2 = b33Var2.g(ivVar2) | b33Var2.g(bj1VarU);
                            Object objP42 = b33Var2.P();
                            if (zG2) {
                                if (ivVar2 == null) {
                                }
                                if (list3 == null) {
                                }
                                ArrayList arrayList22 = new ArrayList(j81.r0(list3, 10));
                                while (r5.hasNext()) {
                                }
                                list4 = list2;
                                ArrayList arrayList32 = new ArrayList();
                                size = arrayList22.size();
                                i3 = 0;
                                while (i3 < size) {
                                }
                                ivVar = ivVar2;
                                b33Var2.k0(arrayList32);
                                obj = arrayList32;
                                final List list62 = (List) obj;
                                final wb4 wb4VarA2 = yb4.a(0, 3, b33Var2);
                                final f13 f13VarR2 = a66.r(wb4VarA2, false, b33Var2, 48);
                                final float f22 = z46Var.d;
                                if (wp7Var == null) {
                                    i4 = 0;
                                    z = false;
                                    final zq5 zq5VarK2 = gf8.K(wb4VarA2, b33Var2, i4);
                                    final iv ivVar42 = ivVar;
                                    final boolean z32 = z2;
                                    final List list72 = list;
                                    final String str52 = str3;
                                    final boolean z42 = zBooleanValue;
                                    final List list82 = list4;
                                    b33Var = b33Var2;
                                    bl7.a(bqVarD, wp7Var == null ? wp7Var.b : null, rw.Y(-1307045873, new v13() { // from class: ou
                                        /* JADX WARN: Removed duplicated region for block: B:22:0x0175  */
                                        /* JADX WARN: Removed duplicated region for block: B:24:0x017b A[EDGE_INSN: B:61:0x017b->B:24:0x017b BREAK  A[LOOP:0: B:31:0x018c->B:62:?]] */
                                        /* JADX WARN: Removed duplicated region for block: B:25:0x017d  */
                                        /* JADX WARN: Removed duplicated region for block: B:26:0x017f  */
                                        /* JADX WARN: Removed duplicated region for block: B:37:0x01a1  */
                                        /* JADX WARN: Removed duplicated region for block: B:38:0x01a4  */
                                        /* JADX WARN: Removed duplicated region for block: B:46:0x01b5  */
                                        /* JADX WARN: Removed duplicated region for block: B:52:0x01cb  */
                                        /* JADX WARN: Removed duplicated region for block: B:55:0x01e3  */
                                        @Override // defpackage.v13
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final Object l(Object obj3, Object obj4) {
                                            List list9;
                                            b66 b66Var;
                                            boolean z5;
                                            List list10;
                                            Object zuVar;
                                            List list11;
                                            String str6;
                                            uv uvVar2;
                                            iv ivVar5;
                                            boolean z6;
                                            d72 d72Var;
                                            d72 d72Var2;
                                            lf1 lf1Var2 = (lf1) obj3;
                                            int iIntValue = ((Integer) obj4).intValue();
                                            b33 b33Var3 = (b33) lf1Var2;
                                            if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                mp2 mp2Var = l68.c;
                                                b85 b85VarC = de0.c(t.j0, false);
                                                int iHashCode = Long.hashCode(b33Var3.U);
                                                sb6 sb6VarM = b33Var3.m();
                                                ll5 ll5VarB = bi1.B(b33Var3, mp2Var);
                                                ff1.l.getClass();
                                                b33Var3.e0();
                                                if (b33Var3.T) {
                                                    b33Var3.l(p74.W0);
                                                } else {
                                                    b33Var3.n0();
                                                }
                                                nl8.B(b33Var3, t.O0, b85VarC);
                                                nl8.B(b33Var3, t.N0, sb6VarM);
                                                nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                                                nl8.y(b33Var3);
                                                nl8.B(b33Var3, t.M0, ll5VarB);
                                                float f3 = f22;
                                                z46 z46VarJ = rr5.j(0.0f, 0.0f, 0.0f, f3, 7);
                                                iv ivVar6 = ivVar42;
                                                boolean zI3 = b33Var3.i(ivVar6);
                                                pj8 pj8Var = zq5VarN;
                                                boolean zG3 = zI3 | b33Var3.g(pj8Var);
                                                uv uvVar3 = uvVar;
                                                boolean zI4 = zG3 | b33Var3.i(uvVar3);
                                                List list12 = list72;
                                                boolean zI5 = zI4 | b33Var3.i(list12);
                                                String str7 = strA;
                                                boolean zG4 = zI5 | b33Var3.g(str7);
                                                boolean z7 = z42;
                                                boolean zH = zG4 | b33Var3.h(z7);
                                                boolean z8 = z32;
                                                boolean zH2 = zH | b33Var3.h(z8);
                                                Context context2 = context;
                                                boolean zI6 = zH2 | b33Var3.i(context2);
                                                b66 b66Var2 = b66VarU;
                                                boolean zI7 = zI6 | b33Var3.i(b66Var2);
                                                List list13 = list82;
                                                boolean zI8 = zI7 | b33Var3.i(list13);
                                                h13 h13Var2 = h13Var;
                                                boolean zG5 = zI8 | b33Var3.g(h13Var2);
                                                String str8 = str;
                                                boolean zG6 = zG5 | b33Var3.g(str8);
                                                String str9 = str52;
                                                boolean zG7 = zG6 | b33Var3.g(str9);
                                                pj8 pj8Var2 = zq5VarN4;
                                                boolean zG8 = zG7 | b33Var3.g(pj8Var2);
                                                ny3 ny3Var2 = ny3Var;
                                                boolean zI9 = zG8 | b33Var3.i(ny3Var2);
                                                bj1 bj1Var = bj1VarU;
                                                boolean zI10 = zI9 | b33Var3.i(bj1Var);
                                                boolean z9 = z;
                                                boolean zH3 = zI10 | b33Var3.h(z9);
                                                pj8 pj8Var3 = zq5VarN3;
                                                boolean zG9 = zH3 | b33Var3.g(pj8Var3);
                                                pj8 pj8Var4 = pj8VarV1;
                                                boolean zG10 = zG9 | b33Var3.g(pj8Var4);
                                                List list14 = list62;
                                                boolean zI11 = zG10 | b33Var3.i(list14);
                                                Object objP5 = b33Var3.P();
                                                if (zI11) {
                                                    list9 = list13;
                                                } else {
                                                    list9 = list13;
                                                    if (objP5 != kf1.a) {
                                                        zuVar = objP5;
                                                        b66Var = b66Var2;
                                                        str6 = str7;
                                                        ivVar5 = ivVar6;
                                                        uvVar2 = uvVar3;
                                                        z5 = z8;
                                                        list10 = list9;
                                                        list11 = list14;
                                                    }
                                                    e32.b(mp2Var, wb4VarA2, z46VarJ, false, null, null, null, false, null, (h13) zuVar, b33Var3, 6, 504);
                                                    if (!z5) {
                                                        z6 = !list10.isEmpty();
                                                    } else if (list11 == null || !list11.isEmpty()) {
                                                        Iterator it2 = list11.iterator();
                                                        while (it2.hasNext()) {
                                                            if (y76.K((m38) it2.next())) {
                                                                break;
                                                            }
                                                        }
                                                        if ((ivVar5 == null ? ivVar5.d : null) == null) {
                                                        }
                                                    } else {
                                                        if ((ivVar5 == null ? ivVar5.d : null) == null) {
                                                        }
                                                    }
                                                    boolean z10 = uvVar2.d && !list10.isEmpty();
                                                    boolean z11 = !((Boolean) zq5VarK2.getValue()).booleanValue() && (z6 || z10);
                                                    d72Var = new d72((f3 - 80.0f) + 0.0f);
                                                    d72Var2 = new d72(0.0f);
                                                    if (d72Var.compareTo(d72Var2) < 0) {
                                                        d72Var = d72Var2;
                                                    }
                                                    uv uvVar42 = uvVar2;
                                                    gf8.h(pe0.a, z11, d72Var.X, null, rw.Y(1865128985, new av(z6, z10, uvVar42, context2, b66Var, bj1Var, list10, z5), b33Var3), b33Var3, 24582, 4);
                                                    f13 f13Var22 = f13VarR2;
                                                    a66.g(str6, f13Var22, f13Var, rw.Y(-1824053608, new la4((Object) uvVar42, (Object) f13Var22, (Object) context2, (Object) str8, (byte) 2), b33Var3), b33Var3, 3072, 0);
                                                    b33Var3.q(true);
                                                }
                                                b66Var = b66Var2;
                                                zuVar = new zu(ivVar6, uvVar3, z8, list9, list14, pj8Var, list12, str7, z7, context2, b66Var, h13Var2, str8, str9, ny3Var2, bj1Var, z9, pj8Var2, pj8Var3, pj8Var4);
                                                ivVar5 = ivVar6;
                                                uvVar2 = uvVar3;
                                                list10 = list9;
                                                list11 = list14;
                                                str6 = str7;
                                                z5 = z8;
                                                b33Var3.k0(zuVar);
                                                e32.b(mp2Var, wb4VarA2, z46VarJ, false, null, null, null, false, null, (h13) zuVar, b33Var3, 6, 504);
                                                if (!z5) {
                                                }
                                                if (uvVar2.d) {
                                                    if (((Boolean) zq5VarK2.getValue()).booleanValue()) {
                                                        d72Var = new d72((f3 - 80.0f) + 0.0f);
                                                        d72Var2 = new d72(0.0f);
                                                        if (d72Var.compareTo(d72Var2) < 0) {
                                                        }
                                                        uv uvVar422 = uvVar2;
                                                        gf8.h(pe0.a, z11, d72Var.X, null, rw.Y(1865128985, new av(z6, z10, uvVar422, context2, b66Var, bj1Var, list10, z5), b33Var3), b33Var3, 24582, 4);
                                                        f13 f13Var222 = f13VarR2;
                                                        a66.g(str6, f13Var222, f13Var, rw.Y(-1824053608, new la4((Object) uvVar422, (Object) f13Var222, (Object) context2, (Object) str8, (byte) 2), b33Var3), b33Var3, 3072, 0);
                                                        b33Var3.q(true);
                                                    }
                                                }
                                            } else {
                                                b33Var3.V();
                                            }
                                            return dj9.a;
                                        }
                                    }, b33Var), b33Var, 456);
                                }
                            }
                        }
                    }
                }
            } else {
                if (rp8.e0(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                }
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new vu(zf2Var, str, ny3Var, h13Var, f13Var, z46Var, wp7Var, i2, (byte) 0);
        }
    }

    public static final void e(int i2, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-849966890);
        byte b2 = 0;
        if (b33Var.S(i2 & 1, i2 != 0)) {
            gf8.y(rr5.j0(bi1.O(l68.f(il5.b, 1.0f), bi1.m), 0.0f, 64.0f, 0.0f, 0.0f, 13), false, rw.Y(-1193243061, new wu(b2, gf8.J(b33Var), ((ez4) b33Var.k(i89.c)).a ? hk7.a(50) : hk7.b(8.0f)), b33Var), b33Var, 384, 2);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new n(i2, (byte) 18);
        }
    }

    public static final void f(float f2, ce1 ce1Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1610128682);
        int i3 = i2 | 6;
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(ce1Var) ? 32 : 16;
        }
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5.b, 1.0f), 0.0f, 19.0f, 0.0f, 12.0f, 5);
            int i4 = ((i3 << 6) & 7168) | 390;
            el7 el7VarA = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            ce1Var.d(gl7.a, b33Var, Integer.valueOf(((i4 >> 6) & 112) | 6));
            b33Var.q(true);
            f2 = 12.0f;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t93(f2, ce1Var, i2);
        }
    }

    public static final void g(String str, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var;
        s01 s01Var;
        zb7 zb7VarU;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-975977622);
        int i4 = i2 | (b33Var2.g(str) ? 4 : 2);
        if (!b33Var2.S(i4 & 1, (i4 & 3) != 2)) {
            i3 = i2;
            b33Var = b33Var2;
            b33Var.V();
        } else {
            if (str == null || rp8.e0(str)) {
                zb7VarU = b33Var2.u();
                if (zb7VarU != null) {
                    s01Var = new s01((byte) 5, i2, str);
                    zb7VarU.d = s01Var;
                }
                return;
            }
            b33Var = b33Var2;
            z69.b(str, rr5.j0(il5.b, 0.0f, 4.0f, 0.0f, 0.0f, 13), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var, (i4 & 14) | 48, 24960, 110584);
            i3 = i2;
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            s01Var = new s01((byte) 6, i3, str);
            zb7VarU.d = s01Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [byte] */
    public static final void h(List list, lf1 lf1Var, int i2) {
        ?? r8;
        boolean z;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        list.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1566915287);
        int i3 = (b33Var.g(list) ? 32 : 16) | i2;
        ?? r10 = 0;
        boolean z2 = true;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            ll5 ll5VarB = pe0.a.b();
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, ka1VarA);
            nl8.B(b33Var, ne1Var3, sb6VarM);
            nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB2);
            b33Var.b0(-37632231);
            int i4 = 0;
            while (true) {
                int i5 = 2;
                if (i4 >= 2) {
                    break;
                }
                float f2 = 1.0f;
                ll5 ll5VarF = l68.f(new e84(1.0f, z2), 1.0f);
                el7 el7VarA = cl7.a(rw.c, t.s0, b33Var, r10);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarF);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, el7VarA);
                nl8.B(b33Var, ne1Var3, sb6VarM2);
                nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode2));
                nl8.y(b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB3);
                b33Var.b0(-585305695);
                int i6 = 0;
                while (i6 < i5) {
                    String str = (String) i81.M0((i4 * 2) + i6, list);
                    ll5 ll5VarC = l68.c(new e84(f2, true), f2);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode3 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM3 = b33Var.m();
                    ll5 ll5VarB4 = bi1.B(b33Var, ll5VarC);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var4, b85VarC);
                    nl8.B(b33Var, ne1Var3, sb6VarM3);
                    nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode3));
                    nl8.y(b33Var);
                    nl8.B(b33Var, ne1Var, ll5VarB4);
                    if (str != null) {
                        b33Var.b0(1501766373);
                        k02.a(str, l68.c, kj1.a, b33Var, 1573296);
                        z = false;
                    } else {
                        z = false;
                        b33Var.b0(1501850941);
                    }
                    b33Var.q(z);
                    b33Var.q(true);
                    i6++;
                    i5 = 2;
                    f2 = 1.0f;
                }
                b33Var.q(false);
                b33Var.q(true);
                i4++;
                r10 = 0;
                z2 = true;
            }
            boolean z4 = r10;
            b33Var.q(z4);
            b33Var.q(z2);
            r8 = z4;
        } else {
            r8 = 0;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new p93(list, i2, r8);
        }
    }

    public static final void i(String str, int i2, lf1 lf1Var, int i3) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1425086874);
        int i4 = i3 | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i4 & 1, (i4 & 19) != 18)) {
            b33Var = b33Var2;
            z69.b(str, rr5.j0(il5.b, 0.0f, 5.0f, 0.0f, 0.0f, 13), ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 2, false, i2, 0, ((dh9) b33Var2.k(i89.b)).c, b33Var, (i4 & 14) | 48, 24960, 110584);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s93(str, i2, i3);
        }
    }

    public static final dk4 j(w44 w44Var) {
        np8 np8Var = np8.a;
        w44Var.getClass();
        return new dk4(np8Var, w44Var);
    }

    public static final void k(ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2064964257);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(ce1Var) ? 32 : 16;
        }
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            l(ll5Var, ce1Var, b33Var, ((i3 << 3) & 896) | (i3 & 14) | 48);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nl(ll5Var, ce1Var, i2, b2);
        }
    }

    public static final void l(ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(771959668);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(null) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.i(ce1Var) ? 256 : 128;
        }
        byte b3 = 1;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                e86 e86Var = new e86(null, js5.Z);
                b33Var.k0(e86Var);
                objP = e86Var;
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new p(zq5Var, (byte) 13);
                b33Var.k0(objP2);
            }
            st3.d(f49.b.a(R((f13) objP2, b33Var, 0)), rw.Y(-291176396, new t4(ll5Var, zq5Var, ce1Var, b2), b33Var), b33Var, 56);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nl(ll5Var, ce1Var, i2, b3);
        }
    }

    public static o68 m(i07 i07Var, int i2) {
        boolean z = (i2 & 1) != 0;
        v13 nVar = i07Var;
        if ((i2 & 2) != 0) {
            nVar = new n((byte) 16);
        }
        return new o68(z, nVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(final String str, final String str2, ll5 ll5Var, x13 x13Var, x13 x13Var2, x13 x13Var3, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        x13 x13Var4;
        int i5;
        x13 x13Var5;
        int i6;
        b33 b33Var;
        ll5 ll5Var2;
        final x13 x13Var6;
        zb7 zb7VarU;
        x13 x13Var7;
        boolean z;
        Object u93Var;
        x13 x13Var8;
        Boolean bool;
        zq5 zq5Var;
        x13 x13Var9;
        long j2;
        String str3;
        k76 k76Var;
        long j3;
        zq5 zq5Var2;
        int i7;
        ma1 ma1Var;
        ne1 ne1Var;
        ne1 ne1Var2;
        b33 b33Var2;
        x13 x13Var10;
        long j4;
        pe0 pe0Var;
        ne1 ne1Var3;
        float f2;
        vs vsVar;
        lb0 lb0Var;
        x13 x13Var11 = x13Var3;
        str.getClass();
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(1495972570);
        if ((i2 & 6) == 0) {
            i4 = (b33Var3.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var3.g(str2) ? 32 : 16;
        }
        int i8 = i4 | 384;
        int i9 = i3 & 8;
        if (i9 != 0) {
            i8 = i4 | 3456;
        } else {
            if ((i2 & 3072) == 0) {
                x13Var4 = x13Var;
                i8 |= b33Var3.i(x13Var4) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    x13Var5 = x13Var2;
                    i8 |= b33Var3.i(x13Var5) ? 16384 : 8192;
                }
                if ((196608 & i2) == 0) {
                    i8 |= b33Var3.i(x13Var11) ? 131072 : 65536;
                }
                i6 = i8;
                if (b33Var3.S(i6 & 1, (i6 & 74899) != 74898)) {
                    if (i9 != 0) {
                        x13Var4 = null;
                    }
                    x13 x13Var12 = i5 != 0 ? dt1.d : x13Var5;
                    k76 k76Var2 = (k76) b33Var3.k(i89.a);
                    Context context = (Context) b33Var3.k(ch.b);
                    long j5 = k76Var2.a;
                    if (D(context).e.T0(cz4.g) == x81.Y) {
                        x13Var7 = x13Var12;
                        z = true;
                    } else {
                        x13Var7 = x13Var12;
                        z = false;
                    }
                    int i10 = i6 & 112;
                    boolean zH = (i10 == 32) | b33Var3.h(z) | b33Var3.f(j5);
                    Object objP = b33Var3.P();
                    zh0 zh0Var = kf1.a;
                    if (zH || objP == zh0Var) {
                        objP = n62.N(new p81(j5));
                        b33Var3.k0(objP);
                    }
                    zq5 zq5Var3 = (zq5) objP;
                    Boolean boolValueOf = Boolean.valueOf(z);
                    p81 p81Var = new p81(j5);
                    x13 x13Var13 = x13Var4;
                    boolean zG = b33Var3.g(zq5Var3) | b33Var3.h(z) | (i10 == 32) | b33Var3.i(context) | b33Var3.f(j5) | b33Var3.g(k76Var2);
                    Object objP2 = b33Var3.P();
                    if (zG || objP2 == zh0Var) {
                        x13Var8 = x13Var13;
                        bool = boolValueOf;
                        zq5Var = zq5Var3;
                        x13Var9 = x13Var7;
                        j2 = j5;
                        u93Var = new u93(z, str2, context, j2, k76Var2, zq5Var, null);
                        str3 = str2;
                        k76Var = k76Var2;
                        b33Var3.k0(u93Var);
                    } else {
                        x13Var9 = x13Var7;
                        j2 = j5;
                        zq5Var = zq5Var3;
                        str3 = str2;
                        bool = boolValueOf;
                        k76Var = k76Var2;
                        u93Var = objP2;
                        x13Var8 = x13Var13;
                    }
                    int i11 = (i6 >> 3) & 14;
                    mj7.Y(str3, bool, p81Var, (v13) u93Var, b33Var3);
                    float f3 = ((d72) bd1.L0(new d72(((Configuration) b33Var3.k(ch.a)).screenWidthDp), new d72(440.0f))).X;
                    WeakHashMap weakHashMap = f0a.v;
                    float fD = sd0.y(lp8.c(b33Var3).f, b33Var3).d() + 64.0f + 0.0f + 20.0f + 0.0f;
                    il5 il5Var = il5.b;
                    ll5 ll5VarF = l68.f(il5Var, 1.0f);
                    boolean zG2 = b33Var3.g(zq5Var) | b33Var3.f(j2) | b33Var3.d(f3);
                    Object objP3 = b33Var3.P();
                    if (zG2 || objP3 == zh0Var) {
                        j3 = j2;
                        zq5Var2 = zq5Var;
                        objP3 = new q93(j3, f3, zq5Var2, (byte) 0);
                        b33Var3.k0(objP3);
                    } else {
                        j3 = j2;
                        zq5Var2 = zq5Var;
                    }
                    ll5 ll5VarK = y06.K(ll5VarF, (h13) objP3);
                    nb0 nb0Var = t.j0;
                    b85 b85VarC = de0.c(nb0Var, false);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    ll5 ll5VarB = bi1.B(b33Var3, ll5VarK);
                    ff1.l.getClass();
                    b33Var3.e0();
                    boolean z2 = b33Var3.T;
                    do3 do3Var = p74.W0;
                    if (z2) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    ne1 ne1Var4 = t.O0;
                    nl8.B(b33Var3, ne1Var4, b85VarC);
                    ne1 ne1Var5 = t.N0;
                    nl8.B(b33Var3, ne1Var5, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var6 = t.P0;
                    nl8.B(b33Var3, ne1Var6, numValueOf);
                    nl8.y(b33Var3);
                    ne1 ne1Var7 = t.M0;
                    nl8.B(b33Var3, ne1Var7, ll5VarB);
                    ll5 ll5VarF2 = l68.f(il5Var, 1.0f);
                    vs vsVar2 = rw.e;
                    lb0 lb0Var2 = t.v0;
                    k76 k76Var3 = k76Var;
                    x13 x13Var14 = x13Var9;
                    ka1 ka1VarA = ia1.a(vsVar2, lb0Var2, b33Var3, 0);
                    int iHashCode2 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM2 = b33Var3.m();
                    ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarF2);
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, ne1Var4, ka1VarA);
                    nl8.B(b33Var3, ne1Var5, sb6VarM2);
                    fo0.t(iHashCode2, b33Var3, ne1Var6, b33Var3);
                    nl8.B(b33Var3, ne1Var7, ll5VarB2);
                    ma1 ma1Var2 = ma1.b;
                    ll5 ll5VarH = l68.h(l68.f(il5Var, 1.0f), f3);
                    b85 b85VarC2 = de0.c(nb0Var, false);
                    int iHashCode3 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM3 = b33Var3.m();
                    ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarH);
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, ne1Var4, b85VarC2);
                    nl8.B(b33Var3, ne1Var5, sb6VarM3);
                    fo0.t(iHashCode3, b33Var3, ne1Var6, b33Var3);
                    nl8.B(b33Var3, ne1Var7, ll5VarB3);
                    pe0 pe0Var2 = pe0.a;
                    if (x13Var8 != null) {
                        b33Var3.b0(1561282211);
                        x13Var8.d(pe0Var2, b33Var3, Integer.valueOf(((i6 >> 6) & 112) | 6));
                        b33Var3.q(false);
                        pe0Var = pe0Var2;
                        ne1Var2 = ne1Var7;
                        ne1Var = ne1Var5;
                        ma1Var = ma1Var2;
                        i7 = 6;
                    } else if (str2 != null) {
                        b33Var3.b0(1155158631);
                        i7 = 6;
                        k02.a(str2, l68.c, kj1.a, b33Var3, i11 | 1573296);
                        b33Var3.q(false);
                        pe0Var = pe0Var2;
                        ne1Var2 = ne1Var7;
                        ne1Var = ne1Var5;
                        ma1Var = ma1Var2;
                    } else {
                        i7 = 6;
                        b33Var3.b0(1561288704);
                        ma1Var = ma1Var2;
                        ll5 ll5VarH2 = bi1.h(l68.c, k76Var3.c, oz.z);
                        b85 b85VarC3 = de0.c(t.n0, false);
                        int iHashCode4 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM4 = b33Var3.m();
                        ll5 ll5VarB4 = bi1.B(b33Var3, ll5VarH2);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(do3Var);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, ne1Var4, b85VarC3);
                        nl8.B(b33Var3, ne1Var5, sb6VarM4);
                        fo0.t(iHashCode4, b33Var3, ne1Var6, b33Var3);
                        nl8.B(b33Var3, ne1Var7, ll5VarB4);
                        hl3 hl3VarJ = y32.J();
                        e86 e86Var = di3.a;
                        hl3 hl3VarD = um2.d(hl3VarJ, "queue_music");
                        long j6 = k76Var3.f;
                        ne1Var = ne1Var5;
                        ne1Var2 = ne1Var7;
                        b33Var2 = b33Var3;
                        x13Var10 = x13Var8;
                        j4 = j3;
                        pe0Var = pe0Var2;
                        k76Var3 = k76Var3;
                        ne1Var3 = ne1Var6;
                        f2 = fD;
                        vsVar = vsVar2;
                        lb0Var = lb0Var2;
                        fi3.a(hl3VarD, null, l68.m(il5Var, 72.0f), j6, b33Var2, 432, 0);
                        b33Var2.q(true);
                        b33Var2.q(false);
                        mp2 mp2Var = l68.c;
                        g76 g76Var = new g76(Float.valueOf(0.0f), new p81(p81.c(((p81) zq5Var2.getValue()).a, 0.0f)));
                        g76 g76Var2 = new g76(Float.valueOf(0.4f), new p81(p81.c(((p81) zq5Var2.getValue()).a, 0.0f)));
                        g76 g76Var3 = new g76(Float.valueOf(0.7f), new p81(p81.c(((p81) zq5Var2.getValue()).a, 0.62f)));
                        g76 g76Var4 = new g76(Float.valueOf(0.88f), new p81(p81.c(((p81) zq5Var2.getValue()).a, 0.94f)));
                        Float fValueOf = Float.valueOf(1.0f);
                        p81 p81Var2 = (p81) zq5Var2.getValue();
                        long j7 = p81Var2.a;
                        de0.a(bi1.g(mp2Var, n69.G(new g76[]{g76Var, g76Var2, g76Var3, g76Var4, new g76(fValueOf, p81Var2)}, 0.0f, 0.0f, 14)), b33Var2, 0);
                        de0.a(bi1.g(l68.h(l68.f(il5Var, 1.0f), f2), n69.F(r55.Z(new p81(p81.c(j4, 0.8f)), new p81(p81.c(j4, 0.4f)), new p81(p81.c(j4, 0.0f))), 0.0f, 0.0f, 14)), b33Var2, 0);
                        x13Var14.d(pe0Var, b33Var2, Integer.valueOf(i7 | ((i6 >> 9) & 112)));
                        b33Var2.q(true);
                        ll5 ll5VarF3 = l68.f(il5Var, 1.0f);
                        ll5VarF3.getClass();
                        ll5 ll5VarH0 = rr5.h0(O(ll5VarF3, new oe1((byte) 7)), 20.0f, 0.0f, 2);
                        ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var2, 0);
                        int iHashCode5 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM5 = b33Var2.m();
                        ll5 ll5VarB5 = bi1.B(b33Var2, ll5VarH0);
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.n0();
                        } else {
                            b33Var2.l(do3Var);
                        }
                        nl8.B(b33Var2, ne1Var4, ka1VarA2);
                        nl8.B(b33Var2, ne1Var, sb6VarM5);
                        fo0.t(iHashCode5, b33Var2, ne1Var3, b33Var2);
                        nl8.B(b33Var2, ne1Var2, ll5VarB5);
                        b89 b89Var = ((dh9) b33Var2.k(i89.b)).m;
                        ll5Var2 = il5Var;
                        b33 b33Var4 = b33Var2;
                        x13Var6 = x13Var14;
                        x13Var4 = x13Var10;
                        z69.b(str, null, k76Var3.e, 0L, null, 0L, null, 0L, 2, false, 2, 0, b89Var, b33Var4, i6 & 14, 24960, 110586);
                        b33Var = b33Var4;
                        x13Var11 = x13Var3;
                        x13Var11.d(ma1Var, b33Var, Integer.valueOf(i7 | ((i6 >> 12) & 112)));
                        b33Var.q(true);
                        b33Var.q(true);
                        b33Var.q(true);
                    }
                    b33Var2 = b33Var3;
                    x13Var10 = x13Var8;
                    f2 = fD;
                    j4 = j3;
                    vsVar = vsVar2;
                    ne1Var3 = ne1Var6;
                    lb0Var = lb0Var2;
                    mp2 mp2Var2 = l68.c;
                    g76 g76Var5 = new g76(Float.valueOf(0.0f), new p81(p81.c(((p81) zq5Var2.getValue()).a, 0.0f)));
                    g76 g76Var22 = new g76(Float.valueOf(0.4f), new p81(p81.c(((p81) zq5Var2.getValue()).a, 0.0f)));
                    g76 g76Var32 = new g76(Float.valueOf(0.7f), new p81(p81.c(((p81) zq5Var2.getValue()).a, 0.62f)));
                    g76 g76Var42 = new g76(Float.valueOf(0.88f), new p81(p81.c(((p81) zq5Var2.getValue()).a, 0.94f)));
                    Float fValueOf2 = Float.valueOf(1.0f);
                    p81 p81Var22 = (p81) zq5Var2.getValue();
                    long j72 = p81Var22.a;
                    de0.a(bi1.g(mp2Var2, n69.G(new g76[]{g76Var5, g76Var22, g76Var32, g76Var42, new g76(fValueOf2, p81Var22)}, 0.0f, 0.0f, 14)), b33Var2, 0);
                    de0.a(bi1.g(l68.h(l68.f(il5Var, 1.0f), f2), n69.F(r55.Z(new p81(p81.c(j4, 0.8f)), new p81(p81.c(j4, 0.4f)), new p81(p81.c(j4, 0.0f))), 0.0f, 0.0f, 14)), b33Var2, 0);
                    x13Var14.d(pe0Var, b33Var2, Integer.valueOf(i7 | ((i6 >> 9) & 112)));
                    b33Var2.q(true);
                    ll5 ll5VarF32 = l68.f(il5Var, 1.0f);
                    ll5VarF32.getClass();
                    ll5 ll5VarH02 = rr5.h0(O(ll5VarF32, new oe1((byte) 7)), 20.0f, 0.0f, 2);
                    ka1 ka1VarA22 = ia1.a(vsVar, lb0Var, b33Var2, 0);
                    int iHashCode52 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM52 = b33Var2.m();
                    ll5 ll5VarB52 = bi1.B(b33Var2, ll5VarH02);
                    b33Var2.e0();
                    if (b33Var2.T) {
                    }
                    nl8.B(b33Var2, ne1Var4, ka1VarA22);
                    nl8.B(b33Var2, ne1Var, sb6VarM52);
                    fo0.t(iHashCode52, b33Var2, ne1Var3, b33Var2);
                    nl8.B(b33Var2, ne1Var2, ll5VarB52);
                    b89 b89Var2 = ((dh9) b33Var2.k(i89.b)).m;
                    ll5Var2 = il5Var;
                    b33 b33Var42 = b33Var2;
                    x13Var6 = x13Var14;
                    x13Var4 = x13Var10;
                    z69.b(str, null, k76Var3.e, 0L, null, 0L, null, 0L, 2, false, 2, 0, b89Var2, b33Var42, i6 & 14, 24960, 110586);
                    b33Var = b33Var42;
                    x13Var11 = x13Var3;
                    x13Var11.d(ma1Var, b33Var, Integer.valueOf(i7 | ((i6 >> 12) & 112)));
                    b33Var.q(true);
                    b33Var.q(true);
                    b33Var.q(true);
                } else {
                    b33Var = b33Var3;
                    b33Var.V();
                    ll5Var2 = ll5Var;
                    x13Var6 = x13Var5;
                }
                final x13 x13Var15 = x13Var4;
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final ll5 ll5Var3 = ll5Var2;
                    final x13 x13Var16 = x13Var11;
                    zb7VarU.d = new v13() { // from class: r93
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            y76.n(str, str2, ll5Var3, x13Var15, x13Var6, x13Var16, (lf1) obj, o42.t0(i2 | 1), i3);
                            return dj9.a;
                        }
                    };
                    return;
                }
                return;
            }
            i8 |= 24576;
            x13Var5 = x13Var2;
            if ((196608 & i2) == 0) {
            }
            i6 = i8;
            if (b33Var3.S(i6 & 1, (i6 & 74899) != 74898)) {
            }
            final x13 x13Var152 = x13Var4;
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        x13Var4 = x13Var;
        i5 = i3 & 16;
        if (i5 != 0) {
        }
        x13Var5 = x13Var2;
        if ((196608 & i2) == 0) {
        }
        i6 = i8;
        if (b33Var3.S(i6 & 1, (i6 & 74899) != 74898)) {
        }
        final x13 x13Var1522 = x13Var4;
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x022b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void o(zb0 zb0Var, ni2 ni2Var, np9 np9Var, int i2, my5 my5Var) throws m00 {
        int i3;
        char c2;
        byte[][] bArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        byte[][] bArr2 = (byte[][]) my5Var.h0;
        int i12 = my5Var.Y;
        int i13 = my5Var.Z;
        for (byte[] bArr3 : bArr2) {
            Arrays.fill(bArr3, (byte) -1);
        }
        int length = q[0].length;
        v(0, 0, my5Var);
        int i14 = i12 - length;
        v(i14, 0, my5Var);
        v(0, i14, my5Var);
        u(0, 7, my5Var);
        int i15 = i12 - 8;
        u(i15, 7, my5Var);
        u(0, i15, my5Var);
        w(7, 0, my5Var);
        int i16 = i13 - 8;
        w(i16, 0, my5Var);
        int i17 = i13 - 7;
        w(7, i17, my5Var);
        if (my5Var.q(8, i16) == 0) {
            throw new m00();
        }
        my5Var.r(8, i16, 1);
        byte b2 = np9Var.a;
        if (b2 < 2) {
            i3 = 0;
            c2 = 1;
        } else {
            i3 = 0;
            int[] iArr = s[b2 - 1];
            c2 = 1;
            int length2 = iArr.length;
            int i18 = 0;
            while (i18 < length2) {
                int i19 = iArr[i18];
                if (i19 >= 0) {
                    int length3 = iArr.length;
                    int i20 = 0;
                    while (i20 < length3) {
                        int i21 = iArr[i20];
                        if (i21 >= 0 && G(my5Var.q(i21, i19))) {
                            int i22 = i21 - 2;
                            int i23 = i19 - 2;
                            bArr = bArr2;
                            i4 = i12;
                            int i24 = 0;
                            while (true) {
                                if (i24 >= 5) {
                                    break;
                                }
                                int[] iArr2 = r[i24];
                                int i25 = i24;
                                int i26 = 0;
                                for (int i27 = 5; i26 < i27; i27 = 5) {
                                    int i28 = i26;
                                    my5Var.r(i22 + i26, i23 + i25, iArr2[i28]);
                                    i26 = i28 + 1;
                                    length3 = length3;
                                }
                                i24 = i25 + 1;
                            }
                        } else {
                            bArr = bArr2;
                            i4 = i12;
                        }
                        i20++;
                        bArr2 = bArr;
                        i12 = i4;
                        length3 = length3;
                    }
                }
                i18++;
                bArr2 = bArr2;
                i12 = i12;
            }
        }
        byte[][] bArr4 = bArr2;
        int i29 = i12;
        int i30 = 8;
        while (i30 < i15) {
            int i31 = i30 + 1;
            int i32 = i31 % 2;
            if (G(my5Var.q(i30, 6))) {
                my5Var.r(i30, 6, i32);
            }
            if (G(my5Var.q(6, i30))) {
                my5Var.r(6, i30, i32);
            }
            i30 = i31;
        }
        zb0 zb0Var2 = new zb0();
        if (i2 < 0 || i2 >= 8) {
            throw new m00("Invalid mask pattern");
        }
        int i33 = (ni2Var.X << 3) | i2;
        zb0Var2.b(i33, 5);
        zb0Var2.b(p(i33, 1335), 10);
        zb0 zb0Var3 = new zb0();
        zb0Var3.b(21522, 15);
        if (zb0Var2.Y != zb0Var3.Y) {
            qi0.n("Sizes don't match");
            return;
        }
        int i34 = i3;
        while (true) {
            int[] iArr3 = zb0Var2.X;
            if (i34 >= iArr3.length) {
                break;
            }
            iArr3[i34] = iArr3[i34] ^ zb0Var3.X[i34];
            i34++;
        }
        if (zb0Var2.Y != 15) {
            throw new m00("should not happen but we got: " + zb0Var2.Y);
        }
        int i35 = i3;
        while (true) {
            int i36 = zb0Var2.Y;
            if (i35 >= i36) {
                break;
            }
            boolean zD = zb0Var2.d((i36 - 1) - i35);
            int[] iArr4 = t[i35];
            int i37 = iArr4[i3];
            byte[] bArr5 = bArr4[iArr4[c2]];
            byte b3 = zD ? (byte) 1 : (byte) 0;
            bArr5[i37] = b3;
            if (i35 < 8) {
                i11 = (i29 - i35) - 1;
                i10 = 8;
            } else {
                i10 = (i35 - 8) + i17;
                i11 = 8;
            }
            bArr4[i10][i11] = b3;
            i35++;
        }
        if (b2 >= 7) {
            zb0 zb0Var4 = new zb0();
            zb0Var4.b(b2, 6);
            zb0Var4.b(p(b2, 7973), 12);
            if (zb0Var4.Y != 18) {
                throw new m00("should not happen but we got: " + zb0Var4.Y);
            }
            int i38 = 17;
            for (int i39 = i3; i39 < 6; i39++) {
                for (int i40 = i3; i40 < 3; i40++) {
                    boolean zD2 = zb0Var4.d(i38);
                    i38--;
                    int i41 = (i13 - 11) + i40;
                    byte[] bArr6 = bArr4[i41];
                    byte b4 = zD2 ? (byte) 1 : (byte) 0;
                    bArr6[i39] = b4;
                    bArr4[i39][i41] = b4;
                }
            }
        }
        int i42 = i29 - 1;
        int i43 = i13 - 1;
        int i44 = i3;
        int i45 = -1;
        while (i42 > 0) {
            if (i42 == 6) {
                i42--;
            }
            while (i43 >= 0 && i43 < i13) {
                for (int i46 = i3; i46 < 2; i46++) {
                    int i47 = i42 - i46;
                    if (G(my5Var.q(i47, i43))) {
                        if (i44 < zb0Var.Y) {
                            boolean zD3 = zb0Var.d(i44);
                            i44++;
                            i5 = zD3;
                        } else {
                            i5 = i3;
                        }
                        if (i2 != -1) {
                            switch (i2) {
                                case 0:
                                    i6 = i43 + i47;
                                    i7 = i6 & 1;
                                    if (i7 == 0) {
                                        i5 = ~i5;
                                        break;
                                    }
                                    break;
                                case 1:
                                    i7 = i43 & 1;
                                    if (i7 == 0) {
                                    }
                                    break;
                                case 2:
                                    i7 = i47 % 3;
                                    if (i7 == 0) {
                                    }
                                    break;
                                case 3:
                                    i7 = (i43 + i47) % 3;
                                    if (i7 == 0) {
                                    }
                                    break;
                                case 4:
                                    i7 = ((i47 / 3) + (i43 / 2)) & 1;
                                    if (i7 == 0) {
                                    }
                                    break;
                                case 5:
                                    int i48 = i43 * i47;
                                    i7 = (i48 % 3) + (i48 & 1);
                                    if (i7 == 0) {
                                    }
                                    break;
                                case 6:
                                    int i49 = i43 * i47;
                                    i8 = i49 & 1;
                                    i9 = i49 % 3;
                                    i6 = i9 + i8;
                                    i7 = i6 & 1;
                                    if (i7 == 0) {
                                    }
                                    break;
                                case 7:
                                    i9 = (i43 * i47) % 3;
                                    i8 = (i43 + i47) & 1;
                                    i6 = i9 + i8;
                                    i7 = i6 & 1;
                                    if (i7 == 0) {
                                    }
                                    break;
                                default:
                                    qi0.n(u06.k(i2, "Invalid mask pattern: "));
                                    return;
                            }
                        }
                        bArr4[i43][i47] = (byte) i5;
                    }
                }
                i43 += i45;
            }
            i45 = -i45;
            i43 += i45;
            i42 -= 2;
        }
        if (i44 == zb0Var.Y) {
            return;
        }
        throw new m00("Not all bits consumed: " + i44 + '/' + zb0Var.Y);
    }

    public static int p(int i2, int i3) {
        if (i3 == 0) {
            qi0.n("0 polynomial");
            return 0;
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i3);
        int i4 = 32 - iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2 = i2 << (31 - iNumberOfLeadingZeros);
        while (32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2) >= i4) {
            iNumberOfLeadingZeros2 ^= i3 << ((32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2)) - i4);
        }
        return iNumberOfLeadingZeros2;
    }

    public static void q(int i2) {
        if (2 > i2 || i2 >= 37) {
            StringBuilder sbN = um2.n("radix ", i2, " was not in valid range ");
            sbN.append(new ps3(2, 36, 1));
            throw new IllegalArgumentException(sbN.toString());
        }
    }

    public static final String r(long j2) {
        if (j2 <= 0) {
            return null;
        }
        long j3 = j2 / 3600;
        long j4 = (j2 % 3600) / 60;
        long j5 = j2 % 60;
        return j3 > 0 ? String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5)}, 3)) : String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5)}, 2));
    }

    public static final Object s(ek1 ek1Var, ks2 ks2Var, f13 f13Var, x13 x13Var, js2[] js2VarArr) {
        qa1 qa1Var = new qa1(null, ks2Var, f13Var, x13Var, js2VarArr);
        ls2 ls2Var = new ls2(ek1Var, ek1Var.z());
        Object objH = ur8.h(ls2Var, true, ls2Var, qa1Var);
        return objH == jm1.X ? objH : dj9.a;
    }

    public static lw2 t(Context context) {
        ProviderInfo providerInfo;
        jw2 jw2Var;
        ApplicationInfo applicationInfo;
        byte b2 = 29;
        zh0 qv1Var = Build.VERSION.SDK_INT >= 28 ? new qv1(b2) : new zh0(b2);
        PackageManager packageManager = context.getPackageManager();
        d6.v("Package manager required to locate emoji font provider", packageManager);
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            jw2Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrQ = qv1Var.q(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrQ) {
                    arrayList.add(signature.toByteArray());
                }
                jw2Var = new jw2(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
            }
        }
        if (jw2Var == null) {
            return null;
        }
        return new lw2(new kw2(context, jw2Var));
    }

    public static void u(int i2, int i3, my5 my5Var) throws m00 {
        for (int i4 = 0; i4 < 8; i4++) {
            int i5 = i2 + i4;
            if (!G(my5Var.q(i5, i3))) {
                throw new m00();
            }
            my5Var.r(i5, i3, 0);
        }
    }

    public static void v(int i2, int i3, my5 my5Var) {
        for (int i4 = 0; i4 < 7; i4++) {
            int[] iArr = q[i4];
            for (int i5 = 0; i5 < 7; i5++) {
                my5Var.r(i2 + i5, i3 + i4, iArr[i5]);
            }
        }
    }

    public static void w(int i2, int i3, my5 my5Var) throws m00 {
        for (int i4 = 0; i4 < 7; i4++) {
            int i5 = i3 + i4;
            if (!G(my5Var.q(i2, i5))) {
                throw new m00();
            }
            my5Var.r(i2, i5, 0);
        }
    }

    public static final boolean x(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final wd9 y(w57 w57Var, cp cpVar) {
        w57Var.getClass();
        int length = cpVar.Y.length();
        int length2 = cpVar.Y.length();
        int iMin = Math.min(length, 100);
        for (int i2 = 0; i2 < iMin; i2++) {
            Y(i2, length2, i2);
        }
        Y(length, length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i3 = 0; i3 < iMin2; i3++) {
            Z(i3, length, i3);
        }
        Z(length2, length, length2);
        return new wd9(cpVar, new j00(cpVar.Y.length(), cpVar.Y.length()));
    }

    public static final hl3 z() {
        hl3 hl3Var = y;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Album", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 2.0f);
        w86VarD.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        w86VarD.l(4.48f, 10.0f, 10.0f, 10.0f);
        w86VarD.l(10.0f, -4.48f, 10.0f, -10.0f);
        w86VarD.k(17.52f, 2.0f, 12.0f, 2.0f);
        w86VarD.c();
        w86VarD.j(12.0f, 16.5f);
        w86VarD.e(-2.49f, 0.0f, -4.5f, -2.01f, -4.5f, -4.5f);
        w86VarD.k(9.51f, 7.5f, 12.0f, 7.5f);
        w86VarD.l(4.5f, 2.01f, 4.5f, 4.5f);
        w86VarD.l(-2.01f, 4.5f, -4.5f, 4.5f);
        w86VarD.c();
        w86VarD.j(12.0f, 11.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        y = hl3VarD;
        return hl3VarD;
    }
}

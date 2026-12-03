package defpackage;

import ai.onnxruntime.R;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.util.Size;
import android.util.SizeF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ah {
    public static final us c;
    public static final ce1 g;
    public static final ce1 i;
    public static final ce1 j;
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final us b = new us(0);
    public static final t91 d = new t91();
    public static final ba1 e = new ba1();
    public static final ce1 f = new ce1(636288403, false, new he1(0 == true ? 1 : 0));
    public static final ce1 h = new ce1(1451595538, false, new ke1(8));
    public static final ln0 k = new ln0(6, "NO_OWNER", 0 == true ? 1 : 0);
    public static final StackTraceElement[] l = new StackTraceElement[0];
    public static final mu8 m = new mu8(12);

    /* JADX WARN: Multi-variable type inference failed */
    static {
        byte b2 = 1;
        c = new us(b2);
        g = new ce1(-1357803046, false, new he1(b2));
        byte b3 = 5;
        i = new ce1(-1548712596, false, new me1(b3));
        j = new ce1(-1759434350, false, new ne1(b3));
    }

    public static View A(View view, int i2) throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = rg.T1;
            if (declaredMethod == null) {
                declaredMethod = Class.forName("android.view.View").getDeclaredMethod("getAccessibilityViewId", null);
                rg.T1 = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            if (tt3.o0(declaredMethod.invoke(view, null), Integer.valueOf(i2))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View viewA = A(viewGroup.getChildAt(i3), i2);
                    if (viewA != null) {
                        return viewA;
                    }
                }
            }
        }
        return null;
    }

    public static boolean B() {
        try {
            if (rg.N1 == null) {
                rg.N1 = Class.forName("android.os.SystemProperties");
            }
            Method declaredMethod = rg.O1;
            if (declaredMethod == null) {
                Class cls = rg.N1;
                declaredMethod = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                rg.O1 = declaredMethod;
            }
            Object objInvoke = declaredMethod != null ? declaredMethod.invoke(null, "debug.layout", Boolean.FALSE) : null;
            return tt3.o0(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    public static rq0 C(p63 p63Var, boolean z, f30 f30Var) {
        if (z && f30Var != null) {
            return new rq0(dp0.Y, f30Var);
        }
        if (tt3.o0(p63Var, n63.b)) {
            return new rq0(dp0.Z, f30Var);
        }
        if (tt3.o0(p63Var, m63.b)) {
            return new rq0(dp0.X, f30Var);
        }
        return null;
    }

    public static void D(yx yxVar) {
        if (yx.i == null) {
            yx.i = new yx();
            vx vxVar = new vx("Okio Watchdog");
            vxVar.setDaemon(true);
            vxVar.start();
        }
        long jNanoTime = System.nanoTime();
        long j2 = yxVar.c;
        boolean z = yxVar.a;
        if (j2 != 0 && z) {
            yxVar.g = Math.min(j2, yxVar.c() - jNanoTime) + jNanoTime;
        } else if (j2 != 0) {
            yxVar.g = jNanoTime + j2;
        } else {
            if (!z) {
                throw new AssertionError();
            }
            yxVar.g = yxVar.c();
        }
        jd1 jd1Var = yx.h;
        int i2 = jd1Var.Y + 1;
        jd1Var.Y = i2;
        yx[] yxVarArr = (yx[]) jd1Var.Z;
        if (i2 == yxVarArr.length) {
            yx[] yxVarArr2 = new yx[i2 * 2];
            rt.B0(0, 0, 14, yxVarArr, yxVarArr2);
            jd1Var.Z = yxVarArr2;
        }
        jd1Var.n(i2, yxVar);
        if (yxVar.f == 1) {
            yx.k.signal();
        }
    }

    public static final String E(sp5 sp5Var) {
        if (sp5Var instanceof oc9) {
            return u06.m("t:", ((oc9) sp5Var).a);
        }
        if (sp5Var instanceof bc) {
            return u06.m("a:", ((bc) sp5Var).a);
        }
        if (sp5Var instanceof yt) {
            return u06.m("r:", ((yt) sp5Var).a);
        }
        if (sp5Var instanceof nj6) {
            return u06.m("p:", ((nj6) sp5Var).a);
        }
        k91.d();
        return null;
    }

    public static final ll5 F(ll5 ll5Var, t44 t44Var, bb4 bb4Var, q26 q26Var, boolean z, boolean z2) {
        return ll5Var.c(new eb4(t44Var, bb4Var, q26Var, z, z2));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static i51 G(x34 x34Var) {
        Integer numE;
        String strA;
        if (x34Var != null) {
            Object obj = x34Var.get("k");
            c44 c44Var = obj instanceof c44 ? (c44) obj : null;
            if (tt3.o0(c44Var != null ? c44Var.a() : null, "head")) {
                Object obj2 = x34Var.get("format");
                c44 c44Var2 = obj2 instanceof c44 ? (c44) obj2 : null;
                if (tt3.o0(c44Var2 != null ? c44Var2.a() : null, "auvalys-cloud")) {
                    Object obj3 = x34Var.get("v");
                    c44 c44Var3 = obj3 instanceof c44 ? (c44) obj3 : null;
                    if (c44Var3 != null && (numE = i34.e(c44Var3)) != null) {
                        int iIntValue = numE.intValue();
                        Object obj4 = x34Var.get("app");
                        c44 c44Var4 = obj4 instanceof c44 ? (c44) obj4 : null;
                        if (c44Var4 != null && !c44Var4.b()) {
                        }
                        Object obj5 = x34Var.get("dev");
                        c44 c44Var5 = obj5 instanceof c44 ? (c44) obj5 : null;
                        if (c44Var5 == null) {
                            strA = null;
                        } else {
                            if (!c44Var5.b()) {
                                c44Var5 = null;
                            }
                            if (c44Var5 != null) {
                                strA = c44Var5.a();
                            }
                        }
                        Object obj6 = x34Var.get("counts");
                        x34 x34Var2 = obj6 instanceof x34 ? (x34) obj6 : null;
                        d51 d51Var = new d51(eh9.s0(x34Var2, "songs"), eh9.s0(x34Var2, "playlists"), eh9.s0(x34Var2, "liked"), eh9.s0(x34Var2, "library"), eh9.s0(x34Var2, "plays"), eh9.s0(x34Var2, "albums"), eh9.s0(x34Var2, "artists"), eh9.s0(x34Var2, "podcasts"), eh9.s0(x34Var2, "lyrics"));
                        Object obj7 = x34Var.get("months");
                        c44 c44Var6 = obj7 instanceof c44 ? (c44) obj7 : null;
                        if (c44Var6 != null) {
                            try {
                                Long.valueOf(i34.h(c44Var6));
                            } catch (f34 unused) {
                            }
                        }
                        return new i51(iIntValue, strA, d51Var);
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static gi0 H(i93 i93Var) throws NumberFormatException {
        int i2;
        int i3;
        int i4;
        String string;
        i93 i93Var2 = i93Var;
        int size = i93Var2.size();
        int i5 = 0;
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int iY = -1;
        int iY2 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int iY3 = -1;
        int iY4 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i5 < size) {
            String strB = i93Var2.b(i5);
            String strF = i93Var2.f(i5);
            if (zp8.G(strB, "Cache-Control")) {
                if (str == null) {
                    str = strF;
                }
                i2 = 0;
                while (i2 < strF.length()) {
                    int length = strF.length();
                    int length2 = i2;
                    while (true) {
                        if (length2 >= length) {
                            i3 = size;
                            length2 = strF.length();
                            break;
                        }
                        i3 = size;
                        if (rp8.S("=,;", strF.charAt(length2))) {
                            break;
                        }
                        length2++;
                        size = i3;
                    }
                    String string2 = rp8.D0(strF.substring(i2, length2)).toString();
                    if (length2 == strF.length() || strF.charAt(length2) == ',' || strF.charAt(length2) == ';') {
                        i4 = length2 + 1;
                        string = null;
                    } else {
                        int length3 = length2 + 1;
                        byte[] bArr = zn9.a;
                        int length4 = strF.length();
                        while (true) {
                            if (length3 < length4) {
                                char cCharAt = strF.charAt(length3);
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length3++;
                            } else {
                                length3 = strF.length();
                                break;
                            }
                        }
                        if (length3 >= strF.length() || strF.charAt(length3) != '\"') {
                            int length5 = strF.length();
                            int length6 = length3;
                            while (true) {
                                if (length6 >= length5) {
                                    length6 = strF.length();
                                    break;
                                }
                                int i6 = length5;
                                if (rp8.S(",;", strF.charAt(length6))) {
                                    break;
                                }
                                length6++;
                                length5 = i6;
                            }
                            int i7 = length6;
                            string = rp8.D0(strF.substring(length3, length6)).toString();
                            i4 = i7;
                        } else {
                            int i8 = length3 + 1;
                            int iB0 = rp8.b0(strF, '\"', i8, 4);
                            string = strF.substring(i8, iB0);
                            i4 = iB0 + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(string2)) {
                        i2 = i4;
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(string2)) {
                        i2 = i4;
                        z3 = true;
                    } else {
                        if ("max-age".equalsIgnoreCase(string2)) {
                            iY = zn9.y(-1, string);
                        } else if ("s-maxage".equalsIgnoreCase(string2)) {
                            iY2 = zn9.y(-1, string);
                        } else if ("private".equalsIgnoreCase(string2)) {
                            i2 = i4;
                            z4 = true;
                        } else if ("public".equalsIgnoreCase(string2)) {
                            i2 = i4;
                            z5 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(string2)) {
                            i2 = i4;
                            z6 = true;
                        } else if ("max-stale".equalsIgnoreCase(string2)) {
                            iY3 = zn9.y(Integer.MAX_VALUE, string);
                        } else if ("min-fresh".equalsIgnoreCase(string2)) {
                            iY4 = zn9.y(-1, string);
                        } else if ("only-if-cached".equalsIgnoreCase(string2)) {
                            i2 = i4;
                            z7 = true;
                        } else if ("no-transform".equalsIgnoreCase(string2)) {
                            i2 = i4;
                            z8 = true;
                        } else if ("immutable".equalsIgnoreCase(string2)) {
                            i2 = i4;
                            z9 = true;
                        }
                        i2 = i4;
                    }
                    size = i3;
                }
                i5++;
                i93Var2 = i93Var;
                size = size;
            } else if (!zp8.G(strB, "Pragma")) {
                i5++;
                i93Var2 = i93Var;
                size = size;
            }
            z = false;
            i2 = 0;
            while (i2 < strF.length()) {
            }
            i5++;
            i93Var2 = i93Var;
            size = size;
        }
        return new gi0(z2, z3, iY, iY2, z4, z5, z6, iY3, iY4, z7, z8, z9, !z ? null : str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0080 A[PHI: r5
      0x0080: PHI (r5v8 char) = (r5v6 char), (r5v7 char) binds: [B:19:0x007e, B:22:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static hq1 I(String str) {
        int i2;
        str.getClass();
        List listR0 = rp8.r0(rp8.m0(str, "\ufeff"), new char[]{'\n'});
        ArrayList arrayList = new ArrayList(j81.r0(listR0, 10));
        Iterator it = listR0.iterator();
        while (it.hasNext()) {
            arrayList.add(rp8.G0((String) it.next(), '\r'));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (!rp8.e0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return new hq1(ge2.X);
        }
        String str2 = (String) i81.J0(arrayList2);
        char c2 = ',';
        if (!rp8.S(str2, ',')) {
            char c3 = ';';
            if (rp8.S(str2, ';')) {
                c2 = c3;
            } else {
                c3 = '\t';
                if (rp8.S(str2, '\t')) {
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            String str3 = (String) obj2;
            str3.getClass();
            ArrayList arrayList4 = new ArrayList();
            StringBuilder sb = new StringBuilder();
            int i5 = 0;
            boolean z = false;
            while (i5 < str3.length()) {
                char cCharAt = str3.charAt(i5);
                if (cCharAt == '\"' && z && (i2 = i5 + 1) < str3.length() && str3.charAt(i2) == '\"') {
                    sb.append('\"');
                    i5 = i2;
                } else if (cCharAt == '\"') {
                    z = !z;
                } else if (cCharAt != c2 || z) {
                    sb.append(cCharAt);
                } else {
                    arrayList4.add(rp8.D0(rp8.E0(rp8.D0(sb.toString()).toString(), '\"')).toString());
                    sb.setLength(0);
                }
                i5++;
            }
            arrayList4.add(rp8.D0(rp8.E0(rp8.D0(sb.toString()).toString(), '\"')).toString());
            arrayList3.add(arrayList4);
        }
        return new hq1(arrayList3);
    }

    public static final void J(float[] fArr, float[] fArr2) {
        float fZ = z(0, 0, fArr2, fArr);
        float fZ2 = z(0, 1, fArr2, fArr);
        float fZ3 = z(0, 2, fArr2, fArr);
        float fZ4 = z(0, 3, fArr2, fArr);
        float fZ5 = z(1, 0, fArr2, fArr);
        float fZ6 = z(1, 1, fArr2, fArr);
        float fZ7 = z(1, 2, fArr2, fArr);
        float fZ8 = z(1, 3, fArr2, fArr);
        float fZ9 = z(2, 0, fArr2, fArr);
        float fZ10 = z(2, 1, fArr2, fArr);
        float fZ11 = z(2, 2, fArr2, fArr);
        float fZ12 = z(2, 3, fArr2, fArr);
        float fZ13 = z(3, 0, fArr2, fArr);
        float fZ14 = z(3, 1, fArr2, fArr);
        float fZ15 = z(3, 2, fArr2, fArr);
        float fZ16 = z(3, 3, fArr2, fArr);
        fArr[0] = fZ;
        fArr[1] = fZ2;
        fArr[2] = fZ3;
        fArr[3] = fZ4;
        fArr[4] = fZ5;
        fArr[5] = fZ6;
        fArr[6] = fZ7;
        fArr[7] = fZ8;
        fArr[8] = fZ9;
        fArr[9] = fZ10;
        fArr[10] = fZ11;
        fArr[11] = fZ12;
        fArr[12] = fZ13;
        fArr[13] = fZ14;
        fArr[14] = fZ15;
        fArr[15] = fZ16;
    }

    public static final void K(float[] fArr, float f2, float f3, float[] fArr2) {
        l75.d(fArr2);
        l75.g(fArr2, f2, f3);
        J(fArr, fArr2);
    }

    public static final Object L(Object obj) {
        return obj instanceof hd1 ? x32.i(((hd1) obj).a) : obj;
    }

    public static final co M(fk7 fk7Var, hq2 hq2Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        boolean zG = b33Var.g(hq2Var);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = new fo(fk7Var, hq2Var);
            b33Var.k0(objP);
        }
        fo foVar = (fo) objP;
        byte b2 = 6;
        boolean zG2 = b33Var.g(foVar) | ((((i2 & 14) ^ 6) > 4 && b33Var.g(fk7Var)) || (i2 & 6) == 4);
        Object objP2 = b33Var.P();
        if (zG2 || objP2 == zh0Var) {
            objP2 = new k0(foVar, fk7Var, null, b2);
            b33Var.k0(objP2);
        }
        mj7.X(fk7Var, foVar, (v13) objP2, b33Var);
        boolean zG3 = b33Var.g(foVar);
        Object objP3 = b33Var.P();
        if (zG3 || objP3 == zh0Var) {
            objP3 = new co(foVar);
            b33Var.k0(objP3);
        }
        return (co) objP3;
    }

    public static rq0 N(k63 k63Var) {
        int i2 = k63Var.b;
        boolean z = k63Var.c;
        if (i2 != 6 && i2 != 1 && i2 != 2 && i2 != 4 && !z) {
            return new rq0(dp0.Z, P(i2));
        }
        return new rq0(!z ? dp0.Y : dp0.h0, (!z || i2 == 6 || i2 == 1 || i2 == 2 || i2 == 4) ? P(i2) : new f30(3));
    }

    public static final void O(k21 k21Var, String str) {
        String string;
        String str2 = "in the polymorphic scope of '" + k21Var.c() + '\'';
        if (str == null) {
            string = yf9.f('.', "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder sbO = um2.o("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            um2.v(sbO, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbO.append(k21Var.c());
            sbO.append("' has to be sealed and '@Serializable'.");
            string = sbO.toString();
        }
        throw new yx7(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0008  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x000c A[PHI: r1
      0x000c: PHI (r1v6 int) = (r1v0 int), (r1v1 int), (r1v2 int) binds: [B:8:0x000a, B:11:0x0010, B:30:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static f30 P(int i2) {
        int i3 = 6;
        if (i2 != 0) {
            int i4 = 1;
            if (i2 != 1) {
                if (i2 == 2) {
                    i3 = i4;
                } else {
                    i4 = 5;
                    if (i2 != 3) {
                        if (i2 == 4) {
                            i3 = 3;
                        } else if (i2 != 5) {
                            if (i2 == 6) {
                                i3 = 2;
                            } else {
                                i4 = 7;
                                if (i2 != 7 && i2 != 8) {
                                    if (i2 == 9) {
                                        i3 = 4;
                                    } else if (i2 != 10) {
                                        if (i2 != 11 && i2 != 12 && i2 != 13) {
                                            qi0.n("Unexpected CameraError: ".concat(ao0.a(i2)));
                                            return null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return new f30(i3);
    }

    public static String Q(int i2) {
        return i2 == 0 ? "Clear" : i2 == 1 ? "Src" : i2 == 2 ? "Dst" : i2 == 3 ? "SrcOver" : i2 == 4 ? "DstOver" : i2 == 5 ? "SrcIn" : i2 == 6 ? "DstIn" : i2 == 7 ? "SrcOut" : i2 == 8 ? "DstOut" : i2 == 9 ? "SrcAtop" : i2 == 10 ? "DstAtop" : i2 == 11 ? "Xor" : i2 == 12 ? "Plus" : i2 == 13 ? "Modulate" : i2 == 14 ? "Screen" : i2 == 15 ? "Overlay" : i2 == 16 ? "Darken" : i2 == 17 ? "Lighten" : i2 == 18 ? "ColorDodge" : i2 == 19 ? "ColorBurn" : i2 == 20 ? "HardLight" : i2 == 21 ? "Softlight" : i2 == 22 ? "Difference" : i2 == 23 ? "Exclusion" : i2 == 24 ? "Multiply" : i2 == 25 ? "Hue" : i2 == 26 ? "Saturation" : i2 == 27 ? "Color" : i2 == 28 ? "Luminosity" : "Unknown";
    }

    public static final void a(wp7 wp7Var, boolean z, lf1 lf1Var, int i2) {
        b33 b33Var;
        String str;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(182286182);
        byte b2 = 2;
        int i3 = (b33Var2.i(wp7Var) ? 4 : 2) | i2;
        boolean z2 = true;
        byte b3 = 0;
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            Map map = wp7Var.d;
            String str2 = (String) map.get("id");
            if (str2 == null) {
                str2 = "";
            }
            String str3 = (String) map.get("params");
            String str4 = (String) map.get("title");
            zf2 zf2Var = wp7Var.g;
            int i4 = i3 & 14;
            if (i4 != 4 && !b33Var2.i(wp7Var)) {
                z2 = false;
            }
            boolean zG = b33Var2.g(str2) | z2 | b33Var2.g(str3);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                objP = new vl2(wp7Var, str2, str3, b3);
                b33Var2.k0(objP);
            }
            f5a f5aVar = (f5a) zf2Var.a((h13) objP, "browse");
            bj1 bj1VarU = yd5.u(wp7Var.a.e, b33Var2);
            k94 k94VarA = m94.a(b33Var2);
            e5a e5aVarA = f5aVar.a();
            d5a d5aVar = e5aVarA instanceof d5a ? (d5a) e5aVarA : null;
            lf0 lf0Var = (lf0) (d5aVar != null ? d5aVar.a : null);
            if (lf0Var == null || (str = lf0Var.a) == null) {
                str = str4;
            }
            boolean zG2 = b33Var2.g(k94VarA);
            Object objP2 = b33Var2.P();
            if (zG2 || objP2 == zh0Var) {
                objP2 = new zv(k94VarA, b2);
                b33Var2.k0(objP2);
            }
            b33Var = b33Var2;
            e(wp7Var, str, (f13) objP2, rw.Y(-1310313547, new s8(f5aVar, bj1VarU, z, wp7Var, k94VarA), b33Var2), b33Var, 3080 | i4);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new lh(wp7Var, z, i2, (byte) 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b6 A[EDGE_INSN: B:75:0x00b6->B:44:0x00b6 BREAK  A[LOOP:1: B:41:0x00a8->B:76:?]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(wp7 wp7Var, m38 m38Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1701021886);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2 | (b33Var.i(m38Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            String strI = un9.i(R.string.explore_trending, b33Var);
            String str = m38Var.a;
            List list = m38Var.b;
            if (str == null || rp8.e0(str)) {
                strI = um2.h(b33Var, -1700501339, R.string.explore_charts, b33Var, false);
            } else if (zp8.G(str, "Trending")) {
                b33Var.b0(-1700498010);
                b33Var.q(false);
            } else {
                b33Var.b0(-1700496697);
                b33Var.q(false);
                strI = str == null ? "" : str;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof oc9) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                if (arrayList.isEmpty()) {
                    b33Var.b0(-1175069086);
                    b33Var.q(false);
                } else {
                    b33Var.b0(-1175277251);
                    gf8.w(strI, null, null, null, null, b33Var, 0, 62);
                    nc1.h(arrayList, wp7Var.c, 4, true, true, b33Var, 28032, 32);
                    b33Var.q(false);
                }
            } else if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    if (!((oc9) obj2).h) {
                        break;
                    }
                }
                if (arrayList.size() != list.size()) {
                }
            } else if (arrayList.size() != list.size()) {
                b33Var.b0(-1175578478);
                gf8.w(un9.i(R.string.explore_top_videos, b33Var), null, null, null, null, b33Var, 0, 62);
                z46 z46VarI = rr5.i(0.0f, 2);
                boolean zI = b33Var.i(arrayList) | ((i3 & 14) == 4 || b33Var.i(wp7Var));
                Object objP = b33Var.P();
                if (zI || objP == kf1.a) {
                    objP = new p70((Object) arrayList, (Object) wp7Var, (byte) 29);
                    b33Var.k0(objP);
                }
                e32.c(null, null, z46VarI, null, null, null, false, null, (h13) objP, b33Var, 384, 507);
                b33Var = b33Var;
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cy1(wp7Var, m38Var, i2, (byte) 9);
        }
    }

    public static final void c(wp7 wp7Var, lf1 lf1Var, int i2) {
        wp7 wp7Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1766333013);
        byte b2 = 2;
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        boolean z = true;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            zf2 zf2Var = wp7Var.g;
            int i4 = i3 & 14;
            if (i4 != 4 && !b33Var.i(wp7Var)) {
                z = false;
            }
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (z || objP == obj) {
                objP = new hw(wp7Var, b2);
                b33Var.k0(objP);
            }
            f5a f5aVar = (f5a) zf2Var.a((h13) objP, "charts");
            bj1 bj1VarU = yd5.u(wp7Var.a.e, b33Var);
            byte b3 = 3;
            wb4 wb4VarA = yb4.a(0, 3, b33Var);
            String strI = un9.i(R.string.explore_charts, b33Var);
            boolean zG = b33Var.g(wb4VarA);
            Object objP2 = b33Var.P();
            if (zG || objP2 == obj) {
                objP2 = new yv(wb4VarA, b3);
                b33Var.k0(objP2);
            }
            wp7Var2 = wp7Var;
            e(wp7Var2, strI, (f13) objP2, rw.Y(-757230172, new la4((Object) f5aVar, (Object) bj1VarU, (Object) wb4VarA, (Object) wp7Var, (byte) 12), b33Var), b33Var, 3080 | i4);
        } else {
            wp7Var2 = wp7Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var2, i2, (byte) 19);
        }
    }

    public static final void d(String str, String str2, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-996877828);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.g(str2) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            String strI = un9.i(R.string.recognition_cancel, b33Var);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new e87((byte) 12);
                b33Var.k0(objP);
            }
            s22.a(str, null, r55.Z(new d22(strI, false, false, (f13) objP, 62), new d22(str2, false, false, f13Var, 92)), f13Var2, null, false, null, b33Var, (i3 & 14) | 3120, 112);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq6(str, str2, f13Var, f13Var2, i2);
        }
    }

    public static final void e(wp7 wp7Var, String str, f13 f13Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1657273125);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2 | (b33Var.g(str) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            bl7.a(wp7Var.a, wp7Var.b, rw.Y(-200683854, new aw(ce1Var, wp7Var, str, f13Var, ((r02) b33Var.k(jg1.i)).a(), (byte) 1), b33Var), b33Var, 456);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bw(wp7Var, str, f13Var, ce1Var, i2, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(f13 f13Var, ll5 ll5Var, boolean z, bi3 bi3Var, aq5 aq5Var, p08 p08Var, v13 v13Var, lf1 lf1Var, int i2, int i3) {
        int i4;
        ll5 ll5Var2;
        int i5;
        boolean z2;
        int i6;
        aq5 aq5Var2;
        b33 b33Var;
        bi3 bi3Var2;
        p08 p08Var2;
        ll5 ll5Var3;
        boolean z3;
        aq5 aq5Var3;
        zb7 zb7VarU;
        int i7;
        boolean z4;
        int i8;
        boolean z5;
        p08 p08VarB;
        bi3 bi3Var3;
        ll5 ll5Var4;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1413012038);
        if ((i2 & 6) == 0) {
            i4 = (b33Var2.i(f13Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                ll5Var2 = ll5Var;
                i4 |= b33Var2.g(ll5Var2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else {
                if ((i2 & 384) == 0) {
                    z2 = z;
                    i4 |= b33Var2.h(z2) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i4 |= 1024;
                }
                i6 = i3 & 16;
                if (i6 == 0) {
                    if ((i2 & 24576) == 0) {
                        aq5Var2 = aq5Var;
                        i4 |= b33Var2.g(aq5Var2) ? 16384 : 8192;
                    }
                    if ((196608 & i2) == 0) {
                        i4 |= 65536;
                    }
                    if ((1572864 & i2) == 0) {
                        i4 |= b33Var2.i(v13Var) ? 1048576 : 524288;
                    }
                    if (b33Var2.S(i4 & 1, (599187 & i4) == 599186)) {
                        b33Var = b33Var2;
                        b33Var.V();
                        bi3Var2 = bi3Var;
                        p08Var2 = p08Var;
                        ll5Var3 = ll5Var2;
                        z3 = z2;
                        aq5Var3 = aq5Var2;
                    } else {
                        b33Var2.X();
                        if ((i2 & 1) == 0 || b33Var2.B()) {
                            ll5 ll5Var5 = i9 != 0 ? il5.b : ll5Var2;
                            boolean z6 = i5 == 0 ? z2 : true;
                            long j2 = ((p81) b33Var2.k(yi1.a)).a;
                            b91 b91Var = ((h75) b33Var2.k(j75.b)).a;
                            bi3 bi3Var4 = b91Var.b0;
                            if (bi3Var4 == null) {
                                i7 = -465921;
                                z4 = z6;
                                bi3Var4 = new bi3(j2, p81.c(j2, 0.38f));
                                b91Var.b0 = bi3Var4;
                            } else {
                                i7 = -465921;
                                z4 = z6;
                            }
                            long j3 = bi3Var4.a;
                            if (!di9.a(j3, j2)) {
                                long jC = p81.c(j2, 0.38f);
                                if (j2 == 16) {
                                    j2 = j3;
                                }
                                if (jC == 16) {
                                    jC = bi3Var4.b;
                                }
                                bi3Var4 = new bi3(j2, jC);
                            }
                            if (i6 != 0) {
                                aq5Var2 = null;
                            }
                            i8 = i4 & i7;
                            z5 = z4;
                            p08VarB = v08.b(6, b33Var2);
                            bi3Var3 = bi3Var4;
                            ll5Var4 = ll5Var5;
                        } else {
                            b33Var2.V();
                            i8 = i4 & (-465921);
                            bi3Var3 = bi3Var;
                            p08VarB = p08Var;
                            ll5Var4 = ll5Var2;
                            z5 = z2;
                        }
                        aq5 aq5Var4 = aq5Var2;
                        b33Var2.r();
                        int i10 = i8 << 3;
                        b33Var = b33Var2;
                        g(ll5Var4, f13Var, z5, p08VarB, bi3Var3, aq5Var4, v13Var, b33Var, ((i8 >> 3) & 14) | (i10 & 112) | (i8 & 896) | (i10 & 458752) | (i8 & 3670016));
                        ll5Var3 = ll5Var4;
                        z3 = z5;
                        p08Var2 = p08VarB;
                        bi3Var2 = bi3Var3;
                        aq5Var3 = aq5Var4;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new t71(f13Var, ll5Var3, z3, bi3Var2, aq5Var3, p08Var2, v13Var, i2, i3);
                        return;
                    }
                    return;
                }
                i4 |= 24576;
                aq5Var2 = aq5Var;
                if ((196608 & i2) == 0) {
                }
                if ((1572864 & i2) == 0) {
                }
                if (b33Var2.S(i4 & 1, (599187 & i4) == 599186)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            z2 = z;
            if ((i2 & 3072) == 0) {
            }
            i6 = i3 & 16;
            if (i6 == 0) {
            }
            aq5Var2 = aq5Var;
            if ((196608 & i2) == 0) {
            }
            if ((1572864 & i2) == 0) {
            }
            if (b33Var2.S(i4 & 1, (599187 & i4) == 599186)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        ll5Var2 = ll5Var;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        z2 = z;
        if ((i2 & 3072) == 0) {
        }
        i6 = i3 & 16;
        if (i6 == 0) {
        }
        aq5Var2 = aq5Var;
        if ((196608 & i2) == 0) {
        }
        if ((1572864 & i2) == 0) {
        }
        if (b33Var2.S(i4 & 1, (599187 & i4) == 599186)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void g(ll5 ll5Var, f13 f13Var, boolean z, p08 p08Var, bi3 bi3Var, aq5 aq5Var, v13 v13Var, lf1 lf1Var, int i2) {
        int i3;
        aq5 aq5Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1134296466);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.g(p08Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.g(bi3Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= b33Var.g(aq5Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= b33Var.i(v13Var) ? 1048576 : 524288;
        }
        int i4 = i3;
        if (b33Var.S(i4 & 1, (599187 & i4) != 599186)) {
            if (aq5Var == null) {
                b33Var.b0(976976045);
                Object objP = b33Var.P();
                if (objP == kf1.a) {
                    objP = fo0.h(b33Var);
                }
                aq5Var2 = (aq5) objP;
                b33Var.q(false);
            } else {
                b33Var.b0(862798698);
                b33Var.q(false);
                aq5Var2 = aq5Var;
            }
            we3 we3Var = zs3.a;
            ll5 ll5VarC = ll5Var.c(ok5.b);
            long jA = f72.a(40.0f, 40.0f);
            mp2 mp2Var = l68.a;
            ll5 ll5VarB = rr5.B(l68.n(ll5VarC, h72.b(jA), h72.a(jA)), p08Var);
            bi3Var.getClass();
            ll5 ll5VarB2 = l80.B(eh9.Y(bi1.h(ll5VarB, 0L, p08Var), aq5Var2, li7.a(false, 0.0f, 0L, p08Var, 247), z, null, new zi7(0), f13Var, 8));
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarB2);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB3);
            st3.d(yi1.a.a(new p81(z ? bi3Var.a : bi3Var.b)), v13Var, b33Var, ((i4 >> 15) & 112) | 8);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ci3(ll5Var, f13Var, z, p08Var, bi3Var, aq5Var, v13Var, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(wp7 wp7Var, List list, List list2, k94 k94Var, x46 x46Var, boolean z, lf1 lf1Var, int i2, int i3) {
        boolean z2;
        int i4;
        b33 b33Var;
        boolean z3;
        zb7 zb7VarU;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-232516197);
        int i5 = (b33Var2.i(wp7Var) ? 4 : 2) | i2 | (b33Var2.g(list) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i5 |= b33Var2.g(list2) ? 256 : 128;
        }
        int i6 = i5 | (b33Var2.g(k94Var) ? 2048 : 1024) | (b33Var2.g(x46Var) ? 16384 : 8192);
        int i7 = i3 & 32;
        if (i7 == 0) {
            if ((196608 & i2) == 0) {
                z2 = z;
                i6 |= b33Var2.h(z2) ? 131072 : 65536;
            }
            i4 = i6;
            if (b33Var2.S(i4 & 1, (74899 & i4) == 74898)) {
                b33Var = b33Var2;
                b33Var.V();
                z3 = z2;
            } else {
                boolean z4 = i7 != 0 ? false : z2;
                Context context = (Context) b33Var2.k(ch.b);
                f73 f73Var = new f73(d72.b(t32.A(b33Var2), 128.0f) ? 152.0f : 104.0f);
                mp2 mp2Var = l68.c;
                boolean zI = ((i4 & 14) == 4 || b33Var2.i(wp7Var)) | ((i4 & 112) == 32) | ((i4 & 896) == 256) | ((458752 & i4) == 131072) | b33Var2.i(context);
                Object objP = b33Var2.P();
                if (zI || objP == kf1.a) {
                    zl2 zl2Var = new zl2(list, wp7Var, list2, z4, context);
                    b33Var2.k0(zl2Var);
                    objP = zl2Var;
                }
                int i8 = i4 >> 3;
                b33Var = b33Var2;
                o32.f(f73Var, mp2Var, k94Var, x46Var, null, null, null, false, null, null, (h13) objP, b33Var, (i8 & 896) | 48 | (i8 & 7168), 2032);
                z3 = z4;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new wu3(wp7Var, list, list2, k94Var, x46Var, z3, i2, i3);
                return;
            }
            return;
        }
        i6 |= 196608;
        z2 = z;
        i4 = i6;
        if (b33Var2.S(i4 & 1, (74899 & i4) == 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    public static final void i(boolean z, float f2, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var;
        ?? r4;
        b33 b33Var2;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(25920648);
        if ((i2 & 48) == 0) {
            i3 = (b33Var3.d(f2) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var3.i(f13Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var3.i(f13Var2) ? 2048 : 1024;
        }
        if (b33Var3.S(i3 & 1, (i3 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var3.k(i89.a);
            lb0 lb0Var = t.w0;
            il5 il5Var = il5.b;
            ll5 ll5VarH0 = rr5.h0(il5Var, 24.0f, 0.0f, 2);
            ka1 ka1VarA = ia1.a(rw.e, lb0Var, b33Var3, 48);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, ll5VarH0);
            ff1.l.getClass();
            b33Var3.e0();
            boolean z2 = b33Var3.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var3, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var3, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var3, ne1Var3, numValueOf);
            nl8.y(b33Var3);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var3, ne1Var4, ll5VarB);
            ll5 ll5VarM = l68.m(il5Var, 176.0f);
            nb0 nb0Var = t.n0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM2 = b33Var3.m();
            ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarM);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var, b85VarC);
            nl8.B(b33Var3, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
            nl8.B(b33Var3, ne1Var4, ll5VarB2);
            if (z) {
                b33Var3.b0(2100151616);
                o(f2, b33Var3, (i3 >> 3) & 14);
                r4 = 0;
            } else {
                r4 = 0;
                b33Var3.b0(680209878);
            }
            b33Var3.q(r4);
            ll5 ll5VarM2 = l68.m(il5Var, 176.0f);
            fk7 fk7Var = hk7.a;
            de0.a(t32.o(ll5VarM2, fk7Var, b33Var3, 2), b33Var3, r4);
            ll5 ll5VarZ = eh9.Z(bi1.h(rr5.B(l68.m(il5Var, 144.0f), fk7Var), z ? k76Var.e : k76Var.h, oz.z), !z, null, null, f13Var, 14);
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode3 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM3 = b33Var3.m();
            ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarZ);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var, b85VarC2);
            nl8.B(b33Var3, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var3, ne1Var3, b33Var3);
            nl8.B(b33Var3, ne1Var4, ll5VarB3);
            e86 e86Var = di3.a;
            fi3.a(wl1.f(null, "mic"), un9.i(R.string.recognition_title, b33Var3), l68.m(il5Var, 56.0f), z ? k76Var.h : k76Var.j, b33Var3, 384, 0);
            b33Var3.q(true);
            b33Var3.q(true);
            d6.j(b33Var3, l68.h(il5Var, 19.0f));
            String strI = un9.i(z ? R.string.recognition_listening : R.string.recognition_tap_hint, b33Var3);
            rb2 rb2Var = i89.b;
            z69.b(strI, sg0.c0(il5Var, 0.0f, 0.75f, 1), k76Var.e, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var)).b, b33Var3, 48, 0, 130040);
            b33 b33Var4 = b33Var3;
            if (z) {
                fo0.C(6.0f, -1092754851, b33Var4, b33Var4, il5Var);
                z69.b(un9.i(R.string.recognition_listening_hint, b33Var4), null, k76Var.f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var4.k(rb2Var)).d, b33Var4, 0, 0, 130042);
                b33 b33Var5 = b33Var4;
                nc1.f(wl1.k(24.0f, R.string.recognition_cancel, b33Var5, b33Var5, il5Var), null, false, f13Var2, b33Var5, (i3 & 7168) | 384, 2);
                b33Var5.q(false);
                b33Var2 = b33Var5;
            } else {
                b33Var4.b0(-1092429072);
                b33Var4.q(false);
                b33Var2 = b33Var4;
            }
            b33Var2.q(true);
            b33Var = b33Var2;
        } else {
            b33Var3.V();
            b33Var = b33Var3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ix4(z, f2, f13Var, f13Var2, i2);
        }
    }

    public static final void j(String str, String str2, String str3, f13 f13Var, lf1 lf1Var, int i2) {
        il5 il5Var;
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1802024365);
        int i4 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.g(str2) ? 32 : 16) | (b33Var.g(str3) ? 256 : 128) | (b33Var.i(f13Var) ? 2048 : 1024);
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            il5 il5Var2 = il5.b;
            ll5 ll5VarF0 = rr5.f0(il5Var2, 32.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarB2 = rr5.B(l68.m(il5Var2, 120.0f), hk7.a);
            rb2 rb2Var = i89.a;
            ll5 ll5VarH = bi1.h(ll5VarB2, ((k76) b33Var.k(rb2Var)).c, oz.z);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            fi3.a(gb7.d, null, l68.m(il5Var2, 48.0f), ((k76) b33Var.k(rb2Var)).f, b33Var, 432, 0);
            wl1.v(b33Var, true, il5Var2, 20.0f, b33Var);
            rb2 rb2Var2 = i89.b;
            z69.b(str, null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var2)).b, b33Var, i4 & 14, 0, 130042);
            b33Var = b33Var;
            if (str2 != null) {
                fo0.C(6.0f, 6793042, b33Var, b33Var, il5Var2);
                il5Var = il5Var2;
                i3 = i4;
                z69.b(str2, null, ((k76) b33Var.k(rb2Var)).f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var2)).d, b33Var, (i4 >> 3) & 14, 0, 130042);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                il5Var = il5Var2;
                i3 = i4;
                b33Var.b0(6940075);
                b33Var.q(false);
            }
            d6.j(b33Var, l68.h(il5Var, 24.0f));
            int i5 = i3;
            nc1.f(str3, null, false, f13Var, b33Var, ((i5 >> 6) & 14) | (i5 & 7168), 6);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq6((Object) str, (Object) str2, str3, f13Var, i2, (byte) 12);
        }
    }

    public static final void k(wp7 wp7Var, lf1 lf1Var, int i2) {
        wp7 wp7Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-783218496);
        byte b2 = 2;
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        byte b3 = 1;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            zf2 zf2Var = wp7Var.g;
            int i4 = i3 & 14;
            boolean z = i4 == 4 || b33Var.i(wp7Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = new hw(wp7Var, b3);
                b33Var.k0(objP);
            }
            f5a f5aVar = (f5a) zf2Var.a((h13) objP, "moods");
            rb2 rb2Var = ch.a;
            int i5 = ((Configuration) b33Var.k(rb2Var)).screenWidthDp > ((Configuration) b33Var.k(rb2Var)).screenHeightDp ? 3 : 2;
            wb4 wb4VarA = yb4.a(0, 3, b33Var);
            String strI = un9.i(R.string.explore_moods, b33Var);
            boolean zG = b33Var.g(wb4VarA);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                objP2 = new yv(wb4VarA, b2);
                b33Var.k0(objP2);
            }
            wp7Var2 = wp7Var;
            e(wp7Var2, strI, (f13) objP2, rw.Y(243754897, new xl2(f5aVar, wb4VarA, i5, wp7Var), b33Var), b33Var, i4 | 3080);
        } else {
            wp7Var2 = wp7Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var2, i2, (byte) 18);
        }
    }

    public static final void l(wp7 wp7Var, lf1 lf1Var, int i2) {
        wp7 wp7Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-297476624);
        byte b2 = 2;
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            bq bqVar = wp7Var.a;
            zf2 zf2Var = wp7Var.g;
            boolean zI = b33Var.i(bqVar);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                objP = new t40(bqVar, b2);
                b33Var.k0(objP);
            }
            f5a f5aVar = (f5a) zf2Var.a((h13) objP, "new");
            bj1 bj1VarU = yd5.u(bqVar.e, b33Var);
            k94 k94VarA = m94.a(b33Var);
            String strI = un9.i(R.string.explore_new_releases, b33Var);
            boolean zG = b33Var.g(k94VarA);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                objP2 = new zv(k94VarA, (byte) 3);
                b33Var.k0(objP2);
            }
            wp7Var2 = wp7Var;
            e(wp7Var2, strI, (f13) objP2, rw.Y(-1531765759, new la4((Object) f5aVar, (Object) bj1VarU, (Object) wp7Var, (Object) k94VarA, (byte) 9), b33Var), b33Var, 3080 | (i3 & 14));
        } else {
            wp7Var2 = wp7Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var2, i2, (byte) 17);
        }
    }

    public static final void m(x46 x46Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1264844092);
        int i3 = (b33Var.g(x46Var) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            gf8.y(rr5.e0(l68.f(il5.b, 1.0f), x46Var), false, sd0.e, b33Var, 384, 2);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wl2(x46Var, i2);
        }
    }

    public static final void n(int i2, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1496877912);
        if (b33Var.S(i2 & 1, i2 != 0)) {
            lb0 lb0Var = t.w0;
            il5 il5Var = il5.b;
            ll5 ll5VarF0 = rr5.f0(il5Var, 24.0f);
            ka1 ka1VarA = ia1.a(rw.e, lb0Var, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarM = l68.m(il5Var, 280.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarM);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            rb2 rb2Var = i89.a;
            dz6.a(l68.m(il5Var, 120.0f), ((k76) b33Var.k(rb2Var)).h, 4.0f, 0, 0.0f, b33Var, 390, 56);
            fi3.a(gb7.d, null, l68.m(il5Var, 44.0f), ((k76) b33Var.k(rb2Var)).e, b33Var, 432, 0);
            wl1.v(b33Var, true, il5Var, 8.0f, b33Var);
            z69.b(un9.i(R.string.recognition_processing, b33Var), null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).b, b33Var, 0, 0, 131066);
            b33Var = b33Var;
            u06.x(il5Var, 80.0f, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new i07(i2, (byte) 10);
        }
    }

    public static final void o(final float f2, lf1 lf1Var, final int i2) {
        int i3;
        int i4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(389529650);
        if ((i2 & 6) == 0) {
            i3 = i2 | (b33Var.d(f2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            long j2 = ((k76) b33Var.k(i89.a)).h;
            up3 up3VarL = k02.l(k02.P("pulse", b33Var, 0), 0.0f, 1.0f, rw.J(rw.h0(1800, 0, ec2.c, 2), null, 0L, 6), "t", b33Var, 29112, 0);
            ll5 ll5VarM = l68.m(il5.b, 176.0f);
            boolean zG = b33Var.g(up3VarL) | b33Var.f(j2) | ((i3 & 14) == 4);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                i4 = 6;
                q93 q93Var = new q93(j2, f2, up3VarL, (byte) 2);
                b33Var.k0(q93Var);
                objP = q93Var;
            } else {
                i4 = 6;
            }
            l80.a(ll5VarM, (h13) objP, b33Var, i4);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: rb7
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iT0 = o42.t0(i2 | 1);
                    ah.o(f2, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03d0  */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(bq bqVar, f13 f13Var, v13 v13Var, x46 x46Var, lf1 lf1Var, int i2) {
        bq bqVar2;
        b33 b33Var;
        zh0 zh0Var;
        boolean z;
        boolean z2;
        zh0 zh0Var2;
        zq5 zq5Var;
        zq5 zq5Var2;
        b33 b33Var2;
        za7 za7Var;
        zq5 zq5Var3;
        zq5 zq5Var4;
        b33 b33Var3;
        zq5 zq5Var5;
        bqVar.getClass();
        f13Var.getClass();
        v13Var.getClass();
        x46Var.getClass();
        b33 b33Var4 = (b33) lf1Var;
        b33Var4.c0(-1322100148);
        int i3 = i2 | (b33Var4.i(bqVar) ? 4 : 2) | (b33Var4.i(f13Var) ? 32 : 16) | (b33Var4.g(v13Var) ? 256 : 128) | (b33Var4.g(x46Var) ? 2048 : 1024);
        if (b33Var4.S(i3 & 1, (i3 & 1171) != 1170)) {
            Object objP = b33Var4.P();
            zh0 zh0Var3 = kf1.a;
            if (objP == zh0Var3) {
                objP = mj7.s0(b33Var4);
                b33Var4.k0(objP);
            }
            im1 im1Var = (im1) objP;
            Object objP2 = b33Var4.P();
            byte b2 = 17;
            if (objP2 == zh0Var3) {
                objP2 = t32.r(bqVar.a().y().a, new String[]{"recognition"}, new n07(b2));
                b33Var4.k0(objP2);
            }
            zq5 zq5VarM = m52.m((js2) objP2, null, b33Var4, 48, 6);
            Object objP3 = b33Var4.P();
            if (objP3 == zh0Var3) {
                objP3 = n62.N(null);
                b33Var4.k0(objP3);
            }
            zq5 zq5Var6 = (zq5) objP3;
            Object objP4 = b33Var4.P();
            if (objP4 == zh0Var3) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var4.k0(objP4);
            }
            zq5 zq5Var7 = (zq5) objP4;
            Object objP5 = b33Var4.P();
            if (objP5 == zh0Var3) {
                objP5 = DateFormat.getDateTimeInstance(2, 3);
                b33Var4.k0(objP5);
            }
            DateFormat dateFormat = (DateFormat) objP5;
            mp2 mp2Var = l68.c;
            rb2 rb2Var = i89.a;
            ll5 ll5VarO = bi1.O(bi1.h(mp2Var, ((k76) b33Var4.k(rb2Var)).a, oz.z), bi1.m);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var4, 0);
            int iHashCode = Long.hashCode(b33Var4.U);
            sb6 sb6VarM = b33Var4.m();
            ll5 ll5VarB = bi1.B(b33Var4, ll5VarO);
            ff1.l.getClass();
            b33Var4.e0();
            boolean z3 = b33Var4.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var4.l(do3Var);
            } else {
                b33Var4.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var4, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var4, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var4, ne1Var3, numValueOf);
            nl8.y(b33Var4);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var4, ne1Var4, ll5VarB);
            ma1 ma1Var = ma1.b;
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, 1.0f), 4.0f, 4.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var4, 48);
            int iHashCode2 = Long.hashCode(b33Var4.U);
            sb6 sb6VarM2 = b33Var4.m();
            ll5 ll5VarB2 = bi1.B(b33Var4, ll5VarG0);
            b33Var4.e0();
            if (b33Var4.T) {
                b33Var4.l(do3Var);
            } else {
                b33Var4.n0();
            }
            nl8.B(b33Var4, ne1Var, el7VarA);
            nl8.B(b33Var4, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var4, ne1Var3, b33Var4);
            nl8.B(b33Var4, ne1Var4, ll5VarB2);
            int i4 = i3 >> 3;
            zq5 zq5Var8 = zq5Var7;
            f(f13Var, null, false, null, null, null, y06.h, b33Var4, (i4 & 14) | 1572864, 62);
            String strI = un9.i(R.string.recognition_history, b33Var4);
            rb2 rb2Var2 = i89.b;
            z69.b(strI, new e84(1.0f, true), ((k76) b33Var4.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var4.k(rb2Var2)).b, b33Var4, 0, 0, 131064);
            b33 b33Var5 = b33Var4;
            List list = (List) zq5VarM.getValue();
            byte b3 = 13;
            if (list == null || list.isEmpty()) {
                zh0Var = zh0Var3;
                z = 0;
                b33Var5.b0(-1982857840);
                b33Var5.q(false);
            } else {
                b33Var5.b0(-1983069260);
                Object objP6 = b33Var5.P();
                if (objP6 == zh0Var3) {
                    zq5Var5 = zq5Var8;
                    objP6 = new f37(zq5Var5, b3);
                    b33Var5.k0(objP6);
                } else {
                    zq5Var5 = zq5Var8;
                }
                zq5Var8 = zq5Var5;
                zh0Var = zh0Var3;
                f((f13) objP6, null, false, null, null, null, y06.i, b33Var5, 1572870, 62);
                z = 0;
                b33Var5.q(false);
            }
            b33Var5.q(true);
            List list2 = (List) zq5VarM.getValue();
            if (list2 == null) {
                b33Var5.b0(242853070);
                de0.a(ma1Var.a(il5Var, 1.0f, true), b33Var5, z);
                b33Var5.q(z);
                z2 = z;
                b33Var3 = b33Var5;
            } else if (list2.isEmpty()) {
                b33Var5.b0(242855910);
                ll5 ll5VarF0 = rr5.f0(rr5.e0(l68.f(ma1Var.a(il5Var, 1.0f, true), 1.0f), x46Var), 32.0f);
                ka1 ka1VarA2 = ia1.a(rw.g, t.w0, b33Var5, 54);
                int iHashCode3 = Long.hashCode(b33Var5.U);
                sb6 sb6VarM3 = b33Var5.m();
                ll5 ll5VarB3 = bi1.B(b33Var5, ll5VarF0);
                b33Var5.e0();
                if (b33Var5.T) {
                    b33Var5.l(do3Var);
                } else {
                    b33Var5.n0();
                }
                nl8.B(b33Var5, ne1Var, ka1VarA2);
                nl8.B(b33Var5, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var5, ne1Var3, b33Var5);
                nl8.B(b33Var5, ne1Var4, ll5VarB3);
                fi3.a(gb7.a, null, l68.m(il5Var, 56.0f), ((k76) b33Var5.k(rb2Var)).g, b33Var5, 432, 0);
                z2 = z;
                z69.b(wl1.k(12.0f, R.string.recognition_history_empty, b33Var5, b33Var5, il5Var), null, ((k76) b33Var5.k(rb2Var)).f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var5.k(rb2Var2)).d, b33Var5, 0, 0, 130042);
                b33 b33Var6 = b33Var5;
                b33Var6.q(true);
                b33Var6.q(z2);
                b33Var3 = b33Var6;
            } else {
                z2 = z;
                b33Var5.b0(242877259);
                ll5 ll5VarA = ma1Var.a(il5Var, 1.0f, true);
                boolean zI = b33Var5.i(list2) | b33Var5.i(im1Var) | ((i3 & 896) != 256 ? z2 : true) | b33Var5.i(dateFormat);
                Object objP7 = b33Var5.P();
                if (zI) {
                    zh0Var2 = zh0Var;
                } else {
                    zh0Var2 = zh0Var;
                    if (objP7 != zh0Var2) {
                        zq5Var = zq5Var6;
                    }
                    zq5Var2 = zq5Var;
                    e32.b(ll5VarA, null, x46Var, false, null, null, null, false, null, (h13) objP7, b33Var5, i4 & 896, 506);
                    b33Var5.q(z2);
                    b33Var2 = b33Var5;
                    b33Var2.q(true);
                    za7Var = (za7) zq5Var2.getValue();
                    byte b4 = 14;
                    if (za7Var == null) {
                        b33Var2.b0(-1831560189);
                        b33Var2.q(z2);
                        bqVar2 = bqVar;
                    } else {
                        b33Var2.b0(-1831560188);
                        String strI2 = un9.i(R.string.recognition_delete_confirm, b33Var2);
                        String strI3 = un9.i(R.string.recognition_delete, b33Var2);
                        bqVar2 = bqVar;
                        boolean zI2 = (((i3 & 14) == 4 || b33Var2.i(bqVar2)) ? true : z2) | b33Var2.i(za7Var);
                        Object objP8 = b33Var2.P();
                        if (zI2 || objP8 == zh0Var2) {
                            zq5Var3 = zq5Var2;
                            objP8 = new i56((Object) bqVar2, (Object) zq5Var3, (Object) za7Var, (byte) 13);
                            b33Var2.k0(objP8);
                        } else {
                            zq5Var3 = zq5Var2;
                        }
                        f13 f13Var2 = (f13) objP8;
                        Object objP9 = b33Var2.P();
                        if (objP9 == zh0Var2) {
                            objP9 = new f37(zq5Var3, b4);
                            b33Var2.k0(objP9);
                        }
                        d(strI2, strI3, f13Var2, (f13) objP9, b33Var2, 3072);
                        b33Var2.q(z2);
                    }
                    if (((Boolean) zq5Var8.getValue()).booleanValue()) {
                        b33Var2.b0(-1831138774);
                        String strI4 = un9.i(R.string.recognition_clear_confirm, b33Var2);
                        String strI5 = un9.i(R.string.recognition_clear_all, b33Var2);
                        boolean z4 = ((i3 & 14) == 4 || b33Var2.i(bqVar2)) ? true : z2;
                        Object objP10 = b33Var2.P();
                        if (z4 || objP10 == zh0Var2) {
                            zq5Var4 = zq5Var8;
                            objP10 = new sf6(bqVar2, zq5Var4, (byte) 17);
                            b33Var2.k0(objP10);
                        } else {
                            zq5Var4 = zq5Var8;
                        }
                        f13 f13Var3 = (f13) objP10;
                        Object objP11 = b33Var2.P();
                        if (objP11 == zh0Var2) {
                            objP11 = new f37(zq5Var4, (byte) 15);
                            b33Var2.k0(objP11);
                        }
                        d(strI4, strI5, f13Var3, (f13) objP11, b33Var2, 3072);
                        b33Var2.q(z2);
                        b33Var = b33Var2;
                    } else {
                        b33Var2.b0(-1830758218);
                        b33Var2.q(z2);
                        b33Var = b33Var2;
                    }
                }
                zq5Var = zq5Var6;
                aa aaVar = new aa((Object) list2, (Object) im1Var, (Object) v13Var, (Object) dateFormat, (Object) zq5Var, (byte) 15);
                b33Var5.k0(aaVar);
                objP7 = aaVar;
                zq5Var2 = zq5Var;
                e32.b(ll5VarA, null, x46Var, false, null, null, null, false, null, (h13) objP7, b33Var5, i4 & 896, 506);
                b33Var5.q(z2);
                b33Var2 = b33Var5;
                b33Var2.q(true);
                za7Var = (za7) zq5Var2.getValue();
                byte b42 = 14;
                if (za7Var == null) {
                }
                if (((Boolean) zq5Var8.getValue()).booleanValue()) {
                }
            }
            zq5Var2 = zq5Var6;
            zh0Var2 = zh0Var;
            b33Var2 = b33Var3;
            b33Var2.q(true);
            za7Var = (za7) zq5Var2.getValue();
            byte b422 = 14;
            if (za7Var == null) {
            }
            if (((Boolean) zq5Var8.getValue()).booleanValue()) {
            }
        } else {
            bqVar2 = bqVar;
            b33Var4.V();
            b33Var = b33Var4;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq6((byte) 9, i2, (Object) bqVar2, (Object) f13Var, (Object) v13Var, (Object) x46Var);
        }
    }

    public static final void q(bq bqVar, String str, boolean z, Long l2, f13 f13Var, f13 f13Var2, v13 v13Var, f13 f13Var3, x46 x46Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        Object cjVar;
        int i3;
        im1 im1Var;
        int i4;
        String str2;
        f13 f13Var4;
        bqVar.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        v13Var.getClass();
        f13Var3.getClass();
        x46Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1496143790);
        byte b2 = 4;
        int i5 = i2 | (b33Var2.i(bqVar) ? 4 : 2) | (b33Var2.g(str) ? 32 : 16) | (b33Var2.h(z) ? 256 : 128) | (b33Var2.g(l2) ? 2048 : 1024) | (b33Var2.i(f13Var) ? 16384 : 8192) | (b33Var2.i(f13Var2) ? 131072 : 65536) | (b33Var2.g(v13Var) ? 1048576 : 524288) | (b33Var2.i(f13Var3) ? 8388608 : 4194304);
        if (b33Var2.S(i5 & 1, (4793491 & i5) != 4793490)) {
            Context context = (Context) b33Var2.k(ch.b);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = mj7.s0(b33Var2);
                b33Var2.k0(objP);
            }
            im1 im1Var2 = (im1) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                objP2 = new xa7(applicationContext, bqVar, im1Var2);
                b33Var2.k0(objP2);
            }
            xa7 xa7Var = (xa7) objP2;
            Object[] objArr = new Object[0];
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
                objP3 = new e87((byte) 11);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var = (zq5) f72.T(objArr, (f13) objP3, b33Var2, 48);
            q9 q9Var = new q9(b2);
            boolean zG = b33Var2.g(zq5Var) | b33Var2.i(xa7Var) | b33Var2.i(context);
            Object objP4 = b33Var2.P();
            if (zG || objP4 == zh0Var) {
                objP4 = new ox3((Object) xa7Var, (Object) context, zq5Var, (byte) 25);
                b33Var2.k0(objP4);
            }
            u55 u55VarI0 = k75.i0(q9Var, (h13) objP4, b33Var2, 0);
            boolean zI = b33Var2.i(context) | b33Var2.i(xa7Var) | b33Var2.i(u55VarI0);
            Object objP5 = b33Var2.P();
            byte b3 = 15;
            if (zI || objP5 == zh0Var) {
                objP5 = new i56(context, xa7Var, u55VarI0, b3);
                b33Var2.k0(objP5);
            }
            f13 f13Var5 = (f13) objP5;
            Object[] objArr2 = new Object[0];
            Object objP6 = b33Var2.P();
            if (objP6 == zh0Var) {
                objP6 = new e87(b3);
                b33Var2.k0(objP6);
            }
            zq5 zq5Var2 = (zq5) f72.T(objArr2, (f13) objP6, b33Var2, 48);
            boolean zG2 = b33Var2.g(zq5Var2) | ((i5 & 112) == 32) | ((i5 & 7168) == 2048) | b33Var2.i(xa7Var) | ((i5 & 896) == 256) | b33Var2.g(f13Var5);
            Object objP7 = b33Var2.P();
            if (zG2 || objP7 == zh0Var) {
                i3 = i5;
                im1Var = im1Var2;
                i4 = 48;
                cjVar = new cj(str, l2, xa7Var, z, f13Var5, zq5Var2, (ek1) null);
                str2 = str;
                f13Var4 = f13Var5;
                b33Var2.k0(cjVar);
            } else {
                str2 = str;
                cjVar = objP7;
                i3 = i5;
                f13Var4 = f13Var5;
                im1Var = im1Var2;
                i4 = 48;
            }
            mj7.W(b33Var2, (v13) cjVar, str2);
            boolean zI2 = b33Var2.i(xa7Var);
            Object objP8 = b33Var2.P();
            byte b4 = 14;
            if (zI2 || objP8 == zh0Var) {
                objP8 = new xn6(xa7Var, b4);
                b33Var2.k0(objP8);
            }
            mj7.R(dj9.a, (h13) objP8, b33Var2);
            ei4 ei4VarG = ((bi4) b33Var2.k(mv4.a)).g();
            boolean zI3 = b33Var2.i(xa7Var) | b33Var2.i(ei4VarG);
            Object objP9 = b33Var2.P();
            if (zI3 || objP9 == zh0Var) {
                objP9 = new y97(ei4VarG, xa7Var, (byte) 3);
                b33Var2.k0(objP9);
            }
            mj7.R(ei4VarG, (h13) objP9, b33Var2);
            ll5 ll5VarO = bi1.O(l68.c, bi1.m);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarO);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z2 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            ll5 ll5VarH0 = rr5.h0(l68.h(l68.f(il5.b, 1.0f), 64.0f), 4.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, i4);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH0);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, el7VarA);
            nl8.B(b33Var2, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB2);
            f(f13Var, null, false, null, null, null, y06.f, b33Var2, ((i3 >> 12) & 14) | 1572864, 62);
            z69.b(un9.i(R.string.recognition_title, b33Var2), rr5.j0(new e84(1.0f, true), 4.0f, 0.0f, 0.0f, 0.0f, 14), ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).b, b33Var2, 0, 0, 131064);
            b33Var = b33Var2;
            f(f13Var2, null, false, null, null, null, y06.g, b33Var, ((i3 >> 15) & 14) | 1572864, 62);
            b33Var.q(true);
            ll5 ll5VarO2 = bi1.O(l68.f(new e84(1.0f, true), 1.0f), bi1.o);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarO2);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            qb7 qb7Var = (qb7) xa7Var.d.getValue();
            Object objP10 = b33Var.P();
            if (objP10 == zh0Var) {
                objP10 = new n07((byte) 27);
                b33Var.k0(objP10);
            }
            h13 h13Var = (h13) objP10;
            Object objP11 = b33Var.P();
            if (objP11 == zh0Var) {
                objP11 = new n07((byte) 28);
                b33Var.k0(objP11);
            }
            y76.b(qb7Var, null, h13Var, null, "phase", (h13) objP11, rw.Y(1239128939, new jf4(f13Var4, xa7Var, im1Var, v13Var, f13Var3, context, zq5Var), b33Var), b33Var, 1794432, 10);
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new dt4(bqVar, str, z, l2, f13Var, f13Var2, v13Var, f13Var3, x46Var, i2);
        }
    }

    public static final void r(zf2 zf2Var, qk7 qk7Var, aj0 aj0Var, ny3 ny3Var, h13 h13Var, f13 f13Var, z46 z46Var, wp7 wp7Var, lf1 lf1Var, int i2) {
        int i3;
        h13 h13Var2;
        qk7Var.getClass();
        aj0Var.getClass();
        ny3Var.getClass();
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1158396516);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var.g(zf2Var) : b33Var.i(zf2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var.g(qk7Var) : b33Var.i(qk7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.i(aj0Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? b33Var.g(ny3Var) : b33Var.i(ny3Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            h13Var2 = h13Var;
            i3 |= b33Var.i(h13Var2) ? 16384 : 8192;
        } else {
            h13Var2 = h13Var;
        }
        if ((196608 & i2) == 0) {
            i3 |= b33Var.i(f13Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= b33Var.g(z46Var) ? 1048576 : 524288;
        }
        int i4 = i3;
        if (b33Var.S(i4 & 1, (599187 & i4) != 599186)) {
            boolean zI = b33Var.i(aj0Var) | ((i4 & 112) == 32 || ((i4 & 64) != 0 && b33Var.i(qk7Var)));
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                objP = new y97(aj0Var, qk7Var, (byte) 22);
                b33Var.k0(objP);
            }
            vu4 vu4Var = (vu4) zf2Var.a((h13) objP, "shelves");
            mp2 mp2Var = l68.c;
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, mp2Var);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            nu4 nu4Var = (nu4) vu4Var.c.getValue();
            boolean zI2 = b33Var.i(vu4Var);
            Object objP2 = b33Var.P();
            if (zI2 || objP2 == zh0Var) {
                ir6 ir6Var = new ir6(0, vu4Var, vu4.class, "reload", "reload()V", 0, (byte) 15);
                b33Var.k0(ir6Var);
                objP2 = ir6Var;
            }
            nc1.e(nu4Var, (f13) ((h23) objP2), rw.Y(-1859845440, new la4((Object) z46Var, (Object) qk7Var, (Object) ny3Var, (Object) h13Var2, (byte) 26), b33Var), b33Var, 384);
            kz7.e(f13Var, b33Var, (i4 >> 15) & 14);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q06(zf2Var, qk7Var, aj0Var, ny3Var, h13Var, f13Var, z46Var, wp7Var, i2);
        }
    }

    public static final void s(za7 za7Var, f13 f13Var, f13 f13Var2, f13 f13Var3, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-113293578);
        int i3 = i2 | (b33Var.g(za7Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16) | (b33Var.i(f13Var2) ? 256 : 128) | (b33Var.i(f13Var3) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(st3.N(l68.f(il5Var, 1.0f), st3.E(b33Var), false, 14), 24.0f, 16.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarB2 = rr5.B(l68.m(il5Var, 180.0f), hk7.b(20.0f));
            rb2 rb2Var = i89.a;
            ll5 ll5VarH = bi1.h(ll5VarB2, ((k76) b33Var.k(rb2Var)).c, oz.z);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            fi3.a(gb7.d, null, l68.m(il5Var, 56.0f), ((k76) b33Var.k(rb2Var)).g, b33Var, 432, 0);
            String str = za7Var.h;
            if (str == null) {
                str = za7Var.g;
            }
            k02.a(str, l68.c, kj1.a, b33Var, 1573296);
            wl1.v(b33Var, true, il5Var, 22.0f, b33Var);
            String str2 = za7Var.c;
            rb2 rb2Var2 = i89.b;
            z69.b(str2, null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, new k39(3), 0L, 2, false, 3, 0, b89.a(((dh9) b33Var.k(rb2Var2)).b, 0L, hk8.h(23), null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213), b33Var, 0, 24960, 109562);
            d6.j(b33Var, l68.h(il5Var, 4.0f));
            z69.b(za7Var.d, null, ((k76) b33Var.k(rb2Var)).f, 0L, null, 0L, new k39(3), 0L, 2, false, 2, 0, b89.a(((dh9) b33Var.k(rb2Var2)).d, 0L, hk8.h(16), null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213), b33Var, 0, 24960, 109562);
            b33Var = b33Var;
            String str3 = za7Var.e;
            if (str3 == null) {
                b33Var.b0(454488329);
                b33Var.q(false);
            } else {
                fo0.C(2.0f, 454488330, b33Var, b33Var, il5Var);
                z69.b(str3, null, ((k76) b33Var.k(rb2Var)).g, 0L, null, 0L, new k39(3), 0L, 2, false, 2, 0, ((dh9) b33Var.k(rb2Var2)).e, b33Var, 0, 24960, 109562);
                b33Var = b33Var;
                b33Var.q(false);
            }
            String strK = wl1.k(28.0f, R.string.recognition_play, b33Var, b33Var, il5Var);
            hl3 hl3Var = tq1.g;
            e86 e86Var = di3.a;
            nc1.f(strK, wl1.f(hl3Var, "play"), false, f13Var, b33Var, (i3 << 6) & 7168, 4);
            d6.j(b33Var, l68.h(il5Var, 12.0f));
            el7 el7VarA = cl7.a(rw.g, t.s0, b33Var, 6);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, il5Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB4);
            nc1.f(un9.i(R.string.recognition_listen_again, b33Var), null, false, f13Var2, b33Var, ((i3 << 3) & 7168) | 384, 2);
            nc1.f(fo0.n(12.0f, R.string.recognition_close, b33Var, b33Var, il5Var), null, false, f13Var3, b33Var, (i3 & 7168) | 384, 2);
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq6((byte) 11, i2, (Object) za7Var, (Object) f13Var, (Object) f13Var2, (Object) f13Var3);
        }
    }

    public static final void t(final int i2, final int i3, final sd9 sd9Var, final sm3 sm3Var, final ll5 ll5Var, h13 h13Var, lf1 lf1Var, final int i4) {
        int i5;
        int i6;
        final h13 h13Var2 = h13Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1937073252);
        if ((i4 & 6) == 0) {
            i5 = (b33Var.e(i2) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= b33Var.e(i3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= b33Var.i(sd9Var) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= b33Var.e(sm3Var.ordinal()) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= b33Var.g(ll5Var) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= b33Var.i(h13Var2) ? 131072 : 65536;
        }
        if ((74899 & i5) == 74898 && b33Var.E()) {
            b33Var.V();
        } else {
            int iOrdinal = sm3Var.ordinal();
            if (iOrdinal == 0) {
                b33Var.b0(-168337169);
                qp8.c(ll5Var, false, h13Var2, b33Var, ((i5 >> 3) & 57344) | ((i5 >> 12) & 14));
                b33Var.q(false);
            } else {
                if (iOrdinal != 1) {
                    throw yf9.c(b33Var, -1806546378, false);
                }
                b33Var.b0(-168176620);
                b33Var.Z(-1806539482, b33Var.k(ch.a));
                int rotation = ((View) b33Var.k(ch.f)).getDisplay().getRotation();
                if (rotation == 0) {
                    i6 = 0;
                } else if (rotation == 1) {
                    i6 = 90;
                } else if (rotation == 2) {
                    i6 = 180;
                } else {
                    if (rotation != 3) {
                        w57.p(u06.k(rotation, "Unsupported surface rotation: "));
                        return;
                    }
                    i6 = 270;
                }
                b33Var.q(false);
                Object objP = b33Var.P();
                if (objP == kf1.a) {
                    l75 l75Var = new l75(l75.a());
                    b33Var.k0(l75Var);
                    objP = l75Var;
                }
                float[] fArr = ((l75) objP).a;
                if (sd9Var.g != 0) {
                    i6 = 0;
                }
                RectF rectF = new RectF(0.0f, 0.0f, i2, i3);
                Matrix matrix = new Matrix();
                RectF rectF2 = ud9.a;
                Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
                matrix.setRectToRect(rectF, rectF2, scaleToFit);
                matrix.postRotate(-i6);
                Matrix matrix2 = new Matrix();
                matrix2.setRectToRect(rectF2, rectF, scaleToFit);
                matrix.postConcat(matrix2);
                s55.N(matrix, fArr);
                op8.b(ll5Var, false, fArr, h13Var, b33Var, ((i5 >> 3) & 57344) | ((i5 >> 12) & 14));
                h13Var2 = h13Var;
                b33Var.q(false);
            }
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: iv9
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ah.t(i2, i3, sd9Var, sm3Var, ll5Var, h13Var2, (lf1) obj, o42.t0(i4 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void u(lv9 lv9Var, ll5 ll5Var, final sd9 sd9Var, final up5 up5Var, final qd qdVar, final lj1 lj1Var, h13 h13Var, lf1 lf1Var, int i2) {
        int i3;
        fe0 fe0Var;
        final int i4;
        Object obj;
        final int i5;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2052669900);
        if ((i2 & 6) == 0) {
            i3 = (b33Var2.i(lv9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var2.g(ll5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var2.i(sd9Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? b33Var2.g(up5Var) : b33Var2.i(up5Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var2.g(qdVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= b33Var2.g(lj1Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= b33Var2.i(h13Var) ? 1048576 : 524288;
        }
        int i6 = i3;
        if ((599187 & i6) == 599186 && b33Var2.E()) {
            b33Var2.V();
            b33Var = b33Var2;
        } else {
            b33Var2.X();
            if ((i2 & 1) != 0 && !b33Var2.B()) {
                b33Var2.V();
            }
            b33Var2.r();
            ll5 ll5VarC = rr5.C(ll5Var).c(l68.c);
            b33Var2.W(733328855, 0, null, null);
            nb0 nb0Var = t.j0;
            tq5 tq5Var = de0.a;
            boolean zEquals = nb0Var.equals(nb0Var);
            Object obj2 = kf1.a;
            if (zEquals) {
                b33Var2.b0(244332343);
                b33Var2.q(false);
                fe0Var = de0.c;
            } else {
                b33Var2.b0(244380021);
                boolean zG = b33Var2.g(nb0Var) | b33Var2.h(false);
                Object objP = b33Var2.P();
                if (zG || objP == obj2) {
                    objP = new fe0(nb0Var, false);
                    b33Var2.k0(objP);
                }
                fe0Var = (fe0) objP;
                b33Var2.q(false);
            }
            b33Var2.W(-1323940314, 0, null, null);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ff1.l.getClass();
            ce1 ce1Var = new ce1(-511438721, true, new dy1(ll5VarC, (byte) 1));
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, fe0Var);
            nl8.B(b33Var2, t.N0, sb6VarM);
            v13 v13Var = t.P0;
            if (b33Var2.T || !tt3.o0(b33Var2.P(), Integer.valueOf(iHashCode))) {
                b33Var2.k0(Integer.valueOf(iHashCode));
                b33Var2.b(v13Var, Integer.valueOf(iHashCode));
            }
            ce1Var.d(new r68(b33Var2), b33Var2, 0);
            b33Var2.W(2058660585, 0, null, null);
            b33Var2.Z(-782850674, lv9Var);
            final int layoutDirection = ((Configuration) b33Var2.k(ch.a)).getLayoutDirection();
            int i7 = lv9Var.a;
            sm3 sm3VarE = lv9Var.c;
            int i8 = lv9Var.b;
            boolean zE = b33Var2.e(sm3VarE == null ? -1 : sm3VarE.ordinal());
            Object objP2 = b33Var2.P();
            if (zE || objP2 == obj2) {
                if (sm3VarE == null) {
                    sm3VarE = un9.e();
                }
                b33Var2.k0(sm3VarE);
                objP2 = sm3VarE;
            }
            sm3 sm3Var = (sm3) objP2;
            boolean zE2 = b33Var2.e(sm3Var.ordinal());
            Object objP3 = b33Var2.P();
            if (zE2 || objP3 == obj2) {
                objP3 = n62.N(Boolean.valueOf(sm3Var == sm3.Y));
                b33Var2.k0(objP3);
            }
            final zq5 zq5Var = (zq5) objP3;
            boolean zE3 = ((i6 & 458752) == 131072) | b33Var2.e(i7) | b33Var2.e(i8) | b33Var2.g(zq5Var) | b33Var2.i(sd9Var) | b33Var2.e(layoutDirection) | ((i6 & 57344) == 16384) | ((i6 & 7168) == 2048 || ((i6 & 4096) != 0 && b33Var2.i(up5Var)));
            Object objP4 = b33Var2.P();
            if (zE3 || objP4 == obj2) {
                i4 = i7;
                obj = obj2;
                i5 = i8;
                Object obj3 = new x13() { // from class: hv9
                    @Override // defpackage.x13
                    public final Object d(Object obj4, Object obj5, Object obj6) {
                        e85 e85Var = (e85) obj4;
                        x75 x75Var = (x75) obj5;
                        final qi1 qi1Var = (qi1) obj6;
                        final int i9 = i4;
                        boolean z = i9 >= 0;
                        final int i10 = i5;
                        if (!((i10 >= 0) & z)) {
                            iq3.a("width and height must be >= 0");
                        }
                        final ud6 ud6VarS = x75Var.S(ri1.h(i9, i9, i10, i10));
                        int iH = (ud6VarS.X - qi1.h(qi1Var.a)) / 2;
                        final int i11 = iH > 0 ? iH : 0;
                        int iG = (ud6VarS.Y - qi1.g(qi1Var.a)) / 2;
                        final int i12 = iG > 0 ? iG : 0;
                        int i13 = ud6VarS.X;
                        int i14 = ud6VarS.Y;
                        final sd9 sd9Var2 = sd9Var;
                        final int i15 = layoutDirection;
                        final lj1 lj1Var2 = lj1Var;
                        final qd qdVar2 = qdVar;
                        final up5 up5Var2 = up5Var;
                        final zq5 zq5Var2 = zq5Var;
                        return e85Var.c0(i13, i14, he2.X, new h13() { // from class: jv9
                            @Override // defpackage.h13
                            public final Object b(Object obj7) {
                                final qi1 qi1Var2 = qi1Var;
                                final int i16 = i9;
                                final int i17 = i10;
                                final sd9 sd9Var3 = sd9Var2;
                                final int i18 = i15;
                                final lj1 lj1Var3 = lj1Var2;
                                final qd qdVar3 = qdVar2;
                                final up5 up5Var3 = up5Var2;
                                final zq5 zq5Var3 = zq5Var2;
                                td6.G((td6) obj7, ud6VarS, i11, i12, new h13() { // from class: gv9
                                    @Override // defpackage.h13
                                    public final Object b(Object obj8) {
                                        y64 y64Var;
                                        RectF rectF;
                                        int i19;
                                        z63 z63Var;
                                        Matrix matrix;
                                        dj9 dj9Var;
                                        int i20;
                                        long j2 = qi1Var2.a;
                                        z63 z63Var2 = (z63) obj8;
                                        boolean zBooleanValue = ((Boolean) zq5Var3.getValue()).booleanValue();
                                        dj9 dj9Var2 = dj9.a;
                                        if (!zBooleanValue) {
                                            return dj9Var2;
                                        }
                                        Size size = new Size(qi1.h(j2), qi1.g(j2));
                                        int i21 = i16;
                                        int i22 = i17;
                                        Size size2 = new Size(i21, i22);
                                        sd9 sd9Var4 = sd9Var3;
                                        RectF rectFF = hk8.f(sd9Var4, size2);
                                        int i23 = sd9Var4.a;
                                        SizeF sizeF = hk8.l(i23) ? new SizeF(rectFF.height(), rectFF.width()) : new SizeF(rectFF.width(), rectFF.height());
                                        float width = (sizeF.getWidth() + 1.0f) / (sizeF.getHeight() - 1.0f);
                                        float width2 = (sizeF.getWidth() - 1.0f) / (sizeF.getHeight() + 1.0f);
                                        float width3 = size.getWidth() / size.getHeight();
                                        if (width < width3 || width3 < width2) {
                                            Matrix matrix2 = new Matrix();
                                            SizeF sizeF2 = new SizeF(size.getWidth(), size.getHeight());
                                            long jB = lj1Var3.b(w02.q(sizeF.getWidth(), sizeF.getHeight()), w02.q(sizeF2.getWidth(), sizeF2.getHeight()));
                                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jB >> 32));
                                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jB & 4294967295L));
                                            RectF rectF2 = ud9.a;
                                            long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                                            int i24 = (int) (jFloatToRawIntBits >> 32);
                                            int i25 = (int) (jFloatToRawIntBits & 4294967295L);
                                            matrix2.setScale(Float.intBitsToFloat(i24), Float.intBitsToFloat(i25));
                                            SizeF sizeF3 = new SizeF(Float.intBitsToFloat(i24) * sizeF.getWidth(), Float.intBitsToFloat(i25) * sizeF.getHeight());
                                            SizeF sizeF4 = new SizeF(size.getWidth(), size.getHeight());
                                            long jRound = (Math.round(sizeF3.getWidth()) << 32) | (Math.round(sizeF3.getHeight()) & 4294967295L);
                                            long jRound2 = (Math.round(sizeF4.getWidth()) << 32) | (Math.round(sizeF4.getHeight()) & 4294967295L);
                                            int i26 = i18;
                                            if (i26 == 0) {
                                                y64Var = y64.X;
                                            } else {
                                                if (i26 != 1) {
                                                    qi0.n(u06.k(i26, "Invalid layout direction: "));
                                                    return null;
                                                }
                                                y64Var = y64.Y;
                                            }
                                            long jA = qdVar3.a(jRound, jRound2, y64Var);
                                            long jFloatToRawIntBits2 = (Float.floatToRawIntBits((int) (jA >> 32)) << 32) | (Float.floatToRawIntBits((int) (jA & 4294967295L)) & 4294967295L);
                                            matrix2.postTranslate(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)));
                                            RectF rectF3 = new RectF(0.0f, 0.0f, sizeF.getWidth(), sizeF.getHeight());
                                            matrix2.mapRect(rectF3);
                                            rectF = rectF3;
                                        } else {
                                            rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
                                        }
                                        RectF rectFF2 = hk8.f(sd9Var4, size2);
                                        Matrix matrix3 = new Matrix();
                                        RectF rectF4 = ud9.a;
                                        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
                                        matrix3.setRectToRect(rectFF2, rectF4, scaleToFit);
                                        matrix3.postRotate(i23);
                                        Matrix matrix4 = new Matrix();
                                        matrix4.setRectToRect(rectF4, rectF, scaleToFit);
                                        matrix3.postConcat(matrix4);
                                        if (sd9Var4.b) {
                                            if (hk8.l(i23)) {
                                                matrix3.preScale(1.0f, -1.0f, rectFF2.centerX(), rectFF2.centerY());
                                            } else {
                                                matrix3.preScale(-1.0f, 1.0f, rectFF2.centerX(), rectFF2.centerY());
                                            }
                                        }
                                        up5 up5Var4 = up5Var3;
                                        if (up5Var4 != null) {
                                            float[] fArrA = l75.a();
                                            s55.N(matrix3, fArrA);
                                            float f2 = fArrA[0];
                                            float f3 = fArrA[1];
                                            float f4 = fArrA[2];
                                            float f5 = fArrA[3];
                                            float f6 = fArrA[4];
                                            float f7 = fArrA[5];
                                            float f8 = fArrA[6];
                                            float f9 = fArrA[7];
                                            float f10 = fArrA[8];
                                            float f11 = fArrA[9];
                                            dj9Var = dj9Var2;
                                            float f12 = fArrA[10];
                                            z63Var = z63Var2;
                                            float f13 = fArrA[11];
                                            matrix = matrix3;
                                            float f14 = fArrA[12];
                                            float f15 = fArrA[13];
                                            i20 = i22;
                                            float f16 = fArrA[14];
                                            i19 = i21;
                                            float f17 = fArrA[15];
                                            float f18 = (f2 * f7) - (f3 * f6);
                                            float f19 = (f2 * f8) - (f4 * f6);
                                            float f20 = (f2 * f9) - (f5 * f6);
                                            float f21 = (f3 * f8) - (f4 * f7);
                                            float f22 = (f3 * f9) - (f5 * f7);
                                            float f23 = (f4 * f9) - (f5 * f8);
                                            float f24 = (f10 * f15) - (f11 * f14);
                                            float f25 = (f10 * f16) - (f12 * f14);
                                            float f26 = (f10 * f17) - (f13 * f14);
                                            float f27 = (f11 * f16) - (f12 * f15);
                                            float f28 = (f11 * f17) - (f13 * f15);
                                            float f29 = (f12 * f17) - (f13 * f16);
                                            float f30 = (f23 * f24) + (((f21 * f26) + ((f20 * f27) + ((f18 * f29) - (f19 * f28)))) - (f22 * f25));
                                            if (f30 != 0.0f) {
                                                float f31 = 1.0f / f30;
                                                fArrA[0] = yf9.a(f9, f27, (f7 * f29) - (f8 * f28), f31);
                                                fArrA[1] = yf9.i(f5, f27, (f4 * f28) + ((-f3) * f29), f31);
                                                fArrA[2] = yf9.a(f17, f21, (f15 * f23) - (f16 * f22), f31);
                                                fArrA[3] = yf9.i(f13, f21, (f12 * f22) + ((-f11) * f23), f31);
                                                float f32 = -f6;
                                                fArrA[4] = yf9.i(f9, f25, (f8 * f26) + (f32 * f29), f31);
                                                fArrA[5] = yf9.a(f5, f25, (f29 * f2) - (f4 * f26), f31);
                                                float f33 = -f14;
                                                fArrA[6] = yf9.i(f17, f19, (f16 * f20) + (f33 * f23), f31);
                                                fArrA[7] = yf9.a(f13, f19, (f10 * f23) - (f12 * f20), f31);
                                                fArrA[8] = yf9.a(f9, f24, (f6 * f28) - (f7 * f26), f31);
                                                fArrA[9] = yf9.i(f5, f24, (f26 * f3) + ((-f2) * f28), f31);
                                                fArrA[10] = yf9.a(f17, f18, (f14 * f22) - (f15 * f20), f31);
                                                fArrA[11] = yf9.i(f13, f18, (f20 * f11) + ((-f10) * f22), f31);
                                                fArrA[12] = yf9.i(f8, f24, (f7 * f25) + (f32 * f27), f31);
                                                fArrA[13] = yf9.a(f4, f24, (f2 * f27) - (f3 * f25), f31);
                                                fArrA[14] = yf9.i(f16, f18, (f15 * f19) + (f33 * f21), f31);
                                                fArrA[15] = yf9.a(f12, f18, (f10 * f21) - (f11 * f19), f31);
                                            }
                                            up5Var4.a.setValue(new l75(fArrA));
                                        } else {
                                            i19 = i21;
                                            z63Var = z63Var2;
                                            matrix = matrix3;
                                            dj9Var = dj9Var2;
                                            i20 = i22;
                                        }
                                        float f34 = i19;
                                        float f35 = i20;
                                        RectF rectF5 = new RectF(0.0f, 0.0f, f34, f35);
                                        matrix.mapRect(rectF5);
                                        z63 z63Var3 = z63Var;
                                        z63Var3.N0(ut8.a(0.0f, 0.0f));
                                        z63Var3.q(rectF5.width() / f34);
                                        z63Var3.i(rectF5.height() / f35);
                                        z63Var3.s(rectF5.left);
                                        z63Var3.f(rectF5.top);
                                        return dj9Var;
                                    }
                                }, 4);
                                return dj9.a;
                            }
                        });
                    }
                };
                b33Var2.k0(obj3);
                objP4 = obj3;
            } else {
                i4 = i7;
                obj = obj2;
                i5 = i8;
            }
            ll5 ll5VarO = y76.O(il5.b, (x13) objP4);
            boolean zI = b33Var2.i(lv9Var) | ((3670016 & i6) == 1048576) | b33Var2.g(zq5Var);
            Object objP5 = b33Var2.P();
            if (zI || objP5 == obj) {
                objP5 = new zu7((Object) lv9Var, (Object) h13Var, (Object) zq5Var, (byte) 19);
                b33Var2.k0(objP5);
            }
            b33Var = b33Var2;
            t(i4, i5, sd9Var, sm3Var, ll5VarO, (h13) objP5, b33Var, i6 & 896);
            b33Var.q(false);
            b33Var.q(false);
            b33Var.q(true);
            b33Var.q(false);
            b33Var.q(false);
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new vu(lv9Var, ll5Var, sd9Var, up5Var, qdVar, lj1Var, h13Var, i2);
        }
    }

    public static yx v() throws InterruptedException {
        jd1 jd1Var = yx.h;
        yx yxVar = ((yx[]) jd1Var.Z)[1];
        if (yxVar == null) {
            long jNanoTime = System.nanoTime();
            yx.k.await(yx.l, TimeUnit.MILLISECONDS);
            if (((yx[]) jd1Var.Z)[1] != null || System.nanoTime() - jNanoTime < yx.m) {
                return null;
            }
            return yx.i;
        }
        long jNanoTime2 = yxVar.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            yx.k.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        jd1Var.w(yxVar);
        yxVar.e = (byte) 2;
        return yxVar;
    }

    public static ux0 w(long j2, long j3, long j4, lf1 lf1Var, int i2) {
        long j5;
        long j6;
        long j7;
        int i3;
        long j8;
        long jD = (i2 & 2) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j3;
        long jD2 = (i2 & 4) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j4;
        di7 di7Var = l91.u;
        long jD3 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD4 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD5 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        b91 b91Var = ((h75) ((b33) lf1Var).k(j75.b)).a;
        ux0 ux0Var = b91Var.a0;
        if (ux0Var == null) {
            int i4 = by0.a;
            j5 = jD5;
            ux0 ux0Var2 = new ux0(f91.c(b91Var, 9), f91.c(b91Var, 25), p81.c(f91.c(b91Var, 17), 0.38f), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 25), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.38f), p81.c(f91.c(b91Var, 17), 0.38f), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 34));
            b91Var.a0 = ux0Var2;
            ux0Var = ux0Var2;
        } else {
            j5 = jD5;
        }
        long j9 = jD2 != 16 ? jD2 : ux0Var.a;
        long j10 = j2 != 16 ? j2 : ux0Var.b;
        if (jD3 != 16) {
            j6 = 16;
            j7 = jD3;
        } else {
            j6 = 16;
            j7 = ux0Var.c;
        }
        int i5 = (j5 > j6 ? 1 : (j5 == j6 ? 0 : -1));
        if (i5 != 0) {
            j8 = j5;
            i3 = i5;
        } else {
            i3 = i5;
            j8 = ux0Var.d;
        }
        long j11 = j2 != 16 ? j2 : ux0Var.e;
        if (jD == j6) {
            jD = ux0Var.f;
        }
        long j12 = jD;
        if (jD3 == 16) {
            jD3 = ux0Var.g;
        }
        long j13 = jD3;
        if (jD4 == j6) {
            jD4 = ux0Var.h;
        }
        long j14 = jD4;
        long j15 = i3 != 0 ? j5 : ux0Var.i;
        if (jD2 == 16) {
            jD2 = ux0Var.j;
        }
        return new ux0(j9, j10, j7, j8, j11, j12, j13, j14, j15, jD2);
    }

    public static final boolean x(View view, View view2) {
        if (view2.equals(view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    public static Bitmap y(Context context, Uri uri) throws IOException {
        Bitmap bitmapDecodeBitmap;
        int[] iArr;
        int i2;
        Object tg7Var;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(context.getContentResolver(), uri), new w60());
            } catch (b70 e2) {
                throw e2;
            } catch (Exception unused) {
                bitmapDecodeBitmap = null;
            } catch (OutOfMemoryError e3) {
                throw e3;
            }
            if (bitmapDecodeBitmap != null) {
                return bitmapDecodeBitmap;
            }
        }
        ContentResolver contentResolver = context.getContentResolver();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        try {
            BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            inputStreamOpenInputStream.close();
            int i3 = options.outWidth;
            int i4 = options.outHeight;
            if (i3 <= 0 || i4 <= 0) {
                return null;
            }
            if (i3 * i4 > 200000000) {
                throw new b70();
            }
            if (i3 <= 0 || i4 <= 0) {
                iArr = new int[]{0, 0};
            } else {
                double dMin = Math.min(1.0d, Math.min(1024.0d / Math.min(i3, i4), 3072.0d / Math.max(i3, i4)));
                int iL0 = k75.l0(i3 * dMin);
                if (iL0 < 1) {
                    iL0 = 1;
                }
                int iL02 = k75.l0(i4 * dMin);
                if (iL02 < 1) {
                    iL02 = 1;
                }
                iArr = new int[]{iL0, iL02};
            }
            int iMin = Math.min(iArr[0], iArr[1]);
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            int iMin2 = Math.min(i3, i4);
            if (iMin2 > 0) {
                i2 = 1;
                while (true) {
                    int i5 = i2 * 2;
                    if (iMin2 / i5 < iMin) {
                        break;
                    }
                    i2 = i5;
                }
            } else {
                i2 = 1;
            }
            options2.inSampleSize = i2;
            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options2);
                inputStreamOpenInputStream.close();
                if (bitmapDecodeStream == null) {
                    return null;
                }
                try {
                    inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            tg7Var = Integer.valueOf(new ExifInterface(inputStreamOpenInputStream).getAttributeInt("Orientation", 1));
                            inputStreamOpenInputStream.close();
                        } finally {
                        }
                    } else {
                        tg7Var = null;
                    }
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Integer num = (Integer) (tg7Var instanceof tg7 ? null : tg7Var);
                int iIntValue = num != null ? num.intValue() : 1;
                Matrix matrix = new Matrix();
                float fMin = iMin / Math.min(bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                if (fMin < 0.995f) {
                    matrix.postScale(fMin, fMin);
                }
                switch (iIntValue) {
                    case 2:
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 3:
                        matrix.postRotate(180.0f);
                        break;
                    case 4:
                        matrix.postScale(1.0f, -1.0f);
                        break;
                    case 5:
                        matrix.postRotate(90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 6:
                        matrix.postRotate(90.0f);
                        break;
                    case 7:
                        matrix.postRotate(270.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 8:
                        matrix.postRotate(270.0f);
                        break;
                }
                if (matrix.isIdentity()) {
                    return bitmapDecodeStream;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, true);
                bitmapCreateBitmap.getClass();
                if (bitmapCreateBitmap == bitmapDecodeStream) {
                    return bitmapCreateBitmap;
                }
                bitmapDecodeStream.recycle();
                return bitmapCreateBitmap;
            } finally {
            }
        } finally {
        }
    }

    public static final float z(int i2, int i3, float[] fArr, float[] fArr2) {
        int i4 = i2 * 4;
        return (fArr[i4 + 3] * fArr2[12 + i3]) + (fArr[i4 + 2] * fArr2[8 + i3]) + (fArr[i4 + 1] * fArr2[4 + i3]) + (fArr[i4] * fArr2[i3]);
    }
}

package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.inputmethod.ExtractedText;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class i52 {
    public static hl3 a;
    public static hl3 b;
    public static hl3 c;
    public static volatile ce1 d;
    public static volatile ce1 e;
    public static volatile ce1 f;
    public static volatile ce1 g;
    public static hl3 h;
    public static hl3 i;

    public static final hl3 A() {
        hl3 hl3Var = h;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Screenshot", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(17.0f, 1.01f, 7.0f, 1.0f);
        w86VarG.d(5.9f, 1.0f, 5.0f, 1.9f, 5.0f, 3.0f);
        w86VarG.n(18.0f);
        w86VarG.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarG.g(10.0f);
        w86VarG.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarG.m(3.0f);
        w86VarG.d(19.0f, 1.9f, 18.1f, 1.01f, 17.0f, 1.01f);
        w86VarG.c();
        w86VarG.j(17.0f, 18.0f);
        w86VarG.f(7.0f);
        w86VarG.m(6.0f);
        w86VarG.g(10.0f);
        w86VarG.m(18.0f);
        w86VarG.c();
        w86VarG.j(9.5f, 8.5f);
        w86VarG.g(1.75f);
        w86VarG.d(11.66f, 8.5f, 12.0f, 8.16f, 12.0f, 7.75f);
        w86VarG.n(0.0f);
        w86VarG.d(12.0f, 7.34f, 11.66f, 7.0f, 11.25f, 7.0f);
        w86VarG.g(-2.5f);
        w86VarG.d(8.34f, 7.0f, 8.0f, 7.34f, 8.0f, 7.75f);
        w86VarG.n(2.5f);
        w86VarG.d(8.0f, 10.66f, 8.34f, 11.0f, 8.75f, 11.0f);
        w86VarG.g(0.0f);
        w86VarG.e(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        w86VarG.m(8.5f);
        w86VarG.c();
        w86VarG.j(12.75f, 17.0f);
        w86VarG.g(2.5f);
        w86VarG.e(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        w86VarG.n(-2.5f);
        w86VarG.e(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        w86VarG.g(0.0f);
        w86VarG.e(-0.41f, 0.0f, -0.75f, 0.34f, -0.75f, 0.75f);
        w86VarG.n(1.75f);
        w86VarG.g(-1.75f);
        w86VarG.e(-0.41f, 0.0f, -0.75f, 0.34f, -0.75f, 0.75f);
        w86VarG.i(0.0f, 0.0f);
        w86VarG.d(12.0f, 16.66f, 12.34f, 17.0f, 12.75f, 17.0f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        h = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 B() {
        hl3 hl3Var = i;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("AutoMirrored.Rounded.Send", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(3.4f, 20.4f, 17.45f, -7.48f);
        w86VarE.e(0.81f, -0.35f, 0.81f, -1.49f, 0.0f, -1.84f);
        w86VarE.h(3.4f, 3.6f);
        w86VarE.e(-0.66f, -0.29f, -1.39f, 0.2f, -1.39f, 0.91f);
        w86VarE.h(2.0f, 9.12f);
        w86VarE.e(0.0f, 0.5f, 0.37f, 0.93f, 0.87f, 0.99f);
        w86VarE.h(17.0f, 12.0f);
        w86VarE.h(2.87f, 13.88f);
        w86VarE.e(-0.5f, 0.07f, -0.87f, 0.5f, -0.87f, 1.0f);
        w86VarE.i(0.01f, 4.61f);
        w86VarE.e(0.0f, 0.71f, 0.73f, 1.2f, 1.39f, 0.91f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        i = hl3VarD;
        return hl3VarD;
    }

    public static long C(double d2) {
        w02.z("not a normal value", G(d2));
        int exponent = Math.getExponent(d2);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d2) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    public static final int D(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static ArrayList E(int i2, RectF rectF, float f2) {
        int i3;
        float f3 = 0.0f;
        if (1 <= i2) {
            int i4 = 1;
            i3 = 1;
            while (true) {
                float fMin = Math.min(Math.min((rectF.width() - ((i4 - 1) * 30.0f)) / (i4 * 440.0f), (rectF.height() - ((r9 - 1) * 30.0f)) / (((int) Math.ceil(i2 / r10)) * 660.0f)), f2);
                if (fMin > f3) {
                    i3 = i4;
                    f3 = fMin;
                }
                if (i4 == i2) {
                    break;
                }
                i4++;
            }
        } else {
            i3 = 1;
        }
        float fMax = Math.max(0.2f, f3);
        int iCeil = (int) Math.ceil(i2 / r7);
        float f4 = 440.0f * fMax;
        float f5 = 660.0f * fMax;
        float fWidth = ((rectF.width() - (((i3 - 1) * 30.0f) + (i3 * f4))) / 2.0f) + rectF.left;
        float fHeight = ((rectF.height() - (((iCeil - 1) * 30.0f) + (iCeil * f5))) / 2.0f) + rectF.top;
        ArrayList arrayList = new ArrayList(i2);
        for (int i5 = 0; i5 < i2; i5++) {
            arrayList.add(new vu0((f4 / 2.0f) + ((f4 + 30.0f) * (i5 % i3)) + fWidth, (f5 / 2.0f) + ((f5 + 30.0f) * (i5 / i3)) + fHeight, fMax, i5 % 2 == 0 ? 1.5f : -1.5f, 0.0f, 224));
        }
        return arrayList;
    }

    public static final ArrayList F(h34 h34Var) {
        long jLongValue;
        List<h34> listR = ym8.r(h34Var);
        ArrayList arrayList = new ArrayList();
        for (h34 h34Var2 : listR) {
            String strX = ym8.x(ym8.f(h34Var2, "url"));
            pl3 pl3Var = null;
            if (strX != null && zp8.N(strX, "https://", false)) {
                Long lU = ym8.u(ym8.f(h34Var2, "width"));
                if (lU != null) {
                    jLongValue = lU.longValue();
                } else {
                    Long lU2 = ym8.u(ym8.f(h34Var2, "maxWidth"));
                    jLongValue = lU2 != null ? lU2.longValue() : 0L;
                }
                pl3Var = new pl3(strX, (int) jLongValue);
            }
            if (pl3Var != null) {
                arrayList.add(pl3Var);
            }
        }
        return arrayList;
    }

    public static boolean G(double d2) {
        return Math.getExponent(d2) <= 1023;
    }

    public static final boolean H(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[3] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[7] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f && fArr[11] == 0.0f && fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f;
    }

    public static final boolean I(String str) {
        str.getClass();
        return rp8.R(str, "PersistedQueryNotFound", true) || rp8.R(str, "persisted query", true) || rp8.R(str, "Invalid query hash", true);
    }

    public static Double J(String str) {
        Double D;
        if (str == null || (D = yp8.D(zp8.K(rp8.D0(str).toString(), ',', '.'))) == null || Math.abs(D.doubleValue()) > Double.MAX_VALUE) {
            return null;
        }
        return D;
    }

    public static List K(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? r55.Z(l(235.0f, 470.0f, 0.74f, -6.0f, 28.0f), l(850.0f, 395.0f, 0.74f, 6.0f, -28.0f), l(225.0f, 1400.0f, 0.76f, 4.0f, 30.0f), l(860.0f, 1335.0f, 0.76f, -4.0f, -30.0f), l(540.0f, 800.0f, 0.76f, 0.0f, 0.0f)) : r55.Z(l(275.0f, 540.0f, 0.86f, -5.0f, 26.0f), l(810.0f, 455.0f, 0.86f, 5.0f, -26.0f), l(250.0f, 1350.0f, 0.86f, 4.0f, 28.0f), l(850.0f, 1285.0f, 0.86f, -4.0f, -28.0f)) : r55.Z(l(275.0f, 540.0f, 0.86f, -5.0f, 26.0f), l(810.0f, 455.0f, 0.86f, 5.0f, -26.0f), l(250.0f, 1350.0f, 0.86f, 4.0f, 28.0f)) : r55.Z(l(275.0f, 560.0f, 0.88f, -5.0f, 26.0f), l(805.0f, 480.0f, 0.88f, 5.0f, -26.0f)) : r55.Y(l(330.0f, 720.0f, 0.98f, -5.0f, 24.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:245:0x022b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static x76 L(String str) throws v76 {
        gj4 gj4Var;
        rp2 rp2Var;
        int size;
        double dDoubleValue;
        str.getClass();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        gj4 gj4Var2 = new gj4(str);
        boolean z = false;
        int i2 = 0;
        double d2 = 0.0d;
        while (gj4Var2.hasNext()) {
            String string = rp8.D0((String) gj4Var2.next()).toString();
            char[] cArr = new char[1];
            cArr[z ? 1 : 0] = 65279;
            String strI0 = rp8.I0(string, cArr);
            if (strI0.length() == 0 || zp8.N(strI0, "#", z) || zp8.N(strI0, ";", z)) {
                gj4Var = gj4Var2;
                gj4Var2 = gj4Var;
                z = false;
            } else {
                int iB0 = rp8.b0(strI0, ':', z ? 1 : 0, 6);
                String string2 = iB0 > 0 ? rp8.D0(strI0.substring(z ? 1 : 0, iB0)).toString() : "";
                if (iB0 > 0) {
                    strI0 = rp8.D0(strI0.substring(iB0 + 1)).toString();
                }
                int i3 = 2;
                Double dJ = null;
                Object obj = null;
                rg2 rg2Var = null;
                if (zp8.G(string2, "preamp")) {
                    Iterator it = rp8.r0(strI0, new char[]{' ', '\t'}).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (((String) next).length() > 0) {
                                obj = next;
                            }
                        }
                    }
                    Double dJ2 = J((String) obj);
                    w76 w76Var = w76.Z;
                    if (dJ2 == null) {
                        throw new v76(w76Var, z ? 1 : 0, strI0);
                    }
                    double dDoubleValue2 = dJ2.doubleValue();
                    if (dDoubleValue2 < -50.0d || dDoubleValue2 > 50.0d) {
                        throw new v76(w76Var, z ? 1 : 0, strI0);
                    }
                    d2 = dDoubleValue2;
                } else {
                    if (zp8.N(string2, "filter", true)) {
                        i2++;
                        List listR0 = rp8.r0(strI0, new char[]{' ', '\t'});
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : listR0) {
                            if (((String) obj2).length() > 0) {
                                arrayList2.add(obj2);
                            }
                        }
                        boolean zIsEmpty = arrayList2.isEmpty();
                        w76 w76Var2 = w76.k0;
                        if (zIsEmpty) {
                            throw new v76(w76Var2, i2, strI0);
                        }
                        if (!zp8.G((String) arrayList2.get(z ? 1 : 0), "ON")) {
                            gj4Var = gj4Var2;
                        } else {
                            if (arrayList2.size() < 2) {
                                throw new v76(w76Var2, i2, strI0);
                            }
                            String upperCase = ((String) arrayList2.get(1)).toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            switch (upperCase.hashCode()) {
                                case 2312:
                                    if (!upperCase.equals("HP")) {
                                        throw new v76(w76.l0, i2, (String) arrayList2.get(1));
                                    }
                                    rp2Var = rp2.j0;
                                    Double dJ3 = null;
                                    Double dJ4 = null;
                                    while (true) {
                                        size = arrayList2.size();
                                        w76 w76Var3 = w76.j0;
                                        w76 w76Var4 = w76.i0;
                                        gj4Var = gj4Var2;
                                        w76 w76Var5 = w76.h0;
                                        if (i3 < size) {
                                            String str2 = (String) arrayList2.get(i3);
                                            Double d3 = dJ3;
                                            int i4 = i3 + 1;
                                            String str3 = (String) i81.M0(i4, arrayList2);
                                            if (zp8.G(str2, "Fc")) {
                                                dJ = J(str3);
                                                if (dJ == null) {
                                                    throw new v76(w76Var5, i2, str3 != null ? str3 : "");
                                                }
                                            } else {
                                                if (zp8.G(str2, "Gain")) {
                                                    dJ3 = J(str3);
                                                    if (dJ3 == null) {
                                                        throw new v76(w76Var4, i2, str3 != null ? str3 : "");
                                                    }
                                                    i3 += 2;
                                                } else if (zp8.G(str2, "Q")) {
                                                    dJ4 = J(str3);
                                                    if (dJ4 == null) {
                                                        throw new v76(w76Var3, i2, str3 != null ? str3 : "");
                                                    }
                                                } else {
                                                    dJ3 = d3;
                                                    i3 = i4;
                                                }
                                                gj4Var2 = gj4Var;
                                            }
                                            i3 += 2;
                                            dJ3 = d3;
                                            gj4Var2 = gj4Var;
                                        } else {
                                            Double d4 = dJ3;
                                            if (dJ == null) {
                                                throw new v76(w76Var5, i2, "");
                                            }
                                            double dDoubleValue3 = dJ.doubleValue();
                                            if (dDoubleValue3 <= 0.0d || dDoubleValue3 > 100000.0d) {
                                                throw new v76(w76Var5, i2, String.valueOf(dDoubleValue3));
                                            }
                                            double dDoubleValue4 = d4 != null ? d4.doubleValue() : 0.0d;
                                            rp2 rp2Var2 = rp2.Y;
                                            if ((rp2Var == rp2Var2 || rp2Var == rp2.Z || rp2Var == rp2.h0) && d4 == null) {
                                                throw new v76(w76Var4, i2, "");
                                            }
                                            if (dDoubleValue4 < -30.0d || dDoubleValue4 > 30.0d) {
                                                throw new v76(w76Var4, i2, String.valueOf(dDoubleValue4));
                                            }
                                            boolean z2 = rp2Var == rp2Var2 || rp2Var == rp2.i0 || rp2Var == rp2.j0;
                                            if (dJ4 != null) {
                                                dDoubleValue = dJ4.doubleValue();
                                            } else {
                                                if (z2) {
                                                    throw new v76(w76Var3, i2, "");
                                                }
                                                dDoubleValue = 0.71d;
                                            }
                                            double d5 = dDoubleValue;
                                            if (d5 <= 0.0d || d5 > 20.0d) {
                                                throw new v76(w76Var3, i2, String.valueOf(d5));
                                            }
                                            rg2Var = new rg2(rp2Var, dDoubleValue3, dDoubleValue4, d5);
                                            break;
                                        }
                                    }
                                    break;
                                case 2315:
                                    if (!upperCase.equals("HS")) {
                                        throw new v76(w76.l0, i2, (String) arrayList2.get(1));
                                    }
                                    rp2Var = rp2.h0;
                                    Double dJ32 = null;
                                    Double dJ42 = null;
                                    while (true) {
                                        size = arrayList2.size();
                                        w76 w76Var32 = w76.j0;
                                        w76 w76Var42 = w76.i0;
                                        gj4Var = gj4Var2;
                                        w76 w76Var52 = w76.h0;
                                        if (i3 < size) {
                                        }
                                        gj4Var2 = gj4Var;
                                    }
                                    break;
                                case 2436:
                                    if (!upperCase.equals("LP")) {
                                        throw new v76(w76.l0, i2, (String) arrayList2.get(1));
                                    }
                                    rp2Var = rp2.i0;
                                    Double dJ322 = null;
                                    Double dJ422 = null;
                                    while (true) {
                                        size = arrayList2.size();
                                        w76 w76Var322 = w76.j0;
                                        w76 w76Var422 = w76.i0;
                                        gj4Var = gj4Var2;
                                        w76 w76Var522 = w76.h0;
                                        if (i3 < size) {
                                        }
                                        gj4Var2 = gj4Var;
                                    }
                                    break;
                                case 2439:
                                    if (!upperCase.equals("LS")) {
                                        throw new v76(w76.l0, i2, (String) arrayList2.get(1));
                                    }
                                    rp2Var = rp2.Z;
                                    Double dJ3222 = null;
                                    Double dJ4222 = null;
                                    while (true) {
                                        size = arrayList2.size();
                                        w76 w76Var3222 = w76.j0;
                                        w76 w76Var4222 = w76.i0;
                                        gj4Var = gj4Var2;
                                        w76 w76Var5222 = w76.h0;
                                        if (i3 < size) {
                                        }
                                        gj4Var2 = gj4Var;
                                    }
                                    break;
                                case 2555:
                                    if (!upperCase.equals("PK")) {
                                        throw new v76(w76.l0, i2, (String) arrayList2.get(1));
                                    }
                                    rp2Var = rp2.Y;
                                    Double dJ32222 = null;
                                    Double dJ42222 = null;
                                    while (true) {
                                        size = arrayList2.size();
                                        w76 w76Var32222 = w76.j0;
                                        w76 w76Var42222 = w76.i0;
                                        gj4Var = gj4Var2;
                                        w76 w76Var52222 = w76.h0;
                                        if (i3 < size) {
                                        }
                                        gj4Var2 = gj4Var;
                                    }
                                    break;
                                case 71753:
                                    if (!upperCase.equals("HPQ")) {
                                        throw new v76(w76.l0, i2, (String) arrayList2.get(1));
                                    }
                                    rp2Var = rp2.j0;
                                    Double dJ322222 = null;
                                    Double dJ422222 = null;
                                    while (true) {
                                        size = arrayList2.size();
                                        w76 w76Var322222 = w76.j0;
                                        w76 w76Var422222 = w76.i0;
                                        gj4Var = gj4Var2;
                                        w76 w76Var522222 = w76.h0;
                                        if (i3 < size) {
                                        }
                                        gj4Var2 = gj4Var;
                                    }
                                    break;
                                case 71832:
                                    if (!upperCase.equals("HSC")) {
                                        throw new v76(w76.l0, i2, (String) arrayList2.get(1));
                                    }
                                    rp2Var = rp2.h0;
                                    Double dJ3222222 = null;
                                    Double dJ4222222 = null;
                                    while (true) {
                                        size = arrayList2.size();
                                        w76 w76Var3222222 = w76.j0;
                                        w76 w76Var4222222 = w76.i0;
                                        gj4Var = gj4Var2;
                                        w76 w76Var5222222 = w76.h0;
                                        if (i3 < size) {
                                        }
                                        gj4Var2 = gj4Var;
                                    }
                                    break;
                                case 75597:
                                    if (!upperCase.equals("LPQ")) {
                                        throw new v76(w76.l0, i2, (String) arrayList2.get(1));
                                    }
                                    rp2Var = rp2.i0;
                                    Double dJ32222222 = null;
                                    Double dJ42222222 = null;
                                    while (true) {
                                        size = arrayList2.size();
                                        w76 w76Var32222222 = w76.j0;
                                        w76 w76Var42222222 = w76.i0;
                                        gj4Var = gj4Var2;
                                        w76 w76Var52222222 = w76.h0;
                                        if (i3 < size) {
                                        }
                                        gj4Var2 = gj4Var;
                                    }
                                    break;
                                case 75676:
                                    if (!upperCase.equals("LSC")) {
                                        throw new v76(w76.l0, i2, (String) arrayList2.get(1));
                                    }
                                    rp2Var = rp2.Z;
                                    Double dJ322222222 = null;
                                    Double dJ422222222 = null;
                                    while (true) {
                                        size = arrayList2.size();
                                        w76 w76Var322222222 = w76.j0;
                                        w76 w76Var422222222 = w76.i0;
                                        gj4Var = gj4Var2;
                                        w76 w76Var522222222 = w76.h0;
                                        if (i3 < size) {
                                        }
                                        gj4Var2 = gj4Var;
                                    }
                                    break;
                                case 79100:
                                    if (!upperCase.equals("PEQ")) {
                                        throw new v76(w76.l0, i2, (String) arrayList2.get(1));
                                    }
                                    rp2Var = rp2.Y;
                                    Double dJ3222222222 = null;
                                    Double dJ4222222222 = null;
                                    while (true) {
                                        size = arrayList2.size();
                                        w76 w76Var3222222222 = w76.j0;
                                        w76 w76Var4222222222 = w76.i0;
                                        gj4Var = gj4Var2;
                                        w76 w76Var5222222222 = w76.h0;
                                        if (i3 < size) {
                                        }
                                        gj4Var2 = gj4Var;
                                    }
                                    break;
                                case 2451679:
                                    if (!upperCase.equals("PEAK")) {
                                        throw new v76(w76.l0, i2, (String) arrayList2.get(1));
                                    }
                                    rp2Var = rp2.Y;
                                    Double dJ32222222222 = null;
                                    Double dJ42222222222 = null;
                                    while (true) {
                                        size = arrayList2.size();
                                        w76 w76Var32222222222 = w76.j0;
                                        w76 w76Var42222222222 = w76.i0;
                                        gj4Var = gj4Var2;
                                        w76 w76Var52222222222 = w76.h0;
                                        if (i3 < size) {
                                        }
                                        gj4Var2 = gj4Var;
                                    }
                                    break;
                                default:
                                    throw new v76(w76.l0, i2, (String) arrayList2.get(1));
                            }
                        }
                        if (rg2Var != null) {
                            arrayList.add(rg2Var);
                            if (arrayList.size() > 20) {
                                throw new v76(w76.Y, arrayList.size(), 4);
                            }
                        }
                    } else {
                        gj4Var = gj4Var2;
                        if (string2.length() > 0) {
                            linkedHashMap.put(string2, strI0);
                        }
                    }
                    gj4Var2 = gj4Var;
                    z = false;
                }
            }
        }
        if (arrayList.isEmpty()) {
            throw new v76(w76.X, 0, 6);
        }
        return new x76(d2, arrayList, linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final String M(h34 h34Var, int i2) {
        Object next;
        pl3 next2;
        ArrayList arrayListF = F(h34Var);
        ArrayList arrayList = new ArrayList();
        int size = arrayListF.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayListF.get(i3);
            i3++;
            if (((pl3) obj).b >= i2) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i4 = ((pl3) next).b;
                do {
                    Object next3 = it.next();
                    int i5 = ((pl3) next3).b;
                    if (i4 > i5) {
                        next = next3;
                        i4 = i5;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        pl3 pl3Var = (pl3) next;
        if (pl3Var == null) {
            Iterator it2 = arrayListF.iterator();
            if (it2.hasNext()) {
                next2 = it2.next();
                if (it2.hasNext()) {
                    int i6 = ((pl3) next2).b;
                    do {
                        Object next4 = it2.next();
                        int i7 = ((pl3) next4).b;
                        next2 = next2;
                        if (i6 < i7) {
                            next2 = next4;
                            i6 = i7;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next2 = 0;
            }
            pl3Var = next2;
        }
        if (pl3Var != null) {
            return pl3Var.a;
        }
        return null;
    }

    public static final List N(List list, boolean z) {
        list.getClass();
        tp2 tp2Var = new tp2(new tp2(new tt(list, (byte) 1), true, new ad4((byte) 25)), true, new x10((byte) 10, z));
        u42 u42Var = new u42(tp2Var.iterator(), new ad4((byte) 26));
        if (!u42Var.hasNext()) {
            return ge2.X;
        }
        Object next = u42Var.next();
        if (!u42Var.hasNext()) {
            return r55.Y(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (u42Var.hasNext()) {
            arrayList.add(u42Var.next());
        }
        return arrayList;
    }

    public static final zq5 O(lf1 lf1Var, v13 v13Var, Object obj) {
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = n62.N(obj);
            b33Var.k0(objP);
        }
        zq5 zq5Var = (zq5) objP;
        boolean zI = b33Var.i(v13Var);
        Object objP2 = b33Var.P();
        if (zI || objP2 == zh0Var) {
            objP2 = new p98(v13Var, zq5Var, null, (byte) 0);
            b33Var.k0(objP2);
        }
        mj7.W(b33Var, (v13) objP2, dj9.a);
        return zq5Var;
    }

    public static final zq5 P(Object obj, Object obj2, v13 v13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = n62.N(obj);
            b33Var.k0(objP);
        }
        zq5 zq5Var = (zq5) objP;
        boolean zI = b33Var.i(v13Var);
        Object objP2 = b33Var.P();
        if (zI || objP2 == zh0Var) {
            objP2 = new p98(v13Var, zq5Var, null, (byte) 1);
            b33Var.k0(objP2);
        }
        mj7.W(b33Var, (v13) objP2, obj2);
        return zq5Var;
    }

    public static final zq5 Q(Object[] objArr, v13 v13Var, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        ek1 ek1Var = null;
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = n62.N(null);
            b33Var.k0(objP);
        }
        zq5 zq5Var = (zq5) objP;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zI = b33Var.i(v13Var);
        Object objP2 = b33Var.P();
        if (zI || objP2 == zh0Var) {
            objP2 = new p98(v13Var, zq5Var, ek1Var, (byte) 4);
            b33Var.k0(objP2);
        }
        mj7.Z(objArrCopyOf, (v13) objP2, b33Var);
        return zq5Var;
    }

    public static int R(int i2, i86 i86Var) {
        switch (i2) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i2 - 2);
            case 6:
                return i86Var.A() + 1;
            case 7:
                return i86Var.H() + 1;
            case 8:
            case 9:
            case DictionaryEntry.BASE_FORM /* 10 */:
            case DictionaryEntry.READING /* 11 */:
            case DictionaryEntry.PRONUNCIATION /* 12 */:
            case 13:
            case 14:
            case 15:
                return 256 << (i2 - 8);
            default:
                return -1;
        }
    }

    public static final v63 S(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        t63 t63Var = (t63) b33Var.k(jg1.h);
        Object objP = b33Var.P();
        if (objP == kf1.a) {
            objP = new u63(t63Var);
            b33Var.k0(objP);
        }
        return ((u63) objP).Y;
    }

    public static final im8 T(boolean z, boolean z2, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        hf0 hf0Var = (hf0) b33Var.k(jf0.a);
        y64 y64Var = (y64) b33Var.k(jg1.o);
        boolean zE = ((((i2 & 896) ^ 384) > 256 && b33Var.g(f13Var)) || (i2 & 384) == 256) | ((((i2 & 14) ^ 6) > 4 && b33Var.h(z)) || (i2 & 6) == 4) | b33Var.e(y64Var.ordinal()) | b33Var.g(hf0Var) | ((((i2 & 112) ^ 48) > 32 && b33Var.h(z2)) || (i2 & 48) == 32);
        Object objP = b33Var.P();
        if (zE || objP == kf1.a) {
            im8 im8Var = new im8(f13Var, z, y64Var, z2, hf0Var);
            b33Var.k0(im8Var);
            objP = im8Var;
        }
        return (im8) objP;
    }

    public static final du4 U(fc5 fc5Var) {
        Object tg7Var;
        String str;
        Bundle bundle = fc5Var.d.J;
        String string = bundle != null ? bundle.getString("live_by") : null;
        if (string == null) {
            return null;
        }
        if (rp8.e0(string) || string.length() > 4000) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        try {
            tg7Var = (du4) yo4.a.b(du4.Companion.serializer(), string);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        du4 du4Var = (du4) tg7Var;
        if (du4Var == null) {
            return null;
        }
        if (rp8.e0(du4Var.a) && (((str = du4Var.b) == null || rp8.e0(str)) && rp8.e0(du4Var.c))) {
            return null;
        }
        return du4Var;
    }

    public static final h34 V(h34 h34Var, String... strArr) throws tg8 {
        tl2 tl2Var = new tl2(2);
        ArrayList arrayList = tl2Var.X;
        arrayList.add("data");
        tl2Var.j(strArr);
        h34 h34VarF = ym8.f(h34Var, arrayList.toArray(new Object[arrayList.size()]));
        if (h34VarF != null && (h34VarF instanceof x34)) {
            return h34VarF;
        }
        String strX = ym8.x(ym8.f(h34Var, "errors", 0, "message"));
        if (strX == null) {
            strX = rt.S0(strArr, ".", null, null, null, 62);
        }
        throw new tg8("unexpected answer: ".concat(strX), null);
    }

    public static int W(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static final List X(List list, km6 km6Var, boolean z) {
        Comparator d12Var;
        list.getClass();
        km6Var.getClass();
        int iOrdinal = km6Var.ordinal();
        if (iOrdinal == 0) {
            d12Var = new d12((byte) 10);
        } else if (iOrdinal == 1) {
            d12Var = new tg((byte) 17);
        } else if (iOrdinal == 2) {
            d12Var = new d12((byte) 11);
        } else {
            if (iOrdinal != 3) {
                k91.d();
                return null;
            }
            d12Var = new d12((byte) 12);
        }
        if (z) {
            d12Var = d12Var.reversed();
        }
        d12Var.getClass();
        return i81.k1(list, d12Var);
    }

    public static final void Y(lj7 lj7Var) {
        if (((AtomicBoolean) lj7Var.g.h0).get()) {
            qi0.p("Database is closed");
        }
    }

    public static int[] Z(Collection collection) {
        if (collection instanceof au3) {
            au3 au3Var = (au3) collection;
            return Arrays.copyOfRange(au3Var.X, au3Var.Y, au3Var.Z);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = array[i2];
            obj.getClass();
            iArr[i2] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static final void a(String str, int i2, Integer num, boolean z, h13 h13Var, lf1 lf1Var, int i3) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1843072899);
        int i4 = i3 | (b33Var2.g(str) ? 4 : 2) | (b33Var2.e(i2) ? 32 : 16) | (b33Var2.g(num) ? 256 : 128);
        if (b33Var2.S(i4 & 1, (i4 & 9363) != 9362)) {
            b89 b89Var = ((dh9) b33Var2.k(i89.b)).f;
            long j = ((k76) b33Var2.k(i89.a)).f;
            il5 il5Var = il5.b;
            z69.b(str, rr5.j0(il5Var, 0.0f, 10.0f, 0.0f, 6.0f, 5), j, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var2, (i4 & 14) | 48, 0, 131064);
            b33Var = b33Var2;
            ll5 ll5VarG = st3.G(il5Var, st3.E(b33Var), true, false);
            el7 el7VarA = cl7.a(new ys(6.0f, true, new qi0((byte) 6)), t.s0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG);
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
            zh0 zh0Var = kf1.a;
            if (z) {
                b33Var.b0(-228601440);
                String strI = un9.i(R.string.backup_csv_none, b33Var);
                boolean z2 = num == null;
                Object objP = b33Var.P();
                if (objP == zh0Var) {
                    objP = new ep1(h13Var, (byte) 9);
                    b33Var.k0(objP);
                }
                o42.l(strI, z2, (f13) objP, b33Var, 0);
            } else {
                b33Var.b0(1503375483);
            }
            b33Var.q(false);
            b33Var.b0(-228598277);
            int i5 = 0;
            while (i5 < i2) {
                int i6 = i5 + 1;
                String strJ = un9.j(R.string.backup_csv_column, new Object[]{Integer.valueOf(i6)}, b33Var);
                boolean z3 = num != null && num.intValue() == i5;
                boolean zE = b33Var.e(i5);
                Object objP2 = b33Var.P();
                if (zE || objP2 == zh0Var) {
                    objP2 = new an3(h13Var, i5, (byte) 0);
                    b33Var.k0(objP2);
                }
                o42.l(strJ, z3, (f13) objP2, b33Var, 0);
                i5 = i6;
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q11(str, i2, num, z, h13Var, i3);
        }
    }

    public static final long a0(long j) {
        return ri1.a(qi1.j(j), qi1.h(j), qi1.i(j), qi1.g(j));
    }

    public static final void b(hq1 hq1Var, gq1 gq1Var, f13 f13Var, h13 h13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        f13Var.getClass();
        h13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1049930296);
        int i3 = i2 | (b33Var2.i(hq1Var) ? 4 : 2) | (b33Var2.g(gq1Var) ? 32 : 16) | (b33Var2.i(h13Var) ? 2048 : 1024);
        if (b33Var2.S(i3 & 1, (i3 & 1171) != 1170)) {
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Integer.valueOf(gq1Var.a));
                b33Var2.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(Integer.valueOf(gq1Var.b));
                b33Var2.k0(objP2);
            }
            zq5 zq5Var2 = (zq5) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
                objP3 = n62.N(gq1Var.c);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var3 = (zq5) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var) {
                objP4 = n62.N(Boolean.valueOf(gq1Var.d));
                b33Var2.k0(objP4);
            }
            zq5 zq5Var4 = (zq5) objP4;
            int i4 = hq1Var.a;
            String strI = un9.i(R.string.backup_csv_map_title, b33Var2);
            String strI2 = un9.i(R.string.backup_continue, b33Var2);
            boolean z = i4 > 0;
            boolean z2 = (i3 & 7168) == 2048;
            Object objP5 = b33Var2.P();
            if (z2 || objP5 == zh0Var) {
                qh qhVar = new qh((Object) h13Var, (Object) zq5Var, (Object) zq5Var2, (Object) zq5Var3, (Object) zq5Var4, (byte) 6);
                b33Var2.k0(qhVar);
                objP5 = qhVar;
            }
            b33Var = b33Var2;
            v62.f(strI, f13Var, strI2, z, (f13) objP5, un9.i(R.string.library_cancel, b33Var2), false, false, false, null, rw.Y(561051998, new sb(i4, zq5Var2, zq5Var, zq5Var3, hq1Var, zq5Var4), b33Var2), b33Var, 1572912, 1920);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gh4((byte) 12, i2, hq1Var, gq1Var, f13Var, h13Var);
        }
    }

    public static final ExtractedText b0(h69 h69Var) {
        ExtractedText extractedText = new ExtractedText();
        String str = h69Var.a.Y;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = h69Var.b;
        extractedText.selectionStart = q79.f(j);
        extractedText.selectionEnd = q79.e(j);
        extractedText.flags = !rp8.S(h69Var.a.Y, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final int c(zq5 zq5Var) {
        return ((Number) zq5Var.getValue()).intValue();
    }

    public static final fc5 c0(mt4 mt4Var) {
        mt4Var.getClass();
        String str = mt4Var.a;
        String str2 = mt4Var.b;
        List list = mt4Var.c;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            arrayList.add(new fv((String) it.next(), null));
        }
        Integer num = mt4Var.e;
        String str3 = mt4Var.d;
        List listY = str3 != null ? r55.Y(new e99(str3, 544, 544)) : null;
        if (listY == null) {
            listY = ge2.X;
        }
        fc5 fc5VarB0 = n72.b0(new oc9(str, str2, arrayList, null, num, listY, false, false, null, null, false, null, null, 131016));
        du4 du4Var = mt4Var.f;
        return du4Var == null ? fc5VarB0 : n72.f0(fc5VarB0, "live_by", yo4.a.c(du4.Companion.serializer(), du4Var));
    }

    public static final void d(zf2 zf2Var, aj0 aj0Var, ny3 ny3Var, h13 h13Var, z46 z46Var, wp7 wp7Var, lf1 lf1Var, int i2) {
        aj0Var.getClass();
        ny3Var.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1726249212);
        int i3 = i2 | (b33Var.i(zf2Var) ? 4 : 2) | (b33Var.i(aj0Var) ? 32 : 16) | (b33Var.g(ny3Var) ? 256 : 128) | (b33Var.i(h13Var) ? 2048 : 1024) | (b33Var.g(z46Var) ? 16384 : 8192) | (b33Var.i(wp7Var) ? 131072 : 65536);
        if (b33Var.S(i3 & 1, (74899 & i3) != 74898)) {
            a52.d(zf2Var, aj0Var, ny3Var, h13Var, z46Var, wp7Var, b33Var, (i3 & 14) | 8 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | 262144 | (i3 & 458752));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qe3(zf2Var, aj0Var, ny3Var, h13Var, z46Var, wp7Var, i2, (byte) 1);
        }
    }

    public static final di8 d0(h34 h34Var) {
        String strX;
        if ((ym8.x(ym8.f(h34Var, "__typename")) == null || !(!r0.equals("Track"))) && (strX = ym8.x(ym8.f(h34Var, "name"))) != null) {
            String str = !rp8.e0(strX) ? strX : null;
            if (str != null) {
                Long lU = ym8.u(ym8.f(h34Var, "trackDuration", "totalMilliseconds"));
                if (lU == null) {
                    lU = ym8.u(ym8.f(h34Var, "duration", "totalMilliseconds"));
                }
                Long l = lU;
                h34 h34VarF = ym8.f(h34Var, "albumOfTrack");
                List<h34> listR = ym8.r(ym8.f(ym8.f(h34Var, "artists"), "items"));
                ArrayList arrayList = new ArrayList();
                for (h34 h34Var2 : listR) {
                    String strX2 = ym8.x(ym8.f(h34Var2, "profile", "name"));
                    if (strX2 == null) {
                        strX2 = ym8.x(ym8.f(h34Var2, "name"));
                    }
                    if (strX2 != null) {
                        arrayList.add(strX2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (!rp8.e0((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                String strX3 = ym8.x(ym8.f(h34VarF, "name"));
                String strX4 = ym8.x(ym8.f(h34Var, "uri"));
                if (strX4 == null) {
                    strX4 = ym8.x(ym8.f(h34Var, "_uri"));
                }
                return new di8(str, arrayList2, strX3, l, strX4, ym8.x(ym8.f(h34VarF, "uri")), M(ym8.f(h34VarF, "coverArt", "sources"), 300));
            }
        }
        return null;
    }

    public static final void e(bq bqVar, lf1 lf1Var, int i2) {
        bqVar.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1795262055);
        byte b2 = 4;
        int i3 = (b33Var.i(bqVar) ? 4 : 2) | i2;
        boolean z = true;
        byte b3 = 5;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = new sc3((byte) 19);
                b33Var.k0(objP);
            }
            mj7.R(dj9.a, (h13) objP, b33Var);
            yn3 yn3Var = (yn3) bo3.a.getValue();
            if (tt3.o0(yn3Var, un3.a)) {
                b33Var.b0(1719545273);
                b33Var.q(false);
            } else if (tt3.o0(yn3Var, wn3.a)) {
                b33Var.b0(-1330002742);
                v62.o(un9.i(R.string.backup_reading, b33Var), null, null, null, null, b33Var, 432, 24);
                b33Var.q(false);
            } else if (yn3Var instanceof vn3) {
                b33Var.b0(-1329998806);
                vn3 vn3Var = (vn3) yn3Var;
                hq1 hq1Var = vn3Var.a;
                gq1 gq1Var = vn3Var.b;
                Object objP2 = b33Var.P();
                if (objP2 == obj) {
                    objP2 = new dh2((byte) 27);
                    b33Var.k0(objP2);
                }
                f13 f13Var = (f13) objP2;
                boolean zI = b33Var.i(context);
                if ((i3 & 14) != 4 && !b33Var.i(bqVar)) {
                    z = false;
                }
                boolean z2 = zI | z;
                Object objP3 = b33Var.P();
                if (z2 || objP3 == obj) {
                    objP3 = new y80(context, bqVar, b2);
                    b33Var.k0(objP3);
                }
                b(hq1Var, gq1Var, f13Var, (h13) objP3, b33Var, 392);
                b33Var = b33Var;
                b33Var.q(false);
            } else if (yn3Var instanceof tn3) {
                b33Var.b0(-1329993212);
                tn3 tn3Var = (tn3) yn3Var;
                v62.o(un9.i(R.string.backup_converting, b33Var), null, Float.valueOf(tn3Var.a), null, tn3Var.b, b33Var, 48, 8);
                b33Var.q(false);
            } else if (yn3Var instanceof sn3) {
                b33Var.b0(-1329988234);
                String strJ = un9.j(R.string.backup_import_found_rows, new Object[]{Integer.valueOf(((sn3) yn3Var).b.size())}, b33Var);
                boolean zI2 = b33Var.i(context);
                int i4 = i3 & 14;
                if (i4 != 4 && !b33Var.i(bqVar)) {
                    z = false;
                }
                boolean z3 = zI2 | z;
                Object objP4 = b33Var.P();
                if (z3 || objP4 == obj) {
                    objP4 = new y80(context, bqVar, b3);
                    b33Var.k0(objP4);
                }
                h13 h13Var = (h13) objP4;
                Object objP5 = b33Var.P();
                if (objP5 == obj) {
                    objP5 = new dh2((byte) 28);
                    b33Var.k0(objP5);
                }
                v62.c(bqVar, null, true, strJ, null, h13Var, (f13) objP5, b33Var, 1573256 | i4, 18);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                if (!(yn3Var instanceof xn3)) {
                    throw yf9.c(b33Var, -1330005305, false);
                }
                b33Var.b0(-1329975923);
                String strI = un9.i(R.string.backup_finding, b33Var);
                xn3 xn3Var = (xn3) yn3Var;
                String str = xn3Var.b;
                if (rp8.e0(str)) {
                    str = null;
                }
                String str2 = str;
                Float fValueOf = Float.valueOf(xn3Var.a);
                Object objP6 = b33Var.P();
                if (objP6 == obj) {
                    objP6 = new dh2((byte) 29);
                    b33Var.k0(objP6);
                }
                v62.o(strI, str2, fValueOf, (f13) objP6, null, b33Var, 3072, 16);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y6(bqVar, i2, b3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Integer e0(String str) {
        byte b2;
        Long lValueOf;
        byte b3;
        str.getClass();
        if (str.isEmpty()) {
            lValueOf = null;
        } else {
            int i2 = str.charAt(0) == '-' ? 1 : 0;
            if (i2 != str.length()) {
                int i3 = i2 + 1;
                char cCharAt = str.charAt(i2);
                if (cCharAt < 128) {
                    b2 = ty4.a[cCharAt];
                } else {
                    byte[] bArr = ty4.a;
                    b2 = -1;
                }
                if (b2 >= 0 && b2 < 10) {
                    long j = -b2;
                    while (true) {
                        if (i3 < str.length()) {
                            int i4 = i3 + 1;
                            char cCharAt2 = str.charAt(i3);
                            if (cCharAt2 < 128) {
                                b3 = ty4.a[cCharAt2];
                            } else {
                                byte[] bArr2 = ty4.a;
                                b3 = -1;
                            }
                            if (b3 < 0 || b3 >= 10 || j < -922337203685477580L) {
                                break;
                            }
                            long j2 = j * 10;
                            long j3 = b3;
                            if (j2 < Long.MIN_VALUE + j3) {
                                break;
                            }
                            j = j2 - j3;
                            i3 = i4;
                        } else if (i2 != 0) {
                            lValueOf = Long.valueOf(j);
                        } else {
                            if (j == Long.MIN_VALUE) {
                                break;
                            }
                            lValueOf = Long.valueOf(-j);
                        }
                    }
                    lValueOf = null;
                }
            }
        }
        if (lValueOf == null || lValueOf.longValue() != lValueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(lValueOf.intValue());
    }

    public static final void f(boolean z, f13 f13Var, ll5 ll5Var, boolean z2, u57 u57Var, lf1 lf1Var, int i2) {
        f13 f13Var2;
        boolean z3;
        u57 u57Var2;
        boolean z4;
        ll5 ll5Var2;
        boolean z5;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(408580840);
        int i3 = (b33Var.h(z) ? 4 : 2) | i2 | (b33Var.i(f13Var) ? 32 : 16) | 3456 | (b33Var.g(u57Var) ? 16384 : 8192) | 196608;
        if (b33Var.S(i3 & 1, (74899 & i3) != 74898)) {
            b33Var.X();
            if ((i2 & 1) == 0 || b33Var.B()) {
                ll5Var = il5.b;
                z5 = true;
            } else {
                b33Var.V();
                z5 = z2;
            }
            ll5 ll5Var3 = ll5Var;
            b33Var.r();
            f13Var2 = f13Var;
            g(z, f13Var2, ll5Var3, z5, (z5 && z) ? u57Var.a : (!z5 || z) ? (z5 || !z) ? u57Var.d : u57Var.c : u57Var.b, z ? 6.0f : 0.0f, b33Var, (i3 & 8190) | 1572864);
            z3 = z;
            u57Var2 = u57Var;
            ll5Var2 = ll5Var3;
            z4 = z5;
        } else {
            f13Var2 = f13Var;
            z3 = z;
            b33Var.V();
            u57Var2 = u57Var;
            z4 = z2;
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new uq(z3, f13Var2, ll5Var2, z4, u57Var2, i2);
        }
    }

    public static RectF f0(or6 or6Var, boolean z) {
        or6Var.getClass();
        short s = or6Var.X;
        return new RectF(z ? s * 0.4f : 56.0f, 56.0f, s - 56.0f, (r4 - (or6Var.Y == 1920 ? (short) 260 : (short) 190)) - 14.0f);
    }

    public static final void g(final boolean z, final f13 f13Var, final ll5 ll5Var, final boolean z2, final long j, final float f2, lf1 lf1Var, final int i2) {
        int i3;
        float f3;
        int i4;
        pj8 pj8VarT;
        byte b2;
        int i5;
        vm vmVar;
        ll5 ll5VarQ0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1062082816);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.h(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.f(j) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            f3 = f2;
            i3 |= b33Var.d(f3) ? 131072 : 65536;
        } else {
            f3 = f2;
        }
        if ((1572864 & i2) == 0) {
            i3 |= b33Var.g(null) ? 1048576 : 524288;
        }
        if (b33Var.S(i3 & 1, (599187 & i3) != 599186)) {
            vm vmVarA = wm.a(f3, d6.g0(1, b33Var), null, b33Var, (i3 >> 15) & 14, 12);
            if (z2) {
                b33Var.b0(515408562);
                int i6 = (i3 >> 12) & 14;
                i4 = 0;
                pj8VarT = w58.a(j, d6.g0(3, b33Var), null, b33Var, i6, 12);
                b33Var.q(false);
            } else {
                i4 = 0;
                b33Var.b0(515589447);
                pj8VarT = n62.T(new p81(j), b33Var);
                b33Var.q(false);
            }
            if (f13Var != null) {
                we3 we3Var = zs3.a;
                vmVar = vmVarA;
                i5 = i4;
                b2 = 4;
                ll5VarQ0 = k75.q0(ok5.b, z, null, li7.a(false, 20.0f, 0L, hk7.a, 244), z2, new zi7(3), f13Var);
            } else {
                b2 = 4;
                i5 = i4;
                vmVar = vmVarA;
                ll5VarQ0 = il5.b;
            }
            ll5 ll5VarK = l68.k(rr5.f0(l68.s(ll5Var.c(ll5VarQ0)), 2.0f), 20.0f);
            boolean zG = b33Var.g(pj8VarT) | b33Var.g(vmVar);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                objP = new bp1(pj8VarT, vmVar, b2);
                b33Var.k0(objP);
            }
            l80.a(ll5VarK, (h13) objP, b33Var, i5);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: v57
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    i52.g(z, f13Var, ll5Var, z2, j, f2, (lf1) obj, o42.t0(i2 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final String g0(h34 h34Var) {
        Object next;
        Iterator it = F(h34Var).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i2 = ((pl3) next).b;
                do {
                    Object next2 = it.next();
                    int i3 = ((pl3) next2).b;
                    if (i2 < i3) {
                        next = next2;
                        i2 = i3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        pl3 pl3Var = (pl3) next;
        if (pl3Var != null) {
            return pl3Var.a;
        }
        return null;
    }

    public static List h(bt btVar, int i2, or6 or6Var) {
        float f2;
        float f3;
        float f4;
        int i3;
        float f5;
        List<vu0> listB1;
        float f6;
        float f7;
        btVar.getClass();
        or6Var.getClass();
        short s = or6Var.X;
        short s2 = or6Var.Y;
        if (i2 <= 0) {
            return ge2.X;
        }
        int iOrdinal = btVar.ordinal();
        float f8 = 440.0f;
        float f9 = 30.0f;
        if (iOrdinal == 4) {
            f2 = 0.0f;
            RectF rectFF0 = f0(or6Var, false);
            float f10 = ((float) s) / ((float) s2) > 1.2f ? 1.0f : 0.95f;
            if (1 <= i2) {
                int i4 = 1;
                i3 = 1;
                float f11 = 0.0f;
                while (true) {
                    f3 = f8;
                    f4 = f9;
                    float fMin = Math.min(Math.min((rectFF0.width() - ((i4 - 1) * f4)) / (i4 * f3), (rectFF0.height() - ((r6 - 1) * f4)) / (((int) Math.ceil(i2 / r12)) * 660.0f)), f10);
                    if (fMin > f11) {
                        i3 = i4;
                        f11 = fMin;
                    }
                    if (i4 == i2) {
                        break;
                    }
                    i4++;
                    f8 = f3;
                    f9 = f4;
                }
                f5 = f11;
            } else {
                f3 = 440.0f;
                f4 = 30.0f;
                i3 = 1;
                f5 = 0.0f;
            }
            int iCeil = (int) Math.ceil(i2 / i3);
            float f12 = f5 * f3;
            float f13 = f5 * 660.0f;
            float f14 = iCeil * f13;
            int i5 = iCeil - 1;
            float fHeight = ((rectFF0.height() - ((i5 * f4) + f14)) / 2.0f) + rectFF0.top;
            ArrayList arrayList = new ArrayList(i2);
            while (i < i2) {
                int i6 = i / i3;
                int i7 = i6 == i5 ? i2 - (i6 * i3) : i3;
                float f15 = i7 - 1;
                float f16 = i - (i6 * i3);
                float fWidth = (f12 / 2.0f) + ((f12 + f4) * f16) + ((rectFF0.width() - ((f15 * f4) + (i7 * f12))) / 2.0f) + rectFF0.left;
                float f17 = f15 / 2.0f;
                arrayList.add(new vu0(fWidth, (f13 / 2.0f) + ((f13 + f4) * i6) + fHeight, f5, i % 2 == 0 ? -1.5f : 1.5f, i7 <= 1 ? 0.0f : ((f16 - f17) * (-14.0f)) / f17, 224));
                i++;
            }
            listB1 = arrayList;
        } else if (iOrdinal != 5) {
            Float fValueOf = Float.valueOf(0.9f);
            Float fValueOf2 = Float.valueOf(0.8f);
            Float fValueOf3 = Float.valueOf(0.5f);
            int iOrdinal2 = btVar.ordinal();
            if (iOrdinal2 != 0) {
                float f18 = 3.0f;
                if (iOrdinal2 != 1) {
                    int i8 = 2;
                    if (iOrdinal2 == 2) {
                        f2 = 0.0f;
                        f7 = 1.2f;
                        int i9 = i2 - 1;
                        float fFloatValue = ((Number) r55.Z(Float.valueOf(0.95f), fValueOf, Float.valueOf(0.78f), Float.valueOf(0.6f), fValueOf3).get(i9)).floatValue();
                        float f19 = 1000.0f / i2;
                        ArrayList arrayList2 = new ArrayList(i2);
                        int i10 = 0;
                        while (i10 < i2) {
                            boolean z = i2 >= i8 && (i10 == 0 || i10 == i9);
                            boolean z2 = i10 == 0;
                            float f20 = f18;
                            arrayList2.add(l(((i10 + 0.5f) * f19) + 40.0f, ((fFloatValue * 660.0f) / 2.0f) + 150.0f + (z ? 22.0f : 0.0f), fFloatValue, !z ? 0.0f : z2 ? -3.0f : f20, !z ? 0.0f : z2 ? 15.0f : -15.0f));
                            i10++;
                            i8 = 2;
                            f18 = f20;
                        }
                        listB1 = arrayList2;
                    } else if (iOrdinal2 != 3) {
                        listB1 = K(i2);
                        f2 = 0.0f;
                        f7 = 1.2f;
                    } else {
                        List listZ = r55.Z(fValueOf2, Float.valueOf(0.66f), Float.valueOf(0.58f), fValueOf3, Float.valueOf(0.47f));
                        int i11 = i2 - 1;
                        float fFloatValue2 = ((Number) listZ.get(i11)).floatValue();
                        float f21 = i2 <= 2 ? 780.0f : 835.0f;
                        float f22 = 739.2f * fFloatValue2;
                        ArrayList arrayList3 = new ArrayList(i2);
                        for (int i12 = 0; i12 < i2; i12++) {
                            arrayList3.add(l(f21, ((i12 - (i11 / 2.0f)) * f22) + 960.0f, fFloatValue2, 3.0f, -18.0f));
                        }
                        f2 = 0.0f;
                        f7 = 1.2f;
                        listB1 = arrayList3;
                    }
                } else {
                    f2 = 0.0f;
                    f7 = 1.2f;
                    List listZ2 = r55.Z(fValueOf, Float.valueOf(0.85f), fValueOf2, Float.valueOf(0.74f), Float.valueOf(0.68f));
                    int i13 = i2 - 1;
                    float fFloatValue3 = ((Number) listZ2.get(i13)).floatValue();
                    ArrayList arrayList4 = new ArrayList(i2);
                    for (int i14 = 0; i14 < i2; i14++) {
                        float f23 = (i14 - (i13 / 2.0f)) * 15.0f;
                        double radians = Math.toRadians(f23);
                        arrayList4.add(l((((float) Math.sin(radians)) * 580.0f) + 540.0f, 1060.0f - (((float) Math.cos(radians)) * 580.0f), fFloatValue3, f23, (-f23) / 3.0f));
                    }
                    listB1 = arrayList4;
                }
            } else {
                f2 = 0.0f;
                f7 = 1.2f;
                listB1 = K(i2);
            }
            if (or6Var != or6.i0) {
                RectF rectFF02 = f0(or6Var, ((float) s) / ((float) s2) > f7);
                float fMin2 = Math.min(rectFF02.width() / 1080.0f, rectFF02.height() / 1660.0f);
                ArrayList arrayList5 = new ArrayList(j81.r0(listB1, 10));
                for (vu0 vu0Var : listB1) {
                    arrayList5.add(vu0.a(vu0Var, (rectFF02.width() * (vu0Var.a / 1080.0f)) + rectFF02.left, (rectFF02.height() * (vu0Var.b / 1660.0f)) + rectFF02.top, vu0Var.c * fMin2, 0.0f, 0.0f, 0.0f, 0.0f, 248));
                }
                listB1 = arrayList5;
            }
        } else {
            f2 = 0.0f;
            RectF rectFF03 = f0(or6Var, false);
            i = ((float) s) / ((float) s2) > 1.2f ? 1 : 0;
            if (i2 == 1) {
                listB1 = r55.Y(new vu0(rectFF03.centerX(), rectFF03.centerY(), Math.min(1.2f, Math.min((rectFF03.height() * 0.95f) / 660.0f, (rectFF03.width() * 0.95f) / 440.0f)), 0.0f, 0.0f, 248));
            } else {
                int i15 = i2 - 1;
                if (i == 0) {
                    float fMin3 = Math.min(Math.min(1.2f, (s2 * 0.56f) / 660.0f), rectFF03.width() / 440.0f);
                    float f24 = fMin3 * 660.0f;
                    listB1 = i81.b1(r55.Y(new vu0(rectFF03.centerX(), (f24 / 2.0f) + rectFF03.top, fMin3, 0.0f, 0.0f, 248)), E(i15, new RectF(rectFF03.left, rectFF03.top + f24 + 30.0f, rectFF03.right, rectFF03.bottom), fMin3 * 0.62f));
                } else {
                    float fMin4 = Math.min(1.2f, rectFF03.height() / 660.0f);
                    float f25 = 440.0f * fMin4;
                    listB1 = i81.b1(r55.Y(new vu0((f25 / 2.0f) + rectFF03.left, rectFF03.centerY(), fMin4, 0.0f, 0.0f, 248)), E(i15, new RectF(rectFF03.left + f25 + 30.0f, rectFF03.top, rectFF03.right, rectFF03.bottom), fMin4 * 0.7f));
                }
            }
        }
        ArrayList arrayList6 = new ArrayList(j81.r0(listB1, 10));
        for (vu0 vu0VarA : listB1) {
            vu0VarA.getClass();
            RectF rectFK = k(vu0VarA);
            float f26 = s2 - (s2 == 1920 ? 260 : 190);
            float f27 = rectFK.left;
            if (f27 < -4.0f) {
                f6 = (-4.0f) - f27;
            } else {
                float f28 = rectFK.right;
                float f29 = s + 4.0f;
                f6 = f28 > f29 ? f29 - f28 : f2;
            }
            float f30 = rectFK.bottom;
            float f31 = f30 > f26 ? f26 - f30 : f2;
            float f32 = rectFK.top;
            if (f32 + f31 < -4.0f) {
                f31 = (-4.0f) - f32;
            }
            if (f6 != f2 || f31 != f2) {
                vu0VarA = vu0.a(vu0VarA, vu0VarA.a + f6, vu0VarA.b + f31, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 252);
            }
            arrayList6.add(vu0VarA);
        }
        return arrayList6;
    }

    public static String h0(String str) {
        e75 e75VarA;
        if (str == null || (e75VarA = gd7.a(g38.l, str)) == null) {
            return null;
        }
        return (String) ((c75) e75VarA.a()).get(1);
    }

    public static List i(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new au3(0, iArr.length, iArr);
    }

    public static String j(Context context) {
        context.getClass();
        return wl1.n(context.getPackageName(), ".look.files");
    }

    public static RectF k(vu0 vu0Var) {
        vu0Var.getClass();
        float f2 = vu0Var.c;
        float f3 = 440.0f * f2;
        float f4 = f2 * 660.0f;
        double radians = Math.toRadians(vu0Var.d);
        float fAbs = (float) Math.abs(Math.cos(radians));
        float fAbs2 = (float) Math.abs(Math.sin(radians));
        float f5 = (f4 * fAbs2) + (f3 * fAbs);
        float f6 = (f4 * fAbs) + (f3 * fAbs2);
        float f7 = vu0Var.a;
        float f8 = f5 / 2.0f;
        float f9 = vu0Var.b;
        float f10 = f6 / 2.0f;
        return new RectF(f7 - f8, f9 - f10, f7 + f8, f9 + f10);
    }

    public static vu0 l(float f2, float f3, float f4, float f5, float f6) {
        return new vu0(f2, f3, f4, f5, f6, 224);
    }

    public static boolean m(i86 i86Var, vq2 vq2Var, int i2, nk nkVar) {
        long jC = i86Var.C();
        long j = jC >>> 16;
        if (j != i2) {
            return false;
        }
        boolean z = (j & 1) == 1;
        int i3 = (int) ((jC >> 12) & 15);
        int i4 = (int) ((jC >> 8) & 15);
        int i5 = (int) ((jC >> 4) & 15);
        int i6 = (int) ((jC >> 1) & 7);
        boolean z2 = (jC & 1) == 1;
        if (i5 <= 7) {
            if (i5 != vq2Var.g - 1) {
                return false;
            }
        } else if (i5 > 10 || vq2Var.g != 2) {
            return false;
        }
        if (!(i6 == 0 || i6 == vq2Var.i) || z2) {
            return false;
        }
        try {
            long jI = i86Var.I();
            if (!z) {
                jI *= vq2Var.b;
            }
            long j2 = vq2Var.j;
            if (j2 != 0 && jI > j2) {
                return false;
            }
            nkVar.a = jI;
            int iR = R(i3, i86Var);
            long j3 = vq2Var.j;
            boolean z3 = j3 == 0 || jI + ((long) iR) >= j3;
            if (iR == -1) {
                return false;
            }
            if ((!z3 && iR < vq2Var.a) || iR > vq2Var.b) {
                return false;
            }
            int i7 = vq2Var.e;
            if (i4 != 0) {
                if (i4 <= 11) {
                    if (i4 != vq2Var.f) {
                        return false;
                    }
                } else if (i4 != 12) {
                    if (i4 > 14) {
                        return false;
                    }
                    int iH = i86Var.H();
                    if (i4 == 14) {
                        iH *= 10;
                    }
                    if (iH != i7) {
                        return false;
                    }
                } else if (i86Var.A() * 1000 != i7) {
                    return false;
                }
            }
            int iA = i86Var.A();
            int i8 = i86Var.b;
            byte[] bArr = i86Var.a;
            int i9 = i8 - 1;
            int i10 = 0;
            for (int i11 = i86Var.b; i11 < i9; i11++) {
                i10 = ao9.k[i10 ^ (bArr[i11] & 255)];
            }
            String str = ao9.a;
            if (iA != i10) {
                return false;
            }
            if (i86Var.a() != 0) {
                int iJ = i86Var.j();
                if ((iJ & 128) != 0) {
                    return false;
                }
                int i12 = (iJ & 126) >> 1;
                if ((i12 >= 2 && i12 <= 7) || (i12 >= 13 && i12 <= 31)) {
                    r55.V("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i12);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static int n(long j) {
        int i2 = (int) j;
        w02.B(((long) i2) == j, "Out of range: %s", j);
        return i2;
    }

    public static int o(int i2, int i3) {
        w02.x(i3, 1073741823, "min (%s) must be less than or equal to max (%s)", i3 <= 1073741823);
        return Math.min(Math.max(i2, i3), 1073741823);
    }

    public static long p(long j, d84 d84Var) {
        d84 d84Var2 = d84.X;
        return ri1.a(d84Var == d84Var2 ? qi1.j(j) : qi1.i(j), d84Var == d84Var2 ? qi1.h(j) : qi1.g(j), d84Var == d84Var2 ? qi1.i(j) : qi1.j(j), d84Var == d84Var2 ? qi1.g(j) : qi1.h(j));
    }

    public static long q(int i2, long j) {
        return ri1.a(0, qi1.h(j), (i2 & 4) != 0 ? qi1.i(j) : 0, qi1.g(j));
    }

    public static final bw2 r(Context context) {
        return new bw2(new ii(context, (byte) 0), new ji(Build.VERSION.SDK_INT >= 31 ? bx2.a.a(context) : 0));
    }

    public static float s(float f2) {
        return ((float) Math.log10(f2 + 1.0E-9f)) * 10.0f;
    }

    public static final void t(n92 n92Var, int i2, long j, float f2, float f3) {
        if (i2 == 1) {
            float f4 = f2 / 2.0f;
            float fIntBitsToFloat = (Float.intBitsToFloat((int) (n92Var.b() >> 32)) - f4) - f3;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / 2.0f;
            n92.X0(n92Var, j, f4, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(fIntBitsToFloat2)), 0.0f, null, 0, 120);
            return;
        }
        float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (n92Var.b() >> 32)) - f2) - f3;
        float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) - f2) / 2.0f;
        n92.I0(n92Var, j, (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L), (Float.floatToRawIntBits(f2) << 32) | (4294967295L & Float.floatToRawIntBits(f2)), 0.0f, null, 0, 120);
    }

    public static int u(byte[] bArr) {
        w02.x(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
        return v(bArr[0], bArr[1], bArr[2], bArr[3]);
    }

    public static int v(byte b2, byte b3, byte b4, byte b5) {
        return (b2 << 24) | ((b3 & 255) << 16) | ((b4 & 255) << 8) | (b5 & 255);
    }

    public static final hl3 w() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(3.0f, 17.46f);
        w86Var.n(3.04f);
        w86Var.e(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        w86Var.g(3.04f);
        w86Var.e(0.13f, 0.0f, 0.26f, -0.05f, 0.35f, -0.15f);
        w86Var.h(17.81f, 9.94f);
        w86Var.i(-3.75f, -3.75f);
        w86Var.h(3.15f, 17.1f);
        w86Var.e(-0.1f, 0.1f, -0.15f, 0.22f, -0.15f, 0.36f);
        w86Var.c();
        w86Var.j(20.71f, 7.04f);
        w86Var.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86Var.i(-2.34f, -2.34f);
        w86Var.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86Var.i(-1.83f, 1.83f);
        w86Var.i(3.75f, 3.75f);
        w86Var.i(1.83f, -1.83f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 x() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.ExpandLess", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(11.29f, 8.71f, 6.7f, 13.3f);
        w86VarG.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarG.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarG.h(12.0f, 10.83f);
        w86VarG.i(3.88f, 3.88f);
        w86VarG.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarG.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86VarG.h(12.7f, 8.71f);
        w86VarG.e(-0.38f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static final long y(KeyEvent keyEvent) {
        return keyEvent.getKeyCode() << 32;
    }

    public static final hl3 z() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Notifications", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 22.0f);
        w86VarD.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.g(-4.0f);
        w86VarD.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        w86VarD.c();
        w86VarD.j(18.0f, 16.0f);
        w86VarD.n(-5.0f);
        w86VarD.e(0.0f, -3.07f, -1.64f, -5.64f, -4.5f, -6.32f);
        w86VarD.h(13.5f, 4.0f);
        w86VarD.e(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        w86VarD.l(-1.5f, 0.67f, -1.5f, 1.5f);
        w86VarD.n(0.68f);
        w86VarD.d(7.63f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
        w86VarD.n(5.0f);
        w86VarD.i(-1.29f, 1.29f);
        w86VarD.e(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f);
        w86VarD.g(13.17f);
        w86VarD.e(0.89f, 0.0f, 1.34f, -1.08f, 0.71f, -1.71f);
        w86VarD.h(18.0f, 16.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }
}

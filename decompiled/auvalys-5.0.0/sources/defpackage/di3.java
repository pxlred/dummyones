package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class di3 {
    public static final e86 a = n62.N(gi3.Z);
    public static final LinkedHashMap b;

    static {
        dg2 dg2Var = gi3.i0;
        int iG0 = r65.g0(j81.r0(dg2Var, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (u1Var.hasNext()) {
            Object next = u1Var.next();
            linkedHashMap.put(next, new ConcurrentHashMap());
        }
        b = linkedHashMap;
    }

    public static hl3 a(String str, f13 f13Var) {
        Object tg7Var;
        f13Var.getClass();
        gi3 gi3VarB = b();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) q65.h0(gi3VarB, b);
        hl3 hl3Var = (hl3) concurrentHashMap.get(str);
        if (hl3Var != null) {
            return hl3Var;
        }
        try {
            int iOrdinal = gi3VarB.ordinal();
            if (iOrdinal == 0) {
                String strZ = kz7.Z(str);
                if (strZ == null && (strZ = n62.z(str)) == null) {
                    strZ = kz7.a0(str);
                }
                tg7Var = strZ != null ? c(str, strZ, null, false) : null;
                if (tg7Var == null) {
                    tg7Var = n62.x(str);
                }
            } else if (iOrdinal == 1) {
                String strD = f72.D(str);
                if (strD == null && (strD = v62.Q(str)) == null) {
                    strD = kz7.a0(str);
                }
                tg7Var = strD != null ? c(str, strD, null, true) : null;
                if (tg7Var == null) {
                    tg7Var = n62.x(str);
                }
            } else {
                if (iOrdinal != 2) {
                    throw new id1();
                }
                tg7Var = n62.x(str);
                if (tg7Var == null) {
                    String strZ2 = n62.z(str);
                    if (strZ2 == null) {
                        strZ2 = kz7.a0(str);
                    }
                    tg7Var = strZ2 != null ? c(str, strZ2, Float.valueOf(2.2f), false) : null;
                }
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        hl3 hl3Var2 = (hl3) (tg7Var instanceof tg7 ? null : tg7Var);
        if (hl3Var2 == null) {
            hl3Var2 = (hl3) f13Var.a();
        }
        concurrentHashMap.put(str, hl3Var2);
        return hl3Var2;
    }

    public static gi3 b() {
        return (gi3) a.getValue();
    }

    public static hl3 c(String str, String str2, Float f, boolean z) throws NumberFormatException {
        Character chY;
        Character chY2;
        str2.getClass();
        int i = 1;
        int i2 = 0;
        List listR0 = rp8.r0(str2, new char[]{';'});
        List listR02 = rp8.r0((CharSequence) listR0.get(0), new char[]{','});
        float f2 = Float.parseFloat((String) listR02.get(0));
        float f3 = Float.parseFloat((String) listR02.get(1));
        float f4 = Float.parseFloat((String) listR02.get(2));
        gl3 gl3Var = new gl3(str, 24.0f, 24.0f, f2, f3, 0L, 0, false, 224);
        if (f4 != 0.0f) {
            gl3.b(gl3Var, null, f4, null, 383);
        }
        int size = listR0.size();
        int i3 = 1;
        while (i3 < size) {
            String str3 = (String) listR0.get(i3);
            int iB0 = rp8.b0(str3, '|', i2, 6);
            if (iB0 >= 0) {
                String strSubstring = str3.substring(i2, iB0);
                String strSubstring2 = str3.substring(iB0 + 1);
                char cCharAt = strSubstring.charAt(i2);
                int iB02 = rp8.b0(strSubstring, ',', i2, 6);
                float fFloatValue = Float.parseFloat(strSubstring.substring(i, iB02));
                int i4 = (!z && ((chY = rp8.Y(iB02 + 1, strSubstring)) == null || chY.charValue() != 'r')) ? (chY != null && chY.charValue() == 's') ? 2 : 0 : 1;
                int i5 = (!z && ((chY2 = rp8.Y(iB02 + 2, strSubstring)) == null || chY2.charValue() != 'r')) ? (chY2 != null && chY2.charValue() == 'b') ? 2 : 0 : 1;
                nb8 nb8Var = new nb8(-72057594037927936L);
                if (f != null && fFloatValue > 0.0f) {
                    fFloatValue = (f.floatValue() * f2) / 24.0f;
                } else if (z) {
                    fFloatValue *= 1.2f;
                }
                float f5 = fFloatValue;
                ka4 ka4Var = new ka4((byte) 10);
                ArrayList arrayList = (ArrayList) ka4Var.Y;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    ka4Var.Y = arrayList;
                } else {
                    arrayList.clear();
                }
                ka4Var.a0(strSubstring2, arrayList);
                List list = (ArrayList) ka4Var.Y;
                if (list == null) {
                    list = ge2.X;
                }
                gl3.c(gl3Var, list, cCharAt == 'E' ? 1 : 0, (cCharAt == 'B' || cCharAt == 'E' || cCharAt == 'F') ? nb8Var : null, (cCharAt == 'B' || cCharAt == 'S') ? nb8Var : null, f5, i4, i5, 0.0f, 15444);
            }
            i3++;
            i = 1;
            i2 = 0;
        }
        if (f4 != 0.0f) {
            gl3Var.e();
        }
        return gl3Var.d();
    }
}

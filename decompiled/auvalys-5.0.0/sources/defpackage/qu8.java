package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qu8 {
    public static final List a = r55.Z(".local", ".lan", ".home.arpa", ".localdomain", ".internal");

    /* JADX WARN: Removed duplicated region for block: B:57:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(byte[] bArr) {
        os3 os3Var;
        int i;
        Iterable iterableN0;
        Iterator it;
        os3 os3Var2;
        if (bArr.length == 4) {
            int i2 = bArr[0] & 255;
            int i3 = bArr[1] & 255;
            return i2 == 10 || i2 == 127 || (i2 == 169 && i3 == 254) || ((i2 == 172 && 16 <= i3 && i3 < 32) || ((i2 == 192 && i3 == 168) || (i2 == 100 && 64 <= i3 && i3 < 128)));
        }
        if (bArr.length == 16) {
            Iterable iterableN02 = v62.n0(0, 10);
            if (!(iterableN02 instanceof Collection) || !((Collection) iterableN02).isEmpty()) {
                Iterator it2 = iterableN02.iterator();
                do {
                    os3Var = (os3) it2;
                    if (os3Var.Z) {
                    }
                } while (bArr[os3Var.nextInt()] == 0);
                byte b = bArr[0];
                i = b & 255;
                byte b2 = bArr[1];
                iterableN0 = v62.n0(0, 15);
                if ((iterableN0 instanceof Collection) || !((Collection) iterableN0).isEmpty()) {
                    it = iterableN0.iterator();
                    do {
                        os3Var2 = (os3) it;
                        if (!os3Var2.Z) {
                        }
                    } while (bArr[os3Var2.nextInt()] == 0);
                    if ((i == 254 || (b2 & 192) != 128) && (b & 254) != 252) {
                    }
                }
                if (bArr[15] != 1) {
                    if (i == 254) {
                    }
                }
            }
            if ((bArr[10] & 255) == 255 && (bArr[11] & 255) == 255) {
                return a(rt.C0(bArr, 12, 16));
            }
            byte b3 = bArr[0];
            i = b3 & 255;
            byte b22 = bArr[1];
            iterableN0 = v62.n0(0, 15);
            if (iterableN0 instanceof Collection) {
            }
            it = iterableN0.iterator();
            do {
                os3Var2 = (os3) it;
                if (!os3Var2.Z) {
                }
            } while (bArr[os3Var2.nextInt()] == 0);
            if (i == 254) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x021c, code lost:
    
        if (defpackage.zp8.N(r12, "-", false) != false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0222, code lost:
    
        if (defpackage.zp8.F(r12, "-", false) == false) goto L197;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0253 A[EDGE_INSN: B:162:0x0253->B:163:0x0254 BREAK  A[LOOP:8: B:158:0x0241->B:205:?]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a A[EDGE_INSN: B:174:0x009a->B:34:0x009a BREAK  A[LOOP:1: B:21:0x0070->B:32:0x0090], PHI: r17
      0x009a: PHI (r17v3 ??) = (r17v2 ??), (r17v2 ??), (r17v2 ??), (r17v2 ??), (r17v2 ??), (r17v2 ??), (r17v2 ??), (r17v5 ??), (r17v6 ??) binds: [B:45:0x00be, B:50:0x00d0, B:56:0x00dc, B:62:0x00e8, B:69:0x00fc, B:67:0x00f9, B:39:0x00af, B:174:0x009a, B:17:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0162  */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList b(List list) {
        String strG0;
        ?? r17;
        byte[] bArr;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            str.getClass();
            String strN0 = rp8.n0(rp8.m0(rp8.D0(str).toString(), "["), "]");
            boolean zA = false;
            if (strN0.length() != 0 && strN0.length() <= 255) {
                if (rp8.S(strN0, ':')) {
                    int iB0 = rp8.b0(strN0, '%', 0, 6);
                    if (iB0 >= 0) {
                        String strSubstring = strN0.substring(iB0 + 1);
                        if (strSubstring.length() != 0 && strSubstring.length() <= 32) {
                            for (int i = 0; i < strSubstring.length(); i++) {
                                char cCharAt = strSubstring.charAt(i);
                                r17 = 0;
                                if ((!Character.isLetterOrDigit(cCharAt) || cCharAt >= 128) && cCharAt != '.' && cCharAt != '_' && cCharAt != '~' && cCharAt != '-') {
                                    break;
                                }
                            }
                            r17 = 0;
                            strN0 = strN0.substring(0, iB0);
                        } else {
                            r17 = 0;
                        }
                        bArr = r17;
                        if (bArr != null) {
                            zA = a(bArr);
                        }
                    } else {
                        r17 = 0;
                    }
                    int iC0 = rp8.c0(strN0, "::", 0, false, 6);
                    if (iC0 < 0 || rp8.c0(strN0, "::", iC0 + 1, false, 4) < 0) {
                        List listD = d(iC0 >= 0 ? strN0.substring(0, iC0) : strN0);
                        if (listD != null) {
                            List listD2 = iC0 >= 0 ? d(strN0.substring(iC0 + 2)) : ge2.X;
                            if (listD2 != null) {
                                ArrayList arrayListE = e(listD, iC0 < 0);
                                if (arrayListE != null) {
                                    ArrayList arrayListE2 = e(listD2, iC0 >= 0);
                                    if (arrayListE2 == null) {
                                        bArr = r17;
                                        if (bArr != null) {
                                        }
                                    } else {
                                        int size = arrayListE2.size() + arrayListE.size();
                                        if (iC0 < 0 ? size == 8 : size <= 7) {
                                            int[] iArr = new int[8];
                                            int size2 = arrayListE.size();
                                            int i2 = 0;
                                            int i3 = 0;
                                            while (i3 < size2) {
                                                Object obj2 = arrayListE.get(i3);
                                                i3++;
                                                int i4 = i2 + 1;
                                                if (i2 < 0) {
                                                    r55.l0();
                                                    throw r17;
                                                }
                                                iArr[i2] = ((Number) obj2).intValue();
                                                i2 = i4;
                                            }
                                            int size3 = arrayListE2.size();
                                            int i5 = 0;
                                            int i6 = 0;
                                            while (i6 < size3) {
                                                Object obj3 = arrayListE2.get(i6);
                                                i6++;
                                                int i7 = i5 + 1;
                                                if (i5 < 0) {
                                                    r55.l0();
                                                    throw r17;
                                                }
                                                iArr[(8 - arrayListE2.size()) + i5] = ((Number) obj3).intValue();
                                                i5 = i7;
                                            }
                                            bArr = new byte[16];
                                            for (int i8 = 0; i8 < 8; i8++) {
                                                int i9 = i8 * 2;
                                                int i10 = iArr[i8];
                                                bArr[i9] = (byte) (i10 >> 8);
                                                bArr[i9 + 1] = (byte) (i10 & 255);
                                            }
                                        }
                                        if (bArr != null) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    byte[] bArrC = c(strN0);
                    if (bArrC != null) {
                        zA = a(bArrC);
                    } else if (Character.isDigit(strN0.charAt(0))) {
                        for (int i11 = 0; i11 < strN0.length(); i11++) {
                            char cCharAt2 = strN0.charAt(i11);
                            if (!Character.isDigit(cCharAt2) && cCharAt2 != '.' && (('a' > cCharAt2 || cCharAt2 >= 'g') && (('A' > cCharAt2 || cCharAt2 >= 'G') && cCharAt2 != 'x' && cCharAt2 != 'X'))) {
                                String lowerCase = strN0.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                strG0 = rp8.G0(lowerCase, '.');
                                if (strG0.length() != 0) {
                                    List<String> listR0 = rp8.r0(strG0, new char[]{'.'});
                                    if (!listR0.isEmpty()) {
                                        for (String str2 : listR0) {
                                            if (str2.length() == 0 || str2.length() > 63) {
                                                break;
                                            }
                                            int i12 = 0;
                                            while (true) {
                                                if (i12 >= str2.length()) {
                                                    break;
                                                }
                                                char cCharAt3 = str2.charAt(i12);
                                                if (('a' > cCharAt3 || cCharAt3 >= '{') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '-' || cCharAt3 == '_')) {
                                                    break;
                                                }
                                                i12++;
                                            }
                                        }
                                        if (listR0.size() != 1) {
                                        }
                                    } else {
                                        if (listR0.size() != 1) {
                                            zA = true;
                                            break;
                                        }
                                        String strConcat = ".".concat(strG0);
                                        List list2 = a;
                                        if (list2 == null || !list2.isEmpty()) {
                                            Iterator it = list2.iterator();
                                            while (it.hasNext()) {
                                                if (zp8.F(strConcat, (String) it.next(), false)) {
                                                    zA = true;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        String lowerCase2 = strN0.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        strG0 = rp8.G0(lowerCase2, '.');
                        if (strG0.length() != 0) {
                        }
                    }
                }
            }
            if (zA) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static byte[] c(String str) {
        int i;
        str.getClass();
        List<String> listR0 = rp8.r0(str, new char[]{'.'});
        if (listR0.size() != 4) {
            return null;
        }
        byte[] bArr = new byte[4];
        int i2 = 0;
        for (String str2 : listR0) {
            int i3 = i2 + 1;
            if (str2.length() == 0 || str2.length() > 3) {
                return null;
            }
            for (int i4 = 0; i4 < str2.length(); i4++) {
                char cCharAt = str2.charAt(i4);
                if ('0' > cCharAt || cCharAt >= ':') {
                    return null;
                }
            }
            if ((str2.length() > 1 && str2.charAt(0) == '0') || (i = Integer.parseInt(str2)) > 255) {
                return null;
            }
            bArr[i2] = (byte) i;
            i2 = i3;
        }
        return bArr;
    }

    public static List d(String str) {
        if (str.length() == 0) {
            return ge2.X;
        }
        List listR0 = rp8.r0(str, new char[]{':'});
        if (listR0.isEmpty()) {
            return listR0;
        }
        Iterator it = listR0.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).length() == 0) {
                return null;
            }
        }
        return listR0;
    }

    public static ArrayList e(List list, boolean z) {
        byte[] bArrC;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            String str = (String) it.next();
            if (rp8.S(str, '.')) {
                if (!z || i != list.size() - 1 || (bArrC = c(str)) == null) {
                    return null;
                }
                arrayList.add(Integer.valueOf(((bArrC[0] & 255) << 8) | (bArrC[1] & 255)));
                arrayList.add(Integer.valueOf((bArrC[3] & 255) | ((bArrC[2] & 255) << 8)));
            } else {
                if (str.length() > 4) {
                    return null;
                }
                for (int i3 = 0; i3 < str.length(); i3++) {
                    char cCharAt = str.charAt(i3);
                    if (('0' > cCharAt || cCharAt >= ':') && (('a' > cCharAt || cCharAt >= 'g') && ('A' > cCharAt || cCharAt >= 'G'))) {
                        return null;
                    }
                }
                y76.q(16);
                arrayList.add(Integer.valueOf(Integer.parseInt(str, 16)));
            }
            i = i2;
        }
        return arrayList;
    }
}

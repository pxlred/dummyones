package defpackage;

import java.lang.Character;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w54 implements o45 {
    public static final Map b = q65.i0(new g76('(', ')'), new g76((char) 65288, (char) 65289), new g76((char) 12300, (char) 12301), new g76((char) 12302, (char) 12303), new g76('<', '>'), new g76((char) 12298, (char) 12299), new g76((char) 12296, (char) 12297), new g76((char) 65308, (char) 65310));
    public static final List c = r55.Z("by", "lyric", "lyrics", "lyricist", "composer", "composed", "composition", "producer", "produced", "production", "arranger", "arranged", "arrangement", "writer", "written", "mixed", "mixing", "mastered", "mastering", "recorded", "recording", "vocal", "vocals", "guitar", "bass", "drums", "piano", "keyboard", "programming", "engineer", "publisher", "published", "label", "studio", "op", "sp", "isrc", "copyright", "strings", "chorus");
    public final ya4 a;

    public w54(ya4 ya4Var) {
        this.a = ya4Var;
        ww6 ww6Var = fe8.i0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049 A[PHI: r3
      0x0049: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v4 java.lang.String) binds: [B:6:0x002e, B:11:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r5v0, types: [u54] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList c(String str) {
        List<h34> listA = zr8.a(zr8.f(zr8.g(str), "candidates"));
        ArrayList arrayList = new ArrayList();
        for (h34 h34Var : listA) {
            String strI = zr8.i(zr8.f(h34Var, "id"));
            if (strI != null) {
                String strI2 = zr8.i(zr8.f(h34Var, "accesskey"));
                if (strI2 != null) {
                    Double dC = zr8.c(zr8.f(h34Var, "duration"));
                    u54Var = new u54(strI, strI2, dC != null ? Long.valueOf((long) dC.doubleValue()) : null);
                }
            } else {
                Double dC2 = zr8.c(zr8.f(h34Var, "id"));
                strI = dC2 != null ? String.valueOf((long) dC2.doubleValue()) : null;
                if (strI != null) {
                }
            }
            if (u54Var != null) {
                arrayList.add(u54Var);
            }
        }
        return arrayList;
    }

    public static String d(String str, String str2, Long l) {
        String strValueOf;
        g76 g76Var = new g76("ver", "1");
        g76 g76Var2 = new g76("man", "yes");
        g76 g76Var3 = new g76("client", "mobi");
        g76 g76Var4 = new g76("keyword", str2);
        if (l == null || (strValueOf = String.valueOf(l.longValue())) == null) {
            strValueOf = "";
        }
        return zr8.k("https://lyrics.kugou.com/search", g76Var, g76Var2, g76Var3, g76Var4, new g76("duration", strValueOf), new g76("hash", str));
    }

    @Override // defpackage.o45
    public final Object a(yc8 yc8Var, vt8 vt8Var) {
        return e(yc8Var, 8, vt8Var);
    }

    @Override // defpackage.o45
    public final Object b(yc8 yc8Var, ek1 ek1Var) {
        return e(yc8Var, 1, (fk1) ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:282:0x0708, code lost:
    
        r0 = defpackage.i81.Q0(r0, "\n", null, null, new defpackage.ov3(19), 30);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:149:0x0446, B:320:0x0448], limit reached: 365 */
    /* JADX WARN: Path cross not found for [B:177:0x0522, B:176:0x0519], limit reached: 365 */
    /* JADX WARN: Path cross not found for [B:283:0x0720, B:278:0x06ef], limit reached: 365 */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x079e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r0v7, types: [byte] */
    /* JADX WARN: Type inference failed for: r22v1, types: [t54] */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:144:0x0429 -> B:145:0x042c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(yc8 yc8Var, int i, fk1 fk1Var) {
        v54 v54Var;
        jm1 jm1Var;
        String str;
        Object objJ;
        byte b2;
        ArrayList arrayList;
        int i2;
        Iterator it;
        v54 v54Var2;
        String str2;
        String t54Var;
        String strI;
        ArrayList arrayList2;
        int i3;
        String str3;
        jm1 jm1Var2;
        String str4;
        Iterator it2;
        boolean z;
        t54 t54Var2;
        byte b3;
        t54 t54Var3;
        Iterator it3;
        ArrayList arrayList3;
        rg3 rg3Var;
        List listC;
        byte b4;
        int size;
        int i4;
        boolean z2;
        Iterator it4;
        Iterator it5;
        int i5;
        byte b5;
        String str5;
        boolean z3;
        String strQ0;
        boolean[] zArr;
        Iterator it6;
        String str6;
        int i6;
        byte b6;
        Iterator it7;
        int iB0;
        yc8 yc8Var2 = yc8Var;
        if (fk1Var instanceof v54) {
            v54Var = (v54) fk1Var;
            int i7 = v54Var.r0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                v54Var.r0 = i7 - Integer.MIN_VALUE;
            } else {
                v54Var = new v54(this, fk1Var);
            }
        }
        v54 v54Var3 = v54Var;
        Object objJ2 = v54Var3.p0;
        int i8 = v54Var3.r0;
        ya4 ya4Var = this.a;
        ge2 ge2Var = ge2.X;
        String str7 = "";
        be8 be8Var = be8.a;
        String str8 = " - ";
        jm1 jm1Var3 = jm1.X;
        if (i8 == 0) {
            x32.R(objJ2);
            yc8Var2.getClass();
            String str9 = yc8Var2.a;
            p34 p34Var = zr8.a;
            Map map = b;
            map.getClass();
            StringBuilder sb = new StringBuilder();
            int length = str9.length();
            int i9 = 0;
            Character ch = null;
            Character chValueOf = null;
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str9.charAt(i10);
                if (ch == null) {
                    Character ch2 = (Character) map.get(Character.valueOf(cCharAt));
                    if (ch2 != null) {
                        chValueOf = Character.valueOf(cCharAt);
                        i9 = 1;
                        ch = ch2;
                    } else {
                        sb.append(cCharAt);
                    }
                } else {
                    if (chValueOf != null && cCharAt == chValueOf.charValue() && !chValueOf.equals(ch)) {
                        i9++;
                    }
                    if (cCharAt == ch.charValue() && i9 - 1 == 0) {
                        ch = null;
                        chValueOf = null;
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < sb.length(); i11++) {
                char cCharAt2 = sb.charAt(i11);
                if (cCharAt2 != ' ' || (sb2.length() != 0 && rp8.f0(sb2) != ' ')) {
                    sb2.append(cCharAt2);
                }
            }
            String string = rp8.D0(sb2.toString()).toString();
            if (!rp8.e0(string)) {
                str9 = string;
            }
            String strQ02 = i81.Q0(yc8Var2.b, "、", null, null, new ov3((byte) 18), 30);
            StringBuilder sb3 = new StringBuilder(str9);
            if (!rp8.e0(strQ02)) {
                sb3.append(" - ");
                sb3.append(strQ02);
            }
            String strK = zr8.k("https://mobileservice.kugou.com/api/v3/search/song", new g76("version", "9108"), new g76("plat", "0"), new g76("pagesize", "8"), new g76("showtype", "0"), new g76("keyword", sb3.toString()));
            v54Var3.h0 = yc8Var2;
            ?? r0 = i;
            v54Var3.o0 = r0;
            v54Var3.r0 = 1;
            jm1Var = jm1Var3;
            str = null;
            objJ = ya4.J(ya4Var, strK, null, 0L, v54Var3, 126);
            ya4Var = ya4Var;
            b2 = r0;
            if (objJ == jm1Var) {
                return jm1Var;
            }
        } else if (i8 == 1) {
            byte b7 = v54Var3.o0;
            yc8Var2 = v54Var3.h0;
            x32.R(objJ2);
            objJ = objJ2;
            jm1Var = jm1Var3;
            str = null;
            b2 = b7;
        } else if (i8 == 2) {
            byte b8 = v54Var3.o0;
            t54Var2 = v54Var3.l0;
            Iterator it8 = v54Var3.k0;
            str2 = v54Var3.j0;
            ArrayList arrayList4 = v54Var3.i0;
            x32.R(objJ2);
            jm1Var2 = jm1Var3;
            str4 = "";
            arrayList3 = arrayList4;
            v54Var2 = v54Var3;
            i3 = 3;
            it2 = it8;
            str3 = " - ";
            z = false;
            b3 = b8;
            rg3Var = (rg3) objJ2;
            if (rg3Var instanceof qg3) {
            }
            if (listC.isEmpty()) {
            }
        } else {
            if (i8 != 3) {
                if (i8 != 4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byte b9 = v54Var3.o0;
                u54 u54Var = v54Var3.n0;
                Iterator it9 = v54Var3.m0;
                t54 t54Var4 = v54Var3.l0;
                Iterator it10 = v54Var3.k0;
                String str10 = v54Var3.j0;
                ArrayList arrayList5 = v54Var3.i0;
                x32.R(objJ2);
                it3 = it9;
                v54Var2 = v54Var3;
                String str11 = "";
                boolean z4 = false;
                jm1Var2 = jm1Var3;
                t54Var3 = t54Var4;
                str3 = " - ";
                u54 u54Var2 = u54Var;
                ArrayList arrayList6 = arrayList5;
                byte b10 = b9;
                it = it10;
                str2 = str10;
                rg3 rg3Var2 = (rg3) objJ2;
                if (rg3Var2 instanceof qg3) {
                    String strI2 = zr8.i(zr8.f(zr8.g(((qg3) rg3Var2).b), "content"));
                    if (strI2 != null) {
                        byte[] bArrDecode = Base64.getDecoder().decode(rp8.D0(strI2).toString());
                        bArrDecode.getClass();
                        str5 = new String(bArrDecode, cx0.a);
                        if (str5 != null) {
                            z2 = z4 ? 1 : 0;
                            b5 = b10;
                            it4 = it;
                            it5 = it3;
                            i5 = 3;
                        } else {
                            String str12 = t54Var3.b;
                            ArrayList arrayList7 = new ArrayList();
                            String strL = zp8.L(str5, "\r\n", "\n");
                            char[] cArr = new char[1];
                            int i12 = 10;
                            cArr[z4 ? 1 : 0] = '\n';
                            Iterator it11 = rp8.r0(strL, cArr).iterator();
                            byte b11 = b10;
                            while (it11.hasNext()) {
                                String string2 = rp8.D0((String) it11.next()).toString();
                                int i13 = i12;
                                byte b12 = b11;
                                if (zp8.N(string2, "[", z4)) {
                                    int i14 = 0;
                                    boolean z5 = false;
                                    while (true) {
                                        if (i14 >= string2.length()) {
                                            it7 = it;
                                            break;
                                        }
                                        it7 = it;
                                        if (string2.charAt(i14) != '[' || (iB0 = rp8.b0(string2, ']', i14, 4)) < 0) {
                                            break;
                                        }
                                        List list = zz4.a;
                                        if (zz4.e(string2.substring(i14 + 1, iB0)) == null) {
                                            break;
                                        }
                                        i14 = iB0 + 1;
                                        it = it7;
                                        z5 = true;
                                    }
                                    if (z5) {
                                        arrayList7.add(new g76(string2.substring(0, i14), rp8.D0(string2.substring(i14)).toString()));
                                    }
                                    i12 = i13;
                                    b6 = b12;
                                    it = it7;
                                } else {
                                    i12 = i13;
                                    b6 = b12;
                                }
                                z4 = false;
                                b11 = b6;
                            }
                            b5 = b11;
                            it4 = it;
                            int i15 = i12;
                            if (!arrayList7.isEmpty()) {
                                if (arrayList7.size() <= 3 && !arrayList7.isEmpty()) {
                                    int size2 = arrayList7.size();
                                    int i16 = 0;
                                    while (i16 < size2) {
                                        Object obj = arrayList7.get(i16);
                                        i16++;
                                        if (rp8.R((CharSequence) ((g76) obj).Y, "纯音乐", false)) {
                                            break;
                                        }
                                    }
                                }
                                int size3 = arrayList7.size();
                                boolean[] zArr2 = new boolean[size3];
                                for (int i17 = 0; i17 < size3; i17++) {
                                    zArr2[i17] = true;
                                }
                                Iterator it12 = arrayList7.iterator();
                                int i18 = 0;
                                while (it12.hasNext()) {
                                    int i19 = i18 + 1;
                                    String str13 = (String) ((g76) it12.next()).Y;
                                    Iterator it13 = it12;
                                    boolean z6 = i18 < 30;
                                    boolean z7 = i18 >= arrayList7.size() + (-10);
                                    if (z6 || z7) {
                                        int iF = v62.F(str13);
                                        if (iF > 0) {
                                            zArr = zArr2;
                                            if (iF != str13.length() - 1) {
                                                String string3 = rp8.D0(str13.substring(0, iF)).toString();
                                                if (string3.length() != 0) {
                                                    str6 = str12;
                                                    if (string3.length() <= 24) {
                                                        String lowerCase = string3.toLowerCase(Locale.ROOT);
                                                        lowerCase.getClass();
                                                        it6 = it3;
                                                        List listR0 = rp8.r0(lowerCase, new char[]{' ', '/', '&'});
                                                        ArrayList arrayList8 = new ArrayList();
                                                        for (Object obj2 : listR0) {
                                                            if (((String) obj2).length() > 0) {
                                                                arrayList8.add(obj2);
                                                            }
                                                        }
                                                        if (!arrayList8.isEmpty()) {
                                                            int size4 = arrayList8.size();
                                                            int i20 = 0;
                                                            while (i20 < size4) {
                                                                Object obj3 = arrayList8.get(i20);
                                                                i20++;
                                                                int i21 = size4;
                                                                String str14 = (String) obj3;
                                                                ArrayList arrayList9 = arrayList8;
                                                                if (c.contains(str14)) {
                                                                    break;
                                                                }
                                                                arrayList8 = arrayList9;
                                                                size4 = i21;
                                                            }
                                                            if (string3.length() <= i15) {
                                                            }
                                                        } else if (string3.length() <= i15) {
                                                            for (int i22 = 0; i22 < string3.length(); i22++) {
                                                                if (Character.UnicodeScript.of(string3.charAt(i22)) == Character.UnicodeScript.HAN) {
                                                                    zArr[i18] = false;
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i6 = 3;
                                                }
                                                it6 = it3;
                                                i6 = 3;
                                            }
                                        } else {
                                            zArr = zArr2;
                                        }
                                        str6 = str12;
                                        it6 = it3;
                                        i6 = 3;
                                    } else {
                                        zArr = zArr2;
                                        str6 = str12;
                                        it6 = it3;
                                        i6 = 3;
                                    }
                                    if (i18 < i6 && rp8.R(str13, str3, false) && v62.F(str13) < 0) {
                                        String strH = ab9.h(ab9.a(str6));
                                        if (strH.length() > 0 && rp8.R(ab9.h(str13), strH, false)) {
                                            zArr[i18] = false;
                                        }
                                    }
                                    int length2 = str13.length();
                                    if (2 <= length2 && length2 < 31) {
                                        if (zp8.F(str13, ":", false) || zp8.F(str13, "：", false)) {
                                            zArr[i18] = false;
                                        }
                                    }
                                    i18 = i19;
                                    it12 = it13;
                                    str12 = str6;
                                    zArr2 = zArr;
                                    it3 = it6;
                                    i15 = 10;
                                }
                                boolean[] zArr3 = zArr2;
                                it5 = it3;
                                z3 = false;
                                i5 = 3;
                                ArrayList arrayList10 = new ArrayList();
                                int size5 = arrayList7.size();
                                int i23 = 0;
                                int i24 = 0;
                                while (i24 < size5) {
                                    Object obj4 = arrayList7.get(i24);
                                    i24++;
                                    int i25 = i23 + 1;
                                    if (i23 < 0) {
                                        r55.l0();
                                        throw null;
                                    }
                                    if (zArr3[i23]) {
                                        arrayList10.add(obj4);
                                    }
                                    i23 = i25;
                                }
                                if (!arrayList10.isEmpty()) {
                                    int size6 = arrayList10.size();
                                    int i26 = 0;
                                    while (i26 < size6) {
                                        Object obj5 = arrayList10.get(i26);
                                        i26++;
                                        if (!rp8.e0((CharSequence) ((g76) obj5).Y)) {
                                            break;
                                        }
                                    }
                                }
                                strQ0 = null;
                                if (strQ0 != null) {
                                    b15 b15VarD = zz4.d(strQ0);
                                    if (!b15VarD.c()) {
                                        fe8 fe8Var = fe8.q0;
                                        String str15 = t54Var3.b;
                                        String str16 = t54Var3.c;
                                        Long l = u54Var2.c;
                                        if (l == null) {
                                            l = t54Var3.e;
                                        }
                                        arrayList6.add(new ht0(fe8Var, b15VarD, str15, str16, l, false, false, t54Var3.d, 96));
                                    }
                                }
                                z2 = z3;
                            }
                            it5 = it3;
                            strQ0 = null;
                            z3 = false;
                            i5 = 3;
                            if (strQ0 != null) {
                            }
                            z2 = z3;
                        }
                    }
                    str5 = null;
                    if (str5 != null) {
                    }
                } else {
                    z2 = z4 ? 1 : 0;
                    byte b13 = b10;
                    it4 = it;
                    it5 = it3;
                    i5 = 3;
                    if (rg3Var2 instanceof og3) {
                        str2 = ((og3) rg3Var2).a;
                        b5 = b13;
                    } else {
                        b5 = b13;
                        if (!(rg3Var2 instanceof pg3)) {
                            k91.d();
                            return null;
                        }
                    }
                }
                str4 = str11;
                arrayList = arrayList6;
                i3 = i5;
                z = z2;
                b3 = b5;
                it = it4;
                it3 = it5;
                if (it3.hasNext()) {
                    u54 u54Var3 = (u54) it3.next();
                    if (arrayList.size() < b3) {
                        z4 = z;
                        str11 = str4;
                        String strK2 = zr8.k("https://lyrics.kugou.com/download", new g76("ver", "1"), new g76("client", "pc"), new g76("id", u54Var3.a), new g76("accesskey", u54Var3.b), new g76("fmt", "lrc"), new g76("charset", "utf8"));
                        v54Var2.h0 = null;
                        v54Var2.i0 = arrayList;
                        v54Var2.j0 = str2;
                        v54Var2.k0 = it;
                        v54Var2.l0 = t54Var3;
                        v54Var2.m0 = it3;
                        v54Var2.n0 = u54Var3;
                        v54Var2.o0 = b3;
                        v54Var2.r0 = 4;
                        u54Var2 = u54Var3;
                        t54 t54Var5 = t54Var3;
                        Object objJ3 = ya4.J(ya4Var, strK2, null, 0L, v54Var2, 126);
                        if (objJ3 == jm1Var2) {
                            return jm1Var2;
                        }
                        t54Var3 = t54Var5;
                        arrayList6 = arrayList;
                        objJ2 = objJ3;
                        b10 = b3;
                        rg3 rg3Var22 = (rg3) objJ2;
                        if (rg3Var22 instanceof qg3) {
                        }
                        str4 = str11;
                        arrayList = arrayList6;
                        i3 = i5;
                        z = z2;
                        b3 = b5;
                        it = it4;
                        it3 = it5;
                        if (it3.hasNext()) {
                        }
                    }
                }
                str7 = str4;
                i2 = i3;
                jm1Var = jm1Var2;
                str8 = str3;
                b4 = b3;
                if (it.hasNext()) {
                    t54 t54Var6 = (t54) it.next();
                    if (arrayList.size() < b4) {
                        String strD = d(t54Var6.a, str7, t54Var6.e);
                        v54Var2.h0 = null;
                        v54Var2.i0 = arrayList;
                        v54Var2.j0 = str2;
                        v54Var2.k0 = it;
                        v54Var2.l0 = t54Var6;
                        v54Var2.m0 = null;
                        v54Var2.n0 = null;
                        v54Var2.o0 = b4;
                        v54Var2.r0 = 2;
                        str3 = str8;
                        str4 = str7;
                        jm1Var2 = jm1Var;
                        i3 = i2;
                        z = false;
                        Object objJ4 = ya4.J(ya4Var, strD, null, 0L, v54Var2, 126);
                        if (objJ4 == jm1Var2) {
                            return jm1Var2;
                        }
                        it2 = it;
                        t54Var2 = t54Var6;
                        arrayList3 = arrayList;
                        objJ2 = objJ4;
                        b3 = b4;
                        rg3Var = (rg3) objJ2;
                        if (rg3Var instanceof qg3) {
                            listC = c(((qg3) rg3Var).b);
                        } else {
                            if (rg3Var instanceof og3) {
                                str2 = ((og3) rg3Var).a;
                            } else if (!(rg3Var instanceof pg3)) {
                                k91.d();
                                return null;
                            }
                            listC = ge2Var;
                        }
                        if (listC.isEmpty()) {
                            ArrayList arrayList11 = arrayList3;
                            t54Var3 = t54Var2;
                            it = it2;
                            it3 = listC.iterator();
                            arrayList = arrayList11;
                            if (it3.hasNext()) {
                            }
                            str7 = str4;
                            i2 = i3;
                            jm1Var = jm1Var2;
                            str8 = str3;
                            b4 = b3;
                            if (it.hasNext()) {
                            }
                        } else {
                            String strD2 = d(str4, u06.n(t54Var2.b, str3, t54Var2.c), t54Var2.e);
                            v54Var2.h0 = null;
                            v54Var2.i0 = arrayList3;
                            v54Var2.j0 = str2;
                            v54Var2.k0 = it2;
                            v54Var2.l0 = t54Var2;
                            v54Var2.o0 = b3;
                            v54Var2.r0 = i3;
                            arrayList2 = arrayList3;
                            objJ2 = ya4.J(ya4Var, strD2, null, 0L, v54Var2, 126);
                            b3 = b3;
                            if (objJ2 == jm1Var2) {
                                return jm1Var2;
                            }
                            rg3 rg3Var3 = (rg3) objJ2;
                            ArrayList arrayList12 = arrayList2;
                            t54Var3 = t54Var2;
                            it = it2;
                            it3 = (!(rg3Var3 instanceof qg3) ? c(((qg3) rg3Var3).b) : ge2Var).iterator();
                            arrayList = arrayList12;
                            if (it3.hasNext()) {
                            }
                            str7 = str4;
                            i2 = i3;
                            jm1Var = jm1Var2;
                            str8 = str3;
                            b4 = b3;
                            if (it.hasNext()) {
                            }
                        }
                    }
                }
                if (!arrayList.isEmpty() && str2 != null) {
                    return new ce8(str2);
                }
                ArrayList arrayList13 = new ArrayList();
                size = arrayList.size();
                i4 = 0;
                while (i4 < size) {
                    Object obj6 = arrayList.get(i4);
                    i4++;
                    if (!((ht0) obj6).b.c()) {
                        arrayList13.add(obj6);
                    }
                }
                return arrayList13.isEmpty() ? be8Var : new ae8(arrayList13);
            }
            byte b14 = v54Var3.o0;
            t54Var2 = v54Var3.l0;
            Iterator it14 = v54Var3.k0;
            str2 = v54Var3.j0;
            ArrayList arrayList14 = v54Var3.i0;
            x32.R(objJ2);
            v54Var2 = v54Var3;
            i3 = 3;
            it2 = it14;
            arrayList2 = arrayList14;
            str3 = " - ";
            z = false;
            jm1Var2 = jm1Var3;
            str4 = "";
            b3 = b14;
            rg3 rg3Var32 = (rg3) objJ2;
            ArrayList arrayList122 = arrayList2;
            t54Var3 = t54Var2;
            it = it2;
            it3 = (!(rg3Var32 instanceof qg3) ? c(((qg3) rg3Var32).b) : ge2Var).iterator();
            arrayList = arrayList122;
            if (it3.hasNext()) {
            }
            str7 = str4;
            i2 = i3;
            jm1Var = jm1Var2;
            str8 = str3;
            b4 = b3;
            if (it.hasNext()) {
            }
            if (!arrayList.isEmpty()) {
            }
            ArrayList arrayList132 = new ArrayList();
            size = arrayList.size();
            i4 = 0;
            while (i4 < size) {
            }
            if (arrayList132.isEmpty()) {
            }
        }
        rg3 rg3Var4 = (rg3) objJ;
        if (rg3Var4 instanceof qg3) {
            String str17 = ((qg3) rg3Var4).b;
            yc8Var2.getClass();
            List<h34> listA = zr8.a(zr8.f(zr8.f(zr8.g(str17), "data"), "info"));
            ArrayList arrayList15 = new ArrayList();
            for (h34 h34Var : listA) {
                String strI3 = zr8.i(zr8.f(h34Var, "hash"));
                if (strI3 == null) {
                    t54Var = str;
                } else {
                    String str18 = !rp8.e0(strI3) ? strI3 : str;
                    if (str18 != null && (strI = zr8.i(zr8.f(h34Var, "songname"))) != null) {
                        String strI4 = zr8.i(zr8.f(h34Var, "singername"));
                        String str19 = strI4 == null ? "" : strI4;
                        String strI5 = zr8.i(zr8.f(h34Var, "album_name"));
                        Double dC = zr8.c(zr8.f(h34Var, "duration"));
                        t54Var = new t54(dC != null ? Long.valueOf((long) (dC.doubleValue() * 1000.0d)) : str, str18, strI, str19, strI5);
                    }
                }
                if (t54Var != null) {
                    arrayList15.add(t54Var);
                }
            }
            ArrayList arrayList16 = new ArrayList();
            int size7 = arrayList15.size();
            int i27 = 0;
            while (i27 < size7) {
                Object obj7 = arrayList15.get(i27);
                i27++;
                t54 t54Var7 = (t54) obj7;
                if (!zr8.j(yc8Var2, t54Var7.e, 8000L)) {
                    Map map2 = ab9.a;
                    String str20 = t54Var7.b;
                    String strReplace = t54Var7.c.replace((char) 12289, ',');
                    strReplace.getClass();
                    if (ab9.b(yc8Var2, str20, strReplace).a == ya9.X) {
                        arrayList16.add(obj7);
                    }
                }
            }
            List listK1 = i81.k1(arrayList16, new vb0(yc8Var2, (byte) 1));
            if (!listK1.isEmpty()) {
                arrayList = new ArrayList();
                i2 = 3;
                it = i81.m1(listK1, 3).iterator();
                v54Var2 = v54Var3;
                str2 = null;
                b4 = b2;
                if (it.hasNext()) {
                }
                if (!arrayList.isEmpty()) {
                }
                ArrayList arrayList1322 = new ArrayList();
                size = arrayList.size();
                i4 = 0;
                while (i4 < size) {
                }
                if (arrayList1322.isEmpty()) {
                }
            }
        } else if (rg3Var4 instanceof og3) {
            return new ce8(((og3) rg3Var4).a);
        }
        return be8Var;
    }

    @Override // defpackage.o45
    public final fe8 getId() {
        return fe8.q0;
    }
}

package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sv extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public Object k0;
    public Object l0;
    public Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sv(AuvalysDatabase auvalysDatabase, Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = auvalysDatabase;
        this.l0 = obj;
        this.m0 = obj2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return new sv((AuvalysDatabase) this.k0, (uv) this.l0, (lu) this.m0, (ek1) obj, (byte) 0).q(dj9Var);
            case 1:
                return new sv((m10) this.l0, (ArrayList) this.m0, (ek1) obj, (byte) 1).q(dj9Var);
            case 2:
                return new sv((r61) this.l0, (ArrayList) this.m0, (ek1) obj, (byte) 2).q(dj9Var);
            case 3:
                return new sv((List) this.l0, (bq) this.m0, (ek1) obj, (byte) 3).q(dj9Var);
            case 4:
                return new sv((tj6) this.l0, (String) this.m0, (ek1) obj, (byte) 4).q(dj9Var);
            case 5:
                return new sv((ArrayList) this.l0, (vb8) this.m0, (ek1) obj, (byte) 5).q(dj9Var);
            case 6:
                return new sv((AuvalysDatabase) this.k0, (ek1) obj).q(dj9Var);
            case 7:
                return new sv((o09) this.l0, (h09) this.m0, (ek1) obj, (byte) 7).q(dj9Var);
            case 8:
                return new sv((v2a) this.l0, (String) this.m0, (ek1) obj, (byte) 8).q(dj9Var);
            default:
                return new sv((AuvalysDatabase) this.k0, (gc) this.l0, (Boolean) this.m0, (ek1) obj, (byte) 9).q(dj9Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x08c2  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0a21  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0a24  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0a28  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0b0c  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0b14  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0b1a  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0b24  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:624:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:626:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:629:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:632:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:638:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:644:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:659:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:660:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0177  */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r25v10, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v12 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r5v37, types: [int] */
    /* JADX WARN: Type inference failed for: r5v57, types: [java.lang.Integer, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v9, types: [boolean] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:0x02eb -> B:131:0x02b6). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws va8 {
        Object objV;
        Object objA;
        a76 a76VarE;
        du duVarA;
        Object objN;
        ArrayList arrayList;
        ArrayList arrayList2;
        char c;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str;
        b15 b15VarD;
        g76 g76Var;
        int i;
        c15 c15Var;
        long j;
        int i2;
        String str2;
        Object next;
        c15 c15Var2;
        Object objN2;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int i3;
        LinkedHashMap linkedHashMap;
        String str3;
        int i4;
        Iterator it;
        Iterator it2;
        Object objE;
        xo3 xo3Var;
        List list;
        ArrayList arrayList7;
        Object objP;
        Iterator it3;
        Iterator it4;
        String str4;
        tj6 tj6VarW;
        Object objH;
        s09 s09Var;
        Object objC;
        zc8 zc8Var;
        String str5;
        f6 f6VarC;
        zc8 zc8VarA;
        Object obj2;
        Object objV2;
        String str6;
        Object objV3;
        String str7;
        ?? num;
        dc dcVarA;
        Boolean bool;
        cc ccVarM;
        Long l;
        ?? r17;
        int size;
        int i5;
        Object objV4;
        byte b = this.i0;
        String str8 = "manual";
        String str9 = "none";
        char c2 = '\n';
        jm1 jm1Var = jm1.X;
        byte b2 = 0;
        Object obj3 = dj9.a;
        switch (b) {
            case 0:
                lu luVar = (lu) this.m0;
                String str10 = ((uv) this.l0).c;
                AuvalysDatabase auvalysDatabase = (AuvalysDatabase) this.k0;
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    a76 a76VarE2 = auvalysDatabase.E();
                    this.j0 = (byte) 1;
                    objV = sd0.V(this, new y05(str10, (byte) 11), a76VarE2.a, true, false);
                    if (objV == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 == 2) {
                            x32.R(obj);
                            a76 a76VarE3 = auvalysDatabase.E();
                            this.j0 = (byte) 3;
                            objA = a76VarE3.a(str10, this);
                            if (objA == jm1Var) {
                                return jm1Var;
                            }
                            du duVar = (du) objA;
                            a76VarE = auvalysDatabase.E();
                            if (duVar == null) {
                            }
                            String str11 = luVar.f;
                            duVarA = du.a(duVar, str11 == null ? duVar != null ? duVar.b : null : str11, null, 0L, 29);
                            this.j0 = (byte) 4;
                            if (a76VarE.b(duVarA, this) == jm1Var) {
                            }
                            return obj3;
                        }
                        if (b3 != 3) {
                            if (b3 == 4) {
                                x32.R(obj);
                                return obj3;
                            }
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objA = obj;
                        du duVar2 = (du) objA;
                        a76VarE = auvalysDatabase.E();
                        du duVar3 = duVar2 == null ? new du(str10) : duVar2;
                        String str112 = luVar.f;
                        duVarA = du.a(duVar3, str112 == null ? duVar2 != null ? duVar2.b : null : str112, null, 0L, 29);
                        this.j0 = (byte) 4;
                        if (a76VarE.b(duVarA, this) == jm1Var) {
                            return jm1Var;
                        }
                        return obj3;
                    }
                    x32.R(obj);
                    objV = obj;
                }
                au auVarN = auvalysDatabase.n();
                bu buVarA = bu.a(xk1.h(luVar.a, (bu) objV), null, null, false, null, System.currentTimeMillis(), false, 95);
                this.j0 = (byte) 2;
                if (auVarN.c(buVarA, this) == jm1Var) {
                    return jm1Var;
                }
                a76 a76VarE32 = auvalysDatabase.E();
                this.j0 = (byte) 3;
                objA = a76VarE32.a(str10, this);
                if (objA == jm1Var) {
                }
                du duVar22 = (du) objA;
                a76VarE = auvalysDatabase.E();
                if (duVar22 == null) {
                }
                String str1122 = luVar.f;
                duVarA = du.a(duVar3, str1122 == null ? duVar22 != null ? duVar22.b : null : str1122, null, 0L, 29);
                this.j0 = (byte) 4;
                if (a76VarE.b(duVarA, this) == jm1Var) {
                }
                return obj3;
            case 1:
                int i6 = 0;
                ArrayList arrayList8 = (ArrayList) this.m0;
                m10 m10Var = (m10) this.l0;
                ka4 ka4Var = m10Var.b;
                byte b4 = this.j0;
                if (b4 == 0) {
                    x32.R(obj);
                    ArrayList arrayList9 = new ArrayList(j81.r0(arrayList8, 10));
                    int size2 = arrayList8.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj4 = arrayList8.get(i7);
                        i7++;
                        arrayList9.add((String) ((g76) obj4).X);
                    }
                    this.j0 = (byte) 1;
                    objN = ka4Var.n(arrayList9, this);
                    if (objN == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        arrayList2 = (ArrayList) this.k0;
                        x32.R(obj);
                        arrayList = arrayList2;
                        m10Var.x = arrayList.size() + m10Var.x;
                        return obj3;
                    }
                    x32.R(obj);
                    objN = obj;
                }
                Iterable iterable = (Iterable) objN;
                int iG0 = r65.g0(j81.r0(iterable, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iG0 >= 16 ? iG0 : 16);
                for (Object obj5 : iterable) {
                    linkedHashMap2.put(((c15) obj5).a, obj5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size3 = arrayList8.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj6 = arrayList8.get(i8);
                    i8++;
                    g76 g76Var2 = (g76) obj6;
                    String str12 = (String) g76Var2.X;
                    dz5 dz5Var = (dz5) g76Var2.Y;
                    c15 c15Var3 = (c15) linkedHashMap2.get(str12);
                    if (c15Var3 == null || tt3.o0(c15Var3.b, str9)) {
                        c = c2;
                        g76 g76Var3 = (g76) m10Var.l.get(dz5Var.a);
                        Set set = qj5.a;
                        int iIntValue = g76Var3 != null ? ((Number) g76Var3.X).intValue() : i6;
                        boolean zBooleanValue = g76Var3 != null ? ((Boolean) g76Var3.Y).booleanValue() : true;
                        arrayList3 = arrayList10;
                        long j2 = m10Var.h;
                        str12.getClass();
                        String string = rp8.D0(dz5Var.b).toString();
                        if (string.length() == 0) {
                            arrayList4 = arrayList8;
                            str = str9;
                        } else {
                            arrayList4 = arrayList8;
                            str = str9;
                            if (string.length() > 40 || !rp8.S(string, '_')) {
                                char[] cArr = new char[1];
                                cArr[i6] = c;
                                b15VarD = zz4.d(i81.Q0(rp8.r0(string, cArr), "\n", null, null, new n15((byte) 29), 30));
                                if (b15VarD.c()) {
                                    String strI = zz4.i(b15VarD);
                                    if (!rp8.e0(strI)) {
                                        g76Var = new g76(strI, Boolean.valueOf(b15VarD.b()));
                                    }
                                    if (g76Var != null) {
                                        i2 = size3;
                                        c15Var = null;
                                    } else {
                                        String str13 = (String) g76Var.X;
                                        boolean zBooleanValue2 = ((Boolean) g76Var.Y).booleanValue();
                                        String str14 = dz5Var.c;
                                        if (str14 == null) {
                                            str14 = "";
                                        }
                                        Locale locale = Locale.ROOT;
                                        String strR = fo0.r(locale, str14, locale);
                                        StringBuilder sb = new StringBuilder();
                                        int length = strR.length();
                                        int i9 = i6;
                                        while (i9 < length) {
                                            int i10 = length;
                                            char cCharAt = strR.charAt(i9);
                                            if (Character.isLetterOrDigit(cCharAt)) {
                                                sb.append(cCharAt);
                                            }
                                            i9++;
                                            length = i10;
                                        }
                                        String string2 = sb.toString();
                                        if (string2.length() == 0 || string2.equals("unknown")) {
                                            j = j2;
                                            i2 = size3;
                                        } else {
                                            Iterator it5 = fe8.x0.iterator();
                                            while (true) {
                                                if (it5.hasNext()) {
                                                    next = it5.next();
                                                    fe8 fe8Var = (fe8) next;
                                                    Iterator it6 = it5;
                                                    String str15 = fe8Var.X;
                                                    j = j2;
                                                    StringBuilder sb2 = new StringBuilder();
                                                    int length2 = str15.length();
                                                    i2 = size3;
                                                    int i11 = i6;
                                                    while (i11 < length2) {
                                                        int i12 = length2;
                                                        char cCharAt2 = str15.charAt(i11);
                                                        if (Character.isLetterOrDigit(cCharAt2)) {
                                                            sb2.append(cCharAt2);
                                                        }
                                                        i11++;
                                                        length2 = i12;
                                                    }
                                                    if (!sb2.toString().equals(string2)) {
                                                        String str16 = fe8Var.Y;
                                                        Locale locale2 = Locale.ROOT;
                                                        String strR2 = fo0.r(locale2, str16, locale2);
                                                        StringBuilder sb3 = new StringBuilder();
                                                        int length3 = strR2.length();
                                                        for (int i13 = i6; i13 < length3; i13++) {
                                                            char cCharAt3 = strR2.charAt(i13);
                                                            if (Character.isLetterOrDigit(cCharAt3)) {
                                                                sb3.append(cCharAt3);
                                                            }
                                                        }
                                                        if (!sb3.toString().equals(string2)) {
                                                            it5 = it6;
                                                            j2 = j;
                                                            size3 = i2;
                                                        }
                                                    }
                                                } else {
                                                    j = j2;
                                                    i2 = size3;
                                                    next = null;
                                                }
                                            }
                                            fe8 fe8Var2 = (fe8) next;
                                            if (fe8Var2 != null) {
                                                str2 = fe8Var2.X;
                                            } else {
                                                ?? r5 = i6;
                                                if (rp8.R(string2, "subtitle", r5) || rp8.R(string2, "transcript", r5)) {
                                                    ww6 ww6Var = fe8.i0;
                                                    str2 = "yt_subtitles";
                                                } else if (rp8.R(string2, "youtube", r5)) {
                                                    ww6 ww6Var2 = fe8.i0;
                                                    str2 = "yt_music";
                                                } else {
                                                    String str17 = "paxsenix";
                                                    if (rp8.R(string2, "paxsenix", r5) || rp8.R(string2, "apple", r5)) {
                                                        ww6 ww6Var3 = fe8.i0;
                                                    } else {
                                                        str17 = "lrclib";
                                                        if (rp8.R(string2, "lrclib", r5)) {
                                                            ww6 ww6Var4 = fe8.i0;
                                                        } else {
                                                            str17 = "kugou";
                                                            if (rp8.R(string2, "kugou", r5)) {
                                                                ww6 ww6Var5 = fe8.i0;
                                                            } else {
                                                                str17 = "betterlyrics";
                                                                if (rp8.R(string2, "betterlyrics", r5)) {
                                                                    ww6 ww6Var6 = fe8.i0;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    str2 = str17;
                                                }
                                            }
                                            c15Var = new c15(str12, str2, !zBooleanValue2 ? str13 : null, !zBooleanValue2 ? null : str13, v62.B(iIntValue, -15000, 15000), false, j, zBooleanValue, 928);
                                        }
                                        str2 = "manual";
                                        c15Var = new c15(str12, str2, !zBooleanValue2 ? str13 : null, !zBooleanValue2 ? null : str13, v62.B(iIntValue, -15000, 15000), false, j, zBooleanValue, 928);
                                    }
                                    c15Var2 = c15Var;
                                }
                            } else {
                                int i14 = i6;
                                while (i14 < string.length()) {
                                    char cCharAt4 = string.charAt(i14);
                                    if (Character.isUpperCase(cCharAt4)) {
                                        i = i14;
                                    } else {
                                        i = i14;
                                        if (cCharAt4 != '_') {
                                            char[] cArr2 = new char[1];
                                            cArr2[i6] = c;
                                            b15VarD = zz4.d(i81.Q0(rp8.r0(string, cArr2), "\n", null, null, new n15((byte) 29), 30));
                                            if (b15VarD.c()) {
                                            }
                                        }
                                    }
                                    i14 = i + 1;
                                }
                            }
                        }
                        g76Var = null;
                        if (g76Var != null) {
                        }
                        c15Var2 = c15Var;
                    } else {
                        arrayList4 = arrayList8;
                        str = str9;
                        arrayList3 = arrayList10;
                        i2 = size3;
                        c = c2;
                        c15Var2 = null;
                    }
                    ArrayList arrayList11 = arrayList3;
                    if (c15Var2 != null) {
                        arrayList11.add(c15Var2);
                    }
                    arrayList10 = arrayList11;
                    c2 = c;
                    arrayList8 = arrayList4;
                    str9 = str;
                    size3 = i2;
                    i6 = 0;
                }
                ArrayList arrayList12 = arrayList10;
                if (arrayList12.isEmpty()) {
                    arrayList = arrayList12;
                    m10Var.x = arrayList.size() + m10Var.x;
                    return obj3;
                }
                this.k0 = arrayList12;
                this.j0 = (byte) 2;
                if (ka4Var.s(arrayList12, this) == jm1Var) {
                    return jm1Var;
                }
                arrayList2 = arrayList12;
                arrayList = arrayList2;
                m10Var.x = arrayList.size() + m10Var.x;
                return obj3;
            case 2:
                ArrayList arrayList13 = (ArrayList) this.m0;
                r61 r61Var = (r61) this.l0;
                aj0 aj0Var = r61Var.a;
                byte b5 = this.j0;
                if (b5 == 0) {
                    x32.R(obj);
                    ArrayList arrayList14 = new ArrayList(j81.r0(arrayList13, 10));
                    int size4 = arrayList13.size();
                    int i15 = 0;
                    while (i15 < size4) {
                        Object obj7 = arrayList13.get(i15);
                        i15++;
                        arrayList14.add((String) ((g76) obj7).X);
                    }
                    this.j0 = (byte) 1;
                    objN2 = ((sj5) aj0Var.Y).n(arrayList14, this);
                    if (objN2 == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b5 != 1) {
                        if (b5 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        arrayList6 = (ArrayList) this.k0;
                        x32.R(obj);
                        arrayList5 = arrayList6;
                        r61Var.r = arrayList5.size() + r61Var.r;
                        return obj3;
                    }
                    x32.R(obj);
                    objN2 = obj;
                }
                Iterable iterable2 = (Iterable) objN2;
                int iG02 = r65.g0(j81.r0(iterable2, 10));
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iG02 >= 16 ? iG02 : 16);
                for (Object obj8 : iterable2) {
                    linkedHashMap3.put(((c15) obj8).a, obj8);
                }
                arrayList5 = new ArrayList();
                int size5 = arrayList13.size();
                int i16 = 0;
                while (i16 < size5) {
                    Object obj9 = arrayList13.get(i16);
                    i16++;
                    g76 g76Var4 = (g76) obj9;
                    String str18 = (String) g76Var4.X;
                    x34 x34Var = (x34) g76Var4.Y;
                    x34Var.getClass();
                    byte b6 = b2;
                    Long lH0 = l80.h0(x34Var, "o");
                    int iC = (int) v62.C(lH0 != null ? lH0.longValue() : 0L, -15000L, 15000L);
                    boolean zW = l80.w(x34Var, "nr");
                    boolean z = !zW;
                    ArrayList arrayList15 = arrayList13;
                    c15 c15Var4 = (c15) linkedHashMap3.get(str18);
                    String str19 = str8;
                    String strK0 = l80.k0(x34Var, "sy");
                    String str20 = (strK0 == null || rp8.e0(strK0)) ? null : strK0;
                    String strK02 = l80.k0(x34Var, "pl");
                    String str21 = (strK02 == null || rp8.e0(strK02)) ? null : strK02;
                    if (!l80.w(x34Var, "pin") || (str20 == null && str21 == null)) {
                        i3 = size5;
                        linkedHashMap = linkedHashMap3;
                        if (c15Var4 == null) {
                            arrayList5.add(new c15(str18, "none", null, null, iC, false, 0L, z, 940));
                        } else {
                            int i17 = c15Var4.e;
                            c15 c15VarA = c15.a(c15Var4, i17 == 0 ? iC : i17, 0L, (!c15Var4.k || zW) ? b6 : 1, 1007);
                            if (!c15VarA.equals(c15Var4)) {
                                arrayList5.add(c15VarA);
                            }
                        }
                    } else if (c15Var4 == null || tt3.o0(c15Var4.b, "none")) {
                        String strK03 = l80.k0(x34Var, "src");
                        if (strK03 == null) {
                            str3 = str19;
                            String str22 = str20 == null ? null : str21;
                            i3 = size5;
                            linkedHashMap = linkedHashMap3;
                            arrayList5.add(new c15(str18, str3, str20, str22, (c15Var4 != null || (i4 = c15Var4.e) == 0) ? iC : i4, true, r61Var.b.a, ((c15Var4 == null ? c15Var4.k : true) || zW) ? b6 : 1, 896));
                        } else {
                            if (rp8.e0(strK03) || strK03.equals("none")) {
                                strK03 = null;
                            }
                            if (strK03 != null) {
                                str3 = strK03;
                            }
                            if (str20 == null) {
                            }
                            if (c15Var4 != null) {
                                i3 = size5;
                                linkedHashMap = linkedHashMap3;
                                if (c15Var4 == null ? c15Var4.k : true) {
                                    arrayList5.add(new c15(str18, str3, str20, str22, (c15Var4 != null || (i4 = c15Var4.e) == 0) ? iC : i4, true, r61Var.b.a, ((c15Var4 == null ? c15Var4.k : true) || zW) ? b6 : 1, 896));
                                }
                            }
                        }
                    } else {
                        i3 = size5;
                        linkedHashMap = linkedHashMap3;
                    }
                    linkedHashMap3 = linkedHashMap;
                    size5 = i3;
                    b2 = b6;
                    arrayList13 = arrayList15;
                    str8 = str19;
                }
                if (!arrayList5.isEmpty()) {
                    this.k0 = arrayList5;
                    this.j0 = (byte) 2;
                    if (((sj5) aj0Var.Y).s(arrayList5, this) == jm1Var) {
                        return jm1Var;
                    }
                    arrayList6 = arrayList5;
                    arrayList5 = arrayList6;
                }
                r61Var.r = arrayList5.size() + r61Var.r;
                return obj3;
            case 3:
                bq bqVar = (bq) this.m0;
                List list2 = (List) this.l0;
                byte b7 = this.j0;
                if (b7 == 0) {
                    x32.R(obj);
                    ArrayList arrayList16 = new ArrayList(j81.r0(list2, 10));
                    Iterator it7 = list2.iterator();
                    while (it7.hasNext()) {
                        arrayList16.add(((m62) it7.next()).a);
                    }
                    it = i81.C0(arrayList16, 500).iterator();
                } else {
                    if (b7 != 1) {
                        if (b7 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        it2 = (Iterator) this.k0;
                        x32.R(obj);
                        while (it2.hasNext()) {
                            m62 m62Var = (m62) it2.next();
                            String str23 = m62Var.a;
                            if (str23 == null || !zp8.N(str23, "local:", false)) {
                                vb8 vb8VarA = bqVar.a().A();
                                String str24 = m62Var.a;
                                this.k0 = it2;
                                this.j0 = (byte) 2;
                                if (vb8VarA.i(str24, null, this) == jm1Var) {
                                    return jm1Var;
                                }
                            }
                        }
                        return obj3;
                    }
                    it = (Iterator) this.k0;
                    x32.R(obj);
                }
                while (it.hasNext()) {
                    List list3 = (List) it.next();
                    l52 l52VarP = bqVar.a().p();
                    this.k0 = it;
                    this.j0 = (byte) 1;
                    if (l52VarP.c(list3, this) == jm1Var) {
                        return jm1Var;
                    }
                }
                it2 = list2.iterator();
                while (it2.hasNext()) {
                }
                return obj3;
            case 4:
                String str25 = (String) this.m0;
                tj6 tj6Var = (tj6) this.l0;
                byte b8 = this.j0;
                if (b8 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    objE = tj6Var.e(str25, this);
                    if (objE == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b8 != 1) {
                        if (b8 != 2) {
                            if (b8 == 3) {
                                x32.R(obj);
                                return obj3;
                            }
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        list = (List) this.k0;
                        x32.R(obj);
                        arrayList7 = new ArrayList(j81.r0(list, 10));
                        for (Object obj10 : list) {
                            ?? r52 = b2 + 1;
                            if (b2 < 0) {
                                r55.l0();
                                throw null;
                            }
                            arrayList7.add(jm6.a((jm6) obj10, b2));
                            b2 = r52;
                        }
                        this.k0 = null;
                        this.j0 = (byte) 3;
                        if (tj6Var.g(arrayList7, this) == jm1Var) {
                            return jm1Var;
                        }
                        return obj3;
                    }
                    x32.R(obj);
                    objE = obj;
                }
                List list4 = (List) objE;
                Iterable iterableY1 = i81.y1(list4);
                if (!(iterableY1 instanceof Collection) || !((Collection) iterableY1).isEmpty()) {
                    Iterator it8 = iterableY1.iterator();
                    do {
                        ja2 ja2Var = (ja2) it8;
                        if (ja2Var.Y.hasNext()) {
                            xo3Var = (xo3) ja2Var.next();
                        }
                    } while (((jm6) xo3Var.b).b == xo3Var.a);
                    this.k0 = list4;
                    this.j0 = (byte) 2;
                    if (tj6Var.b(str25, this) == jm1Var) {
                        return jm1Var;
                    }
                    list = list4;
                    arrayList7 = new ArrayList(j81.r0(list, 10));
                    while (r1.hasNext()) {
                    }
                    this.k0 = null;
                    this.j0 = (byte) 3;
                    if (tj6Var.g(arrayList7, this) == jm1Var) {
                    }
                }
                return obj3;
            case 5:
                vb8 vb8Var = (vb8) this.m0;
                ArrayList arrayList17 = (ArrayList) this.l0;
                byte b9 = this.j0;
                if (b9 == 0) {
                    x32.R(obj);
                    ArrayList arrayList18 = new ArrayList(j81.r0(arrayList17, 10));
                    int size6 = arrayList17.size();
                    int i18 = 0;
                    while (i18 < size6) {
                        Object obj11 = arrayList17.get(i18);
                        i18++;
                        arrayList18.add(((oc9) obj11).a);
                    }
                    ub7 ub7Var = new ub7(vb8Var, null, (byte) 14);
                    this.j0 = (byte) 1;
                    objP = n72.p(arrayList18, 500, ub7Var, this);
                    if (objP == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b9 != 1) {
                        if (b9 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ArrayList arrayList19 = (ArrayList) this.k0;
                        x32.R(obj);
                        return arrayList19;
                    }
                    x32.R(obj);
                    objP = obj;
                }
                Iterable iterable3 = (Iterable) objP;
                int iG03 = r65.g0(j81.r0(iterable3, 10));
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(iG03 >= 16 ? iG03 : 16);
                for (Object obj12 : iterable3) {
                    linkedHashMap4.put(((xb8) obj12).a, obj12);
                }
                ArrayList arrayList20 = new ArrayList(j81.r0(arrayList17, 10));
                int size7 = arrayList17.size();
                int i19 = 0;
                while (i19 < size7) {
                    Object obj13 = arrayList17.get(i19);
                    i19++;
                    oc9 oc9Var = (oc9) obj13;
                    xb8 xb8VarZ = n72.Z(oc9Var);
                    xb8 xb8Var = (xb8) linkedHashMap4.get(oc9Var.a);
                    if (xb8Var != null) {
                        String str26 = xb8Var.d;
                        if (str26.length() == 0) {
                            str26 = xb8VarZ.d;
                        }
                        String str27 = str26;
                        String str28 = xb8Var.e;
                        if (str28 == null) {
                            str28 = xb8VarZ.e;
                        }
                        String str29 = str28;
                        String str30 = xb8Var.f;
                        if (str30 == null) {
                            str30 = xb8VarZ.f;
                        }
                        String str31 = str30;
                        Integer num2 = xb8Var.g;
                        if (num2 == null) {
                            num2 = xb8VarZ.g;
                        }
                        Integer num3 = num2;
                        String str32 = xb8Var.h;
                        if (str32 == null) {
                            str32 = xb8VarZ.h;
                        }
                        xb8VarZ = xb8.a(xb8Var, null, null, str27, str29, str31, num3, str32, xb8Var.i || xb8VarZ.i, false, null, null, null, false, false, false, 523783);
                    }
                    arrayList20.add(xb8VarZ);
                }
                this.k0 = arrayList20;
                this.j0 = (byte) 2;
                Object objV5 = sd0.V(this, new y97(vb8Var, arrayList20, (byte) 26), vb8Var.a, false, true);
                if (objV5 == jm1Var) {
                    obj3 = objV5;
                }
                return obj3 == jm1Var ? jm1Var : arrayList20;
            case 6:
                AuvalysDatabase auvalysDatabase2 = (AuvalysDatabase) this.k0;
                byte b10 = this.j0;
                if (b10 == 0) {
                    x32.R(obj);
                    it3 = r55.Z("auto:weekly_most", "auto:monthly_most").iterator();
                } else if (b10 == 1) {
                    str4 = (String) this.m0;
                    it4 = (Iterator) this.l0;
                    x32.R(obj);
                    tj6VarW = auvalysDatabase2.w();
                    this.l0 = it4;
                    this.m0 = null;
                    this.j0 = (byte) 2;
                    if (tj6VarW.d(str4, this) != jm1Var) {
                        return jm1Var;
                    }
                    it3 = it4;
                } else {
                    if (b10 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it3 = (Iterator) this.l0;
                    x32.R(obj);
                }
                if (!it3.hasNext()) {
                    return obj3;
                }
                String str33 = (String) it3.next();
                tj6 tj6VarW2 = auvalysDatabase2.w();
                this.l0 = it3;
                this.m0 = str33;
                this.j0 = (byte) 1;
                if (tj6VarW2.b(str33, this) == jm1Var) {
                    return jm1Var;
                }
                it4 = it3;
                str4 = str33;
                tj6VarW = auvalysDatabase2.w();
                this.l0 = it4;
                this.m0 = null;
                this.j0 = (byte) 2;
                if (tj6VarW.d(str4, this) != jm1Var) {
                }
            case 7:
                o09 o09Var = (o09) this.l0;
                byte b11 = this.j0;
                if (b11 == 0) {
                    x32.R(obj);
                    n29 n29Var = n29.a;
                    bq bqVar2 = o09Var.a;
                    String str34 = ((h09) this.m0).a;
                    this.j0 = (byte) 1;
                    objH = n29Var.h(bqVar2, str34, this);
                    if (objH == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b11 != 1) {
                        if (b11 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        s09Var = (s09) this.k0;
                        x32.R(obj);
                        o09Var.f(i09.a);
                        o09Var.d.l(s09Var.a, Boolean.FALSE);
                        return obj3;
                    }
                    x32.R(obj);
                    objH = obj;
                }
                s09 s09Var2 = (s09) objH;
                this.k0 = s09Var2;
                this.j0 = (byte) 2;
                if (o09Var.g(this) == jm1Var) {
                    return jm1Var;
                }
                s09Var = s09Var2;
                o09Var.f(i09.a);
                o09Var.d.l(s09Var.a, Boolean.FALSE);
                return obj3;
            case 8:
                v2a v2aVar = (v2a) this.l0;
                byte b12 = this.j0;
                if (b12 == 0) {
                    x32.R(obj);
                    Map map = v2a.c;
                    f6 f6VarC2 = v2aVar.c();
                    String str35 = (String) this.m0;
                    this.j0 = (byte) 1;
                    objC = f6VarC2.c(str35, this);
                    if (objC == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b12 != 1) {
                        if (b12 != 2) {
                            if (b12 != 3) {
                                if (b12 == 4) {
                                    x32.R(obj);
                                    return obj3;
                                }
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x32.R(obj);
                            obj2 = null;
                            Map map2 = v2a.c;
                            f6 f6VarC3 = v2aVar.c();
                            this.k0 = obj2;
                            this.j0 = (byte) 4;
                            objV2 = sd0.V(this, new i3((byte) 29), f6VarC3.a, false, true);
                            if (objV2 != jm1Var) {
                                objV2 = obj3;
                            }
                            if (objV2 == jm1Var) {
                                return jm1Var;
                            }
                            return obj3;
                        }
                        zc8Var = (zc8) this.k0;
                        x32.R(obj);
                        zc8 zc8Var2 = zc8Var;
                        Map map3 = v2a.c;
                        f6VarC = v2aVar.c();
                        zc8VarA = zc8.a(zc8Var2, null, null, null, null, false, null, null, 505);
                        obj2 = null;
                        this.k0 = null;
                        this.j0 = (byte) 3;
                        if (f6VarC.f(zc8VarA, this) == jm1Var) {
                            return jm1Var;
                        }
                        Map map22 = v2a.c;
                        f6 f6VarC32 = v2aVar.c();
                        this.k0 = obj2;
                        this.j0 = (byte) 4;
                        objV2 = sd0.V(this, new i3((byte) 29), f6VarC32.a, false, true);
                        if (objV2 != jm1Var) {
                        }
                        if (objV2 == jm1Var) {
                        }
                        return obj3;
                    }
                    x32.R(obj);
                    objC = obj;
                }
                zc8Var = (zc8) objC;
                if (zc8Var != null && (str5 = zc8Var.b) != null) {
                    Map map4 = v2a.c;
                    aj0 aj0Var2 = v2aVar.a.f;
                    this.k0 = zc8Var;
                    this.j0 = (byte) 2;
                    if (aj0Var2.h0(str5, this) == jm1Var) {
                        return jm1Var;
                    }
                    zc8 zc8Var22 = zc8Var;
                    Map map32 = v2a.c;
                    f6VarC = v2aVar.c();
                    zc8VarA = zc8.a(zc8Var22, null, null, null, null, false, null, null, 505);
                    obj2 = null;
                    this.k0 = null;
                    this.j0 = (byte) 3;
                    if (f6VarC.f(zc8VarA, this) == jm1Var) {
                    }
                    Map map222 = v2a.c;
                    f6 f6VarC322 = v2aVar.c();
                    this.k0 = obj2;
                    this.j0 = (byte) 4;
                    objV2 = sd0.V(this, new i3((byte) 29), f6VarC322.a, false, true);
                    if (objV2 != jm1Var) {
                    }
                    if (objV2 == jm1Var) {
                    }
                }
                return obj3;
            default:
                AuvalysDatabase auvalysDatabase3 = (AuvalysDatabase) this.k0;
                gc gcVar = (gc) this.l0;
                byte b13 = this.j0;
                if (b13 == 0) {
                    x32.R(obj);
                    a76 a76VarE4 = auvalysDatabase3.E();
                    String str36 = gcVar.a.a;
                    this.j0 = (byte) 1;
                    str6 = null;
                    objV3 = sd0.V(this, new y05(str36, (byte) 15), a76VarE4.a, true, false);
                    if (objV3 == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b13 != 1) {
                        if (b13 == 2) {
                            x32.R(obj);
                            r17 = 0;
                            if (!gcVar.c.isEmpty()) {
                                a76 a76VarE5 = auvalysDatabase3.E();
                                String str37 = gcVar.a.a;
                                this.j0 = (byte) 3;
                                Object objV6 = sd0.V(this, new y05(str37, (byte) 16), a76VarE5.a, false, true);
                                if (objV6 != jm1Var) {
                                    objV6 = obj3;
                                }
                                if (objV6 == jm1Var) {
                                    return jm1Var;
                                }
                                a76 a76VarE6 = auvalysDatabase3.E();
                                ArrayList arrayList21 = gcVar.c;
                                ArrayList arrayList22 = new ArrayList(j81.r0(arrayList21, 10));
                                size = arrayList21.size();
                                int i20 = 0;
                                i5 = 0;
                                while (i5 < size) {
                                }
                                this.j0 = (byte) 4;
                                objV4 = sd0.V(this, new z66(a76VarE6, arrayList22, b2), a76VarE6.a, false, true);
                                if (objV4 != jm1Var) {
                                }
                                if (objV4 == jm1Var) {
                                }
                            }
                            return obj3;
                        }
                        if (b13 != 3) {
                            if (b13 == 4) {
                                x32.R(obj);
                                return obj3;
                            }
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        r17 = 0;
                        a76 a76VarE62 = auvalysDatabase3.E();
                        ArrayList arrayList212 = gcVar.c;
                        ArrayList arrayList222 = new ArrayList(j81.r0(arrayList212, 10));
                        size = arrayList212.size();
                        int i202 = 0;
                        i5 = 0;
                        while (i5 < size) {
                            Object obj14 = arrayList212.get(i5);
                            i5++;
                            int i21 = i202 + 1;
                            if (i202 < 0) {
                                r55.l0();
                                throw r17;
                            }
                            arrayList222.add(new bd(gcVar.a.a, i202, ((oc9) obj14).a));
                            i202 = i21;
                        }
                        this.j0 = (byte) 4;
                        objV4 = sd0.V(this, new z66(a76VarE62, arrayList222, b2), a76VarE62.a, false, true);
                        if (objV4 != jm1Var) {
                            objV4 = obj3;
                        }
                        if (objV4 == jm1Var) {
                            return jm1Var;
                        }
                        return obj3;
                    }
                    x32.R(obj);
                    objV3 = obj;
                    str6 = null;
                }
                dc dcVar = (dc) objV3;
                dc dcVarF = xk1.f(gcVar.a, dcVar);
                String str38 = gcVar.b;
                if (str38 != null) {
                    str7 = str38;
                    num = new Integer(gcVar.c.size());
                    if (num.intValue() <= 0) {
                        num = str6;
                    }
                    dcVarA = dc.a(dcVarF, null, null, null, null, null, str7, num == null ? dcVar != null ? dcVar.h : str6 : num, null, System.currentTimeMillis(), 1343);
                    bool = (Boolean) this.m0;
                    if (bool != null) {
                        dcVarA = dc.a(dcVarA, null, null, null, null, null, null, null, bool.booleanValue() ? new Long((dcVar == null || (l = dcVar.i) == null) ? System.currentTimeMillis() : l.longValue()) : str6, 0L, 1791);
                    }
                    ccVarM = auvalysDatabase3.m();
                    this.j0 = (byte) 2;
                    r17 = str6;
                    if (ccVarM.c(dcVarA, this) == jm1Var) {
                        return jm1Var;
                    }
                    if (!gcVar.c.isEmpty()) {
                    }
                } else if (dcVar != null) {
                    str38 = dcVar.g;
                    str7 = str38;
                    num = new Integer(gcVar.c.size());
                    if (num.intValue() <= 0) {
                    }
                    dcVarA = dc.a(dcVarF, null, null, null, null, null, str7, num == null ? dcVar != null ? dcVar.h : str6 : num, null, System.currentTimeMillis(), 1343);
                    bool = (Boolean) this.m0;
                    if (bool != null) {
                    }
                    ccVarM = auvalysDatabase3.m();
                    this.j0 = (byte) 2;
                    r17 = str6;
                    if (ccVarM.c(dcVarA, this) == jm1Var) {
                    }
                    if (!gcVar.c.isEmpty()) {
                    }
                } else {
                    str7 = str6;
                    num = new Integer(gcVar.c.size());
                    if (num.intValue() <= 0) {
                    }
                    dcVarA = dc.a(dcVarF, null, null, null, null, null, str7, num == null ? dcVar != null ? dcVar.h : str6 : num, null, System.currentTimeMillis(), 1343);
                    bool = (Boolean) this.m0;
                    if (bool != null) {
                    }
                    ccVarM = auvalysDatabase3.m();
                    this.j0 = (byte) 2;
                    r17 = str6;
                    if (ccVarM.c(dcVarA, this) == jm1Var) {
                    }
                    if (!gcVar.c.isEmpty()) {
                    }
                }
                return obj3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv(AuvalysDatabase auvalysDatabase, ek1 ek1Var) {
        super(1, ek1Var);
        this.i0 = (byte) 6;
        this.k0 = auvalysDatabase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sv(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
    }
}

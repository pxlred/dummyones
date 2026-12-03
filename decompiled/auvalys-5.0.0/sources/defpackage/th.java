package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class th implements b85 {
    public static final th b = new th(0);
    public static final th c = new th(1);
    public static final th d = new th(2);
    public static final th e = new th(3);
    public static final th f = new th(4);
    public static final o22 g = new o22(21);
    public static final th h = new th(5);
    public static final th i = new th(6);
    public static final th j = new th(7);
    public static final th k = new th(8);
    public static final th l = new th(9);
    public static final th m = new th(10);
    public static final th n = new th(11);
    public final /* synthetic */ byte a;

    public /* synthetic */ th(byte b2) {
        this.a = b2;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01d2 A[PHI: r4 r6
      0x01d2: PHI (r4v55 int) = (r4v54 int), (r4v59 int), (r4v59 int) binds: [B:85:0x01ed, B:78:0x01c6, B:80:0x01cc] A[DONT_GENERATE, DONT_INLINE]
      0x01d2: PHI (r6v32 int) = (r6v31 int), (r6v37 int), (r6v37 int) binds: [B:85:0x01ed, B:78:0x01c6, B:80:0x01cc] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.b85
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c85 b(e85 e85Var, List list, long j2) {
        Object next;
        ud6 ud6VarS;
        Object obj;
        Object obj2;
        int iM0;
        int iMax;
        int i2;
        int iU0;
        byte b2 = this.a;
        byte b3 = 21;
        byte b4 = 2;
        byte b5 = 1;
        he2 he2Var = he2.X;
        switch (b2) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int iJ = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    ud6 ud6VarS2 = ((x75) list.get(i4)).S(j2);
                    iJ = Math.max(iJ, ud6VarS2.X);
                    i3 = Math.max(i3, ud6VarS2.Y);
                    arrayList.add(ud6VarS2);
                }
                if (list.isEmpty()) {
                    iJ = qi1.j(j2);
                    i3 = qi1.i(j2);
                }
                return e85Var.c0(iJ, i3, he2Var, new sh(arrayList, (byte) 0));
            case 1:
                int size2 = list.size();
                if (size2 == 0) {
                    return e85Var.c0(0, 0, he2Var, jk.Y);
                }
                if (size2 == 1) {
                    ud6 ud6VarS3 = ((x75) list.get(0)).S(j2);
                    return e85Var.c0(ud6VarS3.X, ud6VarS3.Y, he2Var, new kk(ud6VarS3, (byte) 0));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                int iMax2 = 0;
                int iMax3 = 0;
                for (int i5 = 0; i5 < size3; i5++) {
                    ud6 ud6VarS4 = ((x75) list.get(i5)).S(j2);
                    iMax2 = Math.max(iMax2, ud6VarS4.X);
                    iMax3 = Math.max(iMax3, ud6VarS4.Y);
                    arrayList2.add(ud6VarS4);
                }
                return e85Var.c0(iMax2, iMax3, he2Var, new lk(arrayList2, (byte) 0));
            case 2:
                ArrayList arrayList3 = new ArrayList(list.size());
                int size4 = list.size();
                for (int i6 = 0; i6 < size4; i6++) {
                    arrayList3.add(((x75) list.get(i6)).S(j2));
                }
                return e85Var.c0(qi1.h(j2), qi1.g(j2), he2Var, new sh(arrayList3, (byte) 2));
            case 3:
                return e85Var.c0(qi1.j(j2), qi1.i(j2), he2Var, new w10((byte) 21));
            case 4:
                return e85Var.c0(qi1.h(j2), qi1.g(j2), he2Var, g);
            case 5:
                return e85Var.c0(qi1.j(j2), qi1.i(j2), he2Var, new sc3((byte) 18));
            case 6:
                list.getClass();
                return e85Var.c0(0, 0, he2Var, new ov3((byte) 0));
            case 7:
                list.getClass();
                long jA = qi1.a(0, 0, 0, 0, 14, j2);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    x75 x75Var = (x75) it.next();
                    if (tt3.o0(rr5.P(x75Var), n69.h0)) {
                        ud6 ud6VarS5 = x75Var.S(jA);
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (tt3.o0(rr5.P((x75) next), js5.K0)) {
                                }
                            } else {
                                next = null;
                            }
                        }
                        x75 x75Var2 = (x75) next;
                        if (x75Var2 != null) {
                            int i7 = ud6VarS5.X;
                            int iH = qi1.h(j2);
                            if (i7 > iH) {
                                i7 = iH;
                            }
                            ud6VarS = x75Var2.S(ri1.b(i7, qi1.h(j2), 0, 0, 12));
                        } else {
                            ud6VarS = null;
                        }
                        int iM02 = ud6VarS != null ? e85Var.M0(6.0f) : 0;
                        int iMax4 = Math.max(ud6VarS5.X, ud6VarS != null ? ud6VarS.X : 0);
                        int iJ2 = qi1.j(j2);
                        if (iMax4 < iJ2) {
                            iMax4 = iJ2;
                        }
                        int i8 = ud6VarS != null ? ud6VarS.Y : 0;
                        return e85Var.c0(iMax4, i8 + iM02 + ud6VarS5.Y, he2Var, new pm4(ud6VarS, ud6VarS5, i8, iM02));
                    }
                }
                w57.n("Collection contains no element matching the predicate.");
                return null;
            case 8:
                list.getClass();
                long jB = ri1.b(0, qi1.h(j2), 0, 0, 13);
                ud6 ud6VarS6 = ((x75) list.get(1)).S(jB);
                ud6 ud6VarS7 = ((x75) list.get(2)).S(jB);
                int iP = ((x75) list.get(0)).P(Integer.MAX_VALUE);
                boolean z = (ud6VarS6.X + iP) + ud6VarS7.X <= qi1.h(j2);
                x75 x75Var3 = (x75) list.get(0);
                if (!z) {
                    iP = qi1.h(j2);
                }
                ud6 ud6VarS8 = x75Var3.S(ri1.b(0, iP, 0, 0, 13));
                int i9 = ud6VarS8.X;
                if (z) {
                    return e85Var.c0(i9 + ud6VarS6.X + ud6VarS7.X, Math.max(ud6VarS8.Y, ud6VarS7.Y), he2Var, new ox3((Object) ud6VarS8, (Object) ud6VarS6, (Object) ud6VarS7, (byte) 24));
                }
                int iMax5 = Math.max(i9, ud6VarS7.X);
                int iH2 = qi1.h(j2);
                if (iMax5 > iH2) {
                    iMax5 = iH2;
                }
                return e85Var.c0(iMax5, ud6VarS8.Y + ud6VarS7.Y, he2Var, new z66(ud6VarS8, ud6VarS7, (byte) 29));
            case 9:
                ArrayList arrayList4 = new ArrayList(list.size());
                int size5 = list.size();
                int iMax6 = 0;
                int iMax7 = 0;
                for (int i10 = 0; i10 < size5; i10++) {
                    ud6 ud6VarS9 = ((x75) list.get(i10)).S(j2);
                    iMax6 = Math.max(iMax6, ud6VarS9.X);
                    iMax7 = Math.max(iMax7, ud6VarS9.Y);
                    arrayList4.add(ud6VarS9);
                }
                return e85Var.c0(iMax6, iMax7, he2Var, new sh(arrayList4, (byte) 11));
            case DictionaryEntry.BASE_FORM /* 10 */:
                return e85Var.c0(qi1.f(j2) ? qi1.h(j2) : 0, qi1.e(j2) ? qi1.g(j2) : 0, he2Var, new tb8(b3));
            case DictionaryEntry.READING /* 11 */:
                return e85Var.c0(qi1.j(j2), qi1.i(j2), he2Var, new nk9((byte) 5));
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                long j3 = j2;
                int iMin = Math.min(qi1.h(j3), e85Var.M0(600.0f));
                int size6 = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 < size6) {
                        obj = list.get(i11);
                        if (!tt3.o0(rr5.P((x75) obj), "action")) {
                            i11++;
                        }
                    } else {
                        obj = null;
                    }
                }
                x75 x75Var4 = (x75) obj;
                ud6 ud6VarS10 = x75Var4 != null ? x75Var4.S(j3) : null;
                int size7 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 < size7) {
                        obj2 = list.get(i12);
                        if (!tt3.o0(rr5.P((x75) obj2), "dismissAction")) {
                            i12++;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                x75 x75Var5 = (x75) obj2;
                ud6 ud6VarS11 = x75Var5 != null ? x75Var5.S(j3) : null;
                int i13 = ud6VarS10 != null ? ud6VarS10.X : 0;
                int i14 = ud6VarS10 != null ? ud6VarS10.Y : 0;
                int i15 = ud6VarS11 != null ? ud6VarS11.X : 0;
                int i16 = ud6VarS11 != null ? ud6VarS11.Y : 0;
                int iM03 = ((iMin - i13) - i15) - (i15 == 0 ? e85Var.M0(8.0f) : 0);
                int iJ3 = qi1.j(j3);
                if (iM03 < iJ3) {
                    iM03 = iJ3;
                }
                int size8 = list.size();
                int i17 = 0;
                while (i17 < size8) {
                    x75 x75Var6 = (x75) list.get(i17);
                    int i18 = i14;
                    if (tt3.o0(rr5.P(x75Var6), "text")) {
                        int i19 = i16;
                        final ud6 ud6VarS12 = x75Var6.S(qi1.a(0, iM03, 0, 0, 9, j3));
                        we3 we3Var = ud.a;
                        int iU02 = ud6VarS12.u0(we3Var);
                        int iU03 = ud6VarS12.u0(ud.b);
                        final int i20 = iMin - i15;
                        final int i21 = i20 - i13;
                        if (iU02 == iU03 || !(iU02 != Integer.MIN_VALUE && iU03 != Integer.MIN_VALUE)) {
                            iMax = Math.max(e85Var.M0(48.0f), Math.max(i18, i19));
                            iM0 = (iMax - ud6VarS12.Y) / 2;
                            i2 = (ud6VarS10 == null || (iU0 = ud6VarS10.u0(we3Var)) == Integer.MIN_VALUE) ? 0 : (iU02 + iM0) - iU0;
                        } else {
                            iM0 = e85Var.M0(30.0f) - iU02;
                            iMax = Math.max(e85Var.M0(68.0f), ud6VarS12.Y + iM0);
                            if (ud6VarS10 != null) {
                                i2 = (iMax - ud6VarS10.Y) / 2;
                            }
                        }
                        final int i22 = i2;
                        final int i23 = iM0;
                        final int i24 = ud6VarS11 != null ? (iMax - ud6VarS11.Y) / 2 : 0;
                        final ud6 ud6Var = ud6VarS10;
                        final ud6 ud6Var2 = ud6VarS11;
                        return e85Var.c0(iMin, iMax, he2Var, new h13() { // from class: m88
                            @Override // defpackage.h13
                            public final Object b(Object obj3) {
                                td6 td6Var = (td6) obj3;
                                td6.C(td6Var, ud6VarS12, 0, i23);
                                ud6 ud6Var3 = ud6Var;
                                if (ud6Var3 != null) {
                                    td6.C(td6Var, ud6Var3, i21, i22);
                                }
                                ud6 ud6Var4 = ud6Var2;
                                if (ud6Var4 != null) {
                                    td6.C(td6Var, ud6Var4, i20, i24);
                                }
                                return dj9.a;
                            }
                        });
                    }
                    i17++;
                    ud6VarS10 = ud6VarS10;
                    i14 = i18;
                    j3 = j3;
                    ud6VarS11 = ud6VarS11;
                }
                sk4.b("Collection contains no element matching the predicate.");
                ju1.j();
                return null;
            case 13:
                xp5 xp5Var = aa9.a;
                int iM04 = e85Var.M0(4.0f);
                e85Var.M0(16.0f);
                ArrayList arrayList5 = new ArrayList(list.size());
                int size9 = list.size();
                int i25 = 0;
                while (i25 < size9) {
                    x75 x75Var7 = (x75) list.get(i25);
                    int iH3 = (qi1.h(j2) - iM04) / b4;
                    if (iH3 < 0) {
                        iH3 = 0;
                    }
                    arrayList5.add(x75Var7.S(qi1.a(0, iH3, 0, 0, 8, j2)));
                    i25++;
                    b4 = b4;
                }
                return e85Var.c0(qi1.h(j2), qi1.g(j2), he2Var, new kq4(arrayList5, iM04, b5));
            default:
                xp5 xp5Var2 = aa9.a;
                int iM05 = e85Var.M0(4.0f);
                e85Var.M0(8.0f);
                ArrayList arrayList6 = new ArrayList(list.size());
                int size10 = list.size();
                for (int i26 = 0; i26 < size10; i26++) {
                    x75 x75Var8 = (x75) list.get(i26);
                    int iG = (qi1.g(j2) - iM05) / 2;
                    arrayList6.add(x75Var8.S(qi1.a(0, 0, 0, iG < 0 ? 0 : iG, 2, j2)));
                }
                return e85Var.c0(qi1.h(j2), qi1.g(j2), he2Var, new kq4(arrayList6, iM05, b4));
        }
    }
}

package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vv2 implements Comparator {
    public static final vv2 Y = new vv2(0);
    public static final vv2 Z = new vv2(1);
    public static final vv2 h0 = new vv2(2);
    public static final vv2 i0 = new vv2(3);
    public static final vv2 j0 = new vv2(4);
    public final /* synthetic */ byte X;

    public /* synthetic */ vv2(byte b) {
        this.X = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object, java.lang.Object[]] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = 1;
        switch (this.X) {
            case 0:
                sv2 sv2Var = (sv2) obj;
                sv2 sv2Var2 = (sv2) obj2;
                if (a52.P(sv2Var) && a52.P(sv2Var2)) {
                    p74 p74VarA0 = eh9.A0(sv2Var);
                    p74 p74VarA02 = eh9.A0(sv2Var2);
                    if (!tt3.o0(p74VarA0, p74VarA02)) {
                        p74[] p74VarArr = new p74[16];
                        int i2 = 0;
                        while (p74VarA0 != null) {
                            int i3 = i2 + 1;
                            if (p74VarArr.length < i3) {
                                int length = p74VarArr.length;
                                ?? r4 = new Object[Math.max(i3, length * 2)];
                                System.arraycopy(p74VarArr, 0, r4, 0, length);
                                p74VarArr = r4;
                            }
                            if (i2 != 0) {
                                System.arraycopy(p74VarArr, 0, p74VarArr, 0 + 1, i2 + 0);
                            }
                            p74VarArr[0] = p74VarA0;
                            i2++;
                            p74VarA0 = p74VarA0.u();
                        }
                        p74[] p74VarArr2 = new p74[16];
                        int i4 = 0;
                        while (p74VarA02 != null) {
                            int i5 = i4 + 1;
                            if (p74VarArr2.length < i5) {
                                int length2 = p74VarArr2.length;
                                ?? r42 = new Object[Math.max(i5, length2 * 2)];
                                System.arraycopy(p74VarArr2, 0, r42, 0, length2);
                                p74VarArr2 = r42;
                            }
                            if (i4 != 0) {
                                System.arraycopy(p74VarArr2, 0, p74VarArr2, 0 + 1, i4 + 0);
                            }
                            p74VarArr2[0] = p74VarA02;
                            i4++;
                            p74VarA02 = p74VarA02.u();
                        }
                        int iMin = Math.min(i2 - 1, i4 - 1);
                        if (iMin >= 0) {
                            int i6 = 0;
                            while (tt3.o0(p74VarArr[i6], p74VarArr2[i6])) {
                                if (i6 != iMin) {
                                    i6++;
                                }
                            }
                            return tt3.s0(p74VarArr[i6].v(), p74VarArr2[i6].v());
                        }
                        qi0.p("Could not find a common ancestor between the two FocusModifiers.");
                    }
                } else {
                    if (a52.P(sv2Var)) {
                        return -1;
                    }
                    if (a52.P(sv2Var2)) {
                        return 1;
                    }
                }
                return 0;
            case 1:
                qc7 qc7VarH = ((qw7) obj).h();
                qc7 qc7VarH2 = ((qw7) obj2).h();
                int iCompare = Float.compare(qc7VarH.a, qc7VarH2.a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(qc7VarH.b, qc7VarH2.b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(qc7VarH.d, qc7VarH2.d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(qc7VarH.c, qc7VarH2.c);
            case 2:
                p74 p74Var = (p74) obj;
                p74 p74Var2 = (p74) obj2;
                int iS0 = tt3.s0(p74Var2.t0, p74Var.t0);
                return iS0 != 0 ? iS0 : tt3.s0(p74Var.hashCode(), p74Var2.hashCode());
            case 3:
                qc7 qc7VarH3 = ((qw7) obj).h();
                qc7 qc7VarH4 = ((qw7) obj2).h();
                int iCompare4 = Float.compare(qc7VarH4.c, qc7VarH3.c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(qc7VarH3.b, qc7VarH4.b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(qc7VarH3.d, qc7VarH4.d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(qc7VarH4.a, qc7VarH3.a);
            case 4:
                g76 g76Var = (g76) obj;
                g76 g76Var2 = (g76) obj2;
                int iCompare7 = Float.compare(((qc7) g76Var.X).b, ((qc7) g76Var2.X).b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((qc7) g76Var.X).d, ((qc7) g76Var2.X).d);
            case 5:
                return Long.valueOf(((t80) obj2).b).compareTo(Long.valueOf(((t80) obj).b));
            case 6:
                qp5 qp5Var = (qp5) obj;
                qp5 qp5Var2 = (qp5) obj2;
                return Integer.valueOf((qp5Var.b * 60) + qp5Var.c).compareTo(Integer.valueOf((qp5Var2.b * 60) + qp5Var2.c));
            case 7:
                String str = ((fk6) obj).b;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((fk6) obj2).b.toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 8:
                return Long.valueOf(((File) obj).lastModified()).compareTo(Long.valueOf(((File) obj2).lastModified()));
            case 9:
                return Integer.valueOf(((bp) obj).b).compareTo(Integer.valueOf(((bp) obj2).b));
            case DictionaryEntry.BASE_FORM /* 10 */:
                return Integer.valueOf(((bp) obj).b).compareTo(Integer.valueOf(((bp) obj2).b));
            case DictionaryEntry.READING /* 11 */:
                return eh9.d0((Float) ((Map.Entry) obj2).getValue(), (Float) ((Map.Entry) obj).getValue());
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return eh9.d0((Comparable) ((g76) obj2).Y, (Comparable) ((g76) obj).Y);
            case 13:
                return eh9.d0((Float) ((Map.Entry) obj2).getValue(), (Float) ((Map.Entry) obj).getValue());
            case 14:
                Long l = ((xb8) obj).l;
                Long lValueOf = Long.valueOf(l != null ? l.longValue() : 0L);
                Long l2 = ((xb8) obj2).l;
                return lValueOf.compareTo(Long.valueOf(l2 != null ? l2.longValue() : 0L));
            case 15:
                String str2 = ((xb8) obj).b;
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str2.toLowerCase(locale2);
                lowerCase3.getClass();
                String lowerCase4 = ((xb8) obj2).b.toLowerCase(locale2);
                lowerCase4.getClass();
                return lowerCase3.compareTo(lowerCase4);
            case 16:
                return Long.valueOf(((xb8) obj).n).compareTo(Long.valueOf(((xb8) obj2).n));
            case 17:
                String str3 = ((u20) obj).a;
                Locale locale3 = Locale.ROOT;
                String lowerCase5 = str3.toLowerCase(locale3);
                lowerCase5.getClass();
                String lowerCase6 = ((u20) obj2).a.toLowerCase(locale3);
                lowerCase6.getClass();
                return lowerCase5.compareTo(lowerCase6);
            case 18:
                return Long.valueOf(((yp4) obj).b).compareTo(Long.valueOf(((yp4) obj2).b));
            case 19:
                return Long.valueOf(((pz0) obj).a).compareTo(Long.valueOf(((pz0) obj2).a));
            case 20:
                return Long.valueOf(((z01) obj).a).compareTo(Long.valueOf(((z01) obj2).a));
            case 21:
                return Long.valueOf(((pz0) obj).a).compareTo(Long.valueOf(((pz0) obj2).a));
            case 22:
                return Long.valueOf(((File) obj).lastModified()).compareTo(Long.valueOf(((File) obj2).lastModified()));
            case 23:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                str4.getClass();
                str5.getClass();
                int iMin2 = Math.min(str4.length(), str5.length());
                int i7 = 4;
                while (true) {
                    if (i7 >= iMin2) {
                        int length3 = str4.length();
                        int length4 = str5.length();
                        if (length3 == length4) {
                            return 0;
                        }
                        if (length3 < length4) {
                            return -1;
                        }
                    } else {
                        char cCharAt = str4.charAt(i7);
                        char cCharAt2 = str5.charAt(i7);
                        if (cCharAt == cCharAt2) {
                            i7++;
                        } else if (tt3.s0(cCharAt, cCharAt2) < 0) {
                            return -1;
                        }
                    }
                }
                return 1;
            case 24:
                return eh9.d0(h51.a((h34) obj), h51.a((h34) obj2));
            case 25:
                return ((q81) obj2).b() - ((q81) obj).b();
            case 26:
                return Long.valueOf(((vo1) obj2).k).compareTo(Long.valueOf(((vo1) obj).k));
            case 27:
                co1 co1Var = (co1) obj;
                Integer numValueOf = Integer.valueOf(co1Var.c ? 2 : co1Var.b ? 0 : 1);
                co1 co1Var2 = (co1) obj2;
                if (co1Var2.c) {
                    i = 2;
                } else if (co1Var2.b) {
                    i = 0;
                }
                return numValueOf.compareTo(Integer.valueOf(i));
            case 28:
                File file = (File) obj2;
                file.getClass();
                Long lValueOf2 = Long.valueOf(mj7.P0(file));
                File file2 = (File) obj;
                file2.getClass();
                return lValueOf2.compareTo(Long.valueOf(mj7.P0(file2)));
            default:
                return eh9.d0((String) ((g76) obj).X, (String) ((g76) obj2).X);
        }
    }
}

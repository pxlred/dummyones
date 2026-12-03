package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class fq1 {
    public static final List a = r55.Z("title", "judul", "track", "song", "lagu");
    public static final List b = r55.Z("artist", "artis", "penyanyi", "performer");
    public static final List c = r55.Z("video id", "videoid", "youtube id", "youtube video id", "youtube url", "url", "link", "tautan");

    public static gq1 a(hq1 hq1Var) {
        int i;
        List list = hq1Var.b;
        int i2 = hq1Var.a;
        Object obj = null;
        if (i2 == 0) {
            return new gq1(0, 0, null, false);
        }
        Iterable iterable = (Iterable) i81.J0(list);
        ArrayList arrayList = new ArrayList(j81.r0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            String strReplace = lowerCase.replace('_', ' ');
            strReplace.getClass();
            String strReplace2 = strReplace.replace('-', ' ');
            strReplace2.getClass();
            Pattern patternCompile = Pattern.compile("\\s+");
            patternCompile.getClass();
            String strReplaceAll = patternCompile.matcher(strReplace2).replaceAll(" ");
            strReplaceAll.getClass();
            arrayList.add(rp8.D0(strReplaceAll).toString());
        }
        HashSet hashSet = new HashSet();
        List list2 = c;
        Integer numC = c(arrayList, hashSet, list2);
        List list3 = a;
        Integer numC2 = c(arrayList, hashSet, list3);
        List list4 = b;
        Integer numC3 = c(arrayList, hashSet, list4);
        if (numC == null) {
            numC = b(arrayList, hashSet, list2, false);
        }
        if (numC2 == null) {
            numC2 = b(arrayList, hashSet, list3, true);
        }
        if (numC3 == null) {
            numC3 = b(arrayList, hashSet, list4, true);
        }
        boolean z = (numC == null && numC2 == null && numC3 == null) ? false : true;
        if (numC == null) {
            List<List> listF0 = list.size() > 1 ? i81.F0(list, 1) : list;
            Iterator it2 = v62.n0(0, i2).iterator();
            while (true) {
                os3 os3Var = (os3) it2;
                if (!os3Var.Z) {
                    break;
                }
                Object next = os3Var.next();
                int iIntValue = ((Number) next).intValue();
                if (numC2 == null || iIntValue != numC2.intValue()) {
                    if (numC3 == null || iIntValue != numC3.intValue()) {
                        if (!listF0.isEmpty()) {
                            if (listF0.isEmpty()) {
                                i = 0;
                            } else {
                                i = 0;
                                for (List list5 : listF0) {
                                    gd7 gd7Var = tr9.a;
                                    if (tr9.a((String) i81.M0(iIntValue, list5)) != null && (i = i + 1) < 0) {
                                        r55.k0();
                                        throw null;
                                    }
                                }
                            }
                            if (i >= listF0.size() * 0.8d) {
                                obj = next;
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            numC = (Integer) obj;
        }
        int iIntValue2 = numC2 != null ? numC2.intValue() : (i2 <= 1 || (numC3 != null && numC3.intValue() == 1)) ? 0 : 1;
        return new gq1(numC3 != null ? numC3.intValue() : (iIntValue2 == 0 && i2 > 1) ? 1 : 0, iIntValue2, numC, z || ((List) i81.J0(list)).size() > 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0008, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Integer b(ArrayList arrayList, HashSet hashSet, List list, boolean z) {
        Object next;
        Iterator it = r55.Q(arrayList).iterator();
        while (true) {
            os3 os3Var = (os3) it;
            if (!os3Var.Z) {
                next = null;
                break;
            }
            next = os3Var.next();
            int iIntValue = ((Number) next).intValue();
            String str = (String) arrayList.get(iIntValue);
            if (!hashSet.contains(Integer.valueOf(iIntValue)) && (list == null || !list.isEmpty())) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (rp8.R(str, (String) it2.next(), false)) {
                        if (!z || (!rp8.R(str, "uri", false) && !zp8.F(str, " id", false) && !rp8.R(str, "url", false))) {
                            break;
                        }
                    }
                }
            }
        }
        Integer num = (Integer) next;
        if (num == null) {
            return null;
        }
        hashSet.add(Integer.valueOf(num.intValue()));
        return num;
    }

    public static final Integer c(ArrayList arrayList, HashSet hashSet, List list) {
        Object next;
        Iterator it = r55.Q(arrayList).iterator();
        while (true) {
            os3 os3Var = (os3) it;
            if (!os3Var.Z) {
                next = null;
                break;
            }
            next = os3Var.next();
            int iIntValue = ((Number) next).intValue();
            if (!hashSet.contains(Integer.valueOf(iIntValue)) && list.contains(arrayList.get(iIntValue))) {
                break;
            }
        }
        Integer num = (Integer) next;
        if (num == null) {
            return null;
        }
        hashSet.add(Integer.valueOf(num.intValue()));
        return num;
    }
}

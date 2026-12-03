package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sp7 implements Comparator {
    public final /* synthetic */ byte X;

    public /* synthetic */ sp7(byte b) {
        this.X = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.X) {
            case 0:
                tp7 tp7Var = (tp7) obj;
                tp7 tp7Var2 = (tp7) obj2;
                tp7Var.getClass();
                tp7Var2.getClass();
                return Double.valueOf(tp7Var2.b).compareTo(Double.valueOf(tp7Var.b));
            case 1:
                List list = bh3.a;
                return Integer.valueOf(bh3.a(((xz7) obj).a)).compareTo(Integer.valueOf(bh3.a(((xz7) obj2).a)));
            case 2:
                return eh9.d0((Comparable) ((g76) obj2).Y, (Comparable) ((g76) obj).Y);
            case 3:
                return Integer.valueOf(((int[]) obj2)[3]).compareTo(Integer.valueOf(((int[]) obj)[3]));
            case 4:
                return Integer.valueOf(((r48) obj).a).compareTo(Integer.valueOf(((r48) obj2).a));
            case 5:
                return Long.valueOf(((xb8) obj).n).compareTo(Long.valueOf(((xb8) obj2).n));
            case 6:
                return Integer.valueOf(((ml8) obj2).d).compareTo(Integer.valueOf(((ml8) obj).d));
            case 7:
                Iterator it = ((ir0) obj).b.iterator();
                if (it.hasNext()) {
                    rn8 rn8Var = (rn8) it.next();
                    List list2 = sn8.s0;
                    js5 js5Var = rn8Var.i;
                    list2.getClass();
                    Integer numValueOf = Integer.valueOf(list2.indexOf(js5Var));
                    while (it.hasNext()) {
                        rn8 rn8Var2 = (rn8) it.next();
                        List list3 = sn8.s0;
                        js5 js5Var2 = rn8Var2.i;
                        list3.getClass();
                        Integer numValueOf2 = Integer.valueOf(list3.indexOf(js5Var2));
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                    Iterator it2 = ((ir0) obj2).b.iterator();
                    if (it2.hasNext()) {
                        rn8 rn8Var3 = (rn8) it2.next();
                        List list4 = sn8.s0;
                        js5 js5Var3 = rn8Var3.i;
                        list4.getClass();
                        Integer numValueOf3 = Integer.valueOf(list4.indexOf(js5Var3));
                        while (it2.hasNext()) {
                            rn8 rn8Var4 = (rn8) it2.next();
                            List list5 = sn8.s0;
                            js5 js5Var4 = rn8Var4.i;
                            list5.getClass();
                            Integer numValueOf4 = Integer.valueOf(list5.indexOf(js5Var4));
                            if (numValueOf3.compareTo(numValueOf4) < 0) {
                                numValueOf3 = numValueOf4;
                            }
                        }
                        return numValueOf.compareTo(numValueOf3);
                    }
                }
                ju1.p();
                return 0;
            case 8:
                Iterator it3 = ((ir0) obj).b.iterator();
                if (it3.hasNext()) {
                    Integer numValueOf5 = Integer.valueOf(sn8.u0.indexOf(new nn8(((rn8) it3.next()).c)));
                    while (it3.hasNext()) {
                        Integer numValueOf6 = Integer.valueOf(sn8.u0.indexOf(new nn8(((rn8) it3.next()).c)));
                        if (numValueOf5.compareTo(numValueOf6) < 0) {
                            numValueOf5 = numValueOf6;
                        }
                    }
                    Iterator it4 = ((ir0) obj2).b.iterator();
                    if (it4.hasNext()) {
                        Integer numValueOf7 = Integer.valueOf(sn8.u0.indexOf(new nn8(((rn8) it4.next()).c)));
                        while (it4.hasNext()) {
                            Integer numValueOf8 = Integer.valueOf(sn8.u0.indexOf(new nn8(((rn8) it4.next()).c)));
                            if (numValueOf7.compareTo(numValueOf8) < 0) {
                                numValueOf7 = numValueOf8;
                            }
                        }
                        return numValueOf5.compareTo(numValueOf7);
                    }
                }
                ju1.p();
                return 0;
            case 9:
                return Integer.valueOf(((sq9) obj2).d).compareTo(Integer.valueOf(((sq9) obj).d));
            case DictionaryEntry.BASE_FORM /* 10 */:
                return Integer.valueOf(((jz) obj2).c).compareTo(Integer.valueOf(((jz) obj).c));
            case DictionaryEntry.READING /* 11 */:
                return Integer.valueOf(((jm6) obj).b).compareTo(Integer.valueOf(((jm6) obj2).b));
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return eh9.d0(((nx8) obj).a, ((nx8) obj2).a);
            case 13:
                return eh9.d0(((px8) obj).a, ((px8) obj2).a);
            case 14:
                return Double.valueOf(((dz8) obj2).c).compareTo(Double.valueOf(((dz8) obj).c));
            case 15:
                return eh9.d0((Comparable) ((Map.Entry) obj2).getValue(), (Comparable) ((Map.Entry) obj).getValue());
            case 16:
                return eh9.d0(((h19) obj).a, ((h19) obj2).a);
            case 17:
                return eh9.d0(((e19) obj).a, ((e19) obj2).a);
            case 18:
                return Double.valueOf(((i19) obj2).e).compareTo(Double.valueOf(((i19) obj).e));
            case 19:
                return Integer.valueOf(((j19) obj2).b.size()).compareTo(Integer.valueOf(((j19) obj).b.size()));
            case 20:
                String str = (String) ((g76) obj).Y;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((String) ((g76) obj2).Y).toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 21:
                return Integer.valueOf(((kd6) obj).a).compareTo(Integer.valueOf(((kd6) obj2).a));
            case 22:
                return Long.valueOf(((File) obj2).lastModified()).compareTo(Long.valueOf(((File) obj).lastModified()));
            case 23:
                return Integer.valueOf(((hs9) obj2).b).compareTo(Integer.valueOf(((hs9) obj).b));
            case 24:
                return z4a.a((String) obj).compareTo(z4a.a((String) obj2));
            default:
                return eh9.d0(((y5a) obj).a, ((y5a) obj2).a);
        }
    }
}

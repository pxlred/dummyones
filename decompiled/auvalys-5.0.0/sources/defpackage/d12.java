package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d12 implements Comparator {
    public final /* synthetic */ byte X;

    public /* synthetic */ d12(byte b) {
        this.X = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long j = 0;
        switch (this.X) {
            case 0:
                p74 p74Var = (p74) obj;
                p74 p74Var2 = (p74) obj2;
                int iS0 = tt3.s0(p74Var.t0, p74Var2.t0);
                return iS0 != 0 ? iS0 : tt3.s0(p74Var.hashCode(), p74Var2.hashCode());
            case 1:
                return eh9.d0((Long) ((Map.Entry) obj2).getValue(), (Long) ((Map.Entry) obj).getValue());
            case 2:
                return eh9.d0(((n52) obj).a, ((n52) obj2).a);
            case 3:
                return eh9.d0((Long) ((Map.Entry) obj2).getValue(), (Long) ((Map.Entry) obj).getValue());
            case 4:
                return eh9.d0((Double) ((g76) obj2).X, (Double) ((g76) obj).X);
            case 5:
                oo6 oo6Var = (oo6) obj;
                Integer numValueOf = Integer.valueOf(oo6Var.d ? 0 : oo6Var.b ? 2 : 1);
                oo6 oo6Var2 = (oo6) obj2;
                if (oo6Var2.d) {
                    i = 0;
                } else if (!oo6Var2.b) {
                    i = 1;
                }
                return numValueOf.compareTo(Integer.valueOf(i));
            case 6:
                oo6 oo6Var3 = (oo6) obj;
                oo6 oo6Var4 = (oo6) obj2;
                return Integer.valueOf(oo6Var3.d ? 2 : oo6Var3.b ? 0 : 1).compareTo(Integer.valueOf(oo6Var4.d ? 2 : oo6Var4.b ? 0 : 1));
            case 7:
                String str = ((xb8) obj).b;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((xb8) obj2).b.toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 8:
                return eh9.d0(((xb8) obj2).l, ((xb8) obj).l);
            case 9:
                return eh9.d0((Float) ((Map.Entry) obj2).getValue(), (Float) ((Map.Entry) obj).getValue());
            case DictionaryEntry.BASE_FORM /* 10 */:
                return Long.valueOf(((gk6) obj).a.h).compareTo(Long.valueOf(((gk6) obj2).a.h));
            case DictionaryEntry.READING /* 11 */:
                return Integer.valueOf(((gk6) obj).b).compareTo(Integer.valueOf(((gk6) obj2).b));
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return Long.valueOf(((gk6) obj).a.i).compareTo(Long.valueOf(((gk6) obj2).a.i));
            case 13:
                return Long.valueOf(((ec) obj).k).compareTo(Long.valueOf(((ec) obj2).k));
            case 14:
                Integer num = ((ec) obj).e;
                if (num == null) {
                    num = num;
                }
                Integer num2 = ((ec) obj2).e;
                return num.compareTo(num2 != null ? num2 : 0);
            case 15:
                return Integer.valueOf(((ec) obj).f).compareTo(Integer.valueOf(((ec) obj2).f));
            case 16:
                return Long.valueOf(((ec) obj).g).compareTo(Long.valueOf(((ec) obj2).g));
            case 17:
                return Long.valueOf(((ec) obj).h).compareTo(Long.valueOf(((ec) obj2).h));
            case 18:
                zc4 zc4Var = (zc4) obj;
                Long lValueOf = Long.valueOf(zc4Var instanceof ec ? ((ec) zc4Var).k : zc4Var instanceof cu ? ((cu) zc4Var).g : 0L);
                zc4 zc4Var2 = (zc4) obj2;
                if (zc4Var2 instanceof ec) {
                    j = ((ec) zc4Var2).k;
                } else if (zc4Var2 instanceof cu) {
                    j = ((cu) zc4Var2).g;
                }
                return lValueOf.compareTo(Long.valueOf(j));
            case 19:
                zc4 zc4Var3 = (zc4) obj;
                Long lValueOf2 = Long.valueOf(zc4Var3 instanceof ec ? ((ec) zc4Var3).l : zc4Var3 instanceof cu ? ((cu) zc4Var3).h : 0L);
                zc4 zc4Var4 = (zc4) obj2;
                if (zc4Var4 instanceof ec) {
                    j = ((ec) zc4Var4).l;
                } else if (zc4Var4 instanceof cu) {
                    j = ((cu) zc4Var4).h;
                }
                return lValueOf2.compareTo(Long.valueOf(j));
            case 20:
                return Long.valueOf(((cu) obj).g).compareTo(Long.valueOf(((cu) obj2).g));
            case 21:
                return Integer.valueOf(((cu) obj).d).compareTo(Integer.valueOf(((cu) obj2).d));
            case 22:
                return Long.valueOf(((cu) obj).e).compareTo(Long.valueOf(((cu) obj2).e));
            case 23:
                return Float.valueOf(((qh4) obj).a.I()).compareTo(Float.valueOf(((qh4) obj2).a.I()));
            case 24:
                return Long.valueOf(((yp4) obj).b).compareTo(Long.valueOf(((yp4) obj2).b));
            case 25:
                return Long.valueOf(((ok6) obj).d).compareTo(Long.valueOf(((ok6) obj2).d));
            case 26:
                return Long.valueOf(((ok6) obj).a.n).compareTo(Long.valueOf(((ok6) obj2).a.n));
            case 27:
                return Integer.valueOf(((ok6) obj).b).compareTo(Integer.valueOf(((ok6) obj2).b));
            case 28:
                return Integer.valueOf(((ay4) obj).a).compareTo(Integer.valueOf(((ay4) obj2).a));
            default:
                return Long.valueOf(((k05) obj).b).compareTo(Long.valueOf(((k05) obj2).b));
        }
    }
}

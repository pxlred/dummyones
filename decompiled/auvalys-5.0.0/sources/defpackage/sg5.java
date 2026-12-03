package defpackage;

import android.util.Size;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sg5 implements Comparator {
    public final /* synthetic */ byte X;

    public /* synthetic */ sg5(byte b) {
        this.X = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0294  */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3 = 0;
        switch (this.X) {
            case 0:
                String str = ((xb8) obj).b;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((xb8) obj2).b.toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 1:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.valueOf(size.getWidth() * size.getHeight()).compareTo(Long.valueOf(size2.getWidth() * size2.getHeight()));
            case 2:
                return Long.valueOf(((File) obj).lastModified()).compareTo(Long.valueOf(((File) obj2).lastModified()));
            case 3:
                Long l = ((xb8) obj).l;
                if (l == null) {
                    l = l;
                }
                Long l2 = ((xb8) obj2).l;
                return l.compareTo(l2 != null ? l2 : 0L);
            case 4:
                return Long.valueOf(((ea9) obj).a).compareTo(Long.valueOf(((ea9) obj2).a));
            case 5:
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                key.getClass();
                if (rp8.R((CharSequence) key, "multi", false)) {
                    i = 0;
                } else {
                    Object key2 = entry.getKey();
                    key2.getClass();
                    if (!rp8.R((CharSequence) key2, "elrc", false)) {
                        Object key3 = entry.getKey();
                        key3.getClass();
                        i = rp8.R((CharSequence) key3, "enhanced", false) ? 1 : 2;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                Map.Entry entry2 = (Map.Entry) obj2;
                Object key4 = entry2.getKey();
                key4.getClass();
                if (!rp8.R((CharSequence) key4, "multi", false)) {
                    Object key5 = entry2.getKey();
                    key5.getClass();
                    if (!rp8.R((CharSequence) key5, "elrc", false)) {
                        Object key6 = entry2.getKey();
                        key6.getClass();
                        i3 = rp8.R((CharSequence) key6, "enhanced", false) ? 1 : 2;
                    }
                }
                return numValueOf.compareTo(Integer.valueOf(i3));
            case 6:
                return Float.valueOf(((la3) obj2).c).compareTo(Float.valueOf(((la3) obj).c));
            case 7:
                f95 f95Var = (f95) obj;
                String str2 = f95Var.a;
                str2.getClass();
                if (!zp8.N(str2, "c2.android.", false)) {
                    String str3 = f95Var.a;
                    str3.getClass();
                    i2 = zp8.N(str3, "OMX.google.", false) ? 0 : 1;
                }
                Integer numValueOf2 = Integer.valueOf(i2);
                f95 f95Var2 = (f95) obj2;
                String str4 = f95Var2.a;
                str4.getClass();
                if (!zp8.N(str4, "c2.android.", false)) {
                    String str5 = f95Var2.a;
                    str5.getClass();
                    if (!zp8.N(str5, "OMX.google.", false)) {
                        i3 = 1;
                    }
                }
                return numValueOf2.compareTo(Integer.valueOf(i3));
            case 8:
                return Integer.valueOf(!((f95) obj).h ? 1 : 0).compareTo(Integer.valueOf(!((f95) obj2).h ? 1 : 0));
            case 9:
                return Long.valueOf(((fk6) obj).h).compareTo(Long.valueOf(((fk6) obj2).h));
            case DictionaryEntry.BASE_FORM /* 10 */:
                return Long.valueOf(((fk6) obj).i).compareTo(Long.valueOf(((fk6) obj2).i));
            case DictionaryEntry.READING /* 11 */:
                return Float.valueOf(((zq6) obj2).c).compareTo(Float.valueOf(((zq6) obj).c));
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return Integer.valueOf(((qz8) obj2).f).compareTo(Integer.valueOf(((qz8) obj).f));
            case 13:
                return Long.valueOf(((cy6) obj2).f).compareTo(Long.valueOf(((cy6) obj).f));
            case 14:
                return eh9.d0((Long) ((Map.Entry) obj2).getValue(), (Long) ((Map.Entry) obj).getValue());
            case 15:
                return eh9.d0((t17) obj, (t17) obj2);
            case 16:
                return Long.valueOf(((e67) obj2).f).compareTo(Long.valueOf(((e67) obj).f));
            case 17:
                return Long.valueOf(((d67) obj2).f).compareTo(Long.valueOf(((d67) obj).f));
            case 18:
                return Long.valueOf(((d67) obj2).f).compareTo(Long.valueOf(((d67) obj).f));
            case 19:
                ((wy5) obj2).getClass();
                Integer num = 2;
                ((wy5) obj).getClass();
                return num.compareTo(num);
            case 20:
                obj2.getClass();
                throw new ClassCastException();
            case 21:
                return eh9.d0((Comparable) ((Map.Entry) obj).getValue(), (Comparable) ((Map.Entry) obj2).getValue());
            case 22:
                return Long.valueOf(((r97) obj).b).compareTo(Long.valueOf(((r97) obj2).b));
            case 23:
                return eh9.d0((Comparable) ((Map.Entry) obj).getValue(), (Comparable) ((Map.Entry) obj2).getValue());
            case 24:
                return Long.valueOf(((o87) ((Map.Entry) obj2).getValue()).a).compareTo(Long.valueOf(((o87) ((Map.Entry) obj).getValue()).a));
            case 25:
                return eh9.d0((Comparable) ((Map.Entry) obj2).getValue(), (Comparable) ((Map.Entry) obj).getValue());
            case 26:
                return Float.valueOf(((q97) obj2).g).compareTo(Float.valueOf(((q97) obj).g));
            case 27:
                return eh9.d0(((File) obj2).getName(), ((File) obj).getName());
            case 28:
                return eh9.d0((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            default:
                return eh9.d0((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
        }
    }
}

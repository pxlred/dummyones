package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class g71 {
    public static final ArrayList a;
    public static final LinkedHashMap b;
    public static final LinkedHashMap c;

    static {
        dg2 dg2Var = d64.r0;
        ArrayList arrayList = new ArrayList(j81.r0(dg2Var, 10));
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (u1Var.hasNext()) {
            arrayList.add(d((d64) u1Var.next()));
        }
        a = arrayList;
        dg2 dg2Var2 = bm5.k0;
        ArrayList arrayList2 = new ArrayList(j81.r0(dg2Var2, 10));
        u1 u1Var2 = new u1(dg2Var2, (byte) 0);
        while (u1Var2.hasNext()) {
            arrayList2.add(b((bm5) u1Var2.next()));
        }
        int iG0 = r65.g0(j81.r0(dg2Var, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
        u1 u1Var3 = new u1(dg2Var, (byte) 0);
        while (u1Var3.hasNext()) {
            Object next = u1Var3.next();
            linkedHashMap.put(d((d64) next), next);
        }
        b = linkedHashMap;
        int iG02 = r65.g0(j81.r0(dg2Var2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iG02 >= 16 ? iG02 : 16);
        u1 u1Var4 = new u1(dg2Var2, (byte) 0);
        while (u1Var4.hasNext()) {
            Object next2 = u1Var4.next();
            linkedHashMap2.put(b((bm5) next2), next2);
        }
        c = linkedHashMap2;
    }

    public static bm5 a(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = rp8.D0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return (bm5) c.get(lowerCase);
    }

    public static String b(bm5 bm5Var) {
        bm5Var.getClass();
        int iOrdinal = bm5Var.ordinal();
        if (iOrdinal == 0) {
            return "slowed";
        }
        if (iOrdinal == 1) {
            return "party";
        }
        if (iOrdinal == 2) {
            return "lively";
        }
        if (iOrdinal == 3) {
            return "calm";
        }
        k91.d();
        return null;
    }

    public static d64 c(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = rp8.D0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return (d64) b.get(lowerCase);
    }

    public static String d(d64 d64Var) {
        d64Var.getClass();
        switch (d64Var.ordinal()) {
            case 0:
                return "jv";
            case 1:
                return "su";
            case 2:
                return "id";
            case 3:
                return "en";
            case 4:
                return "ko";
            case 5:
                return "ja";
            case 6:
                return "zh";
            case 7:
                return "ar";
            case 8:
                return "hi";
            case 9:
                return "th";
            case DictionaryEntry.BASE_FORM /* 10 */:
                return "es";
            default:
                k91.d();
                return null;
        }
    }
}

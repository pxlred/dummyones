package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ap3 {
    public static final zo3 a = new zo3(a("अa आaa इi ईee उu ऊoo ऋri एe ऐai ओo औau ऑo"), a("ाaa िi ीee ुu ूoo ृri ेe ैai ोo ौau ॅe ॉo"), a("कk खkh गg घgh ङng चch छchh जj झjh ञny टt ठth डd ढdh णn तt थth दd धdh नn पp फph बb भbh मm यy रr लl वv शsh षsh सs हh ळl"), 2381, 2364, a("कq खkh गgh जz डr ढrh फf"), rt.i1(new Character[]{2306, 2305}), 2307, null);
    public static final zo3 b = new zo3(a("ਅa ਆaa ਇi ਈee ਉu ਊoo ਏe ਐai ਓo ਔau"), a("ਾaa ਿi ੀee ੁu ੂoo ੇe ੈai ੋo ੌau"), a("ਕk ਖkh ਗg ਘgh ਙng ਚch ਛchh ਜj ਝjh ਞny ਟt ਠth ਡd ਢdh ਣn ਤt ਥth ਦd ਧdh ਨn ਪp ਫph ਬb ਭbh ਮm ਯy ਰr ਲl ਵv ੜr ਸs ਹh ਸ਼sh ਖ਼kh ਗ਼gh ਜ਼z ਫ਼f ਲ਼l"), 2637, 2620, a("ਸsh ਖkh ਗgh ਜz ਫf ਲl"), rt.i1(new Character[]{2672, 2562}), 2563, 2673);

    public static LinkedHashMap a(String str) {
        List listR0 = rp8.r0(str, new char[]{' '});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        int iG0 = r65.g0(j81.r0(arrayList, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            String str2 = (String) obj2;
            linkedHashMap.put(Character.valueOf(str2.charAt(0)), str2.substring(1));
        }
        return linkedHashMap;
    }

    public static String b(String str, zo3 zo3Var) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        boolean z = false;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            LinkedHashMap linkedHashMap = zo3Var.c;
            Set set = zo3Var.g;
            char c = zo3Var.d;
            char c2 = zo3Var.e;
            LinkedHashMap linkedHashMap2 = zo3Var.a;
            LinkedHashMap linkedHashMap3 = zo3Var.b;
            String str2 = (String) linkedHashMap.get(Character.valueOf(cCharAt));
            if (str2 != null) {
                int i2 = i + 1;
                Character chY = rp8.Y(i2, str);
                if (chY != null && chY.charValue() == c2) {
                    String str3 = (String) zo3Var.f.get(Character.valueOf(cCharAt));
                    if (str3 != null) {
                        str2 = str3;
                    }
                    i2 = i + 2;
                }
                if (z) {
                    sb.append(rp8.A0(1, str2));
                    z = false;
                }
                sb.append(str2);
                Character chY2 = rp8.Y(i2, str);
                if (chY2 != null && chY2.charValue() == c) {
                    i2++;
                    i = i2;
                } else if (chY2 == null || !linkedHashMap3.containsKey(chY2)) {
                    if ((chY2 != null && (zo3Var.c.containsKey(chY2) || linkedHashMap2.containsKey(chY2) || set.contains(chY2))) || sb.length() <= str2.length()) {
                        sb.append('a');
                    }
                    i = i2;
                } else {
                    sb.append((String) q65.h0(chY2, linkedHashMap3));
                    i2++;
                    i = i2;
                }
            } else {
                if (linkedHashMap2.containsKey(Character.valueOf(cCharAt))) {
                    sb.append((String) q65.h0(Character.valueOf(cCharAt), linkedHashMap2));
                } else if (linkedHashMap3.containsKey(Character.valueOf(cCharAt))) {
                    sb.append((String) q65.h0(Character.valueOf(cCharAt), linkedHashMap3));
                } else if (set.contains(Character.valueOf(cCharAt))) {
                    sb.append('n');
                } else if (cCharAt == zo3Var.h) {
                    sb.append('h');
                } else {
                    Character ch = zo3Var.i;
                    if (ch != null && cCharAt == ch.charValue()) {
                        z = true;
                    } else if (cCharAt != c && cCharAt != c2) {
                        if (cCharAt == 2404) {
                            sb.append('.');
                        } else {
                            sb.append(cCharAt);
                        }
                    }
                }
                i++;
            }
        }
        return sb.toString();
    }
}

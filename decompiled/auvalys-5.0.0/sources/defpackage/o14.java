package defpackage;

import com.atilika.kuromoji.ipadic.Tokenizer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o14 {
    public static final o14 a = new o14();
    public static volatile Tokenizer b;
    public static volatile boolean c;
    public static final LinkedHashMap d;
    public static final Map e;

    static {
        List<String> listR0 = rp8.r0("アa イi ウu エe オo カka キki クku ケke コko ガga ギgi グgu ゲge ゴgo サsa シshi スsu セse ソso ザza ジji ズzu ゼze ゾzo タta チchi ツtsu テte トto ダda ヂji ヅzu デde ドdo ナna ニni ヌnu ネne ノno ハha ヒhi フfu ヘhe ホho バba ビbi ブbu ベbe ボbo パpa ピpi プpu ペpe ポpo マma ミmi ムmu メme モmo ヤya ユyu ヨyo ラra リri ルru レre ロro ワwa ヰwi ヱwe ヲo ンn ヴvu ァa ィi ゥu ェe ォo ャya ュyu ョyo ヮwa ヵka ヶke", new char[]{' '});
        int iG0 = r65.g0(j81.r0(listR0, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
        for (String str : listR0) {
            linkedHashMap.put(Character.valueOf(str.charAt(0)), str.substring(1));
        }
        d = linkedHashMap;
        e = q65.i0(new g76((char) 12289, ","), new g76((char) 12290, "."), new g76((char) 65281, "!"), new g76((char) 65311, "?"), new g76((char) 12300, "\""), new g76((char) 12301, "\""), new g76((char) 12302, "\""), new g76((char) 12303, "\""), new g76((char) 12539, " "), new g76((char) 65374, "~"), new g76((char) 12288, " "));
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str) {
        String strU;
        String strM;
        str.getClass();
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (12353 <= cCharAt && cCharAt < 12439) {
                cCharAt = (char) (cCharAt + '`');
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        int i2 = 0;
        boolean z = false;
        while (i2 < string.length()) {
            char cCharAt2 = string.charAt(i2);
            if (cCharAt2 == 12483) {
                z = true;
            } else if (cCharAt2 != 12540) {
                Character chValueOf = Character.valueOf(cCharAt2);
                Map map = e;
                if (map.containsKey(chValueOf)) {
                    sb2.append((String) q65.h0(Character.valueOf(cCharAt2), map));
                } else {
                    Character chValueOf2 = Character.valueOf(cCharAt2);
                    LinkedHashMap linkedHashMap = d;
                    if (linkedHashMap.containsKey(chValueOf2)) {
                        String str2 = (String) q65.h0(Character.valueOf(cCharAt2), linkedHashMap);
                        int i3 = i2 + 1;
                        Character chY = rp8.Y(i3, string);
                        if ((chY != null && chY.charValue() == 12515) || ((chY != null && chY.charValue() == 12517) || (chY != null && chY.charValue() == 12519))) {
                            String str3 = (String) q65.h0(chY, linkedHashMap);
                            strM = (tt3.o0(str2, "shi") || tt3.o0(str2, "chi") || tt3.o0(str2, "ji")) ? rp8.U(1, str2).concat(rp8.T(1, str3)) : zp8.F(str2, "i", false) ? u06.m(rp8.U(1, str2), str3) : u06.m(str2, str3);
                        } else {
                            if (chY != null && rp8.S("ァィゥェォ", chY.charValue()) && !rp8.S("ァィゥェォャュョ", cCharAt2)) {
                                String str4 = (String) q65.h0(chY, linkedHashMap);
                                if (cCharAt2 == 12454) {
                                    strU = "w";
                                } else if (cCharAt2 != 12532) {
                                    switch (cCharAt2) {
                                        case 12486:
                                        case 12487:
                                        case 12488:
                                        case 12489:
                                            strU = rp8.U(1, str2);
                                            break;
                                        default:
                                            strU = rp8.U(1, str2);
                                            break;
                                    }
                                } else {
                                    strU = "v";
                                }
                                strM = u06.m(strU, str4);
                            }
                            if (z) {
                                sb2.append(zp8.N(str2, "ch", false) ? "t" : rp8.A0(1, str2));
                                z = false;
                            }
                            sb2.append(str2);
                        }
                        str2 = strM;
                        i2 = i3;
                        if (z) {
                        }
                        sb2.append(str2);
                    } else {
                        sb2.append(cCharAt2);
                        z = false;
                    }
                }
            }
            i2++;
        }
        return sb2.toString();
    }
}

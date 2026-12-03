package defpackage;

import android.graphics.Color;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class y81 {
    public static final Pattern a = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    public static final Pattern b = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    public static final Pattern c = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");
    public static final HashMap d;

    static {
        HashMap map = new HashMap();
        d = map;
        fo0.u(-984833, map, "aliceblue", -332841, "antiquewhite");
        map.put("aqua", -16711681);
        map.put("aquamarine", -8388652);
        fo0.u(-983041, map, "azure", -657956, "beige");
        fo0.u(-6972, map, "bisque", -16777216, "black");
        fo0.u(-5171, map, "blanchedalmond", -16776961, "blue");
        fo0.u(-7722014, map, "blueviolet", -5952982, "brown");
        fo0.u(-2180985, map, "burlywood", -10510688, "cadetblue");
        fo0.u(-8388864, map, "chartreuse", -2987746, "chocolate");
        fo0.u(-32944, map, "coral", -10185235, "cornflowerblue");
        fo0.u(-1828, map, "cornsilk", -2354116, "crimson");
        map.put("cyan", -16711681);
        map.put("darkblue", -16777077);
        fo0.u(-16741493, map, "darkcyan", -4684277, "darkgoldenrod");
        map.put("darkgray", -5658199);
        map.put("darkgreen", -16751616);
        map.put("darkgrey", -5658199);
        map.put("darkkhaki", -4343957);
        fo0.u(-7667573, map, "darkmagenta", -11179217, "darkolivegreen");
        fo0.u(-29696, map, "darkorange", -6737204, "darkorchid");
        fo0.u(-7667712, map, "darkred", -1468806, "darksalmon");
        fo0.u(-7357297, map, "darkseagreen", -12042869, "darkslateblue");
        map.put("darkslategray", -13676721);
        map.put("darkslategrey", -13676721);
        map.put("darkturquoise", -16724271);
        map.put("darkviolet", -7077677);
        fo0.u(-60269, map, "deeppink", -16728065, "deepskyblue");
        map.put("dimgray", -9868951);
        map.put("dimgrey", -9868951);
        map.put("dodgerblue", -14774017);
        map.put("firebrick", -5103070);
        fo0.u(-1296, map, "floralwhite", -14513374, "forestgreen");
        map.put("fuchsia", -65281);
        map.put("gainsboro", -2302756);
        fo0.u(-460545, map, "ghostwhite", -10496, "gold");
        map.put("goldenrod", -2448096);
        map.put("gray", -8355712);
        fo0.u(-16744448, map, "green", -5374161, "greenyellow");
        map.put("grey", -8355712);
        map.put("honeydew", -983056);
        fo0.u(-38476, map, "hotpink", -3318692, "indianred");
        fo0.u(-11861886, map, "indigo", -16, "ivory");
        fo0.u(-989556, map, "khaki", -1644806, "lavender");
        fo0.u(-3851, map, "lavenderblush", -8586240, "lawngreen");
        fo0.u(-1331, map, "lemonchiffon", -5383962, "lightblue");
        fo0.u(-1015680, map, "lightcoral", -2031617, "lightcyan");
        map.put("lightgoldenrodyellow", -329006);
        map.put("lightgray", -2894893);
        map.put("lightgreen", -7278960);
        map.put("lightgrey", -2894893);
        fo0.u(-18751, map, "lightpink", -24454, "lightsalmon");
        fo0.u(-14634326, map, "lightseagreen", -7876870, "lightskyblue");
        map.put("lightslategray", -8943463);
        map.put("lightslategrey", -8943463);
        map.put("lightsteelblue", -5192482);
        map.put("lightyellow", -32);
        fo0.u(-16711936, map, "lime", -13447886, "limegreen");
        map.put("linen", -331546);
        map.put("magenta", -65281);
        fo0.u(-8388608, map, "maroon", -10039894, "mediumaquamarine");
        fo0.u(-16777011, map, "mediumblue", -4565549, "mediumorchid");
        fo0.u(-7114533, map, "mediumpurple", -12799119, "mediumseagreen");
        fo0.u(-8689426, map, "mediumslateblue", -16713062, "mediumspringgreen");
        fo0.u(-12004916, map, "mediumturquoise", -3730043, "mediumvioletred");
        fo0.u(-15132304, map, "midnightblue", -655366, "mintcream");
        fo0.u(-6943, map, "mistyrose", -6987, "moccasin");
        fo0.u(-8531, map, "navajowhite", -16777088, "navy");
        fo0.u(-133658, map, "oldlace", -8355840, "olive");
        fo0.u(-9728477, map, "olivedrab", -23296, "orange");
        fo0.u(-47872, map, "orangered", -2461482, "orchid");
        fo0.u(-1120086, map, "palegoldenrod", -6751336, "palegreen");
        fo0.u(-5247250, map, "paleturquoise", -2396013, "palevioletred");
        fo0.u(-4139, map, "papayawhip", -9543, "peachpuff");
        fo0.u(-3308225, map, "peru", -16181, "pink");
        fo0.u(-2252579, map, "plum", -5185306, "powderblue");
        fo0.u(-8388480, map, "purple", -10079335, "rebeccapurple");
        fo0.u(-65536, map, "red", -4419697, "rosybrown");
        fo0.u(-12490271, map, "royalblue", -7650029, "saddlebrown");
        fo0.u(-360334, map, "salmon", -744352, "sandybrown");
        fo0.u(-13726889, map, "seagreen", -2578, "seashell");
        fo0.u(-6270419, map, "sienna", -4144960, "silver");
        fo0.u(-7876885, map, "skyblue", -9807155, "slateblue");
        map.put("slategray", -9404272);
        map.put("slategrey", -9404272);
        map.put("snow", -1286);
        map.put("springgreen", -16711809);
        fo0.u(-12156236, map, "steelblue", -2968436, "tan");
        fo0.u(-16744320, map, "teal", -2572328, "thistle");
        fo0.u(-40121, map, "tomato", 0, "transparent");
        fo0.u(-12525360, map, "turquoise", -1146130, "violet");
        fo0.u(-663885, map, "wheat", -1, "white");
        fo0.u(-657931, map, "whitesmoke", -256, "yellow");
        map.put("yellowgreen", -6632142);
    }

    public static int a(String str, boolean z) throws NumberFormatException {
        int i;
        w02.A(!TextUtils.isEmpty(str));
        String strReplace = str.replace(" ", "");
        if (strReplace.charAt(0) == '#') {
            int i2 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i2;
            }
            if (strReplace.length() == 9) {
                return ((i2 & 255) << 24) | (i2 >>> 8);
            }
            w57.a();
            return 0;
        }
        if (strReplace.startsWith("rgba")) {
            Matcher matcher = (z ? c : b).matcher(strReplace);
            if (matcher.matches()) {
                if (z) {
                    String strGroup = matcher.group(4);
                    strGroup.getClass();
                    i = (int) (Float.parseFloat(strGroup) * 255.0f);
                } else {
                    String strGroup2 = matcher.group(4);
                    strGroup2.getClass();
                    i = Integer.parseInt(strGroup2, 10);
                }
                String strGroup3 = matcher.group(1);
                strGroup3.getClass();
                int i3 = Integer.parseInt(strGroup3, 10);
                String strGroup4 = matcher.group(2);
                strGroup4.getClass();
                int i4 = Integer.parseInt(strGroup4, 10);
                String strGroup5 = matcher.group(3);
                strGroup5.getClass();
                return Color.argb(i, i3, i4, Integer.parseInt(strGroup5, 10));
            }
        } else if (strReplace.startsWith("rgb")) {
            Matcher matcher2 = a.matcher(strReplace);
            if (matcher2.matches()) {
                String strGroup6 = matcher2.group(1);
                strGroup6.getClass();
                int i5 = Integer.parseInt(strGroup6, 10);
                String strGroup7 = matcher2.group(2);
                strGroup7.getClass();
                int i6 = Integer.parseInt(strGroup7, 10);
                String strGroup8 = matcher2.group(3);
                strGroup8.getClass();
                return Color.rgb(i5, i6, Integer.parseInt(strGroup8, 10));
            }
        } else {
            Integer num = (Integer) d.get(s38.d1(strReplace));
            if (num != null) {
                return num.intValue();
            }
        }
        w57.a();
        return 0;
    }
}

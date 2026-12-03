package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ug9 implements jr8 {
    public static final Pattern Y = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern Z = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern h0 = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern i0 = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern j0 = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern k0 = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern l0 = Pattern.compile("^(\\d+) (\\d+)$");
    public static final tg9 m0 = new tg9(30.0f, 1, 1);
    public final XmlPullParserFactory X;

    public ug9() throws XmlPullParserException {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.X = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            df5.p("Couldn't create XmlPullParserFactory instance", e);
            throw null;
        }
    }

    public static xg9 a(xg9 xg9Var) {
        return xg9Var == null ? new xg9() : xg9Var;
    }

    public static boolean b(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static int c(XmlPullParser xmlPullParser) throws NumberFormatException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = l0.matcher(attributeValue);
        if (!matcher.matches()) {
            r55.p0("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z = true;
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i2 = Integer.parseInt(strGroup2);
            if (i == 0 || i2 == 0) {
                z = false;
            }
            w02.x(i, i2, "Invalid cell resolution %s %s", z);
            return i2;
        } catch (NumberFormatException unused) {
            r55.p0("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void d(String str, xg9 xg9Var) throws cr8 {
        Matcher matcher;
        String strGroup;
        String str2 = ao9.a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = h0;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new cr8(u06.p(new StringBuilder("Invalid number of entries for fontSize: "), strArrSplit.length, "."));
            }
            matcher = pattern.matcher(strArrSplit[1]);
            r55.p0("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new cr8(u06.n("Invalid expression for fontSize: '", str, "'."));
        }
        strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                xg9Var.j = 3;
                break;
            case "em":
                xg9Var.j = 2;
                break;
            case "px":
                xg9Var.j = 1;
                break;
            default:
                throw new cr8(u06.n("Invalid unit for fontSize: '", strGroup, "'."));
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        xg9Var.k = Float.parseFloat(strGroup2);
    }

    public static tg9 e(XmlPullParser xmlPullParser) throws NumberFormatException {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String str = ao9.a;
            w02.z("frameRateMultiplier doesn't have 2 parts", attributeValue2.split(" ", -1).length == 2);
            f = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f = 1.0f;
        }
        tg9 tg9Var = m0;
        int i2 = tg9Var.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = tg9Var.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new tg9(i * f, i2, i3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(XmlPullParser xmlPullParser, HashMap map, int i, j00 j00Var, HashMap map2, HashMap map3) throws XmlPullParserException, IOException, NumberFormatException {
        String strE;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i2;
        int i3;
        vg9 vg9Var;
        float f7;
        float f8;
        String strE2;
        xg9 xg9Var;
        String strE3;
        xg9 xg9Var2;
        String[] strArrSplit;
        do {
            xmlPullParser.next();
            if (or8.j(xmlPullParser, "style")) {
                String strE4 = or8.e(xmlPullParser, "style");
                xg9 xg9VarH = h(xmlPullParser, new xg9());
                if (strE4 != null) {
                    String strTrim = strE4.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        String str = ao9.a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    for (String str2 : strArrSplit) {
                        xg9VarH.a((xg9) map.get(str2));
                    }
                }
                String str3 = xg9VarH.l;
                if (str3 != null) {
                    map.put(str3, xg9VarH);
                }
            } else if (or8.j(xmlPullParser, "region")) {
                String strE5 = or8.e(xmlPullParser, "id");
                if (strE5 != null) {
                    String strE6 = or8.e(xmlPullParser, "origin");
                    if (strE6 == null && (strE3 = or8.e(xmlPullParser, "style")) != null && (xg9Var2 = (xg9) map.get(strE3)) != null) {
                        strE6 = xg9Var2.t;
                    }
                    int i4 = 2;
                    Pattern pattern = k0;
                    Pattern pattern2 = j0;
                    if (strE6 != null) {
                        Matcher matcher = pattern2.matcher(strE6);
                        Matcher matcher2 = pattern.matcher(strE6);
                        if (matcher.matches()) {
                            try {
                                String strGroup = matcher.group(1);
                                strGroup.getClass();
                                f3 = Float.parseFloat(strGroup) / 100.0f;
                                String strGroup2 = matcher.group(2);
                                strGroup2.getClass();
                                f2 = Float.parseFloat(strGroup2) / 100.0f;
                                f = 100.0f;
                            } catch (NumberFormatException unused) {
                                r55.p0("TtmlParser", "Ignoring region with malformed origin: ".concat(strE6));
                            }
                        } else {
                            if (!matcher2.matches()) {
                                r55.p0("TtmlParser", "Ignoring region with unsupported origin: ".concat(strE6));
                            } else if (j00Var == null) {
                                r55.p0("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strE6));
                            } else {
                                try {
                                    String strGroup3 = matcher2.group(1);
                                    strGroup3.getClass();
                                    int i5 = Integer.parseInt(strGroup3);
                                    String strGroup4 = matcher2.group(2);
                                    strGroup4.getClass();
                                    f = 100.0f;
                                    float f9 = i5 / j00Var.X;
                                    float f10 = Integer.parseInt(strGroup4) / j00Var.Y;
                                    f3 = f9;
                                    f2 = f10;
                                } catch (NumberFormatException unused2) {
                                    r55.p0("TtmlParser", "Ignoring region with malformed origin: ".concat(strE6));
                                }
                            }
                            vg9Var = null;
                            if (vg9Var == null) {
                                map2.put(vg9Var.a, vg9Var);
                            }
                        }
                    } else {
                        f = 100.0f;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    String strE7 = or8.e(xmlPullParser, "extent");
                    if (strE7 == null && (strE2 = or8.e(xmlPullParser, "style")) != null && (xg9Var = (xg9) map.get(strE2)) != null) {
                        strE7 = xg9Var.u;
                    }
                    if (strE7 != null) {
                        Matcher matcher3 = pattern2.matcher(strE7);
                        Matcher matcher4 = pattern.matcher(strE7);
                        if (matcher3.matches()) {
                            try {
                                String strGroup5 = matcher3.group(1);
                                strGroup5.getClass();
                                f7 = Float.parseFloat(strGroup5) / f;
                                String strGroup6 = matcher3.group(2);
                                strGroup6.getClass();
                                f8 = Float.parseFloat(strGroup6) / f;
                                f4 = f7;
                                f5 = f8;
                            } catch (NumberFormatException unused3) {
                                fo0.z("Ignoring region with malformed extent: ", strE6, "TtmlParser");
                            }
                        } else {
                            if (!matcher4.matches()) {
                                fo0.z("Ignoring region with unsupported extent: ", strE6, "TtmlParser");
                            } else if (j00Var == null) {
                                fo0.z("Ignoring region with missing tts:extent: ", strE6, "TtmlParser");
                            } else {
                                String strGroup7 = matcher4.group(1);
                                strGroup7.getClass();
                                int i6 = Integer.parseInt(strGroup7);
                                String strGroup8 = matcher4.group(2);
                                strGroup8.getClass();
                                float f11 = i6 / j00Var.X;
                                f8 = Integer.parseInt(strGroup8) / j00Var.Y;
                                f7 = f11;
                                f4 = f7;
                                f5 = f8;
                            }
                            vg9Var = null;
                            if (vg9Var == null) {
                            }
                        }
                    } else {
                        f4 = 1.0f;
                        f5 = 1.0f;
                    }
                    String strE8 = or8.e(xmlPullParser, "displayAlign");
                    if (strE8 != null) {
                        String strD1 = s38.d1(strE8);
                        strD1.getClass();
                        if (strD1.equals("center")) {
                            f6 = f2 + (f5 / 2.0f);
                            i2 = 1;
                        } else if (strD1.equals("after")) {
                            f6 = f2 + f5;
                            i2 = 2;
                        } else {
                            f6 = f2;
                            i2 = 0;
                        }
                        float f12 = 1.0f / i;
                        String strE9 = or8.e(xmlPullParser, "writingMode");
                        if (strE9 != null) {
                            String strD12 = s38.d1(strE9);
                            strD12.getClass();
                            switch (strD12) {
                                case "tb":
                                case "tblr":
                                    i3 = i4;
                                    break;
                                case "tbrl":
                                    i3 = 1;
                                    break;
                                default:
                                    i4 = Integer.MIN_VALUE;
                                    i3 = i4;
                                    break;
                            }
                            vg9Var = new vg9(strE5, f3, f6, 0, i2, f4, f5, 1, f12, i3);
                            if (vg9Var == null) {
                            }
                        }
                    }
                } else {
                    vg9Var = null;
                    if (vg9Var == null) {
                    }
                }
            } else if (or8.j(xmlPullParser, "metadata")) {
                do {
                    xmlPullParser.next();
                    if (or8.j(xmlPullParser, "image") && (strE = or8.e(xmlPullParser, "id")) != null) {
                        map3.put(strE, xmlPullParser.nextText());
                    }
                } while (!or8.i(xmlPullParser, "metadata"));
            }
        } while (!or8.i(xmlPullParser, "head"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static sg9 g(XmlPullParser xmlPullParser, sg9 sg9Var, HashMap map, tg9 tg9Var) throws cr8, NumberFormatException {
        long j;
        String attributeValue;
        String[] strArrSplit;
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        xg9 xg9VarH = h(xmlPullParser, null);
        String strSubstring = null;
        String str = "";
        long jI = -9223372036854775807L;
        long jI2 = -9223372036854775807L;
        long jI3 = -9223372036854775807L;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            attributeValue = xmlPullParser.getAttributeValue(i);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                case "dur":
                    jI3 = i(attributeValue, tg9Var);
                    break;
                case "end":
                    jI2 = i(attributeValue, tg9Var);
                    break;
                case "begin":
                    jI = i(attributeValue, tg9Var);
                    break;
                case "style":
                    String strTrim = attributeValue.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        String str2 = ao9.a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    if (strArrSplit.length > 0) {
                        strArr = strArrSplit;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (sg9Var != null) {
            long j2 = sg9Var.d;
            if (j2 != -9223372036854775807L) {
                if (jI != -9223372036854775807L) {
                    jI += j2;
                }
                if (jI2 != -9223372036854775807L) {
                    jI2 += j2;
                }
            }
        }
        if (jI2 != -9223372036854775807L) {
            j = jI2;
        } else {
            if (jI3 != -9223372036854775807L) {
                jI2 = jI + jI3;
            } else if (sg9Var != null) {
                long j3 = sg9Var.e;
                if (j3 != -9223372036854775807L) {
                    j = j3;
                }
            }
            j = jI2;
        }
        return new sg9(xmlPullParser.getName(), null, jI, j, xg9VarH, strArr, str, strSubstring, sg9Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0120  */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xg9 h(XmlPullParser xmlPullParser, xg9 xg9Var) {
        char c;
        int i;
        gz7 gz7VarJ0;
        int iHashCode;
        int i2;
        p49 p49Var;
        int attributeCount = xmlPullParser.getAttributeCount();
        xg9 xg9VarA = xg9Var;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            String attributeName = xmlPullParser.getAttributeName(i3);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        c = 0;
                        break;
                    } else {
                        c = 65535;
                        break;
                    }
                case -1289044182:
                    if (attributeName.equals("extent")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1008619738:
                    if (attributeName.equals("origin")) {
                        c = 4;
                        break;
                    }
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        c = 5;
                        break;
                    }
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c = 7;
                        break;
                    }
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        c = 11;
                        break;
                    }
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        c = 14;
                        break;
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        c = 15;
                        break;
                    }
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        c = 16;
                        break;
                    }
                    break;
            }
            Layout.Alignment alignment = null;
            switch (c) {
                case 0:
                    xg9VarA = a(xg9VarA);
                    xg9VarA.i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 1:
                    xg9VarA = a(xg9VarA);
                    xg9VarA.u = attributeValue;
                    break;
                case 2:
                    xg9VarA = a(xg9VarA);
                    xg9VarA.a = attributeValue;
                    break;
                case 3:
                    xg9VarA = a(xg9VarA);
                    String strD1 = s38.d1(attributeValue);
                    strD1.getClass();
                    switch (strD1) {
                        case "center":
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case "end":
                        case "right":
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case "left":
                        case "start":
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    xg9VarA.o = alignment;
                    break;
                case 4:
                    xg9VarA = a(xg9VarA);
                    xg9VarA.t = attributeValue;
                    break;
                case 5:
                    String strD12 = s38.d1(attributeValue);
                    strD12.getClass();
                    switch (strD12) {
                        case "nounderline":
                            xg9VarA = a(xg9VarA);
                            xg9VarA.g = 0;
                            break;
                        case "underline":
                            xg9VarA = a(xg9VarA);
                            xg9VarA.g = 1;
                            break;
                        case "nolinethrough":
                            xg9VarA = a(xg9VarA);
                            xg9VarA.f = 0;
                            break;
                        case "linethrough":
                            xg9VarA = a(xg9VarA);
                            xg9VarA.f = 1;
                            break;
                    }
                case 6:
                    xg9VarA = a(xg9VarA);
                    xg9VarA.h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 7:
                    if ("style".equals(xmlPullParser.getName())) {
                        xg9VarA = a(xg9VarA);
                        xg9VarA.l = attributeValue;
                        break;
                    } else {
                        break;
                    }
                case '\b':
                    String strD13 = s38.d1(attributeValue);
                    strD13.getClass();
                    switch (strD13) {
                        case "baseContainer":
                        case "base":
                            xg9VarA = a(xg9VarA);
                            xg9VarA.m = 2;
                            break;
                        case "container":
                            xg9VarA = a(xg9VarA);
                            xg9VarA.m = 1;
                            break;
                        case "delimiter":
                            xg9VarA = a(xg9VarA);
                            xg9VarA.m = 4;
                            break;
                        case "textContainer":
                        case "text":
                            xg9VarA = a(xg9VarA);
                            xg9VarA.m = 3;
                            break;
                    }
                case '\t':
                    xg9VarA = a(xg9VarA);
                    try {
                        xg9VarA.b = y81.a(attributeValue, false);
                        xg9VarA.c = true;
                        break;
                    } catch (IllegalArgumentException unused) {
                        fo0.z("Failed parsing color value: ", attributeValue, "TtmlParser");
                        break;
                    }
                case DictionaryEntry.BASE_FORM /* 10 */:
                    xg9 xg9VarA2 = a(xg9VarA);
                    Matcher matcher = i0.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher.matches()) {
                        try {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                        } catch (NumberFormatException e) {
                            r55.q0("TtmlParser", "Failed to parse shear: " + attributeValue, e);
                        }
                    } else {
                        fo0.z("Invalid value for shear: ", attributeValue, "TtmlParser");
                    }
                    xg9VarA2.s = fMin;
                    xg9VarA = xg9VarA2;
                    break;
                case DictionaryEntry.READING /* 11 */:
                    String strD14 = s38.d1(attributeValue);
                    strD14.getClass();
                    if (strD14.equals("all")) {
                        xg9VarA = a(xg9VarA);
                        xg9VarA.q = 1;
                        break;
                    } else if (strD14.equals("none")) {
                        xg9VarA = a(xg9VarA);
                        xg9VarA.q = 0;
                        break;
                    } else {
                        break;
                    }
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    try {
                        xg9VarA = a(xg9VarA);
                        d(attributeValue, xg9VarA);
                        break;
                    } catch (cr8 unused2) {
                        fo0.z("Failed parsing fontSize value: ", attributeValue, "TtmlParser");
                        break;
                    }
                case '\r':
                    xg9VarA = a(xg9VarA);
                    Pattern pattern = p49.d;
                    if (attributeValue == null) {
                        p49Var = null;
                        xg9VarA.r = p49Var;
                        break;
                    } else {
                        String strD15 = s38.d1(attributeValue.trim());
                        if (!strD15.isEmpty()) {
                            String[] strArrSplit = TextUtils.split(strD15, p49.d);
                            int length = strArrSplit.length;
                            qm3 qm3VarJ = length != 0 ? length != 1 ? qm3.j(strArrSplit.length, (Object[]) strArrSplit.clone()) : new b68(strArrSplit[0]) : qd7.n0;
                            String str = (String) d6.F(w02.j0(p49.h, qm3VarJ), "outside");
                            int iHashCode2 = str.hashCode();
                            if (iHashCode2 == -1392885889) {
                                str.equals("before");
                            } else if (iHashCode2 != -1106037339) {
                                if (iHashCode2 == 92734940 && str.equals("after")) {
                                    i = 2;
                                }
                                gz7VarJ0 = w02.j0(p49.e, qm3VarJ);
                                if (gz7VarJ0.isEmpty()) {
                                    gz7 gz7VarJ02 = w02.j0(p49.g, qm3VarJ);
                                    gz7 gz7VarJ03 = w02.j0(p49.f, qm3VarJ);
                                    if (gz7VarJ02.isEmpty() && gz7VarJ03.isEmpty()) {
                                        p49Var = new p49(-1, 0, i);
                                    } else {
                                        String str2 = (String) d6.F(gz7VarJ02, "filled");
                                        int iHashCode3 = str2.hashCode();
                                        if (iHashCode3 != -1274499742) {
                                            int i4 = (iHashCode3 == 3417674 && str2.equals("open")) ? 2 : 1;
                                            String str3 = (String) d6.F(gz7VarJ03, "circle");
                                            iHashCode = str3.hashCode();
                                            if (iHashCode != -1360216880) {
                                                str3.equals("circle");
                                            } else if (iHashCode != -905816648) {
                                                if (iHashCode == 99657 && str3.equals("dot")) {
                                                    i2 = 2;
                                                }
                                                p49Var = new p49(i2, i4, i);
                                            } else {
                                                if (str3.equals("sesame")) {
                                                    i2 = 3;
                                                }
                                                p49Var = new p49(i2, i4, i);
                                            }
                                            i2 = 1;
                                            p49Var = new p49(i2, i4, i);
                                        } else {
                                            str2.equals("filled");
                                        }
                                        String str32 = (String) d6.F(gz7VarJ03, "circle");
                                        iHashCode = str32.hashCode();
                                        if (iHashCode != -1360216880) {
                                        }
                                        i2 = 1;
                                        p49Var = new p49(i2, i4, i);
                                    }
                                } else {
                                    String str4 = (String) new g14(gz7VarJ0).next();
                                    int iHashCode4 = str4.hashCode();
                                    if (iHashCode4 != 3005871) {
                                        int i5 = (iHashCode4 == 3387192 && str4.equals("none")) ? 0 : -1;
                                        p49Var = new p49(i5, 0, i);
                                    } else {
                                        str4.equals("auto");
                                    }
                                    p49Var = new p49(i5, 0, i);
                                }
                            } else {
                                if (str.equals("outside")) {
                                    i = -2;
                                }
                                gz7VarJ0 = w02.j0(p49.e, qm3VarJ);
                                if (gz7VarJ0.isEmpty()) {
                                }
                            }
                            i = 1;
                            gz7VarJ0 = w02.j0(p49.e, qm3VarJ);
                            if (gz7VarJ0.isEmpty()) {
                            }
                        }
                        xg9VarA.r = p49Var;
                    }
                    break;
                case 14:
                    String strD16 = s38.d1(attributeValue);
                    strD16.getClass();
                    if (strD16.equals("before")) {
                        xg9VarA = a(xg9VarA);
                        xg9VarA.n = 1;
                        break;
                    } else if (strD16.equals("after")) {
                        xg9VarA = a(xg9VarA);
                        xg9VarA.n = 2;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    xg9VarA = a(xg9VarA);
                    try {
                        xg9VarA.d = y81.a(attributeValue, false);
                        xg9VarA.e = true;
                        break;
                    } catch (IllegalArgumentException unused3) {
                        fo0.z("Failed parsing background value: ", attributeValue, "TtmlParser");
                        break;
                    }
                case 16:
                    xg9VarA = a(xg9VarA);
                    String strD17 = s38.d1(attributeValue);
                    strD17.getClass();
                    switch (strD17) {
                        case "center":
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case "end":
                        case "right":
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case "left":
                        case "start":
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    xg9VarA.p = alignment;
                    break;
            }
        }
        return xg9VarA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long i(String str, tg9 tg9Var) throws cr8, NumberFormatException {
        double d;
        double d2;
        Matcher matcher = Y.matcher(str);
        char c = 4;
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            double d3 = Long.parseLong(strGroup) * 3600;
            matcher.group(2).getClass();
            double d4 = d3 + (Long.parseLong(r13) * 60);
            matcher.group(3).getClass();
            double d5 = d4 + Long.parseLong(r13);
            String strGroup2 = matcher.group(4);
            return (long) ((d5 + (strGroup2 != null ? Double.parseDouble(strGroup2) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r13) / tg9Var.a : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r13) / tg9Var.b) / tg9Var.a : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = Z.matcher(str);
        if (!matcher2.matches()) {
            throw new cr8(u06.m("Malformed time expression: ", str));
        }
        String strGroup3 = matcher2.group(1);
        strGroup3.getClass();
        double d6 = Double.parseDouble(strGroup3);
        String strGroup4 = matcher2.group(2);
        strGroup4.getClass();
        switch (strGroup4.hashCode()) {
            case 102:
                if (!strGroup4.equals("f")) {
                    c = 65535;
                    break;
                } else {
                    c = 0;
                    break;
                }
            case 104:
                if (strGroup4.equals("h")) {
                    c = 1;
                    break;
                }
                break;
            case 109:
                if (strGroup4.equals("m")) {
                    c = 2;
                    break;
                }
                break;
            case 116:
                if (strGroup4.equals("t")) {
                    c = 3;
                    break;
                }
                break;
            case 3494:
                if (!strGroup4.equals("ms")) {
                }
                break;
        }
        switch (c) {
            case 0:
                d = tg9Var.a;
                d6 /= d;
                return (long) (d6 * 1000000.0d);
            case 1:
                d2 = 3600.0d;
                break;
            case 2:
                d2 = 60.0d;
                break;
            case 3:
                d = tg9Var.c;
                d6 /= d;
                return (long) (d6 * 1000000.0d);
            case 4:
                d = 1000.0d;
                d6 /= d;
                return (long) (d6 * 1000000.0d);
            default:
                return (long) (d6 * 1000000.0d);
        }
        d6 *= d2;
        return (long) (d6 * 1000000.0d);
    }

    public static j00 j(XmlPullParser xmlPullParser) throws NumberFormatException {
        String strE = or8.e(xmlPullParser, "extent");
        if (strE == null) {
            return null;
        }
        Matcher matcher = k0.matcher(strE);
        if (!matcher.matches()) {
            r55.p0("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strE));
            return null;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            return new j00(i, Integer.parseInt(strGroup2));
        } catch (NumberFormatException unused) {
            r55.p0("TtmlParser", "Ignoring malformed tts extent: ".concat(strE));
            return null;
        }
    }

    @Override // defpackage.jr8
    public final void E(byte[] bArr, int i, int i2, ir8 ir8Var, ui1 ui1Var) {
        x32.S(m(bArr, i, i2), ir8Var, ui1Var);
    }

    @Override // defpackage.jr8
    public final ar8 m(byte[] bArr, int i, int i2) throws XmlPullParserException, NumberFormatException, IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.X.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new vg9("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            j00 j00VarJ = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            tg9 tg9VarE = m0;
            int i3 = 0;
            int iC = 15;
            r81 r81Var = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                sg9 sg9Var = (sg9) arrayDeque.peek();
                if (i3 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            tg9VarE = e(xmlPullParserNewPullParser);
                            iC = c(xmlPullParserNewPullParser);
                            j00VarJ = j(xmlPullParserNewPullParser);
                        }
                        tg9 tg9Var = tg9VarE;
                        j00 j00Var = j00VarJ;
                        int i4 = iC;
                        if (b(name)) {
                            if ("head".equals(name)) {
                                f(xmlPullParserNewPullParser, map, i4, j00Var, map2, map3);
                            } else {
                                try {
                                    sg9 sg9VarG = g(xmlPullParserNewPullParser, sg9Var, map2, tg9Var);
                                    arrayDeque.push(sg9VarG);
                                    if (sg9Var != null) {
                                        ArrayList arrayList = sg9Var.m;
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            sg9Var.m = arrayList;
                                        }
                                        arrayList.add(sg9VarG);
                                    }
                                } catch (cr8 e) {
                                    r55.q0("TtmlParser", "Suppressing parser error", e);
                                }
                            }
                            iC = i4;
                            j00VarJ = j00Var;
                            tg9VarE = tg9Var;
                        } else {
                            r55.V("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i3++;
                        iC = i4;
                        j00VarJ = j00Var;
                        tg9VarE = tg9Var;
                    } else if (eventType == 4) {
                        sg9Var.getClass();
                        sg9 sg9VarA = sg9.a(xmlPullParserNewPullParser.getText());
                        ArrayList arrayList2 = sg9Var.m;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            sg9Var.m = arrayList2;
                        }
                        arrayList2.add(sg9VarA);
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            sg9 sg9Var2 = (sg9) arrayDeque.peek();
                            sg9Var2.getClass();
                            r81Var = new r81(sg9Var2, map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i3++;
                } else if (eventType == 3) {
                    i3--;
                }
                xmlPullParserNewPullParser.next();
            }
            r81Var.getClass();
            return r81Var;
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new IllegalStateException("Unable to decode source", e3);
        }
    }
}

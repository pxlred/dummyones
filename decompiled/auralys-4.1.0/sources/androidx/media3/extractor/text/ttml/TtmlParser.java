package androidx.media3.extractor.text.ttml;

import android.text.Layout;
import android.text.TextUtils;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.material3.FabPlacement;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.media3.common.util.ColorParser;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.SubtitleParser;
import coil3.ImageLoader$Builder;
import coil3.util.LifecyclesKt;
import coil3.util.UtilsKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.collect.Sets$2;
import com.google.common.collect.SingletonImmutableSet;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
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

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class TtmlParser implements SubtitleParser {
    public final XmlPullParserFactory xmlParserFactory;
    public static final Pattern CLOCK_TIME = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern OFFSET_TIME = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern FONT_SIZE = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern SIGNED_PERCENTAGE = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern PERCENTAGE_COORDINATES = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern PIXEL_COORDINATES = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern CELL_RESOLUTION = Pattern.compile("^(\\d+) (\\d+)$");
    public static final FrameAndTickRate DEFAULT_FRAME_AND_TICK_RATE = new FrameAndTickRate(30.0f, 1, 1);

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class FrameAndTickRate {
        public final float effectiveFrameRate;
        public final int subFrameRate;
        public final int tickRate;

        public FrameAndTickRate(float f, int i, int i2) {
            this.effectiveFrameRate = f;
            this.subFrameRate = i;
            this.tickRate = i2;
        }
    }

    public TtmlParser() throws XmlPullParserException {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.xmlParserFactory = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            PathKt$$ExternalSyntheticBUOutline0.m("Couldn't create XmlPullParserFactory instance", (Throwable) e);
            throw null;
        }
    }

    public static TtmlStyle createIfNull(TtmlStyle ttmlStyle) {
        return ttmlStyle == null ? new TtmlStyle() : ttmlStyle;
    }

    public static boolean isSupportedTag(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals(ContentType.Image.TYPE) || str.equals("data") || str.equals("information");
    }

    public static int parseCellRows(XmlPullParser xmlPullParser) throws NumberFormatException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = CELL_RESOLUTION.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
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
            UtilsKt.checkArgument("Invalid cell resolution %s %s", i, i2, z);
            return i2;
        } catch (NumberFormatException unused) {
            Log.w("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void parseFontSize(String str, TtmlStyle ttmlStyle) throws SubtitleDecoderException {
        Matcher matcher;
        String strGroup;
        String str2 = Util.DEVICE_DEBUG_INFO;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = FONT_SIZE;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new SubtitleDecoderException(Fragment$5$$ExternalSyntheticOutline0.m(new StringBuilder("Invalid number of entries for fontSize: "), strArrSplit.length, "."));
            }
            matcher = pattern.matcher(strArrSplit[1]);
            Log.w("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException(IntIntPair$$ExternalSyntheticOutline0.m("Invalid expression for fontSize: '", str, "'."));
        }
        strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                ttmlStyle.fontSizeUnit = 3;
                break;
            case "em":
                ttmlStyle.fontSizeUnit = 2;
                break;
            case "px":
                ttmlStyle.fontSizeUnit = 1;
                break;
            default:
                throw new SubtitleDecoderException(IntIntPair$$ExternalSyntheticOutline0.m("Invalid unit for fontSize: '", strGroup, "'."));
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        ttmlStyle.fontSize = Float.parseFloat(strGroup2);
    }

    public static FrameAndTickRate parseFrameAndTickRates(XmlPullParser xmlPullParser) throws NumberFormatException {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String str = Util.DEVICE_DEBUG_INFO;
            UtilsKt.checkArgument("frameRateMultiplier doesn't have 2 parts", attributeValue2.split(ServerSentEventKt.SPACE, -1).length == 2);
            f = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f = 1.0f;
        }
        FrameAndTickRate frameAndTickRate = DEFAULT_FRAME_AND_TICK_RATE;
        int i2 = frameAndTickRate.subFrameRate;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = frameAndTickRate.tickRate;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new FrameAndTickRate(i * f, i2, i3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:103:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void parseHeader(XmlPullParser xmlPullParser, HashMap map, int i, FabPlacement fabPlacement, HashMap map2, HashMap map3) throws XmlPullParserException, IOException, NumberFormatException {
        String attributeValue;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i2;
        int i3;
        TtmlRegion ttmlRegion;
        float f7;
        float f8;
        String attributeValue2;
        TtmlStyle ttmlStyle;
        String attributeValue3;
        TtmlStyle ttmlStyle2;
        String[] strArrSplit;
        do {
            xmlPullParser.next();
            if (GlUtil.isStartTag(xmlPullParser, "style")) {
                String attributeValue4 = GlUtil.getAttributeValue(xmlPullParser, "style");
                TtmlStyle styleAttributes = parseStyleAttributes(xmlPullParser, new TtmlStyle());
                if (attributeValue4 != null) {
                    String strTrim = attributeValue4.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        String str = Util.DEVICE_DEBUG_INFO;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    for (String str2 : strArrSplit) {
                        styleAttributes.chain((TtmlStyle) map.get(str2));
                    }
                }
                String str3 = styleAttributes.id;
                if (str3 != null) {
                    map.put(str3, styleAttributes);
                }
            } else if (GlUtil.isStartTag(xmlPullParser, "region")) {
                String attributeValue5 = GlUtil.getAttributeValue(xmlPullParser, "id");
                if (attributeValue5 != null) {
                    String attributeValue6 = GlUtil.getAttributeValue(xmlPullParser, "origin");
                    if (attributeValue6 == null && (attributeValue3 = GlUtil.getAttributeValue(xmlPullParser, "style")) != null && (ttmlStyle2 = (TtmlStyle) map.get(attributeValue3)) != null) {
                        attributeValue6 = ttmlStyle2.origin;
                    }
                    int i4 = 2;
                    Pattern pattern = PIXEL_COORDINATES;
                    Pattern pattern2 = PERCENTAGE_COORDINATES;
                    if (attributeValue6 != null) {
                        Matcher matcher = pattern2.matcher(attributeValue6);
                        Matcher matcher2 = pattern.matcher(attributeValue6);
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
                                Log.w("TtmlParser", "Ignoring region with malformed origin: ".concat(attributeValue6));
                            }
                        } else {
                            if (!matcher2.matches()) {
                                Log.w("TtmlParser", "Ignoring region with unsupported origin: ".concat(attributeValue6));
                            } else if (fabPlacement == null) {
                                Log.w("TtmlParser", "Ignoring region with missing tts:extent: ".concat(attributeValue6));
                            } else {
                                try {
                                    String strGroup3 = matcher2.group(1);
                                    strGroup3.getClass();
                                    int i5 = Integer.parseInt(strGroup3);
                                    String strGroup4 = matcher2.group(2);
                                    strGroup4.getClass();
                                    f = 100.0f;
                                    float f9 = i5 / fabPlacement.left;
                                    float f10 = Integer.parseInt(strGroup4) / fabPlacement.height;
                                    f3 = f9;
                                    f2 = f10;
                                } catch (NumberFormatException unused2) {
                                    Log.w("TtmlParser", "Ignoring region with malformed origin: ".concat(attributeValue6));
                                }
                            }
                            ttmlRegion = null;
                            if (ttmlRegion == null) {
                                map2.put(ttmlRegion.id, ttmlRegion);
                            }
                        }
                    } else {
                        f = 100.0f;
                        f2 = CropImageView.DEFAULT_ASPECT_RATIO;
                        f3 = 0.0f;
                    }
                    String attributeValue7 = GlUtil.getAttributeValue(xmlPullParser, "extent");
                    if (attributeValue7 == null && (attributeValue2 = GlUtil.getAttributeValue(xmlPullParser, "style")) != null && (ttmlStyle = (TtmlStyle) map.get(attributeValue2)) != null) {
                        attributeValue7 = ttmlStyle.extent;
                    }
                    if (attributeValue7 != null) {
                        Matcher matcher3 = pattern2.matcher(attributeValue7);
                        Matcher matcher4 = pattern.matcher(attributeValue7);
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
                                Format$$ExternalSyntheticOutline0.m("Ignoring region with malformed extent: ", attributeValue6, "TtmlParser");
                            }
                        } else {
                            if (!matcher4.matches()) {
                                Format$$ExternalSyntheticOutline0.m("Ignoring region with unsupported extent: ", attributeValue6, "TtmlParser");
                            } else if (fabPlacement == null) {
                                Format$$ExternalSyntheticOutline0.m("Ignoring region with missing tts:extent: ", attributeValue6, "TtmlParser");
                            } else {
                                String strGroup7 = matcher4.group(1);
                                strGroup7.getClass();
                                int i6 = Integer.parseInt(strGroup7);
                                String strGroup8 = matcher4.group(2);
                                strGroup8.getClass();
                                float f11 = i6 / fabPlacement.left;
                                f8 = Integer.parseInt(strGroup8) / fabPlacement.height;
                                f7 = f11;
                                f4 = f7;
                                f5 = f8;
                            }
                            ttmlRegion = null;
                            if (ttmlRegion == null) {
                            }
                        }
                    } else {
                        f4 = 1.0f;
                        f5 = 1.0f;
                    }
                    String attributeValue8 = GlUtil.getAttributeValue(xmlPullParser, "displayAlign");
                    if (attributeValue8 != null) {
                        String lowerCase = LifecyclesKt.toLowerCase(attributeValue8);
                        lowerCase.getClass();
                        if (lowerCase.equals("center")) {
                            f6 = f2 + (f5 / 2.0f);
                            i2 = 1;
                        } else if (lowerCase.equals("after")) {
                            f6 = f2 + f5;
                            i2 = 2;
                        } else {
                            f6 = f2;
                            i2 = 0;
                        }
                        float f12 = 1.0f / i;
                        String attributeValue9 = GlUtil.getAttributeValue(xmlPullParser, "writingMode");
                        if (attributeValue9 != null) {
                            String lowerCase2 = LifecyclesKt.toLowerCase(attributeValue9);
                            lowerCase2.getClass();
                            switch (lowerCase2) {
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
                            ttmlRegion = new TtmlRegion(attributeValue5, f3, f6, 0, i2, f4, f5, 1, f12, i3);
                            if (ttmlRegion == null) {
                            }
                        }
                    }
                } else {
                    ttmlRegion = null;
                    if (ttmlRegion == null) {
                    }
                }
            } else if (GlUtil.isStartTag(xmlPullParser, "metadata")) {
                do {
                    xmlPullParser.next();
                    if (GlUtil.isStartTag(xmlPullParser, ContentType.Image.TYPE) && (attributeValue = GlUtil.getAttributeValue(xmlPullParser, "id")) != null) {
                        map3.put(attributeValue, xmlPullParser.nextText());
                    }
                } while (!GlUtil.isEndTag(xmlPullParser, "metadata"));
            }
        } while (!GlUtil.isEndTag(xmlPullParser, "head"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TtmlNode parseNode(XmlPullParser xmlPullParser, TtmlNode ttmlNode, HashMap map, FrameAndTickRate frameAndTickRate) throws SubtitleDecoderException, NumberFormatException {
        long j;
        String attributeValue;
        String[] strArrSplit;
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        TtmlStyle styleAttributes = parseStyleAttributes(xmlPullParser, null);
        String strSubstring = null;
        String str = "";
        long timeExpression = -9223372036854775807L;
        long timeExpression2 = -9223372036854775807L;
        long timeExpression3 = -9223372036854775807L;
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
                    timeExpression3 = parseTimeExpression(attributeValue, frameAndTickRate);
                    break;
                case "end":
                    timeExpression2 = parseTimeExpression(attributeValue, frameAndTickRate);
                    break;
                case "begin":
                    timeExpression = parseTimeExpression(attributeValue, frameAndTickRate);
                    break;
                case "style":
                    String strTrim = attributeValue.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        String str2 = Util.DEVICE_DEBUG_INFO;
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
        if (ttmlNode != null) {
            long j2 = ttmlNode.startTimeUs;
            if (j2 != -9223372036854775807L) {
                if (timeExpression != -9223372036854775807L) {
                    timeExpression += j2;
                }
                if (timeExpression2 != -9223372036854775807L) {
                    timeExpression2 += j2;
                }
            }
        }
        if (timeExpression2 != -9223372036854775807L) {
            j = timeExpression2;
        } else {
            if (timeExpression3 != -9223372036854775807L) {
                timeExpression2 = timeExpression + timeExpression3;
            } else if (ttmlNode != null) {
                long j3 = ttmlNode.endTimeUs;
                if (j3 != -9223372036854775807L) {
                    j = j3;
                }
            }
            j = timeExpression2;
        }
        return new TtmlNode(xmlPullParser.getName(), null, timeExpression, j, styleAttributes, strArr, str, strSubstring, ttmlNode);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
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
    public static TtmlStyle parseStyleAttributes(XmlPullParser xmlPullParser, TtmlStyle ttmlStyle) {
        char c;
        int i;
        Sets$2 sets$2Intersection;
        int iHashCode;
        int i2;
        TextEmphasis textEmphasis;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle ttmlStyleCreateIfNull = ttmlStyle;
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
                    ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                    ttmlStyleCreateIfNull.italic = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 1:
                    ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                    ttmlStyleCreateIfNull.extent = attributeValue;
                    break;
                case 2:
                    ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                    ttmlStyleCreateIfNull.fontFamily = attributeValue;
                    break;
                case 3:
                    ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                    String lowerCase = LifecyclesKt.toLowerCase(attributeValue);
                    lowerCase.getClass();
                    switch (lowerCase) {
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
                    ttmlStyleCreateIfNull.textAlign = alignment;
                    break;
                case 4:
                    ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                    ttmlStyleCreateIfNull.origin = attributeValue;
                    break;
                case 5:
                    String lowerCase2 = LifecyclesKt.toLowerCase(attributeValue);
                    lowerCase2.getClass();
                    switch (lowerCase2) {
                        case "nounderline":
                            ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                            ttmlStyleCreateIfNull.underline = 0;
                            break;
                        case "underline":
                            ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                            ttmlStyleCreateIfNull.underline = 1;
                            break;
                        case "nolinethrough":
                            ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                            ttmlStyleCreateIfNull.linethrough = 0;
                            break;
                        case "linethrough":
                            ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                            ttmlStyleCreateIfNull.linethrough = 1;
                            break;
                    }
                case 6:
                    ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                    ttmlStyleCreateIfNull.bold = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 7:
                    if ("style".equals(xmlPullParser.getName())) {
                        ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                        ttmlStyleCreateIfNull.id = attributeValue;
                        break;
                    } else {
                        break;
                    }
                case '\b':
                    String lowerCase3 = LifecyclesKt.toLowerCase(attributeValue);
                    lowerCase3.getClass();
                    switch (lowerCase3) {
                        case "baseContainer":
                        case "base":
                            ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                            ttmlStyleCreateIfNull.rubyType = 2;
                            break;
                        case "container":
                            ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                            ttmlStyleCreateIfNull.rubyType = 1;
                            break;
                        case "delimiter":
                            ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                            ttmlStyleCreateIfNull.rubyType = 4;
                            break;
                        case "textContainer":
                        case "text":
                            ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                            ttmlStyleCreateIfNull.rubyType = 3;
                            break;
                    }
                case '\t':
                    ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                    try {
                        ttmlStyleCreateIfNull.fontColor = ColorParser.parseColorInternal(attributeValue, false);
                        ttmlStyleCreateIfNull.hasFontColor = true;
                        break;
                    } catch (IllegalArgumentException unused) {
                        Format$$ExternalSyntheticOutline0.m("Failed parsing color value: ", attributeValue, "TtmlParser");
                        break;
                    }
                case '\n':
                    TtmlStyle ttmlStyleCreateIfNull2 = createIfNull(ttmlStyleCreateIfNull);
                    Matcher matcher = SIGNED_PERCENTAGE.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher.matches()) {
                        try {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                        } catch (NumberFormatException e) {
                            Log.w("TtmlParser", "Failed to parse shear: " + attributeValue, e);
                        }
                    } else {
                        Format$$ExternalSyntheticOutline0.m("Invalid value for shear: ", attributeValue, "TtmlParser");
                    }
                    ttmlStyleCreateIfNull2.shearPercentage = fMin;
                    ttmlStyleCreateIfNull = ttmlStyleCreateIfNull2;
                    break;
                case 11:
                    String lowerCase4 = LifecyclesKt.toLowerCase(attributeValue);
                    lowerCase4.getClass();
                    if (lowerCase4.equals("all")) {
                        ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                        ttmlStyleCreateIfNull.textCombine = 1;
                        break;
                    } else if (lowerCase4.equals("none")) {
                        ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                        ttmlStyleCreateIfNull.textCombine = 0;
                        break;
                    } else {
                        break;
                    }
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    try {
                        ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                        parseFontSize(attributeValue, ttmlStyleCreateIfNull);
                        break;
                    } catch (SubtitleDecoderException unused2) {
                        Format$$ExternalSyntheticOutline0.m("Failed parsing fontSize value: ", attributeValue, "TtmlParser");
                        break;
                    }
                case '\r':
                    ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                    Pattern pattern = TextEmphasis.WHITESPACE_PATTERN;
                    if (attributeValue == null) {
                        textEmphasis = null;
                        ttmlStyleCreateIfNull.textEmphasis = textEmphasis;
                        break;
                    } else {
                        String lowerCase5 = LifecyclesKt.toLowerCase(attributeValue.trim());
                        if (!lowerCase5.isEmpty()) {
                            String[] strArrSplit = TextUtils.split(lowerCase5, TextEmphasis.WHITESPACE_PATTERN);
                            int length = strArrSplit.length;
                            ImmutableSet immutableSetConstruct = length != 0 ? length != 1 ? ImmutableSet.construct(strArrSplit.length, (Object[]) strArrSplit.clone()) : new SingletonImmutableSet(strArrSplit[0]) : RegularImmutableSet.EMPTY;
                            Sets$2.AnonymousClass1 it = Maps.intersection(TextEmphasis.POSITION_VALUES, immutableSetConstruct).iterator();
                            String str = (String) (it.hasNext() ? it.next() : "outside");
                            int iHashCode2 = str.hashCode();
                            if (iHashCode2 == -1392885889) {
                                str.equals("before");
                            } else if (iHashCode2 != -1106037339) {
                                if (iHashCode2 == 92734940 && str.equals("after")) {
                                    i = 2;
                                }
                                sets$2Intersection = Maps.intersection(TextEmphasis.SINGLE_STYLE_VALUES, immutableSetConstruct);
                                if (sets$2Intersection.isEmpty()) {
                                    Sets$2 sets$2Intersection2 = Maps.intersection(TextEmphasis.MARK_FILL_VALUES, immutableSetConstruct);
                                    Sets$2 sets$2Intersection3 = Maps.intersection(TextEmphasis.MARK_SHAPE_VALUES, immutableSetConstruct);
                                    if (sets$2Intersection2.isEmpty() && sets$2Intersection3.isEmpty()) {
                                        textEmphasis = new TextEmphasis(-1, 0, i);
                                    } else {
                                        Sets$2.AnonymousClass1 it2 = sets$2Intersection2.iterator();
                                        String str2 = (String) (it2.hasNext() ? it2.next() : "filled");
                                        int iHashCode3 = str2.hashCode();
                                        if (iHashCode3 != -1274499742) {
                                            int i4 = (iHashCode3 == 3417674 && str2.equals("open")) ? 2 : 1;
                                            Sets$2.AnonymousClass1 it3 = sets$2Intersection3.iterator();
                                            String str3 = (String) (!it3.hasNext() ? it3.next() : "circle");
                                            iHashCode = str3.hashCode();
                                            if (iHashCode != -1360216880) {
                                                str3.equals("circle");
                                            } else if (iHashCode != -905816648) {
                                                if (iHashCode == 99657 && str3.equals("dot")) {
                                                    i2 = 2;
                                                }
                                                textEmphasis = new TextEmphasis(i2, i4, i);
                                            } else {
                                                if (str3.equals("sesame")) {
                                                    i2 = 3;
                                                }
                                                textEmphasis = new TextEmphasis(i2, i4, i);
                                            }
                                            i2 = 1;
                                            textEmphasis = new TextEmphasis(i2, i4, i);
                                        } else {
                                            str2.equals("filled");
                                        }
                                        Sets$2.AnonymousClass1 it32 = sets$2Intersection3.iterator();
                                        String str32 = (String) (!it32.hasNext() ? it32.next() : "circle");
                                        iHashCode = str32.hashCode();
                                        if (iHashCode != -1360216880) {
                                        }
                                        i2 = 1;
                                        textEmphasis = new TextEmphasis(i2, i4, i);
                                    }
                                } else {
                                    String str4 = (String) new Sets$2.AnonymousClass1(sets$2Intersection.val$set1, sets$2Intersection.val$set2).next();
                                    int iHashCode4 = str4.hashCode();
                                    if (iHashCode4 != 3005871) {
                                        int i5 = (iHashCode4 == 3387192 && str4.equals("none")) ? 0 : -1;
                                        textEmphasis = new TextEmphasis(i5, 0, i);
                                    } else {
                                        str4.equals("auto");
                                    }
                                    textEmphasis = new TextEmphasis(i5, 0, i);
                                }
                            } else {
                                if (str.equals("outside")) {
                                    i = -2;
                                }
                                sets$2Intersection = Maps.intersection(TextEmphasis.SINGLE_STYLE_VALUES, immutableSetConstruct);
                                if (sets$2Intersection.isEmpty()) {
                                }
                            }
                            i = 1;
                            sets$2Intersection = Maps.intersection(TextEmphasis.SINGLE_STYLE_VALUES, immutableSetConstruct);
                            if (sets$2Intersection.isEmpty()) {
                            }
                        }
                        ttmlStyleCreateIfNull.textEmphasis = textEmphasis;
                    }
                    break;
                case 14:
                    String lowerCase6 = LifecyclesKt.toLowerCase(attributeValue);
                    lowerCase6.getClass();
                    if (lowerCase6.equals("before")) {
                        ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                        ttmlStyleCreateIfNull.rubyPosition = 1;
                        break;
                    } else if (lowerCase6.equals("after")) {
                        ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                        ttmlStyleCreateIfNull.rubyPosition = 2;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                    try {
                        ttmlStyleCreateIfNull.backgroundColor = ColorParser.parseColorInternal(attributeValue, false);
                        ttmlStyleCreateIfNull.hasBackgroundColor = true;
                        break;
                    } catch (IllegalArgumentException unused3) {
                        Format$$ExternalSyntheticOutline0.m("Failed parsing background value: ", attributeValue, "TtmlParser");
                        break;
                    }
                case 16:
                    ttmlStyleCreateIfNull = createIfNull(ttmlStyleCreateIfNull);
                    String lowerCase7 = LifecyclesKt.toLowerCase(attributeValue);
                    lowerCase7.getClass();
                    switch (lowerCase7) {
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
                    ttmlStyleCreateIfNull.multiRowAlign = alignment;
                    break;
            }
        }
        return ttmlStyleCreateIfNull;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long parseTimeExpression(String str, FrameAndTickRate frameAndTickRate) throws SubtitleDecoderException, NumberFormatException {
        double d;
        double d2;
        Matcher matcher = CLOCK_TIME.matcher(str);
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
            return (long) ((d5 + (strGroup2 != null ? Double.parseDouble(strGroup2) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r13) / frameAndTickRate.effectiveFrameRate : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r13) / frameAndTickRate.subFrameRate) / frameAndTickRate.effectiveFrameRate : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = OFFSET_TIME.matcher(str);
        if (!matcher2.matches()) {
            throw new SubtitleDecoderException(Fragment$5$$ExternalSyntheticOutline0.m("Malformed time expression: ", str));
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
                d = frameAndTickRate.effectiveFrameRate;
                d6 /= d;
                return (long) (d6 * 1000000.0d);
            case 1:
                d2 = 3600.0d;
                break;
            case 2:
                d2 = 60.0d;
                break;
            case 3:
                d = frameAndTickRate.tickRate;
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

    public static FabPlacement parseTtsExtent(XmlPullParser xmlPullParser) throws NumberFormatException {
        String attributeValue = GlUtil.getAttributeValue(xmlPullParser, "extent");
        if (attributeValue == null) {
            return null;
        }
        Matcher matcher = PIXEL_COORDINATES.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w("TtmlParser", "Ignoring non-pixel tts extent: ".concat(attributeValue));
            return null;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            return new FabPlacement(i, Integer.parseInt(strGroup2));
        } catch (NumberFormatException unused) {
            Log.w("TtmlParser", "Ignoring malformed tts extent: ".concat(attributeValue));
            return null;
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final void parse(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        DatabaseDao_Impl.AnonymousClass17.toCuesWithTiming(parseToLegacySubtitle(bArr, i, i2), outputOptions, consumer);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final Subtitle parseToLegacySubtitle(byte[] bArr, int i, int i2) throws XmlPullParserException, NumberFormatException, IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.xmlParserFactory.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new TtmlRegion("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            FabPlacement ttsExtent = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            FrameAndTickRate frameAndTickRates = DEFAULT_FRAME_AND_TICK_RATE;
            int i3 = 0;
            int cellRows = 15;
            ImageLoader$Builder imageLoader$Builder = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                TtmlNode ttmlNode = (TtmlNode) arrayDeque.peek();
                if (i3 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            frameAndTickRates = parseFrameAndTickRates(xmlPullParserNewPullParser);
                            cellRows = parseCellRows(xmlPullParserNewPullParser);
                            ttsExtent = parseTtsExtent(xmlPullParserNewPullParser);
                        }
                        FrameAndTickRate frameAndTickRate = frameAndTickRates;
                        FabPlacement fabPlacement = ttsExtent;
                        int i4 = cellRows;
                        if (isSupportedTag(name)) {
                            if ("head".equals(name)) {
                                parseHeader(xmlPullParserNewPullParser, map, i4, fabPlacement, map2, map3);
                            } else {
                                try {
                                    TtmlNode node = parseNode(xmlPullParserNewPullParser, ttmlNode, map2, frameAndTickRate);
                                    arrayDeque.push(node);
                                    if (ttmlNode != null) {
                                        ArrayList arrayList = ttmlNode.children;
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            ttmlNode.children = arrayList;
                                        }
                                        arrayList.add(node);
                                    }
                                } catch (SubtitleDecoderException e) {
                                    Log.w("TtmlParser", "Suppressing parser error", e);
                                }
                            }
                            cellRows = i4;
                            ttsExtent = fabPlacement;
                            frameAndTickRates = frameAndTickRate;
                        } else {
                            Log.i("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i3++;
                        cellRows = i4;
                        ttsExtent = fabPlacement;
                        frameAndTickRates = frameAndTickRate;
                    } else if (eventType == 4) {
                        ttmlNode.getClass();
                        TtmlNode ttmlNodeBuildTextNode = TtmlNode.buildTextNode(xmlPullParserNewPullParser.getText());
                        ArrayList arrayList2 = ttmlNode.children;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            ttmlNode.children = arrayList2;
                        }
                        arrayList2.add(ttmlNodeBuildTextNode);
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            TtmlNode ttmlNode2 = (TtmlNode) arrayDeque.peek();
                            ttmlNode2.getClass();
                            imageLoader$Builder = new ImageLoader$Builder(ttmlNode2, map, map2, map3);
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
            imageLoader$Builder.getClass();
            return imageLoader$Builder;
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new IllegalStateException("Unable to decode source", e3);
        }
    }
}

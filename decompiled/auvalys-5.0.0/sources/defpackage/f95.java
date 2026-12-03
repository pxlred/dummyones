package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import java.util.HashMap;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f95 {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public int k;
    public int l;
    public float m;

    public f95(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.h = z2;
        this.e = z4;
        this.f = z5;
        this.i = z6;
        this.j = tj5.j(str2);
        this.m = -3.4028235E38f;
        this.k = -1;
        this.l = -1;
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(ao9.e(i, widthAlignment) * widthAlignment, ao9.e(i2, heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        double dFloor = Math.floor(d);
        if (!videoCapabilities.areSizeAndRateSupported(i3, i4, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static f95 i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean zIsFeatureSupported = codecCapabilities.isFeatureSupported("adaptive-playback");
        codecCapabilities.isFeatureSupported("tunneled-playback");
        boolean zIsFeatureSupported2 = codecCapabilities.isFeatureSupported("secure-playback");
        if (Build.VERSION.SDK_INT < 35 || !codecCapabilities.isFeatureSupported("detached-surface")) {
            z4 = false;
        } else {
            String str4 = Build.MANUFACTURER;
            if (!str4.equals("Xiaomi") && !str4.equals("OPPO") && !str4.equals("realme") && !str4.equals("motorola") && !str4.equals("LENOVO")) {
                z4 = true;
            }
        }
        return new f95(str, str2, str3, codecCapabilities, z, z2, z3, zIsFeatureSupported, zIsFeatureSupported2, z4);
    }

    public final xt1 b(jx2 jx2Var, jx2 jx2Var2) {
        jx2 jx2Var3;
        jx2 jx2Var4;
        int i;
        String str = jx2Var.o;
        v81 v81Var = jx2Var.E;
        String str2 = jx2Var2.o;
        v81 v81Var2 = jx2Var2.E;
        int i2 = !Objects.equals(str, str2) ? 8 : 0;
        if (this.j) {
            if (jx2Var.A != jx2Var2.A) {
                i2 |= 1024;
            }
            boolean z = (jx2Var.v == jx2Var2.v && jx2Var.w == jx2Var2.w) ? false : true;
            if (!this.e && z) {
                i2 |= 512;
            }
            if ((!v81.g(v81Var) || !v81.g(v81Var2)) && !Objects.equals(v81Var, v81Var2)) {
                i2 |= 2048;
            }
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !jx2Var.c(jx2Var2)) {
                i2 |= 2;
            }
            int i3 = jx2Var.x;
            if (i3 != -1 && (i = jx2Var.y) != -1 && i3 == jx2Var2.x && i == jx2Var2.y && z) {
                i2 |= 2;
            }
            if (i2 == 0 && Objects.equals(jx2Var2.o, "video/dolby-vision")) {
                Pair pairB = a71.b(jx2Var);
                Pair pairB2 = a71.b(jx2Var2);
                if (pairB == null || pairB2 == null || !((Integer) pairB.first).equals(pairB2.first)) {
                    i2 |= 2;
                }
            }
            if (i2 == 0) {
                return new xt1(this.a, jx2Var, jx2Var2, jx2Var.c(jx2Var2) ? 3 : 2, 0);
            }
            jx2Var3 = jx2Var;
            jx2Var4 = jx2Var2;
        } else {
            jx2Var3 = jx2Var;
            jx2Var4 = jx2Var2;
            if (jx2Var3.G != jx2Var4.G) {
                i2 |= 4096;
            }
            if (jx2Var3.H != jx2Var4.H) {
                i2 |= 8192;
            }
            if (jx2Var3.I != jx2Var4.I) {
                i2 |= 16384;
            }
            String str3 = this.b;
            if (i2 == 0 && (str3.equals("audio/mp4a-latm") || str3.equals("audio/ac4"))) {
                Pair pairB3 = a71.b(jx2Var3);
                Pair pairB4 = a71.b(jx2Var4);
                if (pairB3 != null && pairB4 != null) {
                    int iIntValue = ((Integer) pairB3.first).intValue();
                    int iIntValue2 = ((Integer) pairB4.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new xt1(this.a, jx2Var3, jx2Var4, 3, 0);
                    }
                    if (str3.equals("audio/ac4") && pairB3.equals(pairB4)) {
                        return new xt1(this.a, jx2Var3, jx2Var4, 3, 0);
                    }
                }
            }
            if (i2 == 0 && (str3.equals("audio/eac3-joc") || str3.equals("audio/eac3"))) {
                return new xt1(this.a, jx2Var3, jx2Var4, 3, 0);
            }
            if (!jx2Var3.c(jx2Var4)) {
                i2 |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new xt1(this.a, jx2Var3, jx2Var4, 1, 0);
            }
        }
        return new xt1(this.a, jx2Var3, jx2Var4, 0, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(Context context, jx2 jx2Var, boolean z) {
        Pair pairB = a71.b(jx2Var);
        String str = jx2Var.o;
        String str2 = this.c;
        if (str != null && str.equals("video/mv-hevc")) {
            String strK = tj5.k(str2);
            if (!strK.equals("video/mv-hevc")) {
                if (strK.equals("video/hevc")) {
                    HashMap map = o95.a;
                    String strP0 = oz.p0(jx2Var.r);
                    if (strP0 == null) {
                        pairB = null;
                    } else {
                        String strTrim = strP0.trim();
                        String str3 = ao9.a;
                        pairB = a71.c(strP0, strTrim.split("\\.", -1), jx2Var.E);
                    }
                }
                if (pairB != null) {
                }
            }
        } else if (pairB != null) {
            int iIntValue = ((Integer) pairB.first).intValue();
            int iIntValue2 = ((Integer) pairB.second).intValue();
            boolean zEquals = "video/dolby-vision".equals(str);
            String str4 = this.b;
            if (zEquals) {
                str4.getClass();
                switch (str4) {
                    case "video/av01":
                    case "video/hevc":
                        iIntValue = 2;
                        break;
                    case "video/avc":
                        iIntValue = 8;
                        break;
                }
                iIntValue2 = 0;
            }
            if (this.j || str4.equals("audio/ac4") || iIntValue == 42) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = codecCapabilities.profileLevels;
                if (codecProfileLevelArr == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                if (str4.equals("audio/ac4") && codecProfileLevelArr.length == 0) {
                    MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                    int i = (audioCapabilities != null ? audioCapabilities.getMaxInputChannelCount() : 2) > 18 ? 16 : 8;
                    codecProfileLevelArr = context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? new MediaCodecInfo.CodecProfileLevel[]{o95.b(1026, i)} : new MediaCodecInfo.CodecProfileLevel[]{o95.b(257, i), o95.b(513, i), o95.b(514, i), o95.b(1026, i), o95.b(1028, i)};
                }
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                    if (codecProfileLevel.profile == iIntValue && (codecProfileLevel.level >= iIntValue2 || !z)) {
                        if ("video/hevc".equals(str4) && 2 == iIntValue) {
                            String str5 = Build.DEVICE;
                            if ("sailfish".equals(str5) || "marlin".equals(str5)) {
                            }
                        }
                    }
                }
                h("codec.profileLevel, " + jx2Var.k + ", " + str2);
                return false;
            }
        }
        return true;
    }

    public final boolean d(jx2 jx2Var) {
        return (Objects.equals(jx2Var.o, "audio/flac") && jx2Var.I == 22 && Build.VERSION.SDK_INT < 34 && this.a.equals("c2.android.flac.decoder")) ? false : true;
    }

    public final boolean e(Context context, jx2 jx2Var) {
        int i;
        String str = jx2Var.o;
        String str2 = this.b;
        if ((!str2.equals(str) && !str2.equals(o95.c(jx2Var))) || !c(context, jx2Var, true) || !d(jx2Var)) {
            return false;
        }
        if (this.j) {
            int i2 = jx2Var.v;
            if (i2 > 0 && (i = jx2Var.w) > 0) {
                return g(jx2Var.z, i2, i);
            }
        } else {
            int i3 = jx2Var.H;
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
            if (i3 != -1) {
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    h("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i3)) {
                    h("sampleRate.support, " + i3);
                    return false;
                }
            }
            int i4 = jx2Var.G;
            if (i4 != -1) {
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    h("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2)) {
                    int i5 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
                    r55.p0("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.a + ", [" + maxInputChannelCount + " to " + i5 + "]");
                    maxInputChannelCount = i5;
                }
                if (maxInputChannelCount < i4) {
                    h("channelCount.support, " + i4);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean f(jx2 jx2Var) {
        if (this.j) {
            return this.e;
        }
        Pair pairB = a71.b(jx2Var);
        return pairB != null && ((Integer) pairB.first).intValue() == 42;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(double d, int i, int i2) {
        Boolean bool;
        MediaCodecInfo.VideoCapabilities videoCapabilities = this.d.getVideoCapabilities();
        if (videoCapabilities == null) {
            h("sizeAndRate.vCaps");
            return false;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            int iA = (i3 < 29 || ((bool = n62.b) != null && bool.booleanValue())) ? 0 : fq.a(videoCapabilities, i, i2, d);
            if (iA != 2) {
                if (iA == 1) {
                    StringBuilder sbU = u06.u("sizeAndRate.cover, ", i, "x", i2, "@");
                    sbU.append(d);
                    h(sbU.toString());
                    return false;
                }
                if (!a(videoCapabilities, i, i2, d)) {
                }
            }
        } else if (!a(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                String str = this.a;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && a(videoCapabilities, i2, i, d)) {
                    StringBuilder sbU2 = u06.u("sizeAndRate.rotated, ", i, "x", i2, "@");
                    sbU2.append(d);
                    StringBuilder sbO = um2.o("AssumedSupport [", sbU2.toString(), "] [", str, ", ");
                    sbO.append(this.b);
                    sbO.append("] [");
                    sbO.append(ao9.a);
                    sbO.append("]");
                    r55.J("MediaCodecInfo", sbO.toString());
                    return true;
                }
            }
            StringBuilder sbU3 = u06.u("sizeAndRate.support, ", i, "x", i2, "@");
            sbU3.append(d);
            h(sbU3.toString());
            return false;
        }
        return true;
    }

    public final void h(String str) {
        r55.J("MediaCodecInfo", "NoSupport [" + str + "] [" + this.a + ", " + this.b + "] [" + ao9.a + "]");
    }

    public final String toString() {
        return this.a;
    }
}

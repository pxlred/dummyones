package defpackage;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uv1 implements x61 {
    public final Context X;
    public kq9 Y;
    public bz Z;

    public uv1(Context context) {
        this.X = context.getApplicationContext();
        this.Y = kq9.l;
        this.Z = bz.b;
    }

    public static gm2 a(jx2 jx2Var, String str) {
        return gm2.c(new IllegalArgumentException(str), 4003, new oh1(jx2Var.toString(), tj5.j(jx2Var.o), false, (String) null));
    }

    public static gm2 b(jx2 jx2Var, boolean z) {
        String str;
        v81 v81Var = jx2Var.E;
        if (z && v81.h(v81Var)) {
            str = "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: " + v81Var;
        } else {
            str = "No MIME type is supported by both encoder and muxer.";
        }
        return gm2.c(new IllegalArgumentException(str), 4003, new oh1(jx2Var.toString(), z, false, (String) null));
    }

    public static fm3 c(fm3 fm3Var, vv1 vv1Var) {
        ArrayList arrayList = new ArrayList(fm3Var.size());
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < fm3Var.size(); i2++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) fm3Var.get(i2);
            int iE = vv1Var.e(mediaCodecInfo);
            if (iE != Integer.MAX_VALUE) {
                if (iE < i) {
                    arrayList.clear();
                    arrayList.add(mediaCodecInfo);
                    i = iE;
                } else if (iE == i) {
                    arrayList.add(mediaCodecInfo);
                }
            }
        }
        return fm3.k(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02a2  */
    @Override // defpackage.x61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y61 G(jx2 jx2Var, LogSessionId logSessionId) throws gm2 {
        fm3 fm3VarF;
        String strK;
        int i;
        int i2;
        jx2 jx2Var2 = jx2Var;
        if (jx2Var2.z == -1.0f || (Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse"))) {
            ix2 ix2VarA = jx2Var2.a();
            ix2VarA.y = 30.0f;
            jx2Var2 = new jx2(ix2VarA);
        }
        int i3 = jx2Var2.w;
        int i4 = jx2Var2.v;
        final String str = jx2Var2.o;
        v81 v81Var = jx2Var2.E;
        if (str == null) {
            throw b(jx2Var2, true);
        }
        w02.A(i4 != -1);
        w02.A(i3 != -1);
        w02.A(jx2Var2.A == 0);
        kq9 kq9Var = this.Y;
        int i5 = kq9Var.d;
        int i6 = kq9Var.c;
        int width = kq9Var.a;
        fm3 fm3VarE = se2.e(str);
        tt6 tt6Var = new tt6() { // from class: re2
            /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
            @Override // defpackage.tt6
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final boolean apply(Object obj) {
                boolean zIsSoftwareOnly;
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                gt gtVar = se2.a;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 29) {
                    return mediaCodecInfo.isHardwareAccelerated();
                }
                if (i7 >= 29) {
                    zIsSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
                } else if (tj5.g(str)) {
                    zIsSoftwareOnly = true;
                } else {
                    String strD1 = s38.d1(mediaCodecInfo.getName());
                    if (strD1.startsWith("arc.") || (!strD1.startsWith("omx.google.") && !strD1.startsWith("omx.ffmpeg.") && ((!strD1.startsWith("omx.sec.") || !strD1.contains(".sw.")) && !strD1.equals("omx.qcom.video.decoder.hevcswvdec") && !strD1.startsWith("c2.android.") && !strD1.startsWith("c2.google.") && (strD1.startsWith("omx.") || strD1.startsWith("c2."))))) {
                        zIsSoftwareOnly = false;
                    }
                }
                return !zIsSoftwareOnly;
            }
        };
        fm3VarE.getClass();
        f14 f14Var = new f14(fm3VarE, tt6Var);
        if (f14Var instanceof Collection) {
            fm3VarF = fm3.k((Collection) f14Var);
        } else {
            g14 g14Var = (g14) f14Var.iterator();
            if (g14Var.hasNext()) {
                Object next = g14Var.next();
                if (g14Var.hasNext()) {
                    cm3 cm3Var = new cm3(4);
                    cm3Var.c(next);
                    while (g14Var.hasNext()) {
                        cm3Var.c(g14Var.next());
                    }
                    fm3VarF = cm3Var.f();
                } else {
                    fm3VarF = fm3.n(next);
                }
            } else {
                fm3VarF = jd7.i0;
            }
        }
        if (!fm3VarF.isEmpty()) {
            fm3VarE = fm3VarF;
        }
        wv1 wv1Var = null;
        if (!fm3VarE.isEmpty()) {
            fm3 fm3VarK = (Build.VERSION.SDK_INT < 33 || !v81.h(v81Var)) ? fm3.k(fm3VarE) : c(fm3VarE, new tc((Object) str, (Object) v81Var, (byte) 7));
            if (!fm3VarK.isEmpty()) {
                fm3 fm3VarC = c(fm3VarK, new tv1(i4, i3, str));
                if (!fm3VarC.isEmpty()) {
                    Size sizeG = se2.g((MediaCodecInfo) fm3VarC.get(0), str, i4, i3);
                    sizeG.getClass();
                    if (width == -1 && (width = jx2Var2.h) == -1) {
                        width = (int) (sizeG.getWidth() * sizeG.getHeight() * jx2Var2.z * 0.07d * 2.0d);
                    }
                    byte b = 0;
                    fm3 fm3VarC2 = c(fm3VarC, new rv1(str, width, b));
                    if (!fm3VarC2.isEmpty()) {
                        fm3 fm3VarC3 = c(fm3VarC2, new sv1(str, kq9Var.b ? 1 : 0, b));
                        if (!fm3VarC3.isEmpty()) {
                            boolean z = kq9Var.b;
                            float f = kq9Var.e;
                            int i7 = kq9Var.f;
                            int i8 = kq9Var.g;
                            long j = kq9Var.h;
                            int i9 = kq9Var.i;
                            int i10 = kq9Var.j;
                            int i11 = kq9Var.k;
                            ix2 ix2VarA2 = jx2Var2.a();
                            ix2VarA2.n = tj5.k(str);
                            ix2VarA2.u = sizeG.getWidth();
                            ix2VarA2.v = sizeG.getHeight();
                            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) fm3VarC3.get(0);
                            MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                            videoCapabilities.getClass();
                            int iIntValue = ((Integer) videoCapabilities.getBitrateRange().clamp(Integer.valueOf(width))).intValue();
                            ix2VarA2.h = iIntValue;
                            if (i6 == -1 || i5 == -1 || i5 > se2.b(mediaCodecInfo, str, i6)) {
                                i = -1;
                                i2 = -1;
                            } else {
                                i2 = i5;
                                i = i6;
                            }
                            wv1Var = new wv1(mediaCodecInfo, new jx2(ix2VarA2), new kq9(iIntValue, z ? 1 : 0, i, i2, f, i7, i8, j, i9, i10, i11));
                        }
                    }
                }
            }
        }
        if (wv1Var == null) {
            throw a(jx2Var2, "The requested video encoding format is not supported.");
        }
        MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) wv1Var.Y;
        jx2 jx2Var3 = (jx2) wv1Var.Z;
        kq9 kq9Var2 = wv1Var.i0;
        String str2 = jx2Var3.o;
        str2.getClass();
        int i12 = kq9Var2.a;
        ix2 ix2VarA3 = jx2Var3.a();
        ix2VarA3.h = i12;
        jx2 jx2Var4 = new jx2(ix2VarA3);
        MediaFormat mediaFormatA = f72.A(jx2Var4);
        boolean z2 = kq9Var2.b;
        int i13 = kq9Var2.d;
        mediaFormatA.setInteger("bitrate-mode", z2 ? 1 : 0);
        mediaFormatA.setInteger("frame-rate", Math.round(jx2Var4.z));
        int i14 = kq9Var2.c;
        if (i14 != -1 && i13 != -1) {
            mediaFormatA.setInteger("profile", i14);
            mediaFormatA.setInteger("level", i13);
        } else if (v81.h(v81Var)) {
            v81Var.getClass();
            mediaFormatA.setInteger("profile", ((Integer) se2.d(v81Var.c, str2).get(0)).intValue());
        }
        if (str2.equals("video/avc")) {
            int i15 = Build.VERSION.SDK_INT;
            int iIntValue2 = 8;
            if (i15 >= 29) {
                if (v81Var != null) {
                    jd7 jd7VarD = se2.d(v81Var.c, "video/avc");
                    if (!jd7VarD.isEmpty()) {
                        iIntValue2 = ((Integer) jd7VarD.get(0)).intValue();
                    }
                }
                int iB = se2.b(mediaCodecInfo2, "video/avc", iIntValue2);
                if (iB != -1) {
                    mediaFormatA.setInteger("profile", iIntValue2);
                    if (!mediaFormatA.containsKey("level")) {
                        mediaFormatA.setInteger("level", iB);
                    }
                }
            } else if (i15 == 27) {
                String str3 = Build.DEVICE;
                if (str3.equals("ASUS_X00T_3") || str3.equals("TC77")) {
                    int iB2 = se2.b(mediaCodecInfo2, "video/avc", 1);
                    w02.L(iB2 != -1);
                    mediaFormatA.setInteger("profile", 1);
                    if (!mediaFormatA.containsKey("level")) {
                        mediaFormatA.setInteger("level", iB2);
                    }
                } else {
                    int iB3 = se2.b(mediaCodecInfo2, "video/avc", 8);
                    if (iB3 != -1) {
                        mediaFormatA.setInteger("profile", 8);
                        if (!mediaFormatA.containsKey("level")) {
                            mediaFormatA.setInteger("level", iB3);
                        }
                        mediaFormatA.setInteger("latency", 1);
                    }
                }
            }
        }
        int i16 = Build.VERSION.SDK_INT;
        if (i16 < 31 || !v81.h(v81Var)) {
            mediaFormatA.setInteger("color-format", 2130708361);
        } else {
            if (!fm3.k(i52.i(mediaCodecInfo2.getCapabilitiesForType(str2).colorFormats)).contains(2130750114)) {
                throw a(jx2Var2, "Encoding HDR is not supported on this device.");
            }
            mediaFormatA.setInteger("color-format", 2130750114);
        }
        mediaFormatA.setFloat("i-frame-interval", kq9Var2.e);
        int i17 = kq9Var2.f;
        int i18 = kq9Var2.g;
        if (i17 == -1 && i18 == -1) {
            mediaFormatA.setInteger("priority", 1);
            if (i16 == 26) {
                mediaFormatA.setInteger("operating-rate", 30);
            } else if (i16 < 31 || i16 > 34 || !(Build.SOC_MODEL.equals("SM8550") || Build.SOC_MODEL.equals("SM7450") || Build.SOC_MODEL.equals("SM6450") || Build.SOC_MODEL.equals("SC9863A") || Build.SOC_MODEL.equals("T612") || Build.SOC_MODEL.equals("T606") || Build.SOC_MODEL.equals("T603"))) {
                mediaFormatA.setInteger("operating-rate", Integer.MAX_VALUE);
            } else {
                mediaFormatA.setInteger("operating-rate", 1000);
            }
        } else {
            if (i17 != -2) {
                mediaFormatA.setInteger("operating-rate", i17);
            }
            if (i18 != -2) {
                mediaFormatA.setInteger("priority", i18);
            }
        }
        long j2 = kq9Var2.h;
        if (j2 != -1) {
            mediaFormatA.setLong("repeat-previous-frame-after", j2);
        }
        if (i16 >= 35) {
            mediaFormatA.setInteger("importance", Math.max(0, 2000));
            if (logSessionId != null) {
                hl8.q(mediaFormatA, logSessionId);
            }
        }
        int i19 = kq9Var2.i;
        if (i16 >= 29 && i19 != -1) {
            mediaFormatA.setInteger("max-bframes", i19);
        }
        int i20 = kq9Var2.j;
        int i21 = kq9Var2.k;
        if (i16 >= 29 && i20 >= 0) {
            if (i20 == 0) {
                strK = "none";
            } else if (i21 > 0) {
                Locale locale = Locale.ROOT;
                strK = u06.j(i20, i21, "android.generic.", "+");
            } else {
                Locale locale2 = Locale.ROOT;
                strK = u06.k(i20, "android.generic.");
            }
            mediaFormatA.setString("ts-schema", strK);
        }
        return new yu1(this.X, jx2Var4, mediaFormatA, mediaCodecInfo2.getName(), false, null);
    }

    @Override // defpackage.x61
    public y61 d(jx2 jx2Var, LogSessionId logSessionId) throws gm2 {
        yq3 yq3Var;
        bz bzVar = this.Z;
        jx2 jx2Var2 = jx2Var;
        if (jx2Var2.j == -1) {
            ix2 ix2VarA = jx2Var2.a();
            ix2VarA.h = 131072;
            jx2Var2 = new jx2(ix2VarA);
        }
        String str = jx2Var2.o;
        if (str == null) {
            throw b(jx2Var2, false);
        }
        MediaFormat mediaFormatA = f72.A(jx2Var2);
        fm3 fm3VarE = se2.e(str);
        if (fm3VarE.isEmpty()) {
            throw a(jx2Var2, "No audio media codec found");
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) fm3VarE.get(0);
        int i = jx2Var2.H;
        if (fm3VarE.isEmpty()) {
            yq3Var = null;
        } else {
            ArrayList arrayList = new ArrayList(fm3VarE.size());
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < fm3VarE.size(); i3++) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) fm3VarE.get(i3);
                int iAbs = Math.abs(se2.c(mediaCodecInfo2, str, i) - i);
                if (iAbs != Integer.MAX_VALUE) {
                    if (iAbs < i2) {
                        arrayList.clear();
                        arrayList.add(mediaCodecInfo2);
                        i2 = iAbs;
                    } else if (iAbs == i2) {
                        arrayList.add(mediaCodecInfo2);
                    }
                }
            }
            MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) fm3.k(arrayList).get(0);
            int iC = se2.c(mediaCodecInfo3, str, i);
            ix2 ix2VarA2 = jx2Var2.a();
            ix2VarA2.G = iC;
            yq3Var = new yq3(mediaCodecInfo3, new jx2(ix2VarA2), (byte) 16);
        }
        if (yq3Var != null) {
            mediaCodecInfo = (MediaCodecInfo) yq3Var.Y;
            jx2Var2 = (jx2) yq3Var.Z;
            mediaFormatA = f72.A(jx2Var2);
        }
        jx2 jx2Var3 = jx2Var2;
        MediaFormat mediaFormat = mediaFormatA;
        int i4 = bzVar.a;
        if (i4 != -1) {
            mediaFormat.setInteger("bitrate", i4);
        }
        if (Build.VERSION.SDK_INT >= 35 && logSessionId != null) {
            hl8.q(mediaFormat, logSessionId);
        }
        return new yu1(this.X, jx2Var3, mediaFormat, mediaCodecInfo.getName(), false, null);
    }

    @Override // defpackage.x61
    public boolean f() {
        return !this.Y.equals(kq9.l);
    }

    @Override // defpackage.x61
    public boolean x() {
        return !(this.Z == bz.b);
    }

    public uv1(uv1 uv1Var) {
        this.X = uv1Var.X;
        this.Y = uv1Var.Y;
        this.Z = uv1Var.Z;
    }
}

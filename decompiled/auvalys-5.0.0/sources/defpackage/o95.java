package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class o95 {
    public static final HashMap a = new HashMap();

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            Collections.sort(arrayList, new dd1(new w65((byte) 2), (byte) 4));
        }
        if (Build.VERSION.SDK_INT >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((f95) arrayList.get(0)).a)) {
            return;
        }
        arrayList.add((f95) arrayList.remove(0));
    }

    public static MediaCodecInfo.CodecProfileLevel b(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    public static String c(jx2 jx2Var) {
        Pair pairB;
        String str = jx2Var.o;
        String str2 = jx2Var.o;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(str2) && (pairB = a71.b(jx2Var)) != null) {
            int iIntValue = ((Integer) pairB.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                v81 v81Var = jx2Var.E;
                if (v81Var != null && v81Var.c == 6 && v81Var.b == 1) {
                    return null;
                }
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str2)) {
            return "video/hevc";
        }
        return null;
    }

    public static String d(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    public static synchronized List e(String str, boolean z, boolean z2) {
        try {
            l95 l95Var = new l95(str, z, z2);
            HashMap map = a;
            List list = (List) map.get(l95Var);
            if (list != null) {
                return list;
            }
            ArrayList arrayListF = f(l95Var, new jd1(z, z2, str.equals("video/mv-hevc")));
            if (z) {
                arrayListF.isEmpty();
            }
            a(str, arrayListF);
            fm3 fm3VarK = fm3.k(arrayListF);
            map.put(l95Var, fm3VarK);
            return fm3VarK;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(l95 l95Var, jd1 jd1Var) throws Exception {
        String strD;
        String str;
        int i;
        l95 l95Var2 = l95Var;
        int i2 = jd1Var.Y;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = l95Var2.a;
            boolean z = l95Var2.b;
            MediaCodecInfo[] codecInfos = (MediaCodecInfo[]) jd1Var.Z;
            if (codecInfos == null) {
                codecInfos = new MediaCodecList(i2).getCodecInfos();
                jd1Var.Z = codecInfos;
            }
            int length = codecInfos.length;
            int i3 = 0;
            while (i3 < length) {
                MediaCodecInfo[] codecInfos2 = (MediaCodecInfo[]) jd1Var.Z;
                if (codecInfos2 == null) {
                    codecInfos2 = new MediaCodecList(i2).getCodecInfos();
                    jd1Var.Z = codecInfos2;
                }
                MediaCodecInfo mediaCodecInfo = codecInfos2[i3];
                int i4 = Build.VERSION.SDK_INT;
                if (i4 < 29 || !mediaCodecInfo.isAlias()) {
                    int i5 = i3;
                    String name = mediaCodecInfo.getName();
                    if (!mediaCodecInfo.isEncoder() && (strD = d(mediaCodecInfo, name, str2)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(strD);
                            boolean zIsFeatureSupported = capabilitiesForType.isFeatureSupported("tunneled-playback");
                            boolean zIsFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                            boolean z2 = l95Var2.c;
                            if ((z2 || !zIsFeatureRequired) && (!z2 || zIsFeatureSupported)) {
                                boolean zIsFeatureSupported2 = capabilitiesForType.isFeatureSupported("secure-playback");
                                boolean zIsFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                                if ((z || !zIsFeatureRequired2) && (!z || zIsFeatureSupported2)) {
                                    boolean zIsVendor = true;
                                    boolean zIsHardwareAccelerated = i4 >= 29 ? mediaCodecInfo.isHardwareAccelerated() : !h(mediaCodecInfo, str2);
                                    i = i5;
                                    boolean zH = h(mediaCodecInfo, str2);
                                    boolean z3 = zIsHardwareAccelerated;
                                    if (i4 >= 29) {
                                        zIsVendor = mediaCodecInfo.isVendor();
                                    } else {
                                        String strD1 = s38.d1(mediaCodecInfo.getName());
                                        if (strD1.startsWith("omx.google.") || strD1.startsWith("c2.android.") || strD1.startsWith("c2.google.")) {
                                            zIsVendor = false;
                                        }
                                    }
                                    if (z != zIsFeatureSupported2) {
                                        continue;
                                    } else {
                                        str = strD;
                                        try {
                                            arrayList.add(f95.i(name, str2, str, capabilitiesForType, z3, zH, zIsVendor));
                                        } catch (Exception e) {
                                            e = e;
                                            r55.M("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                            throw e;
                                        }
                                    }
                                } else {
                                    i = i5;
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str = strD;
                        }
                    }
                } else {
                    i = i3;
                }
                i3 = i + 1;
                l95Var2 = l95Var;
            }
            return arrayList;
        } catch (Exception e3) {
            throw new m95("Failed to query underlying media codecs", e3);
        }
    }

    public static jd7 g(j95 j95Var, jx2 jx2Var, boolean z, boolean z2) {
        List listE;
        List listE2 = j95Var.e(jx2Var.o, z, z2);
        String strC = c(jx2Var);
        if (strC == null) {
            xt2 xt2Var = fm3.Y;
            listE = jd7.i0;
        } else {
            listE = j95Var.e(strC, z, z2);
        }
        cm3 cm3VarJ = fm3.j();
        cm3VarJ.d(listE2);
        cm3VarJ.d(listE);
        return cm3VarJ.f();
    }

    public static boolean h(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (tj5.g(str)) {
            return true;
        }
        String strD1 = s38.d1(mediaCodecInfo.getName());
        if (strD1.startsWith("arc.")) {
            return false;
        }
        if (strD1.startsWith("omx.google.") || strD1.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strD1.startsWith("omx.sec.") && strD1.contains(".sw.")) || strD1.equals("omx.qcom.video.decoder.hevcswvdec") || strD1.startsWith("c2.android.") || strD1.startsWith("c2.google.")) {
            return true;
        }
        return (strD1.startsWith("omx.") || strD1.startsWith("c2.")) ? false : true;
    }
}

package defpackage;

import ai.onnxruntime.R;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.hardware.camera2.CameraCharacteristics;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.camera.camera2.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.core.graphics.drawable.IconCompat;
import com.auvalys.music.MainActivity;
import java.lang.reflect.InvocationTargetException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class f72 {
    public static hl3 a;
    public static hl3 b;
    public static hl3 c;
    public static hl3 d;
    public static hl3 e;

    public static MediaFormat A(jx2 jx2Var) {
        int i;
        MediaFormat mediaFormat = new MediaFormat();
        N(mediaFormat, "bitrate", jx2Var.j);
        N(mediaFormat, "max-bitrate", jx2Var.i);
        int i2 = jx2Var.G;
        N(mediaFormat, "channel-count", i2);
        int iQ = ao9.q(i2);
        if (iQ != 0) {
            mediaFormat.setInteger("channel-mask", iQ);
        }
        M(mediaFormat, jx2Var.E);
        String str = jx2Var.o;
        if (str != null) {
            mediaFormat.setString("mime", str);
        }
        String str2 = jx2Var.k;
        if (str2 != null) {
            mediaFormat.setString("codecs-string", str2);
        }
        float f = jx2Var.z;
        if (f != -1.0f) {
            mediaFormat.setFloat("frame-rate", f);
        }
        N(mediaFormat, "width", jx2Var.v);
        N(mediaFormat, "height", jx2Var.w);
        W(mediaFormat, jx2Var.r);
        int i3 = jx2Var.I;
        if (i3 != -1) {
            N(mediaFormat, "exo-pcm-encoding-int", i3);
            if (i3 == 0) {
                i = 0;
            } else if (i3 != 2) {
                i = 3;
                if (i3 != 3) {
                    i = 4;
                    if (i3 != 4) {
                        i = 21;
                        if (i3 != 21) {
                            i = 22;
                            if (i3 == 22) {
                            }
                        }
                    }
                }
            } else {
                i = 2;
            }
            mediaFormat.setInteger("pcm-encoding", i);
        }
        String str3 = jx2Var.d;
        if (str3 != null) {
            mediaFormat.setString("language", str3);
        }
        N(mediaFormat, "max-input-size", jx2Var.p);
        N(mediaFormat, "sample-rate", jx2Var.H);
        N(mediaFormat, "caption-service-number", jx2Var.L);
        mediaFormat.setInteger("rotation-degrees", jx2Var.A);
        int i4 = jx2Var.e;
        int i5 = 1;
        mediaFormat.setInteger("is-autoselect", (i4 & 4) != 0 ? 1 : 0);
        mediaFormat.setInteger("is-default", (i4 & 1) != 0 ? 1 : 0);
        mediaFormat.setInteger("is-forced-subtitle", (i4 & 2) != 0 ? 1 : 0);
        mediaFormat.setInteger("encoder-delay", jx2Var.J);
        mediaFormat.setInteger("encoder-padding", jx2Var.K);
        float f2 = jx2Var.B;
        mediaFormat.setFloat("exo-pixel-width-height-ratio-float", f2);
        int i6 = 1073741824;
        if (f2 < 1.0f) {
            i5 = (int) (f2 * 1.0737418E9f);
        } else if (f2 > 1.0f) {
            i6 = (int) (1.0737418E9f / f2);
            i5 = 1073741824;
        } else {
            i6 = 1;
        }
        mediaFormat.setInteger("sar-width", i5);
        mediaFormat.setInteger("sar-height", i6);
        String str4 = jx2Var.a;
        if (str4 != null) {
            try {
                mediaFormat.setInteger("track-id", Integer.parseInt(str4));
            } catch (NumberFormatException unused) {
            }
        }
        return mediaFormat;
    }

    public static final void B(wp7 wp7Var, kk7 kk7Var, boolean z) {
        l0 l0Var = wp7Var.e;
        u6 u6Var = u6.a;
        u6.c(wp7Var.a, new sn4(l0Var, kk7Var, (byte) 1), z);
    }

    public static final String C(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static String D(String str) {
        switch (str.hashCode()) {
            case -1929091532:
                if (str.equals("explicit")) {
                    return "24,24,0;S1.6,rr|M6.0 3.2H18.2a2.8 2.8 0 0 1 2.8 2.8V18.2a2.8 2.8 0 0 1-2.8 2.8H6.0a2.8 2.8 0 0 1-2.8-2.8V6.0a2.8 2.8 0 0 1 2.8-2.8Z;S1.5,sm|M16.1 8.65H10.1V16.2H16.1;S1.5,sm|M10.1 12.4H14.9";
                }
                return null;
            case -1884274053:
                if (str.equals("storage")) {
                    return "512,512,0;S32,rr|M80 112a176 80 0 1 0 352 0a176 80 0 1 0 -352 0Z;S32,rr|M432 112v288c0 44.183-78.798 80-176 80S80 444.183 80 400V112;S32,rr|M432 256c0 44.183-78.798 80-176 80S80 300.183 80 256";
                }
                return null;
            case -1806623555:
                if (str.equals("slow_video")) {
                    return "512,512,0;S32,bm|M448 256c0-106-86-192-192-192S64 150 64 256s86 192 192 192 192-86 192-192z;F0,bm|M216.32 334.44l114.45-69.14a10.89 10.89 0 000-18.6l-114.45-69.14a10.78 10.78 0 00-16.32 9.31v138.26a10.78 10.78 0 0016.32 9.31z";
                }
                return null;
            case -1716919957:
                if (str.equals("thumb_down")) {
                    return "512,512,0;S32,rr|M192 53.84S208 48 256 48s74 16 96 32h64a64 64 0 0164 64v48a64 64 0 01-64 64h-30a32.34 32.34 0 00-27.37 15.4S350 290.19 324 335.22 248 448 240 464c-29 0-43-22-34-47.71 10.28-29.39 23.71-54.38 27.46-87.09.54-4.78-3.14-12-8-12L96 307;S32,bm|M96 241l80 2c20 1.84 32 12.4 32 30h0c0 17.6-14 28.84-32 30l-80 4c-17.6 0-32-16.4-32-34v-.17A32 32 0 0196 241zM64 176l112 2c18 .84 32 12.41 32 30h0c0 17.61-14 28.86-32 30l-112 2a32.1 32.1 0 01-32-32h0a32.1 32.1 0 0132-32zM112 48l64 3c21 1.84 32 11.4 32 29h0c0 17.6-14.4 30-32 30l-64 2a32.09 32.09 0 01-32-32h0a32.09 32.09 0 0132-32zM80 112l96 2c19 .84 32 12.4 32 30h0c0 17.6-13 28.84-32 30l-96 2a32.09 32.09 0 01-32-32h0a32.09 32.09 0 0132-32z";
                }
                return null;
            case -1552242998:
                if (str.equals("volume_off")) {
                    return "24,24,0;S1.5,rr|M3.0 9.1H7.6L11.9 5.4V18.6L7.6 14.9H3.0Z;S1.5,rr|M16.5 9.8V15.1;S1.5,rr|M20.2 9.8V15.1";
                }
                return null;
            case -1409097913:
                if (str.equals("artist")) {
                    return "24,24,0;S1.5,rr|M9 3.9a3.6 3.6 0 1 0 0 7.2a3.6 3.6 0 1 0 0-7.2Z;S1.5,rr|M2.6 20.6c0-3.9 2.9-6.6 6.4-6.6c1.6 0 3 .5 4.1 1.4;S1.5,rr|M17.6 17.3a1.9 1.9 0 1 0 0 3.8a1.9 1.9 0 1 0 0-3.8Z;S1.5,rr|M19.5 19.2V12.2c.4 1 1.3 1.6 2.4 1.8";
                }
                return null;
            case -1396673086:
                if (str.equals("backup")) {
                    return "512,512,0;S32,rr|M320 367.79h76c55 0 100-29.21 100-83.6s-53-81.47-96-83.6c-8.89-85.06-71-136.8-144-136.8-69 0-113.44 45.79-128 91.2-60 5.7-112 43.88-112 106.4s54 106.4 120 106.4h56;S32,rr|M320 255.79l-64-64-64 64M256 448.21V207.79";
                }
                return null;
            case -1368047326:
                if (str.equals("cached")) {
                    return "512,512,0;S32,br|M400 240c-8.89-89.54-71-144-144-144-69 0-113.44 48.2-128 96-60 6-112 43.59-112 112 0 66 54 112 120 112h260c55 0 100-27.44 100-88 0-59.82-53-85.76-96-88z;S32,rr|M317 208L209.2 336 163 284.8";
                }
                return null;
            case -1309148525:
                if (str.equals("explore")) {
                    return "512,512,0;S32,bm|M448 256c0-106-86-192-192-192S64 150 64 256s86 192 192 192 192-86 192-192z;F0,bm|M350.67 150.93l-117.2 46.88a64 64 0 00-35.66 35.66l-46.88 117.2a8 8 0 0010.4 10.4l117.2-46.88a64 64 0 0035.66-35.66l46.88-117.2a8 8 0 00-10.4-10.4zM256 280a24 24 0 1124-24 24 24 0 01-24 24z";
                }
                return null;
            case -1280109283:
                if (str.equals("phone_eq")) {
                    return "24,24,0;S1.5,rr|M7 2.8h10a2 2 0 0 1 2 2v14.4a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V4.8a2 2 0 0 1 2-2Z;S1.5,rr|M8.9 14.8v2.4;S1.5,rr|M12 8.8v8.4;S1.5,rr|M15.1 11.8v5.4";
                }
                return null;
            case -1196299650:
                if (str.equals("cloud_check")) {
                    return "512,512,0;S32,br|M400 240c-8.89-89.54-71-144-144-144-69 0-113.44 48.2-128 96-60 6-112 43.59-112 112 0 66 54 112 120 112h260c55 0 100-27.44 100-88 0-59.82-53-85.76-96-88z;S32,rr|M317 208L209.2 336 163 284.8";
                }
                return null;
            case -1179387371:
                if (str.equals("island")) {
                    return "512,512,0;S32,rr|M176 16h160a48 48 0 0 1 48 48v384a48 48 0 0 1 -48 48h-160a48 48 0 0 1 -48 -48v-384a48 48 0 0 1 48 -48Z;S32,rr|M176 16h24a8 8 0 018 8h0a16 16 0 0016 16h64a16 16 0 0016-16h0a8 8 0 018-8h24";
                }
                return null;
            case -1087772684:
                if (str.equals("lyrics")) {
                    return "24,24,0;S1.5,rr|M5.35 2.65H18.85a3 3 0 0 1 3 3V14.2a3 3 0 0 1-3 3H11.9L7.15 20.9V17.2H5.35a3 3 0 0 1-3-3V5.65a3 3 0 0 1 3-3Z;S1.5,rr|M6.6 7.65H18.1;S1.5,rr|M6.6 11.4H14.2";
                }
                return null;
            case -992211585:
                if (str.equals("android_auto")) {
                    return "512,512,0;S32,rr|M80 224l37.78-88.15C123.93 121.5 139.6 112 157.11 112h197.78c17.51 0 33.18 9.5 39.33 23.85L432 224M80 224h352v144H80zM112 368v32H80v-32M432 368v32h-32v-32;S32,rr|M128 288a16 16 0 1 0 32 0a16 16 0 1 0 -32 0Z;S32,rr|M352 288a16 16 0 1 0 32 0a16 16 0 1 0 -32 0Z";
                }
                return null;
            case -991808881:
                if (str.equals("people")) {
                    return "24,24,0;S1.5,rr|M9.5 4.9a3.2 3.2 0 1 0 0 6.4a3.2 3.2 0 1 0 0-6.4Z;S1.5,rr|M3 19.5c.4-3.6 3-5.6 6.5-5.6s6.1 2 6.5 5.6;S1.5,rr|M15.9 5.2a2.9 2.9 0 0 1 0 5.6;S1.5,rr|M17.6 14.2c2 .5 3.4 2.2 3.7 4.6";
                }
                return null;
            case -982462475:
                if (str.equals("trending_up")) {
                    return "512,512,0;S32,rr|M352 144h112v112;S32,rr|M48 368l121.37-121.37a32 32 0 0145.26 0l50.74 50.74a32 32 0 0045.26 0L448 160";
                }
                return null;
            case -934524953:
                if (str.equals("replay")) {
                    return "512,512,0;S32,rm|M320 146s24.36-12-64-12a160 160 0 10160 160;S32,rr|M256 58l80 80-80 80";
                }
                return null;
            case -878512670:
                if (str.equals("fast_forward")) {
                    return "512,512,0;F0,bm|M481.29 229.47l-188.87-113a30.54 30.54 0 00-31.09-.39 33.74 33.74 0 00-16.76 29.47v79.05L63.85 116.44a30.54 30.54 0 00-31.09-.39A33.74 33.74 0 0016 145.52v221A33.74 33.74 0 0032.76 396a30.54 30.54 0 0031.09-.39L244.57 287.4v79.08A33.74 33.74 0 00261.33 396a30.54 30.54 0 0031.09-.39l188.87-113a31.27 31.27 0 000-53z";
                }
                return null;
            case -875211097:
                if (str.equals("volume_down")) {
                    return "512,512,0;S32,rr|M189.65 192H120a8 8 0 00-8 8v112a8 8 0 008 8h69.65a16 16 0 0110.14 3.63l91.47 75a8 8 0 0012.74-6.46V119.83a8 8 0 00-12.74-6.44l-91.47 75a16 16 0 01-10.14 3.61zM384 320c9.74-19.41 16-40.81 16-64 0-23.51-6-44.4-16-64";
                }
                return null;
            case -838846263:
                if (str.equals("update")) {
                    return "512,512,0;S32,rr|M320 336h76c55 0 100-21.21 100-75.6s-53-73.47-96-75.6C391.11 99.74 329 48 256 48c-69 0-113.44 45.79-128 91.2-60 5.7-112 35.88-112 98.4S70 336 136 336h56M192 400.1l64 63.9 64-63.9M256 224v224.03";
                }
                return null;
            case -710136232:
                if (str.equals("search_off")) {
                    return "512,512,0;S32,bm|M221.09 64a157.09 157.09 0 10157.09 157.09A157.1 157.1 0 00221.09 64z;S32,rm|M338.29 338.29L448 448;S32,rr|M176 176L266 266;S32,rr|M266 176L176 266";
                }
                return null;
            case -560621193:
                if (str.equals("queue_music")) {
                    return "24,24,0;S1.5,rr|M3.4 5.3H14.5;S1.5,rr|M3.4 10.05H14.5;S1.5,rr|M3.4 14.4H9.6;S1.5,rr|M16.4 15.95a2.05 2.05 0 1 0 0 4.1a2.05 2.05 0 1 0 0-4.1Z;S1.5,rr|M18.45 18V8.4c.5 1.4 1.5 2.1 2.9 2.4";
                }
                return null;
            case -479587550:
                if (str.equals("fullscreen_exit")) {
                    return "512,512,0;S32,rr|M304 416V304h112M314.2 314.23L432 432M208 96v112H96M197.8 197.77L80 80M416 208H304V96M314.23 197.8L432 80M96 304h112v112M197.77 314.2L80 432";
                }
                return null;
            case -425813915:
                if (str.equals("cloud_off")) {
                    return "512,512,0;S32,rr|M93.72 183.25C49.49 198.05 16 233.1 16 288c0 66 54 112 120 112h184.37M467.82 377.74C485.24 363.3 496 341.61 496 312c0-59.82-53-85.76-96-88-8.89-89.54-71-144-144-144-26.16 0-48.79 6.93-67.6 18.14;S32,rm|M448 448L64 64";
                }
                return null;
            case -416447130:
                if (str.equals("screenshot")) {
                    return "512,512,0;S32,rr|M336 448h56a56 56 0 0056-56v-56M448 176v-56a56 56 0 00-56-56h-56M176 448h-56a56 56 0 01-56-56v-56M64 176v-56a56 56 0 0156-56h56";
                }
                return null;
            case -102270099:
                if (str.equals("bitrate")) {
                    return "512,512,0;S32,rr|M68 48h136a20 20 0 0 1 20 20v136a20 20 0 0 1 -20 20h-136a20 20 0 0 1 -20 -20v-136a20 20 0 0 1 20 -20Z;S32,rr|M308 48h136a20 20 0 0 1 20 20v136a20 20 0 0 1 -20 20h-136a20 20 0 0 1 -20 -20v-136a20 20 0 0 1 20 -20Z;S32,rr|M68 288h136a20 20 0 0 1 20 20v136a20 20 0 0 1 -20 20h-136a20 20 0 0 1 -20 -20v-136a20 20 0 0 1 20 -20Z;S32,rr|M308 288h136a20 20 0 0 1 20 20v136a20 20 0 0 1 -20 20h-136a20 20 0 0 1 -20 -20v-136a20 20 0 0 1 20 -20Z";
                }
                return null;
            case 98260:
                if (str.equals("car")) {
                    return "512,512,0;S32,rr|M80 224l37.78-88.15C123.93 121.5 139.6 112 157.11 112h197.78c17.51 0 33.18 9.5 39.33 23.85L432 224M80 224h352v144H80zM112 368v32H80v-32M432 368v32h-32v-32;S32,rr|M128 288a16 16 0 1 0 32 0a16 16 0 1 0 -32 0Z;S32,rr|M352 288a16 16 0 1 0 32 0a16 16 0 1 0 -32 0Z";
                }
                return null;
            case 106079:
                if (str.equals("key")) {
                    return "512,512,0;S32,br|M218.1 167.17c0 13 0 25.6 4.1 37.4-43.1 50.6-156.9 184.3-167.5 194.5a20.17 20.17 0 00-6.7 15c0 8.5 5.2 16.7 9.6 21.3 6.6 6.9 34.8 33 40 28 15.4-15 18.5-19 24.8-25.2 9.5-9.3-1-28.3 2.3-36s6.8-9.2 12.5-10.4 15.8 2.9 23.7 3c8.3.1 12.8-3.4 19-9.2 5-4.6 8.6-8.9 8.7-15.6.2-9-12.8-20.9-3.1-30.4s23.7 6.2 34 5 22.8-15.5 24.1-21.6-11.7-21.8-9.7-30.7c.7-3 6.8-10 11.4-11s25 6.9 29.6 5.9c5.6-1.2 12.1-7.1 17.4-10.4 15.5 6.7 29.6 9.4 47.7 9.4 68.5 0 124-53.4 124-119.2S408.5 48 340 48s-121.9 53.37-121.9 119.17zM400 144a32 32 0 11-32-32 32 32 0 0132 32z";
                }
                return null;
            case 3091764:
                if (str.equals("drag")) {
                    return "512,512,0;S32,rr|M112 304h288M112 208h288";
                }
                return null;
            case 3108362:
                if (str.equals("edit")) {
                    return "512,512,0;S32,rr|M384 224v184a40 40 0 01-40 40H104a40 40 0 01-40-40V168a40 40 0 0140-40h167.48;F0,bm|M459.94 53.25a16.06 16.06 0 00-23.22-.56L424.35 65a8 8 0 000 11.31l11.34 11.32a8 8 0 0011.34 0l12.06-12c6.1-6.09 6.67-16.01.85-22.38zM399.34 90L218.82 270.2a9 9 0 00-2.31 3.93L208.16 299a3.91 3.91 0 004.86 4.86l24.85-8.35a9 9 0 003.93-2.31L422 112.66a9 9 0 000-12.66l-9.95-10a9 9 0 00-12.71 0z";
                }
                return null;
            case 3194991:
                if (str.equals("hand")) {
                    return "512,512,0;S32,rr|M80 320V144a32 32 0 0132-32h0a32 32 0 0132 32v112M144 256V80a32 32 0 0132-32h0a32 32 0 0132 32v160M272 241V96a32 32 0 0132-32h0a32 32 0 0132 32v224M208 240V48a32 32 0 0132-32h0a32 32 0 0132 32v192;S32,rr|M80 320c0 117.4 64 176 152 176s123.71-39.6 144-88l52.71-144c6.66-18.05 3.64-34.79-11.87-43.6h0c-15.52-8.82-35.91-4.28-44.31 11.68L336 320";
                }
                return null;
            case 3237038:
                if (str.equals("info")) {
                    return "512,512,0;S32,bm|M248 64C146.39 64 64 146.39 64 248s82.39 184 184 184 184-82.39 184-184S349.61 64 248 64z;S32,rr|M220 220h32v116;S32,rm|M208 340h88;F0,bm|M248 130a26 26 0 1026 26 26 26 0 00-26-26z";
                }
                return null;
            case 3545755:
                if (str.equals("sync")) {
                    return "512,512,0;S32,rr|M434.67 285.59v-29.8c0-98.73-80.24-178.79-179.2-178.79a179 179 0 00-140.14 67.36m-38.53 82v29.8C76.8 355 157 435 256 435a180.45 180.45 0 00140-66.92;S32,rr|M32 256l44-44 46 44M480 256l-44 44-46-44";
                }
                return null;
            case 3571704:
                if (str.equals("tune")) {
                    return "512,512,0;S32,rr|M368 128h80M64 128h240M368 384h80M64 384h240M208 256h240M64 256h80;S32,rr|M304 128a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;S32,rr|M144 256a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;S32,rr|M304 384a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z";
                }
                return null;
            case 3599307:
                if (str.equals("user")) {
                    return "24,24,0;F0,rr|M12 1.1a4.7 4.7 0 1 0 0 9.4a4.7 4.7 0 1 0 0-9.4Z;F0,rr|M3.5 20.3C3.5 15.6 7.3 12.0 12 12.0S20.5 15.6 20.5 20.3C20.5 21.5 16.8 22.5 12 22.5S3.5 21.5 3.5 20.3Z";
                }
                return null;
            case 3649301:
                if (str.equals("wifi")) {
                    return "512,512,0;S32,rr|M318.586 363.5L256 424l-62.586-60.5S212 336 256 336s62.586 27.5 62.586 27.5zM407.31 278L372 312s-41-46-116-46-116 46-116 46l-35.31-34S142.5 214 256 214s151.31 64 151.31 64z;S32,rr|M496 192l-36.69 35.5S386.5 141 256 141 52.69 227.5 52.69 227.5L16 192S88 88 256 88s240 104 240 104z";
                }
                return null;
            case 36109281:
                if (str.equals("time_auto")) {
                    return "512,512,0;S32,bm|M416.07 272a160 160 0 10-160 160 160 160 0 00160-160zM142.12 91.21A46.67 46.67 0 00112 80l-2.79.08C83.66 81.62 64 104 64.07 131c0 13.21 4.66 19.37 10.88 27.23a4.55 4.55 0 003.24 1.77h.88a3.23 3.23 0 002.54-1.31L142.38 99a5.38 5.38 0 001.55-4 5.26 5.26 0 00-1.81-3.79zM369.88 91.21A46.67 46.67 0 01400 80l2.79.08C428.34 81.62 448 104 447.93 131c0 13.21-4.66 19.37-10.88 27.23a4.55 4.55 0 01-3.24 1.76h-.88a3.23 3.23 0 01-2.54-1.31L369.62 99a5.38 5.38 0 01-1.55-4 5.26 5.26 0 011.81-3.79z;S32,rr|M256.07 160v112h-80M416.07 432l-40-40M96.07 432l40-40";
                }
                return null;
            case 89650992:
                if (str.equals("gradient")) {
                    return "512,512,0;S32,br|M136 184a120 120 0 1 0 240 0a120 120 0 1 0 -240 0Z;S32,br|M224 328a120 120 0 1 0 240 0a120 120 0 1 0 -240 0Z;S32,br|M48 328a120 120 0 1 0 240 0a120 120 0 1 0 -240 0Z";
                }
                return null;
            case 92896879:
                if (str.equals("album")) {
                    return "512,512,0;S32,bm|M48 256a208 208 0 1 0 416 0a208 208 0 1 0 -416 0Z;S32,bm|M160 256a96 96 0 1 0 192 0a96 96 0 1 0 -192 0Z;F0,bm|M224 256a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z";
                }
                return null;
            case 94623710:
                if (str.equals("chart")) {
                    return "512,512,0;S32,rr|M72 320h32a8 8 0 0 1 8 8v144a8 8 0 0 1 -8 8h-32a8 8 0 0 1 -8 -8v-144a8 8 0 0 1 8 -8Z;S32,rr|M296 224h32a8 8 0 0 1 8 8v240a8 8 0 0 1 -8 8h-32a8 8 0 0 1 -8 -8v-240a8 8 0 0 1 8 -8Z;S32,rr|M408 112h32a8 8 0 0 1 8 8v352a8 8 0 0 1 -8 8h-32a8 8 0 0 1 -8 -8v-352a8 8 0 0 1 8 -8Z;S32,rr|M184 32h32a8 8 0 0 1 8 8v432a8 8 0 0 1 -8 8h-32a8 8 0 0 1 -8 -8v-432a8 8 0 0 1 8 -8Z";
                }
                return null;
            case 94627080:
                if (str.equals("check")) {
                    return "512,512,0;S32,rr|M416 128L192 384l-96-96";
                }
                return null;
            case 95852938:
                if (str.equals("drive")) {
                    return "512,512,0;S32,rr|M80 112a176 80 0 1 0 352 0a176 80 0 1 0 -352 0Z;S32,rr|M432 112v288c0 44.183-78.798 80-176 80S80 444.183 80 400V112;S32,rr|M432 256c0 44.183-78.798 80-176 80S80 300.183 80 256";
                }
                return null;
            case 96784904:
                if (str.equals("error")) {
                    return "512,512,0;S32,bm|M448 256c0-106-86-192-192-192S64 150 64 256s86 192 192 192 192-86 192-192z;S32,rr|M250.26 166.05L256 288l5.73-121.95a5.74 5.74 0 00-5.79-6h0a5.74 5.74 0 00-5.68 6z;F0,bm|M256 367.91a20 20 0 1120-20 20 20 0 01-20 20z";
                }
                return null;
            case 104263205:
                if (str.equals("music")) {
                    return "512,512,0;S32,rr|M240 343.31V424a32.28 32.28 0 01-21.88 30.65l-21.47 7.23c-25.9 8.71-52.65-10.75-52.65-38.32h0A34.29 34.29 0 01167.25 391l50.87-17.12A32.29 32.29 0 00240 343.24V92a16.13 16.13 0 0112.06-15.66L360.49 48.2A6 6 0 01368 54v57.76a16.13 16.13 0 01-12.12 15.67l-91.64 23.13A32.25 32.25 0 00240 181.91v39.39";
                }
                return null;
            case 109854522:
                if (str.equals("swipe")) {
                    return "512,512,0;S32,rr|M80 320V144a32 32 0 0132-32h0a32 32 0 0132 32v112M144 256V80a32 32 0 0132-32h0a32 32 0 0132 32v160M272 241V96a32 32 0 0132-32h0a32 32 0 0132 32v224M208 240V48a32 32 0 0132-32h0a32 32 0 0132 32v192;S32,rr|M80 320c0 117.4 64 176 152 176s123.71-39.6 144-88l52.71-144c6.66-18.05 3.64-34.79-11.87-43.6h0c-15.52-8.82-35.91-4.28-44.31 11.68L336 320";
                }
                return null;
            case 112204398:
                if (str.equals("views")) {
                    return "512,512,0;F0,bm|M224 256.02a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;S32,rr|M184.25 192.25a96 96 0 000 127.52M327.77 319.77a96 96 0 000-127.52M133.28 141.28a168 168 0 000 229.44M378.72 370.72a168 168 0 000-229.44M435 416a240.34 240.34 0 000-320M77 96a240.34 240.34 0 000 320";
                }
                return null;
            case 284940738:
                if (str.equals("manage_search")) {
                    return "24,24,0;S1.5,rr|M3 5.5H15;S1.5,rr|M3 10.5H9.3;S1.5,rr|M3 15.5H8.6;S1.5,rr|M15.2 10.6a3.6 3.6 0 1 0 0 7.2a3.6 3.6 0 1 0 0-7.2Z;S1.5,rr|M17.9 16.9L21 20";
                }
                return null;
            case 580513972:
                if (str.equals("playlist_add")) {
                    return "24,24,0;S1.5,rr|M3.5 4.9H15.2;S1.5,rr|M3.5 9.65H15.2;S1.5,rr|M3.5 14H10;S1.5,rr|M18.25 12.5V20.2;S1.5,rr|M14.6 16.4H21.9";
                }
                return null;
            case 684290078:
                if (str.equals("hide_image")) {
                    return "512,512,0;S32,br|M96 80h320a48 48 0 0 1 48 48v256a48 48 0 0 1 -48 48h-320a48 48 0 0 1 -48 -48v-256a48 48 0 0 1 48 -48Z;S32,bm|M304 176a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;S32,rr|M304 335.79l-90.66-90.49a32 32 0 00-43.87-1.3L48 352M224 432l123.34-123.34a32 32 0 0143.11-2L464 368";
                }
                return null;
            case 843529938:
                if (str.equals("equalizer")) {
                    return "512,512,0;S32,rr|M368 128h80M64 128h240M368 384h80M64 384h240M208 256h240M64 256h80;S32,rr|M304 128a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;S32,rr|M144 256a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;S32,rr|M304 384a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z";
                }
                return null;
            case 949122880:
                if (str.equals("security")) {
                    return "512,512,0;S32,rr|M336 176L225.2 304 176 255.8;S32,rr|M463.1 112.37C373.68 96.33 336.71 84.45 256 48c-80.71 36.45-117.68 48.33-207.1 64.37C32.7 369.13 240.58 457.79 256 464c15.42-6.21 223.3-94.87 207.1-351.63z";
                }
                return null;
            case 1017542368:
                if (str.equals("event_repeat")) {
                    return "512,512,0;S32,br|M96 80h320a48 48 0 0 1 48 48v288a48 48 0 0 1 -48 48h-320a48 48 0 0 1 -48 -48v-288a48 48 0 0 1 48 -48Z;F0,bm|M272 232a24 24 0 1 0 48 0a24 24 0 1 0 -48 0Z;F0,bm|M352 232a24 24 0 1 0 48 0a24 24 0 1 0 -48 0Z;F0,bm|M272 312a24 24 0 1 0 48 0a24 24 0 1 0 -48 0Z;F0,bm|M352 312a24 24 0 1 0 48 0a24 24 0 1 0 -48 0Z;F0,bm|M112 312a24 24 0 1 0 48 0a24 24 0 1 0 -48 0Z;F0,bm|M192 312a24 24 0 1 0 48 0a24 24 0 1 0 -48 0Z;F0,bm|M112 392a24 24 0 1 0 48 0a24 24 0 1 0 -48 0Z;F0,bm|M192 392a24 24 0 1 0 48 0a24 24 0 1 0 -48 0Z;F0,bm|M272 392a24 24 0 1 0 48 0a24 24 0 1 0 -48 0Z;S32,rr|M128 48v32M384 48v32;S32,br|M464 160H48";
                }
                return null;
            case 1097519758:
                if (str.equals("restore")) {
                    return "512,512,0;S28,rm|M288 193s12.18-6-32-6a80 80 0 1080 80;S28,rr|M256 149l40 40-40 40;S32,bm|M256 64C150 64 64 150 64 256s86 192 192 192 192-86 192-192S362 64 256 64z";
                }
                return null;
            case 1167537664:
                if (str.equals("delete_history")) {
                    return "24,24,0;S1.5,rr|M2.8 3.1H21.2a.8 .8 0 0 1 .8.8V6.2a.8 .8 0 0 1-.8.8H2.8a.8 .8 0 0 1-.8-.8V3.9a.8 .8 0 0 1 .8-.8Z;S1.5,rr|M4.2 7L5.1 19.3a2 2 0 0 0 2 1.8H16.9a2 2 0 0 0 2-1.8L19.8 7;S1.5,rr|M9.4 11.2L14.6 17.4;S1.5,rr|M14.6 11.2L9.4 17.4";
                }
                return null;
            case 1450415247:
                if (str.equals("arrow_forward")) {
                    return "512,512,0;S48,rr|M268 112l144 144-144 144M392 256H100";
                }
                return null;
            case 1522879408:
                if (str.equals("linear_scale")) {
                    return "512,512,0;S32,rr|M160 256a96 96 0 1 0 192 0a96 96 0 1 0 -192 0Z;S32,rr|M160 256H48M464 256H352";
                }
                return null;
            case 1566927268:
                if (str.equals("thumb_up")) {
                    return "512,512,0;S32,rr|M320 458.16S304 464 256 464s-74-16-96-32H96a64 64 0 01-64-64v-48a64 64 0 0164-64h30a32.34 32.34 0 0027.37-15.4S162 221.81 188 176.78 264 64 272 48c29 0 43 22 34 47.71-10.28 29.39-23.71 54.38-27.46 87.09-.54 4.78 3.14 12 7.95 12L416 205;S32,bm|M416 271l-80-2c-20-1.84-32-12.4-32-30h0c0-17.6 14-28.84 32-30l80-4c17.6 0 32 16.4 32 34v.17A32 32 0 01416 271zM448 336l-112-2c-18-.84-32-12.41-32-30h0c0-17.61 14-28.86 32-30l112-2a32.1 32.1 0 0132 32h0a32.1 32.1 0 01-32 32zM400 464l-64-3c-21-1.84-32-11.4-32-29h0c0-17.6 14.4-30 32-30l64-2a32.09 32.09 0 0132 32h0a32.09 32.09 0 01-32 32zM432 400l-96-2c-19-.84-32-12.4-32-30h0c0-17.6 13-28.84 32-30l96-2a32.09 32.09 0 0132 32h0a32.09 32.09 0 01-32 32z";
                }
                return null;
            case 1591835182:
                if (str.equals("add_circle")) {
                    return "512,512,0;S32,bm|M448 256c0-106-86-192-192-192S64 150 64 256s86 192 192 192 192-86 192-192z;S32,rr|M256 176v160M336 256H176";
                }
                return null;
            case 1660983644:
                if (str.equals("timer_down")) {
                    return "512,512,0;S32,rr|M145.61 464h220.78c19.8 0 35.55-16.29 33.42-35.06C386.06 308 304 310 304 256s83.11-51 95.8-172.94c2-18.78-13.61-35.06-33.41-35.06H145.61c-19.8 0-35.37 16.28-33.41 35.06C124.89 205 208 201 208 256s-82.06 52-95.8 172.94c-2.14 18.77 13.61 35.06 33.41 35.06z;F0,bm|M343.3 432H169.13c-15.6 0-20-18-9.06-29.16C186.55 376 240 356.78 240 326V224c0-19.85-38-35-61.51-67.2-3.88-5.31-3.49-12.8 6.37-12.8h142.73c8.41 0 10.23 7.43 6.4 12.75C310.82 189 272 204.05 272 224v102c0 30.53 55.71 47 80.4 76.87 9.95 12.04 6.47 29.13-9.1 29.13z";
                }
                return null;
            case 1789464955:
                if (str.equals("database")) {
                    return "512,512,0;S32,rr|M80 112a176 80 0 1 0 352 0a176 80 0 1 0 -352 0Z;S32,rr|M432 112v288c0 44.183-78.798 80-176 80S80 444.183 80 400V112;S32,rr|M432 256c0 44.183-78.798 80-176 80S80 300.183 80 256";
                }
                return null;
            case 1813421431:
                if (str.equals("more_time")) {
                    return "24,24,0;S1.5,rr|M3.15 13.8a7.4 7.4 0 1 0 14.8 0a7.4 7.4 0 1 0 -14.8 0Z;S1.5,rr|M10.5 8.6V13.6H14.4;S1.5,rr|M19.3 2.9V7.4;S1.5,rr|M17.05 5.15H21.55";
                }
                return null;
            case 1901043637:
                if (str.equals("location")) {
                    return "512,512,0;S32,rr|M256 48c-79.5 0-144 61.39-144 137 0 87 96 224.87 131.25 272.49a15.77 15.77 0 0025.5 0C304 409.89 400 272.07 400 185c0-75.61-64.5-137-144-137z;S32,rr|M208 192a48 48 0 1 0 96 0a48 48 0 1 0 -96 0Z";
                }
                return null;
            case 2005378358:
                if (str.equals("bookmark")) {
                    return "512,512,0;S32,rr|M352 48H160a48 48 0 00-48 48v368l144-128 144 128V96a48 48 0 00-48-48z";
                }
                return null;
            case 2084132066:
                if (str.equals("home_outline")) {
                    return "512,512,0;S32,rr|M80 212v236a16 16 0 0016 16h96V328a24 24 0 0124-24h80a24 24 0 0124 24v136h96a16 16 0 0016-16V212;S32,rr|M480 256L266.89 52c-5-5.28-16.69-5.34-21.78 0L32 256M400 179V64h-48v69";
                }
                return null;
            case 2092349259:
                if (str.equals("cloud_upload")) {
                    return "512,512,0;S32,rr|M320 367.79h76c55 0 100-29.21 100-83.6s-53-81.47-96-83.6c-8.89-85.06-71-136.8-144-136.8-69 0-113.44 45.79-128 91.2-60 5.7-112 43.88-112 106.4s54 106.4 120 106.4h56;S32,rr|M320 255.79l-64-64-64 64M256 448.21V207.79";
                }
                return null;
            case 2093667819:
                if (str.equals("similar")) {
                    return "512,512,0;S32,rr|M434.8 137.65l-149.36-68.1c-16.19-7.4-42.69-7.4-58.88 0L77.3 137.65c-17.6 8-17.6 21.09 0 29.09l148 67.5c16.89 7.7 44.69 7.7 61.58 0l148-67.5c17.52-8 17.52-21.1-.08-29.09zM160 308.52l-82.7 37.11c-17.6 8-17.6 21.1 0 29.1l148 67.5c16.89 7.69 44.69 7.69 61.58 0l148-67.5c17.6-8 17.6-21.1 0-29.1l-79.94-38.47;S32,rr|M160 204.48l-82.8 37.16c-17.6 8-17.6 21.1 0 29.1l148 67.49c16.89 7.7 44.69 7.7 61.58 0l148-67.49c17.7-8 17.7-21.1.1-29.1L352 204.48";
                }
                return null;
            case 2094462387:
                if (str.equals("skip_next")) {
                    return "512,512,0;F0,bm|M481.29 229.47l-188.87-113a30.54 30.54 0 00-31.09-.39 33.74 33.74 0 00-16.76 29.47v79.05L63.85 116.44a30.54 30.54 0 00-31.09-.39A33.74 33.74 0 0016 145.52v221A33.74 33.74 0 0032.76 396a30.54 30.54 0 0031.09-.39L244.57 287.4v79.08A33.74 33.74 0 00261.33 396a30.54 30.54 0 0031.09-.39l188.87-113a31.27 31.27 0 000-53z";
                }
                return null;
            default:
                return null;
        }
    }

    public static Set E() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static final hl3 F() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Explicit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(19.0f, 3.0f, 5.0f, 3.0f);
        w86VarG.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarG.n(14.0f);
        w86VarG.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarG.g(14.0f);
        w86VarG.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarG.h(21.0f, 5.0f);
        w86VarG.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarG.c();
        w86VarG.j(14.0f, 9.0f);
        w86VarG.g(-3.0f);
        w86VarG.n(2.0f);
        w86VarG.g(3.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarG.l(-0.45f, 1.0f, -1.0f, 1.0f);
        w86VarG.g(-3.0f);
        w86VarG.n(2.0f);
        w86VarG.g(3.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarG.l(-0.45f, 1.0f, -1.0f, 1.0f);
        w86VarG.g(-4.0f);
        w86VarG.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86VarG.h(9.0f, 8.0f);
        w86VarG.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarG.g(4.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarG.l(-0.45f, 1.0f, -1.0f, 1.0f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 G() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.HourglassBottom", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(16.0f, 22.0f);
        w86VarD.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.i(-0.01f, -3.18f);
        w86VarD.e(0.0f, -0.53f, -0.21f, -1.03f, -0.58f, -1.41f);
        w86VarD.h(14.0f, 12.0f);
        w86VarD.i(3.41f, -3.43f);
        w86VarD.e(0.37f, -0.37f, 0.58f, -0.88f, 0.58f, -1.41f);
        w86VarD.h(18.0f, 4.0f);
        w86VarD.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.f(8.0f);
        w86VarD.d(6.9f, 2.0f, 6.0f, 2.9f, 6.0f, 4.0f);
        w86VarD.n(3.16f);
        w86VarD.d(6.0f, 7.69f, 6.21f, 8.2f, 6.58f, 8.58f);
        w86VarD.h(10.0f, 12.0f);
        w86VarD.i(-3.41f, 3.4f);
        w86VarD.d(6.21f, 15.78f, 6.0f, 16.29f, 6.0f, 16.82f);
        w86VarD.m(20.0f);
        w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.f(16.0f);
        w86VarD.c();
        w86VarD.j(8.0f, 7.09f);
        w86VarD.m(5.0f);
        w86VarD.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarD.g(6.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.n(2.09f);
        w86VarD.e(0.0f, 0.27f, -0.11f, 0.52f, -0.29f, 0.71f);
        w86VarD.h(12.0f, 11.5f);
        w86VarD.h(8.29f, 7.79f);
        w86VarD.d(8.11f, 7.61f, 8.0f, 7.35f, 8.0f, 7.09f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 H() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Language", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(11.99f, 2.0f);
        w86VarD.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        w86VarD.l(4.47f, 10.0f, 9.99f, 10.0f);
        w86VarD.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        w86VarD.k(17.52f, 2.0f, 11.99f, 2.0f);
        um2.x(w86VarD, 18.92f, 8.0f, -2.95f);
        w86VarD.e(-0.32f, -1.25f, -0.78f, -2.45f, -1.38f, -3.56f);
        w86VarD.e(1.84f, 0.63f, 3.37f, 1.91f, 4.33f, 3.56f);
        w86VarD.c();
        w86VarD.j(12.0f, 4.04f);
        w86VarD.e(0.83f, 1.2f, 1.48f, 2.53f, 1.91f, 3.96f);
        w86VarD.g(-3.82f);
        w86VarD.e(0.43f, -1.43f, 1.08f, -2.76f, 1.91f, -3.96f);
        w86VarD.c();
        w86VarD.j(4.26f, 14.0f);
        w86VarD.d(4.1f, 13.36f, 4.0f, 12.69f, 4.0f, 12.0f);
        w86VarD.l(0.1f, -1.36f, 0.26f, -2.0f);
        w86VarD.g(3.38f);
        w86VarD.e(-0.08f, 0.66f, -0.14f, 1.32f, -0.14f, 2.0f);
        w86VarD.l(0.06f, 1.34f, 0.14f, 2.0f);
        w86VarD.h(4.26f, 14.0f);
        w86VarD.c();
        w86VarD.j(5.08f, 16.0f);
        w86VarD.g(2.95f);
        w86VarD.e(0.32f, 1.25f, 0.78f, 2.45f, 1.38f, 3.56f);
        w86VarD.e(-1.84f, -0.63f, -3.37f, -1.9f, -4.33f, -3.56f);
        u06.y(w86VarD, 8.03f, 8.0f, 5.08f, 8.0f);
        w86VarD.e(0.96f, -1.66f, 2.49f, -2.93f, 4.33f, -3.56f);
        w86VarD.d(8.81f, 5.55f, 8.35f, 6.75f, 8.03f, 8.0f);
        w86VarD.c();
        w86VarD.j(12.0f, 19.96f);
        w86VarD.e(-0.83f, -1.2f, -1.48f, -2.53f, -1.91f, -3.96f);
        w86VarD.g(3.82f);
        w86VarD.e(-0.43f, 1.43f, -1.08f, 2.76f, -1.91f, 3.96f);
        u06.y(w86VarD, 14.34f, 14.0f, 9.66f, 14.0f);
        w86VarD.e(-0.09f, -0.66f, -0.16f, -1.32f, -0.16f, -2.0f);
        w86VarD.l(0.07f, -1.35f, 0.16f, -2.0f);
        w86VarD.g(4.68f);
        w86VarD.e(0.09f, 0.65f, 0.16f, 1.32f, 0.16f, 2.0f);
        w86VarD.l(-0.07f, 1.34f, -0.16f, 2.0f);
        w86VarD.c();
        w86VarD.j(14.59f, 19.56f);
        w86VarD.e(0.6f, -1.11f, 1.06f, -2.31f, 1.38f, -3.56f);
        w86VarD.g(2.95f);
        w86VarD.e(-0.96f, 1.65f, -2.49f, 2.93f, -4.33f, 3.56f);
        w86VarD.c();
        w86VarD.j(16.36f, 14.0f);
        w86VarD.e(0.08f, -0.66f, 0.14f, -1.32f, 0.14f, -2.0f);
        w86VarD.l(-0.06f, -1.34f, -0.14f, -2.0f);
        w86VarD.g(3.38f);
        w86VarD.e(0.16f, 0.64f, 0.26f, 1.31f, 0.26f, 2.0f);
        w86VarD.l(-0.1f, 1.36f, -0.26f, 2.0f);
        w86VarD.g(-3.38f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 I() {
        hl3 hl3Var = d;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.MoreTime", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(10.75f, 8.0f);
        w86VarD.d(10.34f, 8.0f, 10.0f, 8.34f, 10.0f, 8.75f);
        w86VarD.n(4.69f);
        w86VarD.e(0.0f, 0.35f, 0.18f, 0.67f, 0.47f, 0.85f);
        w86VarD.i(3.64f, 2.24f);
        w86VarD.e(0.33f, 0.2f, 0.76f, 0.11f, 0.97f, -0.21f);
        w86VarD.e(0.23f, -0.34f, 0.12f, -0.8f, -0.23f, -1.01f);
        w86VarD.h(11.5f, 13.3f);
        w86VarD.m(8.75f);
        w86VarD.d(11.5f, 8.34f, 11.16f, 8.0f, 10.75f, 8.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var2 = new nb8(-72057594037927936L);
        w86 w86VarD2 = yf9.d(17.92f, 12.0f);
        w86VarD2.e(0.05f, 0.33f, 0.08f, 0.66f, 0.08f, 1.0f);
        w86VarD2.e(0.0f, 3.9f, -3.1f, 7.0f, -7.0f, 7.0f);
        w86VarD2.l(-7.0f, -3.1f, -7.0f, -7.0f);
        w86VarD2.e(0.0f, -3.9f, 3.1f, -7.0f, 7.0f, -7.0f);
        w86VarD2.e(0.7f, 0.0f, 1.37f, 0.1f, 2.0f, 0.29f);
        w86VarD2.m(4.23f);
        w86VarD2.d(12.36f, 4.08f, 11.69f, 4.0f, 11.0f, 4.0f);
        w86VarD2.e(-5.0f, 0.0f, -9.0f, 4.0f, -9.0f, 9.0f);
        w86VarD2.l(4.0f, 9.0f, 9.0f, 9.0f);
        w86VarD2.l(9.0f, -4.0f, 9.0f, -9.0f);
        w86VarD2.e(0.0f, -0.34f, -0.02f, -0.67f, -0.06f, -1.0f);
        w86VarD2.f(17.92f);
        w86VarD2.c();
        gl3.c(gl3Var, w86VarD2.a, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var3 = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(22.0f, 5.0f);
        w86Var.g(-2.0f);
        w86Var.m(3.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(2.0f);
        w86Var.g(-2.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(2.0f);
        w86Var.n(2.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.m(7.0f);
        w86Var.g(2.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.d(23.0f, 5.45f, 22.55f, 5.0f, 22.0f, 5.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var3, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        d = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 J() {
        hl3 hl3Var = e;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.SearchOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(15.5f, 14.0f);
        w86Var.g(-0.79f);
        w86Var.i(-0.28f, -0.27f);
        w86Var.e(1.2f, -1.4f, 1.82f, -3.31f, 1.48f, -5.34f);
        w86Var.e(-0.47f, -2.78f, -2.79f, -4.99f, -5.58f, -5.34f);
        w86Var.d(6.54f, 2.58f, 3.3f, 5.38f, 3.03f, 9.0f);
        w86Var.g(2.02f);
        w86Var.e(0.24f, -2.12f, 1.92f, -3.8f, 4.06f, -3.98f);
        w86Var.d(11.65f, 4.8f, 14.0f, 6.95f, 14.0f, 9.5f);
        w86Var.e(0.0f, 2.49f, -2.01f, 4.5f, -4.5f, 4.5f);
        w86Var.e(-0.17f, 0.0f, -0.33f, -0.03f, -0.5f, -0.05f);
        w86Var.i(0.0f, 2.02f);
        w86Var.e(0.0f, 0.0f, 0.0f, 0.0f, 0.01f, 0.01f);
        w86Var.e(1.8f, 0.13f, 3.47f, -0.47f, 4.72f, -1.55f);
        w86Var.h(14.0f, 14.71f);
        w86Var.n(0.79f);
        w86Var.i(4.25f, 4.25f);
        w86Var.e(0.41f, 0.41f, 1.08f, 0.41f, 1.49f, 0.0f);
        w86Var.i(0.0f, 0.0f);
        w86Var.e(0.41f, -0.41f, 0.41f, -1.08f, 0.0f, -1.49f);
        w86Var.h(15.5f, 14.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var2 = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(6.12f, 11.17f, 4.0f, 13.29f);
        w86VarG.i(-2.12f, -2.12f);
        w86VarG.e(-0.2f, -0.2f, -0.51f, -0.2f, -0.71f, 0.0f);
        w86VarG.i(0.0f, 0.0f);
        w86VarG.e(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        w86VarG.h(3.29f, 14.0f);
        w86VarG.i(-2.12f, 2.12f);
        w86VarG.e(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        w86VarG.i(0.0f, 0.0f);
        w86VarG.e(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
        w86VarG.h(4.0f, 14.71f);
        w86VarG.i(2.12f, 2.12f);
        w86VarG.e(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
        w86VarG.i(0.0f, 0.0f);
        w86VarG.e(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        w86VarG.h(4.71f, 14.0f);
        w86VarG.i(2.12f, -2.12f);
        w86VarG.e(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        w86VarG.i(0.0f, 0.0f);
        w86VarG.d(6.63f, 10.98f, 6.32f, 10.98f, 6.12f, 11.17f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        e = hl3VarD;
        return hl3VarD;
    }

    public static boolean K(sp0 sp0Var) {
        Boolean bool;
        sp0Var.getClass();
        try {
            lp0 lp0Var = sp0Var.b;
            CameraCharacteristics.Key key = CameraCharacteristics.FLASH_INFO_AVAILABLE;
            key.getClass();
            bool = (Boolean) ((uk0) lp0Var).h(key);
        } catch (BufferUnderflowException e2) {
            if (w12.a().b(FlashAvailabilityBufferUnderflowQuirk.class) != null) {
                if (o32.P(3, "CXCP")) {
                    String str = Build.MANUFACTURER;
                    String str2 = Build.MODEL;
                    int i = Build.VERSION.SDK_INT;
                    StringBuilder sbO = um2.o("Device is known to throw an exception while checking flash availability. Flash is not available. [Manufacturer: ", str, ", Model: ", str2, ", API Level: ");
                    sbO.append(i);
                    sbO.append("].");
                    Log.d("CXCP", sbO.toString());
                }
            } else if (o32.P(6, "CXCP")) {
                String str3 = Build.MANUFACTURER;
                String str4 = Build.MODEL;
                int i2 = Build.VERSION.SDK_INT;
                StringBuilder sbO2 = um2.o("Exception thrown while checking for flash availability on device not known to throw exceptions during this check. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: ", str3, ", Model: ", str4, ", API Level: ");
                sbO2.append(i2);
                sbO2.append("]. Flash is not available.");
                Log.e("CXCP", sbO2.toString(), e2);
            }
            bool = Boolean.FALSE;
        }
        if (bool == null && o32.P(5, "CXCP")) {
            Log.w("CXCP", "Characteristics did not contain key FLASH_INFO_AVAILABLE. Flash is not available.");
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [le2] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.HashSet] */
    public static boolean[] L(ArrayList arrayList, HashSet hashSet, ArrayList arrayList2) {
        int iNextIndex;
        boolean zIsEmpty = arrayList.isEmpty();
        ?? hashSet2 = le2.X;
        if (!zIsEmpty && !arrayList2.isEmpty()) {
            HashSet hashSetQ1 = i81.q1(arrayList);
            ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (hashSetQ1.contains((String) listIterator.previous())) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            if (iNextIndex > 0) {
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        String str = (String) obj;
                        if (hashSetQ1.contains(str)) {
                            while (i < arrayList.size() && !tt3.o0(arrayList.get(i), str)) {
                                i++;
                            }
                            if (i == arrayList.size()) {
                                break;
                            }
                            i++;
                        }
                    } else {
                        hashSet2 = new HashSet();
                        for (int i3 = 0; i3 < iNextIndex; i3++) {
                            if (!hashSetQ1.contains(arrayList2.get(i3))) {
                                hashSet2.add(Integer.valueOf(i3));
                            }
                        }
                    }
                }
            }
        }
        int size2 = arrayList2.size();
        boolean[] zArr = new boolean[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            zArr[i4] = hashSet.contains(arrayList2.get(i4)) || hashSet2.contains(Integer.valueOf(i4));
        }
        return zArr;
    }

    public static void M(MediaFormat mediaFormat, v81 v81Var) {
        if (v81Var != null) {
            N(mediaFormat, "color-transfer", v81Var.c);
            N(mediaFormat, "color-standard", v81Var.a);
            N(mediaFormat, "color-range", v81Var.b);
            byte[] bArr = v81Var.d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
    }

    public static void N(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    public static final c85 O(zk7 zk7Var, int i, int i2, int i3, int i4, int i5, e85 e85Var, List list, ud6[] ud6VarArr, int i6, int i7, int[] iArr, int i8) {
        int i9;
        float f;
        long j;
        int i10;
        int i11;
        int i12;
        List list2 = list;
        long j2 = i5;
        int i13 = i7 - i6;
        int[] iArr2 = new int[i13];
        int i14 = i6;
        int iMax = 0;
        int i15 = 0;
        int i16 = 0;
        int iMin = 0;
        float f2 = 0.0f;
        while (i14 < i7) {
            x75 x75Var = (x75) list2.get(i14);
            float fT = v62.T(v62.R(x75Var));
            if (fT > 0.0f) {
                f2 += fT;
                i15++;
                j = j2;
                i10 = i14;
            } else {
                int i17 = i3 - i16;
                ud6 ud6VarS = ud6VarArr[i14];
                j = j2;
                if (ud6VarS == null) {
                    if (i3 == Integer.MAX_VALUE) {
                        i10 = i14;
                        i11 = i15;
                        i12 = Integer.MAX_VALUE;
                    } else {
                        i10 = i14;
                        i11 = i15;
                        i12 = i17 < 0 ? 0 : i17;
                    }
                    ud6VarS = x75Var.S(zk7Var.g(0, i12, i4, false));
                } else {
                    i10 = i14;
                    i11 = i15;
                }
                ud6 ud6Var = ud6VarS;
                int iJ = zk7Var.j(ud6Var);
                int i18 = zk7Var.i(ud6Var);
                iArr2[i10 - i6] = iJ;
                int i19 = i17 - iJ;
                if (i19 < 0) {
                    i19 = 0;
                }
                iMin = Math.min(i5, i19);
                i16 += iJ + iMin;
                iMax = Math.max(iMax, i18);
                ud6VarArr[i10] = ud6Var;
                i15 = i11;
            }
            i14 = i10 + 1;
            j2 = j;
        }
        long j3 = j2;
        if (i15 == 0) {
            i16 -= iMin;
            i9 = 0;
        } else {
            long j4 = (r22 - 1) * j3;
            long jRound = ((i3 != Integer.MAX_VALUE ? i3 : i) - i16) - j4;
            if (jRound < 0) {
                jRound = 0;
            }
            float f3 = jRound / f2;
            for (int i20 = i6; i20 < i7; i20++) {
                jRound -= Math.round(v62.T(v62.R((x75) list2.get(i20))) * f3);
            }
            int i21 = i6;
            int i22 = iMax;
            int i23 = 0;
            while (i21 < i7) {
                if (ud6VarArr[i21] == null) {
                    x75 x75Var2 = (x75) list2.get(i21);
                    f = f3;
                    al7 al7VarR = v62.R(x75Var2);
                    float fT2 = v62.T(al7VarR);
                    if (fT2 <= 0.0f) {
                        eq3.b("All weights <= 0 should have placeables");
                    }
                    int iSignum = Long.signum(jRound);
                    long j5 = jRound - iSignum;
                    int iMax2 = Math.max(0, Math.round(fT2 * f) + iSignum);
                    ud6 ud6VarS2 = x75Var2.S(zk7Var.g((!(al7VarR != null ? al7VarR.b : true) || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, i4, true));
                    int iJ2 = zk7Var.j(ud6VarS2);
                    int i24 = zk7Var.i(ud6VarS2);
                    iArr2[i21 - i6] = iJ2;
                    i23 += iJ2;
                    int iMax3 = Math.max(i22, i24);
                    ud6VarArr[i21] = ud6VarS2;
                    i22 = iMax3;
                    jRound = j5;
                } else {
                    f = f3;
                }
                i21++;
                list2 = list;
                f3 = f;
            }
            i9 = (int) (i23 + j4);
            int i25 = i3 - i16;
            if (i9 < 0) {
                i9 = 0;
            }
            if (i9 > i25) {
                i9 = i25;
            }
            iMax = i22;
        }
        int i26 = i9 + i16;
        if (i26 < 0) {
            i26 = 0;
        }
        int iMax4 = Math.max(i26, i);
        int iMax5 = Math.max(iMax, Math.max(i2, 0));
        int[] iArr3 = new int[i13];
        zk7Var.f(iMax4, iArr2, iArr3, e85Var);
        return zk7Var.h(ud6VarArr, e85Var, iArr3, iMax4, iMax5, iArr, i8, i6, i7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void P(kl5 kl5Var, f13 f13Var) {
        tx5 tx5Var = kl5Var.k0;
        if (tx5Var == null) {
            tx5Var = new tx5((sx5) kl5Var);
            kl5Var.k0 = tx5Var;
        }
        s46 snapshotObserver = ((rg) eh9.B0(kl5Var)).getSnapshotObserver();
        snapshotObserver.a.c(tx5Var, tx5.Y, f13Var);
    }

    public static g07 Q(byte[] bArr) {
        UUID[] uuidArr;
        i86 i86Var = new i86(bArr);
        if (i86Var.c < 32) {
            return null;
        }
        i86Var.N(0);
        int iA = i86Var.a();
        int iM = i86Var.m();
        if (iM != iA) {
            r55.p0("PsshAtomUtil", "Advertised atom size (" + iM + ") does not match buffer size: " + iA);
            return null;
        }
        int iM2 = i86Var.m();
        if (iM2 != 1886614376) {
            wl1.z("Atom type is not pssh: ", iM2, "PsshAtomUtil");
            return null;
        }
        int iE = ne0.e(i86Var.m());
        if (iE > 1) {
            wl1.z("Unsupported pssh version: ", iE, "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(i86Var.u(), i86Var.u());
        if (iE == 1) {
            int iE2 = i86Var.E();
            uuidArr = new UUID[iE2];
            for (int i = 0; i < iE2; i++) {
                uuidArr[i] = new UUID(i86Var.u(), i86Var.u());
            }
        } else {
            uuidArr = null;
        }
        int iE3 = i86Var.E();
        int iA2 = i86Var.a();
        if (iE3 == iA2) {
            byte[] bArr2 = new byte[iE3];
            i86Var.k(bArr2, 0, iE3);
            return new g07(uuid, iE, bArr2, uuidArr);
        }
        r55.p0("PsshAtomUtil", "Atom data size (" + iE3 + ") does not match the bytes left: " + iA2);
        return null;
    }

    public static byte[] R(UUID uuid, byte[] bArr) {
        g07 g07VarQ = Q(bArr);
        if (g07VarQ == null) {
            return null;
        }
        UUID uuid2 = g07VarQ.a;
        if (uuid.equals(uuid2)) {
            return g07VarQ.c;
        }
        r55.p0("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }

    public static final q38 S(Context context, String str, String str2, int i) {
        q38 q38Var = new q38();
        q38Var.a = context;
        q38Var.b = str;
        q38Var.d = context.getString(i);
        q38Var.e = IconCompat.a(str.equals("search") ? R.drawable.look_shortcut_search : R.drawable.look_shortcut_library, context);
        q38Var.c = new Intent[]{new Intent(context, (Class<?>) MainActivity.class).setAction(str2)};
        if (TextUtils.isEmpty(q38Var.d)) {
            qi0.n("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = q38Var.c;
        if (intentArr != null && intentArr.length != 0) {
            return q38Var;
        }
        qi0.n("Shortcut must have an intent");
        return null;
    }

    public static final Object T(Object[] objArr, f13 f13Var, lf1 lf1Var, int i) {
        return U(Arrays.copyOf(objArr, objArr.length), bi1.i, f13Var, lf1Var, ((i << 6) & 7168) | 384);
    }

    public static final Object U(Object[] objArr, to7 to7Var, f13 f13Var, lf1 lf1Var, int i) {
        Object[] objArr2;
        to7 to7Var2;
        Object obj;
        Object objE;
        b33 b33Var = (b33) lf1Var;
        long j = b33Var.U;
        y76.q(36);
        String string = Long.toString(j, 36);
        string.getClass();
        to7Var.getClass();
        qn7 qn7Var = (qn7) b33Var.k(sn7.a);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            Object objM = (qn7Var == null || (objE = qn7Var.e(string)) == null) ? null : to7Var.m(objE);
            if (objM == null) {
                objM = f13Var.a();
            }
            objArr2 = objArr;
            to7Var2 = to7Var;
            mn7 mn7Var = new mn7(to7Var2, qn7Var, string, objM, objArr2);
            b33Var.k0(mn7Var);
            objP = mn7Var;
        } else {
            objArr2 = objArr;
            to7Var2 = to7Var;
        }
        mn7 mn7Var2 = (mn7) objP;
        Object objA = Arrays.equals(objArr2, mn7Var2.i0) ? mn7Var2.h0 : null;
        if (objA == null) {
            objA = f13Var.a();
        }
        boolean zI = b33Var.i(mn7Var2) | ((((i & 112) ^ 48) > 32 && b33Var.i(to7Var2)) || (i & 48) == 32) | b33Var.i(qn7Var) | b33Var.g(string) | b33Var.i(objA) | b33Var.i(objArr2);
        Object objP2 = b33Var.P();
        if (zI || objP2 == zh0Var) {
            Object[] objArr3 = objArr2;
            obj = objA;
            dk dkVar = new dk((Object) mn7Var2, (Object) to7Var2, (Object) qn7Var, (Object) string, obj, (Object) objArr3, (byte) 13);
            b33Var.k0(dkVar);
            objP2 = dkVar;
        } else {
            obj = objA;
        }
        mj7.e0((f13) objP2, b33Var);
        return obj;
    }

    public static final Object V(Object[] objArr, to7 to7Var, f13 f13Var, lf1 lf1Var, int i) {
        return U(Arrays.copyOf(objArr, objArr.length), to7Var, f13Var, lf1Var, ((i << 3) & 7168) | 384);
    }

    public static void W(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(u06.k(i, "csd-"), ByteBuffer.wrap((byte[]) list.get(i)));
        }
    }

    public static void X(Service service, int i, Notification notification, int i2) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            fq.t(service, i, notification, i2);
        } else if (i3 >= 29) {
            fq.s(service, i, notification, i2);
        } else {
            service.startForeground(i, notification);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object Y(int i, Object obj, eg7 eg7Var, ax2 ax2Var, int i2) {
        Object[] objArr;
        Object[] objArr2;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        boolean z = false;
        int i3 = 0;
        z = false;
        if ((i & 1) == 0 || tt3.o0(eg7Var.b, ax2Var)) {
            objArr = false;
        } else {
            ax2 ax2Var2 = ax2.h0;
            if (ax2Var.compareTo(ax2Var2) >= 0 && tt3.s0(eg7Var.b.X, ax2Var2.X) < 0) {
                objArr = true;
            }
        }
        if ((i & 2) != 0) {
            eg7Var.getClass();
            objArr2 = i2 != 0;
        }
        if (objArr2 != true && objArr != true) {
            return obj;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int i4 = objArr != false ? ax2Var.X : eg7Var.b.X;
            if (objArr2 != true) {
                eg7Var.getClass();
            } else if (i2 == 1) {
                z = true;
            }
            return Typeface.create((Typeface) obj, i4, z);
        }
        Object[] objArr3 = objArr2 == true && i2 == 1;
        if (objArr3 == true && objArr == true) {
            i3 = 3;
        } else if (objArr == true) {
            i3 = 1;
        } else if (objArr3 != false) {
            i3 = 2;
        }
        return Typeface.create((Typeface) obj, i3);
    }

    public static hs1 Z(Context context, hs1 hs1Var, String str, mo8 mo8Var) {
        Map mapSingletonMap;
        Object tg7Var;
        b58 b58VarD;
        byte[] bArr;
        long j;
        qb8 qb8Var = qb8.a;
        jz jzVar = mo8Var.a;
        String str2 = mo8Var.b;
        int i = jzVar.a;
        fa3.X.getClass();
        fa3 fa3VarM = ww1.M(i);
        String strG = qb8.g(str, fa3VarM != null ? fa3VarM.c() : null);
        if (qb8.e()) {
            int i2 = jzVar.a;
            try {
                b58VarD = qb8Var.d(context);
                bArr = (byte[]) b58VarD.g(strG).b.get("auvalys-itag");
                j = i2;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if ((bArr != null ? ByteBuffer.wrap(bArr).getLong() : -1L) != j) {
                if (!b58VarD.f(strG).isEmpty()) {
                    b58VarD.l(strG);
                }
                xd5 xd5Var = new xd5((byte) 12);
                xd5Var.d("auvalys-itag", Long.valueOf(j));
                b58VarD.b(strG, xd5Var);
                tg7Var = dj9.a;
                Throwable thA = ug7.a(tg7Var);
                if (thA != null) {
                    Log.w("AuvalysSources", "checking the cached format failed", thA);
                }
            }
        }
        gs1 gs1VarA = hs1Var.a();
        gs1VarA.a = Uri.parse(jzVar.d);
        gs1VarA.h = strG;
        Map map = hs1Var.e;
        map.getClass();
        if (str2.length() == 0) {
            mapSingletonMap = he2.X;
        } else {
            mapSingletonMap = Collections.singletonMap("User-Agent", str2);
            mapSingletonMap.getClass();
        }
        gs1VarA.e = q65.j0(map, mapSingletonMap);
        return gs1VarA.a();
    }

    public static final long a(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final void b(final bq bqVar, final String str, List list, final boolean z, final f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        final f13 f13Var2;
        b33 b33Var;
        ce1 ce1VarY;
        String strH;
        ce1 ce1Var;
        String str2;
        String str3;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z2;
        Object obj;
        int i7;
        final List list2;
        oo6 oo6Var;
        bqVar.getClass();
        str.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1560201771);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var2.g(bqVar) : b33Var2.i(bqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.g(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? b33Var2.g(list) : b33Var2.i(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var2.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            f13Var2 = f13Var;
            i2 |= b33Var2.i(f13Var2) ? 16384 : 8192;
        } else {
            f13Var2 = f13Var;
        }
        if (b33Var2.S(i2 & 1, (i2 & 9363) != 9362)) {
            final Context context = (Context) b33Var2.k(ch.b);
            Object objP = b33Var2.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = n62.N(hk6.Z);
                b33Var2.k0(objP);
            }
            final zq5 zq5Var = (zq5) objP;
            boolean zIsEmpty = list.isEmpty();
            String strI = un9.i(R.string.library_cancel, b33Var2);
            if (zIsEmpty) {
                b33Var2.b0(166717425);
                b33Var2.q(false);
                ce1VarY = null;
            } else {
                b33Var2.b0(166767614);
                ce1VarY = rw.Y(-847382275, new o71(zq5Var, (byte) 8), b33Var2);
                b33Var2.q(false);
            }
            String strI2 = un9.i(R.string.backup_export_title, b33Var2);
            if (zIsEmpty) {
                strH = um2.h(b33Var2, -410241343, R.string.backup_export_empty, b33Var2, false);
            } else {
                b33Var2.b0(167468616);
                b33Var2.q(false);
                strH = null;
            }
            String strI3 = un9.i(R.string.backup_export_save, b33Var2);
            boolean z3 = !zIsEmpty;
            int i8 = i2 & 896;
            int i9 = i2 & 57344;
            boolean z4 = (i8 == 256 || ((i2 & 512) != 0 && b33Var2.i(list))) | (i9 == 16384);
            int i10 = i2 & 14;
            boolean z5 = z4 | (i10 == 4 || ((i2 & 8) != 0 && b33Var2.i(bqVar)));
            int i11 = i2 & 7168;
            int i12 = i2;
            boolean z6 = (i11 == 2048) | z5;
            int i13 = i12 & 112;
            boolean zI = z6 | (i13 == 32) | b33Var2.i(context);
            Object objP2 = b33Var2.P();
            if (zI || objP2 == obj2) {
                final byte b2 = 0;
                ce1Var = ce1VarY;
                str2 = strH;
                str3 = strI2;
                i3 = i9;
                i4 = i10;
                i5 = i12;
                i6 = i11;
                z2 = false;
                obj = obj2;
                i7 = i13;
                list2 = list;
                objP2 = new f13() { // from class: lk6
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b3 = b2;
                        dj9 dj9Var = dj9.a;
                        zq5 zq5Var2 = zq5Var;
                        f13 f13Var3 = f13Var2;
                        List list3 = list2;
                        switch (b3) {
                            case 0:
                                List listS1 = i81.s1(list3);
                                hk6 hk6Var = (hk6) zq5Var2.getValue();
                                f13Var3.a();
                                bq bqVar2 = bqVar;
                                rr5.Y(bqVar2.b, null, null, new nk6(bqVar2, listS1, hk6Var, z, str, false, context, null), 3);
                                break;
                            default:
                                List listS12 = i81.s1(list3);
                                hk6 hk6Var2 = (hk6) zq5Var2.getValue();
                                f13Var3.a();
                                bq bqVar3 = bqVar;
                                rr5.Y(bqVar3.b, null, null, new nk6(bqVar3, listS12, hk6Var2, z, str, true, context, null), 3);
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var2.k0(objP2);
            } else {
                ce1Var = ce1VarY;
                str2 = strH;
                str3 = strI2;
                i3 = i9;
                i4 = i10;
                i5 = i12;
                z2 = false;
                i6 = i11;
                obj = obj2;
                i7 = i13;
                list2 = list;
            }
            oo6 oo6Var2 = new oo6(strI3, true, false, z3, (f13) objP2, 12);
            String strI4 = un9.i(R.string.backup_export_share, b33Var2);
            boolean zI2 = (i3 == 16384 ? true : z2) | ((i8 == 256 || ((i5 & 512) != 0 && b33Var2.i(list2))) ? true : z2) | ((i4 == 4 || ((i5 & 8) != 0 && b33Var2.i(bqVar))) ? true : z2) | (i6 == 2048 ? true : z2) | (i7 != 32 ? z2 : true) | b33Var2.i(context);
            Object objP3 = b33Var2.P();
            Object obj3 = obj;
            if (zI2 || objP3 == obj3) {
                final byte b3 = 1;
                oo6Var = oo6Var2;
                Object obj4 = new f13() { // from class: lk6
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b32 = b3;
                        dj9 dj9Var = dj9.a;
                        zq5 zq5Var2 = zq5Var;
                        f13 f13Var3 = f13Var;
                        List list3 = list2;
                        switch (b32) {
                            case 0:
                                List listS1 = i81.s1(list3);
                                hk6 hk6Var = (hk6) zq5Var2.getValue();
                                f13Var3.a();
                                bq bqVar2 = bqVar;
                                rr5.Y(bqVar2.b, null, null, new nk6(bqVar2, listS1, hk6Var, z, str, false, context, null), 3);
                                break;
                            default:
                                List listS12 = i81.s1(list3);
                                hk6 hk6Var2 = (hk6) zq5Var2.getValue();
                                f13Var3.a();
                                bq bqVar3 = bqVar;
                                rr5.Y(bqVar3.b, null, null, new nk6(bqVar3, listS12, hk6Var2, z, str, true, context, null), 3);
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var2.k0(obj4);
                objP3 = obj4;
            } else {
                oo6Var = oo6Var2;
            }
            oo6 oo6Var3 = new oo6(strI4, false, false, z3, (f13) objP3, 14);
            Object objP4 = b33Var2.P();
            if (objP4 == obj3) {
                objP4 = new yi6((byte) 4);
                b33Var2.k0(objP4);
            }
            b33Var = b33Var2;
            String str4 = str3;
            n62.j(str4, str2, r55.Z(oo6Var, oo6Var3, new oo6(strI, false, true, false, (f13) objP4, 54)), f13Var, null, false, false, ce1Var, b33Var, ((i5 >> 3) & 7168) | 1572864, 48);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v80(bqVar, str, list, z, f13Var, i, (byte) 1);
        }
    }

    public static final void c(f13 f13Var, ll5 ll5Var, xa4 xa4Var, ma4 ma4Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1055276397);
        int i2 = (b33Var.i(f13Var) ? 4 : 2) | i | (b33Var.g(ll5Var) ? 32 : 16) | (b33Var.g(xa4Var) ? 256 : 128) | (b33Var.g(ma4Var) ? 2048 : 1024);
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            w22.b(rw.Y(-933153643, new la4((Object) xa4Var, (Object) ll5Var, (Object) ma4Var, (Object) n62.T(f13Var, b33Var), (byte) 0), b33Var), b33Var, 6);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gh4((byte) 17, i, f13Var, ll5Var, xa4Var, ma4Var);
        }
    }

    public static final void d(nh4 nh4Var, bi4 bi4Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-709389590);
        int i2 = i | 16 | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                bi4Var = (bi4) b33Var.k(mv4.a);
            } else {
                b33Var.V();
            }
            b33Var.r();
            if (nh4Var == nh4.ON_DESTROY) {
                qi0.n("LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked.");
                return;
            }
            zq5 zq5VarT = n62.T(f13Var, b33Var);
            boolean zG = b33Var.g(zq5VarT) | b33Var.i(bi4Var);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                objP = new ox3((Object) bi4Var, (Object) nh4Var, zq5VarT, (byte) 5);
                b33Var.k0(objP);
            }
            mj7.R(bi4Var, (h13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4(nh4Var, bi4Var, f13Var, i);
        }
    }

    public static final void e(bi4 bi4Var, h13 h13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1220373486);
        int i2 = i | 16 | (b33Var.i(h13Var) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                bi4Var = (bi4) b33Var.k(mv4.a);
            } else {
                b33Var.V();
            }
            int i3 = i2 & (-113);
            b33Var.r();
            boolean zG = b33Var.g(dj9.a) | b33Var.g(bi4Var);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                objP = new gi4(bi4Var.g());
                b33Var.k0(objP);
            }
            f(bi4Var, (gi4) objP, h13Var, b33Var, i3 & 896);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cy1(bi4Var, h13Var, i, (byte) 29);
        }
    }

    public static final void f(bi4 bi4Var, gi4 gi4Var, h13 h13Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(912823238);
        if ((i & 6) == 0) {
            i2 = (b33Var.i(bi4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(gi4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(h13Var) ? 256 : 128;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            boolean zI = b33Var.i(gi4Var) | ((i2 & 896) == 256) | b33Var.i(bi4Var);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new ox3((Object) bi4Var, (Object) gi4Var, h13Var, (byte) 6);
                b33Var.k0(objP);
            }
            mj7.S(bi4Var, gi4Var, (h13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) bi4Var, (Object) gi4Var, (w13) h13Var, i, (byte) 12);
        }
    }

    public static final void g(Boolean bool, Object obj, bi4 bi4Var, h13 h13Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(696924721);
        if ((i & 6) == 0) {
            i2 = (b33Var.i(bool) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(obj) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.i(h13Var) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                bi4Var = (bi4) b33Var.k(mv4.a);
            } else {
                b33Var.V();
            }
            int i3 = i2 & (-897);
            b33Var.r();
            boolean zG = b33Var.g(bool) | b33Var.g(obj) | b33Var.g(bi4Var);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                objP = new ki4(bi4Var.g());
                b33Var.k0(objP);
            }
            h(bi4Var, (ki4) objP, h13Var, b33Var, (i3 >> 3) & 896);
        } else {
            b33Var.V();
        }
        bi4 bi4Var2 = bi4Var;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ae1((byte) 5, i, bool, obj, bi4Var2, h13Var);
        }
    }

    public static final void h(bi4 bi4Var, ki4 ki4Var, h13 h13Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(228371534);
        if ((i & 6) == 0) {
            i2 = (b33Var.i(bi4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(ki4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(h13Var) ? 256 : 128;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            boolean zI = b33Var.i(ki4Var) | ((i2 & 896) == 256) | b33Var.i(bi4Var);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new ox3((Object) bi4Var, (Object) ki4Var, h13Var, (byte) 7);
                b33Var.k0(objP);
            }
            mj7.S(bi4Var, ki4Var, (h13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) bi4Var, (Object) ki4Var, (w13) h13Var, i, (byte) 13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(final String str, final h13 h13Var, final ll5 ll5Var, boolean z, b89 b89Var, v13 v13Var, v13 v13Var2, w57 w57Var, k54 k54Var, i54 i54Var, boolean z2, int i, int i2, p08 p08Var, r49 r49Var, lf1 lf1Var, final int i3, final int i4, final int i5) {
        final b89 b89Var2;
        int i6;
        final v13 v13Var3;
        int i7;
        v13 v13Var4;
        int i8;
        int i9;
        int i10;
        k54 k54Var2;
        int i11;
        i54 i54Var2;
        int i12;
        int i13;
        final boolean z3;
        int i14;
        int i15;
        final boolean z4;
        final w57 w57Var2;
        final int i16;
        final v13 v13Var5;
        final k54 k54Var3;
        final boolean z5;
        final i54 i54Var3;
        final int i17;
        final p08 p08Var2;
        final r49 r49Var2;
        zb7 zb7VarU;
        b89 b89Var3;
        final v13 v13Var6;
        final w57 w57Var3;
        final int i18;
        final p08 p08Var3;
        final k54 k54Var4;
        final i54 i54Var4;
        final boolean z6;
        final r49 r49VarU;
        final int i19;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1901501544);
        int i20 = i3 | (b33Var.g(str) ? 4 : 2);
        if ((i3 & 48) == 0) {
            i20 |= b33Var.i(h13Var) ? 32 : 16;
        }
        int i21 = i20 | 27648;
        if ((i5 & 32) == 0) {
            b89Var2 = b89Var;
            int i22 = b33Var.g(b89Var2) ? 131072 : 65536;
            int i23 = i21 | i22;
            i6 = i5 & 64;
            if (i6 == 0) {
                i23 |= 1572864;
                v13Var3 = v13Var;
            } else {
                v13Var3 = v13Var;
                if ((i3 & 1572864) == 0) {
                    i23 |= b33Var.i(v13Var3) ? 1048576 : 524288;
                }
            }
            i7 = i5 & 128;
            if (i7 == 0) {
                i23 |= 12582912;
                v13Var4 = v13Var2;
            } else {
                v13Var4 = v13Var2;
                if ((i3 & 12582912) == 0) {
                    i8 = 65536;
                    i23 |= b33Var.i(v13Var4) ? 8388608 : 4194304;
                }
                i9 = i23 | 905969664;
                int i24 = i4 | 28086;
                i10 = i5 & 32768;
                if (i10 != 0) {
                    i24 = 224694 | i4;
                    k54Var2 = k54Var;
                } else {
                    k54Var2 = k54Var;
                    if ((i4 & 196608) == 0) {
                        i24 |= b33Var.g(k54Var2) ? 131072 : i8;
                    }
                }
                i11 = i5 & i8;
                if (i11 != 0) {
                    i12 = i24 | 1572864;
                    i54Var2 = i54Var;
                } else {
                    i54Var2 = i54Var;
                    i12 = i24 | (b33Var.g(i54Var2) ? 1048576 : 524288);
                }
                i13 = i5 & 131072;
                if (i13 == 0) {
                    z3 = z2;
                    if ((i4 & 12582912) == 0) {
                        i14 = 524288;
                        i12 |= b33Var.h(z3) ? 8388608 : 4194304;
                    }
                    if ((i4 & 100663296) == 0) {
                        i12 |= ((i5 & 262144) == 0 && b33Var.e(i)) ? 67108864 : 33554432;
                    }
                    i15 = i5 & i14;
                    if (i15 == 0) {
                        i12 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        i12 |= b33Var.e(i2) ? 536870912 : 268435456;
                    }
                    if (b33Var.S(i9 & 1, ((i9 & 306783379) != 306783378 && (i12 & 306783379) == 306783378 && (((6 | (((i5 & 2097152) == 0 || !b33Var.g(p08Var)) ? (char) 16 : ' ')) | (((i5 & 4194304) == 0 || !b33Var.g(r49Var)) ? 128 : 256)) & 147) == 146) ? false : true)) {
                        b33Var.V();
                        z4 = z;
                        w57Var2 = w57Var;
                        i16 = i;
                        v13Var5 = v13Var4;
                        k54Var3 = k54Var2;
                        z5 = z3;
                        i54Var3 = i54Var2;
                        i17 = i2;
                        p08Var2 = p08Var;
                        r49Var2 = r49Var;
                    } else {
                        b33Var.X();
                        if ((i3 & 1) == 0 || b33Var.B()) {
                            b89Var3 = (i5 & 32) != 0 ? (b89) b33Var.k(z69.a) : b89Var2;
                            if (i6 != 0) {
                                v13Var3 = null;
                            }
                            v13 v13Var7 = i7 == 0 ? v13Var4 : null;
                            w57 w57Var4 = n69.q0;
                            if (i10 != 0) {
                                k54Var2 = k54.e;
                            }
                            if (i11 != 0) {
                                i54Var2 = i54.c;
                            }
                            if (i13 != 0) {
                                z3 = false;
                            }
                            int i25 = (i5 & 262144) != 0 ? z3 ? 1 : Integer.MAX_VALUE : i;
                            int i26 = i15 != 0 ? 1 : i2;
                            p08 p08VarB = (i5 & 2097152) != 0 ? v08.b(4, b33Var) : p08Var;
                            if ((i5 & 4194304) != 0) {
                                v13Var6 = v13Var7;
                                w57Var3 = w57Var4;
                                i18 = i26;
                                p08Var3 = p08VarB;
                                r49VarU = js5.u(6, b33Var);
                                k54Var4 = k54Var2;
                                i54Var4 = i54Var2;
                                z6 = true;
                            } else {
                                v13Var6 = v13Var7;
                                w57Var3 = w57Var4;
                                i18 = i26;
                                p08Var3 = p08VarB;
                                k54Var4 = k54Var2;
                                i54Var4 = i54Var2;
                                z6 = true;
                                r49VarU = r49Var;
                            }
                            i19 = i25;
                        } else {
                            b33Var.V();
                            w57Var3 = w57Var;
                            i18 = i2;
                            p08Var3 = p08Var;
                            r49VarU = r49Var;
                            b89Var3 = b89Var2;
                            v13Var6 = v13Var4;
                            k54Var4 = k54Var2;
                            i54Var4 = i54Var2;
                            z6 = z;
                            i19 = i;
                        }
                        b33Var.r();
                        b33Var.b0(1310000147);
                        Object objP = b33Var.P();
                        if (objP == kf1.a) {
                            objP = fo0.h(b33Var);
                        }
                        final aq5 aq5Var = (aq5) objP;
                        b33Var.q(false);
                        b33Var.b0(1981926178);
                        long jB = b89Var3.b();
                        if (jB == 16) {
                            jB = r49VarU.e(z6, false, ((Boolean) o42.M(aq5Var, b33Var, 0).getValue()).booleanValue());
                        }
                        long j = jB;
                        b33Var.q(false);
                        final b89 b89VarD = b89Var3.d(new b89(j, 0L, null, null, 0L, null, 0, 0L, null, 16777214));
                        st3.d(u79.a.a(r49VarU.k), rw.Y(1874034984, new v13() { // from class: x26
                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                lf1 lf1Var2 = (lf1) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                b33 b33Var2 = (b33) lf1Var2;
                                if (b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    ll5 ll5VarJ0 = il5.b;
                                    v13 v13Var8 = v13Var3;
                                    if (v13Var8 != null) {
                                        b33Var2.b0(-2119688641);
                                        Object objP2 = b33Var2.P();
                                        if (objP2 == kf1.a) {
                                            objP2 = new mu8((byte) 24);
                                            b33Var2.k0(objP2);
                                        }
                                        ll5VarJ0 = rr5.j0(nw7.b(ll5VarJ0, true, (h13) objP2), 0.0f, nl8.v(b33Var2), 0.0f, 0.0f, 13);
                                        b33Var2.q(false);
                                    } else {
                                        b33Var2.b0(-2119398202);
                                        b33Var2.q(false);
                                    }
                                    ll5 ll5VarC = ll5Var.c(ll5VarJ0);
                                    aq8.f(R.string.default_error_message, b33Var2);
                                    ll5 ll5VarA = l68.a(ll5VarC, 280.0f, 56.0f);
                                    r49 r49Var3 = r49VarU;
                                    nb8 nb8Var = new nb8(r49Var3.i);
                                    String str2 = str;
                                    boolean z7 = z6;
                                    boolean z8 = z3;
                                    w57 w57Var5 = w57Var3;
                                    aq5 aq5Var2 = aq5Var;
                                    s55.c(str2, h13Var, ll5VarA, z7, false, b89VarD, k54Var4, i54Var4, z8, i19, i18, w57Var5, null, aq5Var2, nb8Var, rw.Y(-1189274459, new z26(str2, z7, z8, w57Var5, aq5Var2, v13Var8, v13Var6, r49Var3, p08Var3), b33Var2), b33Var2, 0, 196608, 4096);
                                } else {
                                    b33Var2.V();
                                }
                                return dj9.a;
                            }
                        }, b33Var), b33Var, 56);
                        b89Var2 = b89Var3;
                        z4 = z6;
                        k54Var3 = k54Var4;
                        i54Var3 = i54Var4;
                        z5 = z3;
                        i16 = i19;
                        i17 = i18;
                        w57Var2 = w57Var3;
                        p08Var2 = p08Var3;
                        r49Var2 = r49VarU;
                        v13Var5 = v13Var6;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new v13() { // from class: y26
                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT0 = o42.t0(i3 | 1);
                                int iT02 = o42.t0(i4);
                                f72.i(str, h13Var, ll5Var, z4, b89Var2, v13Var3, v13Var5, w57Var2, k54Var3, i54Var3, z5, i16, i17, p08Var2, r49Var2, (lf1) obj, iT0, iT02, i5);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i12 |= 12582912;
                z3 = z2;
                i14 = 524288;
                if ((i4 & 100663296) == 0) {
                }
                i15 = i5 & i14;
                if (i15 == 0) {
                }
                if (b33Var.S(i9 & 1, ((i9 & 306783379) != 306783378 && (i12 & 306783379) == 306783378 && (((6 | (((i5 & 2097152) == 0 || !b33Var.g(p08Var)) ? (char) 16 : ' ')) | (((i5 & 4194304) == 0 || !b33Var.g(r49Var)) ? 128 : 256)) & 147) == 146) ? false : true)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            i8 = 65536;
            i9 = i23 | 905969664;
            int i242 = i4 | 28086;
            i10 = i5 & 32768;
            if (i10 != 0) {
            }
            i11 = i5 & i8;
            if (i11 != 0) {
            }
            i13 = i5 & 131072;
            if (i13 == 0) {
            }
            i14 = 524288;
            if ((i4 & 100663296) == 0) {
            }
            i15 = i5 & i14;
            if (i15 == 0) {
            }
            if (b33Var.S(i9 & 1, ((i9 & 306783379) != 306783378 && (i12 & 306783379) == 306783378 && (((6 | (((i5 & 2097152) == 0 || !b33Var.g(p08Var)) ? (char) 16 : ' ')) | (((i5 & 4194304) == 0 || !b33Var.g(r49Var)) ? 128 : 256)) & 147) == 146) ? false : true)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        } else {
            b89Var2 = b89Var;
        }
        int i232 = i21 | i22;
        i6 = i5 & 64;
        if (i6 == 0) {
        }
        i7 = i5 & 128;
        if (i7 == 0) {
        }
        i8 = 65536;
        i9 = i232 | 905969664;
        int i2422 = i4 | 28086;
        i10 = i5 & 32768;
        if (i10 != 0) {
        }
        i11 = i5 & i8;
        if (i11 != 0) {
        }
        i13 = i5 & 131072;
        if (i13 == 0) {
        }
        i14 = 524288;
        if ((i4 & 100663296) == 0) {
        }
        i15 = i5 & i14;
        if (i15 == 0) {
        }
        if (b33Var.S(i9 & 1, ((i9 & 306783379) != 306783378 && (i12 & 306783379) == 306783378 && (((6 | (((i5 & 2097152) == 0 || !b33Var.g(p08Var)) ? (char) 16 : ' ')) | (((i5 & 4194304) == 0 || !b33Var.g(r49Var)) ? 128 : 256)) & 147) == 146) ? false : true)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void j(long j, boolean z, f13 f13Var, lf1 lf1Var, int i) {
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1006477116);
        int i2 = i | (b33Var.f(j) ? 4 : 2) | (b33Var.h(z) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            ll5 ll5VarM = l68.m(il5.b, 34.0f);
            fk7 fk7Var = hk7.a;
            de0.a(bi1.j(bi1.h(rr5.B(rr5.f0(eh9.Z(bi1.j(rr5.B(ll5VarM, fk7Var), 2.0f, z ? -4294967296L : 0L, fk7Var), false, null, null, f13Var, 15), z ? 5.0f : 3.0f), fk7Var), j, oz.z), 0.8f, p81.c(-4294967296L, 0.18f), fk7Var), b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new j03(j, z, f13Var, i);
        }
    }

    public static final void k(ce1 ce1Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-71795652);
        byte b2 = 6;
        if (b33Var.S(i & 1, (i & 3) != 2)) {
            o32.a(rr5.g0(l68.f(il5.b, 1.0f), 14.0f, 6.0f), new ys(8.0f, true, new qi0(b2)), new ys(8.0f, true, new qi0(b2)), null, 0, 0, rw.Y(892266935, new ib3(ce1Var, b2), b33Var), b33Var, 1573302, 56);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xh2(ce1Var, i, b2);
        }
    }

    public static final void l(String str, lf1 lf1Var, int i) {
        b33 b33Var;
        str.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2137273439);
        int i2 = i | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.g0(il5.b, 16.0f, 8.0f), -26272052956626944L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var, (i2 & 14) | 432, 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 19, i, str);
        }
    }

    public static final void m(String str, lf1 lf1Var, int i) {
        b33 b33Var;
        str.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1929708936);
        int i2 = i | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.i0(il5.b, 16.0f, 14.0f, 16.0f, 4.0f), -3671307979849728L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(i89.b)).i, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, (i2 & 14) | 384, 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 20, i, str);
        }
    }

    public static final void n(final String str, hl3 hl3Var, boolean z, boolean z2, ll5 ll5Var, final f13 f13Var, lf1 lf1Var, final int i, final int i2) {
        hl3 hl3Var2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        f13 f13Var2;
        b33 b33Var;
        final ll5 ll5Var2;
        final hl3 hl3Var3;
        final boolean z5;
        final boolean z6;
        long j;
        str.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1541337944);
        int i6 = i | (b33Var2.g(str) ? 4 : 2);
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 = i6 | 48;
            hl3Var2 = hl3Var;
        } else {
            hl3Var2 = hl3Var;
            i3 = i6 | (b33Var2.g(hl3Var2) ? 32 : 16);
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i4 = i3 | 384;
            z3 = z;
        } else {
            z3 = z;
            i4 = i3 | (b33Var2.h(z3) ? 256 : 128);
        }
        int i9 = i2 & 8;
        if (i9 != 0) {
            i5 = i4 | 3072;
            z4 = z2;
        } else {
            z4 = z2;
            i5 = i4 | (b33Var2.h(z4) ? 2048 : 1024);
        }
        int i10 = i5 | 24576;
        if ((i & 196608) == 0) {
            f13Var2 = f13Var;
            i10 |= b33Var2.i(f13Var2) ? 131072 : 65536;
        } else {
            f13Var2 = f13Var;
        }
        int i11 = i10;
        if (b33Var2.S(i11 & 1, (i11 & 74899) != 74898)) {
            hl3 hl3Var4 = i7 != 0 ? null : hl3Var2;
            boolean z7 = i8 != 0 ? false : z3;
            boolean z8 = i9 != 0 ? true : z4;
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP;
            zq5 zq5VarO = w22.o(aq5Var, b33Var2, 6);
            vm vmVarA = w58.a(z7 ? -4294967296L : ((Boolean) zq5VarO.getValue()).booleanValue() ? -59619682281324544L : -62446578215944192L, null, "pill", b33Var2, 384, 10);
            long j2 = z7 ? -68948110730067968L : z8 ? -3671307979849728L : -40966145393557504L;
            vm vmVarB = wm.b(((Boolean) zq5VarO.getValue()).booleanValue() ? 0.96f : 1.0f, rw.f0(0.6f, 800.0f, null, 4), "pillScale", b33Var2, 3120, 20);
            b33 b33Var3 = b33Var2;
            boolean zG = b33Var3.g(vmVarB);
            Object objP2 = b33Var3.P();
            if (zG || objP2 == zh0Var) {
                objP2 = new lq(vmVarB, (byte) 17);
                b33Var3.k0(objP2);
            }
            il5 il5Var = il5.b;
            boolean z9 = z8;
            ll5 ll5VarG0 = rr5.g0(eh9.Y(bi1.h(rr5.B(l68.j(yd5.C(il5Var, (h13) objP2), 38.0f, 0.0f, 2), hk7.a(50)), ((p81) vmVarA.getValue()).a, oz.z), aq5Var, null, z8, null, null, f13Var2, 24), 15.0f, 8.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var3, 48);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, ll5VarG0);
            ff1.l.getClass();
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(p74.W0);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, t.O0, el7VarA);
            nl8.B(b33Var3, t.N0, sb6VarM);
            nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var3);
            nl8.B(b33Var3, t.M0, ll5VarB);
            if (hl3Var4 != null) {
                b33Var3.b0(679801953);
                fi3.a(hl3Var4, null, l68.m(il5Var, 18.0f), j2, b33Var3, ((i11 >> 3) & 14) | 432, 0);
                j = j2;
                b33Var3 = b33Var3;
                d6.j(b33Var3, l68.o(il5Var, 7.0f));
                b33Var3.q(false);
            } else {
                j = j2;
                b33Var3.b0(679922078);
                b33Var3.q(false);
            }
            b33 b33Var4 = b33Var3;
            z69.b(str, null, j, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var3.k(i89.b)).k, 0L, hk8.h(15), ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var4, i11 & 14, 24576, 114682);
            b33Var = b33Var4;
            b33Var.q(true);
            ll5Var2 = il5Var;
            hl3Var3 = hl3Var4;
            z5 = z7;
            z6 = z9;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            ll5Var2 = ll5Var;
            hl3Var3 = hl3Var2;
            z5 = z3;
            z6 = z4;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: yr6
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    f72.n(str, hl3Var3, z5, z6, ll5Var2, f13Var, (lf1) obj, o42.t0(i | 1), i2);
                    return dj9.a;
                }
            };
        }
    }

    public static final void o(float f, boolean z, h13 h13Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1912773475);
        if ((i & 6) == 0) {
            i2 = (b33Var.d(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(h13Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.i(f13Var) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            rw.b(v62.A(f, 0.0f, 1.0f), h13Var, l68.h(il5.b, 34.0f), null, 0, z, f13Var, z ? -4294967296L : -32207319802576896L, -60184839847936000L, 0L, b33Var, ((i2 >> 3) & 112) | 100663680 | ((i2 << 12) & 458752) | ((i2 << 9) & 3670016), 3608);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new dv3(f, z, h13Var, f13Var, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(String str, String str2, float f, boolean z, h13 h13Var, f13 f13Var, lf1 lf1Var, int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        zb7 zb7VarU;
        str.getClass();
        str2.getClass();
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-372804369);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.d(f) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= b33Var.h(z2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= b33Var.i(h13Var) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i3 |= b33Var.i(f13Var) ? 131072 : 65536;
            }
            if (b33Var.S(i3 & 1, (74899 & i3) == 74898)) {
                b33Var.V();
                z3 = z2;
            } else {
                if (i4 != 0) {
                    z2 = true;
                }
                il5 il5Var = il5.b;
                ll5 ll5VarJ0 = rr5.j0(rr5.h0(l68.f(il5Var, 1.0f), 16.0f, 0.0f, 2), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
                ff1.l.getClass();
                b33Var.e0();
                boolean z4 = b33Var.T;
                do3 do3Var = p74.W0;
                if (z4) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                ne1 ne1Var = t.O0;
                nl8.B(b33Var, ne1Var, ka1VarA);
                ne1 ne1Var2 = t.N0;
                nl8.B(b33Var, ne1Var2, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var3 = t.P0;
                nl8.B(b33Var, ne1Var3, numValueOf);
                nl8.y(b33Var);
                ne1 ne1Var4 = t.M0;
                nl8.B(b33Var, ne1Var4, ll5VarB);
                int i5 = i3;
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, il5Var);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, el7VarA);
                nl8.B(b33Var, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB2);
                rb2 rb2Var = i89.b;
                z69.b(str, new e84(1.0f, true), z2 ? -3671307979849728L : -40966145393557504L, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var.k(rb2Var)).i, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, i5 & 14, 24960, 110584);
                z69.b(str2, null, z2 ? -3671307979849728L : -40966145393557504L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(rb2Var)).j, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, (i5 >> 3) & 14, 0, 131066);
                b33Var.q(true);
                z3 = z2;
                o(f, z3, h13Var, f13Var, b33Var, (i5 >> 6) & 8190);
                b33Var.q(true);
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new r73(str, str2, f, z3, h13Var, f13Var, i, i2);
                return;
            }
            return;
        }
        i3 |= 3072;
        z2 = z;
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if (b33Var.S(i3 & 1, (74899 & i3) == 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(final wp7 wp7Var, final oc9 oc9Var, final qc7 qc7Var, boolean z, final f13 f13Var, final f13 f13Var2, lf1 lf1Var, final int i) {
        final boolean z2;
        zb7 zb7VarU;
        v13 v13Var;
        int i2;
        boolean z3;
        int i3;
        Object objI;
        final um umVar;
        Object s6Var;
        ek1 ek1Var;
        boolean z4;
        Object objP;
        oc9Var.getClass();
        String str = oc9Var.a;
        qc7Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-75266852);
        int i4 = i | (b33Var.i(wp7Var) ? 4 : 2) | (b33Var.i(oc9Var) ? 32 : 16) | (b33Var.g(qc7Var) ? 256 : 128) | (b33Var.i(f13Var) ? 16384 : 8192);
        if (b33Var.S(i4 & 1, (73875 & i4) != 73874)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                i2 = i4 & (-7169);
                z3 = ((ez4) b33Var.k(i89.c)).a;
            } else {
                b33Var.V();
                i2 = i4 & (-7169);
                z3 = z;
            }
            b33Var.r();
            final bq bqVar = wp7Var.a;
            final Context context = (Context) b33Var.k(ch.b);
            z83 z83Var = (z83) b33Var.k(jg1.m);
            final r02 r02Var = (r02) b33Var.k(jg1.i);
            Object objP2 = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP2 == zh0Var) {
                objP2 = rr5.a(0.0f);
                b33Var.k0(objP2);
            }
            um umVar2 = (um) objP2;
            boolean z5 = ((ez4) b33Var.k(i89.c)).b;
            final boolean z6 = ((k76) b33Var.k(i89.a)).n;
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                i3 = 0;
                objI = fo0.i(0, b33Var);
            } else {
                i3 = 0;
                objI = objP3;
            }
            final b86 b86Var = (b86) objI;
            int i5 = i2;
            Object objP4 = b33Var.P();
            if (objP4 == zh0Var) {
                objP4 = fo0.i(i3, b33Var);
            }
            final b86 b86Var2 = (b86) objP4;
            Object objP5 = b33Var.P();
            if (objP5 == zh0Var) {
                objP5 = n62.N(null);
                b33Var.k0(objP5);
            }
            final zq5 zq5Var = (zq5) objP5;
            boolean zG = b33Var.g(str);
            Object objP6 = b33Var.P();
            if (zG || objP6 == zh0Var) {
                objP6 = bqVar.a().A().g(str);
                b33Var.k0(objP6);
            }
            final zq5 zq5VarM = m52.m((js2) objP6, null, b33Var, 48, 6);
            boolean zI = b33Var.i(z83Var) | b33Var.i(umVar2) | b33Var.h(z5);
            Object objP7 = b33Var.P();
            if (zI || objP7 == zh0Var) {
                umVar = umVar2;
                ek1Var = null;
                s6Var = new s6((Object) z83Var, (Object) umVar, z5, ek1Var, (byte) 12);
                b33Var.k0(s6Var);
            } else {
                s6Var = objP7;
                umVar = umVar2;
                ek1Var = null;
            }
            mj7.W(b33Var, (v13) s6Var, dj9.a);
            sd0.a(false, f13Var2, b33Var, 48, 1);
            jh5 jh5Var = (jh5) zq5Var.getValue();
            if (jh5Var != null) {
                b33Var.b0(-300912120);
                Object objP8 = b33Var.P();
                byte b2 = 8;
                if (objP8 == zh0Var) {
                    objP8 = new w40(f13Var2, zq5Var, b2);
                    b33Var.k0(objP8);
                }
                kz7.l(wp7Var, jh5Var, (f13) objP8, b33Var, (i5 & 14) | 8);
                b33Var.q(false);
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b3 = 0;
                    final boolean z7 = z3;
                    v13Var = new v13(wp7Var, oc9Var, qc7Var, z7, f13Var, f13Var2, i, b3) { // from class: pa6
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ wp7 Y;
                        public final /* synthetic */ oc9 Z;
                        public final /* synthetic */ qc7 h0;
                        public final /* synthetic */ boolean i0;
                        public final /* synthetic */ f13 j0;
                        public final /* synthetic */ f13 k0;

                        {
                            this.X = b3;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b4 = this.X;
                            dj9 dj9Var = dj9.a;
                            switch (b4) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT0 = o42.t0(196617);
                                    f72.q(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj, iT0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT02 = o42.t0(196617);
                                    f72.q(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj, iT02);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            b33Var.b0(-300912121);
            b33Var.q(false);
            final xo6 xo6VarJ = cw3.j(b33Var);
            final boolean z8 = str != null && zp8.N(str, "local:", false);
            xb8 xb8Var = (xb8) zq5VarM.getValue();
            if (xb8Var != null) {
                z4 = true;
                final boolean z9 = xb8Var.s;
                xb8 xb8Var2 = (xb8) zq5VarM.getValue();
                final boolean z10 = (xb8Var2 == null ? xb8Var2.k : ek1Var) == null ? z4 : false;
                List list = oc9Var.c;
                list.getClass();
                final ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    String str2 = ((fv) obj).b;
                    if (str2 != null && !rp8.e0(str2)) {
                        arrayList.add(obj);
                    }
                }
                objP = b33Var.P();
                if (objP == zh0Var) {
                    objP = new float[2];
                    b33Var.k0(objP);
                }
                final float[] fArr = (float[]) objP;
                b33Var = b33Var;
                st3.d(cw3.a.a(xo6VarJ), rw.Y(414480796, new v13() { // from class: qa6
                    @Override // defpackage.v13
                    public final Object l(Object obj2, Object obj3) {
                        b86 b86Var3;
                        float f;
                        float f2;
                        boolean z11;
                        lf1 lf1Var2 = (lf1) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        b33 b33Var2 = (b33) lf1Var2;
                        if (b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                            mp2 mp2Var = l68.c;
                            Object objP9 = b33Var2.P();
                            b86 b86Var4 = b86Var;
                            b86 b86Var5 = b86Var2;
                            Object obj4 = kf1.a;
                            if (objP9 == obj4) {
                                objP9 = new z66(b86Var4, b86Var5, (byte) 1);
                                b33Var2.k0(objP9);
                            }
                            ll5 ll5VarF0 = tt3.F0(mp2Var, (h13) objP9);
                            float[] fArr2 = fArr;
                            boolean zI2 = b33Var2.i(fArr2);
                            Object objP10 = b33Var2.P();
                            if (zI2 || objP10 == obj4) {
                                objP10 = new sv3(fArr2, (byte) 3);
                                b33Var2.k0(objP10);
                            }
                            ll5 ll5VarF02 = dt1.f0(ll5VarF0, (h13) objP10);
                            nb0 nb0Var = t.j0;
                            b85 b85VarC = de0.c(nb0Var, false);
                            int iHashCode = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM = b33Var2.m();
                            ll5 ll5VarB = bi1.B(b33Var2, ll5VarF02);
                            ff1.l.getClass();
                            b33Var2.e0();
                            boolean z12 = b33Var2.T;
                            f13 f13Var3 = p74.W0;
                            if (z12) {
                                b33Var2.l(f13Var3);
                            } else {
                                b33Var2.n0();
                            }
                            ne1 ne1Var = t.O0;
                            nl8.B(b33Var2, ne1Var, b85VarC);
                            ne1 ne1Var2 = t.N0;
                            nl8.B(b33Var2, ne1Var2, sb6VarM);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            ne1 ne1Var3 = t.P0;
                            nl8.B(b33Var2, ne1Var3, numValueOf);
                            nl8.y(b33Var2);
                            ne1 ne1Var4 = t.M0;
                            nl8.B(b33Var2, ne1Var4, ll5VarB);
                            Object obj5 = xo6VarJ;
                            boolean z13 = z6;
                            if (obj5 != null) {
                                b86Var3 = b86Var4;
                                f = z13 ? 0.38f : 0.16f;
                            } else {
                                b86Var3 = b86Var4;
                                f = 0.45f;
                            }
                            Object objP11 = b33Var2.P();
                            if (objP11 == obj4) {
                                objP11 = fo0.h(b33Var2);
                            }
                            final f13 f13Var4 = f13Var2;
                            ll5 ll5VarY = eh9.Y(mp2Var, (aq5) objP11, null, false, null, null, f13Var4, 28);
                            qc7 qc7Var2 = qc7Var;
                            boolean zG2 = b33Var2.g(qc7Var2);
                            um umVar3 = umVar;
                            boolean zI3 = zG2 | b33Var2.i(umVar3) | b33Var2.g(obj5) | b33Var2.i(fArr2) | b33Var2.d(f);
                            Object objP12 = b33Var2.P();
                            if (zI3 || objP12 == obj4) {
                                objP12 = new xb3((Object) qc7Var2, (Object) umVar3, obj5, fArr2, f, (byte) 2);
                                b33Var2.k0(objP12);
                            }
                            d6.j(b33Var2, y06.L(ll5VarY, (h13) objP12));
                            boolean zG3 = b33Var2.g(qc7Var2);
                            Object objP13 = b33Var2.P();
                            if (zG3 || objP13 == obj4) {
                                objP13 = new g94(qc7Var2, (byte) 24);
                                b33Var2.k0(objP13);
                            }
                            il5 il5Var = il5.b;
                            ll5 ll5VarA0 = sg0.a0(il5Var, (h13) objP13);
                            float f3 = qc7Var2.c;
                            float f4 = qc7Var2.a;
                            float f5 = qc7Var2.b;
                            float f6 = qc7Var2.d;
                            r02 r02Var2 = r02Var;
                            ll5 ll5VarN = l68.n(ll5VarA0, r02Var2.n0(f3 - f4), r02Var2.n0(f6 - f5));
                            Object objP14 = b33Var2.P();
                            if (objP14 == obj4) {
                                objP14 = fo0.h(b33Var2);
                            }
                            aq5 aq5Var = (aq5) objP14;
                            boolean zG4 = b33Var2.g(f13Var4);
                            f13 f13Var5 = f13Var;
                            boolean zG5 = zG4 | b33Var2.g(f13Var5);
                            Object objP15 = b33Var2.P();
                            if (zG5 || objP15 == obj4) {
                                objP15 = new az3(f13Var4, f13Var5, (byte) 5);
                                b33Var2.k0(objP15);
                            }
                            de0.a(eh9.Y(ll5VarN, aq5Var, null, false, null, null, (f13) objP15, 28), b33Var2, 0);
                            float fD0 = r02Var2.D0(250.0f);
                            float fD02 = r02Var2.D0(330.0f);
                            float fD03 = r02Var2.D0(10.0f);
                            float fD04 = r02Var2.D0(16.0f);
                            final float f7 = f6 + fD03;
                            if (f7 + fD02 < b86Var3.h() || (f5 - fD03) - fD02 < 0.0f) {
                                f2 = fD02;
                                z11 = true;
                            } else {
                                f2 = fD02;
                                z11 = false;
                            }
                            float fH = (b86Var5.h() - fD0) - fD04;
                            if (fH < fD04) {
                                fH = fD04;
                            }
                            final float fA = v62.A(f4, fD04, fH);
                            if (!z11) {
                                f7 = (f5 - fD03) - f2;
                            }
                            fk7 fk7VarB = hk7.b(13.0f);
                            Object objP16 = b33Var2.P();
                            if (objP16 == obj4) {
                                objP16 = new float[2];
                                b33Var2.k0(objP16);
                            }
                            float[] fArr3 = (float[]) objP16;
                            boolean zD = b33Var2.d(fA) | b33Var2.d(f7);
                            Object objP17 = b33Var2.P();
                            if (zD || objP17 == obj4) {
                                objP17 = new h13() { // from class: ra6
                                    @Override // defpackage.h13
                                    public final Object b(Object obj6) {
                                        ((r02) obj6).getClass();
                                        int iM0 = k75.m0(fA);
                                        int iM02 = k75.m0(f7);
                                        if (iM02 < 0) {
                                            iM02 = 0;
                                        }
                                        return new ms3((iM02 & 4294967295L) | (iM0 << 32));
                                    }
                                };
                                b33Var2.k0(objP17);
                            }
                            ll5 ll5VarI = cw3.i(l68.o(sg0.a0(il5Var, (h13) objP17), 250.0f), fArr3);
                            boolean zI4 = b33Var2.i(umVar3) | b33Var2.g(qc7Var2) | b33Var2.d(fA) | b33Var2.d(fD0) | b33Var2.h(z11);
                            Object objP18 = b33Var2.P();
                            if (zI4 || objP18 == obj4) {
                                objP18 = new vs5(umVar3, qc7Var2, fA, fD0, z11);
                                b33Var2.k0(objP18);
                            }
                            ll5 ll5VarH = cw3.h(cw3.f(rr5.B(t32.N(yd5.C(ll5VarI, (h13) objP18), 24.0f, fk7VarB, p81.c(-72057594037927936L, z13 ? 0.45f : 0.18f), p81.c(-72057594037927936L, z13 ? 0.55f : 0.22f), 4), fk7VarB), fk7VarB, 0L, 0L, null, fArr3, b33Var2, 14), fk7VarB, b33Var2, 0);
                            b85 b85VarC2 = de0.c(nb0Var, false);
                            int iHashCode2 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM2 = b33Var2.m();
                            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(f13Var3);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var, b85VarC2);
                            nl8.B(b33Var2, ne1Var2, sb6VarM2);
                            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                            nl8.B(b33Var2, ne1Var4, ll5VarB2);
                            final Context context2 = context;
                            final wp7 wp7Var2 = wp7Var;
                            final oc9 oc9Var2 = oc9Var;
                            final bq bqVar2 = bqVar;
                            final zq5 zq5Var2 = zq5VarM;
                            final boolean z14 = z9;
                            final boolean z15 = z10;
                            final boolean z16 = z8;
                            final ArrayList arrayList2 = arrayList;
                            final zq5 zq5Var3 = zq5Var;
                            qv3.h(null, rw.Y(1403893564, new v13() { // from class: oa6
                                @Override // defpackage.v13
                                public final Object l(Object obj6, Object obj7) {
                                    Context context3;
                                    wp7 wp7Var3;
                                    hl3 hl3Var;
                                    Object mz3Var;
                                    String str3;
                                    lf1 lf1Var3 = (lf1) obj6;
                                    int iIntValue2 = ((Integer) obj7).intValue();
                                    byte b4 = 1;
                                    b33 b33Var3 = (b33) lf1Var3;
                                    if (b33Var3.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        hl3 hl3VarD = n72.D();
                                        e86 e86Var = di3.a;
                                        hl3 hl3VarD2 = um2.d(hl3VarD, "playlist_play");
                                        String strI = un9.i(R.string.menus_play_next, b33Var3);
                                        f13 f13Var6 = f13Var4;
                                        boolean zG6 = b33Var3.g(f13Var6);
                                        Context context4 = context2;
                                        boolean zI5 = zG6 | b33Var3.i(context4);
                                        wp7 wp7Var4 = wp7Var2;
                                        boolean zI6 = zI5 | b33Var3.i(wp7Var4);
                                        oc9 oc9Var3 = oc9Var2;
                                        boolean zI7 = zI6 | b33Var3.i(oc9Var3);
                                        Object objP19 = b33Var3.P();
                                        zh0 zh0Var2 = kf1.a;
                                        if (zI7 || objP19 == zh0Var2) {
                                            nz3 nz3Var = new nz3(f13Var6, context4, wp7Var4, oc9Var3, (byte) 1);
                                            b33Var3.k0(nz3Var);
                                            objP19 = nz3Var;
                                        }
                                        f72.r(hl3VarD2, strI, (f13) objP19, b33Var3, 0);
                                        hl3 hl3VarD3 = um2.d(y32.J(), "queue_music");
                                        String strI2 = un9.i(R.string.menus_add_to_queue, b33Var3);
                                        boolean zG7 = b33Var3.g(f13Var6) | b33Var3.i(context4) | b33Var3.i(wp7Var4) | b33Var3.i(oc9Var3);
                                        Object objP20 = b33Var3.P();
                                        if (zG7 || objP20 == zh0Var2) {
                                            nz3 nz3Var2 = new nz3(f13Var6, context4, wp7Var4, oc9Var3, (byte) 2);
                                            context3 = context4;
                                            wp7Var3 = wp7Var4;
                                            b33Var3.k0(nz3Var2);
                                            objP20 = nz3Var2;
                                        } else {
                                            context3 = context4;
                                            wp7Var3 = wp7Var4;
                                        }
                                        f72.r(hl3VarD3, strI2, (f13) objP20, b33Var3, 0);
                                        hl3 hl3Var2 = cd4.a;
                                        hl3 hl3VarI = cd4.i();
                                        String strI3 = un9.i(R.string.menus_add_to_playlist, b33Var3);
                                        bq bqVar3 = bqVar2;
                                        boolean zI8 = b33Var3.i(bqVar3) | b33Var3.i(oc9Var3);
                                        zq5 zq5Var4 = zq5Var2;
                                        boolean zG8 = zI8 | b33Var3.g(zq5Var4);
                                        Object objP21 = b33Var3.P();
                                        if (zG8 || objP21 == zh0Var2) {
                                            objP21 = new y40(bqVar3, oc9Var3, zq5Var4, zq5Var3);
                                            b33Var3.k0(objP21);
                                        }
                                        f72.r(hl3VarI, strI3, (f13) objP21, b33Var3, 0);
                                        boolean z17 = z14;
                                        if (z17) {
                                            b33Var3.b0(-997219546);
                                            b33Var3.q(false);
                                        } else {
                                            b33Var3.b0(-997590492);
                                            boolean z18 = z15;
                                            hl3 hl3VarG = z18 ? cd4.g() : cd4.f();
                                            String strI4 = un9.i(z18 ? R.string.menus_unlike : R.string.menus_like, b33Var3);
                                            boolean zI9 = b33Var3.i(bqVar3) | b33Var3.g(zq5Var4) | b33Var3.i(oc9Var3) | b33Var3.h(z18) | b33Var3.g(f13Var6);
                                            Object objP22 = b33Var3.P();
                                            if (zI9 || objP22 == zh0Var2) {
                                                hl3Var = hl3VarG;
                                                str3 = strI4;
                                                mz3Var = new mz3(bqVar3, f13Var6, oc9Var3, z18, zq5Var4);
                                                f13Var6 = f13Var6;
                                                oc9Var3 = oc9Var3;
                                                b33Var3.k0(mz3Var);
                                            } else {
                                                mz3Var = objP22;
                                                hl3Var = hl3VarG;
                                                str3 = strI4;
                                            }
                                            f72.r(hl3Var, str3, (f13) mz3Var, b33Var3, 0);
                                            b33Var3.q(false);
                                        }
                                        if (z16) {
                                            b33Var3.b0(-996912026);
                                            b33Var3.q(false);
                                        } else {
                                            b33Var3.b0(-997176301);
                                            hl3 hl3VarK = cd4.k();
                                            String strI5 = un9.i(R.string.menus_share, b33Var3);
                                            boolean zG9 = b33Var3.g(f13Var6) | b33Var3.i(context3) | b33Var3.i(oc9Var3);
                                            Object objP23 = b33Var3.P();
                                            if (zG9 || objP23 == zh0Var2) {
                                                objP23 = new i56(f13Var6, context3, oc9Var3, b4);
                                                b33Var3.k0(objP23);
                                            }
                                            f72.r(hl3VarK, strI5, (f13) objP23, b33Var3, 0);
                                            b33Var3.q(false);
                                        }
                                        ArrayList arrayList3 = arrayList2;
                                        if (arrayList3.size() != 1 || z17) {
                                            b33Var3.b0(-996593594);
                                            b33Var3.q(false);
                                        } else {
                                            b33Var3.b0(-996848259);
                                            hl3 hl3VarA = di3.a("user", new do3((byte) 23));
                                            String strI6 = un9.i(R.string.menus_view_artist, b33Var3);
                                            boolean zG10 = b33Var3.g(f13Var6) | b33Var3.i(wp7Var3) | b33Var3.i(arrayList3);
                                            Object objP24 = b33Var3.P();
                                            if (zG10 || objP24 == zh0Var2) {
                                                objP24 = new i56((Object) f13Var6, (Object) wp7Var3, (Object) arrayList3, (byte) 2);
                                                b33Var3.k0(objP24);
                                            }
                                            f72.r(hl3VarA, strI6, (f13) objP24, b33Var3, 0);
                                            b33Var3.q(false);
                                        }
                                        qv3.g(0, b33Var3);
                                        hl3 hl3VarA2 = di3.a("more_horiz", new qy(null, (byte) 0));
                                        String strI7 = un9.i(R.string.menus_more, b33Var3);
                                        boolean zG11 = b33Var3.g(f13Var6) | b33Var3.i(oc9Var3);
                                        Object objP25 = b33Var3.P();
                                        if (zG11 || objP25 == zh0Var2) {
                                            objP25 = new ra4(f13Var6, oc9Var3, (byte) 28);
                                            b33Var3.k0(objP25);
                                        }
                                        f72.r(hl3VarA2, strI7, (f13) objP25, b33Var3, 0);
                                    } else {
                                        b33Var3.V();
                                    }
                                    return dj9.a;
                                }
                            }, b33Var2), b33Var2, 48, 1);
                            b33Var2.q(true);
                            b33Var2.q(true);
                        } else {
                            b33Var2.V();
                        }
                        return dj9.a;
                    }
                }, b33Var), b33Var, 56);
                z2 = z3;
            } else {
                z4 = true;
            }
            xb8 xb8Var22 = (xb8) zq5VarM.getValue();
            if ((xb8Var22 == null ? xb8Var22.k : ek1Var) == null) {
            }
            List list2 = oc9Var.c;
            list2.getClass();
            final ArrayList arrayList2 = new ArrayList();
            while (r0.hasNext()) {
            }
            objP = b33Var.P();
            if (objP == zh0Var) {
            }
            final float[] fArr2 = (float[]) objP;
            b33Var = b33Var;
            st3.d(cw3.a.a(xo6VarJ), rw.Y(414480796, new v13() { // from class: qa6
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    b86 b86Var3;
                    float f;
                    float f2;
                    boolean z11;
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        mp2 mp2Var = l68.c;
                        Object objP9 = b33Var2.P();
                        b86 b86Var4 = b86Var;
                        b86 b86Var5 = b86Var2;
                        Object obj4 = kf1.a;
                        if (objP9 == obj4) {
                            objP9 = new z66(b86Var4, b86Var5, (byte) 1);
                            b33Var2.k0(objP9);
                        }
                        ll5 ll5VarF0 = tt3.F0(mp2Var, (h13) objP9);
                        float[] fArr22 = fArr2;
                        boolean zI2 = b33Var2.i(fArr22);
                        Object objP10 = b33Var2.P();
                        if (zI2 || objP10 == obj4) {
                            objP10 = new sv3(fArr22, (byte) 3);
                            b33Var2.k0(objP10);
                        }
                        ll5 ll5VarF02 = dt1.f0(ll5VarF0, (h13) objP10);
                        nb0 nb0Var = t.j0;
                        b85 b85VarC = de0.c(nb0Var, false);
                        int iHashCode = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM = b33Var2.m();
                        ll5 ll5VarB = bi1.B(b33Var2, ll5VarF02);
                        ff1.l.getClass();
                        b33Var2.e0();
                        boolean z12 = b33Var2.T;
                        f13 f13Var3 = p74.W0;
                        if (z12) {
                            b33Var2.l(f13Var3);
                        } else {
                            b33Var2.n0();
                        }
                        ne1 ne1Var = t.O0;
                        nl8.B(b33Var2, ne1Var, b85VarC);
                        ne1 ne1Var2 = t.N0;
                        nl8.B(b33Var2, ne1Var2, sb6VarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        ne1 ne1Var3 = t.P0;
                        nl8.B(b33Var2, ne1Var3, numValueOf);
                        nl8.y(b33Var2);
                        ne1 ne1Var4 = t.M0;
                        nl8.B(b33Var2, ne1Var4, ll5VarB);
                        Object obj5 = xo6VarJ;
                        boolean z13 = z6;
                        if (obj5 != null) {
                            b86Var3 = b86Var4;
                            f = z13 ? 0.38f : 0.16f;
                        } else {
                            b86Var3 = b86Var4;
                            f = 0.45f;
                        }
                        Object objP11 = b33Var2.P();
                        if (objP11 == obj4) {
                            objP11 = fo0.h(b33Var2);
                        }
                        final f13 f13Var4 = f13Var2;
                        ll5 ll5VarY = eh9.Y(mp2Var, (aq5) objP11, null, false, null, null, f13Var4, 28);
                        qc7 qc7Var2 = qc7Var;
                        boolean zG2 = b33Var2.g(qc7Var2);
                        um umVar3 = umVar;
                        boolean zI3 = zG2 | b33Var2.i(umVar3) | b33Var2.g(obj5) | b33Var2.i(fArr22) | b33Var2.d(f);
                        Object objP12 = b33Var2.P();
                        if (zI3 || objP12 == obj4) {
                            objP12 = new xb3((Object) qc7Var2, (Object) umVar3, obj5, fArr22, f, (byte) 2);
                            b33Var2.k0(objP12);
                        }
                        d6.j(b33Var2, y06.L(ll5VarY, (h13) objP12));
                        boolean zG3 = b33Var2.g(qc7Var2);
                        Object objP13 = b33Var2.P();
                        if (zG3 || objP13 == obj4) {
                            objP13 = new g94(qc7Var2, (byte) 24);
                            b33Var2.k0(objP13);
                        }
                        il5 il5Var = il5.b;
                        ll5 ll5VarA0 = sg0.a0(il5Var, (h13) objP13);
                        float f3 = qc7Var2.c;
                        float f4 = qc7Var2.a;
                        float f5 = qc7Var2.b;
                        float f6 = qc7Var2.d;
                        r02 r02Var2 = r02Var;
                        ll5 ll5VarN = l68.n(ll5VarA0, r02Var2.n0(f3 - f4), r02Var2.n0(f6 - f5));
                        Object objP14 = b33Var2.P();
                        if (objP14 == obj4) {
                            objP14 = fo0.h(b33Var2);
                        }
                        aq5 aq5Var = (aq5) objP14;
                        boolean zG4 = b33Var2.g(f13Var4);
                        f13 f13Var5 = f13Var;
                        boolean zG5 = zG4 | b33Var2.g(f13Var5);
                        Object objP15 = b33Var2.P();
                        if (zG5 || objP15 == obj4) {
                            objP15 = new az3(f13Var4, f13Var5, (byte) 5);
                            b33Var2.k0(objP15);
                        }
                        de0.a(eh9.Y(ll5VarN, aq5Var, null, false, null, null, (f13) objP15, 28), b33Var2, 0);
                        float fD0 = r02Var2.D0(250.0f);
                        float fD02 = r02Var2.D0(330.0f);
                        float fD03 = r02Var2.D0(10.0f);
                        float fD04 = r02Var2.D0(16.0f);
                        final float f7 = f6 + fD03;
                        if (f7 + fD02 < b86Var3.h() || (f5 - fD03) - fD02 < 0.0f) {
                            f2 = fD02;
                            z11 = true;
                        } else {
                            f2 = fD02;
                            z11 = false;
                        }
                        float fH = (b86Var5.h() - fD0) - fD04;
                        if (fH < fD04) {
                            fH = fD04;
                        }
                        final float fA = v62.A(f4, fD04, fH);
                        if (!z11) {
                            f7 = (f5 - fD03) - f2;
                        }
                        fk7 fk7VarB = hk7.b(13.0f);
                        Object objP16 = b33Var2.P();
                        if (objP16 == obj4) {
                            objP16 = new float[2];
                            b33Var2.k0(objP16);
                        }
                        float[] fArr3 = (float[]) objP16;
                        boolean zD = b33Var2.d(fA) | b33Var2.d(f7);
                        Object objP17 = b33Var2.P();
                        if (zD || objP17 == obj4) {
                            objP17 = new h13() { // from class: ra6
                                @Override // defpackage.h13
                                public final Object b(Object obj6) {
                                    ((r02) obj6).getClass();
                                    int iM0 = k75.m0(fA);
                                    int iM02 = k75.m0(f7);
                                    if (iM02 < 0) {
                                        iM02 = 0;
                                    }
                                    return new ms3((iM02 & 4294967295L) | (iM0 << 32));
                                }
                            };
                            b33Var2.k0(objP17);
                        }
                        ll5 ll5VarI = cw3.i(l68.o(sg0.a0(il5Var, (h13) objP17), 250.0f), fArr3);
                        boolean zI4 = b33Var2.i(umVar3) | b33Var2.g(qc7Var2) | b33Var2.d(fA) | b33Var2.d(fD0) | b33Var2.h(z11);
                        Object objP18 = b33Var2.P();
                        if (zI4 || objP18 == obj4) {
                            objP18 = new vs5(umVar3, qc7Var2, fA, fD0, z11);
                            b33Var2.k0(objP18);
                        }
                        ll5 ll5VarH = cw3.h(cw3.f(rr5.B(t32.N(yd5.C(ll5VarI, (h13) objP18), 24.0f, fk7VarB, p81.c(-72057594037927936L, z13 ? 0.45f : 0.18f), p81.c(-72057594037927936L, z13 ? 0.55f : 0.22f), 4), fk7VarB), fk7VarB, 0L, 0L, null, fArr3, b33Var2, 14), fk7VarB, b33Var2, 0);
                        b85 b85VarC2 = de0.c(nb0Var, false);
                        int iHashCode2 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM2 = b33Var2.m();
                        ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH);
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(f13Var3);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, ne1Var, b85VarC2);
                        nl8.B(b33Var2, ne1Var2, sb6VarM2);
                        fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                        nl8.B(b33Var2, ne1Var4, ll5VarB2);
                        final Context context2 = context;
                        final wp7 wp7Var2 = wp7Var;
                        final oc9 oc9Var2 = oc9Var;
                        final bq bqVar2 = bqVar;
                        final zq5 zq5Var2 = zq5VarM;
                        final boolean z14 = z9;
                        final boolean z15 = z10;
                        final boolean z16 = z8;
                        final ArrayList arrayList22 = arrayList2;
                        final zq5 zq5Var3 = zq5Var;
                        qv3.h(null, rw.Y(1403893564, new v13() { // from class: oa6
                            @Override // defpackage.v13
                            public final Object l(Object obj6, Object obj7) {
                                Context context3;
                                wp7 wp7Var3;
                                hl3 hl3Var;
                                Object mz3Var;
                                String str3;
                                lf1 lf1Var3 = (lf1) obj6;
                                int iIntValue2 = ((Integer) obj7).intValue();
                                byte b4 = 1;
                                b33 b33Var3 = (b33) lf1Var3;
                                if (b33Var3.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    hl3 hl3VarD = n72.D();
                                    e86 e86Var = di3.a;
                                    hl3 hl3VarD2 = um2.d(hl3VarD, "playlist_play");
                                    String strI = un9.i(R.string.menus_play_next, b33Var3);
                                    f13 f13Var6 = f13Var4;
                                    boolean zG6 = b33Var3.g(f13Var6);
                                    Context context4 = context2;
                                    boolean zI5 = zG6 | b33Var3.i(context4);
                                    wp7 wp7Var4 = wp7Var2;
                                    boolean zI6 = zI5 | b33Var3.i(wp7Var4);
                                    oc9 oc9Var3 = oc9Var2;
                                    boolean zI7 = zI6 | b33Var3.i(oc9Var3);
                                    Object objP19 = b33Var3.P();
                                    zh0 zh0Var2 = kf1.a;
                                    if (zI7 || objP19 == zh0Var2) {
                                        nz3 nz3Var = new nz3(f13Var6, context4, wp7Var4, oc9Var3, (byte) 1);
                                        b33Var3.k0(nz3Var);
                                        objP19 = nz3Var;
                                    }
                                    f72.r(hl3VarD2, strI, (f13) objP19, b33Var3, 0);
                                    hl3 hl3VarD3 = um2.d(y32.J(), "queue_music");
                                    String strI2 = un9.i(R.string.menus_add_to_queue, b33Var3);
                                    boolean zG7 = b33Var3.g(f13Var6) | b33Var3.i(context4) | b33Var3.i(wp7Var4) | b33Var3.i(oc9Var3);
                                    Object objP20 = b33Var3.P();
                                    if (zG7 || objP20 == zh0Var2) {
                                        nz3 nz3Var2 = new nz3(f13Var6, context4, wp7Var4, oc9Var3, (byte) 2);
                                        context3 = context4;
                                        wp7Var3 = wp7Var4;
                                        b33Var3.k0(nz3Var2);
                                        objP20 = nz3Var2;
                                    } else {
                                        context3 = context4;
                                        wp7Var3 = wp7Var4;
                                    }
                                    f72.r(hl3VarD3, strI2, (f13) objP20, b33Var3, 0);
                                    hl3 hl3Var2 = cd4.a;
                                    hl3 hl3VarI = cd4.i();
                                    String strI3 = un9.i(R.string.menus_add_to_playlist, b33Var3);
                                    bq bqVar3 = bqVar2;
                                    boolean zI8 = b33Var3.i(bqVar3) | b33Var3.i(oc9Var3);
                                    zq5 zq5Var4 = zq5Var2;
                                    boolean zG8 = zI8 | b33Var3.g(zq5Var4);
                                    Object objP21 = b33Var3.P();
                                    if (zG8 || objP21 == zh0Var2) {
                                        objP21 = new y40(bqVar3, oc9Var3, zq5Var4, zq5Var3);
                                        b33Var3.k0(objP21);
                                    }
                                    f72.r(hl3VarI, strI3, (f13) objP21, b33Var3, 0);
                                    boolean z17 = z14;
                                    if (z17) {
                                        b33Var3.b0(-997219546);
                                        b33Var3.q(false);
                                    } else {
                                        b33Var3.b0(-997590492);
                                        boolean z18 = z15;
                                        hl3 hl3VarG = z18 ? cd4.g() : cd4.f();
                                        String strI4 = un9.i(z18 ? R.string.menus_unlike : R.string.menus_like, b33Var3);
                                        boolean zI9 = b33Var3.i(bqVar3) | b33Var3.g(zq5Var4) | b33Var3.i(oc9Var3) | b33Var3.h(z18) | b33Var3.g(f13Var6);
                                        Object objP22 = b33Var3.P();
                                        if (zI9 || objP22 == zh0Var2) {
                                            hl3Var = hl3VarG;
                                            str3 = strI4;
                                            mz3Var = new mz3(bqVar3, f13Var6, oc9Var3, z18, zq5Var4);
                                            f13Var6 = f13Var6;
                                            oc9Var3 = oc9Var3;
                                            b33Var3.k0(mz3Var);
                                        } else {
                                            mz3Var = objP22;
                                            hl3Var = hl3VarG;
                                            str3 = strI4;
                                        }
                                        f72.r(hl3Var, str3, (f13) mz3Var, b33Var3, 0);
                                        b33Var3.q(false);
                                    }
                                    if (z16) {
                                        b33Var3.b0(-996912026);
                                        b33Var3.q(false);
                                    } else {
                                        b33Var3.b0(-997176301);
                                        hl3 hl3VarK = cd4.k();
                                        String strI5 = un9.i(R.string.menus_share, b33Var3);
                                        boolean zG9 = b33Var3.g(f13Var6) | b33Var3.i(context3) | b33Var3.i(oc9Var3);
                                        Object objP23 = b33Var3.P();
                                        if (zG9 || objP23 == zh0Var2) {
                                            objP23 = new i56(f13Var6, context3, oc9Var3, b4);
                                            b33Var3.k0(objP23);
                                        }
                                        f72.r(hl3VarK, strI5, (f13) objP23, b33Var3, 0);
                                        b33Var3.q(false);
                                    }
                                    ArrayList arrayList3 = arrayList22;
                                    if (arrayList3.size() != 1 || z17) {
                                        b33Var3.b0(-996593594);
                                        b33Var3.q(false);
                                    } else {
                                        b33Var3.b0(-996848259);
                                        hl3 hl3VarA = di3.a("user", new do3((byte) 23));
                                        String strI6 = un9.i(R.string.menus_view_artist, b33Var3);
                                        boolean zG10 = b33Var3.g(f13Var6) | b33Var3.i(wp7Var3) | b33Var3.i(arrayList3);
                                        Object objP24 = b33Var3.P();
                                        if (zG10 || objP24 == zh0Var2) {
                                            objP24 = new i56((Object) f13Var6, (Object) wp7Var3, (Object) arrayList3, (byte) 2);
                                            b33Var3.k0(objP24);
                                        }
                                        f72.r(hl3VarA, strI6, (f13) objP24, b33Var3, 0);
                                        b33Var3.q(false);
                                    }
                                    qv3.g(0, b33Var3);
                                    hl3 hl3VarA2 = di3.a("more_horiz", new qy(null, (byte) 0));
                                    String strI7 = un9.i(R.string.menus_more, b33Var3);
                                    boolean zG11 = b33Var3.g(f13Var6) | b33Var3.i(oc9Var3);
                                    Object objP25 = b33Var3.P();
                                    if (zG11 || objP25 == zh0Var2) {
                                        objP25 = new ra4(f13Var6, oc9Var3, (byte) 28);
                                        b33Var3.k0(objP25);
                                    }
                                    f72.r(hl3VarA2, strI7, (f13) objP25, b33Var3, 0);
                                } else {
                                    b33Var3.V();
                                }
                                return dj9.a;
                            }
                        }, b33Var2), b33Var2, 48, 1);
                        b33Var2.q(true);
                        b33Var2.q(true);
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, 56);
            z2 = z3;
        } else {
            b33Var.V();
            z2 = z;
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b4 = 1;
            v13Var = new v13(wp7Var, oc9Var, qc7Var, z2, f13Var, f13Var2, i, b4) { // from class: pa6
                public final /* synthetic */ byte X;
                public final /* synthetic */ wp7 Y;
                public final /* synthetic */ oc9 Z;
                public final /* synthetic */ qc7 h0;
                public final /* synthetic */ boolean i0;
                public final /* synthetic */ f13 j0;
                public final /* synthetic */ f13 k0;

                {
                    this.X = b4;
                }

                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj22) {
                    byte b42 = this.X;
                    dj9 dj9Var = dj9.a;
                    switch (b42) {
                        case 0:
                            ((Integer) obj22).getClass();
                            int iT0 = o42.t0(196617);
                            f72.q(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj2, iT0);
                            break;
                        default:
                            ((Integer) obj22).getClass();
                            int iT02 = o42.t0(196617);
                            f72.q(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj2, iT02);
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    public static final void r(hl3 hl3Var, String str, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-740325279);
        int i2 = i | (b33Var.g(hl3Var) ? 4 : 2) | (b33Var.g(str) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            qv3.a(str, f13Var, hl3Var, null, null, false, false, false, 0L, null, null, null, b33Var, ((i2 >> 3) & 126) | ((i2 << 6) & 896), 0, 4088);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((Object) hl3Var, (Object) str, f13Var, i, (byte) 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s(String str, String str2, String str3, String str4, f13 f13Var, f13 f13Var2, boolean z, v13 v13Var, lf1 lf1Var, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        v13 v13Var2;
        int i5;
        b33 b33Var;
        v13 v13Var3;
        zb7 zb7VarU;
        str.getClass();
        str3.getClass();
        str4.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-6059);
        if ((i & 6) == 0) {
            i3 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var2.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var2.g(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var2.g(str4) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= b33Var2.i(f13Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= b33Var2.i(f13Var2) ? 131072 : 65536;
        }
        int i6 = i2 & 64;
        if (i6 != 0) {
            i3 |= 1572864;
        } else {
            if ((1572864 & i) == 0) {
                z2 = z;
                i3 |= b33Var2.h(z2) ? 1048576 : 524288;
            }
            i4 = i2 & 128;
            if (i4 != 0) {
                if ((12582912 & i) == 0) {
                    v13Var2 = v13Var;
                    i3 |= b33Var2.i(v13Var2) ? 8388608 : 4194304;
                }
                i5 = i3;
                if (b33Var2.S(i5 & 1, (4793491 & i3) != 4793490)) {
                    if (i6 != 0) {
                        z2 = true;
                    }
                    ce1 ce1VarY = null;
                    v13 v13Var4 = i4 != 0 ? null : v13Var2;
                    if (v13Var4 == null) {
                        b33Var2.b0(-180157336);
                    } else {
                        b33Var2.b0(-5811166);
                        ce1VarY = rw.Y(-1409194691, new sh5(v13Var4, (byte) 2), b33Var2);
                    }
                    b33Var2.q(false);
                    b33Var = b33Var2;
                    n62.j(str, str2, r55.Z(new oo6(str4, false, true, false, f13Var2, 22), new oo6(str3, true, false, z2, f13Var, 12)), f13Var2, null, false, false, ce1VarY, b33Var, (i5 & 126) | ((i5 >> 6) & 7168), 112);
                    v13Var3 = v13Var4;
                } else {
                    b33Var = b33Var2;
                    b33Var.V();
                    v13Var3 = v13Var2;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new bz3(str, str2, str3, str4, f13Var, f13Var2, z2, v13Var3, i, i2);
                    return;
                }
                return;
            }
            i3 |= 12582912;
            v13Var2 = v13Var;
            i5 = i3;
            if (b33Var2.S(i5 & 1, (4793491 & i3) != 4793490)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        z2 = z;
        i4 = i2 & 128;
        if (i4 != 0) {
        }
        v13Var2 = v13Var;
        i5 = i3;
        if (b33Var2.S(i5 & 1, (4793491 & i3) != 4793490)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final void t(final boolean z, final ll5 ll5Var, lf1 lf1Var, final int i, final int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1141302636);
        int i3 = (b33Var.h(z) ? 4 : 2) | i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            il5 il5Var = il5.b;
            if (i4 != 0) {
                ll5Var = il5Var;
            }
            vm vmVarA = w58.a(z ? -4294967296L : 0L, null, "check", b33Var, 384, 10);
            ll5 ll5VarM = l68.m(ll5Var, 28.0f);
            fk7 fk7Var = hk7.a;
            ll5 ll5VarJ = bi1.j(bi1.h(rr5.B(ll5VarM, fk7Var), ((p81) vmVarA.getValue()).a, oz.z), z ? 0.0f : 1.6f, -40966145393557504L, fk7Var);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            if (z) {
                b33Var.b0(-156711231);
                hl3 hl3Var = vp6.a;
                e86 e86Var = di3.a;
                fi3.a(wl1.f(null, "check"), null, l68.m(il5Var, 18.0f), -68948110730067968L, b33Var, 3504, 0);
                b33Var = b33Var;
            } else {
                b33Var.b0(-156631468);
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: zr6
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    f72.t(z, ll5Var, (lf1) obj, iT0, i2);
                    return dj9.a;
                }
            };
        }
    }

    public static final void u(ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1854833411);
        byte b2 = 2;
        int i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = th.l;
                b33Var.k0(objP);
            }
            b85 b85Var = (b85) objP;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5Var);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85Var);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            um2.p(6, ce1Var, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rx3(ll5Var, ce1Var, i, b2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [ek1, hl3] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static final void v(wp7 wp7Var, lf1 lf1Var, int i) {
        byte b2;
        Object ht6Var;
        boolean z;
        zq5 zq5Var;
        j5a j5aVar;
        Boolean bool;
        ?? r4;
        int i2;
        int i3;
        Object obj;
        wp7 wp7Var2 = wp7Var;
        bq bqVar = wp7Var2.a;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1966621292);
        int i4 = (b33Var.i(wp7Var2) ? 4 : 2) | i;
        byte b3 = 1;
        if (b33Var.S(i4 & 1, (i4 & 3) != 2)) {
            Context context = bqVar.a;
            int i5 = i4 & 14;
            boolean zI = (i5 == 4 || b33Var.i(wp7Var2)) | b33Var.i(context);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            Object obj2 = objP;
            if (zI || objP == zh0Var) {
                lp6 lp6Var = new lp6(context, wp7Var2, (ek1) null);
                b33Var.k0(lp6Var);
                obj2 = lp6Var;
            }
            mj7.W(b33Var, (v13) obj2, dj9.a);
            zq5 zq5VarN = m52.n(ko3.a, b33Var);
            rf8 rf8Var = rf8.a;
            Boolean bool2 = (Boolean) rf8.c.getValue();
            boolean zBooleanValue = bool2.booleanValue();
            Intent intent = (Intent) zq5VarN.getValue();
            boolean zH = b33Var.h(zBooleanValue) | b33Var.g(zq5VarN) | (i5 == 4 || b33Var.i(wp7Var2));
            Object objP2 = b33Var.P();
            Object obj3 = objP2;
            if (zH || objP2 == zh0Var) {
                ub7 ub7Var = new ub7(zBooleanValue, wp7Var2, zq5VarN, (ek1) null);
                b33Var.k0(ub7Var);
                obj3 = ub7Var;
            }
            mj7.X(intent, bool2, (v13) obj3, b33Var);
            pj8 pj8VarV1 = bqVar.e.v1(l7.d, b33Var, 0);
            zq5 zq5VarN2 = m52.n(k5a.c, b33Var);
            Object[] objArr = new Object[0];
            Object objP3 = b33Var.P();
            Object obj4 = objP3;
            if (objP3 == zh0Var) {
                zg8 zg8Var = new zg8(b3);
                b33Var.k0(zg8Var);
                obj4 = zg8Var;
            }
            zq5 zq5Var2 = (zq5) T(objArr, (f13) obj4, b33Var, 48);
            Boolean bool3 = (Boolean) pj8VarV1.getValue();
            bool3.getClass();
            j5a j5aVar2 = (j5a) zq5VarN2.getValue();
            boolean zG = b33Var.g(zq5VarN2) | (i5 == 4 || b33Var.i(wp7Var2)) | b33Var.g(zq5Var2);
            Object objP4 = b33Var.P();
            if (zG || objP4 == zh0Var) {
                z = zBooleanValue;
                zq5Var = zq5Var2;
                j5aVar = j5aVar2;
                bool = bool2;
                r4 = 0;
                ht6Var = new ht6(wp7Var2, zq5VarN2, zq5Var, false ? 1 : 0, (byte) 12);
                b33Var.k0(ht6Var);
            } else {
                j5aVar = j5aVar2;
                z = zBooleanValue;
                zq5Var = zq5Var2;
                ht6Var = objP4;
                r4 = 0;
                bool = bool2;
            }
            mj7.X(bool3, j5aVar, (v13) ht6Var, b33Var);
            byte b4 = 8;
            if (((Boolean) zq5Var.getValue()).booleanValue() && z) {
                b33Var.b0(137498729);
                boolean zG2 = (i5 == 4 || b33Var.i(wp7Var2)) | b33Var.g(zq5Var);
                Object objP5 = b33Var.P();
                Object obj5 = objP5;
                if (zG2 || objP5 == zh0Var) {
                    u8 u8Var = new u8(wp7Var2, zq5Var, b4);
                    b33Var.k0(u8Var);
                    obj5 = u8Var;
                }
                oz.P(wp7Var2, (f13) obj5, b33Var, 8 | i5);
                i2 = 0;
            } else {
                i2 = 0;
                b33Var.b0(-32417322);
            }
            b33Var.q(i2);
            Object[] objArr2 = new Object[i2];
            Object objP6 = b33Var.P();
            Object obj6 = objP6;
            if (objP6 == zh0Var) {
                zg8 zg8Var2 = new zg8((byte) 2);
                b33Var.k0(zg8Var2);
                obj6 = zg8Var2;
            }
            zq5 zq5Var3 = (zq5) T(objArr2, (f13) obj6, b33Var, 48);
            boolean zH2 = b33Var.h(z) | ((i5 == 4 || b33Var.i(wp7Var2)) ? true : i2) | b33Var.g(zq5Var3);
            Object objP7 = b33Var.P();
            if (zH2 || objP7 == zh0Var) {
                s6 s6Var = new s6(z, (Object) wp7Var2, (Object) zq5Var3, (ek1) r4, (byte) 19);
                wp7Var2 = wp7Var2;
                b33Var.k0(s6Var);
                objP7 = s6Var;
            }
            mj7.W(b33Var, (v13) objP7, bool);
            if (((Boolean) zq5Var3.getValue()).booleanValue()) {
                b33Var.b0(-31935799);
                boolean zG3 = b33Var.g(zq5Var3) | ((i5 == 4 || b33Var.i(wp7Var2)) ? true : i2);
                Object objP8 = b33Var.P();
                Object obj7 = objP8;
                if (zG3 || objP8 == zh0Var) {
                    u8 u8Var2 = new u8(wp7Var2, zq5Var3, (byte) 9);
                    b33Var.k0(u8Var2);
                    obj7 = u8Var2;
                }
                f13 f13Var = (f13) obj7;
                String strI = un9.i(R.string.free_notice_title, b33Var);
                String strI2 = un9.i(R.string.free_notice_text, b33Var);
                String strI3 = un9.i(R.string.free_notice_ok, b33Var);
                boolean zG4 = b33Var.g(f13Var);
                Object objP9 = b33Var.P();
                if (zG4 || objP9 == zh0Var) {
                    b2 = 23;
                    u50 u50Var = new u50(f13Var, b2);
                    b33Var.k0(u50Var);
                    obj = u50Var;
                } else {
                    b2 = 23;
                    obj = objP9;
                }
                List listY = r55.Y(new d22(strI3, false, false, (f13) obj, 124));
                e86 e86Var = di3.a;
                i3 = 8;
                s22.a(strI, strI2, listY, f13Var, wl1.f(r4, "info"), false, null, b33Var, 196608, 64);
                b33Var.q(i2);
            } else {
                i3 = 8;
                b2 = 23;
                b33Var.b0(-31308266);
                b33Var.q(i2);
            }
            y06.e(bqVar, b33Var, i3);
            sg0.a(bqVar, b33Var, i3);
            w02.n(bqVar, b33Var, i3);
        } else {
            b2 = 23;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wv4(wp7Var2, i, b2);
        }
    }

    public static ArrayList w(xb8 xb8Var) {
        String strConcat;
        String string;
        List listS0 = rp8.s0(xb8Var.c, new String[]{", "}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS0) {
            if (!rp8.e0((String) obj)) {
                arrayList.add(obj);
            }
        }
        List listS02 = rp8.s0(xb8Var.d, new String[]{","}, 6);
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            String str = null;
            if (i2 < 0) {
                r55.l0();
                throw null;
            }
            String str2 = (String) obj2;
            String str3 = (String) i81.M0(i2, listS02);
            if (str3 != null && (string = rp8.D0(str3).toString()) != null && string.length() > 0 && !zp8.N(string, "local", false)) {
                str = string;
            }
            if (str == null) {
                String lowerCase = rp8.D0(str2).toString().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                strConcat = "name:".concat(lowerCase);
            } else {
                strConcat = str;
            }
            arrayList2.add(new hg9(strConcat, str, rp8.D0(str2).toString()));
            i2 = i4;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            if (hashSet.add((String) ((hg9) obj3).X)) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }

    public static byte[] x(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length = fo0.e(uuidArr.length, 16, 4, length);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static boolean y(Context context) {
        context.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        if (activityManager != null && activityManager.isLowRamDevice()) {
            return false;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
        if (powerManager != null && powerManager.isPowerSaveMode()) {
            return false;
        }
        try {
            if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) <= 0.0f) {
                return false;
            }
        } catch (RuntimeException unused) {
        }
        e86 e86Var = hb6.a;
        return hb6.a().c;
    }

    public static Handler z(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return tj1.b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e2) {
            e = e2;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e3) {
            e = e3;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e4) {
            e = e4;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e5) {
            Throwable cause = e5.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }
}

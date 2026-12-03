package defpackage;

import ai.onnxruntime.R;
import android.app.Application;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.auvalys.music.AuvalysApp;
import java.net.IDN;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class v62 {
    public static ti b;
    public static wf c;
    public static lt0 d;
    public static hl3 e;
    public static hl3 f;
    public static hl3 g;
    public static hl3 h;
    public final /* synthetic */ byte a;

    public /* synthetic */ v62(byte b2) {
        this.a = b2;
    }

    public static float A(float f2, float f3, float f4) {
        if (f3 <= f4) {
            return f2 < f3 ? f3 : f2 > f4 ? f4 : f2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f4 + " is less than minimum " + f3 + '.');
    }

    public static int B(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static long C(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        StringBuilder sbM = um2.m(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbM.append(j2);
        sbM.append('.');
        throw new IllegalArgumentException(sbM.toString());
    }

    public static long D(long j, oy4 oy4Var) {
        long j2 = oy4Var.Y;
        long j3 = oy4Var.X;
        if (!oy4Var.isEmpty()) {
            return j < Long.valueOf(j3).longValue() ? Long.valueOf(j3).longValue() : j > Long.valueOf(j2).longValue() ? Long.valueOf(j2).longValue() : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + oy4Var + '.');
    }

    public static Comparable E(d72 d72Var, d72 d72Var2, d72 d72Var3) {
        if (d72Var2.compareTo(d72Var3) <= 0) {
            return d72Var.compareTo(d72Var2) < 0 ? d72Var2 : d72Var.compareTo(d72Var3) > 0 ? d72Var3 : d72Var;
        }
        w57.j("Cannot coerce value to an empty range: maximum ", d72Var3, " is less than minimum ", d72Var2, 46);
        return null;
    }

    public static int F(String str) {
        List listZ = r55.Z(Integer.valueOf(rp8.b0(str, ':', 0, 6)), Integer.valueOf(rp8.b0(str, (char) 65306, 0, 6)));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listZ) {
            if (((Number) obj).intValue() >= 0) {
                arrayList.add(obj);
            }
        }
        Integer num = (Integer) i81.W0(arrayList);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public static void G(Context context, dk3 dk3Var) {
        Object tg7Var;
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        byte b2 = 0;
        try {
            tg7Var = Integer.valueOf(applicationContext.getSharedPreferences("downloads_images", 0).getInt("image_cache_max_mb", 512));
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = 512;
        }
        int iIntValue = ((Number) tg7Var).intValue();
        dk3Var.c = new sw8(new l(applicationContext, (byte) 9));
        if (iIntValue <= 0) {
            dk3Var.d = new sw8(new un1((byte) 14));
        } else {
            dk3Var.d = new sw8(new t62(applicationContext, iIntValue, b2));
        }
    }

    public static zq5 H() {
        return new e86(dj9.a, js5.Z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00cb, code lost:
    
        if (r7 == 16) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00cd, code lost:
    
        if (r8 != (-1)) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d1, code lost:
    
        r0 = r7 - r8;
        java.lang.System.arraycopy(r3, r8, r3, 16 - r0, r0);
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e1, code lost:
    
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:?, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InetAddress I(int i, int i2, String str) {
        int i3;
        byte[] bArr = new byte[16];
        int i4 = i;
        int i5 = 0;
        int i6 = -1;
        int i7 = -1;
        while (true) {
            if (i4 >= i2) {
                break;
            }
            if (i5 == 16) {
                return null;
            }
            int i8 = i4 + 2;
            if (i8 <= i2 && zp8.M(i4, str, "::", false)) {
                if (i6 != -1) {
                    return null;
                }
                i5 += 2;
                i6 = i5;
                if (i8 == i2) {
                    break;
                }
                i7 = i8;
                int i9 = 0;
                i4 = i7;
                while (i4 < i2) {
                }
                i3 = i4 - i7;
                return i3 == 0 ? null : null;
            }
            if (i5 != 0) {
                if (zp8.M(i4, str, ":", false)) {
                    i4++;
                } else {
                    if (!zp8.M(i4, str, ".", false)) {
                        return null;
                    }
                    int i10 = i5 - 2;
                    int i11 = i10;
                    while (i7 < i2) {
                        if (i11 == 16) {
                            return null;
                        }
                        if (i11 != i10) {
                            if (str.charAt(i7) != '.') {
                                return null;
                            }
                            i7++;
                        }
                        int i12 = 0;
                        int i13 = i7;
                        while (i13 < i2) {
                            char cCharAt = str.charAt(i13);
                            if (tt3.s0(cCharAt, 48) < 0 || tt3.s0(cCharAt, 57) > 0) {
                                break;
                            }
                            if ((i12 == 0 && i7 != i13) || ((i12 * 10) + cCharAt) - 48 > 255) {
                                return null;
                            }
                            i13++;
                        }
                        if (i13 - i7 == 0) {
                            return null;
                        }
                        bArr[i11] = (byte) i12;
                        i11++;
                        i7 = i13;
                    }
                    if (i11 != i5 + 2) {
                        return null;
                    }
                    i5 += 2;
                }
            }
            i7 = i4;
            int i92 = 0;
            i4 = i7;
            while (i4 < i2) {
                int iR = zn9.r(str.charAt(i4));
                if (iR == -1) {
                    break;
                }
                i92 = (i92 << 4) + iR;
                i4++;
            }
            i3 = i4 - i7;
            if (i3 == 0 && i3 <= 4) {
                int i14 = i5 + 1;
                bArr[i5] = (byte) (255 & (i92 >>> 8));
                i5 += 2;
                bArr[i14] = (byte) (i92 & 255);
            }
        }
    }

    public static boolean J(Context context) {
        Display.HdrCapabilities hdrCapabilities;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null || !display.isHdr() || (hdrCapabilities = display.getHdrCapabilities()) == null) {
            return false;
        }
        for (int i : hdrCapabilities.getSupportedHdrTypes()) {
            if (i == 1) {
                return true;
            }
        }
        return false;
    }

    public static final void K(it0 it0Var, m52 m52Var, cd9 cd9Var) {
        if (m52Var instanceof u26) {
            qc7 qc7Var = ((u26) m52Var).f;
            it0Var.getClass();
            it0Var.g(qc7Var.a, qc7Var.b, qc7Var.c, qc7Var.d, cd9Var);
        } else {
            if (!(m52Var instanceof v26)) {
                if (m52Var instanceof t26) {
                    it0Var.b(((t26) m52Var).f, cd9Var);
                    return;
                } else {
                    k91.d();
                    return;
                }
            }
            v26 v26Var = (v26) m52Var;
            dk7 dk7Var = v26Var.f;
            long j = dk7Var.h;
            sj sjVar = v26Var.g;
            if (sjVar != null) {
                it0Var.b(sjVar, cd9Var);
            } else {
                it0Var.e(dk7Var.a, dk7Var.b, dk7Var.c, dk7Var.d, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (4294967295L & j)), cd9Var);
            }
        }
    }

    public static void L(n92 n92Var, m52 m52Var, nf0 nf0Var, float f2, o92 o92Var, int i) {
        float f3 = (i & 4) != 0 ? 1.0f : f2;
        o92 o92Var2 = (i & 8) != 0 ? lp2.a : o92Var;
        if (m52Var instanceof u26) {
            qc7 qc7Var = ((u26) m52Var).f;
            float f4 = qc7Var.a;
            n92Var.q0(nf0Var, (Float.floatToRawIntBits(qc7Var.b) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32), f0(qc7Var), f3, o92Var2, 3);
            return;
        }
        if (!(m52Var instanceof v26)) {
            if (m52Var instanceof t26) {
                n92Var.w(((t26) m52Var).f, nf0Var, f3, o92Var2, 3);
                return;
            } else {
                k91.d();
                return;
            }
        }
        v26 v26Var = (v26) m52Var;
        sj sjVar = v26Var.g;
        if (sjVar != null) {
            n92Var.w(sjVar, nf0Var, f3, o92Var2, 3);
            return;
        }
        dk7 dk7Var = v26Var.f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (dk7Var.h >> 32));
        float f5 = dk7Var.a;
        n92Var.z0(nf0Var, (Float.floatToRawIntBits(dk7Var.b) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32), (Float.floatToRawIntBits(dk7Var.b()) << 32) | (Float.floatToRawIntBits(dk7Var.a()) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), f3, o92Var2);
    }

    public static void M(n92 n92Var, m52 m52Var, long j, o92 o92Var, int i) {
        o92 o92Var2 = (i & 8) != 0 ? lp2.a : o92Var;
        if (m52Var instanceof u26) {
            qc7 qc7Var = ((u26) m52Var).f;
            float f2 = qc7Var.a;
            n92Var.L(j, (Float.floatToRawIntBits(qc7Var.b) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), f0(qc7Var), 1.0f, o92Var2, 3);
            return;
        }
        if (!(m52Var instanceof v26)) {
            if (m52Var instanceof t26) {
                n92Var.A(((t26) m52Var).f, j, 1.0f, o92Var2, 3);
                return;
            } else {
                k91.d();
                return;
            }
        }
        v26 v26Var = (v26) m52Var;
        sj sjVar = v26Var.g;
        if (sjVar != null) {
            n92Var.A(sjVar, j, 1.0f, o92Var2, 3);
            return;
        }
        dk7 dk7Var = v26Var.f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (dk7Var.h >> 32));
        float f3 = dk7Var.a;
        n92Var.C0(j, (Float.floatToRawIntBits(dk7Var.b) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32), (Float.floatToRawIntBits(dk7Var.b()) << 32) | (Float.floatToRawIntBits(dk7Var.a()) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), o92Var2, 1.0f);
    }

    public static float N(float f2) {
        return yf9.i(f2, 2.0f, 3.0f, f2 * f2);
    }

    public static final int O(int i, ja4 ja4Var, Object obj) {
        int iE;
        return (obj == null || ja4Var.a() == 0 || (i < ja4Var.a() && obj.equals(ja4Var.c(i))) || (iE = ja4Var.e(obj)) == -1) ? i : iE;
    }

    public static Long P(h34 h34Var, String... strArr) {
        Long lValueOf;
        int length = strArr.length;
        int i = 0;
        while (true) {
            lValueOf = null;
            if (i < length) {
                Double dC = zr8.c(zr8.f(h34Var, strArr[i]));
                if (dC != null) {
                    double dDoubleValue = dC.doubleValue();
                    if (dDoubleValue < 10000.0d && dDoubleValue % 1.0d != 0.0d) {
                        dDoubleValue *= 1000.0d;
                    }
                    lValueOf = Long.valueOf((long) dDoubleValue);
                }
                if (lValueOf != null) {
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return lValueOf;
    }

    public static String Q(String str) {
        switch (str.hashCode()) {
            case -2008522753:
                if (str.equals("speaker")) {
                    return "512,512,0;F0,bm|M224 256.02a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;S32,rr|M184.25,192.25a96,96,0,0,0,0,127.52;S32,rr|M327.77,319.77a96,96,0,0,0,0-127.52;S32,rr|M133.28,141.28a168,168,0,0,0,0,229.44;S32,rr|M378.72,370.72a168,168,0,0,0,0-229.44;S32,rr|M435,416a240.34,240.34,0,0,0,0-320;S32,rr|M77,96a240.34,240.34,0,0,0,0,320";
                }
                return null;
            case -1884274053:
                if (str.equals("storage")) {
                    return "512,512,0;S32,rr|M80 112a176 80 0 1 0 352 0a176 80 0 1 0 -352 0Z;S32,rr|M432 112C432 112 432 376.055 432 400C432 444.183 353.202 480 256 480C158.798 480 80 444.183 80 400C80 378.169 80 112 80 112;S32,rr|M432 256C432 300.183 353.202 336 256 336C158.798 336 80 300.183 80 256";
                }
                return null;
            case -1613589672:
                if (str.equals("language")) {
                    return "512,512,0;S32,rr|M48 112L336 112;S32,rr|M192 64L192 112;S32,rr|M272 448L368 224L464 448;S32,rr|M301.5 384L434.5 384;S32,rr|M281.3,112S257,206,199,277,80,384,80,384;S32,rr|M256,336s-35-27-72-75-56-85-56-85";
                }
                return null;
            case -1552242998:
                if (str.equals("volume_off")) {
                    return "512,512,0;S32,rm|M416 432L64 80;F0,bm|M224,136.92v33.8a4,4,0,0,0,1.17,2.82l24,24a4,4,0,0,0,6.83-2.82V120.57a24.53,24.53,0,0,0-12.67-21.72,23.91,23.91,0,0,0-25.55,1.83,8.27,8.27,0,0,0-.66.51l-31.94,26.15a4,4,0,0,0-.29,5.92l17.05,17.06a4,4,0,0,0,5.37.26Z;F0,bm|M224,375.08l-78.07-63.92A32,32,0,0,0,125.65,304H64V208h50.72a4,4,0,0,0,2.82-6.83l-24-24A4,4,0,0,0,90.72,176H56a24,24,0,0,0-24,24V312a24,24,0,0,0,24,24h69.76l91.36,74.8a8.27,8.27,0,0,0,.66.51A23.93,23.93,0,0,0,243.63,413,24.49,24.49,0,0,0,256,391.45V341.28a4,4,0,0,0-1.17-2.82l-24-24a4,4,0,0,0-6.83,2.82ZM125.82,336Z;F0,bm|M352,256c0-24.56-5.81-47.88-17.75-71.27a16,16,0,0,0-28.5,14.54C315.34,218.06,320,236.62,320,256q0,4-.31,8.13a8,8,0,0,0,2.32,6.25l19.66,19.67a4,4,0,0,0,6.75-2A146.89,146.89,0,0,0,352,256Z;F0,bm|M416,256c0-51.19-13.08-83.89-34.18-120.06a16,16,0,0,0-27.64,16.12C373.07,184.44,384,211.83,384,256c0,23.83-3.29,42.88-9.37,60.65a8,8,0,0,0,1.9,8.26l16.77,16.76a4,4,0,0,0,6.52-1.27C410.09,315.88,416,289.91,416,256Z;F0,bm|M480,256c0-74.26-20.19-121.11-50.51-168.61a16,16,0,1,0-27,17.22C429.82,147.38,448,189.5,448,256c0,47.45-8.9,82.12-23.59,113a4,4,0,0,0,.77,4.55L443,391.39a4,4,0,0,0,6.4-1C470.88,348.22,480,307,480,256Z";
                }
                return null;
            case -1548612125:
                if (str.equals("offline")) {
                    return "512,512,0;S32,rr|M93.72,183.25C49.49,198.05,16,233.1,16,288c0,66,54,112,120,112H320.37;S32,rr|M467.82,377.74C485.24,363.3,496,341.61,496,312c0-59.82-53-85.76-96-88-8.89-89.54-71-144-144-144-26.16,0-48.79,6.93-67.6,18.14;S32,rm|M448 448L64 64";
                }
                return null;
            case -1409097913:
                if (str.equals("artist")) {
                    return "512,512,0;S32,rr|M192 448L320 448;S32,rr|M384,208v32c0,70.4-57.6,128-128,128h0c-70.4,0-128-57.6-128-128V208;S32,rr|M256 368L256 448;S32,rr|M256,64a63.68,63.68,0,0,0-64,64V239c0,35.2,29,65,64,65s64-29,64-65V128C320,92,292,64,256,64Z";
                }
                return null;
            case -1396673086:
                if (str.equals("backup")) {
                    return "512,512,0;S32,rr|M320,367.79h76c55,0,100-29.21,100-83.6s-53-81.47-96-83.6c-8.89-85.06-71-136.8-144-136.8-69,0-113.44,45.79-128,91.2-60,5.7-112,43.88-112,106.4s54,106.4,120,106.4h56;S32,rr|M320 255.79L256 191.79L192 255.79;S32,rr|M256 448.21L256 207.79";
                }
                return null;
            case -1355030580:
                if (str.equals("coffee")) {
                    return "512,512,0;S32,rr|M368,80h64a16,16,0,0,1,16,16v34a46,46,0,0,1-46,46H368;S32,rr|M96,80H368a0,0,0,0,1,0,0V272a80,80,0,0,1-80,80H176a80,80,0,0,1-80-80V80A0,0,0,0,1,96,80Z;S32,rr|M64 416L400 416";
                }
                return null;
            case -1291065759:
                if (str.equals("eye_off")) {
                    return "512,512,0;F0,bm|M432,448a15.92,15.92,0,0,1-11.31-4.69l-352-352A16,16,0,0,1,91.31,68.69l352,352A16,16,0,0,1,432,448Z;F0,bm|M255.66,384c-41.49,0-81.5-12.28-118.92-36.5-34.07-22-64.74-53.51-88.7-91l0-.08c19.94-28.57,41.78-52.73,65.24-72.21a2,2,0,0,0,.14-2.94L93.5,161.38a2,2,0,0,0-2.71-.12c-24.92,21-48.05,46.76-69.08,76.92a31.92,31.92,0,0,0-.64,35.54c26.41,41.33,60.4,76.14,98.28,100.65C162,402,207.9,416,255.66,416a239.13,239.13,0,0,0,75.8-12.58,2,2,0,0,0,.77-3.31l-21.58-21.58a4,4,0,0,0-3.83-1A204.8,204.8,0,0,1,255.66,384Z;F0,bm|M490.84,238.6c-26.46-40.92-60.79-75.68-99.27-100.53C349,110.55,302,96,255.66,96a227.34,227.34,0,0,0-74.89,12.83,2,2,0,0,0-.75,3.31l21.55,21.55a4,4,0,0,0,3.88,1A192.82,192.82,0,0,1,255.66,128c40.69,0,80.58,12.43,118.55,37,34.71,22.4,65.74,53.88,89.76,91a.13.13,0,0,1,0,.16,310.72,310.72,0,0,1-64.12,72.73,2,2,0,0,0-.15,2.95l19.9,19.89a2,2,0,0,0,2.7.13,343.49,343.49,0,0,0,68.64-78.48A32.2,32.2,0,0,0,490.84,238.6Z;F0,bm|M256,160a95.88,95.88,0,0,0-21.37,2.4,2,2,0,0,0-1,3.38L346.22,278.34a2,2,0,0,0,3.38-1A96,96,0,0,0,256,160Z;F0,bm|M165.78,233.66a2,2,0,0,0-3.38,1,96,96,0,0,0,115,115,2,2,0,0,0,1-3.38Z";
                }
                return null;
            case -1273775369:
                if (str.equals("previous")) {
                    return "512,512,0;F0,bm|M112,64a16,16,0,0,1,16,16V216.43L360.77,77.11a35.13,35.13,0,0,1,35.77-.44c12,6.8,19.46,20,19.46,34.33V401c0,14.37-7.46,27.53-19.46,34.33a35.14,35.14,0,0,1-35.77-.45L128,295.57V432a16,16,0,0,1-32,0V80A16,16,0,0,1,112,64Z";
                }
                return null;
            case -1253563503:
                if (str.equals("playlist_remove")) {
                    return "512,512,0;S32,bm|M448,256c0-106-86-192-192-192S64,150,64,256s86,192,192,192S448,362,448,256Z;S32,rr|M336 256L176 256";
                }
                return null;
            case -1179387371:
                if (str.equals("island")) {
                    return "512,512,0;S32,rr|M400 256L112 256";
                }
                return null;
            case -1109732030:
                if (str.equals("layers")) {
                    return "512,512,0;S32,rr|M434.8,137.65,285.44,69.55c-16.19-7.4-42.69-7.4-58.88,0L77.3,137.65c-17.6,8-17.6,21.09,0,29.09l148,67.5c16.89,7.7,44.69,7.7,61.58,0l148-67.5C452.4,158.74,452.4,145.64,434.8,137.65Z;S32,rr|M160,308.52,77.3,345.63c-17.6,8-17.6,21.1,0,29.1l148,67.5c16.89,7.69,44.69,7.69,61.58,0l148-67.5c17.6-8,17.6-21.1,0-29.1l-79.94-38.47;S32,rr|M160,204.48,77.2,241.64c-17.6,8-17.6,21.1,0,29.1l148,67.49c16.89,7.7,44.69,7.7,61.58,0l148-67.49c17.7-8,17.7-21.1.1-29.1L352,204.48";
                }
                return null;
            case -1097329270:
                if (str.equals("logout")) {
                    return "512,512,0;S32,rr|M304,336v40a40,40,0,0,1-40,40H104a40,40,0,0,1-40-40V136a40,40,0,0,1,40-40H256c22.09,0,48,17.91,48,40v40;S32,rr|M368 336L448 256L368 176;S32,rr|M176 256L432 256";
                }
                return null;
            case -1087772684:
                if (str.equals("lyrics")) {
                    return "512,512,0;S32,br|M408,64H104a56.16,56.16,0,0,0-56,56V312a56.16,56.16,0,0,0,56,56h40v80l93.72-78.14a8,8,0,0,1,5.13-1.86H408a56.16,56.16,0,0,0,56-56V120A56.16,56.16,0,0,0,408,64Z;F0,bm|M128 216a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;F0,bm|M224 216a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;F0,bm|M320 216a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z";
                }
                return null;
            case -1037596717:
                if (str.equals("text_size")) {
                    return "512,512,0;S32,rr|M32 415.5L152 95.5L272 415.5;S32,rr|M230 303.5L74 303.5;S32,rr|M326,239.5c12.19-28.69,41-48,74-48h0c46,0,80,32,80,80v144;S32,rr|M320,358.5c0,36,26.86,58,60,58,54,0,100-27,100-106v-15c-20,0-58,1-92,5C355.23,304.36,320,319.5,320,358.5Z";
                }
                return null;
            case -934531685:
                if (str.equals("repeat")) {
                    return "512,512,0;S32,rr|M320 120L368 168L320 216;S32,rr|M352,168H144a80.24,80.24,0,0,0-80,80v16;S32,rr|M192 392L144 344L192 296;S32,rr|M160,344H368a80.24,80.24,0,0,0,80-80V248";
                }
                return null;
            case -906336856:
                if (str.equals("search")) {
                    return "512,512,0;S32,bm|M221.09,64A157.09,157.09,0,1,0,378.18,221.09,157.1,157.1,0,0,0,221.09,64Z;S32,rm|M338.29 338.29L448 448";
                }
                return null;
            case -840442044:
                if (str.equals("unlock")) {
                    return "512,512,0;S32,rr|M336,112a80,80,0,0,0-160,0v96;S32,rr|M144 208h224a48 48 0 0 1 48 48v176a48 48 0 0 1 -48 48h-224a48 48 0 0 1 -48 -48v-176a48 48 0 0 1 48 -48Z";
                }
                return null;
            case -838846263:
                if (str.equals("update")) {
                    return "512,512,0;S32,rm|M320,146s24.36-12-64-12A160,160,0,1,0,416,294;S32,rr|M256 58L336 138L256 218";
                }
                return null;
            case -810883302:
                if (str.equals("volume")) {
                    return "512,512,0;S32,rr|M126,192H56a8,8,0,0,0-8,8V312a8,8,0,0,0,8,8h69.65a15.93,15.93,0,0,1,10.14,3.54l91.47,74.89A8,8,0,0,0,240,392V120a8,8,0,0,0-12.74-6.43l-91.47,74.89A15,15,0,0,1,126,192Z;S32,rr|M320,320c9.74-19.38,16-40.84,16-64,0-23.48-6-44.42-16-64;S32,rr|M368,368c19.48-33.92,32-64.06,32-112s-12-77.74-32-112;S32,rr|M416,416c30-46,48-91.43,48-160S446,143,416,96";
                }
                return null;
            case -798910853:
                if (str.equals("palette")) {
                    return "512,512,0;S32,bm|M430.11,347.9c-6.6-6.1-16.3-7.6-24.6-9-11.5-1.9-15.9-4-22.6-10-14.3-12.7-14.3-31.1,0-43.8l30.3-26.9c46.4-41,46.4-108.2,0-149.2-34.2-30.1-80.1-45-127.8-45-55.7,0-113.9,20.3-158.8,60.1-83.5,73.8-83.5,194.7,0,268.5,41.5,36.7,97.5,55,152.9,55.4h1.7c55.4,0,110-17.9,148.8-52.4C444.41,382.9,442,359,430.11,347.9Z;F0,bm|M112 208a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;F0,bm|M120 311a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;F0,bm|M192 144a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;F0,bm|M208 367a48 48 0 1 0 96 0a48 48 0 1 0 -96 0Z;F0,bm|M296 144a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z";
                }
                return null;
            case -620628193:
                if (str.equals("chevron_up")) {
                    return "512,512,0;S48,rr|M112 328L256 184L400 328";
                }
                return null;
            case -600572037:
                if (str.equals("heart_filled")) {
                    return "512,512,0;F0,bm|M256,448a32,32,0,0,1-18-5.57c-78.59-53.35-112.62-89.93-131.39-112.8-40-48.75-59.15-98.8-58.61-153C48.63,114.52,98.46,64,159.08,64c44.08,0,74.61,24.83,92.39,45.51a6,6,0,0,0,9.06,0C278.31,88.81,308.84,64,352.92,64,413.54,64,463.37,114.52,464,176.64c.54,54.21-18.63,104.26-58.61,153-18.77,22.87-52.8,59.45-131.39,112.8A32,32,0,0,1,256,448Z";
                }
                return null;
            case -566947070:
                if (str.equals("contrast")) {
                    return "512,512,0;S32,br|M48 256a208 208 0 1 0 416 0a208 208 0 1 0 -416 0Z;F0,bm|M256,464C141.12,464,48,370.88,48,256S141.12,48,256,48Z";
                }
                return null;
            case -314498168:
                if (str.equals("privacy")) {
                    return "512,512,0;S32,rr|M336 176L225.2 304L176 255.8;S32,rr|M463.1,112.37C373.68,96.33,336.71,84.45,256,48,175.29,84.45,138.32,96.33,48.9,112.37,32.7,369.13,240.58,457.79,256,464,271.42,457.79,479.3,369.13,463.1,112.37Z";
                }
                return null;
            case -254865410:
                if (str.equals("seek_forward")) {
                    return "512,512,0;S32,bm|M32,145.52v221c0,13.28,13,21.72,23.63,15.35l188.87-113c9.24-5.53,9.24-20.07,0-25.6l-188.87-113C45,123.8,32,132.24,32,145.52Z;S32,bm|M260.57,145.52v221c0,13.28,13,21.72,23.63,15.35l188.87-113c9.24-5.53,9.24-20.07,0-25.6l-188.87-113C273.56,123.8,260.57,132.24,260.57,145.52Z";
                }
                return null;
            case 3617:
                if (str.equals("qr")) {
                    return "512,512,0;F0,bm|M344 336h64a8 8 0 0 1 8 8v64a8 8 0 0 1 -8 8h-64a8 8 0 0 1 -8 -8v-64a8 8 0 0 1 8 -8Z;F0,bm|M280 272h48a8 8 0 0 1 8 8v48a8 8 0 0 1 -8 8h-48a8 8 0 0 1 -8 -8v-48a8 8 0 0 1 8 -8Z;F0,bm|M424 416h48a8 8 0 0 1 8 8v48a8 8 0 0 1 -8 8h-48a8 8 0 0 1 -8 -8v-48a8 8 0 0 1 8 -8Z;F0,bm|M440 272h32a8 8 0 0 1 8 8v32a8 8 0 0 1 -8 8h-32a8 8 0 0 1 -8 -8v-32a8 8 0 0 1 8 -8Z;F0,bm|M280 432h32a8 8 0 0 1 8 8v32a8 8 0 0 1 -8 8h-32a8 8 0 0 1 -8 -8v-32a8 8 0 0 1 8 -8Z;F0,bm|M344 96h64a8 8 0 0 1 8 8v64a8 8 0 0 1 -8 8h-64a8 8 0 0 1 -8 -8v-64a8 8 0 0 1 8 -8Z;S32,rr|M304 48h144a16 16 0 0 1 16 16v144a16 16 0 0 1 -16 16h-144a16 16 0 0 1 -16 -16v-144a16 16 0 0 1 16 -16Z;F0,bm|M104 96h64a8 8 0 0 1 8 8v64a8 8 0 0 1 -8 8h-64a8 8 0 0 1 -8 -8v-64a8 8 0 0 1 8 -8Z;S32,rr|M64 48h144a16 16 0 0 1 16 16v144a16 16 0 0 1 -16 16h-144a16 16 0 0 1 -16 -16v-144a16 16 0 0 1 16 -16Z;F0,bm|M104 336h64a8 8 0 0 1 8 8v64a8 8 0 0 1 -8 8h-64a8 8 0 0 1 -8 -8v-64a8 8 0 0 1 8 -8Z;S32,rr|M64 288h144a16 16 0 0 1 16 16v144a16 16 0 0 1 -16 16h-144a16 16 0 0 1 -16 -16v-144a16 16 0 0 1 16 -16Z";
                }
                return null;
            case 96417:
                if (str.equals("add")) {
                    return "512,512,0;S32,rr|M256 112L256 400;S32,rr|M400 256L112 256";
                }
                return null;
            case 97908:
                if (str.equals("bug")) {
                    return "512,512,0;S32,rr|M370,378c28.89,23.52,46,46.07,46,86;S32,rr|M142,378c-28.89,23.52-46,46.06-46,86;S32,rr|M384,208c28.89-23.52,32-56.07,32-96;S32,rr|M128,206c-28.89-23.52-32-54.06-32-94;S32,rr|M464 288.13L384 288.13;S32,rr|M128 288.13L48 288.13;S32,rr|M256 192L256 448;S32,rr|M256,448h0c-70.4,0-128-57.6-128-128V223.93c0-65.07,57.6-96,128-96h0c70.4,0,128,25.6,128,96V320C384,390.4,326.4,448,256,448Z;S32,rr|M179.43,143.52A49.08,49.08,0,0,1,176,127.79,80,80,0,0,1,255.79,48h.42A80,80,0,0,1,336,127.79a41.91,41.91,0,0,1-3.12,14.3";
                }
                return null;
            case 98260:
                if (str.equals("car")) {
                    return "512,512,0;S32,rr|M80,224l37.78-88.15C123.93,121.5,139.6,112,157.11,112H354.89c17.51,0,33.18,9.5,39.33,23.85L432,224;S32,rr|M80 224h352v144h-352Z;S32,rr|M112 368L112 400L80 400L80 368;S32,rr|M432 368L432 400L400 400L400 368;S32,rr|M128 288a16 16 0 1 0 32 0a16 16 0 1 0 -32 0Z;S32,rr|M352 288a16 16 0 1 0 32 0a16 16 0 1 0 -32 0Z";
                }
                return null;
            case 108103:
                if (str.equals("mic")) {
                    return "512,512,0;S32,rr|M192 448L320 448;S32,rr|M384,208v32c0,70.4-57.6,128-128,128h0c-70.4,0-128-57.6-128-128V208;S32,rr|M256 368L256 448;S32,rr|M256,64a63.68,63.68,0,0,0-64,64V239c0,35.2,29,65,64,65s64-29,64-65V128C320,92,292,64,256,64Z";
                }
                return null;
            case 110997:
                if (str.equals("pin")) {
                    return "512,512,0;S32,rr|M192 96a64 64 0 1 0 128 0a64 64 0 1 0 -128 0Z;F0,bm|M272,164a9,9,0,0,0-9-9H249a9,9,0,0,0-9,9V457.56a32.09,32.09,0,0,0,2.49,12.38l10.07,24a3.92,3.92,0,0,0,6.88,0l10.07-24A32.09,32.09,0,0,0,272,457.56Z;F0,bm|M256 72a24 24 0 1 0 48 0a24 24 0 1 0 -48 0Z";
                }
                return null;
            case 114252:
                if (str.equals("sun")) {
                    return "512,512,0;S32,rm|M256 48L256 96;S32,rm|M256 416L256 464;S32,rm|M403.08 108.92L369.14 142.86;S32,rm|M142.86 369.14L108.92 403.08;S32,rm|M464 256L416 256;S32,rm|M96 256L48 256;S32,rm|M403.08 403.08L369.14 369.14;S32,rm|M142.86 142.86L108.92 108.92;S32,rm|M176 256a80 80 0 1 0 160 0a80 80 0 1 0 -160 0Z";
                }
                return null;
            case 114581:
                if (str.equals("tab")) {
                    return "512,512,0;S32,br|M96 64h320a48 48 0 0 1 48 48v288a48 48 0 0 1 -48 48h-320a48 48 0 0 1 -48 -48v-288a48 48 0 0 1 48 -48Z;F0,bm|M397.82,64H114.18C77.69,64,48,94.15,48,131.2V176H64c0-16,16-32,32-32H416c16,0,32,16,32,32h16V131.2C464,94.15,434.31,64,397.82,64Z";
                }
                return null;
            case 119839:
                if (str.equals("you")) {
                    return "512,512,0;F0,bm|M258.9,48C141.92,46.42,46.42,141.92,48,258.9,49.56,371.09,140.91,462.44,253.1,464c117,1.6,212.48-93.9,210.88-210.88C462.44,140.91,371.09,49.56,258.9,48ZM385.32,375.25a4,4,0,0,1-6.14-.32,124.27,124.27,0,0,0-32.35-29.59C321.37,329,289.11,320,256,320s-65.37,9-90.83,25.34a124.24,124.24,0,0,0-32.35,29.58,4,4,0,0,1-6.14.32A175.32,175.32,0,0,1,80,259C78.37,161.69,158.22,80.24,255.57,80S432,158.81,432,256A175.32,175.32,0,0,1,385.32,375.25Z;F0,bm|M256,144c-19.72,0-37.55,7.39-50.22,20.82s-19,32-17.57,51.93C191.11,256,221.52,288,256,288s64.83-32,67.79-71.24c1.48-19.74-4.8-38.14-17.68-51.82C293.39,151.44,275.59,144,256,144Z";
                }
                return null;
            case 3000946:
                if (str.equals("apps")) {
                    return "512,512,0;S32,bm|M104 64h0a40 40 0 0 1 40 40v0a40 40 0 0 1 -40 40h0a40 40 0 0 1 -40 -40v0a40 40 0 0 1 40 -40Z;S32,bm|M256 64h0a40 40 0 0 1 40 40v0a40 40 0 0 1 -40 40h0a40 40 0 0 1 -40 -40v0a40 40 0 0 1 40 -40Z;S32,bm|M408 64h0a40 40 0 0 1 40 40v0a40 40 0 0 1 -40 40h0a40 40 0 0 1 -40 -40v0a40 40 0 0 1 40 -40Z;S32,bm|M104 216h0a40 40 0 0 1 40 40v0a40 40 0 0 1 -40 40h0a40 40 0 0 1 -40 -40v0a40 40 0 0 1 40 -40Z;S32,bm|M256 216h0a40 40 0 0 1 40 40v0a40 40 0 0 1 -40 40h0a40 40 0 0 1 -40 -40v0a40 40 0 0 1 40 -40Z;S32,bm|M408 216h0a40 40 0 0 1 40 40v0a40 40 0 0 1 -40 40h0a40 40 0 0 1 -40 -40v0a40 40 0 0 1 40 -40Z;S32,bm|M104 368h0a40 40 0 0 1 40 40v0a40 40 0 0 1 -40 40h0a40 40 0 0 1 -40 -40v0a40 40 0 0 1 40 -40Z;S32,bm|M256 368h0a40 40 0 0 1 40 40v0a40 40 0 0 1 -40 40h0a40 40 0 0 1 -40 -40v0a40 40 0 0 1 40 -40Z;S32,bm|M408 368h0a40 40 0 0 1 40 40v0a40 40 0 0 1 -40 40h0a40 40 0 0 1 -40 -40v0a40 40 0 0 1 40 -40Z";
                }
                return null;
            case 3015911:
                if (str.equals("back")) {
                    return "512,512,0;S48,rr|M328 112L184 256L328 400";
                }
                return null;
            case 3020035:
                if (str.equals("bell")) {
                    return "512,512,0;S32,rr|M427.68,351.43C402,320,383.87,304,383.87,217.35,383.87,138,343.35,109.73,310,96c-4.43-1.82-8.6-6-9.95-10.55C294.2,65.54,277.8,48,256,48S217.79,65.55,212,85.47c-1.35,4.6-5.52,8.71-9.95,10.53-33.39,13.75-73.87,41.92-73.87,121.35C128.13,304,110,320,84.32,351.43,73.68,364.45,83,384,101.61,384H410.49C429,384,438.26,364.39,427.68,351.43Z;S32,rr|M320,384v16a64,64,0,0,1-128,0V384";
                }
                return null;
            case 3029653:
                if (str.equals("bolt")) {
                    return "512,512,0;S32,rr|M315.27,33,96,304H224L192.49,477.23a2.36,2.36,0,0,0,2.33,2.77h0a2.36,2.36,0,0,0,1.89-.95L416,208H288L319.66,34.75A2.45,2.45,0,0,0,317.22,32h0A2.42,2.42,0,0,0,315.27,33Z";
                }
                return null;
            case 3046207:
                if (str.equals("cast")) {
                    return "512,512,0;S32,br|M64.14 96h383.72a32.14 32.14 0 0 1 32.14 32.14v207.72a32.14 32.14 0 0 1 -32.14 32.14h-383.72a32.14 32.14 0 0 1 -32.14 -32.14v-207.72a32.14 32.14 0 0 1 32.14 -32.14Z;B32,rm|M128 416L384 416";
                }
                return null;
            case 3059573:
                if (str.equals("copy")) {
                    return "512,512,0;S32,br|M185 128h222a57 57 0 0 1 57 57v222a57 57 0 0 1 -57 57h-222a57 57 0 0 1 -57 -57v-222a57 57 0 0 1 57 -57Z;S32,rr|M383.5,128l.5-24a56.16,56.16,0,0,0-56-56H112a64.19,64.19,0,0,0-64,64V328a56.16,56.16,0,0,0,56,56h24";
                }
                return null;
            case 3062416:
                if (str.equals("crop")) {
                    return "512,512,0;S32,rr|M144,48V320a48,48,0,0,0,48,48H464;S32,rr|M368,304V192a48,48,0,0,0-48-48H208;S32,rr|M368 368L368 464;S32,rr|M144 144L48 144";
                }
                return null;
            case 3088947:
                if (str.equals("dock")) {
                    return "512,512,0;S32,br|M96 64h320a48 48 0 0 1 48 48v288a48 48 0 0 1 -48 48h-320a48 48 0 0 1 -48 -48v-288a48 48 0 0 1 48 -48Z;F0,bm|M397.82,64H114.18C77.69,64,48,94.15,48,131.2V176H64c0-16,16-32,32-32H416c16,0,32,16,32,32h16V131.2C464,94.15,434.31,64,397.82,64Z";
                }
                return null;
            case 3091764:
                if (str.equals("drag")) {
                    return "512,512,0;S32,rr|M96 256L416 256;S32,rr|M96 176L416 176;S32,rr|M96 336L416 336";
                }
                return null;
            case 3148879:
                if (str.equals("font")) {
                    return "512,512,0;S32,rr|M32 415.5L152 95.5L272 415.5;S32,rr|M230 303.5L74 303.5;S32,rr|M326,239.5c12.19-28.69,41-48,74-48h0c46,0,80,32,80,80v144;S32,rr|M320,358.5c0,36,26.86,58,60,58,54,0,100-27,100-106v-15c-20,0-58,1-92,5C355.23,304.36,320,319.5,320,358.5Z";
                }
                return null;
            case 3181382:
                if (str.equals("grid")) {
                    return "512,512,0;S32,rr|M68 48h136a20 20 0 0 1 20 20v136a20 20 0 0 1 -20 20h-136a20 20 0 0 1 -20 -20v-136a20 20 0 0 1 20 -20Z;S32,rr|M308 48h136a20 20 0 0 1 20 20v136a20 20 0 0 1 -20 20h-136a20 20 0 0 1 -20 -20v-136a20 20 0 0 1 20 -20Z;S32,rr|M68 288h136a20 20 0 0 1 20 20v136a20 20 0 0 1 -20 20h-136a20 20 0 0 1 -20 -20v-136a20 20 0 0 1 20 -20Z;S32,rr|M308 288h136a20 20 0 0 1 20 20v136a20 20 0 0 1 -20 20h-136a20 20 0 0 1 -20 -20v-136a20 20 0 0 1 20 -20Z";
                }
                return null;
            case 3194991:
                if (str.equals("hand")) {
                    return "512,512,0;S32,rr|M80,320V144a32,32,0,0,1,32-32h0a32,32,0,0,1,32,32V256;S32,rr|M144,256V80a32,32,0,0,1,32-32h0a32,32,0,0,1,32,32V240;S32,rr|M272,241V96a32,32,0,0,1,32-32h0a32,32,0,0,1,32,32V320;S32,rr|M208,240V48a32,32,0,0,1,32-32h0a32,32,0,0,1,32,32V240;S32,rr|M80,320c0,117.4,64,176,152,176s123.71-39.6,144-88l52.71-144c6.66-18.05,3.64-34.79-11.87-43.6h0c-15.52-8.82-35.91-4.28-44.31,11.68L336,320";
                }
                return null;
            case 3208415:
                if (str.equals("home")) {
                    return "512,512,0;S32,rr|M80,212V448a16,16,0,0,0,16,16h96V328a24,24,0,0,1,24-24h80a24,24,0,0,1,24,24V464h96a16,16,0,0,0,16-16V212;S32,rr|M480,256,266.89,52c-5-5.28-16.69-5.34-21.78,0L32,256;S32,rr|M400 179L400 64L352 64L352 133";
                }
                return null;
            case 3237038:
                if (str.equals("info")) {
                    return "512,512,0;S32,bm|M248,64C146.39,64,64,146.39,64,248s82.39,184,184,184,184-82.39,184-184S349.61,64,248,64Z;S32,rr|M220 220L252 220L252 336;S32,rm|M208 340L296 340;F0,bm|M248,130a26,26,0,1,0,26,26A26,26,0,0,0,248,130Z";
                }
                return null;
            case 3321850:
                if (str.equals("link")) {
                    return "512,512,0;S36,rr|M208,352H144a96,96,0,0,1,0-192h64;S36,rr|M304,160h64a96,96,0,0,1,0,192H304;S36,rr|M163.29 256L350.71 256";
                }
                return null;
            case 3322014:
                if (str.equals("list")) {
                    return "512,512,0;S32,rr|M160 144L448 144;S32,rr|M160 256L448 256;S32,rr|M160 368L448 368;S32,rr|M64 144a16 16 0 1 0 32 0a16 16 0 1 0 -32 0Z;S32,rr|M64 256a16 16 0 1 0 32 0a16 16 0 1 0 -32 0Z;S32,rr|M64 368a16 16 0 1 0 32 0a16 16 0 1 0 -32 0Z";
                }
                return null;
            case 3327275:
                if (str.equals("lock")) {
                    return "512,512,0;S32,rr|M336,208V113a80,80,0,0,0-160,0v95;S32,rr|M144 208h224a48 48 0 0 1 48 48v176a48 48 0 0 1 -48 48h-224a48 48 0 0 1 -48 -48v-176a48 48 0 0 1 48 -48Z";
                }
                return null;
            case 3357441:
                if (str.equals("moon")) {
                    return "512,512,0;S32,rr|M160,136c0-30.62,4.51-61.61,16-88C99.57,81.27,48,159.32,48,248c0,119.29,96.71,216,216,216,88.68,0,166.73-51.57,200-128-26.39,11.49-57.38,16-88,16C256.71,352,160,255.29,160,136Z";
                }
                return null;
            case 3357525:
                if (str.equals("more")) {
                    return "512,512,0;F0,bm|M208 256a48 48 0 1 0 96 0a48 48 0 1 0 -96 0Z;F0,bm|M208 416a48 48 0 1 0 96 0a48 48 0 1 0 -96 0Z;F0,bm|M208 96a48 48 0 1 0 96 0a48 48 0 1 0 -96 0Z";
                }
                return null;
            case 3377907:
                if (str.equals("next")) {
                    return "512,512,0;F0,bm|M400,64a16,16,0,0,0-16,16V216.43L151.23,77.11a35.13,35.13,0,0,0-35.77-.44C103.46,83.47,96,96.63,96,111V401c0,14.37,7.46,27.53,19.46,34.33a35.14,35.14,0,0,0,35.77-.45L384,295.57V432a16,16,0,0,0,32,0V80A16,16,0,0,0,400,64Z";
                }
                return null;
            case 3443508:
                if (str.equals("play")) {
                    return "512,512,0;F0,bm|M133,440a35.37,35.37,0,0,1-17.5-4.67c-12-6.8-19.46-20-19.46-34.33V111c0-14.37,7.46-27.53,19.46-34.33a35.13,35.13,0,0,1,35.77.45L399.12,225.48a36,36,0,0,1,0,61L151.23,434.88A35.5,35.5,0,0,1,133,440Z";
                }
                return null;
            case 3522941:
                if (str.equals("save")) {
                    return "512,512,0;S32,rr|M380.93,57.37A32,32,0,0,0,358.3,48H94.22A46.21,46.21,0,0,0,48,94.22V417.78A46.21,46.21,0,0,0,94.22,464H417.78A46.36,46.36,0,0,0,464,417.78V153.7a32,32,0,0,0-9.37-22.63ZM256,416a64,64,0,1,1,64-64A63.92,63.92,0,0,1,256,416Zm48-224H112a16,16,0,0,1-16-16V112a16,16,0,0,1,16-16H304a16,16,0,0,1,16,16v64A16,16,0,0,1,304,192Z";
                }
                return null;
            case 3526536:
                if (str.equals("send")) {
                    return "512,512,0;S32,rr|M53.12,199.94l400-151.39a8,8,0,0,1,10.33,10.33l-151.39,400a8,8,0,0,1-15-.34L229.66,292.45a16,16,0,0,0-10.11-10.11L53.46,215A8,8,0,0,1,53.12,199.94Z;S32,rr|M460 52L227 285";
                }
                return null;
            case 3540562:
                if (str.equals("star")) {
                    return "512,512,0;S32,br|M480,208H308L256,48,204,208H32l140,96L118,464,256,364,394,464,340,304Z";
                }
                return null;
            case 3599307:
                if (str.equals("user")) {
                    return "512,512,0;S32,rr|M344,144c-3.92,52.87-44,96-88,96s-84.15-43.12-88-96c-4-55,35-96,88-96S348,90,344,144Z;S32,bm|M256,304c-87,0-175.3,48-191.64,138.6C62.39,453.52,68.57,464,80,464H432c11.44,0,17.62-10.48,15.65-21.4C431.3,352,343,304,256,304Z";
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
                    return "512,512,0;S32,rr|M416 128L192 384L96 288";
                }
                return null;
            case 94756344:
                if (str.equals("close")) {
                    return "512,512,0;S32,rr|M368 368L144 144;S32,rr|M368 144L144 368";
                }
                return null;
            case 97513267:
                if (str.equals("flame")) {
                    return "512,512,0;S32,rr|M112,320c0-93,124-165,96-272,66,0,192,96,192,272a144,144,0,0,1-288,0Z;S32,rr|M320,368c0,57.71-32,80-64,80s-64-22.29-64-80,40-86,32-128C266,240,320,310.29,320,368Z";
                }
                return null;
            case 98449901:
                if (str.equals("globe")) {
                    return "512,512,0;S32,bm|M256,48C141.13,48,48,141.13,48,256s93.13,208,208,208,208-93.13,208-208S370.87,48,256,48Z;S32,bm|M256,48c-58.07,0-112.67,93.13-112.67,208S197.93,464,256,464s112.67-93.13,112.67-208S314.07,48,256,48Z;S32,rr|M117.33,117.33c38.24,27.15,86.38,43.34,138.67,43.34s100.43-16.19,138.67-43.34;S32,rr|M394.67,394.67c-38.24-27.15-86.38-43.34-138.67-43.34s-100.43,16.19-138.67,43.34;S32,bm|M256 48L256 464;S32,bm|M464 256L48 256";
                }
                return null;
            case 99151942:
                if (str.equals("heart")) {
                    return "512,512,0;S32,rr|M352.92,80C288,80,256,144,256,144s-32-64-96.92-64C106.32,80,64.54,124.14,64,176.81c-1.1,109.33,86.73,187.08,183,252.42a16,16,0,0,0,18,0c96.26-65.34,184.09-143.09,183-252.42C447.46,124.14,405.68,80,352.92,80Z";
                }
                return null;
            case 100313435:
                if (str.equals("image")) {
                    return "512,512,0;S32,br|M96 80h320a48 48 0 0 1 48 48v256a48 48 0 0 1 -48 48h-320a48 48 0 0 1 -48 -48v-256a48 48 0 0 1 48 -48Z;S32,bm|M304 176a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;S32,rr|M304,335.79,213.34,245.3A32,32,0,0,0,169.47,244L48,352;S32,rr|M224,432,347.34,308.66a32,32,0,0,1,43.11-2L464,368";
                }
                return null;
            case 104263205:
                if (str.equals("music")) {
                    return "512,512,0;S32,rr|M192,218v-6c0-14.84,10-27,24.24-30.59l174.59-46.68A20,20,0,0,1,416,154V176;S32,rr|M416,295.94v80c0,13.91-8.93,25.59-22,30l-22,8c-25.9,8.72-52-10.42-52-38h0a33.37,33.37,0,0,1,23-32l51-18.15c13.07-4.4,22-15.94,22-29.85V58a10,10,0,0,0-12.6-9.61L204,102a16.48,16.48,0,0,0-12,16v226c0,13.91-8.93,25.6-22,30l-52,18c-13.88,4.68-22,17.22-22,32h0c0,27.58,26.52,46.55,52,38l22-8c13.07-4.4,22-16.08,22-30v-80";
                }
                return null;
            case 106440182:
                if (str.equals("pause")) {
                    return "512,512,0;F0,bm|M208,432H160a16,16,0,0,1-16-16V96a16,16,0,0,1,16-16h48a16,16,0,0,1,16,16V416A16,16,0,0,1,208,432Z;F0,bm|M352,432H304a16,16,0,0,1-16-16V96a16,16,0,0,1,16-16h48a16,16,0,0,1,16,16V416A16,16,0,0,1,352,432Z";
                }
                return null;
            case 106642798:
                if (str.equals("phone")) {
                    return "512,512,0;S32,rr|M176 16h160a48 48 0 0 1 48 48v384a48 48 0 0 1 -48 48h-160a48 48 0 0 1 -48 -48v-384a48 48 0 0 1 48 -48Z;S32,rr|M176,16h24a8,8,0,0,1,8,8h0a16,16,0,0,0,16,16h64a16,16,0,0,0,16-16h0a8,8,0,0,1,8-8h24";
                }
                return null;
            case 107944209:
                if (str.equals("queue")) {
                    return "512,512,0;S32,rr|M160 144L448 144;S32,rr|M160 256L448 256;S32,rr|M160 368L448 368;S32,rr|M64 144a16 16 0 1 0 32 0a16 16 0 1 0 -32 0Z;S32,rr|M64 256a16 16 0 1 0 32 0a16 16 0 1 0 -32 0Z;S32,rr|M64 368a16 16 0 1 0 32 0a16 16 0 1 0 -32 0Z";
                }
                return null;
            case 108270587:
                if (str.equals("radio")) {
                    return "512,512,0;F0,bm|M224 256.02a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;S32,rr|M184.25,192.25a96,96,0,0,0,0,127.52;S32,rr|M327.77,319.77a96,96,0,0,0,0-127.52;S32,rr|M133.28,141.28a168,168,0,0,0,0,229.44;S32,rr|M378.72,370.72a168,168,0,0,0,0-229.44;S32,rr|M435,416a240.34,240.34,0,0,0,0-320;S32,rr|M77,96a240.34,240.34,0,0,0,0,320";
                }
                return null;
            case 109250890:
                if (str.equals("scale")) {
                    return "512,512,0;S32,rr|M304 96L416 96L416 208;S32,rr|M405.77 106.2L111.98 400.02;S32,rr|M208 416L96 416L96 304";
                }
                return null;
            case 109400031:
                if (str.equals("share")) {
                    return "512,512,0;S32,rr|M80 256a48 48 0 1 0 96 0a48 48 0 1 0 -96 0Z;S32,rr|M336 112a48 48 0 1 0 96 0a48 48 0 1 0 -96 0Z;S32,rr|M336 400a48 48 0 1 0 96 0a48 48 0 1 0 -96 0Z;S32,rr|M169.83 279.53L342.17 376.47;S32,rr|M342.17 135.53L169.83 232.47";
                }
                return null;
            case 109641799:
                if (str.equals("speed")) {
                    return "512,512,0;F0,bm|M326.1,231.9l-47.5,75.5a31,31,0,0,1-7,7,30.11,30.11,0,0,1-35-49l75.5-47.5a10.23,10.23,0,0,1,11.7,0A10.06,10.06,0,0,1,326.1,231.9Z;S32,rr|M256,64C132.3,64,32,164.2,32,287.9A223.18,223.18,0,0,0,88.3,436.4c1.1,1.2,2.1,2.4,3.2,3.5a25.19,25.19,0,0,0,37.1-.1,173.13,173.13,0,0,1,254.8,0,25.19,25.19,0,0,0,37.1.1l3.2-3.5A223.18,223.18,0,0,0,480,287.9C480,164.2,379.7,64,256,64Z;S32,rm|M256 128L256 160;S32,rm|M416 288L384 288;S32,rm|M128 288L96 288;S32,rm|M165.49 197.49L142.86 174.86;S32,rm|M346.51 197.49L369.14 174.86";
                }
                return null;
            case 109854522:
                if (str.equals("swipe")) {
                    return "512,512,0;S32,rr|M304 48L416 160L304 272;S32,rr|M398.87 160L96 160;S32,rr|M208 464L96 352L208 240;S32,rr|M114 352L416 352";
                }
                return null;
            case 110066619:
                if (str.equals("fullscreen")) {
                    return "512,512,0;S32,rr|M432 320L432 432L320 432;S32,rr|M421.8 421.77L304 304;S32,rr|M80 192L80 80L192 80;S32,rr|M90.2 90.23L208 208;S32,rr|M320 80L432 80L432 192;S32,rr|M421.77 90.2L304 208;S32,rr|M192 432L80 432L80 320;S32,rr|M90.23 421.8L208 304";
                }
                return null;
            case 110364485:
                if (str.equals("timer")) {
                    return "512,512,0;S32,rr|M112.91,128A191.85,191.85,0,0,0,64,254c-1.18,106.35,85.65,193.8,192,194,106.2.2,192-85.83,192-192,0-104.54-83.55-189.61-187.5-192A4.36,4.36,0,0,0,256,68.37V152;F0,bm|M233.38,278.63l-79-113a8.13,8.13,0,0,1,11.32-11.32l113,79a32.5,32.5,0,0,1-37.25,53.26A33.21,33.21,0,0,1,233.38,278.63Z";
                }
                return null;
            case 110621496:
                if (str.equals("trash")) {
                    return "512,512,0;S32,rr|M112,112l20,320c.95,18.49,14.4,32,32,32H348c17.67,0,30.87-13.51,32-32l20-320;B32,rm|M80 112L432 112;S32,rr|M192,112V72h0a23.93,23.93,0,0,1,24-24h80a23.93,23.93,0,0,1,24,24h0v40;S32,rr|M256 176L256 400;S32,rr|M184 176L192 400;S32,rr|M328 176L320 400";
                }
                return null;
            case 112202875:
                if (str.equals("video")) {
                    return "512,512,0;S32,rr|M374.79,308.78,457.5,367A16,16,0,0,0,480,352.38V159.62A16,16,0,0,0,457.5,145l-82.71,58.22A16,16,0,0,0,368,216.3v79.4A16,16,0,0,0,374.79,308.78Z;S32,bm|M268,384H84a52.15,52.15,0,0,1-52-52V180a52.15,52.15,0,0,1,52-52H268.48A51.68,51.68,0,0,1,320,179.52V332A52.15,52.15,0,0,1,268,384Z";
                }
                return null;
            case 166208699:
                if (str.equals("library")) {
                    return "512,512,0;S32,br|M48 96h32a16 16 0 0 1 16 16v336a16 16 0 0 1 -16 16h-32a16 16 0 0 1 -16 -16v-336a16 16 0 0 1 16 -16Z;S32,rr|M112 224L240 224;S32,rr|M112 400L240 400;S32,br|M128 160h96a16 16 0 0 1 16 16v272a16 16 0 0 1 -16 16h-96a16 16 0 0 1 -16 -16v-272a16 16 0 0 1 16 -16Z;S32,br|M272 48h64a16 16 0 0 1 16 16v384a16 16 0 0 1 -16 16h-64a16 16 0 0 1 -16 -16v-384a16 16 0 0 1 16 -16Z;S32,br|M422.46,96.11l-40.4,4.25c-11.12,1.17-19.18,11.57-17.93,23.1l34.92,321.59c1.26,11.53,11.37,20,22.49,18.84l40.4-4.25c11.12-1.17,19.18-11.57,17.93-23.1L445,115C443.69,103.42,433.58,94.94,422.46,96.11Z";
                }
                return null;
            case 370591058:
                if (str.equals("more_horiz")) {
                    return "512,512,0;F0,bm|M208 256a48 48 0 1 0 96 0a48 48 0 1 0 -96 0Z;F0,bm|M368 256a48 48 0 1 0 96 0a48 48 0 1 0 -96 0Z;F0,bm|M48 256a48 48 0 1 0 96 0a48 48 0 1 0 -96 0Z";
                }
                return null;
            case 389014048:
                if (str.equals("open_external")) {
                    return "512,512,0;S32,rr|M384,224V408a40,40,0,0,1-40,40H104a40,40,0,0,1-40-40V168a40,40,0,0,1,40-40H271.48;S32,rr|M336 64L448 64L448 176;S32,rr|M224 288L440 72";
                }
                return null;
            case 576257062:
                if (str.equals("chevron_down")) {
                    return "512,512,0;S48,rr|M112 184L256 328L400 184";
                }
                return null;
            case 580513972:
                if (str.equals("playlist_add")) {
                    return "512,512,0;S32,bm|M448,256c0-106-86-192-192-192S64,150,64,256s86,192,192,192S448,362,448,256Z;S32,rr|M256 176L256 336;S32,rr|M336 256L176 256";
                }
                return null;
            case 696834840:
                if (str.equals("chevron_right")) {
                    return "512,512,0;S48,rr|M184 112L328 256L184 400";
                }
                return null;
            case 828979790:
                if (str.equals("seek_back")) {
                    return "512,512,0;S32,bm|M480,145.52v221c0,13.28-13,21.72-23.63,15.35L267.5,268.8c-9.24-5.53-9.24-20.07,0-25.6l188.87-113C467,123.8,480,132.24,480,145.52Z;S32,bm|M251.43,145.52v221c0,13.28-13,21.72-23.63,15.35L38.93,268.8c-9.24-5.53-9.24-20.07,0-25.6l188.87-113C238.44,123.8,251.43,132.24,251.43,145.52Z";
                }
                return null;
            case 843529938:
                if (str.equals("equalizer")) {
                    return "512,512,0;S32,rr|M368 128L448 128;S32,rr|M64 128L304 128;S32,rr|M368 384L448 384;S32,rr|M64 384L304 384;S32,rr|M208 256L448 256;S32,rr|M64 256L144 256;S32,rr|M304 128a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;S32,rr|M144 256a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z;S32,rr|M304 384a32 32 0 1 0 64 0a32 32 0 1 0 -64 0Z";
                }
                return null;
            case 926934164:
                if (str.equals("history")) {
                    return "512,512,0;S32,bm|M256,64C150,64,64,150,64,256s86,192,192,192,192-86,192-192S362,64,256,64Z;S32,rr|M256 128L256 272L352 272";
                }
                return null;
            case 1124446108:
                if (str.equals("warning")) {
                    return "512,512,0;S32,rr|M85.57,446.25H426.43a32,32,0,0,0,28.17-47.17L284.18,82.58c-12.09-22.44-44.27-22.44-56.36,0L57.4,399.08A32,32,0,0,0,85.57,446.25Z;S32,rr|M250.26,195.39l5.74,122,5.73-121.95a5.74,5.74,0,0,0-5.79-6h0A5.74,5.74,0,0,0,250.26,195.39Z;F0,bm|M256,397.25a20,20,0,1,1,20-20A20,20,0,0,1,256,397.25Z";
                }
                return null;
            case 1159906754:
                if (str.equals("repeat_one")) {
                    return "512,512,0;S32,rr|M320 120L368 168L320 216;S32,rr|M352,168H144a80.24,80.24,0,0,0-80,80v16;S32,rr|M192 392L144 344L192 296;S32,rr|M160,344H368a80.24,80.24,0,0,0,80-80V248";
                }
                return null;
            case 1427818632:
                if (str.equals("download")) {
                    return "512,512,0;S32,rr|M336,176h40a40,40,0,0,1,40,40V424a40,40,0,0,1-40,40H136a40,40,0,0,1-40-40V216a40,40,0,0,1,40-40h40;S32,rr|M176 272L256 352L336 272;S32,rr|M256 48L256 336";
                }
                return null;
            case 1434631203:
                if (str.equals("settings")) {
                    return "512,512,0;S32,rr|M262.29,192.31a64,64,0,1,0,57.4,57.4A64.13,64.13,0,0,0,262.29,192.31ZM416.39,256a154.34,154.34,0,0,1-1.53,20.79l45.21,35.46A10.81,10.81,0,0,1,462.52,326l-42.77,74a10.81,10.81,0,0,1-13.14,4.59l-44.9-18.08a16.11,16.11,0,0,0-15.17,1.75A164.48,164.48,0,0,1,325,400.8a15.94,15.94,0,0,0-8.82,12.14l-6.73,47.89A11.08,11.08,0,0,1,298.77,470H213.23a11.11,11.11,0,0,1-10.69-8.87l-6.72-47.82a16.07,16.07,0,0,0-9-12.22,155.3,155.3,0,0,1-21.46-12.57,16,16,0,0,0-15.11-1.71l-44.89,18.07a10.81,10.81,0,0,1-13.14-4.58l-42.77-74a10.8,10.8,0,0,1,2.45-13.75l38.21-30a16.05,16.05,0,0,0,6-14.08c-.36-4.17-.58-8.33-.58-12.5s.21-8.27.58-12.35a16,16,0,0,0-6.07-13.94l-38.19-30A10.81,10.81,0,0,1,49.48,186l42.77-74a10.81,10.81,0,0,1,13.14-4.59l44.9,18.08a16.11,16.11,0,0,0,15.17-1.75A164.48,164.48,0,0,1,187,111.2a15.94,15.94,0,0,0,8.82-12.14l6.73-47.89A11.08,11.08,0,0,1,213.23,42h85.54a11.11,11.11,0,0,1,10.69,8.87l6.72,47.82a16.07,16.07,0,0,0,9,12.22,155.3,155.3,0,0,1,21.46,12.57,16,16,0,0,0,15.11,1.71l44.89-18.07a10.81,10.81,0,0,1,13.14,4.58l42.77,74a10.8,10.8,0,0,1-2.45,13.75l-38.21,30a16.05,16.05,0,0,0-6.05,14.08C416.17,247.67,416.39,251.83,416.39,256Z";
                }
                return null;
            case 1925732556:
                if (str.equals("droplet")) {
                    return "512,512,0;S32,bm|M400,320c0,88.37-55.63,144-144,144S112,408.37,112,320c0-94.83,103.23-222.85,134.89-259.88a12,12,0,0,1,18.23,0C296.77,97.15,400,225.17,400,320Z;S32,rr|M344,328a72,72,0,0,1-72,72";
                }
                return null;
            case 1968882350:
                if (str.equals("bluetooth")) {
                    return "512,512,0;S32,rr|M144 352L368 160L256 48L256 464L368 352L144 160";
                }
                return null;
            case 2039141159:
                if (str.equals("downloaded")) {
                    return "512,512,0;S32,bm|M448,256c0-106-86-192-192-192S64,150,64,256s86,192,192,192S448,362,448,256Z;S32,rr|M352 176L217.6 336L160 272";
                }
                return null;
            case 2061493789:
                if (str.equals("sparkles")) {
                    return "512,512,0;S32,rr|M259.92,262.91,216.4,149.77a9,9,0,0,0-16.8,0L156.08,262.91a9,9,0,0,1-5.17,5.17L37.77,311.6a9,9,0,0,0,0,16.8l113.14,43.52a9,9,0,0,1,5.17,5.17L199.6,490.23a9,9,0,0,0,16.8,0l43.52-113.14a9,9,0,0,1,5.17-5.17L378.23,328.4a9,9,0,0,0,0-16.8L265.09,268.08A9,9,0,0,1,259.92,262.91Z;S32,rr|M108 68L88 16L68 68L16 88L68 108L88 160L108 108L160 88L108 68Z;S32,rr|M426.67 117.33L400 48L373.33 117.33L304 144L373.33 170.67L400 240L426.67 170.67L496 144L426.67 117.33Z";
                }
                return null;
            case 2072332025:
                if (str.equals("shuffle")) {
                    return "512,512,0;S32,rr|M400 304L448 352L400 400;S32,rr|M400 112L448 160L400 208;S32,rr|M64,352h85.19a80,80,0,0,0,66.56-35.62L256,256;S32,rr|M64,160h85.19a80,80,0,0,1,66.56,35.62l80.5,120.76A80,80,0,0,0,362.81,352H416;S32,rr|M416,160H362.81a80,80,0,0,0-66.56,35.62L288,208";
                }
                return null;
            default:
                return null;
        }
    }

    public static final al7 R(x75 x75Var) {
        Object objZ = x75Var.Z();
        if (objZ instanceof al7) {
            return (al7) objZ;
        }
        return null;
    }

    public static final hl3 S() {
        hl3 hl3Var = h;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(12.0f, 17.27f, 4.15f, 2.51f);
        w86VarE.e(0.76f, 0.46f, 1.69f, -0.22f, 1.49f, -1.08f);
        w86VarE.i(-1.1f, -4.72f);
        w86VarE.i(3.67f, -3.18f);
        w86VarE.e(0.67f, -0.58f, 0.31f, -1.68f, -0.57f, -1.75f);
        w86VarE.i(-4.83f, -0.41f);
        w86VarE.i(-1.89f, -4.46f);
        w86VarE.e(-0.34f, -0.81f, -1.5f, -0.81f, -1.84f, 0.0f);
        w86VarE.h(9.19f, 8.63f);
        w86VarE.h(4.36f, 9.04f);
        w86VarE.e(-0.88f, 0.07f, -1.24f, 1.17f, -0.57f, 1.75f);
        w86VarE.i(3.67f, 3.18f);
        w86VarE.i(-1.1f, 4.72f);
        w86VarE.e(-0.2f, 0.86f, 0.73f, 1.54f, 1.49f, 1.08f);
        w86VarE.h(12.0f, 17.27f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        h = hl3VarD;
        return hl3VarD;
    }

    public static final float T(al7 al7Var) {
        if (al7Var != null) {
            return al7Var.a;
        }
        return 0.0f;
    }

    public static final void U(zq5 zq5Var) {
        zq5Var.setValue(dj9.a);
    }

    public static List V(String str) {
        Object tg7Var;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int iMax = 0;
        while (true) {
            int iC0 = rp8.c0(str, "eyJ", iMax, false, 4);
            if (iC0 < 0) {
                return i81.s1(linkedHashSet);
            }
            int i = 0;
            int i2 = iC0;
            while (i2 < str.length()) {
                char cCharAt = str.charAt(i2);
                if (cCharAt != '.') {
                    if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '-' && cCharAt != '_') {
                        break;
                    }
                } else {
                    i++;
                }
                i2++;
            }
            String strSubstring = str.substring(iC0, i2);
            if (i == 2 && strSubstring.length() > 100) {
                try {
                    String str2 = (String) rp8.r0(strSubstring, new char[]{'.'}).get(1);
                    byte[] bArrDecode = Base64.getUrlDecoder().decode(str2 + zp8.J((4 - (str2.length() % 4)) % 4, "="));
                    bArrDecode.getClass();
                    tg7Var = new String(bArrDecode, cx0.a);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                String str3 = (String) tg7Var;
                if (str3 != null && rp8.R(str3, "\"iss\"", false)) {
                    linkedHashSet.add(strSubstring + "|" + str3);
                }
            }
            iMax = Math.max(i2, iC0 + 3);
        }
    }

    public static float W(float f2, float[] fArr, float[] fArr2) {
        float f3;
        float f4;
        float f5;
        float f6;
        float fAbs = Math.abs(f2);
        float fSignum = Math.signum(f2);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        int i2 = i - 1;
        if (i2 >= fArr.length - 1) {
            float f7 = fArr[fArr.length - 1];
            float f8 = fArr2[fArr.length - 1];
            if (f7 == 0.0f) {
                return 0.0f;
            }
            return (f8 / f7) * f2;
        }
        if (i2 == -1) {
            float f9 = fArr[0];
            f5 = fArr2[0];
            f6 = f9;
            f4 = 0.0f;
            f3 = 0.0f;
        } else {
            float f10 = fArr[i2];
            float f11 = fArr[i];
            f3 = fArr2[i2];
            f4 = f10;
            f5 = fArr2[i];
            f6 = f11;
        }
        return (((f5 - f3) * Math.max(0.0f, Math.min(1.0f, f4 == f6 ? 0.0f : (fAbs - f4) / (f6 - f4)))) + f3) * fSignum;
    }

    public static final tk7 X(m38 m38Var, String str) {
        m38Var.getClass();
        str.getClass();
        if (zp8.N(str, "VL", false)) {
            return new nk7(rp8.m0(str, "VL"));
        }
        if (zp8.N(str, "MPREb_", false)) {
            return new ik7(str);
        }
        if (zp8.N(str, "UC", false)) {
            return new jk7(str);
        }
        String str2 = m38Var.a;
        kj4 kj4Var = m38Var.c;
        return new qk7(str2, str, kj4Var != null ? kj4Var.b : null);
    }

    public static xd5 Y(List list) {
        if (list.size() == 1) {
            return new xd5(((lw6) list.get(0)).o);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((lw6) it.next()).o);
        }
        m81.t0(arrayList);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            Object next = it2.next();
            next.getClass();
            String str = (String) next;
            if (arrayList2.isEmpty() || !tt3.o0(i81.R0(arrayList2), str)) {
                arrayList2.add(str);
            }
        }
        return new xd5(arrayList2);
    }

    public static void Z(AuvalysApp auvalysApp, bq bqVar) {
        Context applicationContext = auvalysApp.getApplicationContext();
        l62 l62Var = l62.a;
        applicationContext.getClass();
        l62.b = bqVar;
        Context applicationContext2 = applicationContext.getApplicationContext();
        ek1 ek1Var = null;
        Application application = applicationContext2 instanceof Application ? (Application) applicationContext2 : null;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(new c62(applicationContext2));
        }
        ck1 ck1Var = bqVar.b;
        px1 px1Var = w32.a;
        mw1 mw1Var = mw1.Z;
        rr5.Y(ck1Var, mw1Var, null, new d62(applicationContext2, bqVar, ek1Var, (byte) 0), 2);
        qb8 qb8Var = qb8.a;
        qb8.i(applicationContext);
        rr5.Y(bqVar.b, mw1Var, null, new b50(bqVar, applicationContext, ek1Var, (byte) 3), 2);
        rr5.Y(bqVar.b, mw1Var, null, new u52(bqVar, applicationContext, ek1Var, (byte) 1), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012f  */
    /* JADX WARN: Type inference failed for: r17v1, types: [ge2] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(bq bqVar, h13 h13Var, boolean z, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i, int i2) {
        int i3;
        f13 f13Var3;
        f13 f13Var4;
        b33 b33Var;
        int i4;
        f13 f13Var5;
        Context context;
        Object objP;
        zh0 zh0Var;
        zq5 zq5Var;
        Object objP2;
        zq5 zq5Var2;
        Object objP3;
        boolean zI;
        int i5;
        Object cjVar;
        zh0 zh0Var2;
        boolean z2;
        Context context2;
        List list;
        boolean z3;
        g76 g76Var;
        f13 f13Var6;
        boolean z4;
        zq5 zq5Var3;
        int i6;
        zq5 zq5Var4;
        zh0 zh0Var3;
        int i7;
        Context context3;
        g76 g76Var2;
        Context context4;
        zq5 zq5Var5;
        f13 f13Var7;
        f13 f13Var8;
        String strH;
        zh0 zh0Var4;
        zq5 zq5Var6;
        f13 f13Var9;
        Object mv3Var;
        ?? r9;
        bq bqVar2 = bqVar;
        bqVar2.getClass();
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1704914406);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? b33Var2.g(bqVar2) : b33Var2.i(bqVar2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? b33Var2.g(h13Var) : b33Var2.i(h13Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var2.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            f13Var3 = f13Var;
            i3 |= b33Var2.i(f13Var3) ? 2048 : 1024;
        } else {
            f13Var3 = f13Var;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                f13Var4 = f13Var2;
                int i8 = b33Var2.i(f13Var4) ? 16384 : 8192;
                i3 |= i8;
            } else {
                f13Var4 = f13Var2;
            }
            i3 |= i8;
        } else {
            f13Var4 = f13Var2;
        }
        boolean z5 = true;
        if (b33Var2.S(i3 & 1, (i3 & 9363) != 9362)) {
            b33Var2.X();
            if ((i & 1) == 0 || b33Var2.B()) {
                if ((i2 & 16) != 0) {
                    i4 = i3 & (-57345);
                    f13Var5 = f13Var3;
                }
                b33Var2.r();
                context = (Context) b33Var2.k(ch.b);
                objP = b33Var2.P();
                zh0Var = kf1.a;
                ArrayList arrayList = null;
                r9 = 0;
                if (objP == zh0Var) {
                    objP = n62.N(null);
                    b33Var2.k0(objP);
                }
                zq5Var = (zq5) objP;
                objP2 = b33Var2.P();
                if (objP2 == zh0Var) {
                    objP2 = n62.N(null);
                    b33Var2.k0(objP2);
                }
                zq5Var2 = (zq5) objP2;
                objP3 = b33Var2.P();
                if (objP3 == zh0Var) {
                    objP3 = n62.N(Boolean.FALSE);
                    b33Var2.k0(objP3);
                }
                zq5 zq5Var7 = (zq5) objP3;
                zI = ((i4 & 112) != 32 || ((i4 & 64) != 0 && b33Var2.i(h13Var))) | b33Var2.i(context);
                Object objP4 = b33Var2.P();
                if (!zI || objP4 == zh0Var) {
                    i5 = i4;
                    zh0Var2 = zh0Var;
                    z2 = false;
                    cjVar = new cj(h13Var, context, zq5Var, r9 == true ? 1 : 0, (byte) 16);
                    context2 = context;
                    b33Var2.k0(cjVar);
                } else {
                    i5 = i4;
                    cjVar = objP4;
                    context2 = context;
                    zh0Var2 = zh0Var;
                    z2 = false;
                }
                mj7.W(b33Var2, (v13) cjVar, dj9.a);
                list = (List) zq5Var.getValue();
                if (list != null || list.isEmpty()) {
                    z3 = z2;
                    g76Var = (g76) zq5Var2.getValue();
                    ?? r17 = ge2.X;
                    if (g76Var != null || ((Boolean) zq5Var7.getValue()).booleanValue()) {
                        f13Var6 = f13Var5;
                        z4 = z2;
                        zq5Var3 = zq5Var;
                        i6 = 57344;
                        b33Var = b33Var2;
                        zq5Var4 = zq5Var2;
                        zh0Var3 = zh0Var2;
                        i7 = i5;
                        context3 = context2;
                        b33Var.b0(1180497608);
                        b33Var.q(z4);
                    } else {
                        b33Var2.b0(-2040171016);
                        if (z && z3) {
                            strH = um2.h(b33Var2, -2040168147, R.string.playlists_phone_songs_note, b33Var2, z2);
                        } else {
                            b33Var2.b0(1179351971);
                            b33Var2.q(z2);
                            strH = null;
                        }
                        List list2 = (List) zq5Var.getValue();
                        if (list2 != null) {
                            arrayList = new ArrayList(j81.r0(list2, 10));
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((xb8) it.next()).a);
                            }
                        }
                        if (arrayList == null) {
                            arrayList = r17;
                        }
                        int i9 = i5 & 14;
                        i6 = 57344;
                        boolean zI2 = b33Var2.i(context2) | ((i5 & 7168) == 2048 ? true : z2) | ((i9 == 4 || ((i5 & 8) != 0 && b33Var2.i(bqVar2))) ? true : z2) | (((((i5 & 57344) ^ 24576) <= 16384 || !b33Var2.g(f13Var5)) && (i5 & 24576) != 16384) ? z2 : true);
                        Object objP5 = b33Var2.P();
                        if (zI2) {
                            zh0Var4 = zh0Var2;
                        } else {
                            zh0Var4 = zh0Var2;
                            if (objP5 != zh0Var4) {
                                f13Var9 = f13Var5;
                                i7 = i5;
                                zh0Var3 = zh0Var4;
                                mv3Var = objP5;
                                zq5Var3 = zq5Var;
                                zq5Var6 = zq5Var2;
                            }
                            int i10 = 8 | i9 | (i7 & 896) | ((i7 << 9) & 3670016);
                            zq5Var4 = zq5Var6;
                            f13Var6 = f13Var9;
                            context3 = context2;
                            c(bqVar, null, z, strH, arrayList, (h13) mv3Var, f13Var, b33Var2, i10, 2);
                            bqVar2 = bqVar;
                            b33Var = b33Var2;
                            z4 = false;
                            b33Var.q(false);
                        }
                        f13Var9 = f13Var5;
                        f13 f13Var10 = f13Var3;
                        i7 = i5;
                        Context context5 = context2;
                        zq5Var6 = zq5Var2;
                        zh0Var3 = zh0Var4;
                        mv3Var = new mv3(context5, f13Var10, bqVar, f13Var9, zq5Var, zq5Var7, zq5Var6, (byte) 4);
                        context2 = context5;
                        zq5Var3 = zq5Var;
                        b33Var2.k0(mv3Var);
                        int i102 = 8 | i9 | (i7 & 896) | ((i7 << 9) & 3670016);
                        zq5Var4 = zq5Var6;
                        f13Var6 = f13Var9;
                        context3 = context2;
                        c(bqVar, null, z, strH, arrayList, (h13) mv3Var, f13Var, b33Var2, i102, 2);
                        bqVar2 = bqVar;
                        b33Var = b33Var2;
                        z4 = false;
                        b33Var.q(false);
                    }
                    g76Var2 = (g76) zq5Var4.getValue();
                    if (g76Var2 != null) {
                        b33Var.b0(1180548385);
                        b33Var.q(z4);
                        f13Var8 = f13Var6;
                    } else {
                        b33Var.b0(1180548386);
                        String str = (String) g76Var2.X;
                        Set set = (Set) g76Var2.Y;
                        List list3 = (List) zq5Var3.getValue();
                        List list4 = list3 == null ? r17 : list3;
                        String strI = un9.i(R.string.playlists_duplicates_title, b33Var);
                        Object objP6 = b33Var.P();
                        if (objP6 == zh0Var3) {
                            objP6 = new o56(zq5Var4, (byte) 15);
                            b33Var.k0(objP6);
                        }
                        f13 f13Var11 = (f13) objP6;
                        String strI2 = un9.i(R.string.playlists_add_anyway, b33Var);
                        boolean zI3 = (((i7 & 14) == 4 || ((i7 & 8) != 0 && b33Var.i(bqVar2))) ? true : z4) | b33Var.i(context3);
                        if ((((i7 & i6) ^ 24576) <= 16384 || !b33Var.g(f13Var6)) && (i7 & 24576) != 16384) {
                            z5 = z4;
                        }
                        boolean zG = zI3 | z5 | b33Var.g(str) | b33Var.i(list4);
                        Object objP7 = b33Var.P();
                        if (zG || objP7 == zh0Var3) {
                            f13 f13Var12 = f13Var6;
                            context4 = context3;
                            zq5 zq5Var8 = zq5Var4;
                            yj6 yj6Var = new yj6(str, list4, zq5Var8, bqVar2, f13Var12, context4, (byte) 0);
                            zq5Var5 = zq5Var8;
                            f13Var7 = f13Var12;
                            b33Var.k0(yj6Var);
                            objP7 = yj6Var;
                        } else {
                            f13Var7 = f13Var6;
                            context4 = context3;
                            zq5Var5 = zq5Var4;
                        }
                        f13 f13Var13 = f13Var7;
                        f13Var8 = f13Var13;
                        f(strI, f13Var11, strI2, false, (f13) objP7, un9.i(R.string.library_cancel, b33Var), false, false, false, null, rw.Y(-1375049703, new z80(set, list4, f13Var13, bqVar, context4, str, zq5Var5), b33Var), b33Var, 48, 1992);
                        b33Var.q(z4);
                    }
                    f13Var4 = f13Var8;
                } else {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (n72.I((xb8) it2.next())) {
                            z3 = true;
                            break;
                        }
                    }
                    z3 = z2;
                    g76Var = (g76) zq5Var2.getValue();
                    ?? r172 = ge2.X;
                    if (g76Var != null) {
                        f13Var6 = f13Var5;
                        z4 = z2;
                        zq5Var3 = zq5Var;
                        i6 = 57344;
                        b33Var = b33Var2;
                        zq5Var4 = zq5Var2;
                        zh0Var3 = zh0Var2;
                        i7 = i5;
                        context3 = context2;
                        b33Var.b0(1180497608);
                        b33Var.q(z4);
                        g76Var2 = (g76) zq5Var4.getValue();
                        if (g76Var2 != null) {
                        }
                        f13Var4 = f13Var8;
                    }
                }
            } else {
                b33Var2.V();
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
            }
            f13 f13Var14 = f13Var4;
            i4 = i3;
            f13Var5 = f13Var14;
            b33Var2.r();
            context = (Context) b33Var2.k(ch.b);
            objP = b33Var2.P();
            zh0Var = kf1.a;
            ArrayList arrayList2 = null;
            r9 = 0;
            if (objP == zh0Var) {
            }
            zq5Var = (zq5) objP;
            objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
            }
            zq5Var2 = (zq5) objP2;
            objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
            }
            zq5 zq5Var72 = (zq5) objP3;
            if ((i4 & 112) != 32) {
                zI = ((i4 & 112) != 32 || ((i4 & 64) != 0 && b33Var2.i(h13Var))) | b33Var2.i(context);
                Object objP42 = b33Var2.P();
                if (zI) {
                    i5 = i4;
                    zh0Var2 = zh0Var;
                    z2 = false;
                    cjVar = new cj(h13Var, context, zq5Var, r9 == true ? 1 : 0, (byte) 16);
                    context2 = context;
                    b33Var2.k0(cjVar);
                    mj7.W(b33Var2, (v13) cjVar, dj9.a);
                    list = (List) zq5Var.getValue();
                    if (list != null) {
                        z3 = z2;
                        g76Var = (g76) zq5Var2.getValue();
                        ?? r1722 = ge2.X;
                        if (g76Var != null) {
                        }
                    }
                }
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new td4(bqVar, h13Var, z, f13Var, f13Var4, i, i2);
        }
    }

    public static final void b(bq bqVar, f13 f13Var, Context context, String str, List list, boolean z) {
        rr5.Y(bqVar.b, null, null, new qv(bqVar, str, list, z, context, (ek1) null), 3);
        f13Var.a();
    }

    public static final void c(final bq bqVar, String str, final boolean z, final String str2, List list, final h13 h13Var, f13 f13Var, lf1 lf1Var, int i, int i2) {
        h13 h13Var2;
        b33 b33Var;
        String str3;
        List list2;
        int i3;
        zh0 zh0Var;
        zq5 zq5Var;
        zq5 zq5Var2;
        byte b2;
        Comparator sg5Var;
        Object objK1;
        List list3 = list;
        bqVar.getClass();
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1527959487);
        int i4 = (i & 6) == 0 ? ((i & 8) == 0 ? b33Var2.g(bqVar) : b33Var2.i(bqVar) ? 4 : 2) | i : i;
        if ((i & 384) == 0) {
            i4 |= b33Var2.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= b33Var2.g(str2) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            i4 |= (i & 32768) == 0 ? b33Var2.g(list3) : b33Var2.i(list3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= b33Var2.i(h13Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= b33Var2.i(f13Var) ? 1048576 : 524288;
        }
        int i6 = i4;
        if (b33Var2.S(i6 & 1, (i6 & 599171) != 599170)) {
            ge2 ge2Var = ge2.X;
            if (i5 != 0) {
                list3 = ge2Var;
            }
            final aj0 aj0Var = bqVar.e;
            final pj8 pj8VarV1 = aj0Var.v1(ce4.z, b33Var2, 0);
            final pj8 pj8VarV12 = aj0Var.v1(ce4.A, b33Var2, 0);
            Object objP = b33Var2.P();
            zh0 zh0Var2 = kf1.a;
            if (objP == zh0Var2) {
                objP = bqVar.a().w().a();
                b33Var2.k0(objP);
            }
            final zq5 zq5VarM = m52.m((js2) objP, null, b33Var2, 48, 6);
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var2) {
                objP2 = bqVar.a().w().j();
                b33Var2.k0(objP2);
            }
            zq5 zq5VarM2 = m52.m((js2) objP2, ge2Var, b33Var2, 48, 6);
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var2) {
                objP3 = n62.N(le2.X);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var3 = (zq5) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var2) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP4);
            }
            zq5 zq5Var4 = (zq5) objP4;
            int i7 = i6 & 14;
            boolean z2 = ((i6 & 57344) == 16384 || ((i6 & 32768) != 0 && b33Var2.i(list3))) | (i7 == 4 || ((i6 & 8) != 0 && b33Var2.i(bqVar)));
            Object objP5 = b33Var2.P();
            if (z2 || objP5 == zh0Var2) {
                i3 = i7;
                objP5 = new ji6(list3, bqVar, zq5Var3, (ek1) null);
                b33Var2.k0(objP5);
            } else {
                i3 = i7;
            }
            mj7.W(b33Var2, (v13) objP5, list3);
            boolean zG = b33Var2.g((List) zq5VarM2.getValue());
            Object objP6 = b33Var2.P();
            List list4 = list3;
            if (zG || objP6 == zh0Var2) {
                int iG0 = r65.g0(j81.r0((List) zq5VarM2.getValue(), 10));
                if (iG0 < 16) {
                    iG0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
                for (Iterator it = r1.iterator(); it.hasNext(); it = it) {
                    lm6 lm6Var = (lm6) it.next();
                    linkedHashMap.put(lm6Var.a, Integer.valueOf(lm6Var.b));
                }
                b33Var2.k0(linkedHashMap);
                objP6 = linkedHashMap;
            }
            final Map map = (Map) objP6;
            boolean zG2 = b33Var2.g((List) zq5VarM.getValue()) | b33Var2.g(map) | b33Var2.e(((km6) pj8VarV1.getValue()).ordinal()) | b33Var2.h(((Boolean) pj8VarV12.getValue()).booleanValue());
            Object objP7 = b33Var2.P();
            if (zG2 || objP7 == zh0Var2) {
                List list5 = (List) zq5VarM.getValue();
                List list6 = list5 == null ? ge2Var : list5;
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list6.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Iterator it3 = it2;
                    String str4 = ((fk6) next).a;
                    str4.getClass();
                    zh0 zh0Var3 = zh0Var2;
                    zq5 zq5Var5 = zq5Var3;
                    if (!zp8.N(str4, "auto:", false)) {
                        arrayList.add(next);
                    }
                    it2 = it3;
                    zh0Var2 = zh0Var3;
                    zq5Var3 = zq5Var5;
                }
                zh0Var = zh0Var2;
                zq5Var = zq5Var3;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    int i9 = size;
                    Object obj = arrayList.get(i8);
                    i8++;
                    ArrayList arrayList3 = arrayList;
                    fk6 fk6Var = (fk6) obj;
                    zq5 zq5Var6 = zq5Var4;
                    String str5 = fk6Var.e;
                    if (str5 == null) {
                        str5 = fk6Var.a;
                    }
                    if (hashSet.add(str5)) {
                        arrayList2.add(obj);
                    }
                    size = i9;
                    arrayList = arrayList3;
                    zq5Var4 = zq5Var6;
                }
                zq5Var2 = zq5Var4;
                int iOrdinal = ((km6) pj8VarV1.getValue()).ordinal();
                if (iOrdinal != 0) {
                    b2 = 1;
                    if (iOrdinal == 1) {
                        sg5Var = new vj6((byte) 0);
                    } else if (iOrdinal == 2) {
                        sg5Var = new e81(map, b2);
                    } else {
                        if (iOrdinal != 3) {
                            k91.d();
                            return;
                        }
                        sg5Var = new sg5((byte) 10);
                    }
                } else {
                    b2 = 1;
                    sg5Var = new sg5((byte) 9);
                }
                if (((Boolean) pj8VarV12.getValue()).booleanValue()) {
                    sg5Var = sg5Var.reversed();
                }
                sg5Var.getClass();
                objK1 = i81.k1(arrayList2, sg5Var);
                b33Var2.k0(objK1);
            } else {
                objK1 = objP7;
                zh0Var = zh0Var2;
                zq5Var = zq5Var3;
                zq5Var2 = zq5Var4;
                b2 = 1;
            }
            final List list7 = (List) objK1;
            final k76 k76Var = (k76) b33Var2.k(i89.a);
            byte b3 = b2;
            zh0 zh0Var4 = zh0Var;
            final zq5 zq5Var7 = zq5Var;
            final zq5 zq5Var8 = zq5Var2;
            x13 x13Var = new x13() { // from class: wj6
                /* JADX WARN: Removed duplicated region for block: B:39:0x02c7  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x02cb  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x02e6  */
                /* JADX WARN: Removed duplicated region for block: B:45:0x02ec  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x02fd  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x0300  */
                /* JADX WARN: Type inference failed for: r12v28 */
                /* JADX WARN: Type inference failed for: r12v3 */
                /* JADX WARN: Type inference failed for: r12v4, types: [boolean, int] */
                @Override // defpackage.x13
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object d(Object obj2, Object obj3, Object obj4) {
                    vs vsVar;
                    k76 k76Var2;
                    List list8;
                    zh0 zh0Var5;
                    ne1 ne1Var;
                    ?? r12;
                    il5 il5Var;
                    nb0 nb0Var;
                    h13 h13Var3;
                    boolean z3;
                    boolean z4;
                    zh0 zh0Var6;
                    zh0 zh0Var7;
                    lf1 lf1Var2 = (lf1) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    nb0 nb0Var2 = t.n0;
                    ((la1) obj2).getClass();
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                        il5 il5Var2 = il5.b;
                        ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var2, 1.0f), 0.0f, 0.0f, 0.0f, 8.0f, 7);
                        vs vsVar2 = rw.e;
                        lb0 lb0Var = t.v0;
                        ka1 ka1VarA = ia1.a(vsVar2, lb0Var, b33Var3, 0);
                        int iHashCode = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM = b33Var3.m();
                        ll5 ll5VarB = bi1.B(b33Var3, ll5VarJ0);
                        ff1.l.getClass();
                        b33Var3.e0();
                        boolean z5 = b33Var3.T;
                        do3 do3Var = p74.W0;
                        if (z5) {
                            b33Var3.l(do3Var);
                        } else {
                            b33Var3.n0();
                        }
                        ne1 ne1Var2 = t.O0;
                        nl8.B(b33Var3, ne1Var2, ka1VarA);
                        ne1 ne1Var3 = t.N0;
                        nl8.B(b33Var3, ne1Var3, sb6VarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        ne1 ne1Var4 = t.P0;
                        nl8.B(b33Var3, ne1Var4, numValueOf);
                        nl8.y(b33Var3);
                        ne1 ne1Var5 = t.M0;
                        nl8.B(b33Var3, ne1Var5, ll5VarB);
                        ll5 ll5VarB2 = rr5.B(l68.j(rr5.g0(l68.f(il5Var2, 1.0f), 16.0f, 8.0f), 40.0f, 0.0f, 2), hk7.b(8.0f));
                        k76 k76Var3 = k76Var;
                        long j = k76Var3.e;
                        bf3 bf3Var = oz.z;
                        ll5 ll5VarH = bi1.h(ll5VarB2, j, bf3Var);
                        Object objP8 = b33Var3.P();
                        zh0 zh0Var8 = kf1.a;
                        if (objP8 == zh0Var8) {
                            vsVar = vsVar2;
                            objP8 = new o56(zq5Var8, (byte) 14);
                            b33Var3.k0(objP8);
                        } else {
                            vsVar = vsVar2;
                        }
                        ll5 ll5VarG0 = rr5.g0(eh9.Z(ll5VarH, false, null, null, (f13) objP8, 15), 16.0f, 10.0f);
                        mb0 mb0Var = t.t0;
                        el7 el7VarA = cl7.a(rw.g, mb0Var, b33Var3, 54);
                        int iHashCode2 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM2 = b33Var3.m();
                        ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarG0);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(do3Var);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, ne1Var2, el7VarA);
                        nl8.B(b33Var3, ne1Var3, sb6VarM2);
                        fo0.t(iHashCode2, b33Var3, ne1Var4, b33Var3);
                        nl8.B(b33Var3, ne1Var5, ll5VarB3);
                        hl3 hl3Var = cd4.a;
                        vs vsVar3 = vsVar;
                        fi3.a(cd4.j(), null, l68.m(il5Var2, 20.0f), k76Var3.a, b33Var3, 432, 0);
                        z69.b(fo0.n(8.0f, R.string.playlists_create, b33Var3, b33Var3, il5Var2), null, k76Var3.a, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(i89.b)).i, b33Var3, 0, 0, 131066);
                        b33 b33Var4 = b33Var3;
                        b33Var4.q(true);
                        List list9 = list7;
                        if (list9.isEmpty()) {
                            k76Var2 = k76Var3;
                            list8 = list9;
                            zh0Var5 = zh0Var8;
                            ne1Var = ne1Var5;
                            r12 = 0;
                            il5Var = il5Var2;
                            nb0Var = nb0Var2;
                            b33Var4.b0(-2064493683);
                            b33Var4.q(false);
                        } else {
                            b33Var4.b0(-2066661699);
                            ll5 ll5VarG02 = rr5.g0(l68.f(il5Var2, 1.0f), 12.0f, 4.0f);
                            el7 el7VarA2 = cl7.a(rw.c, mb0Var, b33Var4, 48);
                            int iHashCode3 = Long.hashCode(b33Var4.U);
                            sb6 sb6VarM3 = b33Var4.m();
                            ll5 ll5VarB4 = bi1.B(b33Var4, ll5VarG02);
                            b33Var4.e0();
                            if (b33Var4.T) {
                                b33Var4.l(do3Var);
                            } else {
                                b33Var4.n0();
                            }
                            nl8.B(b33Var4, ne1Var2, el7VarA2);
                            nl8.B(b33Var4, ne1Var3, sb6VarM3);
                            fo0.t(iHashCode3, b33Var4, ne1Var4, b33Var4);
                            ne1Var = ne1Var5;
                            nl8.B(b33Var4, ne1Var, ll5VarB4);
                            e84 e84Var = new e84(1.0f, true);
                            ys ysVar = new ys(6.0f, true, new qi0((byte) 6));
                            ys ysVar2 = new ys(6.0f, true, new qi0((byte) 6));
                            pj8 pj8Var = pj8VarV1;
                            aj0 aj0Var2 = aj0Var;
                            list8 = list9;
                            o32.a(e84Var, ysVar, ysVar2, null, 0, 0, rw.Y(-793093647, new o35(pj8Var, k76Var3, aj0Var2), b33Var4), b33Var4, 1573296, 56);
                            pj8 pj8Var2 = pj8VarV12;
                            vm vmVarA = w58.a(((Boolean) pj8Var2.getValue()).booleanValue() ? k76Var3.k : k76Var3.c, rw.f0(0.0f, 400.0f, null, 5), "sortToggle", b33Var4, 432, 8);
                            b33Var4 = b33Var4;
                            ll5 ll5VarH2 = bi1.h(rr5.B(l68.m(rr5.j0(il5Var2, 6.0f, 0.0f, 0.0f, 0.0f, 14), 36.0f), hk7.b(8.0f)), ((p81) vmVarA.getValue()).a, bf3Var);
                            boolean zI = b33Var4.i(aj0Var2) | b33Var4.g(pj8Var2);
                            Object objP9 = b33Var4.P();
                            if (zI) {
                                zh0Var7 = zh0Var8;
                            } else {
                                zh0Var7 = zh0Var8;
                                if (objP9 == zh0Var7) {
                                }
                                ll5 ll5VarZ = eh9.Z(ll5VarH2, false, null, null, (f13) objP9, 15);
                                b85 b85VarC = de0.c(nb0Var2, false);
                                zh0 zh0Var9 = zh0Var7;
                                int iHashCode4 = Long.hashCode(b33Var4.U);
                                sb6 sb6VarM4 = b33Var4.m();
                                ll5 ll5VarB5 = bi1.B(b33Var4, ll5VarZ);
                                b33Var4.e0();
                                if (b33Var4.T) {
                                    b33Var4.n0();
                                } else {
                                    b33Var4.l(do3Var);
                                }
                                nl8.B(b33Var4, ne1Var2, b85VarC);
                                nl8.B(b33Var4, ne1Var3, sb6VarM4);
                                fo0.t(iHashCode4, b33Var4, ne1Var4, b33Var4);
                                nl8.B(b33Var4, ne1Var, ll5VarB5);
                                hl3 hl3VarI = !((Boolean) pj8Var2.getValue()).booleanValue() ? o32.I() : o32.J();
                                long j2 = !((Boolean) pj8Var2.getValue()).booleanValue() ? k76Var3.e : k76Var3.f;
                                nb0Var = nb0Var2;
                                k76Var2 = k76Var3;
                                il5Var = il5Var2;
                                zh0Var5 = zh0Var9;
                                fi3.a(hl3VarI, null, l68.m(il5Var2, 18.0f), j2, b33Var4, 432, 0);
                                r12 = 0;
                                u06.w(b33Var4, true, true, false);
                            }
                            objP9 = new gw(aj0Var2, pj8Var2, (byte) 15);
                            b33Var4.k0(objP9);
                            ll5 ll5VarZ2 = eh9.Z(ll5VarH2, false, null, null, (f13) objP9, 15);
                            b85 b85VarC2 = de0.c(nb0Var2, false);
                            zh0 zh0Var92 = zh0Var7;
                            int iHashCode42 = Long.hashCode(b33Var4.U);
                            sb6 sb6VarM42 = b33Var4.m();
                            ll5 ll5VarB52 = bi1.B(b33Var4, ll5VarZ2);
                            b33Var4.e0();
                            if (b33Var4.T) {
                            }
                            nl8.B(b33Var4, ne1Var2, b85VarC2);
                            nl8.B(b33Var4, ne1Var3, sb6VarM42);
                            fo0.t(iHashCode42, b33Var4, ne1Var4, b33Var4);
                            nl8.B(b33Var4, ne1Var, ll5VarB52);
                            hl3 hl3VarI2 = !((Boolean) pj8Var2.getValue()).booleanValue() ? o32.I() : o32.J();
                            if (!((Boolean) pj8Var2.getValue()).booleanValue()) {
                            }
                            nb0Var = nb0Var2;
                            k76Var2 = k76Var3;
                            il5Var = il5Var2;
                            zh0Var5 = zh0Var92;
                            fi3.a(hl3VarI2, null, l68.m(il5Var2, 18.0f), j2, b33Var4, 432, 0);
                            r12 = 0;
                            u06.w(b33Var4, true, true, false);
                        }
                        if (((List) zq5VarM.getValue()) == null) {
                            b33Var4.b0(-2064458901);
                            ll5 ll5VarF0 = rr5.f0(l68.f(il5Var, 1.0f), 20.0f);
                            b85 b85VarC3 = de0.c(nb0Var, r12);
                            int iHashCode5 = Long.hashCode(b33Var4.U);
                            sb6 sb6VarM5 = b33Var4.m();
                            ll5 ll5VarB6 = bi1.B(b33Var4, ll5VarF0);
                            b33Var4.e0();
                            if (b33Var4.T) {
                                b33Var4.l(do3Var);
                            } else {
                                b33Var4.n0();
                            }
                            nl8.B(b33Var4, ne1Var2, b85VarC3);
                            nl8.B(b33Var4, ne1Var3, sb6VarM5);
                            fo0.t(iHashCode5, b33Var4, ne1Var4, b33Var4);
                            nl8.B(b33Var4, ne1Var, ll5VarB6);
                            b33 b33Var5 = b33Var4;
                            r55.b(null, 0.0f, 0L, b33Var5, 0, 7);
                            b33Var4 = b33Var5;
                            b33Var4.q(true);
                            b33Var4.q(false);
                            z4 = true;
                        } else {
                            b33Var4.b0(-2064275877);
                            ll5 ll5VarF = l68.f(il5Var, 1.0f);
                            ka1 ka1VarA2 = ia1.a(vsVar3, lb0Var, b33Var4, r12);
                            int iHashCode6 = Long.hashCode(b33Var4.U);
                            sb6 sb6VarM6 = b33Var4.m();
                            ll5 ll5VarB7 = bi1.B(b33Var4, ll5VarF);
                            b33Var4.e0();
                            if (b33Var4.T) {
                                b33Var4.l(do3Var);
                            } else {
                                b33Var4.n0();
                            }
                            nl8.B(b33Var4, ne1Var2, ka1VarA2);
                            nl8.B(b33Var4, ne1Var3, sb6VarM6);
                            fo0.t(iHashCode6, b33Var4, ne1Var4, b33Var4);
                            nl8.B(b33Var4, ne1Var, ll5VarB7);
                            b33Var4.b0(1800357320);
                            Iterator it4 = list8.iterator();
                            while (true) {
                                boolean zHasNext = it4.hasNext();
                                h13Var3 = h13Var;
                                if (!zHasNext) {
                                    break;
                                }
                                fk6 fk6Var2 = (fk6) it4.next();
                                Integer num = (Integer) map.get(fk6Var2.a);
                                int iIntValue2 = (num == null && (num = fk6Var2.k) == null) ? 0 : num.intValue();
                                String strH = un9.h(R.plurals.library_n_songs, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, b33Var4);
                                boolean zContains = ((Set) zq5Var7.getValue()).contains(fk6Var2.a);
                                boolean zG3 = b33Var4.g(h13Var3) | b33Var4.i(fk6Var2);
                                Object objP10 = b33Var4.P();
                                if (zG3) {
                                    zh0Var6 = zh0Var5;
                                } else {
                                    zh0Var6 = zh0Var5;
                                    if (objP10 == zh0Var6) {
                                    }
                                    v62.t(fk6Var2, strH, zContains, bqVar, (f13) objP10, b33Var4, 4096);
                                    zh0Var5 = zh0Var6;
                                }
                                objP10 = new tb(h13Var3, fk6Var2, (byte) 3);
                                b33Var4.k0(objP10);
                                v62.t(fk6Var2, strH, zContains, bqVar, (f13) objP10, b33Var4, 4096);
                                zh0Var5 = zh0Var6;
                            }
                            zh0 zh0Var10 = zh0Var5;
                            b33Var4.q(false);
                            if (z) {
                                b33Var4.b0(-23170907);
                                boolean zG4 = b33Var4.g(h13Var3);
                                Object objP11 = b33Var4.P();
                                if (zG4 || objP11 == zh0Var10) {
                                    objP11 = new ep1(h13Var3, (byte) 14);
                                    b33Var4.k0(objP11);
                                }
                                v62.g((f13) objP11, b33Var4, 0);
                                String str6 = str2;
                                if (str6 != null) {
                                    b33Var4.b0(-23060113);
                                    b33 b33Var6 = b33Var4;
                                    z69.b(str6, rr5.g0(il5Var, 20.0f, 8.0f), k76Var2.f, hk8.h(12), null, 0L, null, 0L, 0, false, 0, 0, null, b33Var6, 24624, 0, 262120);
                                    b33Var4 = b33Var6;
                                    z3 = false;
                                } else {
                                    z3 = false;
                                    b33Var4.b0(-22953442);
                                }
                                b33Var4.q(z3);
                                b33Var4.q(z3);
                            } else {
                                z3 = false;
                                b33Var4.b0(-22931618);
                                b33Var4.q(false);
                            }
                            z4 = true;
                            b33Var4.q(true);
                            b33Var4.q(z3);
                        }
                        b33Var4.q(z4);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            };
            h13Var2 = h13Var;
            b33Var = b33Var2;
            w02.d(f13Var, false, false, false, 0.0f, 0.0f, false, rw.Y(-1670447925, x13Var, b33Var2), b33Var, ((i6 >> 18) & 14) | 12582912, 126);
            if (((Boolean) zq5Var8.getValue()).booleanValue()) {
                b33Var.b0(-1371812820);
                boolean z3 = !z;
                Object objP8 = b33Var.P();
                if (objP8 == zh0Var4) {
                    objP8 = new o56(zq5Var8, (byte) 13);
                    b33Var.k0(objP8);
                }
                f13 f13Var2 = (f13) objP8;
                if ((i6 & 458752) != 131072) {
                    b3 = 0;
                }
                Object objP9 = b33Var.P();
                if (b3 != 0 || objP9 == zh0Var4) {
                    objP9 = new mi0(h13Var2, (byte) 9);
                    b33Var.k0(objP9);
                }
                e(bqVar, null, z3, f13Var2, (h13) objP9, b33Var, 3080 | i3, 2);
                b33Var.q(false);
            } else {
                b33Var.b0(-1371669631);
                b33Var.q(false);
            }
            str3 = "";
            list2 = list4;
        } else {
            h13Var2 = h13Var;
            b33Var = b33Var2;
            b33Var.V();
            str3 = str;
            list2 = list3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t71(bqVar, str3, z, str2, list2, h13Var2, f13Var, i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c0(LinkedHashMap linkedHashMap, h34 h34Var, String str) {
        if (h34Var instanceof x34) {
            for (Map.Entry entry : ((Map) h34Var).entrySet()) {
                String strN = (String) entry.getKey();
                h34 h34Var2 = (h34) entry.getValue();
                if (str.length() != 0) {
                    strN = u06.n(str, ".", strN);
                }
                c0(linkedHashMap, h34Var2, strN);
            }
            return;
        }
        if (h34Var instanceof c44) {
            c44 c44Var = (c44) h34Var;
            if (c44Var.b()) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                linkedHashMap.put(lowerCase, c44Var.a());
            }
        }
    }

    public static final void d(String str, String str2, String str3, boolean z, f13 f13Var, f13 f13Var2, boolean z2, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        str.getClass();
        str3.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1571462298);
        if ((i & 6) == 0) {
            i2 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.g(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var2.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var2.i(f13Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var2.i(f13Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= b33Var2.h(z2) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (b33Var2.S(i3 & 1, (i3 & 599187) != 599186)) {
            f22 f22Var = new f22(un9.i(R.string.library_cancel, b33Var2), false, false, false, true, f13Var, 14);
            boolean z3 = ((i3 & 57344) == 16384) | ((i3 & 458752) == 131072);
            Object objP = b33Var2.P();
            if (z3 || objP == kf1.a) {
                objP = new az3(f13Var, f13Var2, (byte) 7);
                b33Var2.k0(objP);
            }
            List listZ = r55.Z(f22Var, new f22(str3, true, z, false, false, (f13) objP, 40));
            if (z2) {
                b33Var2.b0(290368308);
                w02.c(str2 == null ? str : str2, null, listZ, f13Var, null, false, null, b33Var2, (i3 >> 3) & 7168, 242);
                b33Var = b33Var2;
                b33Var.q(false);
            } else {
                b33Var = b33Var2;
                b33Var.b0(290489580);
                w02.c(str, str2, listZ, f13Var, null, false, null, b33Var, (i3 & 126) | ((i3 >> 3) & 7168), 240);
                b33Var.q(false);
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zz2(str, str2, str3, z, f13Var, f13Var2, z2, i);
        }
    }

    public static int d0(ps3 ps3Var) {
        x57 x57Var = y57.X;
        try {
            x57 x57Var2 = y57.X;
            if (ps3Var.isEmpty()) {
                w57.g("Cannot get random in empty range: ", ps3Var);
                return 0;
            }
            int i = ps3Var.Y;
            int i2 = ps3Var.X;
            if (i < Integer.MAX_VALUE) {
                return y57.Y.f(i2, i + 1);
            }
            if (i2 <= Integer.MIN_VALUE) {
                return y57.Y.d();
            }
            return y57.Y.f(i2 - 1, i) + 1;
        } catch (IllegalArgumentException e2) {
            w57.n(e2.getMessage());
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(bq bqVar, String str, boolean z, f13 f13Var, h13 h13Var, lf1 lf1Var, int i, int i2) {
        int i3;
        boolean z2;
        h13 h13Var2;
        int i4;
        b33 b33Var;
        String str2;
        boolean z3;
        zb7 zb7VarU;
        Context context;
        bqVar.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1603502744);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? b33Var2.g(bqVar) : b33Var2.i(bqVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | 48;
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i5 |= b33Var2.h(z2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i5 |= b33Var2.i(f13Var) ? 2048 : 1024;
            }
            if ((i & 24576) != 0) {
                h13Var2 = h13Var;
                i5 |= b33Var2.i(h13Var2) ? 16384 : 8192;
            } else {
                h13Var2 = h13Var;
            }
            i4 = i5;
            if (b33Var2.S(i4 & 1, (i4 & 9363) == 9362)) {
                b33Var = b33Var2;
                b33Var.V();
                str2 = str;
                z3 = z2;
            } else {
                boolean z4 = i6 != 0 ? true : z2;
                Context context2 = (Context) b33Var2.k(ch.b);
                Object objP = b33Var2.P();
                Object obj = kf1.a;
                if (objP == obj) {
                    objP = mj7.s0(b33Var2);
                    b33Var2.k0(objP);
                }
                im1 im1Var = (im1) objP;
                Object objP2 = b33Var2.P();
                if (objP2 == obj) {
                    objP2 = n62.N("");
                    b33Var2.k0(objP2);
                }
                zq5 zq5Var = (zq5) objP2;
                Object objP3 = b33Var2.P();
                if (objP3 == obj) {
                    objP3 = n62.N(Boolean.FALSE);
                    b33Var2.k0(objP3);
                }
                zq5 zq5Var2 = (zq5) objP3;
                Object objP4 = b33Var2.P();
                if (objP4 == obj) {
                    objP4 = n62.N(Boolean.FALSE);
                    b33Var2.k0(objP4);
                }
                zq5 zq5Var3 = (zq5) objP4;
                boolean zI = b33Var2.i(im1Var) | ((i4 & 14) == 4 || ((i4 & 8) != 0 && b33Var2.i(bqVar))) | b33Var2.i(context2) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384);
                Object objP5 = b33Var2.P();
                if (zI || objP5 == obj) {
                    Object f45Var = new f45(im1Var, zq5Var, zq5Var3, context2, f13Var, h13Var2, bqVar, zq5Var2);
                    context = context2;
                    b33Var2.k0(f45Var);
                    objP5 = f45Var;
                } else {
                    context = context2;
                }
                f13 f13Var2 = (f13) objP5;
                String strI = un9.i(R.string.playlists_new, b33Var2);
                e86 e86Var = di3.a;
                hl3 hl3VarF = wl1.f(null, "add");
                String strI2 = un9.i(R.string.library_ok, b33Var2);
                boolean z5 = (rp8.e0((String) zq5Var.getValue()) || ((Boolean) zq5Var3.getValue()).booleanValue()) ? false : true;
                String strI3 = un9.i(R.string.library_cancel, b33Var2);
                boolean zG = b33Var2.g(f13Var2);
                Object objP6 = b33Var2.P();
                if (zG || objP6 == obj) {
                    objP6 = new u50(f13Var2, (byte) 16);
                    b33Var2.k0(objP6);
                }
                b33Var = b33Var2;
                f(strI, f13Var, strI2, z5, (f13) objP6, strI3, false, false, false, hl3VarF, rw.Y(-1076109934, new b60(f13Var2, zq5Var, zq5Var2, context, z4), b33Var2), b33Var, (i4 >> 6) & 112, 1472);
                z3 = z4;
                str2 = "";
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new td4(bqVar, str2, z3, f13Var, h13Var, i, i2);
                return;
            }
            return;
        }
        i5 = i3 | 432;
        z2 = z;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) != 0) {
        }
        i4 = i5;
        if (b33Var2.S(i4 & 1, (i4 & 9363) == 9362)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final v05 e0(rc8 rc8Var, q15 q15Var, u45 u45Var, boolean z, lf1 lf1Var, int i) {
        rc8Var.getClass();
        q15Var.getClass();
        u45Var.getClass();
        l79 l79VarH = qp8.h(48, 6, 0, lf1Var);
        b33 b33Var = (b33) lf1Var;
        r02 r02Var = (r02) b33Var.k(jg1.i);
        boolean zG = b33Var.g(rc8Var.a) | b33Var.g(rc8Var.k) | b33Var.g(q15Var) | b33Var.g(r02Var) | ((((i & 7168) ^ 3072) > 2048 && b33Var.h(z)) || (i & 3072) == 2048);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            v05 v05Var = new v05(rc8Var, q15Var, u45Var, l79VarH, r02Var, z);
            v05Var.W = System.nanoTime();
            b33Var.k0(v05Var);
            objP = v05Var;
        }
        return (v05) objP;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final String str, final f13 f13Var, String str2, boolean z, f13 f13Var2, String str3, boolean z2, boolean z3, boolean z4, hl3 hl3Var, final ce1 ce1Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        String str4;
        int i4;
        boolean z5;
        int i5;
        f13 f13Var3;
        int i6;
        int i7;
        String str5;
        int i8;
        boolean z6;
        int i9;
        int i10;
        int i11;
        hl3 hl3Var2;
        final boolean z7;
        final hl3 hl3Var3;
        final String str6;
        b33 b33Var;
        final boolean z8;
        final boolean z9;
        final boolean z10;
        final f13 f13Var4;
        zb7 zb7VarU;
        f13 f13Var5;
        f22 f22Var;
        boolean z11;
        boolean z12;
        f13 f13Var6;
        String str7;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1083305418);
        if ((i & 6) == 0) {
            i3 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var2.i(f13Var) ? 32 : 16;
        }
        int i12 = i2 & 4;
        if (i12 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                str4 = str2;
                i3 |= b33Var2.g(str4) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    z5 = z;
                    i3 |= b33Var2.h(z5) ? 2048 : 1024;
                }
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        f13Var3 = f13Var2;
                        i3 |= b33Var2.i(f13Var3) ? 16384 : 8192;
                    }
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= 196608;
                        i7 = 196608;
                        str5 = str3;
                    } else {
                        i7 = 196608;
                        str5 = str3;
                        if ((i & 196608) == 0) {
                            i3 |= b33Var2.g(str5) ? 131072 : 65536;
                        }
                    }
                    i8 = i2 & 64;
                    if (i8 == 0) {
                        i3 |= 1572864;
                        z6 = z2;
                    } else {
                        z6 = z2;
                        if ((i & 1572864) == 0) {
                            i3 |= b33Var2.h(z6) ? 1048576 : 524288;
                        }
                    }
                    i9 = i2 & 128;
                    if (i9 == 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i3 |= b33Var2.h(z3) ? 8388608 : 4194304;
                    }
                    i10 = i3 | 100663296;
                    i11 = i2 & 512;
                    if (i11 != 0) {
                        if ((805306368 & i) == 0) {
                            hl3Var2 = hl3Var;
                            i10 |= b33Var2.g(hl3Var2) ? 536870912 : 268435456;
                        }
                        if (b33Var2.S(i10 & 1, (i10 & 306783379) != 306783378)) {
                            f22 f22Var2 = null;
                            if (i12 != 0) {
                                str4 = null;
                            }
                            if (i4 != 0) {
                                z5 = true;
                            }
                            if (i5 != 0) {
                                f13Var3 = null;
                            }
                            if (i6 != 0) {
                                str5 = null;
                            }
                            if (i8 != 0) {
                                z6 = true;
                            }
                            boolean z13 = i9 != 0 ? false : z3;
                            hl3 hl3Var4 = i11 != 0 ? null : hl3Var2;
                            if (str5 != null) {
                                f22Var = new f22(str5, false, false, false, true, f13Var, 14);
                                f13Var5 = f13Var;
                            } else {
                                f13Var5 = f13Var;
                                f22Var = null;
                            }
                            if (str4 == null || f13Var3 == null) {
                                z11 = z13;
                                z12 = z5;
                                f13Var6 = f13Var3;
                                str7 = str4;
                            } else {
                                boolean z14 = z13;
                                String str8 = str4;
                                boolean z15 = z5;
                                f13 f13Var7 = f13Var3;
                                f22Var2 = new f22(str8, true, z14, z15, false, f13Var7, 32);
                                str7 = str8;
                                z11 = z14;
                                z12 = z15;
                                f13Var6 = f13Var7;
                            }
                            ArrayList arrayListJ0 = rt.J0(new f22[]{f22Var, f22Var2});
                            int i13 = i10 & 3670016;
                            boolean z16 = (i13 == 1048576) | ((i10 & 112) == 32);
                            Object objP = b33Var2.P();
                            if (z16 || objP == kf1.a) {
                                objP = new zj1(z6, f13Var5, (byte) 4);
                                b33Var2.k0(objP);
                            }
                            w02.c(str, null, arrayListJ0, (f13) objP, hl3Var4, z6, rw.Y(-856100022, new ib3(ce1Var, (byte) 5), b33Var2), b33Var2, i13 | (i10 & 14) | 12582912 | ((i10 >> 15) & 57344) | i7, 2);
                            hl3Var3 = hl3Var4;
                            b33Var = b33Var2;
                            str6 = str7;
                            z8 = z12;
                            z7 = z11;
                            z9 = true;
                            z10 = z6;
                            f13Var4 = f13Var6;
                        } else {
                            b33Var2.V();
                            z7 = z3;
                            hl3Var3 = hl3Var2;
                            str6 = str4;
                            b33Var = b33Var2;
                            z8 = z5;
                            z9 = z4;
                            z10 = z6;
                            f13Var4 = f13Var3;
                        }
                        final String str9 = str5;
                        zb7VarU = b33Var.u();
                        if (zb7VarU != null) {
                            zb7VarU.d = new v13() { // from class: uj6
                                @Override // defpackage.v13
                                public final Object l(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT0 = o42.t0(i | 1);
                                    v62.f(str, f13Var, str6, z8, f13Var4, str9, z10, z7, z9, hl3Var3, ce1Var, (lf1) obj, iT0, i2);
                                    return dj9.a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i10 = i3 | 905969664;
                    hl3Var2 = hl3Var;
                    if (b33Var2.S(i10 & 1, (i10 & 306783379) != 306783378)) {
                    }
                    final String str92 = str5;
                    zb7VarU = b33Var.u();
                    if (zb7VarU != null) {
                    }
                }
                f13Var3 = f13Var2;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                i8 = i2 & 64;
                if (i8 == 0) {
                }
                i9 = i2 & 128;
                if (i9 == 0) {
                }
                i10 = i3 | 100663296;
                i11 = i2 & 512;
                if (i11 != 0) {
                }
                hl3Var2 = hl3Var;
                if (b33Var2.S(i10 & 1, (i10 & 306783379) != 306783378)) {
                }
                final String str922 = str5;
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                }
            }
            z5 = z;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            f13Var3 = f13Var2;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            i8 = i2 & 64;
            if (i8 == 0) {
            }
            i9 = i2 & 128;
            if (i9 == 0) {
            }
            i10 = i3 | 100663296;
            i11 = i2 & 512;
            if (i11 != 0) {
            }
            hl3Var2 = hl3Var;
            if (b33Var2.S(i10 & 1, (i10 & 306783379) != 306783378)) {
            }
            final String str9222 = str5;
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        str4 = str2;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z5 = z;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        f13Var3 = f13Var2;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        i8 = i2 & 64;
        if (i8 == 0) {
        }
        i9 = i2 & 128;
        if (i9 == 0) {
        }
        i10 = i3 | 100663296;
        i11 = i2 & 512;
        if (i11 != 0) {
        }
        hl3Var2 = hl3Var;
        if (b33Var2.S(i10 & 1, (i10 & 306783379) != 306783378)) {
        }
        final String str92222 = str5;
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final long f0(qc7 qc7Var) {
        float f2 = qc7Var.c - qc7Var.a;
        float f3 = qc7Var.d - qc7Var.b;
        return (Float.floatToRawIntBits(f3) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final void g(f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(272412079);
        int i2 = i | (b33Var.i(f13Var) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            ll5 ll5VarB = rr5.B(rr5.g0(il5.b, 8.0f, 2.0f), hk7.b(16.0f));
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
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
            nl8.B(b33Var, t.M0, ll5VarB2);
            gf8.H(un9.i(R.string.playlists_liked_target, b33Var), null, null, null, false, null, null, null, null, st3.d, null, null, f13Var, b33Var, 805306416, (i2 << 6) & 896, 3580);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var, i, (byte) 9);
        }
    }

    public static float g0(float f2, float f3, float f4) {
        return N(A((f4 - f2) / (f3 - f2), 0.0f, 1.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0420 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0428  */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, pj8] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r15v7, types: [b33, lf1] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, vm] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(v05 v05Var, final wk7 wk7Var, final int i, final m05 m05Var, final im1 im1Var, lf1 lf1Var, final int i2) {
        int i3;
        wk7 wk7Var2;
        b33 b33Var;
        um umVar;
        yk7 yk7Var;
        int i4;
        final u45 u45Var;
        z02 z02Var;
        int i5;
        c12 c12Var;
        dc2 dc2Var;
        Object obj;
        boolean z;
        Object objB;
        Object obj2;
        boolean z2;
        int i6;
        zg9 zg9VarH0;
        c12 c12Var2;
        b33 b33Var2;
        int i7;
        final v05 v05Var2;
        um umVar2;
        boolean z3;
        Object objB2;
        final byte b2;
        zg9 zg9VarH02;
        Object obj3;
        pj8 pj8VarB;
        b33 b33Var3;
        int i8;
        ?? r15;
        zh0 zh0Var;
        wk7 wk7Var3;
        yk7 yk7Var2;
        ?? r6;
        ll5 ll5Var;
        yk7 yk7Var3;
        m05 m05Var2;
        boolean z4;
        im1 im1Var2;
        boolean zI;
        Object iy3Var;
        final v05 v05Var3 = v05Var;
        b33 b33Var4 = (b33) lf1Var;
        b33Var4.c0(760805106);
        if ((i2 & 6) == 0) {
            i3 = (b33Var4.g(v05Var3) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var4.i(wk7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var4.e(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? b33Var4.g(m05Var) : b33Var4.i(m05Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (i2 & 32768) == 0 ? b33Var4.g(im1Var) : b33Var4.i(im1Var) ? 16384 : 8192;
        }
        byte b3 = 1;
        if (b33Var4.S(i3 & 1, (i3 & 9363) != 9362)) {
            boolean zG = b33Var4.g(wk7Var);
            Object objP = b33Var4.P();
            zh0 zh0Var2 = kf1.a;
            Object obj4 = objP;
            if (zG || objP == zh0Var2) {
                yk7 yk7Var4 = new yk7();
                yk7Var4.a = -1;
                yk7Var4.e = new c79[0];
                yk7Var4.f = new String[0];
                yk7Var4.g = "";
                b33Var4.k0(yk7Var4);
                obj4 = yk7Var4;
            }
            yk7 yk7Var5 = (yk7) obj4;
            u45 u45Var2 = v05Var3.c;
            q15 q15Var = v05Var3.b;
            Object objP2 = b33Var4.P();
            Object obj5 = objP2;
            if (objP2 == zh0Var2) {
                um umVarA = rr5.a(1.0f);
                b33Var4.k0(umVarA);
                obj5 = umVarA;
            }
            um umVar3 = (um) obj5;
            int i9 = i3 & 14;
            int i10 = i3 & 896;
            boolean z5 = (i9 == 4) | (i10 == 256);
            Object objP3 = b33Var4.P();
            Object obj6 = objP3;
            if (z5 || objP3 == zh0Var2) {
                j12 j12VarB = o98.b(new t62(v05Var3, i, b3));
                b33Var4.k0(j12VarB);
                obj6 = j12VarB;
            }
            pj8 pj8Var = (pj8) obj6;
            int i11 = i3;
            boolean z6 = (i10 == 256) | (i9 == 4);
            Object objP4 = b33Var4.P();
            Object obj7 = objP4;
            if (z6 || objP4 == zh0Var2) {
                c12 c12Var3 = new c12((z02) pj8Var.getValue());
                b33Var4.k0(c12Var3);
                obj7 = c12Var3;
            }
            c12 c12Var4 = (c12) obj7;
            z02 z02Var2 = (z02) pj8Var.getValue();
            boolean zI2 = b33Var4.i(c12Var4) | b33Var4.g(pj8Var) | (i9 == 4);
            Object objP5 = b33Var4.P();
            ek1 ek1Var = null;
            if (zI2 || objP5 == zh0Var2) {
                umVar = umVar3;
                yk7Var = yk7Var5;
                i4 = i11;
                u45Var = u45Var2;
                z02Var = z02Var2;
                i5 = i9;
                i53 i53Var = new i53((Object) c12Var4, (Object) v05Var3, (Object) pj8Var, ek1Var, (byte) 21);
                c12Var = c12Var4;
                dc2Var = null;
                b33Var4.k0(i53Var);
                obj = i53Var;
            } else {
                u45Var = u45Var2;
                umVar = umVar3;
                dc2Var = null;
                c12Var = c12Var4;
                yk7Var = yk7Var5;
                i4 = i11;
                z02Var = z02Var2;
                i5 = i9;
                obj = objP5;
            }
            mj7.X(c12Var, z02Var, (v13) obj, b33Var4);
            if (wk7Var.h) {
                b33Var4.b0(603412835);
                boolean zG2 = b33Var4.g(wk7Var) | (i5 == 4);
                Object objP6 = b33Var4.P();
                if (zG2 || objP6 == zh0Var2) {
                    z = false;
                    final boolean z7 = false ? 1 : 0;
                    objB = o98.b(new f13() { // from class: q05
                        /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
                        @Override // defpackage.f13
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object a() {
                            byte b4 = z7;
                            boolean z8 = false;
                            wk7 wk7Var4 = wk7Var;
                            u45 u45Var3 = u45Var;
                            v05 v05Var4 = v05Var3;
                            switch (b4) {
                                case 0:
                                    int i12 = wk7Var4.i;
                                    if (v05Var4.h) {
                                        long jH = u45Var3.a.h();
                                        if (jH >= ((k05) v05Var4.g.get(i12)).b) {
                                            long[] jArr = v05Var4.f.e;
                                            if (jH < Math.max(jArr[wk7Var4.c], jArr[i12])) {
                                            }
                                        }
                                    } else {
                                        z8 = true;
                                    }
                                    return Boolean.valueOf(z8);
                                default:
                                    if (v05Var4.h && !v05Var4.f() && u45Var3.a.h() >= wk7Var4.e && u45Var3.a.h() < wk7Var4.f) {
                                        z8 = true;
                                    }
                                    return Boolean.valueOf(z8);
                            }
                        }
                    });
                    b33Var4.k0(objB);
                } else {
                    objB = objP6;
                    z = false;
                }
                b33Var4.q(z);
                obj2 = (pj8) objB;
            } else {
                b33Var4.b0(603367668);
                b33Var4.q(false);
                z = false;
                obj2 = dc2Var;
            }
            if (obj2 == 0) {
                b33Var4.b0(603855979);
                b33Var4.q(z);
                c12Var2 = c12Var;
                b33Var2 = b33Var4;
                umVar2 = umVar;
                i7 = 6;
                v05Var2 = v05Var3;
                z3 = z;
                objB2 = dc2Var;
            } else {
                b33Var4.b0(989310996);
                float f2 = ((Boolean) obj2.getValue()).booleanValue() ? 1.0f : 0.0f;
                if (((Boolean) obj2.getValue()).booleanValue()) {
                    zg9VarH0 = rw.h0(250, 100, dc2Var, 4);
                    z2 = false;
                    i6 = 6;
                } else {
                    z2 = false;
                    i6 = 6;
                    zg9VarH0 = rw.h0(250, 0, dc2Var, 6);
                }
                c12Var2 = c12Var;
                b33Var2 = b33Var4;
                i7 = i6;
                v05Var2 = v05Var;
                umVar2 = umVar;
                z3 = z2;
                objB2 = wm.b(f2, zg9VarH0, "bg", b33Var2, 3072, 20);
                b33Var2.q(z3);
            }
            if (wk7Var.b) {
                if (q15Var.o) {
                    b33Var2.b0(604200793);
                    Object objP7 = b33Var2.P();
                    if (objP7 == zh0Var2) {
                        objP7 = n62.N(Float.valueOf(1.0f));
                        b33Var2.k0(objP7);
                    }
                    z3 = false;
                    b33Var2.q(false);
                    b33Var3 = b33Var2;
                    obj3 = objB2;
                    pj8VarB = (zq5) objP7;
                } else {
                    b33Var2.b0(604272744);
                    boolean zG3 = b33Var2.g(wk7Var) | (i5 == 4);
                    Object objP8 = b33Var2.P();
                    if (zG3 || objP8 == zh0Var2) {
                        b2 = 1;
                        objP8 = o98.b(new f13() { // from class: q05
                            /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
                            @Override // defpackage.f13
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object a() {
                                byte b4 = b2;
                                boolean z8 = false;
                                wk7 wk7Var4 = wk7Var;
                                u45 u45Var3 = u45Var;
                                v05 v05Var4 = v05Var2;
                                switch (b4) {
                                    case 0:
                                        int i12 = wk7Var4.i;
                                        if (v05Var4.h) {
                                            long jH = u45Var3.a.h();
                                            if (jH >= ((k05) v05Var4.g.get(i12)).b) {
                                                long[] jArr = v05Var4.f.e;
                                                if (jH < Math.max(jArr[wk7Var4.c], jArr[i12])) {
                                                }
                                            }
                                        } else {
                                            z8 = true;
                                        }
                                        return Boolean.valueOf(z8);
                                    default:
                                        if (v05Var4.h && !v05Var4.f() && u45Var3.a.h() >= wk7Var4.e && u45Var3.a.h() < wk7Var4.f) {
                                            z8 = true;
                                        }
                                        return Boolean.valueOf(z8);
                                }
                            }
                        });
                        b33Var2.k0(objP8);
                    } else {
                        b2 = 1;
                    }
                    pj8 pj8Var2 = (pj8) objP8;
                    Boolean bool = (Boolean) pj8Var2.getValue();
                    bool.getClass();
                    int i12 = (b33Var2.g(pj8Var2) ? 1 : 0) | (i5 == 4 ? b2 : (byte) 0);
                    Object objP9 = b33Var2.P();
                    if (i12 != 0 || objP9 == zh0Var2) {
                        objP9 = new c7((Object) v05Var2, (Object) pj8Var2, (ek1) null, (byte) 27);
                        b33Var2.k0(objP9);
                    }
                    mj7.W(b33Var2, (v13) objP9, bool);
                    float f3 = ((Boolean) pj8Var2.getValue()).booleanValue() ? 1.0f : 0.0f;
                    if (q15Var.j) {
                        z3 = false;
                        zg9VarH02 = rw.h0(260, 0, ec2.a, 2);
                    } else {
                        z3 = false;
                        zg9VarH02 = rw.h0(0, 0, null, i7);
                    }
                    obj3 = objB2;
                    pj8VarB = wm.b(f3, zg9VarH02, "gap", b33Var2, 3072, 20);
                    b33 b33Var5 = b33Var2;
                    b33Var5.q(z3);
                    b33Var3 = b33Var5;
                }
                i8 = 4;
                r15 = b33Var3;
            } else {
                b33Var2.b0(604140436);
                b33Var2.q(z3);
                r15 = b33Var2;
                obj3 = objB2;
                i8 = 4;
                pj8VarB = null;
            }
            yk7 yk7Var6 = yk7Var;
            boolean zI3 = r15.i(wk7Var) | (i5 == i8 ? true : z3) | r15.i(yk7Var6) | r15.g(pj8VarB) | r15.g(obj2) | r15.g(obj3);
            Object objP10 = r15.P();
            if (zI3 || objP10 == zh0Var2) {
                Object obj8 = obj3;
                zh0Var = zh0Var2;
                v05 v05Var4 = v05Var2;
                Object obj9 = obj8;
                wk7Var3 = wk7Var;
                sz7 sz7Var = new sz7(v05Var4, wk7Var3, yk7Var6, pj8VarB, obj2, obj9, (byte) 4);
                yk7Var2 = yk7Var6;
                r15.k0(sz7Var);
                objP10 = sz7Var;
                r6 = obj9;
            } else {
                yk7Var2 = yk7Var6;
                wk7Var3 = wk7Var;
                r6 = obj3;
                zh0Var = zh0Var2;
            }
            ll5 ll5VarO = y76.O(il5.b, (x13) objP10);
            c12 c12Var5 = c12Var2;
            um umVar4 = umVar2;
            boolean zG4 = r15.g(u45Var) | (i5 == 4 ? true : z3) | (i10 == 256 ? true : z3) | r15.i(c12Var5) | r15.g(pj8VarB) | r15.g(r6) | r15.i(umVar4) | r15.i(wk7Var3);
            Object objP11 = r15.P();
            if (zG4 || objP11 == zh0Var) {
                u45 u45Var3 = u45Var;
                ll5Var = ll5VarO;
                wk7 wk7Var4 = wk7Var3;
                pj8 pj8Var3 = pj8VarB;
                ne4 ne4Var = new ne4(u45Var3, v05Var, i, c12Var5, pj8Var3, (vm) r6, umVar4, wk7Var4);
                pj8VarB = pj8Var3;
                wk7Var3 = wk7Var4;
                r15.k0(ne4Var);
                objP11 = ne4Var;
            } else {
                ll5Var = ll5VarO;
            }
            ll5 ll5VarC = yd5.C(ll5Var, (h13) objP11);
            boolean zI4 = r15.i(wk7Var3) | (i5 == 4 ? true : z3) | (i10 == 256 ? true : z3) | r15.i(yk7Var2) | r15.g(pj8VarB);
            Object objP12 = r15.P();
            if (zI4 || objP12 == zh0Var) {
                pj8 pj8Var4 = pj8VarB;
                yk7 yk7Var7 = yk7Var2;
                wk7 wk7Var5 = wk7Var3;
                ja1 ja1Var = new ja1((byte) 1, i, v05Var, wk7Var5, yk7Var7, pj8Var4);
                wk7Var3 = wk7Var5;
                yk7Var3 = yk7Var7;
                r15.k0(ja1Var);
                objP12 = ja1Var;
            } else {
                yk7Var3 = yk7Var2;
            }
            ll5 ll5VarK = y06.K(ll5VarC, (h13) objP12);
            boolean zI5 = r15.i(wk7Var3) | (i5 == 4 ? true : z3) | r15.i(yk7Var3);
            int i13 = i4;
            if ((i13 & 7168) != 2048) {
                if ((i13 & 4096) != 0) {
                    m05Var2 = m05Var;
                    if (r15.i(m05Var2)) {
                    }
                    boolean z8 = zI5 | z4;
                    if ((57344 & i13) != 16384) {
                        im1Var2 = im1Var;
                        if ((i13 & 32768) != 0 && r15.i(im1Var2)) {
                        }
                        zI = z8 | z3 | r15.i(umVar4);
                        Object objP13 = r15.P();
                        if (!zI || objP13 == zh0Var) {
                            wk7Var2 = wk7Var3;
                            v05Var3 = v05Var;
                            iy3Var = new iy3(wk7Var2, v05Var3, yk7Var3, m05Var2, im1Var2, umVar4, (byte) 1);
                            r15.k0(iy3Var);
                        } else {
                            iy3Var = objP13;
                            wk7Var2 = wk7Var3;
                            v05Var3 = v05Var;
                        }
                        d6.j(r15, xt8.c(ll5VarK, v05Var3, wk7Var2, (PointerInputEventHandler) iy3Var));
                        b33Var = r15;
                    } else {
                        im1Var2 = im1Var;
                    }
                    z3 = true;
                    zI = z8 | z3 | r15.i(umVar4);
                    Object objP132 = r15.P();
                    if (zI) {
                        wk7Var2 = wk7Var3;
                        v05Var3 = v05Var;
                        iy3Var = new iy3(wk7Var2, v05Var3, yk7Var3, m05Var2, im1Var2, umVar4, (byte) 1);
                        r15.k0(iy3Var);
                        d6.j(r15, xt8.c(ll5VarK, v05Var3, wk7Var2, (PointerInputEventHandler) iy3Var));
                        b33Var = r15;
                    }
                } else {
                    m05Var2 = m05Var;
                }
                z4 = z3;
                boolean z82 = zI5 | z4;
                if ((57344 & i13) != 16384) {
                }
                z3 = true;
                zI = z82 | z3 | r15.i(umVar4);
                Object objP1322 = r15.P();
                if (zI) {
                }
            } else {
                m05Var2 = m05Var;
            }
            z4 = true;
            boolean z822 = zI5 | z4;
            if ((57344 & i13) != 16384) {
            }
            z3 = true;
            zI = z822 | z3 | r15.i(umVar4);
            Object objP13222 = r15.P();
            if (zI) {
            }
        } else {
            b33 b33Var6 = b33Var4;
            wk7Var2 = wk7Var;
            b33Var6.V();
            b33Var = b33Var6;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final v05 v05Var5 = v05Var3;
            final wk7 wk7Var6 = wk7Var2;
            zb7VarU.d = new v13() { // from class: o05
                @Override // defpackage.v13
                public final Object l(Object obj10, Object obj11) {
                    ((Integer) obj11).getClass();
                    v62.h(v05Var5, wk7Var6, i, m05Var, im1Var, (lf1) obj10, o42.t0(i2 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final String h0(km6 km6Var, b33 b33Var) {
        int i;
        km6Var.getClass();
        int iOrdinal = km6Var.ordinal();
        if (iOrdinal == 0) {
            i = R.string.library_sort_added;
        } else if (iOrdinal == 1) {
            i = R.string.library_sort_name;
        } else if (iOrdinal == 2) {
            i = R.string.library_sort_count;
        } else {
            if (iOrdinal != 3) {
                k91.d();
                return null;
            }
            i = R.string.library_sort_updated;
        }
        return un9.i(i, b33Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(v05 v05Var, m05 m05Var, ll5 ll5Var, boolean z, lf1 lf1Var, int i, int i2) throws Throwable {
        boolean z2;
        int i3;
        boolean z3;
        zb7 zb7VarU;
        v05 v05Var2 = v05Var;
        v05Var2.getClass();
        m05Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1206920960);
        m05 m05Var2 = m05Var;
        int i4 = (b33Var.g(v05Var2) ? 4 : 2) | i | (b33Var.g(m05Var2) ? 32 : 16);
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i4 |= b33Var.h(z2) ? 2048 : 1024;
            }
            i3 = i4;
            byte b2 = 1;
            byte b3 = 0;
            if (b33Var.S(i3 & 1, (i3 & 1171) == 1170)) {
                b33Var.V();
                z3 = z2;
            } else {
                boolean z4 = i5 != 0 ? true : z2;
                Object objP = b33Var.P();
                Object obj = kf1.a;
                if (objP == obj) {
                    objP = mj7.s0(b33Var);
                    b33Var.k0(objP);
                }
                im1 im1Var = (im1) objP;
                u45 u45Var = v05Var2.c;
                int i6 = i3 & 14;
                boolean zG = (i6 == 4) | b33Var.g(u45Var);
                Object objP2 = b33Var.P();
                if (zG || objP2 == obj) {
                    objP2 = new n05(b3, v05Var2, u45Var);
                    b33Var.k0(objP2);
                }
                mj7.R(v05Var2, (h13) objP2, b33Var);
                boolean zG2 = b33Var.g(u45Var) | (i6 == 4);
                Object objP3 = b33Var.P();
                ek1 ek1Var = null;
                if (zG2 || objP3 == obj) {
                    objP3 = new r05(u45Var, v05Var2, ek1Var, b3);
                    b33Var.k0(objP3);
                }
                mj7.W(b33Var, (v13) objP3, v05Var2);
                boolean zG3 = b33Var.g(u45Var) | (i6 == 4);
                Object objP4 = b33Var.P();
                if (zG3 || objP4 == obj) {
                    objP4 = new r05(u45Var, v05Var2, ek1Var, b2);
                    b33Var.k0(objP4);
                }
                mj7.W(b33Var, (v13) objP4, v05Var2);
                Long lValueOf = Long.valueOf(v05Var2.X.h());
                Boolean boolValueOf = Boolean.valueOf(v05Var2.f());
                boolean zG4 = (i6 == 4) | b33Var.g(u45Var);
                Object objP5 = b33Var.P();
                if (zG4 || objP5 == obj) {
                    objP5 = new r05(v05Var2, u45Var, null);
                    b33Var.k0(objP5);
                }
                mj7.X(lValueOf, boolValueOf, (v13) objP5, b33Var);
                boolean zG5 = b33Var.g(u45Var) | (i6 == 4);
                Object objP6 = b33Var.P();
                if (zG5 || objP6 == obj) {
                    objP6 = new n05(b2, v05Var2, u45Var);
                    b33Var.k0(objP6);
                }
                gv1 gv1VarB = b92.b((h13) objP6, b33Var);
                ll5 ll5VarC = rr5.C(ll5Var);
                Object objP7 = b33Var.P();
                byte b4 = 6;
                if (objP7 == obj) {
                    objP7 = new vz4(b4);
                    b33Var.k0(objP7);
                }
                ll5 ll5VarC2 = yd5.C(ll5VarC, (h13) objP7);
                Object objP8 = b33Var.P();
                if (objP8 == obj) {
                    objP8 = new vz4((byte) 7);
                    b33Var.k0(objP8);
                }
                ll5 ll5VarL = y06.L(ll5VarC2, (h13) objP8);
                boolean z5 = i6 == 4;
                Object objP9 = b33Var.P();
                if (z5 || objP9 == obj) {
                    objP9 = new ve1(v05Var2, ek1Var, (byte) 2);
                    b33Var.k0(objP9);
                }
                x13 x13Var = (x13) objP9;
                boolean zI = (i6 == 4) | b33Var.i(im1Var) | b33Var.g(u45Var);
                Object objP10 = b33Var.P();
                if (zI || objP10 == obj) {
                    objP10 = new s05(v05Var2, im1Var, u45Var, null);
                    b33Var.k0(objP10);
                }
                ll5 ll5VarA = b92.a(ll5VarL, gv1VarB, z4, x13Var, (x13) objP10, 152);
                boolean z6 = i6 == 4;
                Object objP11 = b33Var.P();
                if (z6 || objP11 == obj) {
                    objP11 = new pv3(v05Var2, (byte) 2);
                    b33Var.k0(objP11);
                }
                b85 b85Var = (b85) objP11;
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarA);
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
                b33Var.b0(1348801094);
                ArrayList arrayList = v05Var2.j;
                int size = arrayList.size();
                Throwable th = null;
                int i7 = 0;
                int i8 = 0;
                while (i8 < size) {
                    Object obj2 = arrayList.get(i8);
                    int i9 = i8 + 1;
                    int i10 = i7 + 1;
                    if (i7 < 0) {
                        Throwable th2 = th;
                        r55.l0();
                        throw th2;
                    }
                    wk7 wk7Var = (wk7) obj2;
                    b33Var.Z(-646701284, Integer.valueOf(wk7Var.a));
                    m05 m05Var3 = m05Var2;
                    im1 im1Var2 = im1Var;
                    h(v05Var2, wk7Var, i7, m05Var3, im1Var2, b33Var, i6 | ((i3 << 6) & 7168));
                    b33Var.q(false);
                    v05Var2 = v05Var;
                    im1Var = im1Var2;
                    th = null;
                    i8 = i9;
                    i7 = i10;
                    m05Var2 = m05Var;
                }
                b33Var.q(false);
                b33Var.q(true);
                z3 = z4;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new ic1(v05Var, m05Var, ll5Var, z3, i, i2, (byte) 1);
                return;
            }
            return;
        }
        i4 |= 3072;
        z2 = z;
        i3 = i4;
        byte b22 = 1;
        byte b32 = 0;
        if (b33Var.S(i3 & 1, (i3 & 1171) == 1170)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static ns3 i0(ps3 ps3Var, int i) {
        ps3Var.getClass();
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i2 = ps3Var.X;
        int i3 = ps3Var.Y;
        if (ps3Var.Z <= 0) {
            i = -i;
        }
        return new ns3(i2, i3, i);
    }

    public static final void j(it6 it6Var, tm5 tm5Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1053021795);
        int i3 = (b33Var.i(it6Var) ? 4 : 2) | i | (b33Var.e(tm5Var.ordinal()) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            ll5 ll5VarH = bi1.h(rr5.B(l68.h(l68.f(il5.b, 1.0f), 50.0f), hk7.b(14.0f)), k76Var.h, oz.z);
            boolean z = (i3 & 14) == 4 || b33Var.i(it6Var);
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new iq6(it6Var, (byte) 12);
                b33Var.k0(objP);
            }
            ll5 ll5VarZ = eh9.Z(ll5VarH, false, null, null, (f13) objP, 15);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarZ);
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
            int iOrdinal = tm5Var.ordinal();
            if (iOrdinal == 0) {
                i2 = R.string.poster_make_video;
            } else if (iOrdinal == 1) {
                i2 = R.string.poster_make_motion_photo;
            } else {
                if (iOrdinal != 2) {
                    k91.d();
                    return;
                }
                i2 = R.string.poster_make_picture;
            }
            z69.b(un9.i(i2, b33Var), null, k76Var.j, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(i89.b)).k, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 0, 0, 131066);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(it6Var, tm5Var, i, (byte) 8);
        }
    }

    public static ArrayList j0(w24 w24Var) {
        Object tg7Var;
        if (w24Var == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = w24Var.X.iterator();
        while (it.hasNext()) {
            try {
                tg7Var = (au4) yo4.a.a(au4.Companion.serializer(), (h34) it.next());
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            au4 au4Var = (au4) tg7Var;
            if (au4Var == null || rp8.e0(au4Var.a) || rp8.e0(au4Var.b.a)) {
                au4Var = null;
            }
            if (au4Var != null) {
                arrayList.add(au4Var);
            }
        }
        return arrayList;
    }

    public static final void k(it6 it6Var, ip6 ip6Var, lf1 lf1Var, int i) {
        b33 b33Var;
        String strJ;
        Object ir6Var;
        boolean z;
        boolean z2;
        ne1 ne1Var;
        ne1 ne1Var2;
        k76 k76Var;
        il5 il5Var;
        do3 do3Var;
        char c2;
        ip6 ip6Var2 = ip6Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-198891736);
        int i2 = (b33Var2.i(it6Var) ? 4 : 2) | i | (b33Var2.g(ip6Var2) ? 32 : 16);
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            k76 k76Var2 = (k76) b33Var2.k(i89.a);
            int i3 = (int) (ip6Var2.b * 100.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            il5 il5Var2 = il5.b;
            ll5 ll5VarB = bi1.B(b33Var2, il5Var2);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z3 = b33Var2.T;
            do3 do3Var2 = p74.W0;
            if (z3) {
                b33Var2.l(do3Var2);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var3 = t.O0;
            nl8.B(b33Var2, ne1Var3, el7VarA);
            ne1 ne1Var4 = t.N0;
            nl8.B(b33Var2, ne1Var4, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var5 = t.P0;
            nl8.B(b33Var2, ne1Var5, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var6 = t.M0;
            nl8.B(b33Var2, ne1Var6, ll5VarB);
            int iOrdinal = ip6Var2.a.ordinal();
            if (iOrdinal == 0) {
                b33Var2.b0(240751037);
                strJ = un9.j(R.string.poster_making_video, new Object[]{Integer.valueOf(i3)}, b33Var2);
                b33Var2.q(false);
            } else if (iOrdinal == 1) {
                b33Var2.b0(240754084);
                strJ = un9.j(R.string.poster_making_motion_photo, new Object[]{Integer.valueOf(i3)}, b33Var2);
                b33Var2.q(false);
            } else {
                if (iOrdinal != 2) {
                    throw yf9.c(b33Var2, 240749380, false);
                }
                strJ = um2.h(b33Var2, 240757178, R.string.poster_making_picture, b33Var2, false);
            }
            rb2 rb2Var = i89.b;
            z69.b(strJ, new e84(1.0f, true), k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).c, b33Var2, 0, 0, 131064);
            String strI = un9.i(R.string.poster_cancel, b33Var2);
            b89 b89Var = ((dh9) b33Var2.k(rb2Var)).c;
            long j = k76Var2.h;
            ll5 ll5VarB2 = rr5.B(il5Var2, hk7.a(50));
            boolean z4 = (i2 & 14) == 4 || b33Var2.i(it6Var);
            Object objP = b33Var2.P();
            if (z4 || objP == kf1.a) {
                z = false;
                z2 = true;
                ne1Var = ne1Var3;
                ne1Var2 = ne1Var6;
                k76Var = k76Var2;
                il5Var = il5Var2;
                do3Var = do3Var2;
                c2 = 0;
                ir6Var = new ir6(0, it6Var, it6.class, "cancelExport", "cancelExport()V", 0, (byte) 2);
                b33Var2.k0(ir6Var);
            } else {
                z = false;
                ir6Var = objP;
                il5Var = il5Var2;
                ne1Var = ne1Var3;
                ne1Var2 = ne1Var6;
                k76Var = k76Var2;
                z2 = true;
                do3Var = do3Var2;
                c2 = 0;
            }
            ne1 ne1Var7 = ne1Var;
            k76 k76Var3 = k76Var;
            ne1 ne1Var8 = ne1Var2;
            z69.b(strI, rr5.g0(eh9.Z(ll5VarB2, false, null, null, (f13) ((h23) ir6Var), 15), 10.0f, 8.0f), j, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var2, 0, 0, 131064);
            b33Var = b33Var2;
            il5 il5Var3 = il5Var;
            wl1.v(b33Var, z2, il5Var3, 8.0f, b33Var);
            ll5 ll5VarB3 = rr5.B(l68.h(l68.f(il5Var3, 1.0f), 4.0f), hk7.a(50));
            long j2 = k76Var3.n ? 6663208139845795840L : 2988270843911471104L;
            bf3 bf3Var = oz.z;
            ll5 ll5VarH = bi1.h(ll5VarB3, j2, bf3Var);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var7, b85VarC);
            nl8.B(b33Var, ne1Var4, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var5, b33Var);
            nl8.B(b33Var, ne1Var8, ll5VarB4);
            ip6Var2 = ip6Var;
            de0.a(bi1.h(rr5.B(l68.c(l68.f(il5Var3, A(ip6Var2.b, 0.02f, 1.0f)), 1.0f), hk7.a(50)), k76Var3.h, bf3Var), b33Var, 0);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(it6Var, ip6Var2, i, (byte) 9);
        }
    }

    public static final k05 k0(long j, ya yaVar, w24 w24Var, boolean z) {
        Long lP;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (h34 h34Var : w24Var.X) {
            String strI = zr8.i(zr8.f(h34Var, "text"));
            if (strI != null && (lP = P(h34Var, "timestamp", "startTime", "start", "time")) != null) {
                long jLongValue = lP.longValue();
                Long lP2 = P(h34Var, "endtime", "endTime", "end");
                long jLongValue2 = lP2 != null ? lP2.longValue() : jLongValue;
                if (!rp8.e0(strI)) {
                    int length = sb.length();
                    sb.append(rp8.D0(strI).toString());
                    arrayList.add(new kd6(length, sb.length(), jLongValue, Math.max(jLongValue2, 1 + jLongValue)));
                    if (!tt3.o0(zr8.b(zr8.f(h34Var, "part")), Boolean.TRUE)) {
                        sb.append(' ');
                    }
                }
            }
        }
        String string = rp8.F0(sb.toString()).toString();
        if (string.length() == 0) {
            return null;
        }
        kd6 kd6Var = (kd6) i81.L0(arrayList);
        if (kd6Var != null) {
            j = kd6Var.c;
        }
        long j2 = j;
        kd6 kd6Var2 = (kd6) i81.S0(arrayList);
        long j3 = kd6Var2 != null ? kd6Var2.d : -1L;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((kd6) obj).b <= string.length()) {
                arrayList2.add(obj);
            }
        }
        return new k05(string, j2, j3, arrayList2, yaVar, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0112  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [int] */
    /* JADX WARN: Type inference failed for: r6v53 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(it6 it6Var, boolean z, lf1 lf1Var, int i) {
        it6 it6Var2;
        boolean z2;
        byte b2;
        b33 b33Var;
        boolean z3;
        vr6 vr6VarE;
        boolean z4;
        Object objP;
        vr6 vr6Var;
        il5 il5Var;
        int i2;
        il5 il5Var2;
        zh0 zh0Var;
        int i3;
        k76 k76Var;
        byte b3;
        ?? r6;
        b33 b33Var2;
        int i4;
        Object objP2;
        int i5;
        Object objP3;
        int i6;
        il5 il5Var3;
        ?? r0;
        tr6 tr6Var;
        zh0 zh0Var2;
        int i7;
        lm5 lm5Var;
        b33 b33Var3;
        b33 b33Var4;
        boolean z5;
        zq5 zq5Var;
        b33 b33Var5 = (b33) lf1Var;
        b33Var5.c0(1533962218);
        int i8 = i | (b33Var5.i(it6Var) ? 4 : 2) | (b33Var5.h(z) ? 32 : 16);
        byte b4 = 0;
        if (b33Var5.S(i8 & 1, (i8 & 19) != 18)) {
            k76 k76Var2 = (k76) b33Var5.k(i89.a);
            fp6 fp6VarS = it6Var.s();
            lm5 lm5Var2 = fp6VarS.o;
            List list = fp6VarS.b;
            cs6 cs6Var = fp6VarS.n;
            List list2 = cp6.a;
            List listB = cp6.b(cs6Var != null ? Long.valueOf(cs6Var.b) : null);
            s(R.string.poster_length, 0, b33Var5);
            Integer numValueOf = Integer.valueOf(it6Var.w());
            int i9 = i8 & 112;
            int i10 = i8 & 14;
            boolean z6 = (i9 == 32) | (i10 == 4 || b33Var5.i(it6Var));
            Object objP4 = b33Var5.P();
            zh0 zh0Var3 = kf1.a;
            if (z6 || objP4 == zh0Var3) {
                objP4 = new pr6(z, it6Var, b4);
                b33Var5.k0(objP4);
            }
            cv3.b(listB, numValueOf, (h13) objP4, null, false, new oq6((byte) 5), b33Var5, 0, 24);
            boolean z7 = cs6Var != null;
            if (cs6Var != null) {
                z3 = true;
                boolean z8 = cs6Var.e;
                List listF = cp6.f(z7, z8);
                vr6VarE = cp6.e(lm5Var2.c, cs6Var == null ? z3 : false, cs6Var == null && cs6Var.e == z3);
                s(R.string.poster_sound, 0, b33Var5);
                z4 = (i9 != 32) | (i10 != 4 || b33Var5.i(it6Var));
                objP = b33Var5.P();
                if (!z4 || objP == zh0Var3) {
                    objP = new pr6(z, it6Var, (byte) 2);
                    b33Var5.k0(objP);
                }
                cv3.b(listF, vr6VarE, (h13) objP, null, false, new oq6((byte) 6), b33Var5, 0, 24);
                vr6Var = vr6.Y;
                il5Var = il5.b;
                if (vr6VarE == vr6Var || list.isEmpty()) {
                    i2 = i10;
                    il5Var2 = il5Var;
                    zh0Var = zh0Var3;
                    i3 = i9;
                    k76Var = k76Var2;
                    b2 = 1;
                    b3 = 4;
                    r6 = 0;
                    b33Var5.b0(-180937416);
                    b33Var5.q(false);
                    b33Var2 = b33Var5;
                } else {
                    b33Var5.b0(-182524027);
                    int iB = B(lm5Var2.d, 0, list.size() - 1);
                    tr6 tr6Var2 = (tr6) list.get(iB);
                    if (list.size() > 1) {
                        b33Var5.b0(-182436886);
                        d6.j(b33Var5, l68.h(il5Var, 10.0f));
                        List listS1 = i81.s1(r55.Q(list));
                        Integer numValueOf2 = Integer.valueOf(iB);
                        boolean z9 = (i9 == 32) | (i10 == 4 || b33Var5.i(it6Var));
                        Object objP5 = b33Var5.P();
                        if (z9 || objP5 == zh0Var3) {
                            objP5 = new pr6(z, it6Var, (byte) 3);
                            b33Var5.k0(objP5);
                        }
                        i6 = i10;
                        i7 = i9;
                        zh0Var2 = zh0Var3;
                        lm5Var = lm5Var2;
                        tr6Var = tr6Var2;
                        il5Var3 = il5Var;
                        r0 = 0;
                        cv3.a(listS1, numValueOf2, (h13) objP5, new yf0((Object) fp6VarS, (byte) 18), null, null, false, !z, null, b33Var5, 0, 368);
                        b33 b33Var6 = b33Var5;
                        b33Var6.q(false);
                        b33Var3 = b33Var6;
                    } else {
                        i6 = i10;
                        il5Var3 = il5Var;
                        r0 = 0;
                        tr6Var = tr6Var2;
                        zh0Var2 = zh0Var3;
                        i7 = i9;
                        lm5Var = lm5Var2;
                        b33Var5.b0(-182085160);
                        b33Var5.q(false);
                        b33Var3 = b33Var5;
                    }
                    long jIntValue = (tr6Var.e != null ? r3.intValue() : r0) * 1000;
                    long jW = it6Var.w() * 1000;
                    long jD = cp6.d(lm5Var.e, it6.K(tr6Var.a), jW, jIntValue);
                    if (jIntValue > jW) {
                        b33Var3.b0(-181834215);
                        s(R.string.poster_song_start, r0, b33Var3);
                        Object objP6 = b33Var3.P();
                        if (objP6 == zh0Var2) {
                            objP6 = n62.N(null);
                            b33Var3.k0(objP6);
                        }
                        zq5 zq5Var2 = (zq5) objP6;
                        float f2 = jIntValue - jW;
                        el7 el7VarA = cl7.a(rw.c, t.t0, b33Var3, 48);
                        int iHashCode = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM = b33Var3.m();
                        il5 il5Var4 = il5Var3;
                        ll5 ll5VarB = bi1.B(b33Var3, il5Var4);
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
                        Float f3 = (Float) zq5Var2.getValue();
                        long jFloatValue = (f3 != null ? (long) f3.floatValue() : jD) / 1000;
                        if (jFloatValue < 0) {
                            jFloatValue = 0;
                        }
                        b33 b33Var7 = b33Var3;
                        i3 = i7;
                        il5Var2 = il5Var4;
                        k76Var = k76Var2;
                        zh0 zh0Var4 = zh0Var2;
                        z69.b(String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jFloatValue / 60), Long.valueOf(jFloatValue % 60)}, 2)), l68.o(il5Var4, 52.0f), k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(i89.b)).c, b33Var7, 48, 0, 131064);
                        Float f4 = (Float) zq5Var2.getValue();
                        float fA = A(f4 != null ? f4.floatValue() : jD, 0.0f, f2);
                        x31 x31Var = new x31(0.0f, f2);
                        boolean z10 = !z;
                        b2 = 1;
                        e84 e84Var = new e84(1.0f, true);
                        Object objP7 = b33Var7.P();
                        if (objP7 == zh0Var4) {
                            zq5Var = zq5Var2;
                            objP7 = new mq4(zq5Var, (byte) 26);
                            b33Var7.k0(objP7);
                        } else {
                            zq5Var = zq5Var2;
                        }
                        h13 h13Var = (h13) objP7;
                        i2 = i6;
                        boolean z11 = i2 == 4 || b33Var7.i(it6Var);
                        Object objP8 = b33Var7.P();
                        if (z11 || objP8 == zh0Var4) {
                            objP8 = new nq6(it6Var, zq5Var, b2);
                            b33Var7.k0(objP8);
                        }
                        zh0Var = zh0Var4;
                        b3 = 4;
                        rw.b(fA, h13Var, e84Var, x31Var, 0, z10, (f13) objP8, 0L, 0L, 0L, b33Var7, 48, 3984);
                        b33 b33Var8 = b33Var7;
                        b33Var8.q(true);
                        z5 = false;
                        b33Var8.q(false);
                        b33Var4 = b33Var8;
                    } else {
                        boolean z12 = r0;
                        zh0Var = zh0Var2;
                        i3 = i7;
                        i2 = i6;
                        il5Var2 = il5Var3;
                        k76Var = k76Var2;
                        b2 = 1;
                        b3 = 4;
                        b33Var3.b0(-180943368);
                        b33Var3.q(z12);
                        z5 = z12;
                        b33Var4 = b33Var3;
                    }
                    b33Var4.q(z5);
                    r6 = z5;
                    b33Var2 = b33Var4;
                }
                s(R.string.poster_quality, r6, b33Var2);
                List listT0 = it6Var.t0();
                Integer numValueOf3 = Integer.valueOf(it6Var.s0());
                int i11 = i3;
                i4 = (i11 != 32 ? b2 : (byte) 0) | ((i2 != b3 || b33Var2.i(it6Var)) ? b2 : (byte) 0);
                objP2 = b33Var2.P();
                zh0 zh0Var5 = zh0Var;
                if (i4 == 0 || objP2 == zh0Var5) {
                    objP2 = new pr6(z, it6Var, b3);
                    b33Var2.k0(objP2);
                }
                cv3.b(listT0, numValueOf3, (h13) objP2, null, false, new oq6((byte) 7), b33Var2, 0, 24);
                s(R.string.poster_fps, 0, b33Var2);
                ArrayList arrayListR0 = it6Var.r0();
                Integer numValueOf4 = Integer.valueOf(it6Var.q0());
                i5 = (i11 != 32 ? b2 : (byte) 0) | ((i2 != b3 || b33Var2.i(it6Var)) ? b2 : (byte) 0);
                objP3 = b33Var2.P();
                if (i5 == 0 || objP3 == zh0Var5) {
                    z2 = z;
                    objP3 = new pr6(z2, it6Var, b2);
                    b33Var2.k0(objP3);
                } else {
                    z2 = z;
                }
                cv3.b(arrayListR0, numValueOf4, (h13) objP3, null, false, new oq6(b3), b33Var2, 0, 24);
                d6.j(b33Var2, l68.h(il5Var2, 8.0f));
                List list3 = us9.a;
                g76 g76VarA = us9.a(it6Var.s().a, it6Var.s0());
                b33 b33Var9 = b33Var2;
                it6Var2 = it6Var;
                z69.b(un9.j(R.string.poster_video_info, new Object[]{Integer.valueOf(((Number) g76VarA.X).intValue()), Integer.valueOf(((Number) g76VarA.Y).intValue()), Integer.valueOf(it6Var.q0()), Integer.valueOf(it6Var.w())}, b33Var2), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var9, 0, 0, 131066);
                b33Var = b33Var9;
            } else {
                z3 = true;
            }
            List listF2 = cp6.f(z7, z8);
            if (cs6Var == null) {
                vr6VarE = cp6.e(lm5Var2.c, cs6Var == null ? z3 : false, cs6Var == null && cs6Var.e == z3);
                s(R.string.poster_sound, 0, b33Var5);
                if (i10 != 4) {
                    z4 = (i9 != 32) | (i10 != 4 || b33Var5.i(it6Var));
                    objP = b33Var5.P();
                    if (!z4) {
                        objP = new pr6(z, it6Var, (byte) 2);
                        b33Var5.k0(objP);
                        cv3.b(listF2, vr6VarE, (h13) objP, null, false, new oq6((byte) 6), b33Var5, 0, 24);
                        vr6Var = vr6.Y;
                        il5Var = il5.b;
                        if (vr6VarE == vr6Var) {
                            i2 = i10;
                            il5Var2 = il5Var;
                            zh0Var = zh0Var3;
                            i3 = i9;
                            k76Var = k76Var2;
                            b2 = 1;
                            b3 = 4;
                            r6 = 0;
                            b33Var5.b0(-180937416);
                            b33Var5.q(false);
                            b33Var2 = b33Var5;
                            s(R.string.poster_quality, r6, b33Var2);
                            List listT02 = it6Var.t0();
                            Integer numValueOf32 = Integer.valueOf(it6Var.s0());
                            int i112 = i3;
                            if (i2 != b3) {
                                i4 = (i112 != 32 ? b2 : (byte) 0) | ((i2 != b3 || b33Var2.i(it6Var)) ? b2 : (byte) 0);
                                objP2 = b33Var2.P();
                                zh0 zh0Var52 = zh0Var;
                                if (i4 == 0) {
                                    objP2 = new pr6(z, it6Var, b3);
                                    b33Var2.k0(objP2);
                                    cv3.b(listT02, numValueOf32, (h13) objP2, null, false, new oq6((byte) 7), b33Var2, 0, 24);
                                    s(R.string.poster_fps, 0, b33Var2);
                                    ArrayList arrayListR02 = it6Var.r0();
                                    Integer numValueOf42 = Integer.valueOf(it6Var.q0());
                                    if (i2 != b3) {
                                        i5 = (i112 != 32 ? b2 : (byte) 0) | ((i2 != b3 || b33Var2.i(it6Var)) ? b2 : (byte) 0);
                                        objP3 = b33Var2.P();
                                        if (i5 == 0) {
                                            z2 = z;
                                            objP3 = new pr6(z2, it6Var, b2);
                                            b33Var2.k0(objP3);
                                            cv3.b(arrayListR02, numValueOf42, (h13) objP3, null, false, new oq6(b3), b33Var2, 0, 24);
                                            d6.j(b33Var2, l68.h(il5Var2, 8.0f));
                                            List list32 = us9.a;
                                            g76 g76VarA2 = us9.a(it6Var.s().a, it6Var.s0());
                                            b33 b33Var92 = b33Var2;
                                            it6Var2 = it6Var;
                                            z69.b(un9.j(R.string.poster_video_info, new Object[]{Integer.valueOf(((Number) g76VarA2.X).intValue()), Integer.valueOf(((Number) g76VarA2.Y).intValue()), Integer.valueOf(it6Var.q0()), Integer.valueOf(it6Var.w())}, b33Var2), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var92, 0, 0, 131066);
                                            b33Var = b33Var92;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            it6Var2 = it6Var;
            z2 = z;
            b2 = 1;
            b33Var5.V();
            b33Var = b33Var5;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hq6(it6Var2, z2, i, b2);
        }
    }

    public static String l0(String str, List list) {
        str.getClass();
        list.getClass();
        i79 i79VarJ = j79.j(str, list);
        String strH = i79VarJ.a;
        if (strH.length() == 0) {
            strH = j79.h(str);
        }
        return rp8.D0(i81.Q0(i81.b1(r55.Y(strH), i81.j1(i79VarJ.b)), " ", null, null, null, 62)).toString();
    }

    public static final void m(String str, h13 h13Var, String str2, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1224315973);
        int i2 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.g(str2) ? 256 : 128) | (b33Var.i(f13Var) ? 2048 : 1024);
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new kv2();
                b33Var.k0(objP);
            }
            kv2 kv2Var = (kv2) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new vs4(kv2Var, null, (byte) 19);
                b33Var.k0(objP2);
            }
            mj7.W(b33Var, (v13) objP2, dj9.a);
            s22.b(str, h13Var, bi1.o(l68.f(il5.b, 1.0f), kv2Var), null, str2, false, 0, new k54(0, 0, 7, 119), false, null, b33Var, (i2 & 14) | 12582960 | ((i2 << 6) & 57344), 3944);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gh4((byte) 29, i, str, h13Var, str2, f13Var);
        }
    }

    public static final String m0(String str) {
        str.getClass();
        int i = 0;
        int i2 = -1;
        if (!rp8.R(str, ":", false)) {
            try {
                String ascii = IDN.toASCII(str);
                ascii.getClass();
                Locale locale = Locale.US;
                locale.getClass();
                String lowerCase = ascii.toLowerCase(locale);
                lowerCase.getClass();
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = lowerCase.charAt(i3);
                    if (tt3.s0(cCharAt, 31) <= 0 || tt3.s0(cCharAt, 127) >= 0 || rp8.b0(" #%/:?@[\\]", cCharAt, 0, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressI = (zp8.N(str, "[", false) && zp8.F(str, "]", false)) ? I(1, str.length() - 1, str) : I(0, str.length(), str);
        if (inetAddressI == null) {
            return null;
        }
        byte[] address = inetAddressI.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressI.getHostAddress();
            }
            throw new AssertionError(yf9.f('\'', "Invalid IPv6 address: '", str));
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < address.length) {
            int i6 = i4;
            while (i6 < 16 && address[i6] == 0 && address[i6 + 1] == 0) {
                i6 += 2;
            }
            int i7 = i6 - i4;
            if (i7 > i5 && i7 >= 4) {
                i2 = i4;
                i5 = i7;
            }
            i4 = i6 + 2;
        }
        tf0 tf0Var = new tf0();
        while (i < address.length) {
            if (i == i2) {
                tf0Var.n0(58);
                i += i5;
                if (i == 16) {
                    tf0Var.n0(58);
                }
            } else {
                if (i > 0) {
                    tf0Var.n0(58);
                }
                byte b2 = address[i];
                byte[] bArr = zn9.a;
                tf0Var.o0(((b2 & 255) << 8) | (address[i + 1] & 255));
                i += 2;
            }
        }
        return tf0Var.N();
    }

    public static final void n(it6 it6Var, lf1 lf1Var, int i) {
        it6 it6Var2;
        it6Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2054390919);
        int i2 = (b33Var.i(it6Var) ? 4 : 2) | i;
        boolean z = true;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            fp6 fp6VarS = it6Var.s();
            lm5 lm5Var = fp6VarS.o;
            jp6 jp6VarT = it6Var.t();
            boolean z2 = jp6VarT instanceof ip6;
            if ((i2 & 14) != 4 && !b33Var.i(it6Var)) {
                z = false;
            }
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new iq6(it6Var, (byte) 11);
                b33Var.k0(objP);
            }
            it6Var2 = it6Var;
            rw.a((f13) objP, false, rw.Y(-1967871962, new rz3(k76Var, lm5Var, z2, it6Var2, fp6VarS, jp6VarT), b33Var), b33Var, 3072);
        } else {
            it6Var2 = it6Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jf2(it6Var2, i, (byte) 19);
        }
    }

    public static ps3 n0(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new ps3(i, i2 - 1, 1);
        }
        ps3 ps3Var = ps3.h0;
        return ps3.h0;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(String str, String str2, Float f2, f13 f13Var, List list, lf1 lf1Var, int i, int i2) {
        f13 f13Var2;
        int i3;
        List list2;
        int i4;
        b33 b33Var;
        f13 f13Var3;
        List list3;
        zb7 zb7VarU;
        String strH;
        str.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1259706910);
        int i5 = (b33Var2.g(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i5 |= b33Var2.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= b33Var2.g(f2) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                f13Var2 = f13Var;
                i5 |= b33Var2.i(f13Var2) ? 2048 : 1024;
            }
            i3 = i2 & 16;
            if (i3 == 0) {
                i4 = i5 | 24576;
                list2 = list;
            } else {
                list2 = list;
                i4 = i5 | (b33Var2.g(list2) ? 16384 : 8192);
            }
            if (b33Var2.S(i4 & 1, (i4 & 9363) == 9362)) {
                b33Var = b33Var2;
                b33Var.V();
                f13Var3 = f13Var2;
                list3 = list2;
            } else {
                f13 f13Var4 = null;
                if (i6 != 0) {
                    strH = null;
                } else {
                    strH = null;
                    f13Var4 = f13Var2;
                }
                List list4 = i3 != 0 ? ge2.X : list2;
                boolean z = (i4 & 7168) == 2048;
                Object objP = b33Var2.P();
                if (z || objP == kf1.a) {
                    objP = new u50(f13Var4, (byte) 19);
                    b33Var2.k0(objP);
                }
                f13 f13Var5 = (f13) objP;
                if (f13Var4 != null) {
                    strH = um2.h(b33Var2, 602445481, R.string.library_cancel, b33Var2, false);
                } else {
                    b33Var2.b0(1495984283);
                    b33Var2.q(false);
                }
                b33Var = b33Var2;
                f(str, f13Var5, strH, false, f13Var4, null, false, false, false, null, rw.Y(1209005816, new hx4((Object) str2, (Object) f2, (Object) list4, (byte) 6), b33Var2), b33Var, (i4 & 14) | 1572864 | ((i4 << 3) & 57344), 1960);
                list3 = list4;
                f13Var3 = f13Var4;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new xp1(str, str2, f2, f13Var3, list3, i, i2, (byte) 2);
                return;
            }
            return;
        }
        i5 |= 3072;
        f13Var2 = f13Var;
        i3 = i2 & 16;
        if (i3 == 0) {
        }
        if (b33Var2.S(i4 & 1, (i4 & 9363) == 9362)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static int o0(float f2, int i) {
        return (((int) ((A(f2, 0.0f, 1.0f) * 255.0f) + 0.5f)) << 24) | (i & 16777215);
    }

    public static final void p(long j, b89 b89Var, v13 v13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-684938728);
        int i2 = (b33Var.f(j) ? 4 : 2) | i | (b33Var.g(b89Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= b33Var.i(v13Var) ? 256 : 128;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            rb2 rb2Var = z69.a;
            st3.e(new zz6[]{yi1.a.a(new p81(j)), rb2Var.a(((b89) b33Var.k(rb2Var)).d(b89Var))}, v13Var, b33Var, ((i2 >> 3) & 112) | 8);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new yz6(j, b89Var, v13Var, i, (byte) 0);
        }
    }

    public static final void q(bq bqVar, fk6 fk6Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        Object obj;
        b33 b33Var;
        zq5 zq5Var;
        bqVar.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-242807829);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var2.g(bqVar) : b33Var2.i(bqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var2.g(fk6Var) : b33Var2.i(fk6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            obj = f13Var;
            i2 |= b33Var2.i(obj) ? 256 : 128;
        } else {
            obj = f13Var;
        }
        int i3 = i2;
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            Object objP = b33Var2.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = n62.N(fk6Var.b);
                b33Var2.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            boolean z = ((i3 & 14) == 4 || ((i3 & 8) != 0 && b33Var2.i(bqVar))) | ((i3 & 112) == 32 || ((i3 & 64) != 0 && b33Var2.i(fk6Var))) | ((i3 & 896) == 256);
            Object objP2 = b33Var2.P();
            if (z || objP2 == obj2) {
                zq5Var = zq5Var2;
                Object ii6Var = new ii6((Object) bqVar, obj, (Object) zq5Var, (Object) fk6Var, (byte) 1);
                b33Var2.k0(ii6Var);
                objP2 = ii6Var;
            } else {
                zq5Var = zq5Var2;
            }
            f13 f13Var2 = (f13) objP2;
            String strI = un9.i(R.string.playlists_rename, b33Var2);
            String strI2 = un9.i(R.string.library_ok, b33Var2);
            boolean z2 = !rp8.e0((String) zq5Var.getValue());
            boolean zG = b33Var2.g(f13Var2);
            Object objP3 = b33Var2.P();
            if (zG || objP3 == obj2) {
                objP3 = new u50(f13Var2, (byte) 15);
                b33Var2.k0(objP3);
            }
            String strI3 = un9.i(R.string.library_cancel, b33Var2);
            e86 e86Var = di3.a;
            b33Var = b33Var2;
            f(strI, f13Var, strI2, z2, (f13) objP3, strI3, false, false, false, wl1.f(null, "edit"), rw.Y(566147221, new bo4(f13Var2, zq5Var, (byte) 24), b33Var2), b33Var, (i3 >> 3) & 112, 1472);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) bqVar, (Object) fk6Var, f13Var, i, (byte) 17);
        }
    }

    public static final void r(int i, lf1 lf1Var) {
        zb7 zb7VarU;
        uo7 uo7Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(401386220);
        if (!b33Var.S(i & 1, i != 0)) {
            b33Var.V();
        } else {
            if (!((Boolean) m52.n(gr7.b, b33Var).getValue()).booleanValue()) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    uo7Var = new uo7(i, (byte) 24);
                    zb7VarU.d = uo7Var;
                }
                return;
            }
            String strI = un9.i(R.string.seal_title, b33Var);
            String strI2 = un9.i(R.string.seal_text, b33Var);
            String strI3 = un9.i(R.string.look_ok, b33Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new e87((byte) 28);
                b33Var.k0(objP);
            }
            List listY = r55.Y(new d22(strI3, false, false, (f13) objP, 124));
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new e87((byte) 29);
                b33Var.k0(objP2);
            }
            s22.a(strI, strI2, listY, (f13) objP2, null, false, null, b33Var, 3072, 112);
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            uo7Var = new uo7(i, (byte) 25);
            zb7VarU.d = uo7Var;
        }
    }

    public static final void s(int i, int i2, lf1 lf1Var) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(409196121);
        int i3 = (b33Var2.e(i) ? 4 : 2) | i2;
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(un9.i(i, b33Var2), rr5.j0(il5.b, 0.0f, 14.0f, 0.0f, 6.0f, 5), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(i89.b)).j, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 48, 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zn3(i, i2, (byte) 9);
        }
    }

    public static final void t(fk6 fk6Var, String str, boolean z, bq bqVar, f13 f13Var, lf1 lf1Var, int i) {
        long j;
        String str2 = fk6Var.a;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-933273541);
        int i2 = i | (b33Var.g(fk6Var) ? 4 : 2) | (b33Var.g(str) ? 32 : 16) | (b33Var.h(z) ? 256 : 128) | (b33Var.i(bqVar) ? 2048 : 1024) | (b33Var.i(f13Var) ? 16384 : 8192);
        byte b2 = 0;
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            if (z) {
                b33Var.b0(772298242);
                j = ((k76) b33Var.k(i89.a)).b;
                b33Var.q(false);
            } else {
                b33Var.b0(772299782);
                b33Var.q(false);
                j = 0;
            }
            vm vmVarA = w58.a(j, null, "contains", b33Var, 384, 10);
            boolean zG = b33Var.g(str2);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                objP = bqVar.a().w().c(str2);
                b33Var.k0(objP);
            }
            zq5 zq5VarM = m52.m((js2) objP, ge2.X, b33Var, 48, 6);
            ll5 ll5VarH = bi1.h(rr5.B(rr5.g0(il5.b, 8.0f, 2.0f), hk7.b(16.0f)), ((p81) vmVarA.getValue()).a, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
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
            gf8.H(fk6Var.b, str, null, null, false, null, null, null, null, rw.Y(152896597, new xj6(fk6Var, zq5VarM, b2), b33Var), null, null, f13Var, b33Var, (i2 & 112) | 805306368, (i2 >> 6) & 896, 3580);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new b60((Object) fk6Var, (Object) str, z, (Object) bqVar, f13Var, i, (byte) 8);
        }
    }

    public static final void u(it6 it6Var, gp6 gp6Var, lf1 lf1Var, int i) {
        b33 b33Var;
        int i2;
        zh0 zh0Var;
        boolean z;
        int i3;
        k76 k76Var;
        Object ii6Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1501779000);
        byte b2 = 4;
        int i4 = i | (b33Var2.i(it6Var) ? 4 : 2) | (b33Var2.i(gp6Var) ? 32 : 16);
        byte b3 = 10;
        if (b33Var2.S(i4 & 1, (i4 & 19) != 18)) {
            k76 k76Var2 = (k76) b33Var2.k(i89.a);
            Context context = (Context) b33Var2.k(ch.b);
            Object objP = b33Var2.P();
            zh0 zh0Var2 = kf1.a;
            if (objP == zh0Var2) {
                objP = q42.P(context, true);
                b33Var2.k0(objP);
            }
            List<o18> list = (List) objP;
            q9 q9Var = new q9(b2);
            int i5 = i4 & 14;
            boolean z2 = i5 == 4 || b33Var2.i(it6Var);
            Object objP2 = b33Var2.P();
            if (z2 || objP2 == zh0Var2) {
                objP2 = new uq6(it6Var, b3);
                b33Var2.k0(objP2);
            }
            u55 u55VarI0 = k75.i0(q9Var, (h13) objP2, b33Var2, 0);
            int iOrdinal = gp6Var.a.ordinal();
            if (iOrdinal == 0) {
                i2 = R.string.poster_ready_video;
            } else if (iOrdinal == 1) {
                i2 = R.string.poster_ready_motion_photo;
            } else {
                if (iOrdinal != 2) {
                    k91.d();
                    return;
                }
                i2 = R.string.poster_ready_picture;
            }
            zh0 zh0Var3 = zh0Var2;
            boolean z3 = true;
            z69.b(un9.i(i2, b33Var2), null, k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).c, b33Var2, 0, 0, 131066);
            b33 b33Var3 = b33Var2;
            il5 il5Var = il5.b;
            ll5 ll5VarH0 = rr5.h0(st3.G(l68.f(il5Var, 1.0f), st3.E(b33Var3), true, false), 0.0f, 10.0f, 1);
            el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.s0, b33Var3, 6);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, ll5VarH0);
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
            b33Var3.b0(-1849967057);
            for (o18 o18Var : list) {
                p18 p18Var = o18Var.a;
                boolean z4 = p18Var == p18.WHATSAPP_STATUS ? z3 : false;
                String strI = un9.i(p18Var.X, b33Var3);
                b89 b89Var = ((dh9) b33Var3.k(i89.b)).c;
                long j = z4 ? k76Var2.j : k76Var2.e;
                ll5 ll5VarH = bi1.h(rr5.B(il5Var, hk7.b(14.0f)), z4 ? k76Var2.h : k76Var2.n ? 6663208139845795840L : 2988270843911471104L, oz.z);
                boolean zI = b33Var3.i(o18Var) | b33Var3.i(context) | b33Var3.i(u55VarI0) | (i5 == 4 || b33Var3.i(it6Var));
                Object objP3 = b33Var3.P();
                if (zI) {
                    zh0Var = zh0Var3;
                } else {
                    zh0Var = zh0Var3;
                    if (objP3 != zh0Var) {
                        z = 4;
                        ii6Var = objP3;
                        i3 = i5;
                        k76Var = k76Var2;
                    }
                    i5 = i3;
                    b33 b33Var4 = b33Var3;
                    z69.b(strI, rr5.g0(eh9.Z(ll5VarH, false, null, null, (f13) ii6Var, 15), 16.0f, 10.0f), j, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var4, 0, 24960, 110584);
                    il5Var = il5Var;
                    zh0Var3 = zh0Var;
                    k76Var2 = k76Var;
                    b33Var3 = b33Var4;
                    z3 = true;
                }
                i3 = i5;
                z = 4;
                k76Var = k76Var2;
                ii6Var = new ii6((Object) o18Var, context, (Object) u55VarI0, (Object) it6Var, (byte) 4);
                b33Var3.k0(ii6Var);
                i5 = i3;
                b33 b33Var42 = b33Var3;
                z69.b(strI, rr5.g0(eh9.Z(ll5VarH, false, null, null, (f13) ii6Var, 15), 16.0f, 10.0f), j, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var42, 0, 24960, 110584);
                il5Var = il5Var;
                zh0Var3 = zh0Var;
                k76Var2 = k76Var;
                b33Var3 = b33Var42;
                z3 = true;
            }
            il5 il5Var2 = il5Var;
            zh0 zh0Var4 = zh0Var3;
            b33Var3.q(false);
            b33Var3.q(true);
            String strI2 = un9.i(R.string.poster_make_again, b33Var3);
            b89 b89Var2 = ((dh9) b33Var3.k(i89.b)).c;
            long j2 = k76Var2.h;
            ll5 ll5VarB2 = rr5.B(il5Var2, hk7.a(50));
            boolean z5 = i5 == 4 || b33Var3.i(it6Var);
            Object objP4 = b33Var3.P();
            if (z5 || objP4 == zh0Var4) {
                objP4 = new iq6(it6Var, (byte) 13);
                b33Var3.k0(objP4);
            }
            b33Var = b33Var3;
            z69.b(strI2, rr5.h0(eh9.Z(ll5VarB2, false, null, null, (f13) objP4, 15), 0.0f, 8.0f, 1), j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var2, b33Var, 0, 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(it6Var, gp6Var, i, (byte) 10);
        }
    }

    public static int v(float f2, int i, int i2) {
        return w(i, i2, f2, 0) | (w(i, i2, f2, 16) << 16) | (-16777216) | (w(i, i2, f2, 8) << 8);
    }

    public static final int w(int i, int i2, float f2, int i3) {
        int i4 = (i2 >> i3) & 255;
        return B((int) (((i4 - r1) * f2) + ((i >> i3) & 255) + 0.5f), 0, 255);
    }

    public static zd9 x(Context context, zd9 zd9Var) {
        xd9 xd9Var = new xd9(zd9Var);
        xd9Var.j = -1;
        xd9Var.o = new ww1(context);
        xd9Var.i = -9223372036854775807L;
        xd9Var.p = new ka4(fm3.n("audio/mp4a-latm"), fm3.n("video/avc"), (byte) 8);
        String strK = tj5.k("audio/mp4a-latm");
        w02.C(tj5.g(strK), "Not an audio MIME type: %s", strK);
        xd9Var.b = strK;
        String strK2 = tj5.k("video/avc");
        w02.C(tj5.j(strK2), "Not a video MIME type: %s", strK2);
        xd9Var.c = strK2;
        return xd9Var.a();
    }

    public static final int y(int i, k05 k05Var, boolean z) {
        ya yaVar;
        if (!z || (yaVar = k05Var.e) == null) {
            return i;
        }
        int i2 = t05.a[yaVar.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? 5 : 3;
        }
        return 6;
    }

    public static double z(double d2, double d3, double d4) {
        if (d3 <= d4) {
            return d2 < d3 ? d3 : d2 > d4 ? d4 : d2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d4 + " is less than minimum " + d3 + '.');
    }

    public abstract void a0(Throwable th);

    public abstract void b0(aj0 aj0Var);

    public int hashCode() {
        switch (this.a) {
            case 26:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.a) {
            case 26:
                String strC = dd7.a(getClass()).c();
                strC.getClass();
                return strC;
            default:
                return super.toString();
        }
    }
}

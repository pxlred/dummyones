package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextPaint;
import android.util.Log;
import android.view.Window;
import android.widget.Toast;
import java.io.File;
import java.io.FileInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.logging.Logger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class js5 implements n98, x98, b30, io3, ui5, xq8, zz8, tm9, um9, n57 {
    public static volatile g76 F0;
    public static final js5 q0;
    public static final js5 r0;
    public static final js5 s0;
    public static final js5 t0;
    public static final js5 u0;
    public static final js5 v0;
    public final /* synthetic */ byte X;
    public static final js5 Y = new js5(0);
    public static final js5 Z = new js5(1);
    public static final js5 h0 = new js5(2);
    public static final js5 i0 = new js5(3);
    public static final js5 j0 = new js5(4);
    public static final js5 k0 = new js5(5);
    public static final js5 l0 = new js5(6);
    public static final js5 m0 = new js5(7);
    public static final js5 n0 = new js5(8);
    public static final js5 o0 = new js5(9);
    public static final js5 p0 = new js5(10);
    public static final js5 w0 = new js5(12);
    public static final js5 x0 = new js5(13);
    public static final js5 y0 = new js5(14);
    public static final js5 z0 = new js5(15);
    public static final js5 A0 = new js5(17);
    public static final js5 B0 = new js5(18);
    public static final js5 C0 = new js5(19);
    public static final js5 D0 = new js5(20);
    public static final js5 E0 = new js5(21);
    public static final /* synthetic */ js5 G0 = new js5(22);
    public static final js5 H0 = new js5(23);
    public static final js5 I0 = new js5(25);
    public static final js5 J0 = new js5(26);
    public static final js5 K0 = new js5(28);
    public static final js5 L0 = new js5(29);

    static {
        byte b = 11;
        q0 = new js5(b);
        r0 = new js5(b);
        s0 = new js5(b);
        t0 = new js5(b);
        u0 = new js5(b);
        v0 = new js5(b);
    }

    public /* synthetic */ js5(byte b) {
        this.X = b;
    }

    public static int A(float f, int i) {
        return Color.rgb(Color.red(i) + ((int) ((255 - r0) * f)), Color.green(i) + ((int) ((255 - r1) * f)), Color.blue(i) + ((int) ((255 - r4) * f)));
    }

    public static za6 B(za6 za6Var, r12 r12Var) {
        r12Var.getClass();
        int i = r12Var.a;
        boolean z = za6Var.a && i >= 31;
        return za6.a(za6Var, z, za6Var.b && z && i >= 33 && !r12Var.b, za6Var.c && i >= 31, false, za6Var.f && r12Var.f > 61.0f, 472);
    }

    public static boolean E(r12 r12Var) {
        r12Var.getClass();
        if (r12Var.a < 29 || r12Var.b) {
            return true;
        }
        long j = r12Var.d;
        return 1 <= j && j < 3072;
    }

    public static g76 F(Integer num, Integer num2, Integer num3, boolean z, boolean z2) {
        if (num == null || num.intValue() <= 0) {
            num = null;
        }
        if (num2 == null || num2.intValue() <= 0 || z) {
            num2 = null;
        }
        if (num3 == null || num3.intValue() <= 0) {
            num3 = null;
        }
        rc0 rc0Var = rc0.Y;
        if (z2 && num2 != null) {
            return new g76(num2, rc0Var);
        }
        if (num != null) {
            return new g76(num, rc0.X);
        }
        if (num2 != null) {
            return new g76(num2, rc0Var);
        }
        if (num3 != null) {
            return new g76(num3, rc0.Z);
        }
        return null;
    }

    public static nd6 G(String str, String str2, String str3, String str4, String str5) {
        str2.getClass();
        str3.getClass();
        return new nd6(u06.n(str, ":", str2), str, str2, str3, str4, str5, false, 0L);
    }

    public static m18 I(va8 va8Var) {
        if (tt3.o0(va8Var.h0, "rejected")) {
            return m18.o0;
        }
        int iOrdinal = va8Var.X.ordinal();
        return iOrdinal != 0 ? iOrdinal != 3 ? iOrdinal != 11 ? iOrdinal != 13 ? iOrdinal != 15 ? iOrdinal != 5 ? (iOrdinal == 6 || iOrdinal == 7) ? m18.i0 : m18.h0 : m18.Y : m18.m0 : m18.j0 : m18.k0 : m18.l0 : m18.Z;
    }

    public static String J(za7 za7Var) {
        za7Var.getClass();
        List listZ = r55.Z(za7Var.c, za7Var.d);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listZ) {
            if (!rp8.e0((String) obj)) {
                arrayList.add(obj);
            }
        }
        return i81.Q0(arrayList, " ", null, null, null, 62);
    }

    public static qq5 K(FileInputStream fileInputStream) throws nm1 {
        byte[] bArr;
        try {
            lu6 lu6VarO = lu6.o(fileInputStream);
            qq5 qq5Var = new qq5(false);
            hu6[] hu6VarArr = (hu6[]) Arrays.copyOf(new hu6[0], 0);
            qq5Var.b();
            if (hu6VarArr.length > 0) {
                hu6 hu6Var = hu6VarArr[0];
                throw null;
            }
            Map mapL = lu6VarO.l();
            mapL.getClass();
            for (Map.Entry entry : mapL.entrySet()) {
                String str = (String) entry.getKey();
                pu6 pu6Var = (pu6) entry.getValue();
                str.getClass();
                pu6Var.getClass();
                int iU = pu6Var.u();
                switch (iU == 0 ? -1 : iu6.a[wl1.D(iU)]) {
                    case -1:
                        throw new nm1("Value case is null.", null);
                    case 0:
                    default:
                        k91.d();
                        return null;
                    case 1:
                        qq5Var.d(new gu6(str), Boolean.valueOf(pu6Var.l()));
                        break;
                    case 2:
                        qq5Var.d(new gu6(str), Float.valueOf(pu6Var.p()));
                        break;
                    case 3:
                        qq5Var.d(new gu6(str), Double.valueOf(pu6Var.o()));
                        break;
                    case 4:
                        qq5Var.d(new gu6(str), Integer.valueOf(pu6Var.q()));
                        break;
                    case 5:
                        qq5Var.d(new gu6(str), Long.valueOf(pu6Var.r()));
                        break;
                    case 6:
                        qq5Var.d(new gu6(str), pu6Var.s());
                        break;
                    case 7:
                        gu6 gu6Var = new gu6(str);
                        ct3 ct3VarN = pu6Var.t().n();
                        ct3VarN.getClass();
                        qq5Var.d(gu6Var, i81.x1(ct3VarN));
                        break;
                    case 8:
                        gu6 gu6Var2 = new gu6(str);
                        bi0 bi0VarM = pu6Var.m();
                        int size = bi0VarM.size();
                        if (size == 0) {
                            bArr = dt3.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            bi0VarM.e(size, bArr2);
                            bArr = bArr2;
                        }
                        qq5Var.d(gu6Var2, bArr);
                        break;
                    case 9:
                        throw new nm1("Value not set.", null);
                }
            }
            return new qq5(new LinkedHashMap(qq5Var.a()), true);
        } catch (cu3 e) {
            throw new nm1("Unable to parse preferences proto.", e);
        }
    }

    public static boolean M(String str, String str2) {
        String strE0;
        String str3 = null;
        if (str2 != null && (strE0 = rp8.E0(rp8.u0(str2, "codecs=", ""), '\"', ' ')) != null && strE0.length() > 0) {
            str3 = strE0;
        }
        String strS = s(str2, str3);
        if (strS == null || str == null) {
            return false;
        }
        if (tt3.o0(str, "HE-AAC")) {
            str = "AAC";
        }
        if (tt3.o0(strS, "HE-AAC")) {
            strS = "AAC";
        }
        return str.equals(strS);
    }

    public static Intent O(Context context, String str) {
        Object tg7Var;
        context.getClass();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://music.youtube.com/search?q=" + Uri.encode(str))).setPackage(context.getPackageName());
        intent.getClass();
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            tg7Var = context.getPackageManager().queryIntentActivities(intent, 65536);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = ge2.X;
        }
        if (((List) tg7Var).isEmpty()) {
            return null;
        }
        return intent;
    }

    public static void R(Canvas canvas, Paint paint, TextPaint textPaint, RectF rectF, String str, String str2) {
        paint.setColor(Color.argb(22, 255, 255, 255));
        canvas.drawRoundRect(rectF, 36.0f, 36.0f, paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2.0f);
        paint.setColor(Color.argb(40, 255, 255, 255));
        canvas.drawRoundRect(rectF, 36.0f, 36.0f, paint);
        paint.setStyle(Paint.Style.FILL);
        Typeface typeface = Typeface.DEFAULT;
        textPaint.setTypeface(Typeface.create(typeface, 1));
        textPaint.setLetterSpacing(0.2f);
        textPaint.setTextSize(28.0f);
        textPaint.setColor(Color.argb(160, 255, 255, 255));
        canvas.drawText(str, rectF.centerX(), rectF.top + 58.0f, textPaint);
        textPaint.setLetterSpacing(0.0f);
        textPaint.setTextSize(84.0f);
        textPaint.setColor(-1);
        canvas.drawText(str2, rectF.centerX(), rectF.top + 150.0f, textPaint);
        textPaint.setTypeface(typeface);
    }

    public static void U(Object obj, vi9 vi9Var) {
        l33 l33VarA;
        Map mapA = ((qq5) obj).a();
        ju6 ju6VarN = lu6.n();
        for (Map.Entry entry : mapA.entrySet()) {
            gu6 gu6Var = (gu6) entry.getKey();
            Object value = entry.getValue();
            String str = gu6Var.a;
            if (value instanceof Boolean) {
                ou6 ou6VarV = pu6.v();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                ou6VarV.c();
                ((pu6) ou6VarV.Y).w(zBooleanValue);
                l33VarA = ou6VarV.a();
            } else if (value instanceof Float) {
                ou6 ou6VarV2 = pu6.v();
                float fFloatValue = ((Number) value).floatValue();
                ou6VarV2.c();
                ((pu6) ou6VarV2.Y).z(fFloatValue);
                l33VarA = ou6VarV2.a();
            } else if (value instanceof Double) {
                ou6 ou6VarV3 = pu6.v();
                double dDoubleValue = ((Number) value).doubleValue();
                ou6VarV3.c();
                ((pu6) ou6VarV3.Y).y(dDoubleValue);
                l33VarA = ou6VarV3.a();
            } else if (value instanceof Integer) {
                ou6 ou6VarV4 = pu6.v();
                int iIntValue = ((Number) value).intValue();
                ou6VarV4.c();
                ((pu6) ou6VarV4.Y).A(iIntValue);
                l33VarA = ou6VarV4.a();
            } else if (value instanceof Long) {
                ou6 ou6VarV5 = pu6.v();
                long jLongValue = ((Number) value).longValue();
                ou6VarV5.c();
                ((pu6) ou6VarV5.Y).B(jLongValue);
                l33VarA = ou6VarV5.a();
            } else if (value instanceof String) {
                ou6 ou6VarV6 = pu6.v();
                ou6VarV6.c();
                ((pu6) ou6VarV6.Y).C((String) value);
                l33VarA = ou6VarV6.a();
            } else if (value instanceof Set) {
                ou6 ou6VarV7 = pu6.v();
                mu6 mu6VarO = nu6.o();
                mu6VarO.c();
                ((nu6) mu6VarO.Y).l((Set) value);
                ou6VarV7.c();
                ((pu6) ou6VarV7.Y).D((nu6) mu6VarO.a());
                l33VarA = ou6VarV7.a();
            } else {
                if (!(value instanceof byte[])) {
                    qi0.p("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                ou6 ou6VarV8 = pu6.v();
                byte[] bArr = (byte[]) value;
                bi0 bi0VarC = bi0.c(bArr, 0, bArr.length);
                ou6VarV8.c();
                ((pu6) ou6VarV8.Y).x(bi0VarC);
                l33VarA = ou6VarV8.a();
            }
            ju6VarN.getClass();
            str.getClass();
            ju6VarN.c();
            ((lu6) ju6VarN.Y).m().put(str, (pu6) l33VarA);
        }
        lu6 lu6Var = (lu6) ju6VarN.a();
        int iA = lu6Var.a(null);
        Logger logger = f71.f;
        if (iA > 4096) {
            iA = 4096;
        }
        f71 f71Var = new f71(vi9Var, iA);
        lu6Var.b(f71Var);
        if (f71Var.d > 0) {
            f71Var.k();
        }
    }

    public static int n(int i, int i2) {
        return (i & 16777215) | (v62.B(i2, 0, 255) << 24);
    }

    public static bb6 p(r12 r12Var, boolean z) {
        int i;
        int i2;
        r12Var.getClass();
        bb6 bb6Var = bb6.Y;
        if (!z && !r12Var.b && (i = r12Var.a) >= 29) {
            long j = r12Var.d;
            if ((1 > j || j >= 3300) && (1 > (i2 = r12Var.c) || i2 >= 128)) {
                return (i < 33 || i2 < 256 || (r12Var.g < 31 && (j < 7000 || r12Var.e < 8 || r12Var.f < 89.0f))) ? bb6.Z : bb6.h0;
            }
        }
        return bb6Var;
    }

    public static Integer q(Long l, Long l2) {
        if (l != null && l.longValue() > 0 && l2 != null && l2.longValue() >= 1000) {
            long jLongValue = (l.longValue() * 8000) / l2.longValue();
            Long lValueOf = Long.valueOf(jLongValue);
            if (4000 > jLongValue || jLongValue >= 50000001) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                return Integer.valueOf((int) lValueOf.longValue());
            }
        }
        return null;
    }

    public static za6 r(bb6 bb6Var, r12 r12Var, boolean z) {
        r12Var.getClass();
        boolean z2 = r12Var.b;
        int iOrdinal = bb6Var.ordinal();
        if (iOrdinal == 0) {
            return r(p(r12Var, z), r12Var, false);
        }
        if (iOrdinal == 1) {
            return za6.k;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return B(za6.j, r12Var);
            }
            if (iOrdinal != 4) {
                k91.d();
                return null;
            }
        }
        boolean z3 = r12Var.a >= 33 && !z2 && r12Var.c >= 192;
        return B(new za6(z3, z3, !z2, !E(r12Var), true, true, true, true, !E(r12Var)), r12Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:128:?, code lost:
    
        return "HE-AAC";
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r8.equals("audio/webm") == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00cd, code lost:
    
        if (r8.equals("audio/mp4") == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d7, code lost:
    
        if (defpackage.zp8.N(r9, "opus", false) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d9, code lost:
    
        r0 = "audio/opus";
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00e1, code lost:
    
        if (defpackage.zp8.N(r9, "mp4a", false) == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00e3, code lost:
    
        r0 = "audio/mp4a-latm";
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00eb, code lost:
    
        if (defpackage.zp8.N(r9, "vorbis", false) == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ed, code lost:
    
        r0 = "audio/vorbis";
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00f5, code lost:
    
        if (defpackage.zp8.N(r9, "flac", false) == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00f7, code lost:
    
        r0 = "audio/flac";
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00fc, code lost:
    
        return s(r0, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x010f, code lost:
    
        if (r8.equals("audio/aac") == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0116, code lost:
    
        if (r8.equals("audio/mp4a-latm") == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x011f, code lost:
    
        if (defpackage.zp8.N(r9, "mp4a.40.5", false) != false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0127, code lost:
    
        if (defpackage.zp8.N(r9, "mp4a.40.29", false) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x012a, code lost:
    
        return "AAC";
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x012d, code lost:
    
        return "HE-AAC";
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String s(String str, String str2) {
        String string;
        String lowerCase;
        String strE0;
        String str3 = null;
        if (str != null && (string = rp8.D0(rp8.w0(str, ';')).toString()) != null) {
            Locale locale = Locale.ROOT;
            String lowerCase2 = string.toLowerCase(locale);
            lowerCase2.getClass();
            if (lowerCase2.length() <= 0) {
                lowerCase2 = null;
            }
            if (lowerCase2 != null) {
                if (str2 == null || (strE0 = rp8.E0(str2, '\"', ' ')) == null) {
                    lowerCase = null;
                } else {
                    lowerCase = strE0.toLowerCase(locale);
                    lowerCase.getClass();
                }
                if (lowerCase == null) {
                    lowerCase = "";
                }
                switch (lowerCase2.hashCode()) {
                    case -1606874997:
                        if (lowerCase2.equals("audio/amr-wb")) {
                            return "AMR-WB";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                            String upperCase = rp8.t0('/', lowerCase2, lowerCase2).toUpperCase(locale);
                            upperCase.getClass();
                            return upperCase;
                        }
                        break;
                    case -1003765268:
                        if (lowerCase2.equals("audio/vorbis")) {
                            return "Vorbis";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case -586683234:
                        if (lowerCase2.equals("audio/x-wav")) {
                            return "WAV";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case -432836268:
                        if (lowerCase2.equals("audio/mpeg-l1")) {
                            return "MP2";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case -432836267:
                        if (lowerCase2.equals("audio/mpeg-l2")) {
                            return "MP2";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case -53558318:
                        break;
                    case 187078282:
                        break;
                    case 187078296:
                        if (lowerCase2.equals("audio/ac3")) {
                            return "AC-3";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case 187090232:
                        break;
                    case 187094639:
                        if (lowerCase2.equals("audio/raw")) {
                            return "WAV";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case 187099443:
                        if (lowerCase2.equals("audio/wav")) {
                            return "WAV";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case 1503095341:
                        if (lowerCase2.equals("audio/3gpp")) {
                            return "AMR";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case 1504470054:
                        if (lowerCase2.equals("audio/alac")) {
                            return "ALAC";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case 1504578661:
                        if (lowerCase2.equals("audio/eac3")) {
                            return "E-AC-3";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case 1504619009:
                        if (lowerCase2.equals("audio/flac")) {
                            return "FLAC";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case 1504831518:
                        if (lowerCase2.equals("audio/mpeg")) {
                            return "MP3";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case 1504891608:
                        if (lowerCase2.equals("audio/opus")) {
                            return "Opus";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case 1505115538:
                        if (lowerCase2.equals("audio/wave")) {
                            return "WAV";
                        }
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                    case 1505118770:
                        break;
                    default:
                        if (zp8.N(lowerCase2, "audio/", false)) {
                        }
                        break;
                }
            }
        }
        return null;
    }

    public static r49 u(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        return z(((h75) b33Var.k(j75.b)).a, b33Var);
    }

    public static r49 v(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, lf1 lf1Var, int i) {
        long jD = (i & 1) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j;
        long jD2 = (i & 2) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j2;
        di7 di7Var = l91.u;
        long jD3 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD4 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD5 = (i & 16) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var) : j3;
        long jD6 = (i & 32) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var) : j4;
        long jD7 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD8 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD9 = (i & 256) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var) : j5;
        long jD10 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD11 = (i & 2048) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var) : j6;
        long jD12 = (i & 4096) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var) : j7;
        long jD13 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD14 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD15 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD16 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD17 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD18 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD19 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD20 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD21 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD22 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD23 = (8388608 & i) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var) : j8;
        long jD24 = (i & 16777216) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var) : j9;
        long jD25 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD26 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD27 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD28 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD29 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD30 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD31 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD32 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD33 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD34 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD35 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD36 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD37 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD38 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD39 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD40 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD41 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        long jD42 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
        b33 b33Var = (b33) lf1Var;
        return z(((h75) b33Var.k(j75.b)).a, b33Var).b(jD, jD2, jD3, jD4, jD5, jD6, jD7, jD8, jD9, jD10, null, jD11, jD12, jD13, jD14, jD15, jD16, jD17, jD18, jD19, jD20, jD21, jD22, jD23, jD24, jD25, jD26, jD27, jD28, jD29, jD30, jD31, jD32, jD33, jD34, jD35, jD36, jD37, jD38, jD39, jD40, jD41, jD42);
    }

    public static mg1 w(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 85708) {
            return iHashCode != 2011533 ? mg1.Y : mg1.Y;
        }
        if (str.equals("WAV")) {
            return mg1.Z;
        }
        return mg1.X;
    }

    public static void x(Canvas canvas, fr2 fr2Var, boolean z, float f, float f2, float f3, float f4) {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
        float[] fArr = er2.J;
        dr2 dr2Var = new dr2(fr2Var, z, jFloatToRawIntBits, v62.A((Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) - 20.0f) / 70.0f, 0.3f, 1.0f), false);
        lt0 lt0Var = new lt0();
        v02 v02VarG = w02.g();
        wf wfVarA = xf.a(canvas);
        kt0 kt0Var = lt0Var.X;
        r02 r02Var = kt0Var.a;
        y64 y64Var = kt0Var.b;
        it0 it0Var = kt0Var.c;
        long j = kt0Var.d;
        kt0Var.a = v02VarG;
        kt0Var.b = y64.X;
        kt0Var.c = wfVarA;
        kt0Var.d = (Float.floatToRawIntBits(1080.0f) << 32) | (Float.floatToRawIntBits(1920.0f) & 4294967295L);
        wfVarA.i();
        eq eqVar = lt0Var.Y;
        ((n85) eqVar.Y).J(f, f2);
        try {
            dr2.a(dr2Var, lt0Var, 0.18f, 2);
            ((n85) eqVar.Y).J(-f, -f2);
            wfVarA.q();
            kt0Var.a = r02Var;
            kt0Var.b = y64Var;
            kt0Var.c = it0Var;
            kt0Var.d = j;
        } catch (Throwable th) {
            ((n85) eqVar.Y).J(-f, -f2);
            throw th;
        }
    }

    public static r49 z(b91 b91Var, lf1 lf1Var) {
        r49 r49VarB = b91Var.e0;
        if (r49VarB == null) {
            b33 b33Var = (b33) lf1Var;
            b33Var.b0(390452338);
            b33Var.q(false);
            r49VarB = null;
        } else {
            b33 b33Var2 = (b33) lf1Var;
            b33Var2.b0(390452339);
            t79 t79Var = (t79) b33Var2.k(u79.a);
            if (!tt3.o0(r49VarB.k, t79Var)) {
                r49VarB = r49VarB.b(r49VarB.a, r49VarB.b, r49VarB.c, r49VarB.d, r49VarB.e, r49VarB.f, r49VarB.g, r49VarB.h, r49VarB.i, r49VarB.j, t79Var, r49VarB.l, r49VarB.m, r49VarB.n, r49VarB.o, r49VarB.p, r49VarB.q, r49VarB.r, r49VarB.s, r49VarB.t, r49VarB.u, r49VarB.v, r49VarB.w, r49VarB.x, r49VarB.y, r49VarB.z, r49VarB.A, r49VarB.B, r49VarB.C, r49VarB.D, r49VarB.E, r49VarB.F, r49VarB.G, r49VarB.H, r49VarB.I, r49VarB.J, r49VarB.K, r49VarB.L, r49VarB.M, r49VarB.N, r49VarB.O, r49VarB.P, r49VarB.Q);
                b91Var.e0 = r49VarB;
            }
            b33Var2.q(false);
        }
        if (r49VarB != null) {
            b33 b33Var3 = (b33) lf1Var;
            b33Var3.b0(-1788515437);
            b33Var3.q(false);
            return r49VarB;
        }
        b33 b33Var4 = (b33) lf1Var;
        b33Var4.b0(-1788321191);
        r49 r49Var = new r49(f91.c(b91Var, 17), f91.c(b91Var, 17), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 17), 0L, 0L, 0L, 0L, f91.c(b91Var, 25), f91.c(b91Var, 1), (t79) b33Var4.k(u79.a), f91.c(b91Var, 25), f91.c(b91Var, 23), p81.c(f91.c(b91Var, 17), 0.12f), f91.c(b91Var, 1), f91.c(b91Var, 18), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 18), f91.c(b91Var, 18), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 1), f91.c(b91Var, 25), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 1), f91.c(b91Var, 18), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 18), f91.c(b91Var, 18), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.38f), f91.c(b91Var, 1), f91.c(b91Var, 18), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 18), 0.38f), f91.c(b91Var, 18), f91.c(b91Var, 18), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 18), 0.38f), f91.c(b91Var, 18));
        b91Var.e0 = r49Var;
        b33Var4.q(false);
        return r49Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x008e, code lost:
    
        if (r0 == r13) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object C(bq bqVar, String str, fk1 fk1Var) throws z08 {
        ol6 ol6Var;
        bq bqVar2;
        m18 m18VarI;
        if (fk1Var instanceof ol6) {
            ol6Var = (ol6) fk1Var;
            int i = ol6Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ol6Var.k0 = i - Integer.MIN_VALUE;
            } else {
                ol6Var = new ol6(this, fk1Var);
            }
        }
        ol6 ol6Var2 = ol6Var;
        Object objA = ol6Var2.i0;
        int i2 = ol6Var2.k0;
        m18 m18Var = m18.Y;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objA);
            try {
                ta8 ta8Var = ta8.a;
                ol6Var2.h0 = bqVar;
                ol6Var2.k0 = 1;
                objA = ta8.a(bqVar, "GET", "/v1/playlists/" + str, null, null, ol6Var2, 40);
                if (objA != obj) {
                    bqVar2 = bqVar;
                }
            } catch (va8 e) {
                e = e;
                bqVar2 = bqVar;
                m18VarI = I(e);
                if (m18VarI == m18Var) {
                }
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA);
            if (tt3.o0(objA, Boolean.FALSE)) {
                m18Var = m18.X;
            }
            throw new z08(m18Var);
        }
        bqVar2 = ol6Var2.h0;
        try {
            x32.R(objA);
        } catch (va8 e2) {
            e = e2;
            m18VarI = I(e);
            if (m18VarI == m18Var) {
                throw new z08(m18VarI);
            }
            ol6Var2.h0 = null;
            ol6Var2.k0 = 2;
            objA = P(bqVar2, "playlist_share", ol6Var2);
        }
        s28 s28VarK = xl6.a.k(((pa8) objA).b);
        if (s28VarK != null) {
            return s28VarK;
        }
        throw new z08(m18.h0);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable D(bq bqVar, fk1 fk1Var) throws z08 {
        pl6 pl6Var;
        if (fk1Var instanceof pl6) {
            pl6Var = (pl6) fk1Var;
            int i = pl6Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                pl6Var.l0 = i - Integer.MIN_VALUE;
            } else {
                pl6Var = new pl6(this, fk1Var);
            }
        }
        pl6 pl6Var2 = pl6Var;
        Object objA = pl6Var2.j0;
        int i2 = pl6Var2.l0;
        boolean z = true;
        try {
            if (i2 == 0) {
                x32.R(objA);
                ta8 ta8Var = ta8.a;
                pl6Var2.h0 = this;
                pl6Var2.i0 = true;
                pl6Var2.l0 = 1;
                objA = ta8.a(bqVar, "GET", "/v1/users/me/playlists", null, null, pl6Var2, 56);
                jm1 jm1Var = jm1.X;
                if (objA == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = pl6Var2.i0;
                this = pl6Var2.h0;
                x32.R(objA);
            }
            xl6 xl6Var = xl6.a;
            ArrayList arrayListH = xl6.h(((pa8) objA).b);
            if (arrayListH != null) {
                return arrayListH;
            }
            throw new z08(m18.h0);
        } catch (va8 e) {
            this.getClass();
            m18 m18VarI = I(e);
            if (m18VarI == m18.Y && z) {
                m18VarI = m18.X;
            }
            throw new z08(m18VarI);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object H(Context context, bq bqVar, th6 th6Var, za7 za7Var, fk1 fk1Var) {
        hf6 hf6Var;
        th6 th6Var2;
        za7 za7Var2;
        mw1 mw1Var;
        w52 w52Var;
        Object tg7Var;
        oc9 oc9Var;
        oc9 oc9Var2;
        Context context2;
        oc9 oc9Var3;
        Context context3 = context;
        if (fk1Var instanceof hf6) {
            hf6Var = (hf6) fk1Var;
            int i = hf6Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hf6Var.n0 = i - Integer.MIN_VALUE;
            } else {
                hf6Var = new hf6(this, fk1Var);
            }
        }
        Object objX0 = hf6Var.l0;
        int i2 = hf6Var.n0;
        byte b = 2;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(objX0);
                String strJ = J(za7Var);
                Intent intentO = O(context3, strJ);
                if (intentO != null) {
                    try {
                        context3.startActivity(intentO);
                        tg7Var = dj9.a;
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    if (!(tg7Var instanceof tg7)) {
                        return Boolean.TRUE;
                    }
                }
                try {
                    px1 px1Var = w32.a;
                    mw1Var = mw1.Z;
                    w52Var = new w52(bqVar, strJ, ek1Var, (byte) 4);
                    hf6Var.h0 = context3;
                    th6Var2 = th6Var;
                } catch (Exception unused) {
                    th6Var2 = th6Var;
                }
                try {
                    hf6Var.i0 = th6Var2;
                    za7Var2 = za7Var;
                    try {
                        hf6Var.j0 = za7Var2;
                        hf6Var.n0 = 1;
                        objX0 = rr5.x0(mw1Var, w52Var, hf6Var);
                    } catch (Exception unused2) {
                        oc9Var = null;
                        if (oc9Var != null) {
                        }
                        jr jrVar = new jr(th6Var2, ek1Var, b);
                        hf6Var.h0 = context3;
                        hf6Var.i0 = th6Var2;
                        hf6Var.j0 = null;
                        hf6Var.k0 = oc9Var2;
                        hf6Var.n0 = 2;
                        objX0 = c0a.x(5000L, jrVar, hf6Var);
                        if (objX0 != jm1Var) {
                        }
                        return jm1Var;
                    }
                } catch (Exception unused3) {
                    za7Var2 = za7Var;
                    oc9Var = null;
                    if (oc9Var != null) {
                    }
                    jr jrVar2 = new jr(th6Var2, ek1Var, b);
                    hf6Var.h0 = context3;
                    hf6Var.i0 = th6Var2;
                    hf6Var.j0 = null;
                    hf6Var.k0 = oc9Var2;
                    hf6Var.n0 = 2;
                    objX0 = c0a.x(5000L, jrVar2, hf6Var);
                    if (objX0 != jm1Var) {
                    }
                    return jm1Var;
                }
                if (objX0 == jm1Var) {
                    return jm1Var;
                }
                oc9Var = (oc9) objX0;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oc9Var3 = hf6Var.k0;
                    th6Var2 = hf6Var.i0;
                    context2 = hf6Var.h0;
                    x32.R(objX0);
                    y95 y95Var = (y95) objX0;
                    if (oc9Var3 != null || y95Var == null) {
                        Toast.makeText(context2, R.string.recognition_not_found, 0).show();
                        return Boolean.FALSE;
                    }
                    th6Var2.l(oc9Var3);
                    return Boolean.TRUE;
                }
                za7 za7Var3 = hf6Var.j0;
                th6Var2 = hf6Var.i0;
                Context context4 = hf6Var.h0;
                try {
                    x32.R(objX0);
                    za7Var2 = za7Var3;
                    context3 = context4;
                    oc9Var = (oc9) objX0;
                } catch (Exception unused4) {
                    za7Var2 = za7Var3;
                    context3 = context4;
                    oc9Var = null;
                    if (oc9Var != null) {
                    }
                    jr jrVar22 = new jr(th6Var2, ek1Var, b);
                    hf6Var.h0 = context3;
                    hf6Var.i0 = th6Var2;
                    hf6Var.j0 = null;
                    hf6Var.k0 = oc9Var2;
                    hf6Var.n0 = 2;
                    objX0 = c0a.x(5000L, jrVar22, hf6Var);
                    if (objX0 != jm1Var) {
                    }
                    return jm1Var;
                }
            }
            if (oc9Var != null) {
                String str = za7Var2.f;
                if (str != null) {
                    String str2 = za7Var2.c;
                    List listY = r55.Y(new fv(za7Var2.d, null));
                    String str3 = za7Var2.h;
                    if (str3 == null) {
                        str3 = za7Var2.g;
                    }
                    oc9Var2 = new oc9(str, str2, listY, null, null, r55.a0(str3 != null ? new e99(str3, 400, 400) : null), false, false, null, null, false, null, null, 131032);
                } else {
                    oc9Var2 = null;
                }
            } else {
                oc9Var2 = oc9Var;
            }
            jr jrVar222 = new jr(th6Var2, ek1Var, b);
            hf6Var.h0 = context3;
            hf6Var.i0 = th6Var2;
            hf6Var.j0 = null;
            hf6Var.k0 = oc9Var2;
            hf6Var.n0 = 2;
            objX0 = c0a.x(5000L, jrVar222, hf6Var);
            if (objX0 != jm1Var) {
                context2 = context3;
                oc9Var3 = oc9Var2;
                y95 y95Var2 = (y95) objX0;
                if (oc9Var3 != null) {
                }
                Toast.makeText(context2, R.string.recognition_not_found, 0).show();
                return Boolean.FALSE;
            }
            return jm1Var;
        } catch (CancellationException e) {
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0205 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01be A[Catch: all -> 0x0041, TryCatch #3 {all -> 0x0041, blocks: (B:14:0x0038, B:87:0x01b5, B:89:0x01be, B:90:0x01c0, B:92:0x01c8, B:99:0x01d0, B:100:0x01d2, B:95:0x01cb, B:96:0x01cc, B:91:0x01c1), top: B:128:0x0038, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d0 A[Catch: all -> 0x0041, TryCatch #3 {all -> 0x0041, blocks: (B:14:0x0038, B:87:0x01b5, B:89:0x01be, B:90:0x01c0, B:92:0x01c8, B:99:0x01d0, B:100:0x01d2, B:95:0x01cb, B:96:0x01cc, B:91:0x01c1), top: B:128:0x0038, inners: #8 }] */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r8v8, types: [h13] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00fc -> B:133:0x0101). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object L(Window window, float f, j60 j60Var, fk1 fk1Var) throws Throwable {
        vc6 vc6Var;
        float f2;
        Object tg7Var;
        uc6 uc6Var;
        uc6 uc6Var2;
        j60 j60Var2;
        float f3;
        ArrayList arrayList;
        uc6 uc6Var3;
        long jLongValue;
        int i;
        h13 h13Var;
        long j;
        ArrayList arrayList2;
        uc6 uc6Var4;
        float f4;
        int i2;
        uc6 uc6Var5;
        uc6 uc6Var6;
        long j2;
        ?? r02;
        List listN1;
        long j3;
        float f5;
        List list;
        ArrayList arrayList3;
        float f6;
        uc6 uc6Var7;
        List arrayList4;
        if (fk1Var instanceof vc6) {
            vc6Var = (vc6) fk1Var;
            int i3 = vc6Var.q0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                vc6Var.q0 = i3 - Integer.MIN_VALUE;
            } else {
                vc6Var = new vc6(this, fk1Var);
            }
        }
        Object obj = vc6Var.o0;
        jm1 jm1Var = jm1.X;
        int i4 = vc6Var.q0;
        byte b = 16;
        int i5 = 2;
        boolean z = true;
        if (i4 != 0) {
            if (i4 == 1) {
                f2 = 1.0E9f;
                f3 = vc6Var.k0;
                ArrayList arrayList5 = vc6Var.j0;
                uc6 uc6Var8 = vc6Var.i0;
                ?? r8 = vc6Var.h0;
                try {
                    x32.R(obj);
                    arrayList = arrayList5;
                    uc6Var3 = uc6Var8;
                    j60Var2 = r8;
                    try {
                        jLongValue = ((Number) obj).longValue();
                        i = 0;
                        h13Var = j60Var2;
                        j = jLongValue;
                    } catch (Throwable th) {
                        th = th;
                        uc6Var2 = uc6Var3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    uc6Var2 = uc6Var8;
                }
            } else if (i4 == 2) {
                int i6 = vc6Var.n0;
                j = vc6Var.m0;
                jLongValue = vc6Var.l0;
                f4 = vc6Var.k0;
                f2 = 1.0E9f;
                arrayList2 = vc6Var.j0;
                uc6Var4 = vc6Var.i0;
                h13Var = vc6Var.h0;
                try {
                    x32.R(obj);
                    i2 = i6;
                    try {
                        try {
                            long jLongValue2 = ((Number) obj).longValue();
                            ArrayList arrayList6 = arrayList2;
                            j2 = (jLongValue2 - jLongValue) / 1000000;
                            if (j2 < 400) {
                                uc6Var5 = uc6Var6;
                                r02 = i2;
                            } else if (i2 != 0) {
                                uc6Var5 = uc6Var6;
                                arrayList6.add(new Long(jLongValue2 - j));
                                r02 = i2;
                            } else {
                                if (uc6Var6 != null) {
                                    uc6Var7 = uc6Var6;
                                    try {
                                        uc6Var7.b = z;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        uc6Var2 = uc6Var7;
                                    }
                                } else {
                                    uc6Var7 = uc6Var6;
                                }
                                r02 = z;
                                uc6Var5 = uc6Var7;
                            }
                            listN1 = i81.n1(20, arrayList6);
                            if (listN1.isEmpty()) {
                                try {
                                    float size = listN1.size() * f2;
                                    Iterator it = listN1.iterator();
                                    j3 = jLongValue;
                                    long jLongValue3 = 0;
                                    while (it.hasNext()) {
                                        jLongValue3 = ((Number) it.next()).longValue() + jLongValue3;
                                    }
                                    f5 = size / jLongValue3;
                                } catch (Throwable th4) {
                                    th = th4;
                                    uc6Var2 = uc6Var5;
                                    if (uc6Var2 != null) {
                                    }
                                    throw th;
                                }
                            } else {
                                j3 = jLongValue;
                                f5 = 0.0f;
                            }
                            h13Var.b(new sc6(v62.A(j2 / 3000.0f, 0.0f, 1.0f), f5));
                            if (j2 < 3000) {
                                if (uc6Var5 != null) {
                                    uc6Var5.b = false;
                                }
                                list = null;
                                vc6Var.h0 = null;
                                vc6Var.i0 = uc6Var5;
                                vc6Var.j0 = arrayList6;
                                vc6Var.k0 = f4;
                                vc6Var.l0 = j3;
                                vc6Var.m0 = jLongValue2;
                                vc6Var.n0 = r02;
                                vc6Var.q0 = 3;
                                if (s38.z0(120L, vc6Var) != jm1Var) {
                                    arrayList3 = arrayList6;
                                    f6 = f4;
                                    uc6Var2 = uc6Var5;
                                    long jA = (long) (f2 / v62.A(f6, 30.0f, 240.0f));
                                    if (uc6Var2 == null) {
                                    }
                                    if (arrayList4 == null) {
                                    }
                                    vy2 vy2VarP0 = kz7.p0(arrayList3, arrayList4, jA);
                                    if (uc6Var2 != null) {
                                    }
                                    return vy2VarP0;
                                }
                                return jm1Var;
                            }
                            jLongValue = j3;
                            j = jLongValue2;
                            b = 16;
                            z = true;
                            arrayList = arrayList6;
                            i = r02;
                            f3 = f4;
                            uc6Var3 = uc6Var5;
                            i5 = 2;
                        } catch (Throwable th5) {
                            th = th5;
                            uc6Var5 = uc6Var6;
                        }
                        uc6Var6 = uc6Var4;
                    } catch (Throwable th6) {
                        th = th6;
                        uc6Var5 = uc6Var4;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    uc6Var2 = uc6Var4;
                }
            } else {
                if (i4 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f6 = vc6Var.k0;
                arrayList3 = vc6Var.j0;
                uc6Var2 = vc6Var.i0;
                try {
                    x32.R(obj);
                    list = null;
                    f2 = 1.0E9f;
                    long jA2 = (long) (f2 / v62.A(f6, 30.0f, 240.0f));
                    if (uc6Var2 == null) {
                        synchronized (uc6Var2.c) {
                            arrayList4 = new ArrayList(uc6Var2.c);
                        }
                    } else {
                        arrayList4 = list;
                    }
                    if (arrayList4 == null) {
                        arrayList4 = ge2.X;
                    }
                    vy2 vy2VarP02 = kz7.p0(arrayList3, arrayList4, jA2);
                    if (uc6Var2 != null) {
                        try {
                            uc6Var2.a.removeOnFrameMetricsAvailableListener(uc6Var2.e);
                        } catch (Throwable unused) {
                        }
                        uc6Var2.d.quitSafely();
                    }
                    return vy2VarP02;
                } catch (Throwable th8) {
                    th = th8;
                }
            }
            if (uc6Var2 != null) {
                try {
                    uc6Var2.a.removeOnFrameMetricsAvailableListener(uc6Var2.e);
                } catch (Throwable unused2) {
                }
                uc6Var2.d.quitSafely();
            }
            throw th;
        }
        f2 = 1.0E9f;
        x32.R(obj);
        if (window != null) {
            try {
                tg7Var = new uc6(window);
            } catch (Throwable th9) {
                tg7Var = new tg7(th9);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            uc6Var = (uc6) tg7Var;
        } else {
            uc6Var = null;
        }
        ArrayList arrayList7 = new ArrayList(512);
        try {
            r46 r46Var = new r46(b);
            j60Var2 = j60Var;
            vc6Var.h0 = j60Var2;
            vc6Var.i0 = uc6Var;
            vc6Var.j0 = arrayList7;
            vc6Var.k0 = f;
            vc6Var.q0 = 1;
            zl1 zl1Var = vc6Var.Y;
            zl1Var.getClass();
            Object objO0 = a52.H(zl1Var).o0(vc6Var, r46Var);
            if (objO0 != jm1Var) {
                uc6 uc6Var9 = uc6Var;
                obj = objO0;
                f3 = f;
                arrayList = arrayList7;
                uc6Var3 = uc6Var9;
                jLongValue = ((Number) obj).longValue();
                i = 0;
                h13Var = j60Var2;
                j = jLongValue;
            }
            return jm1Var;
        } catch (Throwable th10) {
            th = th10;
            uc6Var2 = uc6Var;
        }
        r46 r46Var2 = new r46(b);
        vc6Var.h0 = h13Var;
        vc6Var.i0 = uc6Var3;
        vc6Var.j0 = arrayList;
        vc6Var.k0 = f3;
        vc6Var.l0 = jLongValue;
        vc6Var.m0 = j;
        vc6Var.n0 = i;
        vc6Var.q0 = i5;
        zl1 zl1Var2 = vc6Var.Y;
        zl1Var2.getClass();
        Object objO02 = a52.H(zl1Var2).o0(vc6Var, r46Var2);
        if (objO02 != jm1Var) {
            arrayList2 = arrayList;
            uc6Var4 = uc6Var3;
            f4 = f3;
            i2 = i;
            obj = objO02;
            uc6Var6 = uc6Var4;
            long jLongValue22 = ((Number) obj).longValue();
            ArrayList arrayList62 = arrayList2;
            j2 = (jLongValue22 - jLongValue) / 1000000;
            if (j2 < 400) {
            }
            listN1 = i81.n1(20, arrayList62);
            if (listN1.isEmpty()) {
            }
            h13Var.b(new sc6(v62.A(j2 / 3000.0f, 0.0f, 1.0f), f5));
            if (j2 < 3000) {
            }
        }
        return jm1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x015f, code lost:
    
        if (r0 == r10) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object N(bq bqVar, String str, String str2, List list, String str3, fk1 fk1Var) {
        jl6 jl6Var;
        String str4;
        bq bqVar2;
        String str5;
        String str6;
        ArrayList arrayList;
        if (fk1Var instanceof jl6) {
            jl6Var = (jl6) fk1Var;
            int i = jl6Var.o0;
            if ((i & Integer.MIN_VALUE) != 0) {
                jl6Var.o0 = i - Integer.MIN_VALUE;
            } else {
                jl6Var = new jl6(this, fk1Var);
            }
        }
        jl6 jl6Var2 = jl6Var;
        Object objC = jl6Var2.m0;
        int i2 = jl6Var2.o0;
        byte b = 2;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objC);
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (hashSet.add(((oc9) obj).a)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                oc9 oc9Var = (oc9) obj2;
                oc9Var.getClass();
                String str7 = oc9Var.a;
                String str8 = oc9Var.b;
                String strC = oc9Var.c();
                List list2 = oc9Var.c;
                ArrayList arrayList4 = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    String str9 = ((fv) it.next()).b;
                    if (str9 != null) {
                        arrayList4.add(str9);
                    }
                }
                String strQ0 = i81.Q0(arrayList4, ",", null, null, null, 62);
                ad adVar = oc9Var.d;
                String str10 = adVar != null ? adVar.b : null;
                String str11 = adVar != null ? adVar.a : null;
                Integer num = oc9Var.e;
                e99 e99VarJ0 = o42.j0(300, oc9Var.f);
                arrayList3.add(new xb8(str7, str8, strC, strQ0, str10, str11, num, e99VarJ0 != null ? o42.q0(e99VarJ0, 544) : null, oc9Var.g, oc9Var.h, null, null, null, false, false, false, 523264));
            }
            nu8 nu8VarB = bqVar.a().B();
            jl6Var2.h0 = bqVar;
            jl6Var2.i0 = str;
            jl6Var2.j0 = str2;
            str4 = str3;
            jl6Var2.k0 = str4;
            jl6Var2.l0 = arrayList3;
            jl6Var2.o0 = 1;
            if (sd0.V(jl6Var2, new rm8(nu8VarB, arrayList3, b), nu8VarB.a, false, true) != jm1Var) {
                bqVar2 = bqVar;
                str5 = str;
                str6 = str2;
                arrayList = arrayList3;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objC);
                return ((sk6) objC).a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ArrayList arrayList5 = jl6Var2.l0;
        String str12 = jl6Var2.k0;
        String str13 = jl6Var2.j0;
        String str14 = jl6Var2.i0;
        bq bqVar3 = jl6Var2.h0;
        x32.R(objC);
        str4 = str12;
        bqVar2 = bqVar3;
        str6 = str13;
        str5 = str14;
        arrayList = arrayList5;
        il6 il6Var = il6.a;
        jl6Var2.h0 = null;
        jl6Var2.i0 = null;
        jl6Var2.j0 = null;
        jl6Var2.k0 = null;
        jl6Var2.l0 = null;
        jl6Var2.o0 = 2;
        objC = il6Var.c(bqVar2, str5, false, arrayList, str4, str6, jl6Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object P(bq bqVar, String str, fk1 fk1Var) {
        ql6 ql6Var;
        xl6 xl6Var;
        String str2;
        long j;
        if (fk1Var instanceof ql6) {
            ql6Var = (ql6) fk1Var;
            int i = ql6Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ql6Var.m0 = i - Integer.MIN_VALUE;
            } else {
                ql6Var = new ql6(this, fk1Var);
            }
        }
        ql6 ql6Var2 = ql6Var;
        Object obj = ql6Var2.k0;
        jm1 jm1Var = jm1.X;
        int i2 = ql6Var2.m0;
        try {
            if (i2 == 0) {
                x32.R(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                g76 g76Var = F0;
                if (g76Var != null) {
                    Set set = (Set) g76Var.X;
                    if (jCurrentTimeMillis - ((Number) g76Var.Y).longValue() < 600000) {
                        return Boolean.valueOf(set.contains(str));
                    }
                }
                xl6 xl6Var2 = xl6.a;
                ta8 ta8Var = ta8.a;
                ql6Var2.h0 = str;
                ql6Var2.i0 = xl6Var2;
                ql6Var2.j0 = jCurrentTimeMillis;
                ql6Var2.m0 = 1;
                Object objA = ta8.a(bqVar, "GET", "/healthz", null, null, ql6Var2, 40);
                if (objA == jm1Var) {
                    return jm1Var;
                }
                xl6Var = xl6Var2;
                obj = objA;
                str2 = str;
                j = jCurrentTimeMillis;
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = ql6Var2.j0;
                xl6Var = ql6Var2.i0;
                str2 = ql6Var2.h0;
                x32.R(obj);
            }
            String str3 = ((pa8) obj).b;
            xl6Var.getClass();
            Set setC = xl6.c(str3);
            F0 = new g76(setC, new Long(j));
            return Boolean.valueOf(setC.contains(str2));
        } catch (va8 unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Q(bq bqVar, nd6 nd6Var, boolean z, fk1 fk1Var) {
        pd6 pd6Var;
        bq bqVar2 = bqVar;
        nd6 nd6Var2 = nd6Var;
        boolean z2 = z;
        if (fk1Var instanceof pd6) {
            pd6Var = (pd6) fk1Var;
            int i = pd6Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                pd6Var.m0 = i - Integer.MIN_VALUE;
            } else {
                pd6Var = new pd6(this, fk1Var);
            }
        }
        Object obj = pd6Var.k0;
        int i2 = pd6Var.m0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            md6 md6VarV = bqVar2.a().v();
            if (z2) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = nd6Var2.a;
                String str2 = nd6Var2.b;
                String str3 = nd6Var2.c;
                String str4 = nd6Var2.d;
                String str5 = nd6Var2.e;
                String str6 = nd6Var2.f;
                boolean z3 = nd6Var2.g;
                str.getClass();
                str2.getClass();
                str3.getClass();
                str4.getClass();
                nd6 nd6Var3 = new nd6(str, str2, str3, str4, str5, str6, z3, jCurrentTimeMillis);
                pd6Var.h0 = bqVar2;
                pd6Var.i0 = nd6Var2;
                pd6Var.j0 = z2;
                pd6Var.m0 = 1;
                Object objV = sd0.V(pd6Var, new z66(md6VarV, nd6Var3, (byte) 5), md6VarV.a, false, true);
                if (objV != jm1Var) {
                    objV = dj9Var;
                }
                if (objV != jm1Var) {
                }
            } else {
                String str7 = nd6Var2.a;
                pd6Var.h0 = bqVar2;
                pd6Var.i0 = nd6Var2;
                pd6Var.j0 = z2;
                pd6Var.m0 = 2;
                if (md6VarV.a(str7, pd6Var) != jm1Var) {
                }
            }
            return jm1Var;
        }
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z4 = pd6Var.j0;
        nd6Var2 = pd6Var.i0;
        bq bqVar3 = pd6Var.h0;
        x32.R(obj);
        z2 = z4;
        bqVar2 = bqVar3;
        if (tt3.o0(nd6Var2.b, "local_playlist")) {
            tj6 tj6VarW = bqVar2.a().w();
            String str8 = nd6Var2.c;
            pd6Var.h0 = null;
            pd6Var.i0 = null;
            pd6Var.j0 = z2;
            pd6Var.m0 = 3;
            Object objV2 = sd0.V(pd6Var, new ib((byte) 2, str8, z2), tj6VarW.a, false, true);
            if (objV2 != jm1Var) {
                objV2 = dj9Var;
            }
            if (objV2 == jm1Var) {
                return jm1Var;
            }
        }
        return dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object S(bq bqVar, String str, fk1 fk1Var) throws z08 {
        rl6 rl6Var;
        if (fk1Var instanceof rl6) {
            rl6Var = (rl6) fk1Var;
            int i = rl6Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                rl6Var.j0 = i - Integer.MIN_VALUE;
            } else {
                rl6Var = new rl6(this, fk1Var);
            }
        }
        rl6 rl6Var2 = rl6Var;
        Object obj = rl6Var2.h0;
        int i2 = rl6Var2.j0;
        try {
            if (i2 == 0) {
                x32.R(obj);
                ta8 ta8Var = ta8.a;
                rl6Var2.j0 = 1;
                Object objA = ta8.a(bqVar, "DELETE", "/v1/playlists/" + str, null, null, rl6Var2, 56);
                jm1 jm1Var = jm1.X;
                if (objA == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
            }
        } catch (va8 e) {
            if (e.X != gb8.j0) {
                throw new z08(I(e));
            }
        }
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object T(bq bqVar, wl6 wl6Var, fk1 fk1Var) throws z08 {
        sl6 sl6Var;
        if (fk1Var instanceof sl6) {
            sl6Var = (sl6) fk1Var;
            int i = sl6Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                sl6Var.l0 = i - Integer.MIN_VALUE;
            } else {
                sl6Var = new sl6(this, fk1Var);
            }
        }
        sl6 sl6Var2 = sl6Var;
        Object objA = sl6Var2.j0;
        int i2 = sl6Var2.l0;
        boolean z = true;
        try {
            if (i2 == 0) {
                x32.R(objA);
                ta8 ta8Var = ta8.a;
                String str = wl6Var.a;
                sl6Var2.h0 = this;
                sl6Var2.i0 = true;
                sl6Var2.l0 = 1;
                objA = ta8.a(bqVar, "POST", "/v1/playlists", str, null, sl6Var2, 48);
                jm1 jm1Var = jm1.X;
                if (objA == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = sl6Var2.i0;
                this = sl6Var2.h0;
                x32.R(objA);
            }
            xl6 xl6Var = xl6.a;
            q18 q18VarM = xl6.m(((pa8) objA).b);
            if (q18VarM != null) {
                return q18VarM;
            }
            throw new z08(m18.h0);
        } catch (va8 e) {
            this.getClass();
            m18 m18VarI = I(e);
            if (m18VarI == m18.Y && z) {
                m18VarI = m18.X;
            }
            throw new z08(m18VarI);
        }
    }

    @Override // defpackage.zz8
    public Map a(tf7 tf7Var) {
        return he2.X;
    }

    @Override // defpackage.b30
    public int b() {
        return 2;
    }

    @Override // defpackage.n98
    public boolean e(Object obj, Object obj2) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(final boolean z, final aq5 aq5Var, ll5 ll5Var, final r49 r49Var, final p08 p08Var, float f, float f2, lf1 lf1Var, final int i, final int i2) {
        ll5 ll5Var2;
        int i3;
        float f3;
        float f4;
        final ll5 ll5Var3;
        final float f5;
        final float f6;
        zb7 zb7VarU;
        ll5 ll5Var4;
        float f7;
        int i4;
        float f8;
        boolean z2;
        pj8 pj8VarT;
        boolean z3;
        pj8 pj8VarT2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1035477640);
        int i5 = (b33Var.h(z) ? 4 : 2) | i | (b33Var.h(false) ? 32 : 16) | (b33Var.g(aq5Var) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                ll5Var2 = ll5Var;
                i5 |= b33Var.g(ll5Var2) ? 2048 : 1024;
            }
            i3 = i5 | (!b33Var.g(r49Var) ? 16384 : 8192) | (!b33Var.g(p08Var) ? 131072 : 65536);
            if ((1572864 & i) != 0) {
                if ((i2 & 64) == 0) {
                    f3 = f;
                    int i7 = b33Var.d(f3) ? 1048576 : 524288;
                    i3 |= i7;
                } else {
                    f3 = f;
                }
                i3 |= i7;
            } else {
                f3 = f;
            }
            if ((12582912 & i) != 0) {
                if ((i2 & 128) == 0) {
                    f4 = f2;
                    int i8 = b33Var.d(f4) ? 8388608 : 4194304;
                    i3 |= i8;
                } else {
                    f4 = f2;
                }
                i3 |= i8;
            } else {
                f4 = f2;
            }
            if (b33Var.S(i3 & 1, (38347923 & i3) == 38347922)) {
                b33Var.V();
                ll5Var3 = ll5Var2;
                f5 = f3;
                f6 = f4;
            } else {
                b33Var.X();
                if ((i & 1) == 0 || b33Var.B()) {
                    ll5Var4 = i6 != 0 ? il5.b : ll5Var2;
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                        f7 = 2.0f;
                    } else {
                        f7 = f3;
                    }
                    if ((i2 & 128) != 0) {
                        i4 = i3 & (-29360129);
                        f8 = 1.0f;
                    }
                    b33Var.r();
                    boolean zBooleanValue = ((Boolean) o42.M(aq5Var, b33Var, (i4 >> 6) & 14).getValue()).booleanValue();
                    long jD = r49Var.d(z, false, zBooleanValue);
                    hq2 hq2VarG0 = d6.g0(4, b33Var);
                    if (z) {
                        z2 = zBooleanValue;
                        b33Var.b0(-1674448076);
                        pj8VarT = n62.T(new p81(jD), b33Var);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(-1674528831);
                        z2 = zBooleanValue;
                        pj8VarT = w58.a(jD, hq2VarG0, null, b33Var, 0, 12);
                        b33Var.q(false);
                    }
                    pj8 pj8Var = pj8VarT;
                    hq2 hq2VarG02 = d6.g0(1, b33Var);
                    if (z) {
                        z3 = z2;
                        b33Var.b0(-1674084601);
                        pj8VarT2 = n62.T(new d72(f8), b33Var);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(-1674266664);
                        z3 = z2;
                        pj8VarT2 = wm.a(z3 ? f7 : f8, hq2VarG02, null, b33Var, 0, 12);
                        b33Var = b33Var;
                        b33Var.q(false);
                    }
                    zq5 zq5VarT = n62.T(new rd0(((d72) pj8VarT2.getValue()).X, new nb8(((p81) pj8Var.getValue()).a)), b33Var);
                    vm vmVarA = w58.a(r49Var.a(z, false, z3), d6.g0(4, b33Var), null, b33Var, 0, 12);
                    rd0 rd0Var = (rd0) zq5VarT.getValue();
                    de0.a(y06.L(ll5Var4.c(new qd0(rd0Var.a, rd0Var.b, p08Var)), new rm8((Object) p08Var, (Object) new t49(new r84(vmVarA, pj8.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 4)), (byte) 10)), b33Var, 0);
                    ll5Var3 = ll5Var4;
                    f5 = f7;
                    f6 = f8;
                } else {
                    b33Var.V();
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        i3 &= -29360129;
                    }
                    ll5Var4 = ll5Var2;
                    f7 = f3;
                }
                i4 = i3;
                f8 = f4;
                b33Var.r();
                boolean zBooleanValue2 = ((Boolean) o42.M(aq5Var, b33Var, (i4 >> 6) & 14).getValue()).booleanValue();
                long jD2 = r49Var.d(z, false, zBooleanValue2);
                hq2 hq2VarG03 = d6.g0(4, b33Var);
                if (z) {
                }
                pj8 pj8Var2 = pj8VarT;
                hq2 hq2VarG022 = d6.g0(1, b33Var);
                if (z) {
                }
                zq5 zq5VarT2 = n62.T(new rd0(((d72) pj8VarT2.getValue()).X, new nb8(((p81) pj8Var2.getValue()).a)), b33Var);
                vm vmVarA2 = w58.a(r49Var.a(z, false, z3), d6.g0(4, b33Var), null, b33Var, 0, 12);
                rd0 rd0Var2 = (rd0) zq5VarT2.getValue();
                de0.a(y06.L(ll5Var4.c(new qd0(rd0Var2.a, rd0Var2.b, p08Var)), new rm8((Object) p08Var, (Object) new t49(new r84(vmVarA2, pj8.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 4)), (byte) 10)), b33Var, 0);
                ll5Var3 = ll5Var4;
                f5 = f7;
                f6 = f8;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: w26
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.X.g(z, aq5Var, ll5Var3, r49Var, p08Var, f5, f6, (lf1) obj, o42.t0(i | 1), i2);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i5 |= 3072;
        ll5Var2 = ll5Var;
        i3 = i5 | (!b33Var.g(r49Var) ? 16384 : 8192) | (!b33Var.g(p08Var) ? 131072 : 65536);
        if ((1572864 & i) != 0) {
        }
        if ((12582912 & i) != 0) {
        }
        if (b33Var.S(i3 & 1, (38347923 & i3) == 38347922)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public void h(String str, v13 v13Var, boolean z, boolean z2, w57 w57Var, aq5 aq5Var, v13 v13Var2, v13 v13Var3, r49 r49Var, x46 x46Var, ce1 ce1Var, lf1 lf1Var, int i) {
        int i2;
        boolean z3;
        boolean z4;
        w57 w57Var2;
        b33 b33Var;
        x46 x46Var2;
        x46 z46Var;
        int i3;
        ce1 ce1Var2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1732281618);
        if ((i & 6) == 0) {
            i2 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.i(v13Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z3 = z;
            i2 |= b33Var2.h(z3) ? 256 : 128;
        } else {
            z3 = z;
        }
        if ((i & 3072) == 0) {
            z4 = z2;
            i2 |= b33Var2.h(z4) ? 2048 : 1024;
        } else {
            z4 = z2;
        }
        if ((i & 24576) == 0) {
            w57Var2 = w57Var;
            i2 |= b33Var2.g(w57Var2) ? 16384 : 8192;
        } else {
            w57Var2 = w57Var;
        }
        if ((i & 196608) == 0) {
            i2 |= b33Var2.g(aq5Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= b33Var2.h(false) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= b33Var2.i(v13Var2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= b33Var2.i(v13Var3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= b33Var2.i(null) ? 536870912 : 268435456;
        }
        int i4 = 14155776 | (b33Var2.i(null) ? 4 : 2) | (b33Var2.i(null) ? 32 : 16) | (b33Var2.i(null) ? 256 : 128) | (b33Var2.i(null) ? 2048 : 1024) | (b33Var2.g(r49Var) ? 16384 : 8192) | 65536;
        if (b33Var2.S(i2 & 1, ((i2 & 306783379) == 306783378 && (4793491 & i4) == 4793490) ? false : true)) {
            b33Var2.X();
            if ((i & 1) == 0 || b33Var2.B()) {
                z46Var = new z46(16.0f, 16.0f, 16.0f, 16.0f);
                i3 = i4 & (-458753);
            } else {
                b33Var2.V();
                i3 = i4 & (-458753);
                z46Var = x46Var;
            }
            b33Var2.r();
            boolean z5 = ((i2 & 57344) == 16384) | ((i2 & 14) == 4);
            Object objP = b33Var2.P();
            if (z5 || objP == kf1.a) {
                cp cpVar = new cp(str);
                w57Var2.getClass();
                objP = new wd9(cpVar, fy5.a);
                b33Var2.k0(objP);
            }
            String str2 = ((wd9) objP).a.Y;
            k59 k59Var = new k59();
            if (v13Var2 == null) {
                b33Var2.b0(1927010204);
                b33Var2.q(false);
                ce1Var2 = null;
            } else {
                b33Var2.b0(1927010205);
                ce1 ce1VarY = rw.Y(-1819131923, new sh5(v13Var2, (byte) 1), b33Var2);
                b33Var2.q(false);
                ce1Var2 = ce1VarY;
            }
            int i5 = i2 >> 12;
            int i6 = i3 << 18;
            b33Var = b33Var2;
            nl8.a(str2, v13Var, k59Var, ce1Var2, v13Var3, z4, z3, false, aq5Var, z46Var, r49Var, ce1Var, b33Var, (i2 & 112) | (i5 & 57344) | (i5 & 458752) | (i6 & 3670016) | (i6 & 29360128) | (i6 & 234881024) | (i6 & 1879048192), ((i2 >> 6) & 7168) | ((i2 >> 9) & 14) | ((i2 >> 3) & 112) | (i5 & 896) | ((i3 << 3) & 458752) | 1572864);
            x46Var2 = z46Var;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            x46Var2 = x46Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ra0(this, str, v13Var, z, z2, w57Var2, aq5Var, v13Var2, v13Var3, r49Var, x46Var2, ce1Var, i);
        }
    }

    public void i(wp7 wp7Var, e56 e56Var, String str, ArrayList arrayList, f13 f13Var, lf1 lf1Var, int i) {
        f13 f13Var2;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1900917947);
        int i2 = i | (b33Var.i(wp7Var) ? 4 : 2) | (b33Var.g(str) ? 256 : 128) | (b33Var.g(arrayList) ? 2048 : 1024);
        int i3 = 0;
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            bq bqVar = wp7Var.a;
            Context context = (Context) b33Var.k(ch.b);
            pj8 pj8VarO0 = o42.o0(bqVar, b33Var);
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                String str2 = ((xb8) obj).a;
                if (str2 == null || !zp8.N(str2, "local:", false)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                arrayList3.add(((xb8) obj2).a);
            }
            ArrayList arrayList4 = new ArrayList(j81.r0(arrayList, 10));
            int size3 = arrayList.size();
            while (i3 < size3) {
                Object obj3 = arrayList.get(i3);
                i3++;
                arrayList4.add(n72.d0((xb8) obj3));
            }
            f13Var2 = f13Var;
            e32.d(wp7Var, f13Var2, rw.Y(713634154, new ys4(f13Var, arrayList, context, wp7Var, arrayList4, e56Var, str, arrayList3, pj8VarO0), b33Var), b33Var, (i2 & 14) | 440);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kx3(this, wp7Var, e56Var, str, arrayList, f13Var2, i, (byte) 4);
        }
    }

    public void j(wp7 wp7Var, fk6 fk6Var, ArrayList arrayList, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i) {
        f13 f13Var3;
        wp7 wp7Var2 = wp7Var;
        String str = fk6Var.a;
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1319599710);
        int i2 = i | (b33Var.i(wp7Var2) ? 4 : 2) | (b33Var.g(fk6Var) ? 32 : 16) | (b33Var.g(arrayList) ? 256 : 128) | (b33Var.i(f13Var2) ? 16384 : 8192);
        int i3 = 0;
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            bq bqVar = wp7Var2.a;
            Context context = (Context) b33Var.k(ch.b);
            pj8 pj8VarO0 = o42.o0(bqVar, b33Var);
            boolean zG = b33Var.g(str);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                objP = bqVar.a().w().c(str);
                b33Var.k0(objP);
            }
            m52.m((js2) objP, ge2.X, b33Var, 48, 6);
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                String str2 = ((xb8) obj).a;
                if (str2 == null || !zp8.N(str2, "local:", false)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                arrayList3.add(((xb8) obj2).a);
            }
            ArrayList arrayList4 = new ArrayList(j81.r0(arrayList, 10));
            int size3 = arrayList.size();
            while (i3 < size3) {
                Object obj3 = arrayList.get(i3);
                i3++;
                arrayList4.add(n72.d0((xb8) obj3));
            }
            vz3 vz3Var = new vz3(f13Var, arrayList, fk6Var, context, wp7Var2, arrayList4, arrayList3, bqVar, f13Var2, pj8VarO0);
            wp7Var2 = wp7Var2;
            f13Var3 = f13Var;
            e32.d(wp7Var2, f13Var3, rw.Y(322009095, vz3Var, b33Var), b33Var, (i2 & 14) | 440);
        } else {
            f13Var3 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kx3(this, wp7Var2, fk6Var, arrayList, f13Var3, f13Var2, i, (byte) 5);
        }
    }

    @Override // defpackage.xq8
    public void k(wq8 wq8Var) {
        wq8Var.clear();
    }

    @Override // defpackage.io3
    public void l(int i, oz1 oz1Var, qo0 qo0Var) {
        oz1Var.getClass();
    }

    public void m(fj6 fj6Var, boolean[] zArr, b86 b86Var, lf1 lf1Var, int i) {
        fj6 fj6Var2;
        boolean[] zArr2;
        b86 b86Var2;
        fj6Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1262546477);
        int i2 = (b33Var.g(fj6Var) ? 4 : 2) | i | (b33Var.i(zArr) ? 32 : 16) | (b33Var.g(b86Var) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            boolean zI = ((i2 & 14) == 4) | b33Var.i(zArr) | ((i2 & 896) == 256);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                fj6Var2 = fj6Var;
                zArr2 = zArr;
                b86Var2 = b86Var;
                ys5 ys5Var = new ys5(fj6Var2, zArr2, b86Var2, null, (byte) 1);
                b33Var.k0(ys5Var);
                objP = ys5Var;
            } else {
                fj6Var2 = fj6Var;
                zArr2 = zArr;
                b86Var2 = b86Var;
            }
            mj7.W(b33Var, (v13) objP, fj6Var2);
        } else {
            fj6Var2 = fj6Var;
            zArr2 = zArr;
            b86Var2 = b86Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gh4((byte) 25, i, this, fj6Var2, zArr2, b86Var2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
    
        if (defpackage.rr5.x0(r8, r9, r0) == r4) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o(Context context, h13 h13Var, fk1 fk1Var) {
        jt6 jt6Var;
        if (fk1Var instanceof jt6) {
            jt6Var = (jt6) fk1Var;
            int i = jt6Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                jt6Var.k0 = i - Integer.MIN_VALUE;
            } else {
                jt6Var = new jt6(this, fk1Var);
            }
        }
        Object objB = jt6Var.i0;
        int i2 = jt6Var.k0;
        boolean z = true;
        ek1 ek1Var = null;
        Object obj = jm1.X;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            Log.w("Auvalys", "share picture failed", th);
            z = false;
            x32.P(context, R.string.you_share_failed, new Object[0]);
        }
        if (i2 == 0) {
            x32.R(objB);
            jt6Var.h0 = context;
            jt6Var.k0 = 1;
            objB = h13Var.b(jt6Var);
            if (objB == obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Context context2 = jt6Var.h0;
            x32.R(objB);
            return Boolean.valueOf(z);
        }
        context = jt6Var.h0;
        x32.R(objB);
        px1 px1Var = w32.a;
        q83 q83Var = q55.a;
        qd6 qd6Var = new qd6(context, (File) objB, ek1Var, (byte) 8);
        jt6Var.h0 = context;
        jt6Var.k0 = 2;
    }

    @Override // defpackage.xq8
    public boolean t(Object obj, Object obj2) {
        return false;
    }

    public String toString() {
        switch (this.X) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.io3
    public void f() {
    }

    @Override // defpackage.n57
    public float c(float f) {
        return f;
    }

    @Override // defpackage.n57
    public float d(float f) {
        return f;
    }

    @Override // defpackage.io3
    public void y(oz1 oz1Var) {
    }
}

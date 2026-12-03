package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.util.Log;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u02 implements s02, og0, nh7, yl1, ui5 {
    public static volatile t C0;
    public static volatile lu1 E0;
    public static volatile g76 G0;
    public static volatile kr3 s0;
    public static volatile long y0;
    public static volatile boolean z0;
    public static final u02 X = new u02();
    public static final u02 Y = new u02();
    public static final u02 Z = new u02();
    public static final u02 h0 = new u02();
    public static final y64 i0 = y64.X;
    public static final v02 j0 = new v02(1.0f, 1.0f);
    public static final u02 k0 = new u02();
    public static final u02 l0 = new u02();
    public static final u02 m0 = new u02();
    public static final qc7 n0 = new qc7(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
    public static final u02 o0 = new u02();
    public static final ah2 p0 = new ah2(25);
    public static final u02 q0 = new u02();
    public static final /* synthetic */ u02 r0 = new u02();
    public static final /* synthetic */ u02 t0 = new u02();
    public static final u02 u0 = new u02();
    public static final u02 v0 = new u02();
    public static final u02 w0 = new u02();
    public static final u02 x0 = new u02();
    public static final u02 A0 = new u02();
    public static final u02 B0 = new u02();
    public static final u02 D0 = new u02();
    public static final u02 F0 = new u02();
    public static final u02 H0 = new u02();
    public static final u02 I0 = new u02();
    public static final /* synthetic */ u02 J0 = new u02();
    public static final /* synthetic */ u02 K0 = new u02();

    public static yw2 A(int i) {
        if (1 > i || i >= 1001) {
            hq3.a("'wght' value must be in [1, 1000]. Actual: " + i);
        }
        return new yw2(i);
    }

    public static boolean B(Bitmap bitmap, dl3 dl3Var, FileOutputStream fileOutputStream) throws IOException {
        Bitmap bitmapCreateBitmap;
        int iB = dl3Var != dl3.PNG ? v62.B(100, 1, 100) : 100;
        if (dl3Var == dl3.JPEG && bitmap.hasAlpha()) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(-16777216);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        } else {
            bitmapCreateBitmap = bitmap;
        }
        bitmapCreateBitmap.getClass();
        boolean zCompress = bitmapCreateBitmap.compress(dl3Var.Z, iB, fileOutputStream);
        if (bitmapCreateBitmap != bitmap) {
            bitmapCreateBitmap.recycle();
        }
        fileOutputStream.flush();
        return zCompress;
    }

    public static long j(u02 u02Var, float f, float f2, float f3) {
        Float fValueOf = Float.valueOf(0.0f);
        float fAbs = (1.0f - Math.abs((f3 * 2.0f) - 1.0f)) * f2;
        float f4 = (((f % 360.0f) + 360.0f) % 360.0f) / 60.0f;
        float fAbs2 = (1.0f - Math.abs((f4 % 2.0f) - 1.0f)) * fAbs;
        int i = (int) f4;
        hg9 hg9Var = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? new hg9(Float.valueOf(fAbs), fValueOf, Float.valueOf(fAbs2)) : new hg9(Float.valueOf(fAbs2), fValueOf, Float.valueOf(fAbs)) : new hg9(fValueOf, Float.valueOf(fAbs2), Float.valueOf(fAbs)) : new hg9(fValueOf, Float.valueOf(fAbs), Float.valueOf(fAbs2)) : new hg9(Float.valueOf(fAbs2), Float.valueOf(fAbs), fValueOf) : new hg9(Float.valueOf(fAbs), Float.valueOf(fAbs2), fValueOf);
        float f5 = f3 - (fAbs / 2.0f);
        return k75.e(v62.A(((Number) hg9Var.X).floatValue() + f5, 0.0f, 1.0f), v62.A(((Number) hg9Var.Y).floatValue() + f5, 0.0f, 1.0f), v62.A(((Number) hg9Var.Z).floatValue() + f5, 0.0f, 1.0f), 1.0f, 16);
    }

    public static float[] l(long j) {
        float fB;
        float fH = p81.h(j);
        float fG = p81.g(j);
        float fE = p81.e(j);
        float fMax = Math.max(fH, Math.max(fG, fE));
        float fMin = Math.min(fH, Math.min(fG, fE));
        float f = fMax + fMin;
        float f2 = f / 2.0f;
        if (fMax == fMin) {
            return new float[]{0.0f, 0.0f, f2};
        }
        float f3 = fMax - fMin;
        if (f2 > 0.5f) {
            f = (2.0f - fMax) - fMin;
        }
        float f4 = f3 / f;
        if (fMax == fH) {
            fB = ((fG - fE) / f3) + (fG < fE ? 6.0f : 0.0f);
        } else {
            fB = fMax == fG ? wl1.B(fE, fH, f3, 2.0f) : wl1.B(fH, fG, f3, 4.0f);
        }
        return new float[]{fB * 60.0f, f4, f2};
    }

    public static boolean m(Context context, Uri uri, String str) {
        context.getClass();
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/png");
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.setClipData(ClipData.newRawUri(null, uri));
            intent.addFlags(1);
            Intent intentCreateChooser = Intent.createChooser(intent, str);
            if (!(context instanceof Activity)) {
                intentCreateChooser.addFlags(268435456);
            }
            context.startActivity(intentCreateChooser);
            return true;
        } catch (Throwable th) {
            Log.w("AuvalysImages", "share failed", th);
            return false;
        }
    }

    public static void n(xb8 xb8Var) {
        bh5 bh5Var = new bh5(null, null, null, false, null, 63);
        xb8Var.getClass();
        oc9 oc9VarD0 = n72.d0(xb8Var);
        G0 = new g76(oc9VarD0, bh5Var);
        b14.c(oc9VarD0);
    }

    public static ArrayList o(String str) {
        str.getClass();
        List listR0 = rp8.r0(rp8.m0(str, "\ufeff"), new char[]{'\n'});
        ArrayList arrayList = new ArrayList(j81.r0(listR0, 10));
        Iterator it = listR0.iterator();
        while (it.hasNext()) {
            um2.u((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty() || !zp8.N((String) i81.J0(arrayList2), "#EXTM3U", true)) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        ad7 ad7Var = new ad7();
        ad7 ad7Var2 = new ad7();
        ge2 ge2Var = ge2.X;
        ad7Var2.X = ge2Var;
        ad7 ad7Var3 = new ad7();
        for (String str2 : i81.F0(arrayList2, 1)) {
            if (zp8.N(str2, "#EXTINF:", true)) {
                if (ad7Var.X != null || ad7Var3.X != null) {
                    p(ad7Var, ad7Var3, arrayList3, ad7Var2);
                }
                String string = rp8.D0(rp8.t0(',', str2, "")).toString();
                int iC0 = rp8.c0(string, " - ", 0, false, 6);
                if (iC0 >= 0) {
                    List listR02 = rp8.r0(string.substring(0, iC0), new char[]{';'});
                    ArrayList arrayList4 = new ArrayList(j81.r0(listR02, 10));
                    Iterator it2 = listR02.iterator();
                    while (it2.hasNext()) {
                        um2.u((String) it2.next(), arrayList4);
                    }
                    ArrayList arrayList5 = new ArrayList();
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList4.get(i2);
                        i2++;
                        if (((String) obj2).length() > 0) {
                            arrayList5.add(obj2);
                        }
                    }
                    ad7Var2.X = arrayList5;
                    ad7Var.X = rp8.D0(string.substring(iC0 + 3)).toString();
                } else {
                    ad7Var2.X = ge2Var;
                    ad7Var.X = string;
                }
            } else if (zp8.N(str2, "#YTM:", true)) {
                gd7 gd7Var = tr9.a;
                ad7Var3.X = tr9.a(str2.substring(5));
                p(ad7Var, ad7Var3, arrayList3, ad7Var2);
            } else if (!zp8.N(str2, "#", false)) {
                String strB = (String) ad7Var3.X;
                if (strB == null) {
                    strB = tr9.b(str2);
                }
                ad7Var3.X = strB;
                p(ad7Var, ad7Var3, arrayList3, ad7Var2);
            }
        }
        if (ad7Var.X == null && ad7Var3.X == null) {
            return arrayList3;
        }
        p(ad7Var, ad7Var3, arrayList3, ad7Var2);
        return arrayList3;
    }

    public static final void p(ad7 ad7Var, ad7 ad7Var2, ArrayList arrayList, ad7 ad7Var3) {
        String str = (String) ad7Var.X;
        if (str == null) {
            str = "";
        }
        if (!rp8.e0(str) || ad7Var2.X != null) {
            arrayList.add(new pn3(str, (String) ad7Var2.X, (List) ad7Var3.X));
        }
        ad7Var.X = null;
        ad7Var3.X = ge2.X;
        ad7Var2.X = null;
    }

    public static ye9 q(bq bqVar) {
        jm8 jm8Var = ye9.j0;
        String str = (String) bqVar.e.T0(ff9.a);
        jm8Var.getClass();
        return jm8.j(str);
    }

    public static m24 r(String str) {
        String string;
        if (str == null || (string = rp8.D0(str).toString()) == null) {
            return null;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        String strD = a52.D(string);
        h24 h24Var = h24.X;
        if (strD != null) {
            return new m24(strD, h24Var);
        }
        String strJ = op8.j(string);
        h24 h24Var2 = h24.Y;
        if (strJ != null) {
            return new m24(strJ, h24Var2);
        }
        String strP = op8.p(string);
        if (strP != null) {
            return new m24(strP, null);
        }
        String strB = a52.B(string);
        if (strB != null) {
            return new m24(strB, h24Var);
        }
        String strI = op8.i(string);
        if (strI != null) {
            return new m24(strI, h24Var2);
        }
        return null;
    }

    public static Uri w(Context context, Bitmap bitmap, String str, dl3 dl3Var) {
        context.getClass();
        bitmap.getClass();
        dl3Var.getClass();
        try {
            File file = new File(context.getCacheDir(), "shared/pictures");
            file.mkdirs();
            long jCurrentTimeMillis = System.currentTimeMillis() - 3600000;
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.lastModified() < jCurrentTimeMillis) {
                        file2.delete();
                    }
                }
            }
            File file3 = new File(file, str + "." + dl3Var.Y);
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            try {
                boolean zB = B(bitmap, dl3Var, fileOutputStream);
                fileOutputStream.close();
                if (!zB) {
                    return null;
                }
                return FileProvider.c(context, context.getPackageName() + ".files", file3);
            } finally {
            }
        } catch (Throwable th) {
            Log.w("AuvalysImages", "share copy failed", th);
            return null;
        }
    }

    public static kf9 y(bq bqVar) {
        aj0 aj0Var = bqVar.e;
        se9 se9Var = q(bqVar) == ye9.m0 ? se9.X : (se9) aj0Var.T0(ff9.d);
        CharSequence charSequenceA = (CharSequence) aj0Var.T0(ff9.f);
        if (rp8.e0(charSequenceA)) {
            List list = re9.a;
            String language = Locale.getDefault().getLanguage();
            language.getClass();
            String country = Locale.getDefault().getCountry();
            country.getClass();
            charSequenceA = re9.a(language, country);
        }
        String lowerCase = se9Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return new kf9((String) charSequenceA, lowerCase);
    }

    public static String z(String str) {
        str.getClass();
        return u06.n(str, "-", new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date()));
    }

    @Override // defpackage.og0
    public r02 a() {
        return j0;
    }

    @Override // defpackage.og0
    public long b() {
        return 9205357640488583168L;
    }

    @Override // defpackage.s02
    public float c(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public void d(aj0 aj0Var, lf1 lf1Var, int i) {
        aj0Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1864458542);
        byte b = 4;
        int i2 = (b33Var.g(aj0Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            du6 du6Var = ce4.y;
            rf4 rf4Var = new rf4(b);
            e86 e86Var = di3.a;
            am7.c(aj0Var, du6Var, R.string.library_set_add_position, na.Z, rf4Var, wl1.f(null, "playlist_add"), false, false, null, null, b33Var, i2 & 14, 4032);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bg4(this, aj0Var, i, b);
        }
    }

    public void e(aj0 aj0Var, lf1 lf1Var, int i) {
        aj0Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-845445291);
        byte b = 2;
        int i2 = (b33Var.g(aj0Var) ? 4 : 2) | i;
        byte b2 = 1;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            du6 du6Var = ce4.a;
            List listZ = r55.Z(dd4.Z, dd4.i0, dd4.h0, dd4.Y, dd4.j0, dd4.X);
            rf4 rf4Var = new rf4(b);
            e86 e86Var = di3.a;
            am7.c(aj0Var, du6Var, R.string.library_set_default_tab, listZ, rf4Var, wl1.f(null, "tab"), false, false, null, null, b33Var, 3072 | (i2 & 14), 4032);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bg4(this, aj0Var, i, b2);
        }
    }

    public void f(aj0 aj0Var, lf1 lf1Var, int i) {
        aj0Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1833920074);
        byte b = 2;
        int i2 = (b33Var.g(aj0Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            du6 du6Var = ce4.t;
            rf4 rf4Var = new rf4((byte) 3);
            e86 e86Var = di3.a;
            am7.c(aj0Var, du6Var, R.string.library_set_grid_size, j73.h0, rf4Var, wl1.f(null, "grid"), false, false, null, null, b33Var, i2 & 14, 4032);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bg4(this, aj0Var, i, b);
        }
    }

    public void g(aj0 aj0Var, lf1 lf1Var, int i) {
        aj0Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(10431814);
        int i2 = (b33Var.g(aj0Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            du6 du6Var = ce4.x;
            e86 e86Var = di3.a;
            am7.m(aj0Var, du6Var, R.string.library_set_swipe_remove, null, wl1.f(null, "swipe"), false, false, null, false, null, b33Var, i2 & 14, 8168);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bg4(this, aj0Var, i, (byte) 3);
        }
    }

    @Override // defpackage.og0
    public y64 getLayoutDirection() {
        return i0;
    }

    public void h(aj0 aj0Var, lf1 lf1Var, int i) {
        byte b;
        aj0Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-493037885);
        int i2 = i | (b33Var.g(aj0Var) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            pj8 pj8VarV1 = aj0Var.v1(ce4.B, b33Var, (i2 << 3) & 112);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            String strI = un9.i(R.string.library_set_top_length, b33Var);
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(null, "trending_up");
            Object objP2 = b33Var.P();
            byte b2 = 14;
            if (objP2 == zh0Var) {
                objP2 = new ay3(zq5Var, b2);
                b33Var.k0(objP2);
            }
            am7.i(strI, null, hl3VarF, false, (f13) objP2, String.valueOf(((Number) pj8VarV1.getValue()).intValue()), null, null, 0, 0, 0L, false, null, b33Var, 24576, 0, 65450);
            b33Var = b33Var;
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var.b0(696848608);
                Object objP3 = b33Var.P();
                if (objP3 == zh0Var) {
                    objP3 = wl1.i(((Number) pj8VarV1.getValue()).intValue(), b33Var);
                }
                a86 a86Var = (a86) objP3;
                String strI2 = un9.i(R.string.library_set_top_length, b33Var);
                String strI3 = un9.i(R.string.library_save, b33Var);
                boolean z = (i2 & 14) == 4;
                Object objP4 = b33Var.P();
                if (z || objP4 == zh0Var) {
                    objP4 = new ra4(aj0Var, a86Var, (byte) 6);
                    b33Var.k0(objP4);
                }
                List listY = r55.Y(new d22(strI3, false, false, (f13) objP4, 124));
                Object objP5 = b33Var.P();
                if (objP5 == zh0Var) {
                    objP5 = new ay3(zq5Var, (byte) 15);
                    b33Var.k0(objP5);
                }
                s22.a(strI2, null, listY, (f13) objP5, null, false, rw.Y(-1199511771, new yf0((Object) a86Var, (byte) 12), b33Var), b33Var, 1575984, 48);
                b = 0;
                b33Var.q(false);
            } else {
                b = 0;
                b33Var.b0(697677951);
                b33Var.q(false);
            }
        } else {
            b = 0;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bg4(this, aj0Var, i, b);
        }
    }

    public long i(float f, float f2, float f3, long j) {
        float[] fArrL = l(j);
        return j(this, fArrL[0], Math.min(fArrL[1], f3), v62.A(fArrL[2], f, f2));
    }

    public n72 k(jx2 jx2Var) {
        byte b;
        byte b2;
        String str = jx2Var.o;
        if (str != null) {
            b = 1;
            b2 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new dq(b2);
                case "application/x-icy":
                    return new ii3();
                case "application/id3":
                    return new ni3(null);
                case "application/x-emsg":
                    return new dq(b);
                case "application/x-scte35":
                    return new tf8();
            }
        }
        qi0.n(u06.m("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object s(bq bqVar, fk1 fk1Var) {
        hl4 hl4Var;
        if (fk1Var instanceof hl4) {
            hl4Var = (hl4) fk1Var;
            int i = hl4Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hl4Var.j0 = i - Integer.MIN_VALUE;
            } else {
                hl4Var = new hl4(this, fk1Var);
            }
        }
        Object obj = hl4Var.h0;
        int i2 = hl4Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            oa8 oa8Var = oa8.a;
            hl4Var.j0 = 1;
            Object objF = oa8Var.f(bqVar, hl4Var);
            jm1 jm1Var = jm1.X;
            if (objF == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x01a6, code lost:
    
        if (r2 == r4) goto L134;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0179 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0198 A[Catch: va8 -> 0x003d, TRY_ENTER, TryCatch #2 {va8 -> 0x003d, blocks: (B:15:0x0038, B:135:0x01a9, B:132:0x0198), top: B:150:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object t(bq bqVar, m24 m24Var, fk1 fk1Var) throws va8 {
        o24 o24Var;
        Object obj;
        String str;
        bq bqVar2;
        Object objA;
        pa8 pa8Var;
        Object objU;
        bq bqVar3;
        String str2;
        Object tg7Var;
        String strA;
        Object k24Var;
        String strA2;
        String strA3;
        if (fk1Var instanceof o24) {
            o24Var = (o24) fk1Var;
            int i = o24Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                o24Var.m0 = i - Integer.MIN_VALUE;
            } else {
                o24Var = new o24(this, fk1Var);
            }
        }
        o24 o24Var2 = o24Var;
        Object objG = o24Var2.k0;
        int i2 = o24Var2.m0;
        gb8 gb8Var = gb8.j0;
        Object obj2 = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(objG);
                String str3 = m24Var.a;
                h24 h24Var = m24Var.b;
                int i3 = h24Var == null ? -1 : n24.a[h24Var.ordinal()];
                if (i3 != -1) {
                    if (i3 == 1) {
                        return new j24(str3, null, null);
                    }
                    if (i3 == 2) {
                        return new k24(str3, null);
                    }
                    k91.d();
                    return null;
                }
                try {
                    ta8 ta8Var = ta8.a;
                    obj = obj2;
                    try {
                        String strConcat = "/v1/codes/".concat(str3);
                        o24Var2.h0 = bqVar;
                        o24Var2.i0 = str3;
                        o24Var2.m0 = 1;
                        objA = ta8.a(bqVar, "GET", strConcat, null, null, o24Var2, 56);
                    } catch (va8 e) {
                        e = e;
                        str = str3;
                        bqVar2 = bqVar;
                        if (e.X != gb8Var) {
                            throw e;
                        }
                        pa8Var = null;
                        if (pa8Var != null) {
                        }
                        o24Var2.h0 = bqVar2;
                        o24Var2.i0 = str;
                        o24Var2.m0 = 2;
                        objU = u(bqVar2, str, o24Var2);
                        if (objU != obj) {
                        }
                        return obj;
                    }
                } catch (va8 e2) {
                    e = e2;
                    obj = obj2;
                }
                if (objA != obj) {
                    str = str3;
                    bqVar2 = bqVar;
                    pa8Var = (pa8) objA;
                    if (pa8Var != null) {
                    }
                    o24Var2.h0 = bqVar2;
                    o24Var2.i0 = str;
                    o24Var2.m0 = 2;
                    objU = u(bqVar2, str, o24Var2);
                    if (objU != obj) {
                    }
                }
                return obj;
            }
            if (i2 == 1) {
                str = o24Var2.i0;
                bq bqVar4 = o24Var2.h0;
                try {
                    x32.R(objG);
                    objA = objG;
                    bqVar2 = bqVar4;
                    obj = obj2;
                    try {
                        pa8Var = (pa8) objA;
                    } catch (va8 e3) {
                        e = e3;
                        if (e.X != gb8Var) {
                        }
                    }
                } catch (va8 e4) {
                    e = e4;
                    bqVar2 = bqVar4;
                    obj = obj2;
                    if (e.X != gb8Var) {
                    }
                }
                if (pa8Var != null) {
                    String str4 = pa8Var.b;
                    str.getClass();
                    if (str4.length() >= 65536) {
                        str4 = null;
                    }
                    if (str4 != null) {
                        try {
                            Object objD = yo4.a.d(str4);
                            tg7Var = objD instanceof x34 ? (x34) objD : null;
                        } catch (Throwable th) {
                            tg7Var = new tg7(th);
                        }
                        if (tg7Var instanceof tg7) {
                            tg7Var = null;
                        }
                        x34 x34Var = (x34) tg7Var;
                        if (x34Var != null) {
                            Object obj3 = x34Var.get("kind");
                            c44 c44Var = obj3 instanceof c44 ? (c44) obj3 : null;
                            if (c44Var != null) {
                                if (!c44Var.b()) {
                                    c44Var = null;
                                }
                                if (c44Var != null) {
                                    strA = c44Var.a();
                                }
                                if (!tt3.o0(strA, "room")) {
                                    Object obj4 = x34Var.get("name");
                                    c44 c44Var2 = obj4 instanceof c44 ? (c44) obj4 : null;
                                    if (c44Var2 != null) {
                                        if (!c44Var2.b()) {
                                            c44Var2 = null;
                                        }
                                        if (c44Var2 != null) {
                                            strA2 = c44Var2.a();
                                        }
                                        if (strA2 != null || rp8.e0(strA2)) {
                                            strA2 = null;
                                        }
                                        Object obj5 = x34Var.get("members");
                                        c44 c44Var3 = !(obj5 instanceof c44) ? (c44) obj5 : null;
                                        k24Var = new j24(str, strA2, (c44Var3 != null || (strA3 = c44Var3.a()) == null) ? null : zp8.O(10, strA3));
                                    }
                                    strA2 = null;
                                    if (strA2 != null) {
                                    }
                                    strA2 = null;
                                    Object obj52 = x34Var.get("members");
                                    if (!(obj52 instanceof c44)) {
                                    }
                                    k24Var = new j24(str, strA2, (c44Var3 != null || (strA3 = c44Var3.a()) == null) ? null : zp8.O(10, strA3));
                                } else if (tt3.o0(strA, "temu")) {
                                    k24Var = new k24(str, null);
                                }
                                if (k24Var != null) {
                                    return k24Var;
                                }
                            }
                            strA = null;
                            if (!tt3.o0(strA, "room")) {
                            }
                            if (k24Var != null) {
                            }
                        }
                    }
                    k24Var = null;
                    if (k24Var != null) {
                    }
                }
                o24Var2.h0 = bqVar2;
                o24Var2.i0 = str;
                o24Var2.m0 = 2;
                objU = u(bqVar2, str, o24Var2);
                if (objU != obj) {
                    bqVar3 = bqVar2;
                    objG = objU;
                    str2 = str;
                    if (!((Boolean) objG).booleanValue()) {
                    }
                }
                return obj;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str2 = o24Var2.j0;
                x32.R(objG);
                return new k24(str2, (v09) objG);
            }
            str2 = o24Var2.i0;
            bqVar3 = o24Var2.h0;
            x32.R(objG);
            obj = obj2;
            if (!((Boolean) objG).booleanValue()) {
                return new j24(str2, null, null);
            }
            n29 n29Var = n29.a;
            o24Var2.h0 = null;
            o24Var2.i0 = null;
            o24Var2.j0 = str2;
            o24Var2.m0 = 3;
            objG = n29Var.g(bqVar3, str2, o24Var2);
        } catch (va8 e5) {
            gb8 gb8Var2 = e5.X;
            if (gb8Var2 == gb8Var || gb8Var2 == gb8.Z) {
                return i24.a;
            }
            throw e5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object u(bq bqVar, String str, fk1 fk1Var) throws va8 {
        p24 p24Var;
        if (fk1Var instanceof p24) {
            p24Var = (p24) fk1Var;
            int i = p24Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                p24Var.j0 = i - Integer.MIN_VALUE;
            } else {
                p24Var = new p24(this, fk1Var);
            }
        }
        p24 p24Var2 = p24Var;
        Object obj = p24Var2.h0;
        int i2 = p24Var2.j0;
        boolean z = false;
        try {
            if (i2 == 0) {
                x32.R(obj);
                String strC = hr7.a.c("link.room");
                if (strC == null) {
                    throw new va8(gb8.t0, 0, 14);
                }
                ta8 ta8Var = ta8.a;
                p24Var2.j0 = 1;
                Object objA = ta8.a(bqVar, "GET", strC + str, null, null, p24Var2, 40);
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
            z = true;
        } catch (va8 e) {
            if (e.X != gb8.j0) {
                throw e;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable v(bq bqVar, fk1 fk1Var) {
        il4 il4Var;
        Object tg7Var;
        Object tg7Var2;
        if (fk1Var instanceof il4) {
            il4Var = (il4) fk1Var;
            int i = il4Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                il4Var.j0 = i - Integer.MIN_VALUE;
            } else {
                il4Var = new il4(this, fk1Var);
            }
        }
        il4 il4Var2 = il4Var;
        Object objA = il4Var2.h0;
        int i2 = il4Var2.j0;
        ge2 ge2Var = null;
        if (i2 == 0) {
            x32.R(objA);
            ta8 ta8Var = ta8.a;
            il4Var2.j0 = 1;
            objA = ta8.a(bqVar, "GET", "/v1/rooms", null, null, il4Var2, 56);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA);
        }
        pa8 pa8Var = (pa8) objA;
        p34 p34Var = yo4.a;
        String str = pa8Var.b;
        p34 p34Var2 = yo4.a;
        try {
            Object objD = p34Var2.d(str);
            tg7Var = objD instanceof x34 ? (x34) objD : null;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        x34 x34Var = (x34) tg7Var;
        if (x34Var != null) {
            Object obj = x34Var.get("rooms");
            w24 w24Var = obj instanceof w24 ? (w24) obj : null;
            if (w24Var == null) {
                ge2Var = ge2.X;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = w24Var.X.iterator();
                while (it.hasNext()) {
                    try {
                        tg7Var2 = (ms4) p34Var2.a(ms4.Companion.serializer(), (h34) it.next());
                    } catch (Throwable th2) {
                        tg7Var2 = new tg7(th2);
                    }
                    if (tg7Var2 instanceof tg7) {
                        tg7Var2 = null;
                    }
                    ms4 ms4Var = (ms4) tg7Var2;
                    if (ms4Var == null || rp8.e0(ms4Var.a)) {
                        ms4Var = null;
                    }
                    if (ms4Var != null) {
                        arrayList.add(ms4Var);
                    }
                }
                ge2Var = arrayList;
            }
        }
        if (ge2Var != null) {
            return ge2Var;
        }
        throw new va8(gb8.s0, pa8Var.a, 12);
    }

    public boolean x(jx2 jx2Var) {
        String str = jx2Var.o;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }
}

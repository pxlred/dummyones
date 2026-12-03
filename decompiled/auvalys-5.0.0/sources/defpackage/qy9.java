package defpackage;

import ai.onnxruntime.R;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.LruCache;
import android.widget.RemoteViews;
import com.auvalys.music.feature.widget.WidgetControlReceiver;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qy9 {
    public static final LruCache a = new LruCache(6);
    public static final py9 b = new py9(8388608);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0b64  */
    /* JADX WARN: Type inference failed for: r5v106 */
    /* JADX WARN: Type inference failed for: r5v79 */
    /* JADX WARN: Type inference failed for: r5v80, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static RemoteViews a(Context context, ky9 ky9Var, float f, float f2, ay9 ay9Var) throws JSONException {
        String string;
        String string2;
        String strValueOf;
        Bitmap bitmap;
        f90 f90Var;
        hx2 hx2Var;
        RemoteViews remoteViews;
        int i;
        String str;
        String str2;
        String str3;
        ae6 ae6Var;
        Bitmap bitmap2;
        boolean z;
        float f3;
        int i2;
        hg9 hg9Var;
        dn8 dn8Var;
        int i3;
        int i4;
        Bitmap bitmapC;
        int i5;
        String str4;
        int iIntValue;
        boolean z2;
        boolean z3;
        String str5;
        ?? r5;
        float f4;
        float f5;
        boolean z4;
        float f6;
        float f7;
        boolean z5;
        float f8;
        float fMax;
        boolean z6;
        ky9 ky9Var2 = ky9Var;
        context.getClass();
        ky9Var2.getClass();
        ay9Var.getClass();
        Bitmap bitmap3 = ay9Var.c;
        dn8 dn8Var2 = ay9Var.b;
        zw5 zw5Var = ay9Var.a;
        boolean z7 = zw5Var == null;
        if (zw5Var != null) {
            string = zw5Var.b;
            if (string.length() == 0) {
                string = null;
            }
            if (string == null) {
                string = context.getString(R.string.widget_idle_title);
                string.getClass();
            }
        }
        if (z7) {
            string2 = context.getString(R.string.widget_idle_subtitle);
        } else {
            zw5Var.getClass();
            string2 = zw5Var.c;
        }
        string2.getClass();
        if (dn8Var2 == null) {
            strValueOf = null;
        } else {
            dn8 dn8Var3 = dn8Var2.a > 0 ? dn8Var2 : null;
            if (dn8Var3 != null) {
                strValueOf = String.valueOf(dn8Var3.a);
            }
        }
        float f9 = context.getResources().getConfiguration().fontScale;
        Paint paint = oy9.a;
        int i6 = Build.VERSION.SDK_INT;
        boolean z8 = ky9Var2.o;
        boolean z9 = ky9Var2.k;
        boolean z10 = ky9Var2.m;
        boolean z11 = ky9Var2.n;
        boolean z12 = ky9Var2.l;
        jy9 jy9Var = ky9Var2.i;
        hx2 hx2Var2 = hx2.STACK;
        hx2 hx2Var3 = hx2.ROW;
        hx2 hx2Var4 = hx2.BESIDE;
        f90 f90Var2 = f90.h0;
        hx2 hx2Var5 = hx2.MICRO;
        dn8 dn8Var4 = dn8Var2;
        if (i6 >= 31) {
            float fA = v62.A(Math.min(f, f2) * 0.09f, 5.0f, 14.0f);
            float f10 = 2.0f * fA;
            float fMax2 = Math.max(1.0f, f - f10);
            float fMax3 = Math.max(1.0f, f2 - f10);
            float f11 = fMax2 / fMax3;
            float f12 = jy9Var.X;
            if (!z8 || z7) {
                z2 = z9;
                z3 = false;
            } else {
                z2 = z9;
                z3 = true;
            }
            if (!z11 || z7) {
                str5 = string;
                r5 = 0;
            } else {
                str5 = string;
                r5 = 1;
            }
            if ((f11 >= 1.65f || fMax3 >= 78.0f) && fMax2 >= 56.0f) {
                f90Var = f90Var2;
                String str6 = string2;
                if (f11 >= 1.65f) {
                    float f13 = f12 * 15.0f;
                    String str7 = strValueOf;
                    float f14 = f12 * 12.5f;
                    if (!z12 || z7 || f2 < 78.0f) {
                        f7 = 3.0f;
                        z5 = false;
                    } else {
                        f7 = 3.0f;
                        z5 = true;
                    }
                    hx2Var = hx2Var5;
                    float fE = fMax3 - (z5 ? oy9.e(ky9Var2, f12, f9) + 8.0f : 0.0f);
                    if (z2) {
                        f8 = 0.0f;
                        fMax = Math.max(0.0f, Math.min(fE, fMax2 * 0.42f));
                    } else {
                        f8 = 0.0f;
                        fMax = 0.0f;
                    }
                    float f15 = fMax2 - fMax;
                    float f16 = ((f15 - (fMax > f8 ? 10.0f : 0.0f)) - 64.0f) - 6.0f;
                    bitmap = bitmap3;
                    int i7 = r5 + (z3 ? 2 : 0) + 1;
                    if (z7 || f16 / i7 >= 32.0f || fMax3 < 64.0f) {
                        String str8 = str5;
                        remoteViews = null;
                        hg9 hg9VarB = oy9.b(f16, r5, z3, Math.min(44.0f, Math.max(28.0f, fE)), null);
                        boolean zBooleanValue = ((Boolean) hg9VarB.X).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) hg9VarB.Y).booleanValue();
                        float fFloatValue = ((Number) hg9VarB.Z).floatValue();
                        float fC = ((f15 - (fMax <= f8 ? 0.0f : 10.0f)) - 6.0f) - (z7 ? 0.0f : oy9.c(zBooleanValue, zBooleanValue2) * fFloatValue);
                        float fMax4 = Math.max(fMax, fE) - (oy9.d(f14, f9) + (oy9.d(f13, f9) + f7));
                        ky9Var2 = ky9Var;
                        i = 0;
                        f90 f90VarA = oy9.a(ky9Var2, str7, str8, str6, fC, f13, f14, f9, fMax4);
                        string2 = str6;
                        str = str7;
                        ae6Var = new ae6(hx2Var3, false, fA, fMax, fFloatValue, !z7, zBooleanValue, zBooleanValue2, z5, z5 && z10, f13, f14, f12 * 10.5f, f90VarA);
                        str2 = str8;
                    } else {
                        float f17 = jy9Var.X;
                        float f18 = f17 * 15.0f;
                        float f19 = f17 * 12.5f;
                        float fMin = z2 ? Math.min(fMax3, fMax2 * 0.45f) : 0.0f;
                        float f20 = (fMax2 - fMin) - (fMin <= 0.0f ? 0.0f : 12.0f);
                        boolean z13 = z12 && !z7 && f2 >= 78.0f;
                        float fD = fMax3 - (oy9.d(f19, f9) + (oy9.d(f18, f9) + f7));
                        float fE2 = (fD - (z13 ? oy9.e(ky9Var2, f17, f9) + 6.0f : 0.0f)) - 4.0f;
                        if (z7 || fE2 >= 28.0f || !z13) {
                            z6 = z13;
                        } else {
                            fE2 = fD - 4.0f;
                            z6 = false;
                        }
                        hg9 hg9VarB2 = oy9.b(f20, z11 && !z7, z8 && !z7, Math.max(28.0f, Math.min(40.0f, fE2)), null);
                        boolean zBooleanValue3 = ((Boolean) hg9VarB2.X).booleanValue();
                        boolean zBooleanValue4 = ((Boolean) hg9VarB2.Y).booleanValue();
                        float fFloatValue2 = ((Number) hg9VarB2.Z).floatValue();
                        float f21 = fE2 - (z7 ? 0.0f : fFloatValue2);
                        String str9 = str5;
                        ae6 ae6Var2 = new ae6(hx2Var4, false, fA, fMin, fFloatValue2, !z7, zBooleanValue3, zBooleanValue4, z6, z6 && z10, f18, f19, f17 * 10.5f, oy9.a(ky9Var2, str7, str9, str6, f20, f18, f19, f9, f21));
                        str3 = str6;
                        str = str7;
                        str2 = str9;
                        remoteViews = null;
                        i = 0;
                        ae6Var = ae6Var2;
                        ky9Var2 = ky9Var;
                    }
                } else {
                    bitmap = bitmap3;
                    hx2Var = hx2Var5;
                    remoteViews = null;
                    i = 0;
                    float f22 = f12 * 16.0f;
                    float f23 = 13.0f * f12;
                    boolean z14 = z12 && !z7 && f2 >= 100.0f;
                    hg9 hg9VarB3 = oy9.b(fMax2, r5, z3, 44.0f, null);
                    boolean zBooleanValue5 = ((Boolean) hg9VarB3.X).booleanValue();
                    boolean zBooleanValue6 = ((Boolean) hg9VarB3.Y).booleanValue();
                    float fFloatValue3 = ((Number) hg9VarB3.Z).floatValue();
                    float fD2 = (((fMax3 - 10.0f) - (oy9.d(f23, f9) + (oy9.d(f22, f9) + 3.0f))) - (z14 ? oy9.e(ky9Var2, f12, f9) + 6.0f : 0.0f)) - (z7 ? 0.0f : fFloatValue3 + 6.0f);
                    if (!z2 || fD2 < 64.0f || fD2 < fMax2 * 0.55f) {
                        String str10 = str5;
                        String str11 = strValueOf;
                        float f24 = jy9Var.X;
                        float f25 = f24 * 14.0f;
                        float f26 = f24 * 12.0f;
                        float fD3 = oy9.d(f26, f9) + oy9.d(f25, f9) + 3.0f;
                        vc7 vc7Var = new vc7();
                        vc7Var.X = z12 && !z7 && f2 >= 100.0f;
                        hg9 hg9VarB4 = oy9.b(fMax2, z11 && !z7, z8 && !z7, 42.0f, null);
                        boolean zBooleanValue7 = ((Boolean) hg9VarB4.X).booleanValue();
                        boolean zBooleanValue8 = ((Boolean) hg9VarB4.Y).booleanValue();
                        xc7 xc7Var = new xc7();
                        xc7Var.X = ((Number) hg9VarB4.Z).floatValue();
                        if (z7 || !vc7Var.X) {
                            f4 = f26;
                            f5 = fMax3;
                            z4 = z7;
                            f6 = 28.0f;
                        } else {
                            f4 = f26;
                            f5 = fMax3;
                            z4 = z7;
                            f6 = 28.0f;
                            if (oy9.f(f5, vc7Var, ky9Var, f24, f9, z4, xc7Var) < fD3) {
                                vc7Var.X = false;
                            }
                        }
                        if (!z4 && oy9.f(f5, vc7Var, ky9Var, f24, f9, z4, xc7Var) < fD3) {
                            xc7Var.X = Math.max(f6, xc7Var.X - (fD3 - oy9.f(f5, vc7Var, ky9Var, f24, f9, z4, xc7Var)));
                        }
                        float f27 = oy9.f(f5, vc7Var, ky9Var, f24, f9, z4, xc7Var);
                        z7 = z4;
                        float fMin2 = Math.min(fMax2 * 0.45f, 76.0f);
                        float fMin3 = z2 ? Math.min(fMin2, Math.max(f27, Math.min(30.0f, fMin2))) : 0.0f;
                        float f28 = fMin3;
                        f90 f90VarA2 = oy9.a(ky9Var, str11, str10, str6, (fMax2 - fMin3) - (fMin3 <= 0.0f ? 0.0f : 10.0f), f25, f4, f9, Math.max(fMin3, f27) - fD3);
                        float f29 = xc7Var.X;
                        boolean z15 = !z7;
                        boolean z16 = vc7Var.X;
                        ae6 ae6Var3 = new ae6(hx2Var2, false, fA, f28, f29, z15, zBooleanValue7, zBooleanValue8, z16, z16 && z10, f25, f4, f24 * 10.5f, f90VarA2);
                        ky9Var2 = ky9Var;
                        str2 = str10;
                        str = str11;
                        ae6Var = ae6Var3;
                        str3 = str6;
                    } else {
                        float fMin4 = Math.min(fMax2, fD2);
                        String str12 = strValueOf;
                        String str13 = str5;
                        f90 f90VarA3 = oy9.a(ky9Var2, str12, str13, str6, fMax2, f22, f23, f9, fD2 - fMin4);
                        str = str12;
                        str2 = str13;
                        ky9Var2 = ky9Var;
                        str3 = str6;
                        ae6Var = new ae6(hx2.HERO, false, fA, fMin4, fFloatValue3, !z7, zBooleanValue5, zBooleanValue6, z14, z14 && z10, f22, f23, f12 * 10.5f, f90VarA3);
                    }
                }
            } else {
                float fMin5 = z2 ? Math.min(fMax2, fMax3) : 0.0f;
                float fMax5 = fMin5 > 0.0f ? Math.max(26.0f, 0.46f * fMin5) : Math.min(fMax2, fMax3) * 0.78f;
                str = strValueOf;
                bitmap = bitmap3;
                f90Var = f90Var2;
                ae6Var = new ae6(hx2Var5, false, fA, fMin5, fMax5, !z7, false, false, false, false, 0.0f, 0.0f, 0.0f, strValueOf != null && ky9Var2.p && ((fMax2 - Math.max(fMin5, fMax5)) > 36.0f ? 1 : ((fMax2 - Math.max(fMin5, fMax5)) == 36.0f ? 0 : -1)) >= 0 ? f90Var2 : f90.X);
                hx2Var = hx2Var5;
                str2 = str5;
                remoteViews = null;
                i = 0;
            }
            str3 = string2;
        } else {
            String str14 = string;
            String str15 = string2;
            bitmap = bitmap3;
            f90Var = f90Var2;
            hx2Var = hx2Var5;
            remoteViews = null;
            i = 0;
            float f30 = jy9Var.Y;
            float fA2 = v62.A(Math.min(f, f2) * 0.09f, 5.0f, 14.0f);
            if (f < 180.0f) {
                float f31 = f - (2.0f * fA2);
                hg9 hg9VarB5 = oy9.b(f31, z11 && !z7, z8 && !z7, 32.0f, Float.valueOf(32.0f));
                boolean zBooleanValue9 = ((Boolean) hg9VarB5.X).booleanValue();
                boolean zBooleanValue10 = ((Boolean) hg9VarB5.Y).booleanValue();
                boolean z17 = z12 && !z7 && f2 >= 100.0f;
                float f32 = z9 ? 40.0f : 0.0f;
                float f33 = f30 + 14.0f;
                float f34 = f30 + 12.0f;
                String str16 = strValueOf;
                f90 f90VarA4 = oy9.a(ky9Var, str16, str14, str15, (f31 - f32) - 10.0f, f33, f34, f9, f2 >= 130.0f ? 20.0f : 0.0f);
                ky9Var2 = ky9Var;
                str = str16;
                str2 = str14;
                str3 = str15;
                ae6Var = new ae6(hx2Var2, true, fA2, f32, 32.0f, !z7, zBooleanValue9, zBooleanValue10, z17, z17 && z10, f33, f34, 10.5f, f90VarA4);
            } else {
                String str17 = strValueOf;
                if (f2 < 100.0f) {
                    float f35 = f - (2.0f * fA2);
                    float f36 = z9 ? 46.0f : 0.0f;
                    float f37 = f35 - f36;
                    hg9 hg9VarB6 = oy9.b(((f37 - 10.0f) - 64.0f) - 6.0f, z11 && !z7, z8 && !z7, 36.0f, Float.valueOf(36.0f));
                    boolean zBooleanValue11 = ((Boolean) hg9VarB6.X).booleanValue();
                    boolean zBooleanValue12 = ((Boolean) hg9VarB6.Y).booleanValue();
                    boolean z18 = z12 && !z7 && f2 >= 78.0f;
                    float f38 = f30 + 15.0f;
                    float f39 = f30 + 12.5f;
                    f90 f90VarA5 = oy9.a(ky9Var, str17, str14, str15, (f37 - 16.0f) - (z7 ? 0.0f : oy9.c(zBooleanValue11, zBooleanValue12) * 36.0f), f38, f39, f9, 0.0f);
                    ky9Var2 = ky9Var;
                    str = str17;
                    str2 = str14;
                    str3 = str15;
                    ae6Var = new ae6(hx2Var3, true, fA2, f36, 36.0f, !z7, zBooleanValue11, zBooleanValue12, z18, z18 && z10, f38, f39, 10.5f, f90VarA5);
                } else {
                    float f40 = f - (2.0f * fA2);
                    float f41 = z9 ? 82.0f : 0.0f;
                    float f42 = (f40 - f41) - 12.0f;
                    hg9 hg9VarB7 = oy9.b(f42, z11 && !z7, z8 && !z7, 34.0f, Float.valueOf(34.0f));
                    boolean zBooleanValue13 = ((Boolean) hg9VarB7.X).booleanValue();
                    boolean zBooleanValue14 = ((Boolean) hg9VarB7.Y).booleanValue();
                    boolean z19 = z12 && !z7;
                    float f43 = f30 + 15.0f;
                    float f44 = f30 + 12.5f;
                    ky9Var2 = ky9Var;
                    f90 f90VarA6 = oy9.a(ky9Var2, str17, str14, str15, f42, f43, f44, f9, f2 >= 130.0f ? 20.0f : 0.0f);
                    str = str17;
                    str2 = str14;
                    str3 = str15;
                    ae6Var = new ae6(hx2Var4, true, fA2, f41, 34.0f, !z7, zBooleanValue13, zBooleanValue14, z19, z19 && z10, f43, f44, 10.5f, f90VarA6);
                }
            }
        }
        float f45 = context.getResources().getDisplayMetrics().density;
        String packageName = context.getPackageName();
        hx2 hx2Var6 = ae6Var.a;
        RemoteViews remoteViews2 = new RemoteViews(packageName, hx2Var6.X);
        int iIdentityHashCode = bitmap != null ? System.identityHashCode(bitmap) : i;
        String str18 = f + "x" + f2 + "@" + f45 + "|" + ky9Var2.b() + "|" + iIdentityHashCode;
        py9 py9Var = b;
        my9 my9VarX = (my9) py9Var.get(str18);
        RemoteViews remoteViews3 = remoteViews;
        if (my9VarX == null) {
            Integer num = ky9Var2.b;
            if (num != null) {
                iIntValue = num.intValue();
                str4 = str18;
                bitmap2 = bitmap;
            } else {
                if (bitmap == null) {
                    str4 = str18;
                    bitmap2 = bitmap;
                } else {
                    bitmap2 = bitmap;
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, 24, 24, true);
                    bitmapCreateScaledBitmap.getClass();
                    int[] iArr = new int[576];
                    bitmapCreateScaledBitmap.getPixels(iArr, 0, 24, 0, 0, 24, 24);
                    if (bitmapCreateScaledBitmap != bitmap2) {
                        bitmapCreateScaledBitmap.recycle();
                    }
                    float[] fArr = new float[3];
                    double d = 0.0d;
                    double dRed = 0.0d;
                    double dGreen = 0.0d;
                    double dBlue = 0.0d;
                    int i8 = 0;
                    for (int i9 = 576; i8 < i9; i9 = 576) {
                        ea1.g(iArr[i8], fArr);
                        String str19 = str18;
                        double d2 = (fArr[1] * 0.85d) + 0.15d;
                        double dAbs = 1.0d - (Math.abs(fArr[2] - 0.42d) * 1.6d);
                        if (dAbs < 0.05d) {
                            dAbs = 0.05d;
                        }
                        double d3 = d2 * dAbs;
                        d += d3;
                        dRed = (Color.red(r5) * d3) + dRed;
                        dGreen = (Color.green(r5) * d3) + dGreen;
                        dBlue = (Color.blue(r5) * d3) + dBlue;
                        i8++;
                        str18 = str19;
                    }
                    str4 = str18;
                    if (d > 0.0d) {
                        ea1.g(Color.rgb(k75.l0(dRed / d), k75.l0(dGreen / d), k75.l0(dBlue / d)), fArr);
                        float f46 = fArr[1] * 0.8f;
                        if (f46 > 0.55f) {
                            f46 = 0.55f;
                        }
                        fArr[1] = f46;
                        fArr[2] = v62.A(fArr[2], 0.16f, 0.34f);
                        int iA = ea1.a(fArr);
                        if (ea1.e(iA) > 0.18d) {
                            iA = Color.rgb(k75.m0(Color.red(iA) * 0.55f), k75.m0(Color.green(iA) * 0.55f), k75.m0(Color.blue(iA) * 0.55f));
                        }
                        iIntValue = iA;
                    }
                }
                iIntValue = -13945520;
            }
            my9VarX = nl8.x(f, f2, f45, ky9Var, ay9Var.c, iIntValue);
            ky9Var2 = ky9Var;
            py9Var.put(str4, my9VarX);
        } else {
            bitmap2 = bitmap;
        }
        boolean z20 = my9VarX.b;
        remoteViews2.setImageViewBitmap(R.id.widget_bg, my9VarX.a);
        int i10 = z20 ? -15000801 : -1;
        int i11 = z20 ? -1290069217 : -1073741825;
        int i12 = z20 ? -1726276833 : -1493172225;
        int i13 = z20 ? -1290069217 : -637534209;
        int iM0 = k75.m0(ae6Var.c * f45);
        remoteViews2.setViewPadding(R.id.widget_content, iM0, iM0, iM0, iM0);
        RemoteViews remoteViews4 = remoteViews2;
        float f47 = ae6Var.d;
        if (f47 > 0.0f) {
            remoteViews4.setViewVisibility(R.id.widget_cover, 0);
            int iM02 = k75.m0(f47 * f45);
            gy9 gy9Var = ky9Var2.h;
            if (bitmap2 != null) {
                bitmapC = nl8.C(bitmap2, gy9Var, iM02);
                z = z20;
                f3 = f45;
                i2 = i13;
            } else {
                gy9Var.getClass();
                z = z20;
                int iB = v62.B(iM02, 24, 256);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iB, iB, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                f3 = f45;
                i2 = i13;
                canvas.drawColor(Color.rgb(20, 20, 21));
                try {
                    int iM03 = k75.m0((iB * 18.0f) / 72.0f);
                    int[] iArr2 = {R.drawable.ic_launcher_background, R.drawable.ic_launcher_foreground};
                    int i14 = 0;
                    for (int i15 = 2; i14 < i15; i15 = 2) {
                        int i16 = i14;
                        Drawable drawable = context.getDrawable(iArr2[i14]);
                        if (drawable != null) {
                            int i17 = -iM03;
                            i5 = iM03;
                            int i18 = iB + i5;
                            drawable.setBounds(i17, i17, i18, i18);
                            drawable.draw(canvas);
                        } else {
                            i5 = iM03;
                        }
                        i14 = i16 + 1;
                        iM03 = i5;
                    }
                } catch (Throwable unused) {
                }
                bitmapC = nl8.C(bitmapCreateBitmap, gy9Var, iB);
                bitmapCreateBitmap.recycle();
            }
            remoteViews4.setImageViewBitmap(R.id.widget_cover, bitmapC);
            if (Build.VERSION.SDK_INT >= 31) {
                remoteViews4.setViewLayoutWidth(R.id.widget_cover, f47, 1);
                remoteViews4.setViewLayoutHeight(R.id.widget_cover, f47, 1);
            }
        } else {
            z = z20;
            f3 = f45;
            i2 = i13;
            remoteViews4.setViewVisibility(R.id.widget_cover, 8);
        }
        hx2 hx2Var7 = hx2Var;
        if (hx2Var6 != hx2Var7) {
            remoteViews4.setTextViewText(R.id.widget_title, str2);
            remoteViews4.setTextColor(R.id.widget_title, i10);
            remoteViews4.setTextViewText(R.id.widget_artist, str3);
            remoteViews4.setTextColor(R.id.widget_artist, i11);
            float f48 = ae6Var.k;
            if (f48 > 0.0f) {
                i4 = 2;
                remoteViews4.setTextViewTextSize(R.id.widget_title, 2, f48);
            } else {
                i4 = 2;
            }
            float f49 = ae6Var.l;
            if (f49 > 0.0f) {
                remoteViews4.setTextViewTextSize(R.id.widget_artist, i4, f49);
            }
        }
        dg2 dg2Var = f90.j0;
        dg2Var.getClass();
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (u1Var.hasNext()) {
            f90 f90Var3 = (f90) u1Var.next();
            int iOrdinal = f90Var3.ordinal();
            if (iOrdinal == 0) {
                hg9Var = remoteViews3;
            } else if (iOrdinal == 1) {
                hg9Var = new hg9(Integer.valueOf(R.id.widget_badge_title), Integer.valueOf(R.id.widget_badge_title_icon), Integer.valueOf(R.id.widget_badge_title_text));
            } else if (iOrdinal == 2) {
                hg9Var = new hg9(Integer.valueOf(R.id.widget_badge_artist), Integer.valueOf(R.id.widget_badge_artist_icon), Integer.valueOf(R.id.widget_badge_artist_text));
            } else {
                if (iOrdinal != 3) {
                    k91.d();
                    return remoteViews3;
                }
                hg9Var = new hg9(Integer.valueOf(R.id.widget_badge_line), Integer.valueOf(R.id.widget_badge_line_icon), Integer.valueOf(R.id.widget_badge_line_text));
            }
            if (hg9Var != 0) {
                int iIntValue2 = ((Number) hg9Var.X).intValue();
                int iIntValue3 = ((Number) hg9Var.Y).intValue();
                int iIntValue4 = ((Number) hg9Var.Z).intValue();
                f90 f90Var4 = f90Var;
                if (hx2Var6 != hx2Var7 || f90Var3 == f90Var4) {
                    if (f90Var3 != ae6Var.n || str == null || dn8Var4 == null) {
                        dn8Var = dn8Var4;
                        remoteViews4.setViewVisibility(iIntValue2, 8);
                    } else {
                        dn8Var = dn8Var4;
                        boolean z21 = dn8Var.b;
                        remoteViews4.setViewVisibility(iIntValue2, 0);
                        if (z21) {
                            int i19 = dn8Var.a;
                            int i20 = 0;
                            for (int i21 = 0; i21 < 10; i21++) {
                                if (i19 >= y06.y[i21]) {
                                    i20 = i21;
                                }
                            }
                            i3 = y06.z[i20];
                        } else {
                            i3 = -7630695;
                        }
                        remoteViews4.setInt(iIntValue3, "setColorFilter", i3);
                        remoteViews4.setTextViewText(iIntValue4, str);
                        remoteViews4.setTextColor(iIntValue4, z21 ? i10 : i12);
                    }
                    dn8Var4 = dn8Var;
                }
                f90Var = f90Var4;
            }
        }
        remoteViews4.setImageViewResource(R.id.widget_play, (zw5Var == null || !zw5Var.e) ? R.drawable.widget_ic_play : R.drawable.widget_ic_pause);
        boolean z22 = ky9Var.j == hy9.X || hx2Var6 == hx2Var7;
        remoteViews4.setViewVisibility(R.id.widget_play_disc, z22 ? 0 : 8);
        remoteViews4.setInt(R.id.widget_play_disc, "setColorFilter", z ? -15000801 : -1);
        remoteViews4.setInt(R.id.widget_play, "setColorFilter", z22 ? z ? -1 : -15395044 : i10);
        boolean z23 = ae6Var.f;
        remoteViews4.setViewVisibility(R.id.widget_play_frame, z23 ? 0 : 8);
        float f50 = ae6Var.e;
        if (f50 > 0.0f) {
            if (Build.VERSION.SDK_INT >= 31) {
                remoteViews4.setViewLayoutWidth(R.id.widget_play_frame, f50, 1);
                remoteViews4.setViewLayoutHeight(R.id.widget_play_frame, f50, 1);
            }
            int iM04 = hx2Var6 == hx2Var7 ? 0 : k75.m0(0.11f * f50 * f3);
            remoteViews4.setViewPadding(R.id.widget_play_disc, iM04, iM04, iM04, iM04);
            int iM05 = k75.m0((hx2Var6 == hx2Var7 ? 0.28f : z22 ? 0.33f : 0.24f) * f50 * f3);
            remoteViews4.setViewPadding(R.id.widget_play, iM05, iM05, iM05, iM05);
            remoteViews4 = remoteViews4;
        }
        if (hx2Var6 != hx2Var7) {
            remoteViews4.setViewVisibility(R.id.widget_buttons, z23 ? 0 : 8);
            remoteViews4.setViewVisibility(R.id.widget_like_box, ae6Var.g ? 0 : 8);
            boolean z24 = ae6Var.h;
            remoteViews4.setViewVisibility(R.id.widget_prev_box, z24 ? 0 : 8);
            remoteViews4.setViewVisibility(R.id.widget_next_box, z24 ? 0 : 8);
            if (zw5Var != null) {
                boolean z25 = zw5Var.h;
                remoteViews4.setImageViewResource(R.id.widget_like, z25 ? R.drawable.widget_ic_heart_filled : R.drawable.widget_ic_heart);
                remoteViews4.setInt(R.id.widget_like, "setColorFilter", z25 ? -41862 : i10);
                remoteViews4.setInt(R.id.widget_prev, "setColorFilter", i10);
                remoteViews4.setInt(R.id.widget_next, "setColorFilter", i10);
                if (f50 > 0.0f) {
                    int[] iArr3 = {R.id.widget_like, R.id.widget_prev, R.id.widget_next};
                    for (int i22 = 0; i22 < 3; i22++) {
                        int i23 = iArr3[i22];
                        if (Build.VERSION.SDK_INT >= 31) {
                            remoteViews4.setViewLayoutWidth(i23, f50, 1);
                            remoteViews4.setViewLayoutHeight(i23, f50, 1);
                        }
                        int iM06 = k75.m0((i23 == R.id.widget_like ? 0.27f : 0.24f) * f50 * f3);
                        remoteViews4.setViewPadding(i23, iM06, iM06, iM06, iM06);
                    }
                }
                remoteViews4.setViewVisibility(R.id.widget_progress_block, ae6Var.i ? 0 : 8);
                remoteViews4.setViewVisibility(R.id.widget_progress, z ? 8 : 0);
                remoteViews4.setViewVisibility(R.id.widget_progress_dark, z ? 0 : 8);
                boolean z26 = ae6Var.j;
                remoteViews4.setViewVisibility(R.id.widget_elapsed, z26 ? 0 : 8);
                remoteViews4.setViewVisibility(R.id.widget_total, z26 ? 0 : 8);
                int i24 = i2;
                remoteViews4.setTextColor(R.id.widget_elapsed, i24);
                remoteViews4.setTextColor(R.id.widget_total, i24);
                float f51 = ae6Var.m;
                if (f51 > 0.0f) {
                    remoteViews4.setTextViewTextSize(R.id.widget_elapsed, 2, f51);
                    remoteViews4.setTextViewTextSize(R.id.widget_total, 2, f51);
                }
                f(remoteViews4, zw5Var);
            }
        }
        PendingIntent pendingIntentD = d(context);
        remoteViews4.setOnClickPendingIntent(R.id.widget_root, pendingIntentD);
        remoteViews4.setOnClickPendingIntent(R.id.widget_cover, pendingIntentD);
        if (hx2Var6 != hx2Var7) {
            remoteViews4.setOnClickPendingIntent(R.id.widget_text, pendingIntentD);
        }
        if (z7) {
            remoteViews4.setOnClickPendingIntent(R.id.widget_play_frame, pendingIntentD);
            remoteViews4.setOnClickPendingIntent(R.id.widget_play, pendingIntentD);
        } else {
            int i25 = WidgetControlReceiver.a;
            remoteViews4.setOnClickPendingIntent(R.id.widget_play_frame, kl8.t(context, "com.auvalys.music.widget.PLAY_PAUSE"));
            remoteViews4.setOnClickPendingIntent(R.id.widget_play, kl8.t(context, "com.auvalys.music.widget.PLAY_PAUSE"));
            if (hx2Var6 != hx2Var7) {
                remoteViews4.setOnClickPendingIntent(R.id.widget_like, kl8.t(context, "com.auvalys.music.widget.LIKE"));
                remoteViews4.setOnClickPendingIntent(R.id.widget_prev, kl8.t(context, "com.auvalys.music.widget.PREVIOUS"));
                remoteViews4.setOnClickPendingIntent(R.id.widget_next, kl8.t(context, "com.auvalys.music.widget.NEXT"));
            }
        }
        return remoteViews4;
    }

    public static String b(long j) {
        long j2 = j / 1000;
        if (j2 < 0) {
            j2 = 0;
        }
        return String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)}, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f3  */
    /* JADX WARN: Type inference failed for: r2v2, types: [tg7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap c(Context context, String str) {
        Bitmap tg7Var;
        kg7 kg7VarE;
        t77 t77Var;
        Bitmap bitmap;
        context.getClass();
        if (str != null && str.length() != 0) {
            LruCache lruCache = a;
            Bitmap bitmap2 = (Bitmap) lruCache.get(str);
            if (bitmap2 != null) {
                return bitmap2;
            }
            try {
                Pattern patternCompile = Pattern.compile("=w\\d+-h\\d+[^/]*$");
                patternCompile.getClass();
                String strReplaceAll = patternCompile.matcher(str).replaceAll("=w300-h300-l90-rj");
                strReplaceAll.getClass();
                ry5 ry5VarA = y76.D(context).c.a();
                ry5VarA.a(8L, TimeUnit.SECONDS);
                sy5 sy5Var = new sy5(ry5VarA);
                r81 r81Var = new r81((byte) 14);
                r81Var.P(strReplaceAll);
                kg7VarE = new e77(sy5Var, r81Var.m(), false).e();
                try {
                } finally {
                }
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (kg7VarE.j() && (t77Var = kg7VarE.k0) != null) {
                byte[] bArrJ = t77Var.j();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeByteArray(bArrJ, 0, bArrJ.length, options);
                int i = 1;
                while (true) {
                    int i2 = i * 2;
                    if (Math.max(options.outWidth, options.outHeight) / i2 < 300) {
                        break;
                    }
                    i = i2;
                }
                int length = bArrJ.length;
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = i;
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrJ, 0, length, options2);
                if (bitmapDecodeByteArray == null) {
                    bitmap = null;
                    kg7VarE.close();
                    tg7Var = bitmap;
                    bitmap = tg7Var instanceof tg7 ? null : tg7Var;
                    if (bitmap != null) {
                        lruCache.put(str, bitmap);
                    }
                } else {
                    int iMax = Math.max(bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
                    bitmap = bitmapDecodeByteArray;
                    if (iMax > 256) {
                        float f = 256.0f / iMax;
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, Math.max(1, k75.m0(bitmapDecodeByteArray.getWidth() * f)), Math.max(1, k75.m0(bitmapDecodeByteArray.getHeight() * f)), true);
                        if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                            bitmapDecodeByteArray.recycle();
                        }
                        bitmap = bitmapCreateScaledBitmap;
                    }
                    kg7VarE.close();
                    tg7Var = bitmap;
                    bitmap = tg7Var instanceof tg7 ? null : tg7Var;
                    if (bitmap != null) {
                    }
                }
            } else {
                bitmap = null;
                kg7VarE.close();
                tg7Var = bitmap;
                bitmap = tg7Var instanceof tg7 ? null : tg7Var;
                if (bitmap != null) {
                }
            }
        }
        return bitmap;
    }

    public static PendingIntent d(Context context) {
        context.getClass();
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage == null) {
            launchIntentForPackage = new Intent().setClassName(context, "com.auvalys.music.MainActivity");
            launchIntentForPackage.getClass();
        }
        launchIntentForPackage.addFlags(270532608);
        PendingIntent activity = PendingIntent.getActivity(context, 7100, launchIntentForPackage, 201326592);
        activity.getClass();
        return activity;
    }

    public static g76 e(float f, float f2) {
        return new g76(Float.valueOf(Math.max(40.0f, f)), Float.valueOf(Math.max(40.0f, f2)));
    }

    public static void f(RemoteViews remoteViews, zw5 zw5Var) {
        long j = zw5Var != null ? zw5Var.g : 0L;
        long j2 = zw5Var != null ? zw5Var.f : 0L;
        long j3 = j > 0 ? j : Long.MAX_VALUE;
        if (j2 > j3) {
            j2 = j3;
        }
        int iB = j > 0 ? v62.B((int) ((1000 * j2) / j), 0, 1000) : 0;
        remoteViews.setProgressBar(R.id.widget_progress, 1000, iB, false);
        remoteViews.setProgressBar(R.id.widget_progress_dark, 1000, iB, false);
        String strB = "";
        remoteViews.setTextViewText(R.id.widget_elapsed, zw5Var == null ? "" : b(j2));
        if (zw5Var != null && j > 0) {
            strB = b(j);
        }
        remoteViews.setTextViewText(R.id.widget_total, strB);
    }
}

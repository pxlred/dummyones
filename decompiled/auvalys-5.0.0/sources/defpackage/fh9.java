package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class fh9 {
    public static final sp8 a;
    public static final l78 b;
    public static Paint c;

    static {
        Trace.beginSection(or8.o("TypefaceCompat static init"));
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            a = new kh9();
        } else if (i >= 29) {
            a = new jh9();
        } else if (i >= 28) {
            a = new ih9();
        } else {
            a = new hh9();
        }
        b = new l78(16);
        c = null;
        Trace.endSection();
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00de, code lost:
    
        r0 = r6.build();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, pw2 pw2Var, Resources resources, int i, String str, int i2, dt1 dt1Var) {
        Typeface typefaceK;
        Typeface typefaceBuild;
        FontFamily fontFamilyBuild;
        boolean z = pw2Var instanceof sw2;
        l78 l78Var = b;
        if (z) {
            sw2 sw2Var = (sw2) pw2Var;
            String str2 = sw2Var.b;
            byte b2 = 1;
            if (TextUtils.isEmpty(str2) || (typefaceBuild = c(str2)) == null) {
                ArrayList arrayList = sw2Var.a;
                if (arrayList.size() == 1) {
                    typefaceBuild = c(((jw2) arrayList.get(0)).e);
                } else if (Build.VERSION.SDK_INT < 31) {
                    typefaceBuild = null;
                } else {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= arrayList.size()) {
                                    break;
                                }
                                jw2 jw2Var = (jw2) arrayList.get(i4);
                                if (i4 == arrayList.size() - 1 && TextUtils.isEmpty(jw2Var.f)) {
                                    customFallbackBuilder.setSystemFallback(jw2Var.e);
                                    break;
                                }
                                String str3 = jw2Var.e;
                                String str4 = jw2Var.f;
                                Font fontD = d(c(str3));
                                if (fontD == null) {
                                    Log.w("TypefaceCompat", "Unable identify the primary font for " + jw2Var.e + ". Falling back to provider font.");
                                    break;
                                }
                                if (TextUtils.isEmpty(str4)) {
                                    fontFamilyBuild = new FontFamily.Builder(fontD).build();
                                } else {
                                    try {
                                        fontFamilyBuild = new FontFamily.Builder(me7.k(fontD).setFontVariationSettings(str4).build()).build();
                                    } catch (IOException unused) {
                                        Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                    }
                                }
                                if (customFallbackBuilder == null) {
                                    customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild);
                                } else {
                                    customFallbackBuilder.addCustomFallback(fontFamilyBuild);
                                }
                                i4++;
                            }
                        } else {
                            if (c(((jw2) arrayList.get(i3)).e) == null) {
                                break;
                            }
                            i3++;
                        }
                    }
                    typefaceBuild = null;
                }
            }
            if (typefaceBuild != null) {
                l78Var.f(b(resources, i, str, i2), typefaceBuild);
                return typefaceBuild;
            }
            Handler handler = new Handler(Looper.getMainLooper());
            jm8 jm8Var = new jm8((byte) 15);
            ArrayList arrayList2 = sw2Var.a;
            lj2 lj2Var = new lj2(handler, b2);
            yq3 yq3Var = new yq3(jm8Var, lj2Var, (byte) 9);
            if (arrayList2.size() > 1) {
                qi0.n("Fallbacks with blocking fetches are not supported for performance reasons");
                return null;
            }
            jw2 jw2Var2 = (jw2) arrayList2.get(0);
            l78 l78Var2 = ow2.a;
            ArrayList arrayList3 = new ArrayList(1);
            Object obj = new Object[]{jw2Var2}[0];
            Objects.requireNonNull(obj);
            arrayList3.add(obj);
            List listUnmodifiableList = Collections.unmodifiableList(arrayList3);
            StringBuilder sb = new StringBuilder();
            for (int i5 = 0; i5 < listUnmodifiableList.size(); i5++) {
                sb.append(((jw2) listUnmodifiableList.get(i5)).g);
                sb.append("-0");
                if (i5 < listUnmodifiableList.size() - 1) {
                    sb.append(";");
                }
            }
            String string = sb.toString();
            typefaceK = (Typeface) ow2.a.d(string);
            if (typefaceK != null) {
                lj2Var.execute(new m23(jm8Var, typefaceK, b2));
            } else {
                ArrayList arrayList4 = new ArrayList(1);
                Object obj2 = new Object[]{jw2Var2}[0];
                Objects.requireNonNull(obj2);
                arrayList4.add(obj2);
                nw2 nw2VarA = ow2.a(string, context, Collections.unmodifiableList(arrayList4));
                yq3Var.Z(nw2VarA);
                typefaceK = nw2VarA.a;
            }
        } else {
            typefaceK = a.k(context, (qw2) pw2Var, resources);
        }
        if (typefaceK != null) {
            l78Var.f(b(resources, i, str, i2), typefaceK);
        }
        return typefaceK;
    }

    public static String b(Resources resources, int i, String str, int i2) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + "-0";
    }

    public static Typeface c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    public static Font d(Typeface typeface) {
        Paint paint = c;
        if (paint == null) {
            paint = new Paint();
            c = paint;
        }
        paint.setTextSize(10.0f);
        c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}

package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ow2 {
    public static final l78 a = new l78(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final z48 d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ga3((byte) 1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new z48();
    }

    public static nw2 a(String str, Context context, List list) {
        int i;
        Typeface typefaceL;
        l78 l78Var = a;
        Trace.beginSection(or8.o("getFontSync"));
        try {
            Typeface typeface = (Typeface) l78Var.d(str);
            if (typeface != null) {
                return new nw2(typeface);
            }
            as0 as0VarA = iw2.a(context, list);
            List list2 = (List) as0VarA.Y;
            boolean z = as0VarA.X;
            if (z) {
                i = !z ? -3 : -2;
            } else {
                cx2[] cx2VarArr = (cx2[]) list2.get(0);
                if (cx2VarArr == null || cx2VarArr.length == 0) {
                    i = 1;
                } else {
                    int length = cx2VarArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            i = 0;
                            break;
                        }
                        int i3 = cx2VarArr[i2].f;
                        if (i3 == 0) {
                            i2++;
                        } else if (i3 >= 0) {
                            i = i3;
                        }
                    }
                }
            }
            if (i != 0) {
                return new nw2(i);
            }
            if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                cx2[] cx2VarArr2 = (cx2[]) list2.get(0);
                sp8 sp8Var = fh9.a;
                Trace.beginSection(or8.o("TypefaceCompat.createFromFontInfo"));
                typefaceL = fh9.a.l(context, cx2VarArr2);
                Trace.endSection();
            } else {
                sp8 sp8Var2 = fh9.a;
                Trace.beginSection(or8.o("TypefaceCompat.createFromFontInfoWithFallback"));
                typefaceL = fh9.a.m(context, list2);
                Trace.endSection();
            }
            if (typefaceL == null) {
                return new nw2(-3);
            }
            l78Var.f(str, typefaceL);
            return new nw2(typefaceL);
        } catch (PackageManager.NameNotFoundException unused) {
            return new nw2(-1);
        } catch (Throwable th) {
            throw th;
        } finally {
            Trace.endSection();
        }
    }
}

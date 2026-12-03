package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c09 {
    public static final c09 a = new c09();

    public static StaticLayout a(String str, TextPaint textPaint, int i, int i2, Layout.Alignment alignment) {
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, Math.max(1, i)).setAlignment(alignment).setMaxLines(i2).setEllipsize(TextUtils.TruncateAt.END).setLineSpacing(0.0f, 1.05f).build();
        staticLayoutBuild.getClass();
        return staticLayoutBuild;
    }

    public static Paint b(Typeface typeface, float f, int i) {
        Paint paint = new Paint(129);
        paint.setTypeface(typeface);
        paint.setTextSize(f);
        paint.setColor(i);
        return paint;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, s09 s09Var, String str, Integer num, qz8 qz8Var, fk1 fk1Var) {
        a09 a09Var;
        qz8 qz8Var2;
        String str2;
        Integer num2;
        Context context2;
        s09 s09Var2;
        if (fk1Var instanceof a09) {
            a09Var = (a09) fk1Var;
            int i = a09Var.o0;
            if ((i & Integer.MIN_VALUE) != 0) {
                a09Var.o0 = i - Integer.MIN_VALUE;
            } else {
                a09Var = new a09(this, fk1Var);
            }
        }
        Object objX0 = a09Var.m0;
        int i2 = a09Var.o0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            nj8 nj8Var = new nj8(qz8Var, context, ek1Var, (byte) 5);
            a09Var.h0 = context;
            a09Var.i0 = s09Var;
            a09Var.j0 = str;
            a09Var.k0 = num;
            a09Var.l0 = qz8Var;
            a09Var.o0 = 1;
            objX0 = rr5.x0(mw1Var, nj8Var, a09Var);
            if (objX0 != jm1Var) {
                qz8Var2 = qz8Var;
                str2 = str;
                num2 = num;
                context2 = context;
                s09Var2 = s09Var;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objX0);
                return objX0;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        qz8 qz8Var3 = a09Var.l0;
        Integer num3 = a09Var.k0;
        String str3 = a09Var.j0;
        s09 s09Var3 = a09Var.i0;
        Context context3 = a09Var.h0;
        x32.R(objX0);
        qz8Var2 = qz8Var3;
        num2 = num3;
        str2 = str3;
        s09Var2 = s09Var3;
        context2 = context3;
        px1 px1Var2 = w32.a;
        c81 c81Var = new c81(context2, s09Var2, str2, num2, qz8Var2, (Bitmap) objX0, (ek1) null);
        a09Var.h0 = null;
        a09Var.i0 = null;
        a09Var.j0 = null;
        a09Var.k0 = null;
        a09Var.l0 = null;
        a09Var.o0 = 2;
        Object objX02 = rr5.x0(px1Var2, c81Var, a09Var);
        return objX02 == jm1Var ? jm1Var : objX02;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Context context, s09 s09Var, String str, Integer num, qz8 qz8Var, fk1 fk1Var) {
        b09 b09Var;
        Object tg7Var;
        Bitmap bitmap;
        Uri uri;
        if (fk1Var instanceof b09) {
            b09Var = (b09) fk1Var;
            int i = b09Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                b09Var.l0 = i - Integer.MIN_VALUE;
            } else {
                b09Var = new b09(this, fk1Var);
            }
        }
        b09 b09Var2 = b09Var;
        Object objX0 = b09Var2.j0;
        int i2 = b09Var2.l0;
        byte b = 2;
        ek1 ek1Var = null;
        Object obj = jm1.X;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (i2 == 0) {
            x32.R(objX0);
            b09Var2.h0 = context;
            b09Var2.i0 = null;
            b09Var2.l0 = 1;
            objX0 = c(context, s09Var, str, num, qz8Var, b09Var2);
            if (objX0 == obj) {
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        x32.R(objX0);
                        return objX0;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bitmap = b09Var2.i0;
                context = b09Var2.h0;
                x32.R(objX0);
                uri = (Uri) objX0;
                bitmap.recycle();
                if (uri != null) {
                    return Boolean.FALSE;
                }
                px1 px1Var = w32.a;
                q83 q83Var = q55.a;
                c70 c70Var = new c70(context, uri, ek1Var, (byte) 5);
                b09Var2.h0 = null;
                b09Var2.i0 = null;
                b09Var2.l0 = 3;
                Object objX02 = rr5.x0(q83Var, c70Var, b09Var2);
                return objX02 == obj ? obj : objX02;
            }
            context = b09Var2.h0;
            x32.R(objX0);
        }
        tg7Var = (Bitmap) objX0;
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        bitmap = (Bitmap) tg7Var;
        if (bitmap == null) {
            return Boolean.FALSE;
        }
        px1 px1Var2 = w32.a;
        mw1 mw1Var = mw1.Z;
        kt6 kt6Var = new kt6(context, bitmap, ek1Var, b);
        b09Var2.h0 = context;
        b09Var2.i0 = bitmap;
        b09Var2.l0 = 2;
        objX0 = rr5.x0(mw1Var, kt6Var, b09Var2);
        if (objX0 != obj) {
            uri = (Uri) objX0;
            bitmap.recycle();
            if (uri != null) {
            }
        }
    }
}

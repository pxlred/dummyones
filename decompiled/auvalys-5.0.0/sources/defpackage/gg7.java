package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gg7 {
    public static gg7 d;
    public final WeakHashMap a = new WeakHashMap(0);
    public TypedValue b;
    public boolean c;

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        new LinkedHashMap(0, 0.75f, true);
    }

    public final Drawable a(int i, Context context) throws Resources.NotFoundException {
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        TypedValue typedValue = this.b;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.b = typedValue;
        }
        context.getResources().getValue(i, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        synchronized (this) {
            sy4 sy4Var = (sy4) this.a.get(context);
            if (sy4Var != null && (weakReference = (WeakReference) sy4Var.a(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    sy4Var.d(j);
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        return null;
    }

    public final synchronized Drawable b(int i, Context context) {
        return c(i, context);
    }

    public final synchronized Drawable c(int i, Context context) {
        Drawable drawableA;
        try {
            if (!this.c) {
                this.c = true;
                Drawable drawableB = b(R.drawable.abc_vector_test, context);
                if (drawableB == null || !"android.graphics.drawable.VectorDrawable".equals(drawableB.getClass().getName())) {
                    this.c = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(i, context);
            if (drawableA == null) {
                drawableA = context.getDrawable(i);
            }
            if (drawableA != null) {
                synchronized (this) {
                }
            }
            if (drawableA != null) {
                int[] iArr = x92.a;
                String name = drawableA.getClass().getName();
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29 && i2 < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
                    int[] state = drawableA.getState();
                    if (state == null || state.length == 0) {
                        drawableA.setState(x92.a);
                    } else {
                        drawableA.setState(x92.b);
                    }
                    drawableA.setState(state);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }
}

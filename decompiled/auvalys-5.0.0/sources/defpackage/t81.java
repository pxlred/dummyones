package defpackage;

import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RenderEffect;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class t81 {
    public static final w81 a = a(1.5f);

    public static final w81 a(float f) {
        float f2 = 1.0f - f;
        float f3 = 0.213f * f2 * 1.0f;
        float f4 = 0.715f * f2 * 1.0f;
        float f5 = f2 * 0.072f * 1.0f;
        float f6 = f * 1.0f;
        float[] fArr = {f3 + f6, f4, f5, 0.0f, 0.0f, f3, f4 + f6, f5, 0.0f, 0.0f, f3, f4, f6 + f5, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        w81 w81Var = new w81(new ColorMatrixColorFilter(fArr));
        w81Var.b = fArr;
        return w81Var;
    }

    public static final void b(f92 f92Var, s81 s81Var) {
        pk pkVar;
        s81Var.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            le7 le7Var = f92Var.j0;
            ColorFilter colorFilter = s81Var.a;
            if (le7Var != null) {
                RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(colorFilter, le7Var.a());
                renderEffectCreateColorFilterEffect.getClass();
                pkVar = new pk(renderEffectCreateColorFilterEffect);
            } else {
                RenderEffect renderEffectCreateColorFilterEffect2 = RenderEffect.createColorFilterEffect(colorFilter);
                renderEffectCreateColorFilterEffect2.getClass();
                pkVar = new pk(renderEffectCreateColorFilterEffect2);
            }
            f92Var.j0 = pkVar;
        }
    }
}

package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.animation.PathInterpolator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a91 {
    public final byte a;
    public final rz6 b;
    public lr3 c;
    public lr3 d;
    public sz6 e;
    public final ColorDrawable f;
    public boolean g;
    public int h;

    static {
        new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
        new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);
        new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a91(int i, int i2) {
        rz6 rz6Var = new rz6();
        rz6Var.a = -1;
        rz6Var.b = -1;
        lr3 lr3Var = lr3.e;
        rz6Var.c = lr3Var;
        rz6Var.d = false;
        rz6Var.e = null;
        rz6Var.f = 0.0f;
        rz6Var.g = 0.0f;
        rz6Var.h = 1.0f;
        this.b = rz6Var;
        this.c = lr3Var;
        this.d = lr3Var;
        this.e = null;
        if (i != 1 && i != 2 && i != 4 && i != 8) {
            qi0.n(u06.k(i, "Unexpected side: "));
            throw null;
        }
        this.a = i;
        ColorDrawable colorDrawable = new ColorDrawable();
        this.f = colorDrawable;
        this.h = 0;
        this.g = true;
        if (i2 != 0) {
            this.h = i2;
            colorDrawable.setColor(i2);
            rz6Var.e = colorDrawable;
            ya4 ya4Var = rz6Var.i;
            if (ya4Var != null) {
                ((View) ya4Var.Y).setBackground(colorDrawable);
            }
        }
    }

    public final void a(float f) {
        float f2 = f * 1.0f;
        rz6 rz6Var = this.b;
        if (rz6Var.h != f2) {
            rz6Var.h = f2;
            ya4 ya4Var = rz6Var.i;
            if (ya4Var != null) {
                ((View) ya4Var.Y).setAlpha(f2);
            }
        }
    }

    public final void b(float f) {
        float f2 = f * 1.0f;
        rz6 rz6Var = this.b;
        byte b = this.a;
        if (b == 1) {
            float f3 = (-(1.0f - f2)) * rz6Var.a;
            if (rz6Var.f != f3) {
                rz6Var.f = f3;
                ya4 ya4Var = rz6Var.i;
                if (ya4Var != null) {
                    ((View) ya4Var.Y).setTranslationX(f3);
                    return;
                }
                return;
            }
            return;
        }
        if (b == 2) {
            float f4 = (-(1.0f - f2)) * rz6Var.b;
            if (rz6Var.g != f4) {
                rz6Var.g = f4;
                ya4 ya4Var2 = rz6Var.i;
                if (ya4Var2 != null) {
                    ((View) ya4Var2.Y).setTranslationY(f4);
                    return;
                }
                return;
            }
            return;
        }
        if (b == 4) {
            float f5 = (1.0f - f2) * rz6Var.a;
            if (rz6Var.f != f5) {
                rz6Var.f = f5;
                ya4 ya4Var3 = rz6Var.i;
                if (ya4Var3 != null) {
                    ((View) ya4Var3.Y).setTranslationX(f5);
                    return;
                }
                return;
            }
            return;
        }
        if (b != 8) {
            return;
        }
        float f6 = (1.0f - f2) * rz6Var.b;
        if (rz6Var.g != f6) {
            rz6Var.g = f6;
            ya4 ya4Var4 = rz6Var.i;
            if (ya4Var4 != null) {
                ((View) ya4Var4.Y).setTranslationY(f6);
            }
        }
    }
}

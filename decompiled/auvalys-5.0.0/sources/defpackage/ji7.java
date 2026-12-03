package defpackage;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ji7 extends View {
    public static final int[] m0 = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] n0 = new int[0];
    public oj9 h0;
    public Boolean i0;
    public Long j0;
    public zm2 k0;
    public x6 l0;

    private final void setRippleState(boolean z) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.k0;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.j0;
        long jLongValue = jCurrentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (z || jLongValue >= 5) {
            int[] iArr = z ? m0 : n0;
            oj9 oj9Var = this.h0;
            if (oj9Var != null) {
                oj9Var.setState(iArr);
            }
        } else {
            zm2 zm2Var = new zm2((Object) this, (byte) 19);
            this.k0 = zm2Var;
            postDelayed(zm2Var, 50L);
        }
        this.j0 = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$1(ji7 ji7Var) {
        oj9 oj9Var = ji7Var.h0;
        if (oj9Var != null) {
            oj9Var.setState(n0);
        }
        ji7Var.k0 = null;
    }

    public final void b(gv6 gv6Var, boolean z, long j, int i, long j2, float f, x6 x6Var) {
        long j3 = gv6Var.a;
        if (this.h0 == null || !Boolean.valueOf(z).equals(this.i0)) {
            oj9 oj9Var = new oj9(z);
            setBackground(oj9Var);
            this.h0 = oj9Var;
            this.i0 = Boolean.valueOf(z);
        }
        oj9 oj9Var2 = this.h0;
        oj9Var2.getClass();
        this.l0 = x6Var;
        e(f, i, j, j2);
        if (z) {
            oj9Var2.setHotspot(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (4294967295L & j3)));
        } else {
            oj9Var2.setHotspot(oj9Var2.getBounds().centerX(), oj9Var2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.l0 = null;
        zm2 zm2Var = this.k0;
        if (zm2Var != null) {
            removeCallbacks(zm2Var);
            zm2 zm2Var2 = this.k0;
            zm2Var2.getClass();
            zm2Var2.run();
        } else {
            oj9 oj9Var = this.h0;
            if (oj9Var != null) {
                oj9Var.setState(n0);
            }
        }
        oj9 oj9Var2 = this.h0;
        if (oj9Var2 == null) {
            return;
        }
        oj9Var2.setVisible(false, false);
        unscheduleDrawable(oj9Var2);
    }

    public final void d() {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            c();
        }
    }

    public final void e(float f, int i, long j, long j2) {
        oj9 oj9Var = this.h0;
        if (oj9Var == null) {
            return;
        }
        if (oj9Var.getRadius() != i) {
            oj9Var.setRadius(i);
        }
        if (Build.VERSION.SDK_INT < 28) {
            f *= 2.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        long jC = p81.c(j2, f);
        p81 p81Var = oj9Var.Y;
        if (!(p81Var == null ? false : di9.a(p81Var.a, jC))) {
            oj9Var.Y = new p81(jC);
            oj9Var.setColor(ColorStateList.valueOf(k75.v0(jC)));
        }
        Rect rect = new Rect(0, 0, k75.m0(Float.intBitsToFloat((int) (j >> 32))), k75.m0(Float.intBitsToFloat((int) (j & 4294967295L))));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        oj9Var.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        x6 x6Var = this.l0;
        if (x6Var != null) {
            x6Var.a();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}

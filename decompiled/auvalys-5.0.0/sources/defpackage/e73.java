package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e73 implements x63 {
    public static final d73 E = new d73();
    public int A;
    public int B;
    public int C;
    public le7 D;
    public final k92 a;
    public final qt0 b;
    public final gu9 c;
    public final Resources d;
    public final Rect e;
    public Paint f;
    public int g;
    public int h;
    public long i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public float o;
    public boolean p;
    public long q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public long w;
    public long x;
    public float y;
    public int z;

    public e73(k92 k92Var) {
        qt0 qt0Var = new qt0();
        lt0 lt0Var = new lt0();
        this.a = k92Var;
        this.b = qt0Var;
        gu9 gu9Var = new gu9(k92Var, qt0Var, lt0Var);
        this.c = gu9Var;
        this.d = k92Var.getResources();
        this.e = new Rect();
        k92Var.addView(gu9Var);
        gu9Var.setClipBounds(null);
        this.i = 0L;
        View.generateViewId();
        this.m = 3;
        this.n = 0;
        this.o = 1.0f;
        this.q = 9205357640488583168L;
        this.r = 1.0f;
        this.s = 1.0f;
        this.w = -72057594037927936L;
        this.x = -72057594037927936L;
    }

    @Override // defpackage.x63
    public final void A() {
        this.a.removeViewInLayout(this.c);
    }

    @Override // defpackage.x63
    public final void B(it0 it0Var) {
        Rect rect;
        boolean z = this.j;
        gu9 gu9Var = this.c;
        if (z) {
            if ((this.l || gu9Var.getClipToOutline()) && !this.k) {
                rect = this.e;
                rect.left = 0;
                rect.top = 0;
                rect.right = gu9Var.getWidth();
                rect.bottom = gu9Var.getHeight();
            } else {
                rect = null;
            }
            gu9Var.setClipBounds(rect);
        }
        Canvas canvas = xf.a;
        if (((wf) it0Var).a.isHardwareAccelerated()) {
            this.a.a(it0Var, gu9Var, gu9Var.getDrawingTime());
        }
    }

    @Override // defpackage.x63
    public final int C() {
        return this.n;
    }

    @Override // defpackage.x63
    public final s81 D() {
        return null;
    }

    @Override // defpackage.x63
    public final float E() {
        return 0.0f;
    }

    @Override // defpackage.x63
    public final float G() {
        return this.y;
    }

    @Override // defpackage.x63
    public final void H(long j) {
        this.q = j;
        this.p = (j & 9223372034707292159L) == 9205357640488583168L;
        j();
    }

    @Override // defpackage.x63
    public final long I() {
        return this.w;
    }

    @Override // defpackage.x63
    public final void J(int i, int i2, int i3, int i4) {
        if (!(i >= 0 && i2 >= 0 && i3 >= 0 && i4 >= 0)) {
            StringBuilder sbU = u06.u("Outsets cannot be negative! Left: ", i, ", Top: ", i2, ", Right: ");
            sbU.append(i3);
            sbU.append(", Bottom: ");
            sbU.append(i4);
            fq3.a(sbU.toString());
        }
        int i5 = this.z;
        if (i == i5 && i2 == this.A && i3 == this.B && i4 == this.C) {
            return;
        }
        boolean z = (i == i5 && i2 == this.A) ? false : true;
        this.z = i;
        this.A = i2;
        this.B = i3;
        this.C = i4;
        b();
        if (z) {
            j();
        }
    }

    @Override // defpackage.x63
    public final float K() {
        return this.u;
    }

    @Override // defpackage.x63
    public final long L() {
        return this.x;
    }

    @Override // defpackage.x63
    public final float M() {
        return this.c.getCameraDistance() / this.d.getDisplayMetrics().densityDpi;
    }

    @Override // defpackage.x63
    public final void N(long j, int i, int i2) {
        if (!us3.a(this.i, j)) {
            this.g = i;
            this.h = i2;
            this.i = j;
            b();
            return;
        }
        int i3 = this.g;
        gu9 gu9Var = this.c;
        if (i3 != i) {
            gu9Var.offsetLeftAndRight(i - i3);
        }
        int i4 = this.h;
        if (i4 != i2) {
            gu9Var.offsetTopAndBottom(i2 - i4);
        }
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.x63
    public final float O() {
        return this.t;
    }

    @Override // defpackage.x63
    public final float P() {
        return 0.0f;
    }

    @Override // defpackage.x63
    public final void Q(int i) {
        this.n = i;
        d();
    }

    @Override // defpackage.x63
    public final Matrix R() {
        return this.c.getMatrix();
    }

    @Override // defpackage.x63
    public final float S() {
        return this.v;
    }

    @Override // defpackage.x63
    public final float T() {
        return this.s;
    }

    @Override // defpackage.x63
    public final void U(r02 r02Var, y64 y64Var, v63 v63Var, x41 x41Var) {
        gu9 gu9Var = this.c;
        ViewParent parent = gu9Var.getParent();
        k92 k92Var = this.a;
        if (parent == null) {
            k92Var.addView(gu9Var);
        }
        float f = this.z;
        float f2 = this.A;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
        gu9Var.n0 = r02Var;
        gu9Var.o0 = y64Var;
        gu9Var.p0 = x41Var;
        gu9Var.q0 = v63Var;
        gu9Var.r0 = fIntBitsToFloat;
        gu9Var.s0 = fIntBitsToFloat2;
        if (gu9Var.isAttachedToWindow()) {
            gu9Var.setVisibility(4);
            gu9Var.setVisibility(0);
            try {
                wf wfVar = this.b.a;
                d73 d73Var = E;
                Canvas canvas = wfVar.a;
                wfVar.a = d73Var;
                k92Var.a(wfVar, gu9Var, gu9Var.getDrawingTime());
                wfVar.a = canvas;
            } catch (ClassCastException unused) {
            }
        }
    }

    public final void a(int i) {
        Paint paint = this.f;
        gu9 gu9Var = this.c;
        boolean z = true;
        if (i == 1) {
            gu9Var.setLayerType(2, paint);
        } else if (i == 2) {
            gu9Var.setLayerType(0, paint);
            z = false;
        } else {
            gu9Var.setLayerType(0, paint);
        }
        gu9Var.setCanUseCompositingLayer$ui_graphics(z);
    }

    public final void b() {
        boolean z = this.l;
        gu9 gu9Var = this.c;
        if (z || gu9Var.getClipToOutline()) {
            this.j = true;
        }
        int i = this.g;
        int i2 = i - this.z;
        int i3 = this.h;
        int i4 = i3 - this.A;
        long j = this.i;
        gu9Var.layout(i2, i4, i + ((int) (j >> 32)) + this.B, i3 + ((int) (j & 4294967295L)) + this.C);
    }

    @Override // defpackage.x63
    public final void c(float f) {
        this.v = f;
        this.c.setElevation(f);
    }

    public final void d() {
        int i = this.n;
        if (i != 1 && this.m == 3) {
            a(i);
        } else {
            a(1);
        }
    }

    @Override // defpackage.x63
    public final void e(float f) {
        this.y = f;
        this.c.setRotation(f);
    }

    @Override // defpackage.x63
    public final void f(float f) {
        this.u = f;
        this.c.setTranslationY(f);
    }

    @Override // defpackage.x63
    public final void g(le7 le7Var) {
        this.D = le7Var;
        if (Build.VERSION.SDK_INT >= 31) {
            this.c.setRenderEffect(le7Var != null ? le7Var.a() : null);
        }
    }

    @Override // defpackage.x63
    public final void h(int i) {
        this.m = i;
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint();
            this.f = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(eh9.H0(i)));
        d();
    }

    @Override // defpackage.x63
    public final void i(float f) {
        this.s = f;
        this.c.setScaleY(f);
    }

    public final void j() {
        boolean z = this.p;
        gu9 gu9Var = this.c;
        if (z || dy5.c(this.q, 9205357640488583168L)) {
            gu9Var.setPivotX((((int) (this.i >> 32)) / 2.0f) + this.z);
            gu9Var.setPivotY((((int) (this.i & 4294967295L)) / 2.0f) + this.A);
        } else {
            gu9Var.setPivotX(Float.intBitsToFloat((int) (this.q >> 32)) + this.z);
            gu9Var.setPivotY(Float.intBitsToFloat((int) (this.q & 4294967295L)) + this.A);
        }
    }

    @Override // defpackage.x63
    public final void k() {
        this.c.setRotationX(0.0f);
    }

    @Override // defpackage.x63
    public final void m(float f) {
        this.o = f;
        this.c.setAlpha(f);
    }

    @Override // defpackage.x63
    public final void n() {
        this.c.setRotationY(0.0f);
    }

    @Override // defpackage.x63
    public final void o(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.w = j;
            this.c.setOutlineAmbientShadowColor(k75.v0(j));
        }
    }

    @Override // defpackage.x63
    public final void p() {
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint();
            this.f = paint;
        }
        paint.setColorFilter(null);
        d();
    }

    @Override // defpackage.x63
    public final void q(float f) {
        this.r = f;
        this.c.setScaleX(f);
    }

    @Override // defpackage.x63
    public final void r(boolean z) {
        boolean z2 = false;
        this.l = z && !this.k;
        this.j = true;
        if (z && this.k) {
            z2 = true;
        }
        this.c.setClipToOutline(z2);
    }

    @Override // defpackage.x63
    public final void s(float f) {
        this.t = f;
        this.c.setTranslationX(f);
    }

    @Override // defpackage.x63
    public final void t(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.x = j;
            this.c.setOutlineSpotShadowColor(k75.v0(j));
        }
    }

    @Override // defpackage.x63
    public final float u() {
        return this.o;
    }

    @Override // defpackage.x63
    public final void v(float f) {
        this.c.setCameraDistance(f * this.d.getDisplayMetrics().densityDpi);
    }

    @Override // defpackage.x63
    public final int w() {
        return this.m;
    }

    @Override // defpackage.x63
    public final float x() {
        return this.r;
    }

    @Override // defpackage.x63
    public final le7 y() {
        return this.D;
    }

    @Override // defpackage.x63
    public final void z(Outline outline, long j) {
        gu9 gu9Var = this.c;
        gu9Var.l0 = outline;
        gu9Var.invalidateOutline();
        if ((this.l || gu9Var.getClipToOutline()) && outline != null) {
            gu9Var.setClipToOutline(true);
            if (this.l) {
                this.l = false;
                this.j = true;
            }
        }
        this.k = outline != null;
    }
}

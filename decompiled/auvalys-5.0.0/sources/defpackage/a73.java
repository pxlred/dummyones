package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a73 implements x63 {
    public static final AtomicBoolean G = new AtomicBoolean(true);
    public int A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public le7 F;
    public final qt0 a;
    public final lt0 b;
    public final RenderNode c;
    public long d;
    public Paint e;
    public Matrix f;
    public boolean g;
    public long h;
    public int i;
    public int j;
    public float k;
    public boolean l;
    public long m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public long s;
    public long t;
    public float u;
    public float v;
    public boolean w;
    public int x;
    public int y;
    public int z;

    public a73(rg rgVar, qt0 qt0Var, lt0 lt0Var) {
        this.a = qt0Var;
        this.b = lt0Var;
        RenderNode renderNodeCreate = RenderNode.create("Compose", rgVar);
        this.c = renderNodeCreate;
        this.d = 0L;
        this.h = 0L;
        if (G.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                pe7.c(renderNodeCreate, pe7.a(renderNodeCreate));
                pe7.d(renderNodeCreate, pe7.b(renderNodeCreate));
            }
            oe7.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        b(0);
        this.i = 0;
        this.j = 3;
        this.k = 1.0f;
        this.m = 9205357640488583168L;
        this.n = 1.0f;
        this.o = 1.0f;
        this.s = -72057594037927936L;
        this.t = -72057594037927936L;
        this.v = 8.0f;
    }

    @Override // defpackage.x63
    public final void A() {
        oe7.a(this.c);
    }

    @Override // defpackage.x63
    public final void B(it0 it0Var) {
        Canvas canvas = xf.a;
        DisplayListCanvas displayListCanvas = ((wf) it0Var).a;
        displayListCanvas.getClass();
        displayListCanvas.drawRenderNode(this.c);
    }

    @Override // defpackage.x63
    public final int C() {
        return this.i;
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
    public final boolean F() {
        return this.c.isValid();
    }

    @Override // defpackage.x63
    public final float G() {
        return this.u;
    }

    @Override // defpackage.x63
    public final void H(long j) {
        this.m = j;
        j();
    }

    @Override // defpackage.x63
    public final long I() {
        return this.s;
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
        int i5 = this.x;
        if (i == i5 && i2 == this.y && i3 == this.z && i4 == this.A) {
            return;
        }
        boolean z = (i == i5 && i2 == this.y) ? false : true;
        this.x = i;
        this.y = i2;
        this.z = i3;
        this.A = i4;
        l();
        if (z) {
            j();
        }
    }

    @Override // defpackage.x63
    public final float K() {
        return this.q;
    }

    @Override // defpackage.x63
    public final long L() {
        return this.t;
    }

    @Override // defpackage.x63
    public final float M() {
        return this.v;
    }

    @Override // defpackage.x63
    public final void N(long j, int i, int i2) {
        this.D = i;
        this.E = i2;
        boolean zA = us3.a(this.d, j);
        this.d = j;
        l();
        if (zA) {
            return;
        }
        if (this.l || dy5.c(this.m, 9205357640488583168L)) {
            this.c.setPivotX((((int) (j >> 32)) / 2.0f) + this.x);
            this.c.setPivotY((((int) (j & 4294967295L)) / 2.0f) + this.y);
        }
    }

    @Override // defpackage.x63
    public final float O() {
        return this.p;
    }

    @Override // defpackage.x63
    public final float P() {
        return 0.0f;
    }

    @Override // defpackage.x63
    public final void Q(int i) {
        this.i = i;
        d();
    }

    @Override // defpackage.x63
    public final Matrix R() {
        Matrix matrix = this.f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f = matrix;
        }
        this.c.getMatrix(matrix);
        return matrix;
    }

    @Override // defpackage.x63
    public final float S() {
        return this.r;
    }

    @Override // defpackage.x63
    public final float T() {
        return this.o;
    }

    @Override // defpackage.x63
    public final void U(r02 r02Var, y64 y64Var, v63 v63Var, x41 x41Var) throws Throwable {
        DisplayListCanvas displayListCanvas;
        wf wfVar;
        Canvas canvas;
        DisplayListCanvas displayListCanvas2;
        r02 r02VarC;
        y64 y64VarE;
        it0 it0VarZ;
        Canvas canvas2;
        long jF;
        v63 v63Var2;
        long j;
        int i;
        int i2;
        lt0 lt0Var = this.b;
        eq eqVar = lt0Var.Y;
        DisplayListCanvas displayListCanvasStart = this.c.start(Math.max(((int) (this.d >> 32)) + this.x + this.z, (int) (this.h >> 32)), Math.max(((int) (this.d & 4294967295L)) + this.y + this.A, (int) (this.h & 4294967295L)));
        float f = this.x;
        float f2 = this.y;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        try {
            wfVar = this.a.a;
            canvas = wfVar.a;
            wfVar.a = (Canvas) displayListCanvasStart;
        } catch (Throwable th) {
            th = th;
            displayListCanvas = displayListCanvasStart;
        }
        try {
            try {
                if (this.x <= 0.0f) {
                    try {
                        if (this.y <= 0.0f) {
                            long jE0 = y32.e0(this.d);
                            r02VarC = eqVar.C();
                            y64VarE = eqVar.E();
                            it0VarZ = eqVar.z();
                            canvas2 = canvas;
                            jF = eqVar.F();
                            displayListCanvas2 = displayListCanvasStart;
                            v63Var2 = (v63) eqVar.Z;
                            eqVar.P(r02Var);
                            eqVar.Q(y64Var);
                            eqVar.O(wfVar);
                            eqVar.R(jE0);
                            eqVar.Z = v63Var;
                            wfVar.i();
                            try {
                                x41Var.b(lt0Var);
                                wfVar.a = canvas2;
                                this.c.end(displayListCanvas2);
                                return;
                            } finally {
                                wfVar.q();
                                eqVar.P(r02VarC);
                                eqVar.Q(y64VarE);
                                eqVar.O(it0VarZ);
                                eqVar.R(jF);
                                eqVar.Z = v63Var2;
                            }
                        }
                        displayListCanvas2 = displayListCanvasStart;
                        j = 4294967295L;
                        canvas2 = canvas;
                    } catch (Throwable th2) {
                        th = th2;
                        displayListCanvas2 = displayListCanvasStart;
                        displayListCanvas = displayListCanvas2;
                        this.c.end(displayListCanvas);
                        throw th;
                    }
                } else {
                    displayListCanvas2 = displayListCanvasStart;
                    canvas2 = canvas;
                    j = 4294967295L;
                }
                x41Var.b(lt0Var);
                wfVar.q();
                eqVar.P(r02VarC);
                eqVar.Q(y64VarE);
                eqVar.O(it0VarZ);
                eqVar.R(jF);
                eqVar.Z = v63Var2;
                wfVar.p(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
                wfVar.a = canvas2;
                this.c.end(displayListCanvas2);
                return;
            } catch (Throwable th3) {
                displayListCanvas = displayListCanvas2;
                try {
                    throw th3;
                } catch (Throwable th4) {
                    th = th4;
                    this.c.end(displayListCanvas);
                    throw th;
                }
            }
            i = (int) (jFloatToRawIntBits >> 32);
            i2 = (int) (jFloatToRawIntBits & j);
            wfVar.p(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
            long jE02 = y32.e0(this.d);
            r02VarC = eqVar.C();
            y64VarE = eqVar.E();
            it0VarZ = eqVar.z();
            jF = eqVar.F();
            v63Var2 = (v63) eqVar.Z;
            eqVar.P(r02Var);
            eqVar.Q(y64Var);
            eqVar.O(wfVar);
            eqVar.R(jE02);
            eqVar.Z = v63Var;
            wfVar.i();
        } catch (Throwable th5) {
            th = th5;
            displayListCanvas = displayListCanvas2;
            this.c.end(displayListCanvas);
            throw th;
        }
    }

    public final void a() {
        boolean z = this.w;
        boolean z2 = false;
        boolean z3 = z && !this.g;
        if (z && this.g) {
            z2 = true;
        }
        if (z3 != this.B) {
            this.B = z3;
            this.c.setClipToBounds(z3);
        }
        if (z2 != this.C) {
            this.C = z2;
            this.c.setClipToOutline(z2);
        }
    }

    public final void b(int i) {
        RenderNode renderNode = this.c;
        if (i == 1) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.e);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.e);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.e);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.x63
    public final void c(float f) {
        this.r = f;
        this.c.setElevation(f);
    }

    public final void d() {
        int i = this.i;
        if (i != 1 && this.j == 3) {
            b(i);
        } else {
            b(1);
        }
    }

    @Override // defpackage.x63
    public final void e(float f) {
        this.u = f;
        this.c.setRotation(f);
    }

    @Override // defpackage.x63
    public final void f(float f) {
        this.q = f;
        this.c.setTranslationY(f);
    }

    @Override // defpackage.x63
    public final void g(le7 le7Var) {
        this.F = le7Var;
    }

    @Override // defpackage.x63
    public final void h(int i) {
        if (this.j == i) {
            return;
        }
        this.j = i;
        Paint paint = this.e;
        if (paint == null) {
            paint = new Paint();
            this.e = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(eh9.H0(i)));
        d();
    }

    @Override // defpackage.x63
    public final void i(float f) {
        this.o = f;
        this.c.setScaleY(f);
    }

    public final void j() {
        long j = this.m;
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            this.l = true;
            this.c.setPivotX((((int) (this.d >> 32)) / 2.0f) + this.x);
            this.c.setPivotY((((int) (4294967295L & this.d)) / 2.0f) + this.y);
        } else {
            this.l = false;
            this.c.setPivotX(Float.intBitsToFloat((int) (j >> 32)) + this.x);
            this.c.setPivotY(Float.intBitsToFloat((int) (this.m & 4294967295L)) + this.y);
        }
    }

    @Override // defpackage.x63
    public final void k() {
        this.c.setRotationX(0.0f);
    }

    public final void l() {
        RenderNode renderNode = this.c;
        int i = this.D;
        int i2 = i - this.x;
        int i3 = this.E;
        int i4 = i3 - this.y;
        long j = this.d;
        renderNode.setLeftTopRightBottom(i2, i4, i + ((int) (j >> 32)) + this.z, i3 + ((int) (j & 4294967295L)) + this.A);
    }

    @Override // defpackage.x63
    public final void m(float f) {
        this.k = f;
        this.c.setAlpha(f);
    }

    @Override // defpackage.x63
    public final void n() {
        this.c.setRotationY(0.0f);
    }

    @Override // defpackage.x63
    public final void o(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.s = j;
            pe7.c(this.c, k75.v0(j));
        }
    }

    @Override // defpackage.x63
    public final void p() {
        d();
    }

    @Override // defpackage.x63
    public final void q(float f) {
        this.n = f;
        this.c.setScaleX(f);
    }

    @Override // defpackage.x63
    public final void r(boolean z) {
        this.w = z;
        a();
    }

    @Override // defpackage.x63
    public final void s(float f) {
        this.p = f;
        this.c.setTranslationX(f);
    }

    @Override // defpackage.x63
    public final void t(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.t = j;
            pe7.d(this.c, k75.v0(j));
        }
    }

    @Override // defpackage.x63
    public final float u() {
        return this.k;
    }

    @Override // defpackage.x63
    public final void v(float f) {
        this.v = f;
        this.c.setCameraDistance(-f);
    }

    @Override // defpackage.x63
    public final int w() {
        return this.j;
    }

    @Override // defpackage.x63
    public final float x() {
        return this.n;
    }

    @Override // defpackage.x63
    public final le7 y() {
        return this.F;
    }

    @Override // defpackage.x63
    public final void z(Outline outline, long j) {
        this.h = j;
        this.c.setOutline(outline);
        this.g = outline != null;
        a();
    }
}

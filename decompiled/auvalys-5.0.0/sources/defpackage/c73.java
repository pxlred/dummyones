package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c73 implements x63 {
    public int A;
    public int B;
    public le7 C;
    public int D;
    public final qt0 a;
    public final lt0 b;
    public final RenderNode c;
    public long d;
    public Paint e;
    public Matrix f;
    public boolean g;
    public float h;
    public int i;
    public long j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public long p;
    public long q;
    public float r;
    public float s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public int x;
    public boolean y;
    public boolean z;

    public c73() {
        qt0 qt0Var = new qt0();
        lt0 lt0Var = new lt0();
        this.a = qt0Var;
        this.b = lt0Var;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.c = renderNode;
        this.d = 0L;
        renderNode.setClipToBounds(false);
        b(renderNode, 0);
        this.h = 1.0f;
        this.i = 3;
        this.j = 9205357640488583168L;
        this.k = 1.0f;
        this.l = 1.0f;
        this.p = -72057594037927936L;
        this.q = -72057594037927936L;
        this.s = 8.0f;
        this.D = 0;
    }

    @Override // defpackage.x63
    public final void A() {
        this.c.discardDisplayList();
    }

    @Override // defpackage.x63
    public final void B(it0 it0Var) {
        Canvas canvas = xf.a;
        ((wf) it0Var).a.drawRenderNode(this.c);
    }

    @Override // defpackage.x63
    public final int C() {
        return this.D;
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
        return this.c.hasDisplayList();
    }

    @Override // defpackage.x63
    public final float G() {
        return this.r;
    }

    @Override // defpackage.x63
    public final void H(long j) {
        this.j = j;
        j();
    }

    @Override // defpackage.x63
    public final long I() {
        return this.p;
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
        int i5 = this.u;
        if (i == i5 && i2 == this.v && i3 == this.w && i4 == this.x) {
            return;
        }
        boolean z = (i == i5 && i2 == this.v) ? false : true;
        this.u = i;
        this.v = i2;
        this.w = i3;
        this.x = i4;
        l();
        if (z) {
            j();
        }
    }

    @Override // defpackage.x63
    public final float K() {
        return this.n;
    }

    @Override // defpackage.x63
    public final long L() {
        return this.q;
    }

    @Override // defpackage.x63
    public final float M() {
        return this.s;
    }

    @Override // defpackage.x63
    public final void N(long j, int i, int i2) {
        this.A = i;
        this.B = i2;
        boolean zA = f68.a(this.d, y32.e0(j));
        this.d = y32.e0(j);
        l();
        if (zA || !dy5.c(this.j, 9205357640488583168L)) {
            return;
        }
        this.c.setPivotX((((int) (j >> 32)) / 2.0f) + this.u);
        this.c.setPivotY((((int) (j & 4294967295L)) / 2.0f) + this.v);
    }

    @Override // defpackage.x63
    public final float O() {
        return this.m;
    }

    @Override // defpackage.x63
    public final float P() {
        return 0.0f;
    }

    @Override // defpackage.x63
    public final void Q(int i) {
        this.D = i;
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
        return this.o;
    }

    @Override // defpackage.x63
    public final float T() {
        return this.l;
    }

    @Override // defpackage.x63
    public final void U(r02 r02Var, y64 y64Var, v63 v63Var, x41 x41Var) {
        lt0 lt0Var = this.b;
        RecordingCanvas recordingCanvasBeginRecording = this.c.beginRecording();
        float f = this.u;
        float f2 = this.v;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        try {
            qt0 qt0Var = this.a;
            wf wfVar = qt0Var.a;
            Canvas canvas = wfVar.a;
            wfVar.a = recordingCanvasBeginRecording;
            eq eqVar = lt0Var.Y;
            eqVar.P(r02Var);
            eqVar.Q(y64Var);
            eqVar.Z = v63Var;
            eqVar.R(this.d);
            eqVar.O(wfVar);
            if (this.u > 0.0f || this.v > 0.0f) {
                int i = (int) (jFloatToRawIntBits >> 32);
                int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                wfVar.p(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                x41Var.b(lt0Var);
                wfVar.p(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
            } else {
                x41Var.b(lt0Var);
            }
            qt0Var.a.a = canvas;
            this.c.endRecording();
        } catch (Throwable th) {
            this.c.endRecording();
            throw th;
        }
    }

    public final void a() {
        boolean z = this.t;
        boolean z2 = false;
        boolean z3 = z && !this.g;
        if (z && this.g) {
            z2 = true;
        }
        if (z3 != this.y) {
            this.y = z3;
            this.c.setClipToBounds(z3);
        }
        if (z2 != this.z) {
            this.z = z2;
            this.c.setClipToOutline(z2);
        }
    }

    public final void b(RenderNode renderNode, int i) {
        Paint paint = this.e;
        if (i == 1) {
            renderNode.setUseCompositingLayer(true, paint);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.x63
    public final void c(float f) {
        this.o = f;
        this.c.setElevation(f);
    }

    public final void d() {
        int i = this.D;
        if (i != 1 && this.i == 3 && this.C == null) {
            b(this.c, i);
        } else {
            b(this.c, 1);
        }
    }

    @Override // defpackage.x63
    public final void e(float f) {
        this.r = f;
        this.c.setRotationZ(f);
    }

    @Override // defpackage.x63
    public final void f(float f) {
        this.n = f;
        this.c.setTranslationY(f);
    }

    @Override // defpackage.x63
    public final void g(le7 le7Var) {
        this.C = le7Var;
        if (Build.VERSION.SDK_INT >= 31) {
            this.c.setRenderEffect(le7Var != null ? le7Var.a() : null);
        }
    }

    @Override // defpackage.x63
    public final void h(int i) {
        this.i = i;
        Paint paint = this.e;
        if (paint == null) {
            paint = new Paint();
            this.e = paint;
        }
        paint.setBlendMode(eh9.G0(i));
        d();
    }

    @Override // defpackage.x63
    public final void i(float f) {
        this.l = f;
        this.c.setScaleY(f);
    }

    public final void j() {
        long j = this.j;
        long j2 = 9223372034707292159L & j;
        RenderNode renderNode = this.c;
        if (j2 == 9205357640488583168L) {
            renderNode.setPivotX((Float.intBitsToFloat((int) (this.d >> 32)) / 2.0f) + this.u);
            this.c.setPivotY((Float.intBitsToFloat((int) (this.d & 4294967295L)) / 2.0f) + this.v);
        } else {
            renderNode.setPivotX(Float.intBitsToFloat((int) (j >> 32)) + this.u);
            this.c.setPivotY(Float.intBitsToFloat((int) (this.j & 4294967295L)) + this.v);
        }
    }

    @Override // defpackage.x63
    public final void k() {
        this.c.setRotationX(0.0f);
    }

    public final void l() {
        RenderNode renderNode = this.c;
        int i = this.A;
        renderNode.setPosition(i - this.u, this.B - this.v, i + ((int) Float.intBitsToFloat((int) (this.d >> 32))) + this.w, this.B + ((int) Float.intBitsToFloat((int) (this.d & 4294967295L))) + this.x);
    }

    @Override // defpackage.x63
    public final void m(float f) {
        this.h = f;
        this.c.setAlpha(f);
    }

    @Override // defpackage.x63
    public final void n() {
        this.c.setRotationY(0.0f);
    }

    @Override // defpackage.x63
    public final void o(long j) {
        this.p = j;
        this.c.setAmbientShadowColor(k75.v0(j));
    }

    @Override // defpackage.x63
    public final void p() {
        Paint paint = this.e;
        if (paint == null) {
            paint = new Paint();
            this.e = paint;
        }
        paint.setColorFilter(null);
        d();
    }

    @Override // defpackage.x63
    public final void q(float f) {
        this.k = f;
        this.c.setScaleX(f);
    }

    @Override // defpackage.x63
    public final void r(boolean z) {
        this.t = z;
        a();
    }

    @Override // defpackage.x63
    public final void s(float f) {
        this.m = f;
        this.c.setTranslationX(f);
    }

    @Override // defpackage.x63
    public final void t(long j) {
        this.q = j;
        this.c.setSpotShadowColor(k75.v0(j));
    }

    @Override // defpackage.x63
    public final float u() {
        return this.h;
    }

    @Override // defpackage.x63
    public final void v(float f) {
        this.s = f;
        this.c.setCameraDistance(f);
    }

    @Override // defpackage.x63
    public final int w() {
        return this.i;
    }

    @Override // defpackage.x63
    public final float x() {
        return this.k;
    }

    @Override // defpackage.x63
    public final le7 y() {
        return this.C;
    }

    @Override // defpackage.x63
    public final void z(Outline outline, long j) {
        this.c.setOutline(outline);
        this.g = outline != null;
        a();
    }
}

package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wf implements it0 {
    public Canvas a = xf.a;
    public Rect b;
    public Rect c;

    @Override // defpackage.it0
    public final void a(lj3 lj3Var, long j, long j2, long j3, long j4, cd9 cd9Var) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap bitmapP0 = tt3.p0(lj3Var);
        Rect rect = this.b;
        rect.getClass();
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        rect2.getClass();
        int i3 = (int) (j3 >> 32);
        rect2.left = i3;
        int i4 = (int) (j3 & 4294967295L);
        rect2.top = i4;
        rect2.right = i3 + ((int) (j4 >> 32));
        rect2.bottom = i4 + ((int) (j4 & 4294967295L));
        canvas.drawBitmap(bitmapP0, rect, rect2, (Paint) cd9Var.Z);
    }

    @Override // defpackage.it0
    public final void b(sj sjVar, cd9 cd9Var) {
        Canvas canvas = this.a;
        if (sjVar instanceof sj) {
            canvas.drawPath(sjVar.a, yd5.B(cd9Var));
        } else {
            w57.p("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.it0
    public final void c(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // defpackage.it0
    public final void d(float f) {
        this.a.rotate(f);
    }

    @Override // defpackage.it0
    public final void e(float f, float f2, float f3, float f4, float f5, float f6, cd9 cd9Var) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, yd5.B(cd9Var));
    }

    @Override // defpackage.it0
    public final void f(float f, float f2, float f3, float f4, float f5, float f6, cd9 cd9Var) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, false, (Paint) cd9Var.Z);
    }

    @Override // defpackage.it0
    public final void g(float f, float f2, float f3, float f4, cd9 cd9Var) {
        this.a.drawRect(f, f2, f3, f4, yd5.B(cd9Var));
    }

    @Override // defpackage.it0
    public final void h(qc7 qc7Var, cd9 cd9Var) {
        this.a.saveLayer(qc7Var.a, qc7Var.b, qc7Var.c, qc7Var.d, yd5.B(cd9Var), 31);
    }

    @Override // defpackage.it0
    public final void i() {
        this.a.save();
    }

    @Override // defpackage.it0
    public final void j() {
        sg0.G(this.a, false);
    }

    @Override // defpackage.it0
    public final void k(float[] fArr) {
        if (i52.H(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        s55.M(matrix, fArr);
        this.a.concat(matrix);
    }

    @Override // defpackage.it0
    public final void l(sj sjVar) {
        Canvas canvas = this.a;
        if (sjVar instanceof sj) {
            canvas.clipPath(sjVar.a, Region.Op.INTERSECT);
        } else {
            w57.p("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.it0
    public final void m(lj3 lj3Var, cd9 cd9Var) {
        this.a.drawBitmap(tt3.p0(lj3Var), Float.intBitsToFloat(0), Float.intBitsToFloat(0), (Paint) cd9Var.Z);
    }

    @Override // defpackage.it0
    public final void n(float f, long j, cd9 cd9Var) {
        this.a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, (Paint) cd9Var.Z);
    }

    @Override // defpackage.it0
    public final void o(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.it0
    public final void p(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.it0
    public final void q() {
        this.a.restore();
    }

    @Override // defpackage.it0
    public final void s(long j, long j2, cd9 cd9Var) {
        this.a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), (Paint) cd9Var.Z);
    }

    @Override // defpackage.it0
    public final void t() {
        sg0.G(this.a, true);
    }
}

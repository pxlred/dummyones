package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sj {
    public final Path a;
    public RectF b;
    public float[] c;
    public Matrix d;

    public sj(Path path) {
        this.a = path;
    }

    public static void a(sj sjVar, sj sjVar2) {
        Path path = sjVar.a;
        if (sjVar2 instanceof sj) {
            path.addPath(sjVar2.a, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
        } else {
            w57.p("Unable to obtain android.graphics.Path");
        }
    }

    public static void b(sj sjVar, qc7 qc7Var) {
        float f = qc7Var.a;
        float f2 = qc7Var.d;
        float f3 = qc7Var.c;
        float f4 = qc7Var.b;
        if (Float.isNaN(f) || Float.isNaN(f4) || Float.isNaN(f3) || Float.isNaN(f2)) {
            vj.b("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = sjVar.b;
        if (rectF == null) {
            rectF = new RectF();
            sjVar.b = rectF;
        }
        rectF.set(qc7Var.a, f4, f3, f2);
        Path path = sjVar.a;
        RectF rectF2 = sjVar.b;
        rectF2.getClass();
        path.addRect(rectF2, vj.c(u86.X));
    }

    public static void c(sj sjVar, dk7 dk7Var) {
        RectF rectF = sjVar.b;
        if (rectF == null) {
            rectF = new RectF();
            sjVar.b = rectF;
        }
        float f = dk7Var.a;
        long j = dk7Var.h;
        long j2 = dk7Var.g;
        long j3 = dk7Var.f;
        long j4 = dk7Var.e;
        rectF.set(f, dk7Var.b, dk7Var.c, dk7Var.d);
        float[] fArr = sjVar.c;
        if (fArr == null) {
            fArr = new float[8];
            sjVar.c = fArr;
        }
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = sjVar.a;
        RectF rectF2 = sjVar.b;
        rectF2.getClass();
        float[] fArr2 = sjVar.c;
        fArr2.getClass();
        path.addRoundRect(rectF2, fArr2, vj.c(u86.X));
    }

    public final void d() {
        this.a.close();
    }

    public final void e(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.cubicTo(f, f2, f3, f4, f5, f6);
    }

    public final qc7 f() {
        RectF rectF = this.b;
        if (rectF == null) {
            rectF = new RectF();
            this.b = rectF;
        }
        this.a.computeBounds(rectF, true);
        return new qc7(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void g(float f, float f2) {
        this.a.lineTo(f, f2);
    }

    public final void h(float f, float f2) {
        this.a.moveTo(f, f2);
    }

    public final boolean i(sj sjVar, sj sjVar2, int i) {
        Path.Op op = i == 0 ? Path.Op.DIFFERENCE : i == 1 ? Path.Op.INTERSECT : i == 4 ? Path.Op.REVERSE_DIFFERENCE : i == 2 ? Path.Op.UNION : Path.Op.XOR;
        if (!(sjVar instanceof sj)) {
            w57.p("Unable to obtain android.graphics.Path");
            return false;
        }
        Path path = sjVar.a;
        if (sjVar2 instanceof sj) {
            return this.a.op(path, sjVar2.a, op);
        }
        w57.p("Unable to obtain android.graphics.Path");
        return false;
    }

    public final void j() {
        this.a.reset();
    }

    public final void k() {
        this.a.rewind();
    }

    public final void l(int i) {
        this.a.setFillType(i == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    public final void m(long j) {
        Matrix matrix = this.d;
        if (matrix == null) {
            this.d = new Matrix();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = this.d;
        matrix2.getClass();
        matrix2.setTranslate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        Matrix matrix3 = this.d;
        matrix3.getClass();
        this.a.transform(matrix3);
    }
}

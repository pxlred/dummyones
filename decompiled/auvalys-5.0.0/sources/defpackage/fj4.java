package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fj4 {
    public float[] d;
    public float e;
    public bq8 g;
    public bq8 h;
    public float i;
    public final sj j;
    public final uj k;
    public final sj l;
    public sj[] m;
    public float n;
    public float a = -1.0f;
    public float b = -1.0f;
    public long c = 9205357640488583168L;
    public float f = -1.0f;

    public fj4() {
        bq8 bq8Var = new bq8(0.0f, 0.0f, 0, 0, null, 31);
        this.g = bq8Var;
        this.h = bq8Var;
        this.i = 1.0f;
        this.j = vj.a();
        this.k = new uj(new PathMeasure());
        this.l = vj.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, float f, float[] fArr, float f2, float f3, float f4, bq8 bq8Var, bq8 bq8Var2) {
        long j2;
        float f5;
        boolean z;
        float f6;
        if (this.d == null) {
            this.d = new float[fArr.length];
            int length = fArr.length / 2;
            sj[] sjVarArr = new sj[length];
            for (int i = 0; i < length; i++) {
                sjVarArr[i] = vj.a();
            }
            this.m = sjVarArr;
        }
        boolean zA = f68.a(this.c, j);
        float fMax = 0.0f;
        uj ujVar = this.k;
        if (zA && this.a == f && tt3.o0(this.g, bq8Var) && tt3.o0(this.h, bq8Var2) && this.e == f4) {
            float f7 = this.b;
            if ((f7 != 0.0f && f2 != 0.0f) || (f7 == 0.0f && f2 == 0.0f)) {
                z = false;
                j2 = 4294967295L;
            }
        } else {
            j2 = 4294967295L;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
            int i2 = bq8Var.c;
            float f8 = bq8Var.a;
            if ((i2 != 0 || bq8Var2.c != 0) && fIntBitsToFloat <= fIntBitsToFloat2) {
                fMax = Math.max(f8 / 2.0f, bq8Var2.a / 2.0f);
            }
            this.n = fMax;
            sj sjVar = this.j;
            sjVar.k();
            sjVar.h(0.0f, 0.0f);
            if (f2 == 0.0f) {
                sjVar.g(fIntBitsToFloat2, 0.0f);
                f5 = 0.0f;
            } else {
                float f9 = f / 2.0f;
                float f10 = fIntBitsToFloat - f8;
                float f11 = (f * 2.0f) + fIntBitsToFloat2;
                float f12 = f9;
                float f13 = f9 / 2.0f;
                while (f12 <= f11) {
                    sjVar.a.quadTo(f13, f10, f12, 0.0f);
                    f12 += f9;
                    f13 += f9;
                    f10 *= -1.0f;
                    fIntBitsToFloat = fIntBitsToFloat;
                }
                f5 = 0.0f;
            }
            sjVar.m((Float.floatToRawIntBits(fIntBitsToFloat / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32));
            ujVar.b(sjVar);
            float length2 = ujVar.a.getLength();
            qc7 qc7VarF = sjVar.f();
            this.i = length2 / ((qc7VarF.c - qc7VarF.a) + 1.0E-8f);
            this.c = j;
            this.a = f;
            this.g = bq8Var;
            this.h = bq8Var2;
            this.e = f4;
            z = true;
        }
        if (f68.a(this.c, 9205357640488583168L)) {
            qi0.n("updateDrawPaths was called before updateFullPaths");
            return;
        }
        sj[] sjVarArr2 = this.m;
        sjVarArr2.getClass();
        if (sjVarArr2.length != fArr.length / 2) {
            int length3 = fArr.length / 2;
            sj[] sjVarArr3 = this.m;
            sjVarArr3.getClass();
            qi0.m(wl1.l("the given progress fraction pairs do not match the expected number of progress paths to draw. updateDrawPaths called with ", length3, " pairs, while there are ", sjVarArr3.length, " expected progress paths."));
            return;
        }
        if (!z && Arrays.equals(this.d, fArr) && this.b == f2 && this.f == f3) {
            return;
        }
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (this.c >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (this.c & j2)) / 2.0f;
        float fMin = this.e;
        float f14 = fIntBitsToFloat3 - this.n;
        sj sjVar2 = this.l;
        sjVar2.k();
        sjVar2.h(f14, fIntBitsToFloat4);
        sj[] sjVarArr4 = this.m;
        sjVarArr4.getClass();
        int length4 = sjVarArr4.length;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < length4) {
            sj[] sjVarArr5 = this.m;
            sjVarArr5.getClass();
            sjVarArr5[i3].k();
            int i4 = i3 * 2;
            float f15 = fArr[i4];
            float f16 = fArr[i4 + 1];
            float f17 = f15 * fIntBitsToFloat3;
            float f18 = f16 * fIntBitsToFloat3;
            if (i3 == 0) {
                float f19 = this.n;
                fMin = f18 < f19 ? 0.0f : Math.min(f18 - f19, this.e);
                z2 = f18 >= this.n;
            }
            float f20 = fIntBitsToFloat3;
            float f21 = this.n;
            float f22 = f20 - f21;
            float f23 = f18 < f21 ? f21 : f18;
            if (f23 > f22) {
                f23 = f22;
            }
            if (f17 >= f21) {
                f21 = f17;
            }
            if (f21 <= f22) {
                f22 = f21;
            }
            if (Math.abs(f16 - f15) > 0.0f) {
                float f24 = f2 == 0.0f ? 0.0f : this.a * f3;
                float f25 = this.i;
                f6 = fMin;
                sj[] sjVarArr6 = this.m;
                sjVarArr6.getClass();
                ujVar.a((f22 + f24) * f25, f25 * (f23 + f24), sjVarArr6[i3]);
                sj[] sjVarArr7 = this.m;
                sjVarArr7.getClass();
                sj sjVar3 = sjVarArr7[i3];
                float[] fArrA = l75.a();
                l75.g(fArrA, f24 > 0.0f ? -f24 : 0.0f, (1.0f - f2) * fIntBitsToFloat4);
                if (f2 != 1.0f) {
                    l75.e(fArrA, 1.0f, f2);
                }
                Matrix matrix = sjVar3.d;
                if (matrix == null) {
                    matrix = new Matrix();
                    sjVar3.d = matrix;
                }
                s55.M(matrix, fArrA);
                Path path = sjVar3.a;
                Matrix matrix2 = sjVar3.d;
                matrix2.getClass();
                path.transform(matrix2);
            } else {
                f6 = fMin;
            }
            float f26 = z2 ? (this.n * 2.0f) + f6 : f6;
            float f27 = f23 + f26;
            if (f14 > f27) {
                sjVar2.g(Math.max(this.n, f27), fIntBitsToFloat4);
            }
            if (f18 > f17) {
                float fMax2 = Math.max(this.n, f22 - f26);
                sjVar2.h(fMax2, fIntBitsToFloat4);
                f14 = fMax2;
            }
            i3++;
            fIntBitsToFloat3 = f20;
            fMin = f6;
        }
        float f28 = this.n;
        if (f14 > f28) {
            sjVar2.g(f28, fIntBitsToFloat4);
        }
        float[] fArr2 = this.d;
        fArr2.getClass();
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        this.b = f2;
        this.f = f3;
    }
}

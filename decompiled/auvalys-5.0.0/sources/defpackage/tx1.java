package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Build;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tx1 extends aa0 implements g43 {
    public static final jd7 w;
    public static final float[] x;
    public static final float[] y;
    public final c43 h;
    public final fm3 i;
    public final fm3 j;
    public final boolean k;
    public final float[][] l;
    public final float[][] m;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final int q;
    public jd7 r;
    public Gainmap s;
    public int t;
    public boolean u;
    public boolean v;

    static {
        xt2 xt2Var = fm3.Y;
        Object[] objArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}};
        m52.l(4, objArr);
        w = fm3.i(4, objArr);
        x = new float[]{1.0f, 1.0f, 1.0f, 0.0f, -0.1646f, 1.8814f, 1.4746f, -0.5714f, 0.0f};
        y = new float[]{1.1689f, 1.1689f, 1.1689f, 0.0f, -0.1881f, 2.1502f, 1.6853f, -0.653f, 0.0f};
    }

    public tx1(c43 c43Var, fm3 fm3Var, fm3 fm3Var2, boolean z) {
        super(z, 1);
        this.h = c43Var;
        this.i = fm3Var;
        this.j = fm3Var2;
        this.k = z;
        int[] iArr = {fm3Var.size(), 16};
        Class cls = Float.TYPE;
        this.l = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        this.m = (float[][]) Array.newInstance((Class<?>) cls, fm3Var2.size(), 16);
        this.n = k75.w();
        this.o = k75.w();
        this.p = new float[16];
        this.r = w;
        this.t = -1;
        int iMax = 9729;
        for (int i = 0; i < fm3Var.size(); i++) {
            iMax = Math.max(iMax, ((m75) fm3Var.get(i)).d());
        }
        this.q = iMax;
    }

    public static tx1 k(Context context, jd7 jd7Var, List list, v81 v81Var, int i) throws vq9 {
        boolean zH = v81.h(v81Var);
        boolean z = i == 2;
        c43 c43VarL = l(context, zH ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, zH ? R.raw.fragment_shader_oetf_es3 : z ? R.raw.fragment_shader_transformation_sdr_oetf_es2 : list.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2);
        int i2 = v81Var.c;
        if (zH) {
            w02.A(i2 == 7 || i2 == 6);
            c43VarL.g(i2, "uOutputColorTransfer");
        } else if (z) {
            w02.A(i2 == 3 || i2 == 10);
            c43VarL.g(i2, "uOutputColorTransfer");
        }
        return new tx1(c43VarL, fm3.k(jd7Var), fm3.k(list), zH);
    }

    public static c43 l(Context context, int i, int i2) throws vq9 {
        try {
            c43 c43Var = new c43(context, i, i2);
            c43Var.f("uTexTransformationMatrix", k75.w());
            return c43Var;
        } catch (IOException | k43 e) {
            throw new vq9(e);
        }
    }

    public static tx1 m(c43 c43Var, v81 v81Var, v81 v81Var2, fm3 fm3Var) {
        boolean zH = v81.h(v81Var);
        int i = v81Var.a;
        boolean z = (i == 1 || i == 2) && v81Var2.a == 6;
        int i2 = v81Var2.c;
        if (zH) {
            if (i2 == 3) {
                i2 = 10;
            }
            w02.A(i2 == 1 || i2 == 10 || i2 == 6 || i2 == 7);
            c43Var.g(i2, "uOutputColorTransfer");
        } else if (z) {
            w02.A(i2 == 1 || i2 == 6 || i2 == 7);
            c43Var.g(i2, "uOutputColorTransfer");
        } else {
            c43Var.g(0, "uSdrWorkingColorSpace");
            w02.A(i2 == 3 || i2 == 1);
            c43Var.g(i2, "uOutputColorTransfer");
        }
        xt2 xt2Var = fm3.Y;
        return new tx1(c43Var, fm3Var, jd7.i0, zH || z);
    }

    public static boolean n(float[][] fArr, float[][] fArr2) {
        boolean z = false;
        for (int i = 0; i < fArr.length; i++) {
            float[] fArr3 = fArr[i];
            float[] fArr4 = fArr2[i];
            if (!Arrays.equals(fArr3, fArr4)) {
                w02.K("A 4x4 transformation matrix must have 16 elements", fArr4.length == 16);
                System.arraycopy(fArr4, 0, fArr3, 0, fArr4.length);
                z = true;
            }
        }
        return z;
    }

    @Override // defpackage.aa0, defpackage.g43
    public final void a() throws vq9 {
        super.a();
        try {
            this.h.c();
            int i = this.t;
            if (i != -1) {
                k75.F(i);
            }
        } catch (k43 e) {
            throw new vq9(e);
        }
    }

    @Override // defpackage.aa0
    public final d68 f(int i, int i2) {
        return mj7.q0(i, i2, this.i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.aa0
    public final void i(int i, long j) throws vq9 {
        boolean z;
        int i2;
        boolean z2;
        float[] fArr;
        c43 c43Var = this.h;
        HashMap map = c43Var.e;
        fm3 fm3Var = this.j;
        int i3 = 1;
        int[] iArr = {fm3Var.size(), 16};
        int i4 = 0;
        Class cls = Float.TYPE;
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) cls, iArr);
        if (fm3Var.size() > 0) {
            fm3Var.get(0).getClass();
            df5.b();
            return;
        }
        boolean zN = n(this.m, fArr2);
        float[] fArr3 = this.o;
        if (zN) {
            Matrix.setIdentityM(fArr3, 0);
            if (fm3Var.size() > 0) {
                fm3Var.get(0).getClass();
                df5.b();
                return;
            }
            z = true;
        } else {
            z = false;
        }
        fm3 fm3Var2 = this.i;
        float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) cls, fm3Var2.size(), 16);
        int i5 = 0;
        while (true) {
            i2 = 3;
            if (i5 >= fm3Var2.size()) {
                break;
            }
            float[] fArr5 = new float[9];
            ((m75) fm3Var2.get(i5)).c().getValues(fArr5);
            float[] fArr6 = new float[16];
            fArr6[10] = 1.0f;
            int i6 = i3;
            int i7 = 0;
            while (i7 < 3) {
                int i8 = 0;
                while (i8 < 3) {
                    fArr6[((i7 == 2 ? 3 : i7) * 4) + (i8 == 2 ? 3 : i8)] = fArr5[(i7 * 3) + i8];
                    i8++;
                }
                i7++;
            }
            float[] fArr7 = new float[16];
            Matrix.transposeM(fArr7, 0, fArr6, 0);
            fArr4[i5] = fArr7;
            i5++;
            i3 = i6;
        }
        int i9 = i3;
        int i10 = 4;
        float[][] fArr8 = this.l;
        boolean zN2 = n(fArr8, fArr4);
        int i11 = 6;
        float[] fArr9 = this.n;
        if (zN2) {
            Matrix.setIdentityM(fArr9, 0);
            this.r = w;
            int length = fArr8.length;
            int i12 = 0;
            while (true) {
                float[] fArr10 = this.p;
                if (i12 >= length) {
                    z2 = z;
                    fArr = fArr9;
                    int i13 = i4;
                    Matrix.invertM(fArr10, i13, fArr, i13);
                    this.r = mj7.R0(fArr10, this.r);
                    break;
                }
                float[] fArr11 = fArr8[i12];
                float[] fArr12 = fArr9;
                Matrix.multiplyMM(fArr10, 0, fArr11, 0, fArr12, 0);
                fArr = fArr12;
                System.arraycopy(fArr10, i4, fArr, i4, fArr10.length);
                jd7 jd7VarR0 = mj7.R0(fArr11, this.r);
                w02.z("A polygon must have at least 3 vertices.", jd7VarR0.h0 >= i2 ? i9 : i4);
                int i14 = i10;
                cm3 cm3Var = new cm3(i14);
                cm3Var.d(jd7VarR0);
                float[][] fArr13 = mj7.i;
                int i15 = i4;
                while (i15 < i11) {
                    float[] fArr14 = fArr13[i15];
                    jd7 jd7VarF = cm3Var.f();
                    cm3 cm3Var2 = new cm3(i14);
                    int i16 = 0;
                    while (i16 < jd7VarF.h0) {
                        float[] fArr15 = (float[]) jd7VarF.get(i16);
                        boolean z3 = z;
                        float[] fArr16 = (float[]) jd7VarF.get(((r3 + i16) - 1) % jd7VarF.h0);
                        if (mj7.G0(fArr15, fArr14)) {
                            if (!mj7.G0(fArr16, fArr14)) {
                                float[] fArrP0 = mj7.p0(fArr14, fArr14, fArr16, fArr15);
                                if (!Arrays.equals(fArr15, fArrP0)) {
                                    cm3Var2.c(fArrP0);
                                }
                            }
                            cm3Var2.c(fArr15);
                        } else if (mj7.G0(fArr16, fArr14)) {
                            float[] fArrP02 = mj7.p0(fArr14, fArr14, fArr16, fArr15);
                            if (!Arrays.equals(fArr16, fArrP02)) {
                                cm3Var2.c(fArrP02);
                            }
                        }
                        i16++;
                        z = z3;
                    }
                    i15++;
                    cm3Var = cm3Var2;
                    i11 = 6;
                    i14 = 4;
                }
                z2 = z;
                jd7 jd7VarF2 = cm3Var.f();
                this.r = jd7VarF2;
                if (jd7VarF2.h0 < 3) {
                    break;
                }
                i12++;
                fArr9 = fArr;
                z = z2;
                i11 = 6;
                i4 = 0;
                i2 = 3;
                i10 = 4;
            }
            i4 = i9;
        } else {
            z2 = z;
            fArr = fArr9;
        }
        int i17 = (z2 || i4 != 0) ? i9 : 0;
        if (this.r.h0 < 3) {
            return;
        }
        if (this.u && i17 == 0 && this.v) {
            return;
        }
        try {
            c43Var.i();
            if (this.s != null) {
                if (Build.VERSION.SDK_INT < 34) {
                    throw new IllegalStateException("Gainmaps not supported under API 34.");
                }
                c43Var.h(this.t, i9, "uGainmapTexSampler");
                e32.I(c43Var, this.s, -1);
            }
            int i18 = this.q;
            b43 b43Var = (b43) map.get("uTexSampler");
            b43Var.getClass();
            b43Var.e = i;
            b43Var.f = 0;
            b43Var.g = i18;
            c43Var.f("uTransformationMatrix", fArr);
            b43 b43Var2 = (b43) map.get("uRgbMatrix");
            if (b43Var2 != null) {
                System.arraycopy(fArr3, 0, b43Var2.c, 0, fArr3.length);
            }
            jd7 jd7Var = this.r;
            float[] fArr17 = new float[jd7Var.h0 * 4];
            for (int i19 = 0; i19 < jd7Var.h0; i19++) {
                System.arraycopy(jd7Var.get(i19), 0, fArr17, i19 * 4, 4);
            }
            c43Var.d(fArr17);
            c43Var.b();
            GLES20.glDrawArrays(6, 0, this.r.h0);
            k75.r();
            this.v = true;
        } catch (k43 e) {
            throw new vq9(e, j);
        }
    }

    @Override // defpackage.aa0
    public final boolean j() {
        return (this.v && this.u) ? false : true;
    }
}

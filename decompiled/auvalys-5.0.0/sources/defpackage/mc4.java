package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mc4 {
    public final k89 a;
    public final yq3 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public h69 j;
    public c79 k;
    public gy5 l;
    public qc7 m;
    public qc7 n;
    public final Object c = new Object();
    public final CursorAnchorInfo.Builder o = new CursorAnchorInfo.Builder();
    public final float[] p = l75.a();
    public final Matrix q = new Matrix();

    public mc4(k89 k89Var, yq3 yq3Var) {
        this.a = k89Var;
        this.b = yq3Var;
    }

    public final void a() {
        float f;
        float f2;
        yq3 yq3Var = this.b;
        InputMethodManager inputMethodManagerT = yq3Var.T();
        View view = (View) yq3Var.Y;
        if (!inputMethodManagerT.isActive(view) || this.j == null || this.l == null || this.k == null || this.m == null || this.n == null) {
            return;
        }
        float[] fArr = this.p;
        l75.d(fArr);
        x64 x64Var = (x64) ((jc4) this.a.m0).v0.getValue();
        if (x64Var != null) {
            if (!x64Var.N()) {
                x64Var = null;
            }
            if (x64Var != null) {
                x64Var.z(fArr);
            }
        }
        qc7 qc7Var = this.n;
        qc7Var.getClass();
        float f3 = -qc7Var.a;
        qc7 qc7Var2 = this.n;
        qc7Var2.getClass();
        l75.g(fArr, f3, -qc7Var2.b);
        Matrix matrix = this.q;
        s55.M(matrix, fArr);
        h69 h69Var = this.j;
        h69Var.getClass();
        long j = h69Var.b;
        gy5 gy5Var = this.l;
        gy5Var.getClass();
        c79 c79Var = this.k;
        c79Var.getClass();
        oo5 oo5Var = c79Var.b;
        qc7 qc7Var3 = this.m;
        qc7Var3.getClass();
        float f4 = qc7Var3.d;
        float f5 = qc7Var3.b;
        qc7 qc7Var4 = this.n;
        qc7Var4.getClass();
        boolean z = this.f;
        boolean z2 = this.g;
        boolean z3 = this.h;
        boolean z4 = this.i;
        CursorAnchorInfo.Builder builder = this.o;
        builder.reset();
        builder.setMatrix(matrix);
        q79 q79Var = h69Var.c;
        int iF = q79.f(j);
        builder.setSelectionRange(iF, q79.e(j));
        bg7 bg7Var = bg7.Y;
        if (!z || iF < 0) {
            f = f4;
            f2 = f5;
        } else {
            int iN = gy5Var.n(iF);
            qc7 qc7VarC = c79Var.c(iN);
            f = f4;
            f2 = f5;
            float fA = v62.A(qc7VarC.a, 0.0f, (int) (c79Var.c >> 32));
            boolean zI = e32.i(qc7Var3, fA, qc7VarC.b);
            boolean zI2 = e32.i(qc7Var3, fA, qc7VarC.d);
            boolean z5 = c79Var.a(iN) == bg7Var;
            int i = (zI || zI2) ? 1 : 0;
            if (!zI || !zI2) {
                i |= 2;
            }
            if (z5) {
                i |= 4;
            }
            float f6 = qc7VarC.b;
            float f7 = qc7VarC.d;
            builder.setInsertionMarkerLocation(fA, f6, f7, f7, i);
        }
        CursorAnchorInfo.Builder builder2 = builder;
        if (z2) {
            int iF2 = q79Var != null ? q79.f(q79Var.a) : -1;
            int iE = q79Var != null ? q79.e(q79Var.a) : -1;
            if (iF2 >= 0 && iF2 < iE) {
                builder2.setComposingText(iF2, h69Var.a.Y.subSequence(iF2, iE));
                int iN2 = gy5Var.n(iF2);
                int iN3 = gy5Var.n(iE);
                float[] fArr2 = new float[(iN3 - iN2) * 4];
                oo5Var.a(or8.a(iN2, iN3), fArr2);
                while (iF2 < iE) {
                    int iN4 = gy5Var.n(iF2);
                    int i2 = (iN4 - iN2) * 4;
                    float f8 = fArr2[i2];
                    CursorAnchorInfo.Builder builder3 = builder2;
                    float f9 = fArr2[i2 + 1];
                    int i3 = iN2;
                    float f10 = fArr2[i2 + 2];
                    float f11 = fArr2[i2 + 3];
                    int i4 = iE;
                    int i5 = (qc7Var3.a < f10 ? 1 : 0) & (f8 < qc7Var3.c ? 1 : 0) & (f2 < f11 ? 1 : 0) & (f9 < f ? 1 : 0);
                    if (!e32.i(qc7Var3, f8, f9) || !e32.i(qc7Var3, f10, f11)) {
                        i5 |= 2;
                    }
                    if (c79Var.a(iN4) == bg7Var) {
                        i5 |= 4;
                    }
                    int i6 = iF2;
                    builder3.addCharacterBounds(i6, f8, f9, f10, f11, i5);
                    builder2 = builder3;
                    iF2 = i6 + 1;
                    iN2 = i3;
                    iE = i4;
                }
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33 && z3) {
            l4.m(builder2, qc7Var4);
        }
        if (i7 >= 34 && z4 && !qc7Var3.g()) {
            int i8 = oo5Var.f - 1;
            if (i8 < 0) {
                i8 = 0;
            }
            int iB = v62.B(oo5Var.e(f2), 0, i8);
            int iB2 = v62.B(oo5Var.e(f), 0, i8);
            if (iB <= iB2) {
                while (true) {
                    builder2.addVisibleLineBounds(c79Var.g(iB), oo5Var.f(iB), c79Var.h(iB), oo5Var.b(iB));
                    if (iB == iB2) {
                        break;
                    } else {
                        iB++;
                    }
                }
            }
        }
        yq3Var.T().updateCursorAnchorInfo(view, builder2.build());
        this.e = false;
    }
}

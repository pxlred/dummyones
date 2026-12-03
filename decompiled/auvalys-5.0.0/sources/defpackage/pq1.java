package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pq1 {
    public final rg a;
    public final eq b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public h69 j;
    public c79 k;
    public gy5 l;
    public qc7 n;
    public qc7 o;
    public final Object c = new Object();
    public h13 m = jk.i0;
    public final CursorAnchorInfo.Builder p = new CursorAnchorInfo.Builder();
    public final float[] q = l75.a();
    public final Matrix r = new Matrix();

    public pq1(rg rgVar, eq eqVar) {
        this.a = rgVar;
        this.b = eqVar;
    }

    public final void a() {
        View view;
        eq eqVar = this.b;
        g84 g84Var = (g84) eqVar.Z;
        InputMethodManager inputMethodManager = (InputMethodManager) g84Var.getValue();
        View view2 = (View) eqVar.Y;
        if (inputMethodManager.isActive(view2)) {
            h13 h13Var = this.m;
            float[] fArr = this.q;
            h13Var.b(new l75(fArr));
            this.a.p(fArr);
            Matrix matrix = this.r;
            s55.M(matrix, fArr);
            h69 h69Var = this.j;
            h69Var.getClass();
            long j = h69Var.b;
            gy5 gy5Var = this.l;
            gy5Var.getClass();
            c79 c79Var = this.k;
            c79Var.getClass();
            oo5 oo5Var = c79Var.b;
            qc7 qc7Var = this.n;
            qc7Var.getClass();
            float f = qc7Var.d;
            float f2 = qc7Var.b;
            qc7 qc7Var2 = this.o;
            qc7Var2.getClass();
            boolean z = this.f;
            boolean z2 = this.g;
            boolean z3 = this.h;
            boolean z4 = this.i;
            CursorAnchorInfo.Builder builder = this.p;
            builder.reset();
            builder.setMatrix(matrix);
            q79 q79Var = h69Var.c;
            int iF = q79.f(j);
            builder.setSelectionRange(iF, q79.e(j));
            bg7 bg7Var = bg7.Y;
            if (!z || iF < 0) {
                view = view2;
            } else {
                int iN = gy5Var.n(iF);
                qc7 qc7VarC = c79Var.c(iN);
                view = view2;
                float fA = v62.A(qc7VarC.a, 0.0f, (int) (c79Var.c >> 32));
                boolean zE0 = oz.e0(qc7Var, fA, qc7VarC.b);
                boolean zE02 = oz.e0(qc7Var, fA, qc7VarC.d);
                boolean z5 = c79Var.a(iN) == bg7Var;
                int i = (zE0 || zE02) ? 1 : 0;
                if (!zE0 || !zE02) {
                    i |= 2;
                }
                if (z5) {
                    i |= 4;
                }
                float f3 = qc7VarC.b;
                float f4 = qc7VarC.d;
                builder.setInsertionMarkerLocation(fA, f3, f4, f4, i);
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
                        float f5 = fArr2[i2];
                        CursorAnchorInfo.Builder builder3 = builder2;
                        float f6 = fArr2[i2 + 1];
                        int i3 = iE;
                        float f7 = fArr2[i2 + 2];
                        float f8 = fArr2[i2 + 3];
                        int i4 = iF2;
                        int i5 = (qc7Var.a < f7 ? 1 : 0) & (f5 < qc7Var.c ? 1 : 0) & (f2 < f8 ? 1 : 0) & (f6 < f ? 1 : 0);
                        if (!oz.e0(qc7Var, f5, f6) || !oz.e0(qc7Var, f7, f8)) {
                            i5 |= 2;
                        }
                        if (c79Var.a(iN4) == bg7Var) {
                            i5 |= 4;
                        }
                        builder3.addCharacterBounds(i4, f5, f6, f7, f8, i5);
                        builder2 = builder3;
                        iF2 = i4 + 1;
                        iE = i3;
                    }
                }
            }
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 33 && z3) {
                l4.l(builder2, qc7Var2);
            }
            if (i6 >= 34 && z4 && !qc7Var.g()) {
                int i7 = oo5Var.f - 1;
                if (i7 < 0) {
                    i7 = 0;
                }
                int iB = v62.B(oo5Var.e(f2), 0, i7);
                int iB2 = v62.B(oo5Var.e(f), 0, i7);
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
            ((InputMethodManager) g84Var.getValue()).updateCursorAnchorInfo(view, builder2.build());
            this.e = false;
        }
    }
}

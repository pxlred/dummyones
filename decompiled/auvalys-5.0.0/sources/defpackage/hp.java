package defpackage;

import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class hp {
    public static final void a(View view, float[] fArr, float[] fArr2, int[] iArr) {
        l75.d(fArr);
        b(view, fArr, fArr2, iArr);
    }

    public static void b(View view, float[] fArr, float[] fArr2, int[] iArr) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            b((View) parent, fArr, fArr2, iArr);
            ah.K(fArr, -view.getScrollX(), -view.getScrollY(), fArr2);
            ah.K(fArr, view.getLeft(), view.getTop(), fArr2);
        } else {
            view.getLocationInWindow(iArr);
            ah.K(fArr, -view.getScrollX(), -view.getScrollY(), fArr2);
            ah.K(fArr, iArr[0], iArr[1], fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        s55.N(matrix, fArr2);
        ah.J(fArr, fArr2);
    }
}

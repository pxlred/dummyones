package defpackage;

import android.util.SparseArray;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class si5 {
    public final SparseArray a;
    public lh9 b;

    public si5(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(lh9 lh9Var, int i, int i2) {
        int iA = lh9Var.a(i);
        SparseArray sparseArray = this.a;
        si5 si5Var = (si5) sparseArray.get(iA);
        if (si5Var == null) {
            si5Var = new si5(1);
            sparseArray.put(lh9Var.a(i), si5Var);
        }
        if (i2 > i) {
            si5Var.a(lh9Var, i + 1, i2);
        } else {
            si5Var.b = lh9Var;
        }
    }
}

package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ny1 extends ad9 {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public ny1(oy1 oy1Var) {
        d(oy1Var);
        this.J = oy1Var.w0;
        this.K = oy1Var.x0;
        this.L = oy1Var.y0;
        this.M = oy1Var.z0;
        this.N = oy1Var.A0;
        this.O = oy1Var.B0;
        this.P = oy1Var.C0;
        SparseArray sparseArray = oy1Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = oy1Var.E0.clone();
    }

    @Override // defpackage.ad9
    public final void a(xc9 xc9Var) {
        this.H.put(xc9Var.a, xc9Var);
    }

    @Override // defpackage.ad9
    public final bd9 b() {
        return new oy1(this);
    }

    @Override // defpackage.ad9
    public final ad9 c() {
        super.c();
        return this;
    }

    public final void f(int i) {
        this.I.add(Integer.valueOf(i));
    }

    public ny1() {
        this.Q = new SparseArray();
        this.R = new SparseBooleanArray();
        this.J = true;
        this.K = true;
        this.L = true;
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = true;
    }
}

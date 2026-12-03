package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Matrix;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface m75 extends y33 {
    default d68 a(int i, int i2) {
        return new d68(i, i2);
    }

    @Override // defpackage.y33
    default g43 b(Context context, boolean z) {
        jd7 jd7VarN = fm3.n(this);
        jd7 jd7Var = jd7.i0;
        jd7 jd7Var2 = tx1.w;
        return new tx1(tx1.l(context, R.raw.vertex_shader_transformation_es2, jd7Var.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), fm3.k(jd7VarN), fm3.k(jd7Var), z);
    }

    Matrix c();

    default int d() {
        return 9729;
    }
}

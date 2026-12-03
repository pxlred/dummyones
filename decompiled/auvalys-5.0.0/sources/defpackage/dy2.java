package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class dy2 extends aa0 {
    public final c43 h;

    public dy2(Context context, int i, boolean z) throws vq9 {
        super(z, i);
        try {
            c43 c43Var = new c43(context, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_transformation_es2);
            this.h = c43Var;
            float[] fArrW = k75.w();
            c43Var.f("uTexTransformationMatrix", fArrW);
            c43Var.f("uTransformationMatrix", fArrW);
            c43Var.f("uRgbMatrix", fArrW);
            c43Var.d(k75.U());
        } catch (IOException | k43 e) {
            throw vq9.a(-9223372036854775807L, e);
        }
    }

    @Override // defpackage.aa0, defpackage.g43
    public void a() throws vq9 {
        super.a();
        try {
            this.h.c();
        } catch (k43 e) {
            throw new vq9(e);
        }
    }

    @Override // defpackage.aa0
    public final void i(int i, long j) throws vq9 {
        c43 c43Var = this.h;
        try {
            c43Var.i();
            c43Var.h(i, 0, "uTexSampler");
            c43Var.b();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (k43 e) {
            throw vq9.a(-9223372036854775807L, e);
        }
    }
}

package defpackage;

import android.opengl.EGLDisplay;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class uy1 implements zq9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zy1 b;

    public /* synthetic */ uy1(zy1 zy1Var, byte b) {
        this.a = b;
        this.b = zy1Var;
    }

    @Override // defpackage.zq9
    public final void run() throws k43 {
        byte b = this.a;
        zy1 zy1Var = this.b;
        switch (b) {
            case 0:
                zy1Var.getClass();
                try {
                    eq eqVar = zy1Var.d;
                    eqVar.getClass();
                    try {
                        c43 c43Var = (c43) eqVar.Z;
                        if (c43Var != null) {
                            c43Var.c();
                        }
                    } catch (k43 e) {
                        r55.N("CompositorGlProgram", "Error releasing GL Program", e);
                    }
                    zy1Var.h.b();
                    k75.H(zy1Var.m, zy1Var.n);
                    break;
                } catch (k43 e2) {
                    r55.N("DefaultVideoCompositor", "Error releasing GL resources", e2);
                    return;
                }
            case 1:
                EGLDisplay eGLDisplayS = k75.S();
                zy1Var.m = eGLDisplayS;
                zy1Var.n = k75.A(zy1Var.c.q(eGLDisplayS, 2, k75.t), zy1Var.m);
                break;
            default:
                zy1Var.b();
                break;
        }
    }
}

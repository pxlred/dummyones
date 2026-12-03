package defpackage;

import android.util.Size;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yi3 {
    public static final fj3 a;

    static {
        Object size = new Size(640, 480);
        Object wf7Var = new wf7(t.z0, new xf7(p68.b));
        xi3 xi3Var = new xi3((byte) 0);
        i30 i30Var = gk3.y;
        mq5 mq5Var = xi3Var.Y;
        mq5Var.y(i30Var, size);
        mq5Var.y(im9.R, 1);
        mq5Var.y(gk3.t, 0);
        mq5Var.y(gk3.B, wf7Var);
        sb2 sb2Var = sb2.d;
        if (!sb2Var.equals(sb2Var)) {
            w57.p("ImageAnalysis currently only supports SDR");
        } else {
            mq5Var.y(bk3.s, sb2Var);
            a = new fj3(k26.m(mq5Var));
        }
    }
}

package defpackage;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import java.util.Arrays;
import java.util.function.Consumer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aq7 {
    public final e86 a = n62.N(Boolean.FALSE);

    public final void a(rg rgVar, sw7 sw7Var, zl1 zl1Var, Consumer consumer) {
        dr5 dr5Var = new dr5(new bq7[16]);
        m52.X(sw7Var.a(), 0, new zp7(1, dr5Var, dr5.class, "add", "add(Ljava/lang/Object;)Z", 8));
        Arrays.sort(dr5Var.X, 0, dr5Var.Z, eh9.c0(new vo7((byte) 18), new vo7((byte) 19)));
        int i = dr5Var.Z;
        bq7 bq7Var = (bq7) (i == 0 ? null : dr5Var.X[i - 1]);
        if (bq7Var == null) {
            return;
        }
        qs3 qs3Var = bq7Var.c;
        af1 af1Var = new af1(bq7Var.a, qs3Var, r55.h(zl1Var), this, rgVar);
        yv5 yv5Var = bq7Var.d;
        qc7 qc7VarK0 = w02.T(yv5Var).k0(yv5Var, true);
        long jA = qs3Var.a();
        ScrollCaptureTarget scrollCaptureTarget = new ScrollCaptureTarget(rgVar, m52.P(x32.M(qc7VarK0)), new Point((int) (jA >> 32), (int) (jA & 4294967295L)), af1Var);
        scrollCaptureTarget.setScrollBounds(m52.P(qs3Var));
        consumer.accept(scrollCaptureTarget);
    }
}

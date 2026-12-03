package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ho0 {
    public final yq3 a = new yq3((byte) 11);

    public final go0 a(Context context, g30 g30Var, oq0 oq0Var, long j, es0 es0Var, ya4 ya4Var) {
        ta2 ta2Var;
        context.getClass();
        if (j == -1) {
            ta2Var = null;
        } else {
            ww1 ww1Var = ta2.Y;
            ta2Var = new ta2(o32.c0(j, xa2.MILLISECONDS));
        }
        sw8 sw8Var = new sw8(new y40((Object) this, context, (Object) g30Var, (Object) ta2Var, (byte) 3));
        if (es0Var == null) {
            es0Var = new es0(k26.m(new gm0((byte) 1).Y));
        }
        return new go0(sw8Var, context, g30Var, this.a, oq0Var, ya4Var, es0Var);
    }
}

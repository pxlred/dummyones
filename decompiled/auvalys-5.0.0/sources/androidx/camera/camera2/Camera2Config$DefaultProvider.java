package androidx.camera.camera2;

import defpackage.dl0;
import defpackage.ds0;
import defpackage.el0;
import defpackage.es0;
import defpackage.gm0;
import defpackage.ho0;
import defpackage.i30;
import defpackage.k26;
import defpackage.mq5;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class Camera2Config$DefaultProvider implements ds0 {
    @Override // defpackage.ds0
    public es0 getCameraXConfig() {
        ho0 ho0Var = new ho0();
        gm0 gm0Var = new gm0((byte) 1);
        i30 i30Var = es0.Y;
        mq5 mq5Var = gm0Var.Y;
        mq5Var.y(i30Var, ho0Var);
        mq5Var.y(es0.Z, new dl0());
        mq5Var.y(es0.h0, new el0());
        mq5Var.y(es0.p0, Boolean.TRUE);
        return new es0(k26.m(mq5Var));
    }
}

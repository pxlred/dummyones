package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o31 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q31 b;

    public /* synthetic */ o31(q31 q31Var, byte b) {
        this.a = b;
        this.b = q31Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b = this.a;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        q31 q31Var = this.b;
        switch (b) {
            case 0:
                Object objT = kz7.T(vn6Var, new x6(q31Var, (byte) 23), new w0(q31Var, (byte) 5), ek1Var, 5);
                return objT == jm1Var ? objT : dj9Var;
            default:
                Object objE = ly8.e(vn6Var, null, null, new p31(q31Var, null), new t0(q31Var, (byte) 24), ek1Var, 3);
                return objE == jm1Var ? objE : dj9Var;
        }
    }
}

package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hy3 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zq5 b;

    public /* synthetic */ hy3(zq5 zq5Var, byte b) {
        this.a = b;
        this.b = zq5Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b = this.a;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        zq5 zq5Var = this.b;
        switch (b) {
            case 0:
                Object objE = ly8.e(vn6Var, null, null, null, new q8(zq5Var, (byte) 24), ek1Var, 7);
                return objE == jm1Var ? objE : dj9Var;
            default:
                Object objK = n72.k(vn6Var, new w15(zq5Var, null, (byte) 2), ek1Var);
                return objK == jm1Var ? objK : dj9Var;
        }
    }
}

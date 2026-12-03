package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vu7 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o49 b;

    public /* synthetic */ vu7(o49 o49Var, byte b) {
        this.a = b;
        this.b = o49Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b = this.a;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        o49 o49Var = this.b;
        switch (b) {
            case 0:
                Object objN = o42.N(vn6Var, o49Var, ek1Var);
                return objN == jm1Var ? objN : dj9Var;
            default:
                Object objN2 = o42.N(vn6Var, o49Var, ek1Var);
                return objN2 == jm1Var ? objN2 : dj9Var;
        }
    }
}

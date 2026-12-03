package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fy3 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ zq5 d;

    public /* synthetic */ fy3(int i, int i2, zq5 zq5Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = zq5Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b = this.a;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        zq5 zq5Var = this.d;
        int i = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                Object objE = ly8.e(vn6Var, null, null, null, new ey3(vn6Var, i2, i, zq5Var), ek1Var, 7);
                return objE == jm1Var ? objE : dj9Var;
            default:
                Object objT = kz7.T(vn6Var, null, new gy3(vn6Var, i2, i, zq5Var), ek1Var, 7);
                return objT == jm1Var ? objT : dj9Var;
        }
    }
}

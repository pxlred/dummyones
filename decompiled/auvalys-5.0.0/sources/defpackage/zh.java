package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zh implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zh(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 2;
        ek1 ek1Var2 = null;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        Object obj = this.b;
        switch (b) {
            case 0:
                Object objK = n72.k(vn6Var, new yh((ai) obj, ek1Var2, (byte) 0), ek1Var);
                return objK == jm1Var ? objK : dj9Var;
            case 1:
                Object objG = r55.G(new kh1(vn6Var, (v66) obj, ek1Var2, (byte) 22), ek1Var);
                return objG == jm1Var ? objG : dj9Var;
            case 2:
                Object objK2 = n72.k(vn6Var, new yh((yq) obj, ek1Var2, b2), ek1Var);
                return objK2 == jm1Var ? objK2 : dj9Var;
            case 3:
                Object objR1 = ((cu8) vn6Var).r1(new w15((float[]) obj, ek1Var2, b2), ek1Var);
                return objR1 == jm1Var ? objR1 : dj9Var;
            case 4:
                Object objR12 = ((cu8) vn6Var).r1(new w15((h13) obj, ek1Var2, (byte) 3), ek1Var);
                return objR12 == jm1Var ? objR12 : dj9Var;
            case 5:
                Object objH = w22.h(vn6Var, (fn5) ((pv7) obj).A0.getValue(), null, ek1Var);
                return objH == jm1Var ? objH : dj9Var;
            case 6:
                ew7 ew7Var = (ew7) obj;
                Object objH2 = w22.h(vn6Var, ew7Var.z0, ew7Var.y0, ek1Var);
                return objH2 == jm1Var ? objH2 : dj9Var;
            case 7:
                Object objK3 = n72.k(vn6Var, new sa4((kq8) obj, ek1Var2, b3), ek1Var);
                return objK3 == jm1Var ? objK3 : dj9Var;
            case 8:
                Object objK4 = n72.k(vn6Var, new yh(new w14(1, (a49) obj, a49.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0, (byte) 6), ek1Var2, b3), ek1Var);
                if (objK4 != jm1Var) {
                    objK4 = dj9Var;
                }
                return objK4 == jm1Var ? objK4 : dj9Var;
            default:
                b69 b69Var = (b69) obj;
                Object objH3 = w22.h(vn6Var, b69Var.z, b69Var.y, ek1Var);
                return objH3 == jm1Var ? objH3 : dj9Var;
        }
    }
}

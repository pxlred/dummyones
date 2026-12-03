package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w03 implements PointerInputEventHandler {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ th6 b;
    public final /* synthetic */ zq5 c;

    public w03(boolean z, th6 th6Var, zq5 zq5Var) {
        this.a = z;
        this.b = th6Var;
        this.c = zq5Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        Object objE = ly8.e(vn6Var, new uk(vn6Var, this.a, this.b, this.c, (byte) 2), null, null, null, ek1Var, 14);
        return objE == jm1.X ? objE : dj9.a;
    }
}

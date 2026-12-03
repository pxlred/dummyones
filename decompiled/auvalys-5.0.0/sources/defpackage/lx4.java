package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lx4 implements PointerInputEventHandler {
    public final /* synthetic */ zq5 a;
    public final /* synthetic */ th6 b;
    public final /* synthetic */ long c;

    public lx4(zq5 zq5Var, th6 th6Var, long j) {
        this.a = zq5Var;
        this.b = th6Var;
        this.c = j;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        zq5 zq5Var = this.a;
        Object objU = kz7.U(vn6Var, new ac4(vn6Var, zq5Var, (byte) 9), new h03(zq5Var, this.b, this.c, (byte) 1), new yv4(zq5Var, (byte) 3), new bo4(vn6Var, zq5Var, (byte) 9), ek1Var);
        return objU == jm1.X ? objU : dj9.a;
    }
}

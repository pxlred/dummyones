package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wk1 implements PointerInputEventHandler {
    public final /* synthetic */ zq5 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ z83 c;
    public final /* synthetic */ x31 d;
    public final /* synthetic */ float e;
    public final /* synthetic */ zq5 f;
    public final /* synthetic */ zq5 g;

    public wk1(zq5 zq5Var, int i, z83 z83Var, x31 x31Var, float f, zq5 zq5Var2, zq5 zq5Var3) {
        this.a = zq5Var;
        this.b = i;
        this.c = z83Var;
        this.d = x31Var;
        this.e = f;
        this.f = zq5Var2;
        this.g = zq5Var3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        Object objK = n72.k(vn6Var, new vk1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, null), ek1Var);
        return objK == jm1.X ? objK : dj9.a;
    }
}

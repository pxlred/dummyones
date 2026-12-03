package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class er4 implements PointerInputEventHandler {
    public final /* synthetic */ wb4 a;
    public final /* synthetic */ m27 b;
    public final /* synthetic */ r98 c;
    public final /* synthetic */ o27 d;
    public final /* synthetic */ z83 e;
    public final /* synthetic */ th6 f;
    public final /* synthetic */ b86 g;
    public final /* synthetic */ im1 h;

    public er4(wb4 wb4Var, m27 m27Var, r98 r98Var, o27 o27Var, z83 z83Var, th6 th6Var, b86 b86Var, im1 im1Var) {
        this.a = wb4Var;
        this.b = m27Var;
        this.c = r98Var;
        this.d = o27Var;
        this.e = z83Var;
        this.f = th6Var;
        this.g = b86Var;
        this.h = im1Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        wb4 wb4Var = this.a;
        m27 m27Var = this.b;
        r98 r98Var = this.c;
        o27 o27Var = this.d;
        z83 z83Var = this.e;
        ar4 ar4Var = new ar4(wb4Var, m27Var, r98Var, o27Var, z83Var, (byte) 0);
        th6 th6Var = this.f;
        b86 b86Var = this.g;
        Object objS = kz7.S(vn6Var, ar4Var, new br4(m27Var, th6Var, b86Var, (byte) 0), new br4(m27Var, th6Var, b86Var, (byte) 1), new dr4(m27Var, wb4Var, r98Var, z83Var, vn6Var, this.h, o27Var, (byte) 0), ek1Var);
        return objS == jm1.X ? objS : dj9.a;
    }
}

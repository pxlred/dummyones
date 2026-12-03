package defpackage;

import androidx.camera.camera2.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class du0 implements au0 {
    public static final boolean c;
    public final a07 a;
    public final sw8 b;

    static {
        c = w12.a().b(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    public du0(sp0 sp0Var, a07 a07Var, rm9 rm9Var, jc9 jc9Var) {
        sp0Var.getClass();
        a07Var.getClass();
        rm9Var.getClass();
        jc9Var.getClass();
        this.a = a07Var;
        new sw8(new x6(sp0Var, (byte) 19));
        this.b = new sw8(new x6(this, (byte) 20));
    }

    @Override // defpackage.au0
    public final void a(int i) {
        ((cu0) this.b.getValue()).getClass();
    }
}

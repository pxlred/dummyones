package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tu2 {
    public final zu2 a;
    public final rg b;
    public final uq5 c;
    public final uq5 d;
    public boolean e;

    public tu2(zu2 zu2Var, rg rgVar) {
        this.a = zu2Var;
        this.b = rgVar;
        uq5 uq5Var = lp7.a;
        this.c = new uq5();
        this.d = new uq5();
    }

    public final void a() {
        if (this.e) {
            return;
        }
        de deVar = new de(0, this, tu2.class, "invalidateNodes", "invalidateNodes()V", 0, (byte) 10);
        lq5 lq5Var = this.b.v1;
        if (!lq5Var.e(deVar)) {
            lq5Var.a(deVar);
        }
        this.e = true;
    }
}

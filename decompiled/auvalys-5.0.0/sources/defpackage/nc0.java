package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nc0 implements zq9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc0 b;

    public /* synthetic */ nc0(qc0 qc0Var, byte b) {
        this.a = b;
        this.b = qc0Var;
    }

    @Override // defpackage.zq9
    public final void run() {
        byte b = this.a;
        qc0 qc0Var = this.b;
        switch (b) {
            case 0:
                if (!qc0Var.h0.isEmpty()) {
                    qc0Var.n0 = true;
                    break;
                } else {
                    tx1 tx1Var = qc0Var.k0;
                    tx1Var.getClass();
                    tx1Var.b();
                    et1.a();
                    break;
                }
            case 1:
                qc0Var.m0++;
                qc0Var.p();
                break;
            default:
                h43 h43Var = qc0Var.l0;
                if (h43Var != null) {
                    h43Var.a();
                }
                qc0Var.h0.clear();
                break;
        }
    }
}

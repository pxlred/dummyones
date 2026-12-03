package defpackage;

import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sv9 extends ox2 {
    public final String Y;
    public int Z;

    public sv9(cp0 cp0Var) {
        super(cp0Var);
        this.Y = "virtual-" + cp0Var.i() + "-" + UUID.randomUUID().toString();
    }

    @Override // defpackage.yo0
    public final int A(int i) {
        return rd9.i(this.X.A(i) - this.Z);
    }

    @Override // defpackage.yo0
    public final int f() {
        return A(0);
    }

    @Override // defpackage.ox2, defpackage.cp0
    public final String i() {
        return this.Y;
    }
}

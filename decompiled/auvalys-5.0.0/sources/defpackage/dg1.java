package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dg1 implements g26, xl1 {
    public static final zh0 Y = new zh0((byte) 13);
    public final b33 X;

    public dg1(b33 b33Var) {
        this.X = b33Var;
    }

    @Override // defpackage.zl1
    public final Object E(v13 v13Var, Object obj) {
        return v13Var.l(obj, this);
    }

    @Override // defpackage.zl1
    public final /* bridge */ zl1 K(yl1 yl1Var) {
        return bi1.C(this, yl1Var);
    }

    @Override // defpackage.zl1
    public final /* bridge */ zl1 f0(zl1 zl1Var) {
        return bi1.I(this, zl1Var);
    }

    @Override // defpackage.xl1
    public final yl1 getKey() {
        return Y;
    }

    @Override // defpackage.zl1
    public final /* bridge */ xl1 k0(yl1 yl1Var) {
        return bi1.r(this, yl1Var);
    }

    @Override // defpackage.g26
    public final List u(Integer num) {
        return this.X.I();
    }

    @Override // defpackage.g26
    public final boolean z() {
        return this.X.D;
    }
}

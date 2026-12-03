package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bl9 implements xl1 {
    public final bl9 X;
    public final xs1 Y;

    public bl9(bl9 bl9Var, xs1 xs1Var) {
        this.X = bl9Var;
        this.Y = xs1Var;
    }

    @Override // defpackage.zl1
    public final Object E(v13 v13Var, Object obj) {
        return v13Var.l(obj, this);
    }

    @Override // defpackage.zl1
    public final /* bridge */ zl1 K(yl1 yl1Var) {
        return bi1.C(this, yl1Var);
    }

    public final void a(xs1 xs1Var) {
        if (this.Y == xs1Var) {
            qi0.p("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        bl9 bl9Var = this.X;
        if (bl9Var != null) {
            bl9Var.a(xs1Var);
        }
    }

    @Override // defpackage.zl1
    public final /* bridge */ zl1 f0(zl1 zl1Var) {
        return bi1.I(this, zl1Var);
    }

    @Override // defpackage.xl1
    public final yl1 getKey() {
        return n69.l0;
    }

    @Override // defpackage.zl1
    public final /* bridge */ xl1 k0(yl1 yl1Var) {
        return bi1.r(this, yl1Var);
    }
}

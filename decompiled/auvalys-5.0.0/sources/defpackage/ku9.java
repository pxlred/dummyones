package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ku9 implements g84 {
    public final k21 X;
    public final f13 Y;
    public final f13 Z;
    public final f13 h0;
    public iu9 i0;

    public ku9(k21 k21Var, f13 f13Var, f13 f13Var2, f13 f13Var3) {
        this.X = k21Var;
        this.Y = f13Var;
        this.Z = f13Var2;
        this.h0 = f13Var3;
    }

    @Override // defpackage.g84
    public final Object getValue() {
        iu9 iu9Var = this.i0;
        if (iu9Var != null) {
            return iu9Var;
        }
        ou9 ou9Var = (ou9) this.Y.a();
        mu9 mu9Var = (mu9) this.Z.a();
        pp1 pp1Var = (pp1) this.h0.a();
        ou9Var.getClass();
        mu9Var.getClass();
        pp1Var.getClass();
        aj0 aj0Var = new aj0(ou9Var, mu9Var, pp1Var);
        k21 k21Var = this.X;
        String strB = k21Var.b();
        if (strB == null) {
            qi0.n("Local and anonymous classes can not be ViewModels");
            return null;
        }
        iu9 iu9VarZ0 = aj0Var.z0(k21Var, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        this.i0 = iu9VarZ0;
        return iu9VarZ0;
    }
}

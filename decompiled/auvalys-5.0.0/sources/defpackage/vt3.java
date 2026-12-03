package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vt3 extends fk1 {
    public byte h0;
    public final /* synthetic */ v13 i0;
    public final /* synthetic */ ek1 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt3(ek1 ek1Var, zl1 zl1Var, v13 v13Var, ek1 ek1Var2) {
        super(ek1Var, zl1Var);
        this.i0 = v13Var;
        this.j0 = ek1Var2;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.h0;
        if (b != 0) {
            if (b != 1) {
                qi0.p("This coroutine had already completed");
                return null;
            }
            this.h0 = (byte) 2;
            x32.R(obj);
            return obj;
        }
        this.h0 = (byte) 1;
        x32.R(obj);
        v13 v13Var = this.i0;
        v13Var.getClass();
        eh9.U(2, v13Var);
        return v13Var.l(this.j0, this);
    }
}

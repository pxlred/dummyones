package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ut3 extends rg7 {
    public byte Y;
    public final /* synthetic */ v13 Z;
    public final /* synthetic */ ek1 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut3(ek1 ek1Var, ek1 ek1Var2, v13 v13Var) {
        super(ek1Var);
        this.Z = v13Var;
        this.h0 = ek1Var2;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.Y;
        if (b != 0) {
            if (b != 1) {
                qi0.p("This coroutine had already completed");
                return null;
            }
            this.Y = (byte) 2;
            x32.R(obj);
            return obj;
        }
        this.Y = (byte) 1;
        x32.R(obj);
        v13 v13Var = this.Z;
        v13Var.getClass();
        eh9.U(2, v13Var);
        return v13Var.l(this.h0, this);
    }
}

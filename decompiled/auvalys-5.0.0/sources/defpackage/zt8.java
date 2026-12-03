package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zt8 extends vt8 implements v13 {
    public byte i0;
    public final /* synthetic */ long j0;
    public final /* synthetic */ bu8 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt8(long j, bu8 bu8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = j;
        this.k0 = bu8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((zt8) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new zt8(this.j0, this.k0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (defpackage.s38.z0(8, r10) == r7) goto L15;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        byte b = this.i0;
        long j = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.i0 = (byte) 1;
            if (s38.z0(j - 8, this) != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            dt0 dt0Var = this.k0.Z;
            if (dt0Var != null) {
                dt0Var.u(new tg7(new ln6(j)));
            }
            return dj9.a;
        }
        x32.R(obj);
        this.i0 = (byte) 2;
    }
}

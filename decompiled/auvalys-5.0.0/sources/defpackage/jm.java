package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jm extends vt8 implements v13 {
    public byte i0;
    public final /* synthetic */ boolean j0;
    public final /* synthetic */ km k0;
    public final /* synthetic */ long l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm(boolean z, km kmVar, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = z;
        this.k0 = kmVar;
        this.l0 = j;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((jm) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new jm(this.j0, this.k0, this.l0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        if (b == 0) {
            x32.R(obj);
            ju5 ju5Var = this.k0.h0;
            jm1 jm1Var = jm1.X;
            if (this.j0) {
                this.i0 = (byte) 2;
                Object objA = ju5Var.a(this.l0, 0L, this);
                if (objA != jm1Var) {
                    obj = objA;
                    long j = ((gp9) obj).a;
                }
            } else {
                this.i0 = (byte) 1;
                Object objA2 = ju5Var.a(0L, this.l0, this);
                if (objA2 != jm1Var) {
                    obj = objA2;
                    long j2 = ((gp9) obj).a;
                }
            }
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
            long j22 = ((gp9) obj).a;
        } else {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            long j3 = ((gp9) obj).a;
        }
        return dj9.a;
    }
}

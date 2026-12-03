package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q59 extends vt8 implements x13 {
    public boolean i0;
    public /* synthetic */ ev6 j0;
    public /* synthetic */ long k0;
    public final /* synthetic */ im1 l0;
    public final /* synthetic */ zq5 m0;
    public final /* synthetic */ aq5 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q59(im1 im1Var, zq5 zq5Var, aq5 aq5Var, ek1 ek1Var) {
        super(3, ek1Var);
        this.l0 = im1Var;
        this.m0 = zq5Var;
        this.n0 = aq5Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        long j = ((dy5) obj2).a;
        zq5 zq5Var = this.m0;
        aq5 aq5Var = this.n0;
        q59 q59Var = new q59(this.l0, zq5Var, aq5Var, (ek1) obj3);
        q59Var.j0 = (ev6) obj;
        q59Var.k0 = j;
        return q59Var.q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        boolean z = this.i0;
        im1 im1Var = this.l0;
        if (!z) {
            x32.R(obj);
            ev6 ev6Var = this.j0;
            rr5.Y(im1Var, null, null, new n0((Object) this.m0, this.k0, this.n0, (ek1) null, (byte) 5), 3);
            this.i0 = true;
            obj = ev6Var.u(this);
            jm1 jm1Var = jm1.X;
            if (obj == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        rr5.Y(im1Var, null, null, new r04(this.m0, ((Boolean) obj).booleanValue(), this.n0, (ek1) null), 3);
        return dj9.a;
    }
}

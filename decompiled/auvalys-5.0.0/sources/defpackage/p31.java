package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p31 extends vt8 implements x13 {
    public /* synthetic */ long i0;
    public final /* synthetic */ q31 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p31(q31 q31Var, ek1 ek1Var) {
        super(3, ek1Var);
        this.j0 = q31Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        long j = ((dy5) obj2).a;
        p31 p31Var = new p31(this.j0, (ek1) obj3);
        p31Var.i0 = j;
        dj9 dj9Var = dj9.a;
        p31Var.q(dj9Var);
        return dj9Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        x32.R(obj);
        long j = this.i0;
        rb2 rb2Var = jg1.j;
        q31 q31Var = this.j0;
        xu2.a((xu2) dt1.M(q31Var, rb2Var));
        q31Var.y0 = Float.intBitsToFloat((int) (j >> 32));
        q31Var.z0 = Float.intBitsToFloat((int) (j & 4294967295L));
        return dj9.a;
    }
}

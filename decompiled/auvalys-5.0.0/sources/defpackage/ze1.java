package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ze1 extends vt8 implements v13 {
    public boolean i0;
    public boolean j0;
    public /* synthetic */ float k0;
    public final /* synthetic */ af1 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze1(af1 af1Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = af1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ze1) o((ek1) obj2, Float.valueOf(((Number) obj).floatValue()))).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        ze1 ze1Var = new ze1(this.l0, ek1Var);
        ze1Var.k0 = ((Number) obj).floatValue();
        return ze1Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        boolean z;
        boolean z2 = this.j0;
        if (!z2) {
            x32.R(obj);
            float f = this.k0;
            af1 af1Var = this.l0;
            Object objG = af1Var.a.d.X.g(kw7.e);
            v13 v13Var = (v13) (objG != null ? objG : null);
            if (v13Var == null) {
                throw wl1.e("Required value was null.");
            }
            boolean z3 = ((yp7) af1Var.a.d.b(tw7.x)).c;
            if (z3) {
                f = -f;
            }
            dy5 dy5Var = new dy5((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
            this.i0 = z3;
            this.j0 = true;
            obj = v13Var.l(dy5Var, this);
            jm1 jm1Var = jm1.X;
            if (obj == jm1Var) {
                return jm1Var;
            }
            z = z3;
        } else {
            if (!z2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.i0;
            x32.R(obj);
        }
        long j = ((dy5) obj).a;
        return new Float(z ? -Float.intBitsToFloat((int) (j & 4294967295L)) : Float.intBitsToFloat((int) (j & 4294967295L)));
    }
}

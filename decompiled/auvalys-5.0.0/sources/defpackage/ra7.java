package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ra7 extends vt8 implements v13 {
    public byte i0;
    public final /* synthetic */ boolean j0;
    public final /* synthetic */ um k0;
    public final /* synthetic */ int l0;
    public final /* synthetic */ short m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ra7(boolean z, um umVar, int i, int i2, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = z;
        this.k0 = umVar;
        this.l0 = i;
        this.m0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ra7) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new ra7(this.j0, this.k0, this.l0, this.m0, ek1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0070 A[RETURN] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            if (this.j0) {
                long j = this.l0;
                this.i0 = (byte) 2;
                if (s38.z0(j, this) != jm1Var) {
                }
            } else {
                Float f = new Float(1.0f);
                this.i0 = (byte) 1;
                if (this.k0.g(this, f) != jm1Var) {
                    return dj9Var;
                }
            }
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
            return dj9Var;
        }
        if (b != 2) {
            if (b == 3) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        Float f2 = new Float(1.0f);
        zg9 zg9VarH0 = rw.h0(this.m0, 0, new iq1(0.45f, 0.0f, 0.25f, 1.0f), 2);
        this.i0 = (byte) 3;
        if (um.b(this.k0, f2, zg9VarH0, null, null, this, 12) == jm1Var) {
            return jm1Var;
        }
    }
}

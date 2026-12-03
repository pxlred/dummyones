package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ vq7 k0;
    public /* synthetic */ long l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h3(vq7 vq7Var, long j, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = vq7Var;
        this.l0 = j;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                long j = ((dy5) obj).a;
                h3 h3Var = new h3(this.k0, (ek1) obj2);
                h3Var.l0 = j;
                return h3Var.q(dj9Var);
            case 1:
                return ((h3) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((h3) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((h3) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                h3 h3Var = new h3(this.k0, ek1Var);
                h3Var.l0 = ((dy5) obj).a;
                return h3Var;
            case 1:
                return new h3(this.k0, this.l0, ek1Var, (byte) 1);
            case 2:
                return new h3(this.k0, this.l0, ek1Var, (byte) 2);
            default:
                return new h3(this.k0, this.l0, ek1Var, (byte) 3);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        vq7 vq7Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    long j = this.l0;
                    this.j0 = true;
                    Object objI0 = r55.i0(vq7Var.V0, j, this);
                    if (objI0 == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    er7 er7Var = vq7Var.V0;
                    uq7 uq7Var = new uq7(this.l0, null);
                    this.j0 = true;
                    if (er7Var.g(fr5.Y, uq7Var, this) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    er7 er7Var2 = vq7Var.V0;
                    long j2 = this.l0;
                    this.j0 = true;
                    if (er7Var2.c(j2, true, this) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    er7 er7Var3 = vq7Var.V0;
                    long j3 = this.l0;
                    this.j0 = true;
                    if (er7Var3.c(j3, false, this) == jm1Var) {
                        break;
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
        }
        return jm1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(vq7 vq7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.k0 = vq7Var;
    }
}

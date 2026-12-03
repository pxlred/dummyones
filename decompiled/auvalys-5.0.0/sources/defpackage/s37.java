package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s37 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ int l0;
    public final /* synthetic */ um m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s37(boolean z, int i, um umVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = z;
        this.l0 = i;
        this.m0 = umVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((s37) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new s37(this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            default:
                return new s37(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Float f;
        li8 li8VarF0;
        Float f2;
        zg9 zg9VarH0;
        byte b = this.i0;
        int i = this.l0;
        boolean z = this.k0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                byte b2 = this.j0;
                if (b2 == 0) {
                    x32.R(obj);
                    if (z) {
                        this.j0 = (byte) 1;
                        if (s38.z0(i * 45, this) == jm1Var) {
                        }
                        f = new Float(1.0f);
                        li8VarF0 = rw.f0(0.74f, 280.0f, null, 4);
                        this.j0 = (byte) 2;
                        if (um.b(this.m0, f, li8VarF0, null, null, this, 12) == jm1Var) {
                        }
                    }
                } else if (b2 == 1) {
                    x32.R(obj);
                    f = new Float(1.0f);
                    li8VarF0 = rw.f0(0.74f, 280.0f, null, 4);
                    this.j0 = (byte) 2;
                    if (um.b(this.m0, f, li8VarF0, null, null, this, 12) == jm1Var) {
                    }
                } else if (b2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            default:
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    if (z) {
                        this.j0 = (byte) 1;
                        if (s38.z0(i, this) == jm1Var) {
                        }
                        f2 = new Float(1.0f);
                        zg9VarH0 = rw.h0(480, 0, sa7.a, 2);
                        this.j0 = (byte) 2;
                        if (um.b(this.m0, f2, zg9VarH0, null, null, this, 12) == jm1Var) {
                        }
                    }
                } else if (b3 == 1) {
                    x32.R(obj);
                    f2 = new Float(1.0f);
                    zg9VarH0 = rw.h0(480, 0, sa7.a, 2);
                    this.j0 = (byte) 2;
                    if (um.b(this.m0, f2, zg9VarH0, null, null, this, 12) == jm1Var) {
                    }
                } else if (b3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
        }
        return dj9Var;
    }
}

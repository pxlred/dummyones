package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b56 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ d66 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b56(d66 d66Var, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = d66Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        d66 d66Var = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new b56(d66Var, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new b56(d66Var, ek1Var, (byte) 1).q(dj9Var);
            case 2:
                return new b56(d66Var, ek1Var, (byte) 2).q(dj9Var);
            case 3:
                return new b56(d66Var, ek1Var, (byte) 3).q(dj9Var);
            default:
                return new b56(d66Var, ek1Var, (byte) 4).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        d66 d66Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    um umVar = d66Var.d;
                    Float f = new Float(1.0f);
                    zg9 zg9VarH0 = rw.h0(160, 0, ec2.a, 2);
                    this.j0 = true;
                    if (um.b(umVar, f, zg9VarH0, null, null, this, 12) == jm1Var) {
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
                    um umVar2 = d66Var.e;
                    Float f2 = new Float(1.0f);
                    zg9 zg9VarH02 = rw.h0(90, 0, ec2.b, 2);
                    this.j0 = true;
                    if (um.b(umVar2, f2, zg9VarH02, null, null, this, 12) == jm1Var) {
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
                    um umVar3 = d66Var.c;
                    Float f3 = new Float(1.0f);
                    li8 li8VarF0 = rw.f0(0.86f, 400.0f, null, 4);
                    this.j0 = true;
                    if (um.b(umVar3, f3, li8VarF0, null, null, this, 12) == jm1Var) {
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
            case 3:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    um umVar4 = d66Var.d;
                    Float f4 = new Float(1.0f);
                    zg9 zg9VarH03 = rw.h0(220, 0, null, 6);
                    this.j0 = true;
                    if (um.b(umVar4, f4, zg9VarH03, null, null, this, 12) == jm1Var) {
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
            default:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    um umVar5 = d66Var.e;
                    Float f5 = new Float(1.0f);
                    zg9 zg9VarH04 = rw.h0(180, 0, null, 6);
                    this.j0 = true;
                    if (um.b(umVar5, f5, zg9VarH04, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z5) {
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
}

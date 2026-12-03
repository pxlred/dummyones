package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p47 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ s47 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p47(s47 s47Var, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = s47Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        s47 s47Var = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new p47(s47Var, ek1Var, (byte) 0).q(dj9Var);
            default:
                return new p47(s47Var, ek1Var, (byte) 1).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        s47 s47Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    um umVar = s47Var.a;
                    Float f = new Float(0.0f);
                    li8 li8VarF0 = rw.f0(1.0f, 450.0f, null, 4);
                    this.j0 = true;
                    Object objB = um.b(umVar, f, li8VarF0, null, null, this, 12);
                    if (objB == jm1Var) {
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
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    um umVar2 = s47Var.a;
                    Float f2 = new Float(1.0f);
                    li8 li8VarF02 = rw.f0(0.9f, 170.0f, null, 4);
                    this.j0 = true;
                    Object objB2 = um.b(umVar2, f2, li8VarF02, null, null, this, 12);
                    if (objB2 == jm1Var) {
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
        }
        return jm1Var;
    }
}

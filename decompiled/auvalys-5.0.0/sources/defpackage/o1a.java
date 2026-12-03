package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o1a extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ p1a k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o1a(p1a p1aVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = p1aVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((o1a) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        p1a p1aVar = this.k0;
        switch (b) {
            case 0:
                return new o1a(p1aVar, ek1Var, (byte) 0);
            default:
                return new o1a(p1aVar, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        p1a p1aVar = this.k0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    rg rgVar = p1aVar.X;
                    this.j0 = true;
                    Object objF = rgVar.E0.f(this);
                    if (objF != jm1Var) {
                        objF = dj9Var;
                    }
                    if (objF == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    rg rgVar2 = p1aVar.X;
                    this.j0 = true;
                    Object objA = rgVar2.F0.a(this);
                    if (objA != jm1Var) {
                        objA = dj9Var;
                    }
                    if (objA == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
        }
        return jm1Var;
    }
}

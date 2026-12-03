package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ur1 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ur1(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        byte b2 = 1;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                new ur1(b2, ek1Var, (byte) 0).q(dj9Var);
                return dj9Var;
            default:
                return new ur1(b2, ek1Var, b2).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    this.j0 = true;
                    throw null;
                }
                if (z) {
                    x32.R(obj);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                jm1 jm1Var = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    v2a v2aVar = sd0.s;
                    if (v2aVar == null || !v2aVar.d()) {
                        v2aVar = null;
                    }
                    v2a v2aVar2 = v2aVar != null ? v2aVar : null;
                    if (v2aVar2 != null) {
                        this.j0 = true;
                        if (v2aVar2.i("all", true, this) == jm1Var) {
                            return jm1Var;
                        }
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
        }
    }
}

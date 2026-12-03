package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u71 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ String k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u71(String str, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        String str = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new u71(str, ek1Var, (byte) 0).q(dj9Var);
            default:
                return new u71(str, ek1Var, (byte) 1).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    v2a v2aVar = sd0.s;
                    if (v2aVar == null || !v2aVar.d()) {
                        v2aVar = null;
                    }
                    v2a v2aVar2 = v2aVar != null ? v2aVar : null;
                    if (v2aVar2 != null) {
                        String str = this.k0;
                        this.j0 = true;
                        if (v2aVar2.i(str, true, this) == jm1Var) {
                            return jm1Var;
                        }
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            default:
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                sl4 sl4Var = sl4.a;
                String str2 = this.k0;
                this.j0 = true;
                Object objA = sl4Var.a(new k52(str2, (byte) 13), this);
                return objA == jm1Var2 ? jm1Var2 : objA;
        }
    }
}

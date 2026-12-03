package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fd extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ md k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fd(md mdVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = mdVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((fd) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        md mdVar = this.k0;
        switch (b) {
            case 0:
                return new fd(mdVar, ek1Var, (byte) 0);
            case 1:
                return new fd(mdVar, ek1Var, (byte) 1);
            default:
                return new fd(mdVar, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = 3;
        byte b2 = 0;
        md mdVar = this.k0;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        byte b3 = 1;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    ss2 ss2Var = new ss2(mdVar.b.a().m().b(mdVar.c), new dd(i, ek1Var, b2), (byte) 1);
                    ed edVar = new ed(mdVar, b2);
                    this.j0 = true;
                    if (ss2Var.a(edVar, this) == jm1Var) {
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
                    a76 a76VarE = mdVar.b.a().E();
                    String str = mdVar.c;
                    a76VarE.getClass();
                    str.getClass();
                    ss2 ss2Var2 = new ss2(w02.U(new id(t32.r(a76VarE.a, new String[]{"album_song", "song"}, new y05(str, (byte) 22)), (byte) 0), w32.a), new dd(i, ek1Var, b3), (byte) 1);
                    ed edVar2 = new ed(mdVar, b3);
                    this.j0 = true;
                    if (ss2Var2.a(edVar2, this) == jm1Var) {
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
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    aj0 aj0Var = mdVar.b.f;
                    String str2 = mdVar.c;
                    this.j0 = true;
                    Object objU = aj0Var.U(str2, this);
                    if (objU == jm1Var) {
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
        }
        return jm1Var;
    }
}

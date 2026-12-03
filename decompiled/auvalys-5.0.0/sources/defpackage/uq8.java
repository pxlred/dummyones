package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uq8 {
    public final xq8 a;
    public c84 b;
    public final rq8 c;
    public final rq8 d;
    public final rq8 e;

    /* JADX WARN: Type inference failed for: r2v1, types: [rq8] */
    /* JADX WARN: Type inference failed for: r2v2, types: [rq8] */
    /* JADX WARN: Type inference failed for: r2v3, types: [rq8] */
    public uq8(xq8 xq8Var) {
        this.a = xq8Var;
        final byte b = 0;
        this.c = new v13(this) { // from class: rq8
            public final /* synthetic */ uq8 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.v13
            public final Object l(Object obj, Object obj2) {
                byte b2 = b;
                dj9 dj9Var = dj9.a;
                uq8 uq8Var = this.Y;
                switch (b2) {
                    case 0:
                        xq8 xq8Var2 = uq8Var.a;
                        p74 p74Var = (p74) obj;
                        c84 c84Var = p74Var.L0;
                        if (c84Var == null) {
                            c84Var = new c84(p74Var, xq8Var2);
                            p74Var.L0 = c84Var;
                        }
                        uq8Var.b = c84Var;
                        uq8Var.a().h();
                        c84 c84VarA = uq8Var.a();
                        if (c84VarA.Z != xq8Var2) {
                            c84VarA.Z = xq8Var2;
                            c84VarA.i(false);
                            p74.W(c84VarA.X, false, 7);
                            break;
                        }
                        break;
                    case 1:
                        uq8Var.a().Y = (ag1) obj2;
                        break;
                    default:
                        c84 c84VarA2 = uq8Var.a();
                        ((p74) obj).d0(new z74(c84VarA2, (v13) obj2, c84VarA2.t0));
                        break;
                }
                return dj9Var;
            }
        };
        final byte b2 = 1;
        this.d = new v13(this) { // from class: rq8
            public final /* synthetic */ uq8 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.v13
            public final Object l(Object obj, Object obj2) {
                byte b22 = b2;
                dj9 dj9Var = dj9.a;
                uq8 uq8Var = this.Y;
                switch (b22) {
                    case 0:
                        xq8 xq8Var2 = uq8Var.a;
                        p74 p74Var = (p74) obj;
                        c84 c84Var = p74Var.L0;
                        if (c84Var == null) {
                            c84Var = new c84(p74Var, xq8Var2);
                            p74Var.L0 = c84Var;
                        }
                        uq8Var.b = c84Var;
                        uq8Var.a().h();
                        c84 c84VarA = uq8Var.a();
                        if (c84VarA.Z != xq8Var2) {
                            c84VarA.Z = xq8Var2;
                            c84VarA.i(false);
                            p74.W(c84VarA.X, false, 7);
                            break;
                        }
                        break;
                    case 1:
                        uq8Var.a().Y = (ag1) obj2;
                        break;
                    default:
                        c84 c84VarA2 = uq8Var.a();
                        ((p74) obj).d0(new z74(c84VarA2, (v13) obj2, c84VarA2.t0));
                        break;
                }
                return dj9Var;
            }
        };
        final byte b3 = 2;
        this.e = new v13(this) { // from class: rq8
            public final /* synthetic */ uq8 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.v13
            public final Object l(Object obj, Object obj2) {
                byte b22 = b3;
                dj9 dj9Var = dj9.a;
                uq8 uq8Var = this.Y;
                switch (b22) {
                    case 0:
                        xq8 xq8Var2 = uq8Var.a;
                        p74 p74Var = (p74) obj;
                        c84 c84Var = p74Var.L0;
                        if (c84Var == null) {
                            c84Var = new c84(p74Var, xq8Var2);
                            p74Var.L0 = c84Var;
                        }
                        uq8Var.b = c84Var;
                        uq8Var.a().h();
                        c84 c84VarA = uq8Var.a();
                        if (c84VarA.Z != xq8Var2) {
                            c84VarA.Z = xq8Var2;
                            c84VarA.i(false);
                            p74.W(c84VarA.X, false, 7);
                            break;
                        }
                        break;
                    case 1:
                        uq8Var.a().Y = (ag1) obj2;
                        break;
                    default:
                        c84 c84VarA2 = uq8Var.a();
                        ((p74) obj).d0(new z74(c84VarA2, (v13) obj2, c84VarA2.t0));
                        break;
                }
                return dj9Var;
            }
        };
    }

    public final c84 a() {
        c84 c84Var = this.b;
        if (c84Var != null) {
            return c84Var;
        }
        qi0.n("SubcomposeLayoutState is not attached to SubcomposeLayout");
        return null;
    }
}

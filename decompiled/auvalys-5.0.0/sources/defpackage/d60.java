package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class d60 implements x13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ long Y;
    public final /* synthetic */ um Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ d60(long j, um umVar, ta7 ta7Var, o97 o97Var, um umVar2) {
        this.Y = j;
        this.Z = umVar;
        this.h0 = ta7Var;
        this.i0 = umVar2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        Object obj4 = this.i0;
        Object obj5 = this.h0;
        switch (b) {
            case 0:
                lj3 lj3Var = (lj3) obj5;
                sp1 sp1Var = (sp1) obj4;
                e85 e85Var = (e85) obj;
                x75 x75Var = (x75) obj2;
                qi1 qi1Var = (qi1) obj3;
                e85Var.getClass();
                x75Var.getClass();
                int width = ((ti) lj3Var).a.getWidth();
                int height = ((ti) lj3Var).a.getHeight();
                if (!((height >= 0) & (width >= 0))) {
                    iq3.a("width and height must be >= 0");
                }
                return e85Var.c0(qi1.h(qi1Var.a), qi1.g(qi1Var.a), he2.X, new h60((Object) x75Var.S(ri1.h(width, width, height, height)), (Object) sp1Var, this.Y, (Object) this.Z, (byte) 0));
            default:
                ta7 ta7Var = (ta7) obj5;
                um umVar = (um) obj4;
                qe0 qe0Var = (qe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                qe0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(qe0Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(1 & iIntValue, (iIntValue & 19) != 18)) {
                    float f = ((d72) bd1.L0(new d72((qe0Var.c() * 0.58f) + 0.0f), new d72((qe0Var.d() * 0.66f) + 0.0f))).X;
                    float fD = (qe0Var.d() * 0.66f) + 0.0f;
                    float fC = (qe0Var.c() * 0.5f) + 0.0f;
                    ll5 ll5VarB = qe0Var.b();
                    boolean zD = b33Var.d(fD) | b33Var.d(fC) | b33Var.d(f);
                    long j = this.Y;
                    boolean zF = zD | b33Var.f(j);
                    um umVar2 = this.Z;
                    boolean zI = zF | b33Var.i(umVar2);
                    Object objP = b33Var.P();
                    zh0 zh0Var = kf1.a;
                    if (zI || objP == zh0Var) {
                        t73 t73Var = new t73(fD, fC, f, j, umVar2);
                        b33Var.k0(t73Var);
                        objP = t73Var;
                    }
                    d6.j(b33Var, y06.L(ll5VarB, (h13) objP));
                    float f2 = (f * 1.12f) + 0.0f;
                    t87 t87Var = ta7Var.d;
                    float f3 = (f2 / 2.0f) + 0.0f;
                    ll5 ll5VarJ0 = rr5.j0(il5.b, (fD - f3) + 0.0f, (fC - f3) + 0.0f, 0.0f, 0.0f, 12);
                    boolean zI2 = b33Var.i(umVar);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new l60(umVar, (byte) 9);
                        b33Var.k0(objP2);
                    }
                    s38.R(t87Var, f2, yd5.C(ll5VarJ0, new o82(objP2, 0.85f, (byte) 3)), b33Var, 0, 0);
                } else {
                    b33Var.V();
                }
                return dj9.a;
        }
    }

    public /* synthetic */ d60(lj3 lj3Var, sp1 sp1Var, long j, um umVar) {
        this.h0 = lj3Var;
        this.i0 = sp1Var;
        this.Y = j;
        this.Z = umVar;
    }
}

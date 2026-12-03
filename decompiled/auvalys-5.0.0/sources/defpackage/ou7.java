package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ou7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ou7(byte b) {
        this.a = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nu7 a(kv7 kv7Var) {
        fu7 fu7VarW0;
        fu7 fu7VarW02;
        boolean z;
        byte b = this.a;
        vp1 vp1Var = vp1.X;
        boolean z2 = false;
        switch (b) {
            case 0:
                return new nu7(kv7Var.k().a(kv7Var.k().c), kv7Var.i().a(kv7Var.i().d), kv7Var.j() == vp1Var);
            case 1:
                return y12.E(kv7Var, s57.t0);
            case 2:
                return y12.E(kv7Var, s57.s0);
            default:
                nu7 nu7VarE = kv7Var.e();
                if (nu7VarE == null) {
                    return y12.E(kv7Var, s57.t0);
                }
                fu7 fu7Var = nu7VarE.b;
                fu7 fu7Var2 = nu7VarE.a;
                if (kv7Var.a()) {
                    fu7VarW02 = y12.w0(kv7Var, kv7Var.k(), fu7Var2);
                    fu7VarW0 = fu7Var;
                    fu7Var = fu7Var2;
                    fu7Var2 = fu7VarW02;
                } else {
                    fu7VarW0 = y12.w0(kv7Var, kv7Var.i(), fu7Var);
                    fu7VarW02 = fu7VarW0;
                }
                if (tt3.o0(fu7VarW02, fu7Var)) {
                    return nu7VarE;
                }
                nu7 nu7Var = new nu7(fu7Var2, fu7VarW0, kv7Var.j() == vp1Var || (kv7Var.j() == vp1.Z && fu7Var2.b > fu7VarW0.b));
                fu7 fu7Var3 = nu7Var.a;
                long j = fu7Var3.c;
                fu7 fu7Var4 = nu7Var.b;
                if (j == fu7Var4.c) {
                    z = fu7Var3.b == fu7Var4.b;
                } else {
                    boolean z3 = nu7Var.c;
                    if ((z3 ? fu7Var3 : fu7Var4).b == 0) {
                        if (kv7Var.f().f.a.a.Y.length() == (z3 ? fu7Var4 : fu7Var3).b) {
                            vc7 vc7Var = new vc7();
                            vc7Var.X = true;
                            kv7Var.g(new k72(vc7Var, (byte) 3));
                            z = vc7Var.X;
                        }
                    }
                }
                if (z) {
                    String str = kv7Var.b().f.a.a.Y;
                    if (kv7Var.c() <= 1 && kv7Var.e() != null && str.length() != 0) {
                        zt7 zt7VarB = kv7Var.b();
                        String str2 = zt7VarB.f.a.a.Y;
                        int i = zt7VarB.c;
                        int length = str2.length();
                        if (i == 0) {
                            int iF = c0a.f(0, str2);
                            return kv7Var.a() ? nu7.a(nu7Var, y12.M(fu7Var3, zt7VarB, iF), null, true, 2) : nu7.a(nu7Var, null, y12.M(fu7Var4, zt7VarB, iF), false, 1);
                        }
                        if (i == length) {
                            int iG = c0a.g(length, str2);
                            return kv7Var.a() ? nu7.a(nu7Var, y12.M(fu7Var3, zt7VarB, iG), null, false, 2) : nu7.a(nu7Var, null, y12.M(fu7Var4, zt7VarB, iG), true, 1);
                        }
                        nu7 nu7VarE2 = kv7Var.e();
                        if (nu7VarE2 != null && nu7VarE2.c) {
                            z2 = true;
                        }
                        int iG2 = kv7Var.a() ^ z2 ? c0a.g(i, str2) : c0a.f(i, str2);
                        return kv7Var.a() ? nu7.a(nu7Var, y12.M(fu7Var3, zt7VarB, iG2), null, z2, 2) : nu7.a(nu7Var, null, y12.M(fu7Var4, zt7VarB, iG2), z2, 1);
                    }
                }
                return nu7Var;
        }
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class i11 implements m33 {
    public static final i11 a;
    private static final tx7 descriptor;

    static {
        i11 i11Var = new i11();
        a = i11Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.chord.ChordStore.StoredEdit", i11Var, 3);
        tm6Var.l("start", false);
        tm6Var.l("end", false);
        tm6Var.l("chord", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        int i = 0;
        long jD = 0;
        long jD2 = 0;
        String strJ = null;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                jD = rf1VarS.D(tx7Var, 0);
                i |= 1;
            } else if (iF == 1) {
                jD2 = rf1VarS.D(tx7Var, 1);
                i |= 2;
            } else {
                if (iF != 2) {
                    qi0.j(iF);
                    return null;
                }
                strJ = rf1VarS.j(tx7Var, 2);
                i |= 4;
            }
        }
        rf1VarS.m(tx7Var);
        return new k11(jD, i, strJ, jD2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        k11 k11Var = (k11) obj;
        k11Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        long j = k11Var.a;
        String str = k11Var.c;
        ep8VarA.p(tx7Var, 0, j);
        ep8VarA.p(tx7Var, 1, k11Var.b);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str, "")) {
            ep8VarA.w(tx7Var, 2, str);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        qy4 qy4Var = qy4.a;
        return new w44[]{qy4Var, qy4Var, np8.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}

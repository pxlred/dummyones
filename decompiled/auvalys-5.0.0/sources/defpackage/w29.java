package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w29 implements m33 {
    public static final w29 a;
    private static final tx7 descriptor;

    static {
        w29 w29Var = new w29();
        a = w29Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.temu.TemuStore.UploadState", w29Var, 2);
        tm6Var.l("at", true);
        tm6Var.l("hash", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        long jD = 0;
        boolean z = true;
        int i = 0;
        String strJ = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                jD = rf1VarS.D(tx7Var, 0);
                i |= 1;
            } else {
                if (iF != 1) {
                    qi0.j(iF);
                    return null;
                }
                strJ = rf1VarS.j(tx7Var, 1);
                i |= 2;
            }
        }
        rf1VarS.m(tx7Var);
        return new y29(jD, i, strJ);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        y29 y29Var = (y29) obj;
        y29Var.getClass();
        String str = y29Var.b;
        long j = y29Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 0, j);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str, "")) {
            ep8VarA.w(tx7Var, 1, str);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{qy4.a, np8.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}

package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mh2 implements m33 {
    public static final mh2 a;
    private static final tx7 descriptor;

    static {
        mh2 mh2Var = new mh2();
        a = mh2Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.sound.eq.EqUserPreset", mh2Var, 3);
        tm6Var.l("name", false);
        tm6Var.l("gains", false);
        tm6Var.l("createdAt", false);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = oh2.d;
        int i = 0;
        String strJ = null;
        List list = null;
        long jD = 0;
        boolean z = true;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            if (iF == -1) {
                z = false;
            } else if (iF == 0) {
                strJ = rf1VarS.j(tx7Var, 0);
                i |= 1;
            } else if (iF == 1) {
                list = (List) rf1VarS.p(tx7Var, 1, (w44) g84VarArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iF != 2) {
                    qi0.j(iF);
                    return null;
                }
                jD = rf1VarS.D(tx7Var, 2);
                i |= 4;
            }
        }
        rf1VarS.m(tx7Var);
        return new oh2(i, strJ, list, jD);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        oh2 oh2Var = (oh2) obj;
        oh2Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = oh2.d;
        ep8VarA.w(tx7Var, 0, oh2Var.a);
        ep8VarA.s(tx7Var, 1, (w44) g84VarArr[1].getValue(), oh2Var.b);
        ep8VarA.p(tx7Var, 2, oh2Var.c);
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        return new w44[]{np8.a, oh2.d[1].getValue(), qy4.a};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}

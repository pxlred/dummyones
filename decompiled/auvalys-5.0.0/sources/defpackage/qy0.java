package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qy0 implements m33 {
    public static final qy0 a;
    private static final tx7 descriptor;

    static {
        qy0 qy0Var = new qy0();
        a = qy0Var;
        tm6 tm6Var = new tm6("com.auvalys.engine.chord.ChordAnalysis.Stored", qy0Var, 10);
        tm6Var.l("v", false);
        tm6Var.l("dur", false);
        tm6Var.l("key", true);
        tm6Var.l("keyStarts", true);
        tm6Var.l("keys", true);
        tm6Var.l("tuning", true);
        tm6Var.l("bpm", true);
        tm6Var.l("starts", true);
        tm6Var.l("ends", true);
        tm6Var.l("chords", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = sy0.k;
        long jD = 0;
        double dA = 0.0d;
        boolean z = true;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        int i = 0;
        int iQ = 0;
        int iQ2 = 0;
        int iQ3 = 0;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iQ = rf1VarS.q(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    jD = rf1VarS.D(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    iQ2 = rf1VarS.q(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    list = (List) rf1VarS.p(tx7Var, 3, (w44) g84VarArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    list3 = (List) rf1VarS.p(tx7Var, 4, (w44) g84VarArr[4].getValue(), list3);
                    i |= 16;
                    break;
                case 5:
                    iQ3 = rf1VarS.q(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    dA = rf1VarS.A(tx7Var, 6);
                    i |= 64;
                    break;
                case 7:
                    list4 = (List) rf1VarS.p(tx7Var, 7, (w44) g84VarArr[7].getValue(), list4);
                    i |= 128;
                    break;
                case 8:
                    list5 = (List) rf1VarS.p(tx7Var, 8, (w44) g84VarArr[8].getValue(), list5);
                    i |= 256;
                    break;
                case 9:
                    list2 = (List) rf1VarS.p(tx7Var, 9, (w44) g84VarArr[9].getValue(), list2);
                    i |= 512;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new sy0(i, iQ, jD, iQ2, list, list3, iQ3, dA, list4, list5, list2);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        sy0 sy0Var = (sy0) obj;
        sy0Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = sy0.k;
        int i = sy0Var.a;
        List list = sy0Var.j;
        List list2 = sy0Var.i;
        List list3 = sy0Var.h;
        double d = sy0Var.g;
        int i2 = sy0Var.f;
        List list4 = sy0Var.e;
        List list5 = sy0Var.d;
        int i3 = sy0Var.c;
        ep8VarA.n(0, i, tx7Var);
        ep8VarA.p(tx7Var, 1, sy0Var.b);
        if (ep8VarA.y(tx7Var) || i3 != -1) {
            ep8VarA.n(2, i3, tx7Var);
        }
        boolean zY = ep8VarA.y(tx7Var);
        ge2 ge2Var = ge2.X;
        if (zY || !tt3.o0(list5, ge2Var)) {
            ep8VarA.s(tx7Var, 3, (w44) g84VarArr[3].getValue(), list5);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list4, ge2Var)) {
            ep8VarA.s(tx7Var, 4, (w44) g84VarArr[4].getValue(), list4);
        }
        if (ep8VarA.y(tx7Var) || i2 != 0) {
            ep8VarA.n(5, i2, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || Double.compare(d, 0.0d) != 0) {
            ep8VarA.g(tx7Var, 6, d);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list3, ge2Var)) {
            ep8VarA.s(tx7Var, 7, (w44) g84VarArr[7].getValue(), list3);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list2, ge2Var)) {
            ep8VarA.s(tx7Var, 8, (w44) g84VarArr[8].getValue(), list2);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2Var)) {
            ep8VarA.s(tx7Var, 9, (w44) g84VarArr[9].getValue(), list);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = sy0.k;
        ss3 ss3Var = ss3.a;
        return new w44[]{ss3Var, qy4.a, ss3Var, g84VarArr[3].getValue(), g84VarArr[4].getValue(), ss3Var, h52.a, g84VarArr[7].getValue(), g84VarArr[8].getValue(), g84VarArr[9].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}

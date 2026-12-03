package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vp9 implements m33 {
    public static final vp9 a;
    private static final tx7 descriptor;

    static {
        vp9 vp9Var = new vp9();
        a = vp9Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.poster.cutout.VideoCutMeta", vp9Var, 13);
        tm6Var.l("version", true);
        tm6Var.l("uri", false);
        tm6Var.l("startMs", false);
        tm6Var.l("lengthMs", false);
        tm6Var.l("fadeMs", false);
        tm6Var.l("frames", false);
        tm6Var.l("maskW", false);
        tm6Var.l("maskH", false);
        tm6Var.l("previewW", false);
        tm6Var.l("previewH", false);
        tm6Var.l("videoW", false);
        tm6Var.l("videoH", false);
        tm6Var.l("quality", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = xp9.n;
        Object obj = null;
        int i = 0;
        int iQ = 0;
        int iQ2 = 0;
        int iQ3 = 0;
        int iQ4 = 0;
        int iQ5 = 0;
        int iQ6 = 0;
        int iQ7 = 0;
        int iQ8 = 0;
        String strJ = null;
        long jD = 0;
        long jD2 = 0;
        long jD3 = 0;
        boolean z = true;
        br1 br1Var = null;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iQ = rf1VarS.q(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strJ = rf1VarS.j(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    jD = rf1VarS.D(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    jD2 = rf1VarS.D(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    jD3 = rf1VarS.D(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    iQ2 = rf1VarS.q(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    iQ3 = rf1VarS.q(tx7Var, 6);
                    i |= 64;
                    break;
                case 7:
                    iQ4 = rf1VarS.q(tx7Var, 7);
                    i |= 128;
                    break;
                case 8:
                    iQ5 = rf1VarS.q(tx7Var, 8);
                    i |= 256;
                    break;
                case 9:
                    iQ6 = rf1VarS.q(tx7Var, 9);
                    i |= 512;
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    iQ7 = rf1VarS.q(tx7Var, 10);
                    i |= 1024;
                    break;
                case DictionaryEntry.READING /* 11 */:
                    iQ8 = rf1VarS.q(tx7Var, 11);
                    i |= 2048;
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    br1Var = (br1) rf1VarS.p(tx7Var, 12, (w44) g84VarArr[12].getValue(), br1Var);
                    i |= 4096;
                    break;
                default:
                    qi0.j(iF);
                    return obj;
            }
            obj = null;
        }
        rf1VarS.m(tx7Var);
        return new xp9(i, iQ, strJ, jD, jD2, jD3, iQ2, iQ3, iQ4, iQ5, iQ6, iQ7, iQ8, br1Var);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        xp9 xp9Var = (xp9) obj;
        xp9Var.getClass();
        int i = xp9Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = xp9.n;
        if (ep8VarA.y(tx7Var) || i != 1) {
            ep8VarA.n(0, i, tx7Var);
        }
        String str = xp9Var.b;
        br1 br1Var = xp9Var.m;
        ep8VarA.w(tx7Var, 1, str);
        ep8VarA.p(tx7Var, 2, xp9Var.c);
        ep8VarA.p(tx7Var, 3, xp9Var.d);
        ep8VarA.p(tx7Var, 4, xp9Var.e);
        ep8VarA.n(5, xp9Var.f, tx7Var);
        ep8VarA.n(6, xp9Var.g, tx7Var);
        ep8VarA.n(7, xp9Var.h, tx7Var);
        ep8VarA.n(8, xp9Var.i, tx7Var);
        ep8VarA.n(9, xp9Var.j, tx7Var);
        ep8VarA.n(10, xp9Var.k, tx7Var);
        ep8VarA.n(11, xp9Var.l, tx7Var);
        if (ep8VarA.y(tx7Var) || br1Var != br1.X) {
            ep8VarA.s(tx7Var, 12, (w44) g84VarArr[12].getValue(), br1Var);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = xp9.n;
        ss3 ss3Var = ss3.a;
        qy4 qy4Var = qy4.a;
        return new w44[]{ss3Var, np8.a, qy4Var, qy4Var, qy4Var, ss3Var, ss3Var, ss3Var, ss3Var, ss3Var, ss3Var, ss3Var, g84VarArr[12].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}

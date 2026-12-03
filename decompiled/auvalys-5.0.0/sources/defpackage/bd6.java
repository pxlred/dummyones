package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bd6 implements m33 {
    public static final bd6 a;
    private static final tx7 descriptor;

    static {
        bd6 bd6Var = new bd6();
        a = bd6Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.poster.PhotoState", bd6Var, 11);
        tm6Var.l("zoom", true);
        tm6Var.l("panX", true);
        tm6Var.l("panY", true);
        tm6Var.l("rotation", true);
        tm6Var.l("mirror", true);
        tm6Var.l("dim", true);
        tm6Var.l("blur", true);
        tm6Var.l("cardLight", true);
        tm6Var.l("lightColor", true);
        tm6Var.l("moves", true);
        tm6Var.l("enhance", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = dd6.l;
        float fE = 0.0f;
        float fE2 = 0.0f;
        float fE3 = 0.0f;
        float fE4 = 0.0f;
        float fE5 = 0.0f;
        float fE6 = 0.0f;
        boolean z = true;
        hf2 hf2Var = null;
        pi4 pi4Var = null;
        int i = 0;
        int iQ = 0;
        boolean zY = false;
        boolean zY2 = false;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    fE = rf1VarS.e(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    fE2 = rf1VarS.e(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    fE3 = rf1VarS.e(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    iQ = rf1VarS.q(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    zY = rf1VarS.y(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    fE4 = rf1VarS.e(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    fE5 = rf1VarS.e(tx7Var, 6);
                    i |= 64;
                    break;
                case 7:
                    fE6 = rf1VarS.e(tx7Var, 7);
                    i |= 128;
                    break;
                case 8:
                    pi4Var = (pi4) rf1VarS.p(tx7Var, 8, (w44) g84VarArr[8].getValue(), pi4Var);
                    i |= 256;
                    break;
                case 9:
                    zY2 = rf1VarS.y(tx7Var, 9);
                    i |= 512;
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    hf2Var = (hf2) rf1VarS.p(tx7Var, 10, (w44) g84VarArr[10].getValue(), hf2Var);
                    i |= 1024;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new dd6(i, fE, fE2, fE3, iQ, zY, fE4, fE5, fE6, pi4Var, zY2, hf2Var);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        dd6 dd6Var = (dd6) obj;
        dd6Var.getClass();
        hf2 hf2Var = dd6Var.k;
        boolean z = dd6Var.j;
        pi4 pi4Var = dd6Var.i;
        float f = dd6Var.h;
        float f2 = dd6Var.g;
        float f3 = dd6Var.f;
        boolean z2 = dd6Var.e;
        int i = dd6Var.d;
        float f4 = dd6Var.c;
        float f5 = dd6Var.b;
        float f6 = dd6Var.a;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = dd6.l;
        if (ep8VarA.y(tx7Var) || Float.compare(f6, 1.0f) != 0) {
            ep8VarA.j(tx7Var, 0, f6);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f5, 0.0f) != 0) {
            ep8VarA.j(tx7Var, 1, f5);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f4, 0.0f) != 0) {
            ep8VarA.j(tx7Var, 2, f4);
        }
        if (ep8VarA.y(tx7Var) || i != 0) {
            ep8VarA.n(3, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || z2) {
            ep8VarA.c(tx7Var, 4, z2);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f3, 0.12f) != 0) {
            ep8VarA.j(tx7Var, 5, f3);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f2, 0.0f) != 0) {
            ep8VarA.j(tx7Var, 6, f2);
        }
        if (ep8VarA.y(tx7Var) || Float.compare(f, 0.35f) != 0) {
            ep8VarA.j(tx7Var, 7, f);
        }
        if (ep8VarA.y(tx7Var) || pi4Var != pi4.Z) {
            ep8VarA.s(tx7Var, 8, (w44) g84VarArr[8].getValue(), pi4Var);
        }
        if (ep8VarA.y(tx7Var) || !z) {
            ep8VarA.c(tx7Var, 9, z);
        }
        if (ep8VarA.y(tx7Var) || hf2Var != hf2.Y) {
            ep8VarA.s(tx7Var, 10, (w44) g84VarArr[10].getValue(), hf2Var);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = dd6.l;
        fs2 fs2Var = fs2.a;
        ld0 ld0Var = ld0.a;
        return new w44[]{fs2Var, fs2Var, fs2Var, ss3.a, ld0Var, fs2Var, fs2Var, fs2Var, g84VarArr[8].getValue(), ld0Var, g84VarArr[10].getValue()};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}

package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hs4 implements m33 {
    public static final hs4 a;
    private static final tx7 descriptor;

    static {
        hs4 hs4Var = new hs4();
        a = hs4Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.live.LiveRoomInfo", hs4Var, 11);
        tm6Var.l("id", false);
        tm6Var.l("code", true);
        tm6Var.l("name", true);
        tm6Var.l("host", true);
        tm6Var.l("public", true);
        tm6Var.l("control", true);
        tm6Var.l("suggest", true);
        tm6Var.l("createdAt", true);
        tm6Var.l("members", true);
        tm6Var.l("play", true);
        tm6Var.l("suggestions", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = js4.l;
        long jD = 0;
        w24 w24Var = null;
        boolean z = true;
        List list = null;
        iq4 iq4Var = null;
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        String strJ4 = null;
        boolean zY = false;
        String strJ5 = null;
        boolean zY2 = false;
        while (z) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strJ = rf1VarS.j(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strJ2 = rf1VarS.j(tx7Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strJ3 = rf1VarS.j(tx7Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strJ4 = rf1VarS.j(tx7Var, 3);
                    i |= 8;
                    break;
                case 4:
                    zY = rf1VarS.y(tx7Var, 4);
                    i |= 16;
                    break;
                case 5:
                    strJ5 = rf1VarS.j(tx7Var, 5);
                    i |= 32;
                    break;
                case 6:
                    zY2 = rf1VarS.y(tx7Var, 6);
                    i |= 64;
                    break;
                case 7:
                    jD = rf1VarS.D(tx7Var, 7);
                    i |= 128;
                    break;
                case 8:
                    list = (List) rf1VarS.p(tx7Var, 8, (w44) g84VarArr[8].getValue(), list);
                    i |= 256;
                    break;
                case 9:
                    iq4Var = (iq4) rf1VarS.w(tx7Var, 9, gq4.a, iq4Var);
                    i |= 512;
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    w24Var = (w24) rf1VarS.w(tx7Var, 10, z24.a, w24Var);
                    i |= 1024;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new js4(i, strJ, strJ2, strJ3, strJ4, zY, strJ5, zY2, jD, list, iq4Var, w24Var);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        js4 js4Var = (js4) obj;
        js4Var.getClass();
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = js4.l;
        String str = js4Var.a;
        w24 w24Var = js4Var.k;
        iq4 iq4Var = js4Var.j;
        List list = js4Var.i;
        long j = js4Var.h;
        boolean z = js4Var.g;
        String str2 = js4Var.f;
        boolean z2 = js4Var.e;
        String str3 = js4Var.d;
        String str4 = js4Var.c;
        String str5 = js4Var.b;
        ep8VarA.w(tx7Var, 0, str);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str5, "")) {
            ep8VarA.w(tx7Var, 1, str5);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str4, "")) {
            ep8VarA.w(tx7Var, 2, str4);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str3, "")) {
            ep8VarA.w(tx7Var, 3, str3);
        }
        if (ep8VarA.y(tx7Var) || z2) {
            ep8VarA.c(tx7Var, 4, z2);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(str2, "host")) {
            ep8VarA.w(tx7Var, 5, str2);
        }
        if (ep8VarA.y(tx7Var) || !z) {
            ep8VarA.c(tx7Var, 6, z);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 7, j);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2.X)) {
            ep8VarA.s(tx7Var, 8, (w44) g84VarArr[8].getValue(), list);
        }
        if (ep8VarA.y(tx7Var) || iq4Var != null) {
            ep8VarA.r(tx7Var, 9, gq4.a, iq4Var);
        }
        if (ep8VarA.y(tx7Var) || w24Var != null) {
            ep8VarA.r(tx7Var, 10, z24.a, w24Var);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = js4.l;
        np8 np8Var = np8.a;
        ld0 ld0Var = ld0.a;
        return new w44[]{np8Var, np8Var, np8Var, np8Var, ld0Var, np8Var, ld0Var, qy4.a, g84VarArr[8].getValue(), y76.F(gq4.a), y76.F(z24.a)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}

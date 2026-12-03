package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xn7 implements m33 {
    public static final xn7 a;
    private static final tx7 descriptor;

    static {
        xn7 xn7Var = new xn7();
        a = xn7Var;
        tm6 tm6Var = new tm6("com.auvalys.music.playback.SavedItem", xn7Var, 14);
        tm6Var.l("id", false);
        tm6Var.l("title", false);
        tm6Var.l("artist", true);
        tm6Var.l("album", true);
        tm6Var.l("artwork", true);
        tm6Var.l("durationSec", true);
        tm6Var.l("artistIds", true);
        tm6Var.l("artistNames", true);
        tm6Var.l("albumId", true);
        tm6Var.l("explicit", true);
        tm6Var.l("video", true);
        tm6Var.l("episode", true);
        tm6Var.l("localUri", true);
        tm6Var.l("origin", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        boolean z;
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        String str = null;
        String str2 = null;
        boolean z2 = true;
        String str3 = null;
        int i = 0;
        String strJ = null;
        String strJ2 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        int iQ = 0;
        String str7 = null;
        String str8 = null;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        while (z2) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    z2 = false;
                    continue;
                case 0:
                    z = z2;
                    strJ = rf1VarS.j(tx7Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strJ2 = rf1VarS.j(tx7Var, 1);
                    i |= 2;
                    continue;
                case 2:
                    z = z2;
                    str4 = (String) rf1VarS.w(tx7Var, 2, np8.a, str4);
                    i |= 4;
                    break;
                case 3:
                    z = z2;
                    str5 = (String) rf1VarS.w(tx7Var, 3, np8.a, str5);
                    i |= 8;
                    break;
                case 4:
                    z = z2;
                    str6 = (String) rf1VarS.w(tx7Var, 4, np8.a, str6);
                    i |= 16;
                    break;
                case 5:
                    iQ = rf1VarS.q(tx7Var, 5);
                    i |= 32;
                    continue;
                case 6:
                    z = z2;
                    str7 = (String) rf1VarS.w(tx7Var, 6, np8.a, str7);
                    i |= 64;
                    break;
                case 7:
                    z = z2;
                    str8 = (String) rf1VarS.w(tx7Var, 7, np8.a, str8);
                    i |= 128;
                    break;
                case 8:
                    z = z2;
                    str3 = (String) rf1VarS.w(tx7Var, 8, np8.a, str3);
                    i |= 256;
                    break;
                case 9:
                    zY = rf1VarS.y(tx7Var, 9);
                    i |= 512;
                    continue;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    zY2 = rf1VarS.y(tx7Var, 10);
                    i |= 1024;
                    continue;
                case DictionaryEntry.READING /* 11 */:
                    zY3 = rf1VarS.y(tx7Var, 11);
                    i |= 2048;
                    continue;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    z = z2;
                    str2 = (String) rf1VarS.w(tx7Var, 12, np8.a, str2);
                    i |= 4096;
                    break;
                case 13:
                    z = z2;
                    str = (String) rf1VarS.w(tx7Var, 13, np8.a, str);
                    i |= 8192;
                    break;
                default:
                    qi0.j(iF);
                    return null;
            }
            z2 = z;
        }
        rf1VarS.m(tx7Var);
        return new zn7(i, strJ, strJ2, str4, str5, str6, iQ, str7, str8, str3, zY, zY2, zY3, str2, str);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        zn7 zn7Var = (zn7) obj;
        zn7Var.getClass();
        String str = zn7Var.n;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str2 = zn7Var.a;
        String str3 = zn7Var.m;
        boolean z = zn7Var.l;
        boolean z2 = zn7Var.k;
        boolean z3 = zn7Var.j;
        String str4 = zn7Var.i;
        String str5 = zn7Var.h;
        String str6 = zn7Var.g;
        int i = zn7Var.f;
        String str7 = zn7Var.e;
        String str8 = zn7Var.d;
        String str9 = zn7Var.c;
        ep8VarA.w(tx7Var, 0, str2);
        ep8VarA.w(tx7Var, 1, zn7Var.b);
        if (ep8VarA.y(tx7Var) || str9 != null) {
            ep8VarA.r(tx7Var, 2, np8.a, str9);
        }
        if (ep8VarA.y(tx7Var) || str8 != null) {
            ep8VarA.r(tx7Var, 3, np8.a, str8);
        }
        if (ep8VarA.y(tx7Var) || str7 != null) {
            ep8VarA.r(tx7Var, 4, np8.a, str7);
        }
        if (ep8VarA.y(tx7Var) || i != 0) {
            ep8VarA.n(5, i, tx7Var);
        }
        if (ep8VarA.y(tx7Var) || str6 != null) {
            ep8VarA.r(tx7Var, 6, np8.a, str6);
        }
        if (ep8VarA.y(tx7Var) || str5 != null) {
            ep8VarA.r(tx7Var, 7, np8.a, str5);
        }
        if (ep8VarA.y(tx7Var) || str4 != null) {
            ep8VarA.r(tx7Var, 8, np8.a, str4);
        }
        if (ep8VarA.y(tx7Var) || z3) {
            ep8VarA.c(tx7Var, 9, z3);
        }
        if (ep8VarA.y(tx7Var) || z2) {
            ep8VarA.c(tx7Var, 10, z2);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 11, z);
        }
        if (ep8VarA.y(tx7Var) || str3 != null) {
            ep8VarA.r(tx7Var, 12, np8.a, str3);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 13, np8.a, str);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        w44 w44VarF = y76.F(np8Var);
        w44 w44VarF2 = y76.F(np8Var);
        w44 w44VarF3 = y76.F(np8Var);
        w44 w44VarF4 = y76.F(np8Var);
        w44 w44VarF5 = y76.F(np8Var);
        w44 w44VarF6 = y76.F(np8Var);
        w44 w44VarF7 = y76.F(np8Var);
        w44 w44VarF8 = y76.F(np8Var);
        ld0 ld0Var = ld0.a;
        return new w44[]{np8Var, np8Var, w44VarF, w44VarF2, w44VarF3, ss3.a, w44VarF4, w44VarF5, w44VarF6, ld0Var, ld0Var, ld0Var, w44VarF7, w44VarF8};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}

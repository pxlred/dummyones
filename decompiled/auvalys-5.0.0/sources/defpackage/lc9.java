package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lc9 implements m33 {
    public static final lc9 a;
    private static final tx7 descriptor;

    static {
        lc9 lc9Var = new lc9();
        a = lc9Var;
        tm6 tm6Var = new tm6("com.auvalys.engine.model.Track", lc9Var, 17);
        tm6Var.l("videoId", false);
        tm6Var.l("title", false);
        tm6Var.l("artists", true);
        tm6Var.l("album", true);
        tm6Var.l("durationSec", true);
        tm6Var.l("thumbnails", true);
        tm6Var.l("explicit", true);
        tm6Var.l("isVideo", true);
        tm6Var.l("setVideoId", true);
        tm6Var.l("plays", true);
        tm6Var.l("isEpisode", true);
        tm6Var.l("published", true);
        tm6Var.l("description", true);
        tm6Var.l("libraryAddToken", true);
        tm6Var.l("libraryRemoveToken", true);
        tm6Var.l("historyRemoveToken", true);
        tm6Var.l("uploadEntityId", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        List list;
        boolean z;
        int i;
        String str;
        boolean z2;
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        g84[] g84VarArr = oc9.r;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        int i2 = 0;
        String str8 = null;
        String str9 = null;
        List list2 = null;
        ad adVar = null;
        Integer num = null;
        List list3 = null;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        boolean z3 = true;
        String strJ = null;
        String strJ2 = null;
        while (z3) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    str = str2;
                    z2 = zY;
                    z3 = false;
                    zY = z2;
                    str2 = str;
                case 0:
                    str = str2;
                    z2 = zY;
                    strJ = rf1VarS.j(tx7Var, 0);
                    i2 |= 1;
                    list2 = list2;
                    zY = z2;
                    str2 = str;
                case 1:
                    str = str2;
                    strJ2 = rf1VarS.j(tx7Var, 1);
                    i2 |= 2;
                    list2 = list2;
                    str2 = str;
                case 2:
                    z2 = zY;
                    str = str2;
                    list2 = (List) rf1VarS.p(tx7Var, 2, (w44) g84VarArr[2].getValue(), list2);
                    i2 |= 4;
                    zY = z2;
                    str2 = str;
                case 3:
                    list = list2;
                    z = zY;
                    adVar = (ad) rf1VarS.w(tx7Var, 3, yc.a, adVar);
                    i2 |= 8;
                    zY = z;
                    list2 = list;
                case 4:
                    list = list2;
                    z = zY;
                    num = (Integer) rf1VarS.w(tx7Var, 4, ss3.a, num);
                    i2 |= 16;
                    zY = z;
                    list2 = list;
                case 5:
                    list = list2;
                    z = zY;
                    list3 = (List) rf1VarS.p(tx7Var, 5, (w44) g84VarArr[5].getValue(), list3);
                    i2 |= 32;
                    zY = z;
                    list2 = list;
                case 6:
                    list = list2;
                    zY = rf1VarS.y(tx7Var, 6);
                    i2 |= 64;
                    list2 = list;
                case 7:
                    list = list2;
                    zY2 = rf1VarS.y(tx7Var, 7);
                    i2 |= 128;
                    list2 = list;
                case 8:
                    list = list2;
                    z = zY;
                    str7 = (String) rf1VarS.w(tx7Var, 8, np8.a, str7);
                    i2 |= 256;
                    zY = z;
                    list2 = list;
                case 9:
                    list = list2;
                    z = zY;
                    str5 = (String) rf1VarS.w(tx7Var, 9, np8.a, str5);
                    i2 |= 512;
                    zY = z;
                    list2 = list;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    list = list2;
                    zY3 = rf1VarS.y(tx7Var, 10);
                    i2 |= 1024;
                    list2 = list;
                case DictionaryEntry.READING /* 11 */:
                    list = list2;
                    z = zY;
                    str4 = (String) rf1VarS.w(tx7Var, 11, np8.a, str4);
                    i2 |= 2048;
                    zY = z;
                    list2 = list;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    list = list2;
                    z = zY;
                    str3 = (String) rf1VarS.w(tx7Var, 12, np8.a, str3);
                    i2 |= 4096;
                    zY = z;
                    list2 = list;
                case 13:
                    list = list2;
                    z = zY;
                    str2 = (String) rf1VarS.w(tx7Var, 13, np8.a, str2);
                    i2 |= 8192;
                    zY = z;
                    list2 = list;
                case 14:
                    list = list2;
                    z = zY;
                    str6 = (String) rf1VarS.w(tx7Var, 14, np8.a, str6);
                    i2 |= 16384;
                    zY = z;
                    list2 = list;
                case 15:
                    list = list2;
                    z = zY;
                    str8 = (String) rf1VarS.w(tx7Var, 15, np8.a, str8);
                    i = 32768;
                    i2 |= i;
                    zY = z;
                    list2 = list;
                case 16:
                    z = zY;
                    list = list2;
                    str9 = (String) rf1VarS.w(tx7Var, 16, np8.a, str9);
                    i = 65536;
                    i2 |= i;
                    zY = z;
                    list2 = list;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        String str10 = str2;
        rf1VarS.m(tx7Var);
        return new oc9(i2, strJ, strJ2, list2, adVar, num, list3, zY, zY2, str7, str5, zY3, str4, str3, str10, str6, str8, str9);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        oc9 oc9Var = (oc9) obj;
        oc9Var.getClass();
        String str = oc9Var.q;
        String str2 = oc9Var.p;
        String str3 = oc9Var.o;
        String str4 = oc9Var.n;
        String str5 = oc9Var.m;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        g84[] g84VarArr = oc9.r;
        String str6 = oc9Var.a;
        String str7 = oc9Var.l;
        boolean z = oc9Var.k;
        String str8 = oc9Var.j;
        String str9 = oc9Var.i;
        boolean z2 = oc9Var.h;
        boolean z3 = oc9Var.g;
        List list = oc9Var.f;
        Integer num = oc9Var.e;
        ad adVar = oc9Var.d;
        List list2 = oc9Var.c;
        ep8VarA.w(tx7Var, 0, str6);
        ep8VarA.w(tx7Var, 1, oc9Var.b);
        boolean zY = ep8VarA.y(tx7Var);
        ge2 ge2Var = ge2.X;
        if (zY || !tt3.o0(list2, ge2Var)) {
            ep8VarA.s(tx7Var, 2, (w44) g84VarArr[2].getValue(), list2);
        }
        if (ep8VarA.y(tx7Var) || adVar != null) {
            ep8VarA.r(tx7Var, 3, yc.a, adVar);
        }
        if (ep8VarA.y(tx7Var) || num != null) {
            ep8VarA.r(tx7Var, 4, ss3.a, num);
        }
        if (ep8VarA.y(tx7Var) || !tt3.o0(list, ge2Var)) {
            ep8VarA.s(tx7Var, 5, (w44) g84VarArr[5].getValue(), list);
        }
        if (ep8VarA.y(tx7Var) || z3) {
            ep8VarA.c(tx7Var, 6, z3);
        }
        if (ep8VarA.y(tx7Var) || z2) {
            ep8VarA.c(tx7Var, 7, z2);
        }
        if (ep8VarA.y(tx7Var) || str9 != null) {
            ep8VarA.r(tx7Var, 8, np8.a, str9);
        }
        if (ep8VarA.y(tx7Var) || str8 != null) {
            ep8VarA.r(tx7Var, 9, np8.a, str8);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 10, z);
        }
        if (ep8VarA.y(tx7Var) || str7 != null) {
            ep8VarA.r(tx7Var, 11, np8.a, str7);
        }
        if (ep8VarA.y(tx7Var) || str5 != null) {
            ep8VarA.r(tx7Var, 12, np8.a, str5);
        }
        if (ep8VarA.y(tx7Var) || str4 != null) {
            ep8VarA.r(tx7Var, 13, np8.a, str4);
        }
        if (ep8VarA.y(tx7Var) || str3 != null) {
            ep8VarA.r(tx7Var, 14, np8.a, str3);
        }
        if (ep8VarA.y(tx7Var) || str2 != null) {
            ep8VarA.r(tx7Var, 15, np8.a, str2);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 16, np8.a, str);
        }
        ep8VarA.x(tx7Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m33
    public final w44[] c() {
        g84[] g84VarArr = oc9.r;
        np8 np8Var = np8.a;
        ld0 ld0Var = ld0.a;
        return new w44[]{np8Var, np8Var, g84VarArr[2].getValue(), y76.F(yc.a), y76.F(ss3.a), g84VarArr[5].getValue(), ld0Var, ld0Var, y76.F(np8Var), y76.F(np8Var), ld0Var, y76.F(np8Var), y76.F(np8Var), y76.F(np8Var), y76.F(np8Var), y76.F(np8Var), y76.F(np8Var)};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}

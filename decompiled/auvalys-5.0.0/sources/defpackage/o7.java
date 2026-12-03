package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o7 implements m33 {
    public static final o7 a;
    private static final tx7 descriptor;

    static {
        o7 o7Var = new o7();
        a = o7Var;
        tm6 tm6Var = new tm6("com.auvalys.music.feature.account.auvalys.AccountState", o7Var, 17);
        tm6Var.l("userId", false);
        tm6Var.l("name", true);
        tm6Var.l("email", true);
        tm6Var.l("picture", true);
        tm6Var.l("signedInAt", true);
        tm6Var.l("decided", true);
        tm6Var.l("lastUploadAt", true);
        tm6Var.l("lastBackupAt", true);
        tm6Var.l("lastBackupId", true);
        tm6Var.l("lastHash", true);
        tm6Var.l("base", true);
        tm6Var.l("failedAt", true);
        tm6Var.l("quietUntil", true);
        tm6Var.l("usernameNextAt", true);
        tm6Var.l("statsSentAt", true);
        tm6Var.l("statsHash", true);
        tm6Var.l("statsShared", true);
        descriptor = tm6Var;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        String str;
        boolean z;
        int i;
        boolean z2;
        tx7 tx7Var = descriptor;
        rf1 rf1VarS = pt1Var.s(tx7Var);
        long jD = 0;
        long jD2 = 0;
        long jD3 = 0;
        long jD4 = 0;
        long jD5 = 0;
        long jD6 = 0;
        long jD7 = 0;
        Boolean bool = null;
        String str2 = null;
        m51 m51Var = null;
        boolean z3 = true;
        String str3 = null;
        String str4 = null;
        int i2 = 0;
        String strJ = null;
        String strJ2 = null;
        String str5 = null;
        String str6 = null;
        boolean zY = false;
        while (z3) {
            int iF = rf1VarS.f(tx7Var);
            switch (iF) {
                case -1:
                    str = strJ;
                    z3 = false;
                    strJ = str;
                case 0:
                    z2 = z3;
                    i2 |= 1;
                    strJ = rf1VarS.j(tx7Var, 0);
                    z3 = z2;
                case 1:
                    z2 = z3;
                    strJ2 = rf1VarS.j(tx7Var, 1);
                    i2 |= 2;
                    z3 = z2;
                case 2:
                    z = z3;
                    str = strJ;
                    str5 = (String) rf1VarS.w(tx7Var, 2, np8.a, str5);
                    i2 |= 4;
                    z3 = z;
                    strJ = str;
                case 3:
                    z = z3;
                    str = strJ;
                    str6 = (String) rf1VarS.w(tx7Var, 3, np8.a, str6);
                    i2 |= 8;
                    z3 = z;
                    strJ = str;
                case 4:
                    z2 = z3;
                    jD = rf1VarS.D(tx7Var, 4);
                    i2 |= 16;
                    z3 = z2;
                case 5:
                    z2 = z3;
                    zY = rf1VarS.y(tx7Var, 5);
                    i2 |= 32;
                    z3 = z2;
                case 6:
                    z2 = z3;
                    jD2 = rf1VarS.D(tx7Var, 6);
                    i2 |= 64;
                    z3 = z2;
                case 7:
                    z2 = z3;
                    jD3 = rf1VarS.D(tx7Var, 7);
                    i2 |= 128;
                    z3 = z2;
                case 8:
                    z = z3;
                    str = strJ;
                    str3 = (String) rf1VarS.w(tx7Var, 8, np8.a, str3);
                    i2 |= 256;
                    z3 = z;
                    strJ = str;
                case 9:
                    z = z3;
                    str = strJ;
                    str4 = (String) rf1VarS.w(tx7Var, 9, np8.a, str4);
                    i2 |= 512;
                    z3 = z;
                    strJ = str;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    z = z3;
                    str = strJ;
                    m51Var = (m51) rf1VarS.w(tx7Var, 10, k51.a, m51Var);
                    i2 |= 1024;
                    z3 = z;
                    strJ = str;
                case DictionaryEntry.READING /* 11 */:
                    z2 = z3;
                    jD4 = rf1VarS.D(tx7Var, 11);
                    i2 |= 2048;
                    z3 = z2;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    z2 = z3;
                    jD5 = rf1VarS.D(tx7Var, 12);
                    i2 |= 4096;
                    z3 = z2;
                case 13:
                    z2 = z3;
                    jD6 = rf1VarS.D(tx7Var, 13);
                    i2 |= 8192;
                    z3 = z2;
                case 14:
                    z2 = z3;
                    jD7 = rf1VarS.D(tx7Var, 14);
                    i2 |= 16384;
                    z3 = z2;
                case 15:
                    z = z3;
                    str = strJ;
                    str2 = (String) rf1VarS.w(tx7Var, 15, np8.a, str2);
                    i = 32768;
                    i2 |= i;
                    z3 = z;
                    strJ = str;
                case 16:
                    z = z3;
                    str = strJ;
                    bool = (Boolean) rf1VarS.w(tx7Var, 16, ld0.a, bool);
                    i = 65536;
                    i2 |= i;
                    z3 = z;
                    strJ = str;
                default:
                    qi0.j(iF);
                    return null;
            }
        }
        rf1VarS.m(tx7Var);
        return new q7(i2, strJ, strJ2, str5, str6, jD, zY, jD2, jD3, str3, str4, m51Var, jD4, jD5, jD6, jD7, str2, bool);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        q7 q7Var = (q7) obj;
        q7Var.getClass();
        Boolean bool = q7Var.q;
        String str = q7Var.p;
        long j = q7Var.o;
        long j2 = q7Var.n;
        long j3 = q7Var.m;
        long j4 = q7Var.l;
        tx7 tx7Var = descriptor;
        ep8 ep8VarA = ep8Var.a(tx7Var);
        String str2 = q7Var.a;
        m51 m51Var = q7Var.k;
        String str3 = q7Var.j;
        String str4 = q7Var.i;
        long j5 = q7Var.h;
        long j6 = q7Var.g;
        boolean z = q7Var.f;
        long j7 = q7Var.e;
        String str5 = q7Var.d;
        String str6 = q7Var.c;
        String str7 = q7Var.b;
        ep8VarA.w(tx7Var, 0, str2);
        if (ep8VarA.y(tx7Var) || !tt3.o0(str7, "")) {
            ep8VarA.w(tx7Var, 1, str7);
        }
        if (ep8VarA.y(tx7Var) || str6 != null) {
            ep8VarA.r(tx7Var, 2, np8.a, str6);
        }
        if (ep8VarA.y(tx7Var) || str5 != null) {
            ep8VarA.r(tx7Var, 3, np8.a, str5);
        }
        if (ep8VarA.y(tx7Var) || j7 != 0) {
            ep8VarA.p(tx7Var, 4, j7);
        }
        if (ep8VarA.y(tx7Var) || z) {
            ep8VarA.c(tx7Var, 5, z);
        }
        if (ep8VarA.y(tx7Var) || j6 != 0) {
            ep8VarA.p(tx7Var, 6, j6);
        }
        if (ep8VarA.y(tx7Var) || j5 != 0) {
            ep8VarA.p(tx7Var, 7, j5);
        }
        if (ep8VarA.y(tx7Var) || str4 != null) {
            ep8VarA.r(tx7Var, 8, np8.a, str4);
        }
        if (ep8VarA.y(tx7Var) || str3 != null) {
            ep8VarA.r(tx7Var, 9, np8.a, str3);
        }
        if (ep8VarA.y(tx7Var) || m51Var != null) {
            ep8VarA.r(tx7Var, 10, k51.a, m51Var);
        }
        if (ep8VarA.y(tx7Var) || j4 != 0) {
            ep8VarA.p(tx7Var, 11, j4);
        }
        if (ep8VarA.y(tx7Var) || j3 != 0) {
            ep8VarA.p(tx7Var, 12, j3);
        }
        if (ep8VarA.y(tx7Var) || j2 != 0) {
            ep8VarA.p(tx7Var, 13, j2);
        }
        if (ep8VarA.y(tx7Var) || j != 0) {
            ep8VarA.p(tx7Var, 14, j);
        }
        if (ep8VarA.y(tx7Var) || str != null) {
            ep8VarA.r(tx7Var, 15, np8.a, str);
        }
        if (ep8VarA.y(tx7Var) || bool != null) {
            ep8VarA.r(tx7Var, 16, ld0.a, bool);
        }
        ep8VarA.x(tx7Var);
    }

    @Override // defpackage.m33
    public final w44[] c() {
        np8 np8Var = np8.a;
        w44 w44VarF = y76.F(np8Var);
        w44 w44VarF2 = y76.F(np8Var);
        ld0 ld0Var = ld0.a;
        w44 w44VarF3 = y76.F(np8Var);
        w44 w44VarF4 = y76.F(np8Var);
        w44 w44VarF5 = y76.F(k51.a);
        w44 w44VarF6 = y76.F(np8Var);
        w44 w44VarF7 = y76.F(ld0Var);
        qy4 qy4Var = qy4.a;
        return new w44[]{np8Var, np8Var, w44VarF, w44VarF2, qy4Var, ld0Var, qy4Var, qy4Var, w44VarF3, w44VarF4, w44VarF5, qy4Var, qy4Var, qy4Var, qy4Var, w44VarF6, w44VarF7};
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return descriptor;
    }
}

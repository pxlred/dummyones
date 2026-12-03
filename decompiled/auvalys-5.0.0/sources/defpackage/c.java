package defpackage;

import java.io.EOFException;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class c {
    public static final ci0 a;
    public static final ci0 b;
    public static final ci0 c;
    public static final ci0 d;
    public static final ci0 e;

    static {
        ci0 ci0Var = ci0.h0;
        a = zh0.g("/");
        b = zh0.g("\\");
        c = zh0.g("/\\");
        d = zh0.g(".");
        e = zh0.g("..");
    }

    public static final v86 a(v86 v86Var, v86 v86Var2, boolean z) {
        v86Var2.getClass();
        if (c(v86Var2) != -1 || v86Var2.f() != null) {
            return v86Var2;
        }
        ci0 ci0VarB = b(v86Var);
        if (ci0VarB == null && (ci0VarB = b(v86Var2)) == null) {
            ci0VarB = f(v86.Y);
        }
        tf0 tf0Var = new tf0();
        tf0Var.h0(v86Var.X);
        if (tf0Var.Y > 0) {
            tf0Var.h0(ci0VarB);
        }
        tf0Var.h0(v86Var2.X);
        return d(tf0Var, z);
    }

    public static final ci0 b(v86 v86Var) {
        ci0 ci0Var = v86Var.X;
        ci0 ci0Var2 = a;
        if (ci0.g(ci0Var, ci0Var2) != -1) {
            return ci0Var2;
        }
        ci0 ci0Var3 = v86Var.X;
        ci0 ci0Var4 = b;
        if (ci0.g(ci0Var3, ci0Var4) != -1) {
            return ci0Var4;
        }
        return null;
    }

    public static final int c(v86 v86Var) {
        ci0 ci0Var = v86Var.X;
        if (ci0Var.d() != 0) {
            if (ci0Var.i(0) != 47) {
                if (ci0Var.i(0) == 92) {
                    if (ci0Var.d() > 2 && ci0Var.i(1) == 92) {
                        ci0 ci0Var2 = b;
                        ci0Var2.getClass();
                        int iF = ci0Var.f(2, ci0Var2.h());
                        return iF == -1 ? ci0Var.d() : iF;
                    }
                } else if (ci0Var.d() > 2 && ci0Var.i(1) == 58 && ci0Var.i(2) == 92) {
                    char cI = (char) ci0Var.i(0);
                    if ('a' <= cI && cI < '{') {
                        return 3;
                    }
                    if ('A' <= cI && cI < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0110 A[EDGE_INSN: B:98:0x0110->B:81:0x0110 BREAK  A[LOOP:1: B:53:0x00ab->B:112:0x00ab], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final v86 d(tf0 tf0Var, boolean z) throws EOFException {
        ci0 ci0Var;
        long j;
        char cP;
        boolean zL;
        ci0 ci0Var2;
        int size;
        int i;
        ci0 ci0VarM;
        tf0 tf0Var2 = new tf0();
        ci0 ci0VarE = null;
        int i2 = 0;
        while (true) {
            if (!tf0Var.y(0L, a)) {
                ci0Var = b;
                if (!tf0Var.y(0L, ci0Var)) {
                    break;
                }
            }
            byte b2 = tf0Var.readByte();
            if (ci0VarE == null) {
                ci0VarE = e(b2);
            }
            i2++;
        }
        boolean z2 = i2 >= 2 && tt3.o0(ci0VarE, ci0Var);
        ci0 ci0Var3 = c;
        if (z2) {
            ci0VarE.getClass();
            tf0Var2.h0(ci0VarE);
            tf0Var2.h0(ci0VarE);
        } else {
            if (i2 <= 0) {
                long jW = tf0Var.w(ci0Var3);
                if (ci0VarE == null) {
                    ci0VarE = jW == -1 ? f(v86.Y) : e(tf0Var.p(jW));
                }
                if (tt3.o0(ci0VarE, ci0Var) && tf0Var.Y >= 2) {
                    j = -1;
                    if (tf0Var.p(1L) == 58 && (('a' <= (cP = (char) tf0Var.p(0L)) && cP < '{') || ('A' <= cP && cP < '['))) {
                        if (jW == 2) {
                            tf0Var2.m0(tf0Var, 3L);
                        } else {
                            tf0Var2.m0(tf0Var, 2L);
                        }
                    }
                }
                boolean z3 = tf0Var2.Y <= 0;
                ArrayList arrayList = new ArrayList();
                while (true) {
                    zL = tf0Var.l();
                    ci0Var2 = d;
                    if (!zL) {
                        break;
                    }
                    long jW2 = tf0Var.w(ci0Var3);
                    if (jW2 == j) {
                        ci0VarM = tf0Var.m(tf0Var.Y);
                    } else {
                        ci0VarM = tf0Var.m(jW2);
                        tf0Var.readByte();
                    }
                    ci0 ci0Var4 = e;
                    if (tt3.o0(ci0VarM, ci0Var4)) {
                        if (!z3 || !arrayList.isEmpty()) {
                            if (!z || (!z3 && (arrayList.isEmpty() || tt3.o0(i81.R0(arrayList), ci0Var4)))) {
                                arrayList.add(ci0VarM);
                            } else if (!z2 || arrayList.size() != 1) {
                                n81.z0(arrayList);
                            }
                        }
                    } else if (!tt3.o0(ci0VarM, ci0Var2) && !tt3.o0(ci0VarM, ci0.h0)) {
                        arrayList.add(ci0VarM);
                    }
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    if (i > 0) {
                        tf0Var2.h0(ci0VarE);
                    }
                    tf0Var2.h0((ci0) arrayList.get(i));
                }
                if (tf0Var2.Y == 0) {
                    tf0Var2.h0(ci0Var2);
                }
                return new v86(tf0Var2.m(tf0Var2.Y));
            }
            ci0VarE.getClass();
            tf0Var2.h0(ci0VarE);
        }
        j = -1;
        if (tf0Var2.Y <= 0) {
        }
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            zL = tf0Var.l();
            ci0Var2 = d;
            if (!zL) {
            }
        }
        size = arrayList2.size();
        while (i < size) {
        }
        if (tf0Var2.Y == 0) {
        }
        return new v86(tf0Var2.m(tf0Var2.Y));
    }

    public static final ci0 e(byte b2) {
        if (b2 == 47) {
            return a;
        }
        if (b2 == 92) {
            return b;
        }
        qi0.n(u06.k(b2, "not a directory separator: "));
        return null;
    }

    public static final ci0 f(String str) {
        if (tt3.o0(str, "/")) {
            return a;
        }
        if (tt3.o0(str, "\\")) {
            return b;
        }
        qi0.n(u06.m("not a directory separator: ", str));
        return null;
    }
}

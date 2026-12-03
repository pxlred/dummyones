package defpackage;

import java.util.HashMap;
import java.util.Random;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mx1 {
    public static final bs1 h = new bs1((byte) 2);
    public static final Random i = new Random();
    public zc5 d;
    public String f;
    public final ka9 a = new ka9();
    public final ia9 b = new ia9();
    public final HashMap c = new HashMap();
    public la9 e = la9.a;
    public long g = -1;

    public final void a(lx1 lx1Var) {
        long j = lx1Var.c;
        if (j != -1 && lx1Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lx1 b(int i2, tf5 tf5Var) {
        long j;
        long j2;
        HashMap map = this.c;
        lx1 lx1Var = null;
        long j3 = Long.MAX_VALUE;
        for (lx1 lx1Var2 : map.values()) {
            long j4 = lx1Var2.c;
            tf5 tf5Var2 = lx1Var2.d;
            if (j4 == -1 && i2 == lx1Var2.b && tf5Var != null) {
                long j5 = tf5Var.d;
                mx1 mx1Var = lx1Var2.g;
                j = -1;
                lx1 lx1Var3 = (lx1) mx1Var.c.get(mx1Var.f);
                if (lx1Var3 != null) {
                    long j6 = lx1Var3.c;
                    if (j6 == -1) {
                        j6 = mx1Var.g + 1;
                    }
                    if (j5 >= j6) {
                        lx1Var2.c = j5;
                    }
                }
            } else {
                j = -1;
            }
            if (tf5Var != null) {
                long j7 = tf5Var.d;
                if (j7 != j) {
                    if (tf5Var2 == null) {
                        if (!tf5Var.b() && j7 == lx1Var2.c) {
                            j2 = lx1Var2.c;
                            if (j2 == j || j2 < j3) {
                                lx1Var = lx1Var2;
                                j3 = j2;
                            } else if (j2 == j3) {
                                String str = ao9.a;
                                if (lx1Var.d != null && tf5Var2 != null) {
                                    lx1Var = lx1Var2;
                                }
                            }
                        }
                    } else if (j7 == tf5Var2.d && tf5Var.b == tf5Var2.b && tf5Var.c == tf5Var2.c) {
                        j2 = lx1Var2.c;
                        if (j2 == j) {
                        }
                        lx1Var = lx1Var2;
                        j3 = j2;
                    }
                }
            }
            if (i2 == lx1Var2.b) {
                j2 = lx1Var2.c;
                if (j2 == j) {
                }
                lx1Var = lx1Var2;
                j3 = j2;
            }
        }
        if (lx1Var != null) {
            return lx1Var;
        }
        String str2 = (String) h.get();
        lx1 lx1Var4 = new lx1(this, str2, i2, tf5Var);
        map.put(str2, lx1Var4);
        return lx1Var4;
    }

    public final synchronized String c(la9 la9Var, tf5 tf5Var) {
        return b(la9Var.g(tf5Var.a, this.b).c, tf5Var).a;
    }

    public final void d(ye yeVar) {
        tf5 tf5Var;
        la9 la9Var = yeVar.b;
        int i2 = yeVar.c;
        tf5 tf5Var2 = yeVar.d;
        boolean zP = la9Var.p();
        String str = this.f;
        HashMap map = this.c;
        if (zP) {
            if (str != null) {
                lx1 lx1Var = (lx1) map.get(str);
                lx1Var.getClass();
                a(lx1Var);
                return;
            }
            return;
        }
        lx1 lx1Var2 = (lx1) map.get(str);
        this.f = b(i2, tf5Var2).a;
        e(yeVar);
        if (tf5Var2 != null) {
            long j = tf5Var2.d;
            if (tf5Var2.b()) {
                if (lx1Var2 != null && lx1Var2.c == j && (tf5Var = lx1Var2.d) != null && tf5Var.b == tf5Var2.b && tf5Var.c == tf5Var2.c) {
                    return;
                }
                b(i2, new tf5(j, tf5Var2.a));
                this.d.getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0014, B:11:0x001c, B:13:0x0028, B:16:0x002f, B:22:0x003a, B:24:0x0046, B:26:0x004c, B:32:0x0056, B:34:0x0062, B:35:0x0066, B:37:0x006b, B:39:0x0071, B:41:0x0088, B:42:0x00a5, B:44:0x00a9, B:45:0x00b0, B:47:0x00ba, B:49:0x00be), top: B:54:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void e(ye yeVar) {
        this.d.getClass();
        if (yeVar.b.p()) {
            return;
        }
        tf5 tf5Var = yeVar.d;
        if (tf5Var != null) {
            long j = tf5Var.d;
            if (j != -1) {
                lx1 lx1Var = (lx1) this.c.get(this.f);
                if (lx1Var != null) {
                    long j2 = lx1Var.c;
                    if (j2 == -1) {
                        j2 = this.g + 1;
                    }
                    if (j < j2) {
                        return;
                    }
                }
            }
            lx1 lx1Var2 = (lx1) this.c.get(this.f);
            if (lx1Var2 != null && lx1Var2.c == -1 && lx1Var2.b != yeVar.c) {
                return;
            }
        }
        lx1 lx1VarB = b(yeVar.c, yeVar.d);
        if (this.f == null) {
            this.f = lx1VarB.a;
        }
        tf5 tf5Var2 = yeVar.d;
        if (tf5Var2 != null && tf5Var2.b()) {
            tf5 tf5Var3 = yeVar.d;
            Object obj = tf5Var3.a;
            lx1 lx1VarB2 = b(yeVar.c, new tf5(tf5Var3.b, tf5Var3.d, obj));
            if (!lx1VarB2.e) {
                lx1VarB2.e = true;
                yeVar.b.g(yeVar.d.a, this.b);
                this.b.d(yeVar.d.b);
                String str = ao9.a;
                this.d.getClass();
            }
        }
        if (!lx1VarB.e) {
            lx1VarB.e = true;
            this.d.getClass();
        }
        if (lx1VarB.a.equals(this.f) && !lx1VarB.f) {
            lx1VarB.f = true;
            this.d.m(yeVar, lx1VarB.a);
        }
    }
}

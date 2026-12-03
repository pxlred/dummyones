package defpackage;

import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g8 {
    public static final g8 a = new g8();
    public static final or5 b = new or5();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final ConcurrentHashMap.KeySetView d = ConcurrentHashMap.newKeySet();

    public static void a(bq bqVar, boolean z) {
        bqVar.getClass();
        if (((wq3) bqVar.f.X).c() && c.compareAndSet(false, true)) {
            bqVar.e.c1(l7.e, Long.valueOf(System.currentTimeMillis()));
            rr5.Y(bqVar.b, null, null, new c8(bqVar, null, z), 3);
        }
    }

    public static void c(bq bqVar) {
        bqVar.getClass();
        aj0 aj0Var = bqVar.e;
        if (((wq3) bqVar.f.X).c() && ((Boolean) aj0Var.T0(l7.a)).booleanValue() && ((Boolean) xh1.b.getValue()).booleanValue() && System.currentTimeMillis() - ((Number) aj0Var.T0(l7.e)).longValue() >= 1800000) {
            a(bqVar, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [mr5] */
    /* JADX WARN: Type inference failed for: r1v5, types: [mr5] */
    /* JADX WARN: Type inference failed for: r1v7, types: [mr5] */
    /* JADX WARN: Type inference failed for: r1v9, types: [mr5] */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.concurrent.ConcurrentHashMap$KeySetView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bq bqVar, vu8 vu8Var, boolean z, fk1 fk1Var) throws Throwable {
        d8 d8Var;
        vu8 vu8Var2;
        bq bqVar2;
        boolean z2;
        or5 or5Var;
        jm1 jm1Var;
        boolean z3;
        g8 g8Var;
        String str;
        mr5 mr5Var;
        ?? r1 = z;
        if (fk1Var instanceof d8) {
            d8Var = (d8) fk1Var;
            int i = d8Var.o0;
            if ((i & Integer.MIN_VALUE) != 0) {
                d8Var.o0 = i - Integer.MIN_VALUE;
            } else {
                d8Var = new d8(this, fk1Var);
            }
        }
        Object obj = d8Var.m0;
        ?? r4 = d8Var.o0;
        ?? r8 = d;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        jm1 jm1Var2 = jm1.X;
        try {
            try {
                try {
                    if (r4 == 0) {
                        x32.R(obj);
                        if (((wq3) bqVar.f.X).c() && !c.get() && (r1 != 0 || ((Boolean) bqVar.e.T0(l7.a)).booleanValue())) {
                            String strM = u06.m("list:", vu8Var.name());
                            if (r8.add(strM)) {
                                or5 or5Var2 = b;
                                d8Var.h0 = bqVar;
                                vu8Var2 = vu8Var;
                                d8Var.i0 = vu8Var2;
                                d8Var.j0 = strM;
                                d8Var.k0 = or5Var2;
                                d8Var.l0 = r1;
                                d8Var.o0 = 1;
                                if (or5Var2.d(d8Var) == jm1Var2) {
                                    return jm1Var2;
                                }
                                bqVar2 = bqVar;
                                z2 = r1;
                                or5Var = or5Var2;
                                r4 = strM;
                            }
                        }
                        return dj9Var;
                    }
                    if (r4 != 1) {
                        if (r4 != 2) {
                            if (r4 != 3) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            r1 = d8Var.k0;
                            str = d8Var.j0;
                            try {
                                x32.R(obj);
                                mr5Var = r1;
                                mr5Var.j(null);
                                r8.remove(str);
                                return dj9Var;
                            } catch (Throwable th) {
                                th = th;
                                r1.j(null);
                                throw th;
                            }
                        }
                        z3 = d8Var.l0;
                        mr5 mr5Var2 = d8Var.k0;
                        String str2 = d8Var.j0;
                        bq bqVar3 = d8Var.h0;
                        x32.R(obj);
                        bqVar2 = bqVar3;
                        jm1Var = jm1Var2;
                        r1 = mr5Var2;
                        r4 = str2;
                        g8Var = a;
                        d8Var.h0 = null;
                        d8Var.i0 = null;
                        d8Var.j0 = r4;
                        d8Var.k0 = r1;
                        d8Var.l0 = z3;
                        d8Var.o0 = 3;
                        if (g8Var.d(bqVar2, d8Var) != jm1Var) {
                            return jm1Var;
                        }
                        str = r4;
                        mr5Var = r1;
                        mr5Var.j(null);
                        r8.remove(str);
                        return dj9Var;
                    }
                    boolean z4 = d8Var.l0;
                    ?? r12 = d8Var.k0;
                    String str3 = d8Var.j0;
                    vu8 vu8Var3 = d8Var.i0;
                    bq bqVar4 = d8Var.h0;
                    x32.R(obj);
                    z2 = z4;
                    bqVar2 = bqVar4;
                    vu8Var2 = vu8Var3;
                    or5Var = r12;
                    r4 = str3;
                    rw8 rw8Var = rw8.a;
                    d8Var.h0 = bqVar2;
                    d8Var.i0 = null;
                    d8Var.j0 = r4;
                    d8Var.k0 = or5Var;
                    d8Var.l0 = z2;
                    d8Var.o0 = 2;
                    jm1Var = jm1Var2;
                    Object objK = rw8Var.k(vu8Var2.name(), new q2a((Object) vu8Var2, (Object) bqVar2, z2, ek1Var, (byte) 4), d8Var);
                    if (objK != jm1Var) {
                        objK = dj9Var;
                    }
                    if (objK == jm1Var) {
                        return jm1Var;
                    }
                    z3 = z2;
                    r1 = or5Var;
                    r4 = r4;
                    g8Var = a;
                    d8Var.h0 = null;
                    d8Var.i0 = null;
                    d8Var.j0 = r4;
                    d8Var.k0 = r1;
                    d8Var.l0 = z3;
                    d8Var.o0 = 3;
                    if (g8Var.d(bqVar2, d8Var) != jm1Var) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                r4 = d8Var;
                r8.remove(r4);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            r8.remove(r4);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ef, code lost:
    
        if (r7 != r5) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0092 A[Catch: all -> 0x0031, PHI: r8
      0x0092: PHI (r8v7 f6) = (r8v5 f6), (r8v8 f6) binds: [B:42:0x008e, B:26:0x004a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002c, B:17:0x0036, B:62:0x00d9, B:20:0x003d, B:56:0x00c2, B:23:0x0044, B:50:0x00a9, B:26:0x004a, B:44:0x0092, B:29:0x0050, B:38:0x0078, B:32:0x0057), top: B:74:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a9 A[Catch: all -> 0x0031, PHI: r8
      0x00a9: PHI (r8v9 f6) = (r8v7 f6), (r8v10 f6) binds: [B:48:0x00a6, B:23:0x0044] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002c, B:17:0x0036, B:62:0x00d9, B:20:0x003d, B:56:0x00c2, B:23:0x0044, B:50:0x00a9, B:26:0x004a, B:44:0x0092, B:29:0x0050, B:38:0x0078, B:32:0x0057), top: B:74:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c2 A[Catch: all -> 0x0031, PHI: r8
      0x00c2: PHI (r8v11 f6) = (r8v9 f6), (r8v12 f6) binds: [B:54:0x00bf, B:20:0x003d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002c, B:17:0x0036, B:62:0x00d9, B:20:0x003d, B:56:0x00c2, B:23:0x0044, B:50:0x00a9, B:26:0x004a, B:44:0x0092, B:29:0x0050, B:38:0x0078, B:32:0x0057), top: B:74:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d9 A[Catch: all -> 0x0031, PHI: r8
      0x00d9: PHI (r8v13 f6) = (r8v11 f6), (r8v15 f6) binds: [B:60:0x00d6, B:17:0x0036] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002c, B:17:0x0036, B:62:0x00d9, B:20:0x003d, B:56:0x00c2, B:23:0x0044, B:50:0x00a9, B:26:0x004a, B:44:0x0092, B:29:0x0050, B:38:0x0078, B:32:0x0057), top: B:74:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(bq bqVar, fk1 fk1Var) {
        e8 e8Var;
        Object tg7Var;
        f6 f6VarC;
        Object objV;
        Object objV2;
        Object objV3;
        Object objV4;
        Object objV5;
        if (fk1Var instanceof e8) {
            e8Var = (e8) fk1Var;
            int i = e8Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                e8Var.k0 = i - Integer.MIN_VALUE;
            } else {
                e8Var = new e8(this, fk1Var);
            }
        }
        Object obj = e8Var.i0;
        int i2 = e8Var.k0;
        byte b2 = 1;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        switch (i2) {
            case 0:
                x32.R(obj);
                f6VarC = bqVar.a().C();
                e8Var.h0 = f6VarC;
                e8Var.k0 = 1;
                Object objV6 = sd0.V(e8Var, new i3((byte) 23), f6VarC.a, false, true);
                if (objV6 != jm1Var) {
                    objV6 = dj9Var;
                }
                if (objV6 != jm1Var) {
                    e8Var.h0 = f6VarC;
                    e8Var.k0 = 2;
                    objV = sd0.V(e8Var, new i3((byte) 29), f6VarC.a, false, true);
                    if (objV == jm1Var) {
                        objV = dj9Var;
                    }
                    if (objV == jm1Var) {
                        e8Var.h0 = f6VarC;
                        e8Var.k0 = 3;
                        objV2 = sd0.V(e8Var, new a6((byte) 3), f6VarC.a, false, true);
                        if (objV2 == jm1Var) {
                            objV2 = dj9Var;
                        }
                        if (objV2 == jm1Var) {
                            e8Var.h0 = f6VarC;
                            e8Var.k0 = 4;
                            objV3 = sd0.V(e8Var, new i3((byte) 25), f6VarC.a, false, true);
                            if (objV3 == jm1Var) {
                                objV3 = dj9Var;
                            }
                            if (objV3 == jm1Var) {
                                e8Var.h0 = f6VarC;
                                e8Var.k0 = 5;
                                objV4 = sd0.V(e8Var, new a6(b2), f6VarC.a, false, true);
                                if (objV4 == jm1Var) {
                                    objV4 = dj9Var;
                                }
                                if (objV4 == jm1Var) {
                                    e8Var.h0 = null;
                                    e8Var.k0 = 6;
                                    objV5 = sd0.V(e8Var, new i3((byte) 17), f6VarC.a, false, true);
                                    if (objV5 != jm1Var) {
                                        objV5 = dj9Var;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                return jm1Var;
            case 1:
                f6VarC = e8Var.h0;
                x32.R(obj);
                e8Var.h0 = f6VarC;
                e8Var.k0 = 2;
                objV = sd0.V(e8Var, new i3((byte) 29), f6VarC.a, false, true);
                if (objV == jm1Var) {
                }
                if (objV == jm1Var) {
                }
                return jm1Var;
            case 2:
                f6VarC = e8Var.h0;
                x32.R(obj);
                e8Var.h0 = f6VarC;
                e8Var.k0 = 3;
                objV2 = sd0.V(e8Var, new a6((byte) 3), f6VarC.a, false, true);
                if (objV2 == jm1Var) {
                }
                if (objV2 == jm1Var) {
                }
                return jm1Var;
            case 3:
                f6VarC = e8Var.h0;
                x32.R(obj);
                e8Var.h0 = f6VarC;
                e8Var.k0 = 4;
                objV3 = sd0.V(e8Var, new i3((byte) 25), f6VarC.a, false, true);
                if (objV3 == jm1Var) {
                }
                if (objV3 == jm1Var) {
                }
                return jm1Var;
            case 4:
                f6VarC = e8Var.h0;
                x32.R(obj);
                e8Var.h0 = f6VarC;
                e8Var.k0 = 5;
                objV4 = sd0.V(e8Var, new a6(b2), f6VarC.a, false, true);
                if (objV4 == jm1Var) {
                }
                if (objV4 == jm1Var) {
                }
                return jm1Var;
            case 5:
                f6VarC = e8Var.h0;
                x32.R(obj);
                e8Var.h0 = null;
                e8Var.k0 = 6;
                objV5 = sd0.V(e8Var, new i3((byte) 17), f6VarC.a, false, true);
                if (objV5 != jm1Var) {
                }
                break;
            case 6:
                x32.R(obj);
                tg7Var = dj9Var;
                Throwable thA = ug7.a(tg7Var);
                if (thA != null) {
                    Log.w("Auvalys", "library columns not updated", thA);
                }
                return dj9Var;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ca, code lost:
    
        if (r10.d(r13, r0) != r7) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [bq] */
    /* JADX WARN: Type inference failed for: r11v1, types: [mr5] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v9, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bq bqVar, String str, fk1 fk1Var) throws Throwable {
        f8 f8Var;
        String strM;
        String str2;
        Throwable th;
        or5 or5Var;
        bq bqVar2;
        Object objK;
        bq bqVar3;
        mr5 mr5Var;
        String str3;
        if (fk1Var instanceof f8) {
            f8Var = (f8) fk1Var;
            int i = f8Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                f8Var.n0 = i - Integer.MIN_VALUE;
            } else {
                f8Var = new f8(this, fk1Var);
            }
        }
        Object obj = f8Var.l0;
        int i2 = f8Var.n0;
        byte b2 = 2;
        ConcurrentHashMap.KeySetView keySetView = d;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(obj);
                if (((wq3) bqVar.f.X).c() && !c.get()) {
                    strM = u06.m("playlist:", str);
                    if (keySetView.add(strM)) {
                        try {
                            or5Var = b;
                            f8Var.h0 = bqVar;
                            f8Var.i0 = str;
                            f8Var.j0 = strM;
                            f8Var.k0 = or5Var;
                            f8Var.n0 = 1;
                            bqVar2 = bqVar;
                            if (or5Var.d(f8Var) != jm1Var) {
                                rw8 rw8Var = rw8.a;
                                f8Var.h0 = bqVar2;
                                f8Var.i0 = null;
                                f8Var.j0 = strM;
                                f8Var.k0 = or5Var;
                                f8Var.n0 = 2;
                                objK = rw8Var.k("playlist", new f62(bqVar2, str, ek1Var, b2), f8Var);
                                if (objK != jm1Var) {
                                }
                                if (objK != jm1Var) {
                                }
                            }
                            return jm1Var;
                        } catch (Throwable th2) {
                            str2 = strM;
                            th = th2;
                            keySetView.remove(str2);
                            throw th;
                        }
                    }
                }
                return dj9Var;
            }
            if (i2 == 1) {
                ?? r11 = f8Var.k0;
                str2 = f8Var.j0;
                String str4 = f8Var.i0;
                bq bqVar4 = f8Var.h0;
                try {
                    x32.R(obj);
                    strM = str2;
                    str = str4;
                    or5Var = r11;
                    bqVar2 = bqVar4;
                    try {
                        rw8 rw8Var2 = rw8.a;
                        f8Var.h0 = bqVar2;
                        f8Var.i0 = null;
                        f8Var.j0 = strM;
                        f8Var.k0 = or5Var;
                        f8Var.n0 = 2;
                        objK = rw8Var2.k("playlist", new f62(bqVar2, str, ek1Var, b2), f8Var);
                        if (objK != jm1Var) {
                            objK = dj9Var;
                        }
                        if (objK != jm1Var) {
                            or5 or5Var2 = or5Var;
                            bqVar3 = bqVar2;
                            mr5Var = or5Var2;
                            str3 = strM;
                            g8 g8Var = a;
                            f8Var.h0 = null;
                            f8Var.i0 = null;
                            f8Var.j0 = str3;
                            f8Var.k0 = mr5Var;
                            f8Var.n0 = 3;
                        }
                        return jm1Var;
                    } catch (Throwable th3) {
                        th = th3;
                        bqVar = or5Var;
                        bqVar.j(null);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    keySetView.remove(str2);
                    throw th;
                }
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5Var = f8Var.k0;
                str3 = f8Var.j0;
                x32.R(obj);
                mr5Var.j(null);
                keySetView.remove(str3);
                return dj9Var;
            }
            mr5Var = f8Var.k0;
            str3 = f8Var.j0;
            bqVar3 = f8Var.h0;
            x32.R(obj);
            g8 g8Var2 = a;
            f8Var.h0 = null;
            f8Var.i0 = null;
            f8Var.j0 = str3;
            f8Var.k0 = mr5Var;
            f8Var.n0 = 3;
        } catch (Throwable th5) {
            th = th5;
        }
    }
}

package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x51 {
    public static final x51 a = new x51();
    public static final e86 b = n62.N(q51.a);
    public static final e86 c = n62.N(Boolean.FALSE);
    public static yi8 d;
    public static volatile long e;

    public static void a(bq bqVar, boolean z) {
        bqVar.getClass();
        t51 t51VarF = f();
        r51 r51Var = t51VarF instanceof r51 ? (r51) t51VarF : null;
        if (r51Var == null) {
            return;
        }
        i(new s51(rj5.X, 0.0f));
        ck1 ck1Var = bqVar.b;
        px1 px1Var = w32.a;
        d = rr5.Y(ck1Var, mw1.Z, null, new ld(bqVar, z, r51Var, null), 2);
    }

    public static void b(bq bqVar) {
        bqVar.getClass();
        yi8 yi8Var = d;
        if (yi8Var != null && yi8Var.d()) {
            h(false);
            return;
        }
        h(true);
        d = rr5.Y(bqVar.b, null, null, new i6(bqVar, null, (byte) 10), 3);
    }

    public static t51 f() {
        return (t51) b.getValue();
    }

    public static void g() {
        yi8 yi8Var = d;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        i(q51.a);
        h(false);
    }

    public static void h(boolean z) {
        c.setValue(Boolean.valueOf(z));
    }

    public static void i(t51 t51Var) {
        b.setValue(t51Var);
    }

    public static void j(bq bqVar) {
        b8 b8Var = b8.a;
        q7 q7Var = (q7) b8.d.getValue();
        if (q7Var != null && !q7Var.f && b8.f() && tt3.o0(f(), q51.a)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - e < 600000) {
                return;
            }
            e = jCurrentTimeMillis;
            b(bqVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (defpackage.y12.V(r5, r8, r0) == r4) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v2, types: [int, short] */
    /* JADX WARN: Type inference failed for: r8v3, types: [int, short] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(long j, fk1 fk1Var) {
        u51 u51Var;
        if (fk1Var instanceof u51) {
            u51Var = (u51) fk1Var;
            int i = u51Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                u51Var.k0 = i - Integer.MIN_VALUE;
            } else {
                u51Var = new u51(this, fk1Var);
            }
        }
        Object obj = u51Var.i0;
        int i2 = u51Var.k0;
        ek1 ek1Var = null;
        int i3 = 2;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            b7 b7Var = new b7(i3, ek1Var, (byte) 5);
            u51Var.h0 = (int) j;
            u51Var.k0 = 1;
            if (c0a.x(j, b7Var, u51Var) != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = u51Var.h0;
        x32.R(obj);
        m6 m6VarO = m52.O(new gs0((byte) 21));
        i9 i9Var = new i9(i3, ek1Var, (byte) 4);
        u51Var.h0 = (int) j;
        u51Var.k0 = 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f9 A[Catch: Exception -> 0x0251, g6 -> 0x0256, CancellationException -> 0x0357, TRY_LEAVE, TryCatch #0 {g6 -> 0x0256, blocks: (B:108:0x01ec, B:109:0x01ee, B:110:0x01f5, B:112:0x01f9, B:113:0x020e, B:116:0x0217), top: B:203:0x01ec }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0262 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0294 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02a2 A[Catch: Exception -> 0x00e7, g6 -> 0x00eb, CancellationException -> 0x0357, TryCatch #1 {CancellationException -> 0x0357, blocks: (B:13:0x0037, B:145:0x0286, B:21:0x0058, B:122:0x0230, B:141:0x0266, B:147:0x028a, B:151:0x0298, B:30:0x007a, B:108:0x01ec, B:109:0x01ee, B:110:0x01f5, B:112:0x01f9, B:113:0x020e, B:116:0x0217, B:118:0x0221, B:37:0x0097, B:99:0x01b1, B:101:0x01b5, B:104:0x01bb, B:153:0x029d, B:155:0x02a2, B:159:0x02ad, B:160:0x02b9, B:44:0x00b1, B:95:0x018c, B:47:0x00c1, B:91:0x0167, B:54:0x00d4, B:79:0x012f, B:80:0x0140, B:57:0x00de, B:72:0x010e, B:74:0x0119, B:87:0x014b, B:65:0x00f5, B:66:0x00f7, B:68:0x00fd), top: B:205:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0119 A[Catch: Exception -> 0x0144, g6 -> 0x0149, CancellationException -> 0x0357, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0357, blocks: (B:13:0x0037, B:145:0x0286, B:21:0x0058, B:122:0x0230, B:141:0x0266, B:147:0x028a, B:151:0x0298, B:30:0x007a, B:108:0x01ec, B:109:0x01ee, B:110:0x01f5, B:112:0x01f9, B:113:0x020e, B:116:0x0217, B:118:0x0221, B:37:0x0097, B:99:0x01b1, B:101:0x01b5, B:104:0x01bb, B:153:0x029d, B:155:0x02a2, B:159:0x02ad, B:160:0x02b9, B:44:0x00b1, B:95:0x018c, B:47:0x00c1, B:91:0x0167, B:54:0x00d4, B:79:0x012f, B:80:0x0140, B:57:0x00de, B:72:0x010e, B:74:0x0119, B:87:0x014b, B:65:0x00f5, B:66:0x00f7, B:68:0x00fd), top: B:205:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012f A[Catch: Exception -> 0x003c, g6 -> 0x003f, CancellationException -> 0x0357, TRY_ENTER, TryCatch #1 {CancellationException -> 0x0357, blocks: (B:13:0x0037, B:145:0x0286, B:21:0x0058, B:122:0x0230, B:141:0x0266, B:147:0x028a, B:151:0x0298, B:30:0x007a, B:108:0x01ec, B:109:0x01ee, B:110:0x01f5, B:112:0x01f9, B:113:0x020e, B:116:0x0217, B:118:0x0221, B:37:0x0097, B:99:0x01b1, B:101:0x01b5, B:104:0x01bb, B:153:0x029d, B:155:0x02a2, B:159:0x02ad, B:160:0x02b9, B:44:0x00b1, B:95:0x018c, B:47:0x00c1, B:91:0x0167, B:54:0x00d4, B:79:0x012f, B:80:0x0140, B:57:0x00de, B:72:0x010e, B:74:0x0119, B:87:0x014b, B:65:0x00f5, B:66:0x00f7, B:68:0x00fd), top: B:205:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014b A[Catch: Exception -> 0x0144, g6 -> 0x0149, CancellationException -> 0x0357, TRY_ENTER, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0357, blocks: (B:13:0x0037, B:145:0x0286, B:21:0x0058, B:122:0x0230, B:141:0x0266, B:147:0x028a, B:151:0x0298, B:30:0x007a, B:108:0x01ec, B:109:0x01ee, B:110:0x01f5, B:112:0x01f9, B:113:0x020e, B:116:0x0217, B:118:0x0221, B:37:0x0097, B:99:0x01b1, B:101:0x01b5, B:104:0x01bb, B:153:0x029d, B:155:0x02a2, B:159:0x02ad, B:160:0x02b9, B:44:0x00b1, B:95:0x018c, B:47:0x00c1, B:91:0x0167, B:54:0x00d4, B:79:0x012f, B:80:0x0140, B:57:0x00de, B:72:0x010e, B:74:0x0119, B:87:0x014b, B:65:0x00f5, B:66:0x00f7, B:68:0x00fd), top: B:205:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ac  */
    /* JADX WARN: Type inference failed for: r10v0, types: [b8] */
    /* JADX WARN: Type inference failed for: r10v3, types: [s5] */
    /* JADX WARN: Type inference failed for: r18v0, types: [x51] */
    /* JADX WARN: Type inference failed for: r1v0, types: [bq] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2, types: [ek1, fk1, v51] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v1, types: [s5] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [t80] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v59 */
    /* JADX WARN: Type inference failed for: r8v60 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(bq bqVar, boolean z, fk1 fk1Var) {
        ?? v51Var;
        boolean z2;
        boolean z3;
        Context context;
        boolean z4;
        Context context2;
        int i;
        int i2;
        boolean z5;
        ?? r7;
        Object objA;
        Context context3;
        boolean z6;
        bq bqVar2;
        t80 t80Var;
        byte b2;
        bq bqVar3;
        boolean z7;
        Context context4;
        boolean z8;
        ?? file;
        ?? r10;
        bq bqVar4;
        ?? r8;
        boolean z9;
        Object objX0;
        t80 t80Var2;
        ?? r82;
        boolean z10;
        i51 i51Var;
        s61 s61Var;
        Object objV;
        File file2;
        ?? r83;
        i51 i51Var2;
        boolean z11;
        boolean zB;
        String str;
        byte b3;
        Object objX02;
        boolean z12;
        File file3;
        t80 t80Var3;
        boolean z13;
        t80 t80Var4;
        byte b4;
        boolean z14;
        boolean z15;
        t80 t80Var5;
        ?? r1 = bqVar;
        dj9 dj9Var = dj9.a;
        q51 q51Var = q51.a;
        if (fk1Var instanceof v51) {
            v51 v51Var2 = (v51) fk1Var;
            int i3 = v51Var2.r0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                v51Var2.r0 = i3 - Integer.MIN_VALUE;
                v51Var = v51Var2;
            } else {
                v51Var = new v51(this, fk1Var);
            }
        }
        Object obj = v51Var.p0;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        try {
            try {
                try {
                } catch (CancellationException e2) {
                    throw e2;
                }
            } catch (g6 e3) {
                e = e3;
                z2 = r1;
            } catch (Exception e4) {
                e = e4;
            }
        } catch (g6 e5) {
            e = e5;
        } catch (Exception e6) {
            e = e6;
        }
        switch (v51Var.r0) {
            case 0:
                x32.R(obj);
                Context context5 = r1.a;
                try {
                    try {
                        r7 = s5.a;
                        try {
                            v51Var.h0 = r1;
                            v51Var.i0 = context5;
                            z5 = z;
                        } catch (g6 e7) {
                            e = e7;
                            z5 = z;
                        }
                    } catch (g6 e8) {
                        e = e8;
                        z4 = z;
                        i = R.string.account_auvalys_restore_broken;
                        context2 = context5;
                        if (z4) {
                        }
                        i(q51Var);
                        return dj9Var;
                    }
                } catch (Exception e9) {
                    e = e9;
                    z5 = z;
                }
                try {
                    v51Var.n0 = z5;
                    v51Var.r0 = 1;
                    objA = r7.a(r1, v51Var);
                } catch (g6 e10) {
                    e = e10;
                    context = context5;
                    z3 = z5;
                    i = R.string.account_auvalys_restore_broken;
                    context2 = context;
                    z4 = z3;
                    if (z4) {
                    }
                    i(q51Var);
                    return dj9Var;
                } catch (Exception e11) {
                    e = e11;
                    v51Var = context5;
                    z14 = z5;
                    r1 = z14;
                    Log.w("AuvalysRestore", "checking the backup failed: ".concat(e.getClass().getSimpleName()));
                    if (r1 != 0) {
                    }
                    i(q51Var);
                    return dj9Var;
                }
                if (objA != jm1Var) {
                    context3 = context5;
                    obj = objA;
                    bqVar2 = r1;
                    z6 = z5;
                    try {
                        t80Var = (t80) i81.L0((List) obj);
                        b2 = 2;
                    } catch (g6 e12) {
                        e = e12;
                        context = context3;
                        z3 = z6;
                        i = R.string.account_auvalys_restore_broken;
                        context2 = context;
                        z4 = z3;
                        if (z4) {
                        }
                        i(q51Var);
                        return dj9Var;
                    } catch (Exception e13) {
                        e = e13;
                        v51Var = context3;
                        z14 = z6;
                        r1 = z14;
                        Log.w("AuvalysRestore", "checking the backup failed: ".concat(e.getClass().getSimpleName()));
                        if (r1 != 0) {
                        }
                        i(q51Var);
                        return dj9Var;
                    }
                    if (t80Var != null) {
                        v51Var.h0 = null;
                        v51Var.i0 = context3;
                        v51Var.j0 = null;
                        v51Var.n0 = z6;
                        v51Var.r0 = 2;
                        z6 = z6;
                        if (e(bqVar2, v51Var) != jm1Var) {
                            context4 = context3;
                            z8 = z6;
                            if (z8) {
                                e86 e86Var = jb9.a;
                                String string = context4.getString(R.string.account_auvalys_no_backup);
                                string.getClass();
                                jb9.b(string, Boolean.TRUE);
                            }
                            i(q51Var);
                            return dj9Var;
                        }
                    } else {
                        ?? r102 = b8.a;
                        x41 x41Var = new x41(t80Var, b2);
                        v51Var.h0 = bqVar2;
                        v51Var.i0 = context3;
                        v51Var.j0 = t80Var;
                        v51Var.n0 = z6;
                        v51Var.r0 = 3;
                        z6 = z6;
                        if (r102.g(context3, x41Var, v51Var) != jm1Var) {
                            bqVar3 = bqVar2;
                            z7 = z6;
                            file = new File(bqVar3.a.getCacheDir(), "account-restore.json.gz");
                            r10 = s5.a;
                            v51Var.h0 = bqVar3;
                            v51Var.i0 = context3;
                            v51Var.j0 = t80Var;
                            v51Var.k0 = file;
                            v51Var.n0 = z7;
                            v51Var.r0 = 4;
                            if (r10.f(bqVar3, t80Var, file, v51Var) != jm1Var) {
                                z6 = file;
                            } else {
                                bqVar4 = bqVar3;
                                z9 = z7;
                                r8 = file;
                                px1 px1Var = w32.a;
                                mw1 mw1Var = mw1.Z;
                                c7 c7Var = new c7(r8, ek1Var, (byte) 10);
                                v51Var.h0 = bqVar4;
                                v51Var.i0 = context3;
                                v51Var.j0 = t80Var;
                                v51Var.k0 = r8;
                                v51Var.n0 = z9;
                                v51Var.r0 = 5;
                                objX0 = rr5.x0(mw1Var, c7Var, v51Var);
                                if (objX0 == jm1Var) {
                                    t80Var2 = t80Var;
                                    obj = objX0;
                                    z10 = z9;
                                    r82 = r8;
                                    i51Var = (i51) obj;
                                    if (i51Var != null && i51Var.a <= 1) {
                                        s61Var = s61.a;
                                        g51 g51VarO = bqVar4.a().o();
                                        v51Var.h0 = bqVar4;
                                        v51Var.i0 = context3;
                                        v51Var.j0 = t80Var2;
                                        v51Var.k0 = r82;
                                        v51Var.l0 = i51Var;
                                        v51Var.m0 = s61Var;
                                        v51Var.n0 = z10;
                                        v51Var.r0 = 6;
                                        objV = sd0.V(v51Var, new h11((byte) 4), g51VarO.a, true, false);
                                        z6 = r82;
                                        if (objV != jm1Var) {
                                            t80 t80Var6 = t80Var2;
                                            file2 = r82;
                                            r83 = t80Var6;
                                            i51Var2 = i51Var;
                                            obj = objV;
                                            r1 = z10;
                                            try {
                                                try {
                                                    ev4 ev4Var = (ev4) obj;
                                                } catch (g6 e14) {
                                                    e = e14;
                                                    z11 = r1;
                                                    context = context3;
                                                    z3 = z11;
                                                    i = R.string.account_auvalys_restore_broken;
                                                    context2 = context;
                                                    z4 = z3;
                                                    if (z4) {
                                                        e86 e86Var2 = jb9.a;
                                                        m7 m7Var = e.X;
                                                        m7Var.getClass();
                                                        int iOrdinal = m7Var.ordinal();
                                                        if (iOrdinal == 0) {
                                                            i2 = R.string.social_err_offline;
                                                        } else if (iOrdinal == 1) {
                                                            i2 = R.string.account_auvalys_unreachable;
                                                        } else if (iOrdinal == 3) {
                                                            i2 = R.string.account_auvalys_gone;
                                                        } else if (iOrdinal != 4) {
                                                            switch (iOrdinal) {
                                                                case 7:
                                                                    i2 = R.string.account_auvalys_too_large;
                                                                    break;
                                                                case 8:
                                                                    i2 = R.string.account_auvalys_busy;
                                                                    break;
                                                                case 9:
                                                                    i2 = R.string.account_auvalys_server_full;
                                                                    break;
                                                                case DictionaryEntry.BASE_FORM /* 10 */:
                                                                    i2 = R.string.account_auvalys_unavailable;
                                                                    break;
                                                                case DictionaryEntry.READING /* 11 */:
                                                                    i2 = R.string.account_auvalys_server_error;
                                                                    break;
                                                                case DictionaryEntry.PRONUNCIATION /* 12 */:
                                                                    i2 = i;
                                                                    break;
                                                                case 13:
                                                                    i2 = R.string.seal_short;
                                                                    break;
                                                                default:
                                                                    i2 = R.string.social_err_later;
                                                                    break;
                                                            }
                                                        } else {
                                                            i2 = R.string.social_err_need_account;
                                                        }
                                                        String string2 = context2.getString(i2);
                                                        string2.getClass();
                                                        jb9.b(string2, Boolean.TRUE);
                                                    }
                                                    i(q51Var);
                                                    return dj9Var;
                                                }
                                                try {
                                                    s61Var.getClass();
                                                    zB = s61.b(ev4Var);
                                                    str = i51Var2.b;
                                                } catch (Exception e15) {
                                                    e = e15;
                                                    z11 = r1;
                                                    v51Var = context3;
                                                    r1 = z11;
                                                    Log.w("AuvalysRestore", "checking the backup failed: ".concat(e.getClass().getSimpleName()));
                                                    if (r1 != 0) {
                                                        e86 e86Var3 = jb9.a;
                                                        String string3 = v51Var.getString(R.string.account_auvalys_restore_broken);
                                                        string3.getClass();
                                                        jb9.b(string3, Boolean.TRUE);
                                                    }
                                                    i(q51Var);
                                                    return dj9Var;
                                                }
                                            } catch (Exception e16) {
                                                e = e16;
                                                v51Var = context3;
                                                Log.w("AuvalysRestore", "checking the backup failed: ".concat(e.getClass().getSimpleName()));
                                                if (r1 != 0) {
                                                }
                                                i(q51Var);
                                                return dj9Var;
                                            }
                                            if (str != null) {
                                                b3 = 0;
                                                z13 = r1;
                                                t80Var3 = r83;
                                                file3 = file2;
                                                t80Var4 = t80Var3;
                                                b4 = b3;
                                                z15 = z13;
                                                if (z15) {
                                                }
                                                i(new r51(t80Var4, i51Var2, zB, z15));
                                                if (!z15) {
                                                }
                                                return dj9Var;
                                            }
                                            b8 b8Var = b8.a;
                                            v51Var.h0 = bqVar4;
                                            v51Var.i0 = context3;
                                            v51Var.j0 = r83;
                                            v51Var.k0 = file2;
                                            v51Var.l0 = i51Var2;
                                            v51Var.m0 = str;
                                            v51Var.n0 = r1;
                                            v51Var.o0 = zB;
                                            v51Var.r0 = 7;
                                            String str2 = b8.g;
                                            if (str2 != null) {
                                                z11 = r1;
                                                objX02 = str2;
                                                b3 = 0;
                                            } else {
                                                px1 px1Var2 = w32.a;
                                                z11 = r1;
                                                b3 = 0;
                                                try {
                                                    objX02 = rr5.x0(mw1.Z, new w7(context3, null, b3), v51Var);
                                                } catch (g6 e17) {
                                                    e = e17;
                                                    context = context3;
                                                    z3 = z11;
                                                    i = R.string.account_auvalys_restore_broken;
                                                    context2 = context;
                                                    z4 = z3;
                                                    if (z4) {
                                                    }
                                                    i(q51Var);
                                                    return dj9Var;
                                                } catch (Exception e18) {
                                                    e = e18;
                                                    v51Var = context3;
                                                    r1 = z11;
                                                    Log.w("AuvalysRestore", "checking the backup failed: ".concat(e.getClass().getSimpleName()));
                                                    if (r1 != 0) {
                                                    }
                                                    i(q51Var);
                                                    return dj9Var;
                                                }
                                            }
                                            if (objX02 == jm1Var) {
                                                z6 = r83;
                                            } else {
                                                obj = objX02;
                                                z12 = zB;
                                                file3 = file2;
                                                t80Var5 = r83;
                                                if (tt3.o0(str, obj)) {
                                                    zB = z12;
                                                    file2 = file3;
                                                    z13 = z11;
                                                    t80Var3 = t80Var5;
                                                    file3 = file2;
                                                    t80Var4 = t80Var3;
                                                    b4 = b3;
                                                    z15 = z13;
                                                    if (z15) {
                                                    }
                                                    i(new r51(t80Var4, i51Var2, zB, z15));
                                                    if (!z15) {
                                                        a(bqVar4, true);
                                                        return dj9Var;
                                                    }
                                                    return dj9Var;
                                                }
                                                zB = z12;
                                                t80Var4 = t80Var5;
                                                z15 = z11;
                                                b4 = 1;
                                                if (!z15 || b4 == 0 || zB) {
                                                    i(new r51(t80Var4, i51Var2, zB, z15));
                                                    if (!z15 && zB && b4 == 0) {
                                                        a(bqVar4, true);
                                                        return dj9Var;
                                                    }
                                                    return dj9Var;
                                                }
                                                file3.delete();
                                                z6 = false;
                                                v51Var.h0 = null;
                                                v51Var.i0 = context3;
                                                v51Var.j0 = null;
                                                v51Var.k0 = null;
                                                v51Var.l0 = null;
                                                v51Var.m0 = null;
                                                v51Var.n0 = z15;
                                                v51Var.o0 = zB;
                                                v51Var.r0 = 8;
                                                if (e(bqVar4, v51Var) != jm1Var) {
                                                    i(q51Var);
                                                    return dj9Var;
                                                }
                                            }
                                        }
                                    }
                                    r82.delete();
                                    if (z10) {
                                        e86 e86Var4 = jb9.a;
                                        String string4 = context3.getString(i51Var != null ? R.string.account_auvalys_restore_newer : R.string.account_auvalys_restore_broken);
                                        string4.getClass();
                                        jb9.b(string4, Boolean.TRUE);
                                    }
                                    i(q51Var);
                                    return dj9Var;
                                }
                                z6 = r8;
                            }
                        }
                    }
                }
                return jm1Var;
            case 1:
                r1 = v51Var.n0;
                context3 = v51Var.i0;
                bq bqVar5 = v51Var.h0;
                try {
                    x32.R(obj);
                    z6 = r1 == true ? 1 : 0;
                    bqVar2 = bqVar5;
                    t80Var = (t80) i81.L0((List) obj);
                    b2 = 2;
                    if (t80Var != null) {
                    }
                    return jm1Var;
                } catch (g6 e19) {
                    e = e19;
                    z6 = r1 == true ? 1 : 0;
                    context = context3;
                    z3 = z6;
                    i = R.string.account_auvalys_restore_broken;
                    context2 = context;
                    z4 = z3;
                    if (z4) {
                    }
                    i(q51Var);
                    return dj9Var;
                } catch (Exception e20) {
                    e = e20;
                    v51Var = context3;
                    Log.w("AuvalysRestore", "checking the backup failed: ".concat(e.getClass().getSimpleName()));
                    if (r1 != 0) {
                    }
                    i(q51Var);
                    return dj9Var;
                }
            case 2:
                z8 = v51Var.n0;
                context4 = v51Var.i0;
                x32.R(obj);
                if (z8) {
                }
                i(q51Var);
                return dj9Var;
            case 3:
                r1 = v51Var.n0;
                t80 t80Var7 = v51Var.j0;
                Context context6 = v51Var.i0;
                bqVar3 = v51Var.h0;
                try {
                    x32.R(obj);
                    t80Var = t80Var7;
                    context3 = context6;
                    z7 = r1;
                    file = new File(bqVar3.a.getCacheDir(), "account-restore.json.gz");
                    r10 = s5.a;
                    v51Var.h0 = bqVar3;
                    v51Var.i0 = context3;
                    v51Var.j0 = t80Var;
                    v51Var.k0 = file;
                    v51Var.n0 = z7;
                    v51Var.r0 = 4;
                    if (r10.f(bqVar3, t80Var, file, v51Var) != jm1Var) {
                    }
                } catch (g6 e21) {
                    e = e21;
                    v51Var = context6;
                    z3 = r1;
                    context = v51Var;
                    i = R.string.account_auvalys_restore_broken;
                    context2 = context;
                    z4 = z3;
                    if (z4) {
                    }
                    i(q51Var);
                    return dj9Var;
                } catch (Exception e22) {
                    e = e22;
                    v51Var = context6;
                    Log.w("AuvalysRestore", "checking the backup failed: ".concat(e.getClass().getSimpleName()));
                    if (r1 != 0) {
                    }
                    i(q51Var);
                    return dj9Var;
                }
                break;
            case 4:
                boolean z16 = v51Var.n0;
                File file4 = v51Var.k0;
                t80 t80Var8 = v51Var.j0;
                Context context7 = v51Var.i0;
                bqVar4 = v51Var.h0;
                x32.R(obj);
                t80Var = t80Var8;
                r8 = file4;
                context3 = context7;
                z9 = z16;
                px1 px1Var3 = w32.a;
                mw1 mw1Var2 = mw1.Z;
                c7 c7Var2 = new c7(r8, ek1Var, (byte) 10);
                v51Var.h0 = bqVar4;
                v51Var.i0 = context3;
                v51Var.j0 = t80Var;
                v51Var.k0 = r8;
                v51Var.n0 = z9;
                v51Var.r0 = 5;
                objX0 = rr5.x0(mw1Var2, c7Var2, v51Var);
                if (objX0 == jm1Var) {
                }
                break;
            case 5:
                boolean z17 = v51Var.n0;
                File file5 = v51Var.k0;
                t80 t80Var9 = v51Var.j0;
                Context context8 = v51Var.i0;
                bqVar4 = v51Var.h0;
                x32.R(obj);
                r82 = file5;
                context3 = context8;
                t80Var2 = t80Var9;
                z10 = z17;
                i51Var = (i51) obj;
                if (i51Var != null) {
                    s61Var = s61.a;
                    g51 g51VarO2 = bqVar4.a().o();
                    v51Var.h0 = bqVar4;
                    v51Var.i0 = context3;
                    v51Var.j0 = t80Var2;
                    v51Var.k0 = r82;
                    v51Var.l0 = i51Var;
                    v51Var.m0 = s61Var;
                    v51Var.n0 = z10;
                    v51Var.r0 = 6;
                    objV = sd0.V(v51Var, new h11((byte) 4), g51VarO2.a, true, false);
                    z6 = r82;
                    if (objV != jm1Var) {
                    }
                    return jm1Var;
                }
                r82.delete();
                if (z10) {
                }
                i(q51Var);
                return dj9Var;
            case 6:
                r1 = v51Var.n0;
                s61 s61Var2 = (s61) v51Var.m0;
                i51 i51Var3 = v51Var.l0;
                file2 = v51Var.k0;
                t80 t80Var10 = v51Var.j0;
                Context context9 = v51Var.i0;
                bq bqVar6 = v51Var.h0;
                try {
                    x32.R(obj);
                    s61Var = s61Var2;
                    context3 = context9;
                    i51Var2 = i51Var3;
                    r83 = t80Var10;
                    bqVar4 = bqVar6;
                    r1 = r1;
                    ev4 ev4Var2 = (ev4) obj;
                    s61Var.getClass();
                    zB = s61.b(ev4Var2);
                    str = i51Var2.b;
                    if (str != null) {
                    }
                } catch (g6 e23) {
                    e = e23;
                    z3 = r1;
                    context = context9;
                    i = R.string.account_auvalys_restore_broken;
                    context2 = context;
                    z4 = z3;
                    if (z4) {
                    }
                    i(q51Var);
                    return dj9Var;
                } catch (Exception e24) {
                    e = e24;
                    v51Var = context9;
                    Log.w("AuvalysRestore", "checking the backup failed: ".concat(e.getClass().getSimpleName()));
                    if (r1 != 0) {
                    }
                    i(q51Var);
                    return dj9Var;
                }
                break;
            case 7:
                z12 = v51Var.o0;
                boolean z18 = v51Var.n0;
                str = (String) v51Var.m0;
                i51Var2 = v51Var.l0;
                file3 = v51Var.k0;
                t80 t80Var11 = v51Var.j0;
                Context context10 = v51Var.i0;
                bqVar4 = v51Var.h0;
                try {
                    x32.R(obj);
                    z11 = z18;
                    context3 = context10;
                    b3 = 0;
                    t80Var5 = t80Var11;
                    if (tt3.o0(str, obj)) {
                    }
                } catch (g6 e25) {
                    e = e25;
                    z2 = z18;
                    context = context10;
                    z3 = z2;
                    i = R.string.account_auvalys_restore_broken;
                    context2 = context;
                    z4 = z3;
                    if (z4) {
                    }
                    i(q51Var);
                    return dj9Var;
                } catch (Exception e26) {
                    e = e26;
                    r1 = z18;
                    v51Var = context10;
                    Log.w("AuvalysRestore", "checking the backup failed: ".concat(e.getClass().getSimpleName()));
                    if (r1 != 0) {
                    }
                    i(q51Var);
                    return dj9Var;
                }
                break;
            case 8:
                boolean z19 = v51Var.n0;
                Context context11 = v51Var.i0;
                x32.R(obj);
                i(q51Var);
                return dj9Var;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bq bqVar, fk1 fk1Var) throws Throwable {
        w51 w51Var;
        if (fk1Var instanceof w51) {
            w51Var = (w51) fk1Var;
            int i = w51Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                w51Var.k0 = i - Integer.MIN_VALUE;
            } else {
                w51Var = new w51(this, fk1Var);
            }
        }
        Object obj = w51Var.i0;
        int i2 = w51Var.k0;
        if (i2 == 0) {
            x32.R(obj);
            b8 b8Var = b8.a;
            Context context = bqVar.a;
            h11 h11Var = new h11((byte) 13);
            w51Var.h0 = bqVar;
            w51Var.k0 = 1;
            Object objG = b8Var.g(context, h11Var, w51Var);
            jm1 jm1Var = jm1.X;
            if (objG == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bqVar = w51Var.h0;
            x32.R(obj);
        }
        q41 q41Var = q41.a;
        bqVar.getClass();
        q41Var.c(bqVar);
        return dj9.a;
    }
}

package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v2a {
    public static final Map c;
    public final bq a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    static {
        rt.i1(new String[]{"mp3", "m4a", "wma", "flac", "ogg"});
        c = q65.i0(new g76("liked", vu8.X), new g76("library", vu8.Y), new g76("uploads", vu8.Z), new g76("albums", vu8.h0), new g76("uploaded_albums", vu8.i0), new g76("artists", vu8.j0), new g76("playlists", vu8.m0), new g76("podcasts", vu8.k0), new g76("later", vu8.l0));
    }

    public v2a(bq bqVar) {
        this.a = bqVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0101 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fk1 fk1Var) {
        l2a l2aVar;
        String str2;
        Object objW;
        String str3;
        Object tg7Var;
        String str4;
        du duVar;
        Object objV;
        String str5 = str;
        if (fk1Var instanceof l2a) {
            l2aVar = (l2a) fk1Var;
            int i = l2aVar.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                l2aVar.l0 = i - Integer.MIN_VALUE;
            } else {
                l2aVar = new l2a(this, fk1Var);
            }
        }
        Object objV2 = l2aVar.j0;
        int i2 = l2aVar.l0;
        jm1 jm1Var = jm1.X;
        byte b = 3;
        if (i2 == 0) {
            x32.R(objV2);
            f6 f6VarC = c();
            l2aVar.h0 = str5;
            l2aVar.l0 = 1;
            objV2 = sd0.V(l2aVar, new w5(str5, b), f6VarC.a, true, false);
            if (objV2 != jm1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    String str6 = l2aVar.i0;
                    x32.R(objV2);
                    return str6;
                }
                str4 = l2aVar.i0;
                str2 = l2aVar.h0;
                x32.R(objV2);
                String str7 = str4;
                duVar = (du) objV2;
                if (duVar == null) {
                    duVar = new du(str2);
                }
                f6 f6VarC2 = c();
                du duVarA = du.a(duVar, str7, null, 0L, 29);
                l2aVar.h0 = null;
                l2aVar.i0 = str7;
                l2aVar.l0 = 4;
                objV = sd0.V(l2aVar, new y(f6VarC2, duVarA, (byte) 7), f6VarC2.a, false, true);
                if (objV != jm1Var) {
                    objV = dj9.a;
                }
                return objV != jm1Var ? jm1Var : str7;
            }
            str2 = l2aVar.h0;
            try {
                x32.R(objV2);
                tg7Var = ((lu) objV2).f;
            } catch (Throwable th) {
                th = th;
                tg7Var = new tg7(th);
                if (tg7Var instanceof tg7) {
                }
                str4 = (String) tg7Var;
                if (str4 != null) {
                }
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            str4 = (String) tg7Var;
            if (str4 != null) {
                return str2;
            }
            f6 f6VarC3 = c();
            l2aVar.h0 = str2;
            l2aVar.i0 = str4;
            l2aVar.l0 = 3;
            objV2 = sd0.V(l2aVar, new w5(str2, b), f6VarC3.a, true, false);
            if (objV2 != jm1Var) {
                String str72 = str4;
                duVar = (du) objV2;
                if (duVar == null) {
                }
                f6 f6VarC22 = c();
                du duVarA2 = du.a(duVar, str72, null, 0L, 29);
                l2aVar.h0 = null;
                l2aVar.i0 = str72;
                l2aVar.l0 = 4;
                objV = sd0.V(l2aVar, new y(f6VarC22, duVarA2, (byte) 7), f6VarC22.a, false, true);
                if (objV != jm1Var) {
                }
                if (objV != jm1Var) {
                }
            }
        }
        str5 = l2aVar.h0;
        x32.R(objV2);
        Object obj = objV2;
        String str8 = str5;
        du duVar2 = (du) obj;
        if (duVar2 != null && (str3 = duVar2.b) != null) {
            return str3;
        }
        if (!zp8.N(str8, "UC", false)) {
            return str8;
        }
        try {
            aj0 aj0Var = this.a.f;
            l2aVar.h0 = str8;
            l2aVar.i0 = null;
            l2aVar.l0 = 2;
            objW = aj0Var.W(str8, l2aVar);
        } catch (Throwable th2) {
            th = th2;
            str2 = str8;
            tg7Var = new tg7(th);
            if (tg7Var instanceof tg7) {
            }
            str4 = (String) tg7Var;
            if (str4 != null) {
            }
        }
        if (objW != jm1Var) {
            str2 = str8;
            objV2 = objW;
            tg7Var = ((lu) objV2).f;
            if (tg7Var instanceof tg7) {
            }
            str4 = (String) tg7Var;
            if (str4 != null) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        if (r0 == r8) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c7 -> B:23:0x0071). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, fk1 fk1Var) {
        n2a n2aVar;
        v2a v2aVar;
        long jCurrentTimeMillis;
        Iterator it;
        Iterator it2;
        fk6 fk6Var;
        rk6 rk6Var;
        rk6 rk6Var2;
        f6 f6VarC;
        rk6 rk6VarA;
        if (fk1Var instanceof n2a) {
            n2aVar = (n2a) fk1Var;
            int i = n2aVar.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                n2aVar.m0 = i - Integer.MIN_VALUE;
                v2aVar = this;
            } else {
                v2aVar = this;
                n2aVar = new n2a(v2aVar, fk1Var);
            }
        }
        Object objB = n2aVar.k0;
        int i2 = n2aVar.m0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objB);
            jCurrentTimeMillis = System.currentTimeMillis() + 3000;
            f6 f6VarC2 = v2aVar.c();
            n2aVar.j0 = jCurrentTimeMillis;
            n2aVar.m0 = 1;
            objB = f6VarC2.b(str, n2aVar);
        } else if (i2 == 1) {
            jCurrentTimeMillis = n2aVar.j0;
            x32.R(objB);
        } else {
            if (i2 == 2) {
                jCurrentTimeMillis = n2aVar.j0;
                fk6Var = n2aVar.i0;
                it2 = n2aVar.h0;
                x32.R(objB);
                long j = jCurrentTimeMillis;
                rk6Var = (rk6) objB;
                if (rk6Var != null) {
                }
                f6VarC = v2aVar.c();
                rk6VarA = rk6.a(rk6Var2, null, 0L, j, 7);
                n2aVar.h0 = it2;
                n2aVar.i0 = null;
                n2aVar.j0 = j;
                n2aVar.m0 = 3;
                if (f6VarC.e(rk6VarA, n2aVar) != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jCurrentTimeMillis = n2aVar.j0;
            Iterator it3 = n2aVar.h0;
            x32.R(objB);
            it = it3;
            if (it.hasNext()) {
                fk6Var = (fk6) it.next();
                f6 f6VarC3 = v2aVar.c();
                String str2 = fk6Var.a;
                n2aVar.h0 = it;
                n2aVar.i0 = fk6Var;
                n2aVar.j0 = jCurrentTimeMillis;
                n2aVar.m0 = 2;
                Object objA = f6VarC3.a(str2, n2aVar);
                if (objA != jm1Var) {
                    it2 = it;
                    objB = objA;
                    long j2 = jCurrentTimeMillis;
                    rk6Var = (rk6) objB;
                    if (rk6Var != null) {
                        rk6Var2 = new rk6(fk6Var.a, (Integer) null, 0L, 14);
                    } else {
                        rk6Var2 = rk6Var;
                    }
                    f6VarC = v2aVar.c();
                    rk6VarA = rk6.a(rk6Var2, null, 0L, j2, 7);
                    n2aVar.h0 = it2;
                    n2aVar.i0 = null;
                    n2aVar.j0 = j2;
                    n2aVar.m0 = 3;
                    if (f6VarC.e(rk6VarA, n2aVar) != jm1Var) {
                        it = it2;
                        jCurrentTimeMillis = j2;
                        if (it.hasNext()) {
                            return dj9.a;
                        }
                    }
                }
                return jm1Var;
            }
        }
        it = ((List) objB).iterator();
        if (it.hasNext()) {
        }
    }

    public final f6 c() {
        return this.a.a().C();
    }

    public final boolean d() {
        return ((wq3) this.a.f.X).c();
    }

    public final Object e(ek1 ek1Var, h13 h13Var, Object obj, String str) {
        if (!d()) {
            return obj;
        }
        px1 px1Var = w32.a;
        return rr5.x0(mw1.Z, new qo8((ek1) null, h13Var, obj, str), ek1Var);
    }

    public final Object f(String str, boolean z, vt8 vt8Var) {
        boolean zC = xk1.c(str);
        dj9 dj9Var = dj9.a;
        if (!zC && !tt3.o0(this.b.get(str), Boolean.valueOf(z))) {
            Object objE = e(vt8Var, new r2a((byte) 1, null, this, str, z), dj9Var, "like");
            if (objE == jm1.X) {
                return objE;
            }
        }
        return dj9Var;
    }

    public final Object g(String str, boolean z, vt8 vt8Var) {
        q2a q2aVar = new q2a(null, this, str, z);
        dj9 dj9Var = dj9.a;
        Object objE = e(vt8Var, q2aVar, dj9Var, "podcast");
        return objE == jm1.X ? objE : dj9Var;
    }

    public final Object h(String str, boolean z, vt8 vt8Var) {
        s2a s2aVar = new s2a(null, this, str, z);
        dj9 dj9Var = dj9.a;
        Object objE = e(vt8Var, s2aVar, dj9Var, "save");
        return objE == jm1.X ? objE : dj9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007c, code lost:
    
        if (r11 == r7) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b8, code lost:
    
        if (r9.b(r5, r8, r10, r0) == r7) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, boolean z, fk1 fk1Var) {
        t2a t2aVar;
        Iterator it;
        boolean z2;
        if (fk1Var instanceof t2a) {
            t2aVar = (t2a) fk1Var;
            int i = t2aVar.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                t2aVar.l0 = i - Integer.MIN_VALUE;
            } else {
                t2aVar = new t2a(this, fk1Var);
            }
        }
        Object objX0 = t2aVar.j0;
        int i2 = t2aVar.l0;
        bq bqVar = this.a;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            if (!tt3.o0(str, "all")) {
                if (zp8.N(str, "playlist:", false)) {
                    String strM0 = rp8.m0(str, "playlist:");
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    qo8 qo8Var = new qo8((Object) this, (Object) strM0, ek1Var, (byte) 13);
                    t2aVar.i0 = z;
                    t2aVar.l0 = 1;
                    objX0 = rr5.x0(mw1Var, qo8Var, t2aVar);
                } else {
                    vu8 vu8Var = (vu8) c.get(str);
                    if (vu8Var != null) {
                        g8 g8Var = g8.a;
                        t2aVar.i0 = z;
                        t2aVar.l0 = 3;
                    }
                }
                return jm1Var;
            }
            g8 g8Var2 = g8.a;
            if (z) {
                g8.a(bqVar, true);
            } else {
                g8.c(bqVar);
            }
            return dj9.a;
        }
        if (i2 == 1) {
            z = t2aVar.i0;
            x32.R(objX0);
            it = ((List) objX0).iterator();
            z2 = z;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    x32.R(objX0);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = t2aVar.i0;
            it = t2aVar.h0;
            x32.R(objX0);
        }
        while (it.hasNext()) {
            fk6 fk6Var = (fk6) it.next();
            g8 g8Var3 = g8.a;
            String str2 = fk6Var.a;
            t2aVar.h0 = it;
            t2aVar.i0 = z2;
            t2aVar.l0 = 2;
            if (g8Var3.e(bqVar, str2, t2aVar) == jm1Var) {
                return jm1Var;
            }
        }
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, long j, eb ebVar, q8 q8Var, fk1 fk1Var) throws IOException {
        u2a u2aVar;
        if (fk1Var instanceof u2a) {
            u2aVar = (u2a) fk1Var;
            int i = u2aVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                u2aVar.j0 = i - Integer.MIN_VALUE;
            } else {
                u2aVar = new u2a(this, fk1Var);
            }
        }
        u2a u2aVar2 = u2aVar;
        Object objX0 = u2aVar2.h0;
        int i2 = u2aVar2.j0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(objX0);
            if (!d()) {
                qi0.p("not signed in");
                return null;
            }
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            uz0 uz0Var = new uz0(this, str, j, ebVar, q8Var, (ek1) null);
            u2aVar2.j0 = 1;
            objX0 = rr5.x0(mw1Var, uz0Var, u2aVar2);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objX0);
        }
        if (((Boolean) objX0).booleanValue()) {
            rr5.Y(this.a.b, null, null, new lv(this, ek1Var, (byte) 12), 3);
            return dj9.a;
        }
        ju1.q("upload refused");
        return null;
    }
}

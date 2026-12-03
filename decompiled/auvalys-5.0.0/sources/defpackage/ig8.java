package defpackage;

import android.content.Context;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ig8 {
    public final y67 A;
    public final CopyOnWriteArrayList B;
    public final ai8 a;
    public final ck1 b;
    public final og8 c;
    public final og8 d;
    public final eq e;
    public volatile ka4 f;
    public volatile hg9 g;
    public volatile long h;
    public volatile qz1 j;
    public volatile hg9 k;
    public g76 m;
    public final File o;
    public volatile Map p;
    public volatile long q;
    public final or5 r;
    public volatile yp s;
    public final sj8 t;
    public final y67 u;
    public String v;
    public g76 w;
    public yi8 x;
    public volatile long y;
    public final sj8 z;
    public final or5 i = new or5();
    public final sw8 l = new sw8(new su7(28));
    public final or5 n = new or5();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [tg7] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.LinkedHashMap, java.util.Map] */
    public ig8(bq bqVar, Context context) {
        he2 tg7Var;
        this.a = new ai8(context);
        this.b = bqVar.b;
        this.c = new og8(bqVar.c, fh8.f);
        this.d = new og8(bqVar.c, fh8.g);
        this.e = new eq(context, bqVar.c);
        File file = new File(context.getNoBackupFilesDir(), "spotify/queries.json");
        this.o = file;
        try {
            h34 h34VarD = bh8.a.d(kp2.A0(file, cx0.a));
            h34VarD.getClass();
            x34 x34Var = (x34) h34VarD;
            tg7Var = new LinkedHashMap(r65.g0(x34Var.X.size()));
            for (Object obj : x34Var.X.entrySet()) {
                Object key = ((Map.Entry) obj).getKey();
                Object value = ((Map.Entry) obj).getValue();
                value.getClass();
                tg7Var.put(key, ((c44) value).a());
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        this.p = tg7Var instanceof tg7 ? he2.X : tg7Var;
        this.r = new or5();
        sj8 sj8VarK = k75.k(null);
        this.t = sj8VarK;
        this.u = s22.k(sj8VarK);
        sj8 sj8VarK2 = k75.k(0);
        this.z = sj8VarK2;
        this.A = s22.k(sj8VarK2);
        this.B = new CopyOnWriteArrayList();
    }

    public static /* synthetic */ Object k(ig8 ig8Var, String str, x34 x34Var, h13 h13Var, fk1 fk1Var, int i) {
        return ig8Var.j(str, x34Var, (i & 4) == 0, (i & 8) != 0, h13Var, fk1Var);
    }

    public final ci8 a() {
        ka4 ka4Var = this.f;
        if (ka4Var == null || !tt3.o0((String) ka4Var.Z, this.a.g)) {
            return null;
        }
        ci8 ci8Var = (ci8) ka4Var.Y;
        if (ci8Var.c - System.currentTimeMillis() > 30000) {
            return ci8Var;
        }
        return null;
    }

    public final Object b(String str, zn znVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c44 c44VarB = i34.b(str);
        c44VarB.getClass();
        return k(this, "canvas", new x34(linkedHashMap), new tb8((byte) 26), znVar, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, fk1 fk1Var) throws Throwable {
        xf8 xf8Var;
        String str2;
        ig8 ig8Var;
        String str3;
        g76 g76Var;
        if (fk1Var instanceof xf8) {
            xf8Var = (xf8) fk1Var;
            int i = xf8Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xf8Var.k0 = i - Integer.MIN_VALUE;
            } else {
                xf8Var = new xf8(this, fk1Var);
            }
        }
        Object objG = xf8Var.i0;
        jm1 jm1Var = jm1.X;
        int i2 = xf8Var.k0;
        if (i2 == 0) {
            x32.R(objG);
            hg9 hg9Var = this.g;
            if (hg9Var != null) {
                String str4 = (String) hg9Var.X;
                String str5 = (String) hg9Var.Y;
                long jLongValue = ((Number) hg9Var.Z).longValue();
                if (tt3.o0(str4, str) && jLongValue - System.currentTimeMillis() > 30000) {
                    return str5;
                }
            }
            if (System.currentTimeMillis() - this.h >= 300000) {
                xf8Var.h0 = str;
                xf8Var.k0 = 1;
                objG = g(xf8Var);
                if (objG != jm1Var) {
                }
                return jm1Var;
            }
            return null;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = xf8Var.h0;
            x32.R(objG);
            ig8Var = this;
            g76Var = (g76) objG;
            if (g76Var != null) {
                ig8Var.h = System.currentTimeMillis();
                return null;
            }
            ig8Var.g = new hg9(str3, g76Var.X, new Long((((Number) g76Var.Y).longValue() * 1000) + System.currentTimeMillis()));
            return g76Var.X;
        }
        str = xf8Var.h0;
        x32.R(objG);
        String str6 = str;
        hi8 hi8Var = (hi8) objG;
        if (hi8Var != null && (str2 = hi8Var.a) != null) {
            String strA = gi8.a("sp_t");
            if (strA == null) {
                strA = (String) this.l.getValue();
            }
            ig8Var = this;
            cj cjVar = new cj((Object) ig8Var, (Object) str2, (Object) str6, (Object) strA, (ek1) null, (byte) 23);
            xf8Var.h0 = str6;
            xf8Var.k0 = 2;
            objG = c0a.x(5000L, cjVar, xf8Var);
            if (objG != jm1Var) {
                str3 = str6;
                g76Var = (g76) objG;
                if (g76Var != null) {
                }
            }
            return jm1Var;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, fk1 fk1Var) {
        yf8 yf8Var;
        if (fk1Var instanceof yf8) {
            yf8Var = (yf8) fk1Var;
            int i = yf8Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                yf8Var.j0 = i - Integer.MIN_VALUE;
            } else {
                yf8Var = new yf8(this, fk1Var);
            }
        }
        Object objG = yf8Var.h0;
        int i2 = yf8Var.j0;
        if (i2 == 0) {
            x32.R(objG);
            yf8Var.j0 = 1;
            objG = this.a.g(str, yf8Var);
            jm1 jm1Var = jm1.X;
            if (objG == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objG);
        }
        if (!((Boolean) objG).booleanValue()) {
            return Boolean.FALSE;
        }
        f();
        h();
        sj8 sj8Var = this.z;
        sj8Var.n(null, new Integer(((Number) sj8Var.getValue()).intValue() + 1));
        return Boolean.TRUE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:51:0x0057
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object e(defpackage.fk1 r9) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig8.e(fk1):java.lang.Object");
    }

    public final void f() {
        this.s = null;
        this.t.m(null);
        this.v = null;
        this.w = null;
        this.k = null;
        Iterator it = this.B.iterator();
        it.getClass();
        while (it.hasNext()) {
            try {
                ((f13) it.next()).a();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(2:4|(1:6)(1:8))(0)|7|9|(1:(1:(11:13|60|14|37|42|(1:44)|45|(2:47|(1:49)(3:53|56|57))(1:54)|50|56|57)(2:18|19))(1:20))(3:21|(0)|35)|62|24|(2:26|27)|30|65|33|(9:36|37|42|(0)|45|(0)(0)|50|56|57)|35|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r2) < 1800000) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009b, code lost:
    
        r1 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ad A[Catch: all -> 0x00b8, TryCatch #2 {all -> 0x00b8, blocks: (B:42:0x00a3, B:45:0x00a9, B:47:0x00ad, B:49:0x00b1, B:54:0x00bf, B:41:0x009d), top: B:64:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bf A[Catch: all -> 0x00b8, TRY_LEAVE, TryCatch #2 {all -> 0x00b8, blocks: (B:42:0x00a3, B:45:0x00a9, B:47:0x00ad, B:49:0x00b1, B:54:0x00bf, B:41:0x009d), top: B:64:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r0v24, types: [mr5] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fk1 fk1Var) throws Throwable {
        cg8 cg8Var;
        or5 or5Var;
        Throwable th;
        ?? r1;
        hi8 hi8VarB;
        Object tg7Var;
        or5 or5Var2;
        String str;
        if (fk1Var instanceof cg8) {
            cg8Var = (cg8) fk1Var;
            int i = cg8Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                cg8Var.k0 = i - Integer.MIN_VALUE;
            } else {
                cg8Var = new cg8(this, fk1Var);
            }
        }
        cg8 cg8Var2 = cg8Var;
        Object obj = cg8Var2.i0;
        int i2 = cg8Var2.k0;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(obj);
                or5Var = this.n;
                cg8Var2.h0 = or5Var;
                cg8Var2.k0 = 1;
                if (or5Var.d(cg8Var2) != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r1 = cg8Var2.h0;
                try {
                    x32.R(obj);
                    r1 = r1;
                    tg7Var = (String) obj;
                    or5Var2 = r1;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        tg7Var = new tg7(th);
                        or5Var2 = r1;
                        if (tg7Var instanceof tg7) {
                        }
                        str = (String) tg7Var;
                        if (str != null) {
                        }
                        or5Var = or5Var2;
                        or5Var.j(null);
                        return hi8VarB;
                    } catch (Throwable th3) {
                        th = th3;
                        or5Var = r1;
                        or5Var.j(null);
                        throw th;
                    }
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                str = (String) tg7Var;
                if (str != null) {
                    g76 g76Var = this.m;
                    if (g76Var == null) {
                        or5Var = or5Var2;
                        hi8VarB = null;
                        or5Var.j(null);
                        return hi8VarB;
                    }
                    hi8VarB = (hi8) g76Var.Y;
                } else {
                    Map map = ii8.a;
                    hi8VarB = ii8.b(str);
                    this.m = new g76(new Long(System.currentTimeMillis()), hi8VarB);
                }
                or5Var = or5Var2;
                or5Var.j(null);
                return hi8VarB;
            }
            ?? r0 = cg8Var2.h0;
            x32.R(obj);
            or5Var = r0;
            g76 g76Var2 = this.m;
            if (g76Var2 != null) {
                long jLongValue = ((Number) g76Var2.X).longValue();
                hi8VarB = (hi8) g76Var2.Y;
            }
            og8 og8Var = this.c;
            Map mapSingletonMap = Collections.singletonMap("Accept-Language", "en-US,en;q=0.8");
            mapSingletonMap.getClass();
            cg8Var2.h0 = or5Var;
            cg8Var2.k0 = 2;
            Object objE = og8.e(og8Var, "https://open.spotify.com/", mapSingletonMap, 4194304L, null, cg8Var2, 8);
            if (objE != jm1Var) {
                r1 = or5Var;
                obj = objE;
                tg7Var = (String) obj;
                or5Var2 = r1;
                if (tg7Var instanceof tg7) {
                }
                str = (String) tg7Var;
                if (str != null) {
                }
                or5Var = or5Var2;
                or5Var.j(null);
                return hi8VarB;
            }
            return jm1Var;
        } catch (Throwable th4) {
            th = th4;
            or5Var.j(null);
            throw th;
        }
    }

    public final void h() {
        String str = this.a.g;
        ek1 ek1Var = null;
        if (str == null) {
            rr5.Y(this.b, null, null, new zf8(this, ek1Var, (byte) 2), 3);
            return;
        }
        if (!tt3.o0(this.v, str) || this.t.getValue() == null) {
            g76 g76Var = this.w;
            if (g76Var != null) {
                String str2 = (String) g76Var.X;
                long jLongValue = ((Number) g76Var.Y).longValue();
                if (tt3.o0(str2, str) && System.currentTimeMillis() - jLongValue < 600000) {
                    return;
                }
            }
            yi8 yi8Var = this.x;
            if (yi8Var == null || !yi8Var.d()) {
                this.x = rr5.Y(this.b, null, null, new ys5((Object) this, (Object) str, ek1Var, (byte) 27), 3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0169 A[LOOP:0: B:45:0x0167->B:46:0x0169, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x015b -> B:44:0x015e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, boolean z, fk1 fk1Var) throws bi8 {
        dg8 dg8Var;
        String str2;
        String str3;
        boolean z2;
        ig8 ig8Var;
        yp ypVar;
        String str4;
        String str5;
        boolean z3;
        LinkedHashMap linkedHashMap;
        yc7 yc7Var;
        int i;
        dg8 dg8Var2;
        Integer num;
        if (fk1Var instanceof dg8) {
            dg8Var = (dg8) fk1Var;
            int i2 = dg8Var.p0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dg8Var.p0 = i2 - Integer.MIN_VALUE;
            } else {
                dg8Var = new dg8(this, fk1Var);
            }
        }
        Object objK = dg8Var.n0;
        jm1 jm1Var = jm1.X;
        int i3 = dg8Var.p0;
        int i4 = 2;
        boolean z4 = true;
        if (i3 == 0) {
            x32.R(objK);
            str2 = this.a.g;
            if (str2 == null) {
                ai8 ai8Var = this.a;
                str3 = str;
                dg8Var.h0 = str3;
                dg8Var.i0 = this;
                z2 = z;
                dg8Var.l0 = z2;
                dg8Var.p0 = 1;
                if (ai8Var.a(dg8Var) != jm1Var) {
                    ig8Var = this;
                }
                return jm1Var;
            }
            str3 = str;
            z2 = z;
            ypVar = this.s;
            if (ypVar == null && !z2 && tt3.o0((String) ypVar.Y, str2) && System.currentTimeMillis() - ypVar.X < 300000) {
                return (ArrayList) ypVar.Z;
            }
            str4 = str2;
            str5 = str3;
            z3 = z2;
            linkedHashMap = new LinkedHashMap();
            yc7Var = new yc7();
            i = 0;
            dg8Var2 = dg8Var;
            if (i >= 20) {
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i5 = dg8Var.m0;
                boolean z5 = dg8Var.l0;
                yc7 yc7Var2 = dg8Var.k0;
                LinkedHashMap linkedHashMap2 = dg8Var.j0;
                String str6 = (String) dg8Var.i0;
                String str7 = dg8Var.h0;
                x32.R(objK);
                boolean z6 = true;
                linkedHashMap = linkedHashMap2;
                str4 = str6;
                z3 = z5;
                dg8Var2 = dg8Var;
                rh8 rh8Var = (rh8) objK;
                ArrayList arrayList = rh8Var.a;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    kh8 kh8Var = (kh8) obj;
                    linkedHashMap.putIfAbsent(kh8Var.a, kh8Var);
                }
                int i7 = yc7Var2.X;
                int i8 = rh8Var.c;
                int i9 = i7 + i8;
                yc7Var2.X = i9;
                if (i8 != 0 || ((num = rh8Var.b) != null && i9 >= num.intValue())) {
                    str5 = str7;
                    List listY = r55.Y(new kh8("spotify:collection:tracks", str5, null, "https://misc.scdn.co/liked-songs/liked-songs-640.jpg"));
                    Collection collectionValues = linkedHashMap.values();
                    collectionValues.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : collectionValues) {
                        if (!((kh8) obj2).a.equals("spotify:collection:tracks")) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayListB1 = i81.b1(listY, arrayList2);
                    if (tt3.o0(this.a.g, str4)) {
                        this.s = new yp(System.currentTimeMillis(), str4, arrayListB1);
                    }
                    return arrayListB1;
                }
                i = i5 + 1;
                str5 = str7;
                z4 = z6;
                i4 = 2;
                yc7Var = yc7Var2;
                if (i >= 20) {
                    List listY2 = r55.Y(new kh8("spotify:collection:tracks", str5, null, "https://misc.scdn.co/liked-songs/liked-songs-640.jpg"));
                    Collection collectionValues2 = linkedHashMap.values();
                    collectionValues2.getClass();
                    ArrayList arrayList22 = new ArrayList();
                    while (r2.hasNext()) {
                    }
                    ArrayList arrayListB12 = i81.b1(listY2, arrayList22);
                    if (tt3.o0(this.a.g, str4)) {
                    }
                    return arrayListB12;
                }
                y34 y34Var = new y34();
                y34Var.b(new w24(r55.Y(i34.b("Playlists"))), "filters");
                u34 u34Var = u34.INSTANCE;
                y34Var.b(u34Var, "order");
                y34Var.b(u34Var, "textFilter");
                z6 = z4;
                y34Var.b(new w24(r55.Z(i34.b("LIKED_SONGS"), i34.b("YOUR_EPISODES_V2"))), "features");
                s22.a0(y34Var, "limit", new Integer(50));
                s22.a0(y34Var, "offset", new Integer(yc7Var.X));
                Boolean bool = Boolean.TRUE;
                s22.Z(y34Var, "flatten", bool);
                y34Var.b(u34Var, "folderUri");
                s22.Z(y34Var, "includeFoldersWhenFlattening", bool);
                x34 x34VarA = y34Var.a();
                tb8 tb8Var = new tb8((byte) 25);
                dg8Var2.h0 = str5;
                dg8Var2.i0 = str4;
                dg8Var2.j0 = linkedHashMap;
                dg8Var2.k0 = yc7Var;
                dg8Var2.l0 = z3;
                dg8Var2.m0 = i;
                dg8Var2.p0 = i4;
                String str8 = str5;
                objK = k(this, "libraryV3", x34VarA, tb8Var, dg8Var2, 12);
                if (objK != jm1Var) {
                    i5 = i;
                    yc7Var2 = yc7Var;
                    str7 = str8;
                    rh8 rh8Var2 = (rh8) objK;
                    ArrayList arrayList3 = rh8Var2.a;
                    int size2 = arrayList3.size();
                    int i62 = 0;
                    while (i62 < size2) {
                    }
                    int i72 = yc7Var2.X;
                    int i82 = rh8Var2.c;
                    int i92 = i72 + i82;
                    yc7Var2.X = i92;
                    if (i82 != 0) {
                    }
                    str5 = str7;
                    List listY22 = r55.Y(new kh8("spotify:collection:tracks", str5, null, "https://misc.scdn.co/liked-songs/liked-songs-640.jpg"));
                    Collection collectionValues22 = linkedHashMap.values();
                    collectionValues22.getClass();
                    ArrayList arrayList222 = new ArrayList();
                    while (r2.hasNext()) {
                    }
                    ArrayList arrayListB122 = i81.b1(listY22, arrayList222);
                    if (tt3.o0(this.a.g, str4)) {
                    }
                    return arrayListB122;
                }
                return jm1Var;
            }
            boolean z7 = dg8Var.l0;
            ig8 ig8Var2 = (ig8) dg8Var.i0;
            String str9 = dg8Var.h0;
            x32.R(objK);
            ig8Var = ig8Var2;
            z2 = z7;
            str3 = str9;
        }
        str2 = ig8Var.a.g;
        if (str2 == null) {
            throw new bi8(new wg8());
        }
        ypVar = this.s;
        if (ypVar == null) {
        }
        str4 = str2;
        str5 = str3;
        z3 = z2;
        linkedHashMap = new LinkedHashMap();
        yc7Var = new yc7();
        i = 0;
        dg8Var2 = dg8Var;
        if (i >= 20) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(2:120|41)(2:118|44)|114|45|(11:125|47|(1:49)|54|55|127|56|57|129|58|(4:61|122|62|63))|53|54|55|127|56|57|129|58|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x018b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x018c, code lost:
    
        r13 = r0;
        r11 = r2;
        r10 = r7;
        r15 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0190, code lost:
    
        r14 = r16;
        r2 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0195, code lost:
    
        r13 = r4;
        r0 = r14;
        r11 = r17;
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x019b, code lost:
    
        r10 = 3;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01ae, code lost:
    
        r12 = r0;
        r17 = r2;
        r7 = r10;
        r2 = r11;
        r6 = r13;
        r16 = r14;
        r13 = r4;
        r10 = 3;
        r0 = r15;
        r11 = r17;
        r9 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:125:0x0132, B:53:0x0145], limit reached: 127 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0204  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v14, types: [ci8, java.lang.String, tg8] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v3, types: [hg9, java.lang.Throwable, java.util.concurrent.CancellationException, ka4, qz1] */
    /* JADX WARN: Type inference failed for: r9v7, types: [ci8, java.lang.Throwable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x02a4 -> B:28:0x00b6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x01f4 -> B:82:0x01fc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, x34 x34Var, boolean z, boolean z2, h13 h13Var, fk1 fk1Var) throws Throwable {
        eg8 eg8Var;
        boolean z3;
        boolean z4;
        h13 h13Var2;
        int i;
        int i2;
        eg8 eg8Var2;
        String str2;
        x34 x34Var2;
        int i3;
        x34 x34Var3;
        h13 h13Var3;
        String str3;
        boolean z5;
        boolean z6;
        int i4;
        int i5;
        char c;
        h13 h13Var4;
        String str4;
        boolean z7;
        tg8 tg8Var;
        int i6;
        int i7;
        ?? r9;
        int i8;
        qz1 qz1Var;
        boolean z8;
        boolean z9;
        ci8 ci8Var;
        String str5;
        og8 og8Var;
        x34 x34Var4;
        boolean z10;
        eg8 eg8Var3;
        String str6;
        String str7;
        x34 x34Var5;
        h13 h13Var5;
        Object objC;
        Object objN;
        Map map;
        if (fk1Var instanceof eg8) {
            eg8Var = (eg8) fk1Var;
            int i9 = eg8Var.t0;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                eg8Var.t0 = i9 - Integer.MIN_VALUE;
            } else {
                eg8Var = new eg8(this, fk1Var);
            }
        }
        Object objL = eg8Var.r0;
        Object obj = jm1.X;
        int i10 = eg8Var.t0;
        char c2 = 3;
        int i11 = 1;
        int i12 = 2;
        ?? r92 = 0;
        boolean z11 = false;
        ?? r93 = 0;
        boolean z12 = false;
        if (i10 == 0) {
            x32.R(objL);
            z3 = z;
            z4 = z2;
            h13Var2 = h13Var;
            i = 0;
            i2 = 0;
            eg8Var2 = eg8Var;
            str2 = str;
            x34Var2 = x34Var;
            eg8Var2.h0 = str2;
            eg8Var2.i0 = x34Var2;
            eg8Var2.j0 = h13Var2;
            eg8Var2.k0 = r92;
            eg8Var2.l0 = r92;
            eg8Var2.m0 = r92;
            eg8Var2.n0 = z3;
            eg8Var2.o0 = z4;
            eg8Var2.p0 = i2;
            eg8Var2.q0 = i;
            eg8Var2.t0 = i11;
            objN = n(eg8Var2);
            if (objN != obj) {
            }
            return obj;
        }
        if (i10 == 1) {
            i5 = eg8Var.q0;
            i4 = eg8Var.p0;
            z7 = eg8Var.o0;
            z5 = eg8Var.n0;
            h13Var5 = eg8Var.j0;
            x34Var5 = eg8Var.i0;
            str7 = eg8Var.h0;
            x32.R(objL);
            ci8 ci8Var2 = (ci8) objL;
            String str8 = ci8Var2.b;
            eg8Var.h0 = str7;
            eg8Var.i0 = x34Var5;
            eg8Var.j0 = h13Var5;
            eg8Var.k0 = ci8Var2;
            eg8Var.n0 = z5;
            eg8Var.o0 = z7;
            eg8Var.p0 = i4;
            eg8Var.q0 = i5;
            eg8Var.t0 = i12;
            objC = c(str8, eg8Var);
            if (objC != obj) {
            }
            return obj;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                i5 = eg8Var.q0;
                i4 = eg8Var.p0;
                z7 = eg8Var.o0;
                z5 = eg8Var.n0;
                str3 = eg8Var.l0;
                h13Var3 = eg8Var.j0;
                x34Var3 = eg8Var.i0;
                str4 = eg8Var.h0;
                try {
                    try {
                        x32.R(objL);
                    } catch (xg8 unused) {
                        i3 = 1;
                        z6 = z7;
                        str2 = str4;
                        c = c2;
                        h13Var4 = h13Var3;
                        z8 = z11;
                        i7 = i5;
                        z3 = z5;
                        eg8Var2 = eg8Var;
                        x34Var2 = x34Var3;
                        r9 = z8;
                        i8 = i4 + 1;
                        this.f = r9;
                        this.g = r9;
                        qz1Var = this.j;
                        if (qz1Var != 0) {
                            qz1Var.j(r9);
                        }
                        this.j = r9;
                        if (i8 >= 2) {
                            if (str3 == null) {
                                throw new tg8("refused without client token", r9);
                            }
                            throw new wg8();
                        }
                        char c3 = c;
                        h13Var2 = h13Var4;
                        c2 = c3;
                        i = i7;
                        i12 = 2;
                        i2 = i8;
                        z4 = z6;
                        i11 = i3;
                        r92 = r9;
                        eg8Var2.h0 = str2;
                        eg8Var2.i0 = x34Var2;
                        eg8Var2.j0 = h13Var2;
                        eg8Var2.k0 = r92;
                        eg8Var2.l0 = r92;
                        eg8Var2.m0 = r92;
                        eg8Var2.n0 = z3;
                        eg8Var2.o0 = z4;
                        eg8Var2.p0 = i2;
                        eg8Var2.q0 = i;
                        eg8Var2.t0 = i11;
                        objN = n(eg8Var2);
                        if (objN != obj) {
                        }
                        return obj;
                    }
                } catch (tg8 e) {
                    h13Var4 = h13Var3;
                    tg8Var = e;
                    if (z7 || i5 != 0) {
                        throw tg8Var;
                    }
                    if (z5) {
                        rr5.Y(this.b, null, null, new ub7(this, null, (byte) 17), 3);
                        throw tg8Var;
                    }
                    eg8Var.h0 = str4;
                    eg8Var.i0 = x34Var3;
                    eg8Var.j0 = h13Var4;
                    eg8Var.k0 = null;
                    eg8Var.l0 = null;
                    eg8Var.m0 = tg8Var;
                    eg8Var.n0 = z5;
                    eg8Var.o0 = z7;
                    eg8Var.p0 = i4;
                    eg8Var.q0 = 1;
                    eg8Var.t0 = 4;
                    objL = l(z5, eg8Var);
                    if (objL != obj) {
                        h13 h13Var6 = h13Var4;
                        i6 = i4;
                        z4 = z7;
                        h13Var2 = h13Var6;
                        z3 = z5;
                        i = 1;
                        eg8Var2 = eg8Var;
                        x34Var2 = x34Var3;
                        if (!((Boolean) objL).booleanValue()) {
                        }
                        i2 = i6;
                        str2 = str4;
                        c2 = 3;
                        i11 = 1;
                        i12 = 2;
                        r92 = 0;
                        eg8Var2.h0 = str2;
                        eg8Var2.i0 = x34Var2;
                        eg8Var2.j0 = h13Var2;
                        eg8Var2.k0 = r92;
                        eg8Var2.l0 = r92;
                        eg8Var2.m0 = r92;
                        eg8Var2.n0 = z3;
                        eg8Var2.o0 = z4;
                        eg8Var2.p0 = i2;
                        eg8Var2.q0 = i;
                        eg8Var2.t0 = i11;
                        objN = n(eg8Var2);
                        if (objN != obj) {
                        }
                    }
                    return obj;
                }
                return h13Var3.b((h34) objL);
            }
            if (i10 != 4) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i13 = eg8Var.q0;
            int i14 = eg8Var.p0;
            boolean z13 = eg8Var.o0;
            boolean z14 = eg8Var.n0;
            tg8Var = eg8Var.m0;
            h13 h13Var7 = eg8Var.j0;
            x34 x34Var6 = eg8Var.i0;
            String str9 = eg8Var.h0;
            x32.R(objL);
            eg8Var2 = eg8Var;
            x34Var2 = x34Var6;
            str4 = str9;
            z4 = z13;
            i = i13;
            z3 = z14;
            i6 = i14;
            h13Var2 = h13Var7;
            if (!((Boolean) objL).booleanValue()) {
                if (this.p.get(str4) == null || tt3.o0(this.p.get(str4), ii8.a.get(str4))) {
                    throw tg8Var;
                }
                Map map2 = this.p;
                map2.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                linkedHashMap.remove(str4);
                int size = linkedHashMap.size();
                if (size != 0) {
                    map = linkedHashMap;
                    if (size == 1) {
                        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
                        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
                        mapSingletonMap.getClass();
                        map = mapSingletonMap;
                    }
                } else {
                    map = he2.X;
                }
                this.p = map;
            }
            i2 = i6;
            str2 = str4;
            c2 = 3;
            i11 = 1;
            i12 = 2;
            r92 = 0;
            eg8Var2.h0 = str2;
            eg8Var2.i0 = x34Var2;
            eg8Var2.j0 = h13Var2;
            eg8Var2.k0 = r92;
            eg8Var2.l0 = r92;
            eg8Var2.m0 = r92;
            eg8Var2.n0 = z3;
            eg8Var2.o0 = z4;
            eg8Var2.p0 = i2;
            eg8Var2.q0 = i;
            eg8Var2.t0 = i11;
            objN = n(eg8Var2);
            if (objN != obj) {
                str7 = str2;
                objL = objN;
                int i15 = i2;
                x34Var5 = x34Var2;
                eg8Var = eg8Var2;
                z5 = z3;
                i5 = i;
                h13Var5 = h13Var2;
                z7 = z4;
                i4 = i15;
                z12 = r92;
                ci8 ci8Var22 = (ci8) objL;
                String str82 = ci8Var22.b;
                eg8Var.h0 = str7;
                eg8Var.i0 = x34Var5;
                eg8Var.j0 = h13Var5;
                eg8Var.k0 = ci8Var22;
                eg8Var.n0 = z5;
                eg8Var.o0 = z7;
                eg8Var.p0 = i4;
                eg8Var.q0 = i5;
                eg8Var.t0 = i12;
                objC = c(str82, eg8Var);
                if (objC != obj) {
                    h13 h13Var8 = h13Var5;
                    ci8Var = ci8Var22;
                    objL = objC;
                    str4 = str7;
                    x34Var3 = x34Var5;
                    h13Var3 = h13Var8;
                    r93 = z12;
                    String str10 = (String) objL;
                    str5 = (String) this.p.get(str4);
                    if (str5 == null) {
                        str5 = (String) ii8.a.get(str4);
                    }
                    if (str5 != null) {
                        throw new tg8(u06.m("no id for ", str4), r93);
                    }
                    if (z5) {
                        try {
                        } catch (xg8 unused2) {
                            str3 = str10;
                            z6 = z7;
                            str2 = str4;
                            i3 = 1;
                            z11 = r93;
                            c = c2;
                            h13Var4 = h13Var3;
                            z8 = z11;
                            i7 = i5;
                            z3 = z5;
                            eg8Var2 = eg8Var;
                            x34Var2 = x34Var3;
                            r9 = z8;
                            i8 = i4 + 1;
                            this.f = r9;
                            this.g = r9;
                            qz1Var = this.j;
                            if (qz1Var != 0) {
                            }
                            this.j = r9;
                            if (i8 >= 2) {
                            }
                        }
                        og8Var = this.d;
                    } else {
                        try {
                        } catch (xg8 unused3) {
                            str3 = str10;
                            eg8 eg8Var4 = eg8Var;
                            z6 = z7;
                            z10 = z5;
                            x34Var4 = x34Var3;
                            c = c2;
                            h13Var4 = h13Var3;
                            i7 = i5;
                            str2 = str4;
                            eg8Var2 = eg8Var4;
                            boolean z15 = r93;
                            i3 = 1;
                            z3 = z10;
                            x34Var2 = x34Var4;
                            r9 = z15;
                            i8 = i4 + 1;
                            this.f = r9;
                            this.g = r9;
                            qz1Var = this.j;
                            if (qz1Var != 0) {
                            }
                            this.j = r9;
                            if (i8 >= 2) {
                            }
                        }
                        og8Var = this.c;
                    }
                    try {
                        try {
                        } catch (xg8 unused4) {
                            str3 = str10;
                            eg8 eg8Var5 = eg8Var;
                            z6 = z7;
                            z10 = z5;
                            h13Var4 = h13Var3;
                            x34Var4 = x34Var3;
                            i7 = i5;
                            str2 = str4;
                            eg8Var2 = eg8Var5;
                            boolean z16 = r93;
                        }
                    } catch (tg8 e2) {
                        eg8Var3 = eg8Var;
                        h13Var4 = h13Var3;
                        x34Var4 = x34Var3;
                        tg8Var = e2;
                    }
                    g76 g76Var = this.m;
                    if (g76Var != null) {
                        try {
                        } catch (xg8 unused5) {
                            str3 = str10;
                            z6 = z7;
                            h13Var4 = h13Var3;
                            str2 = str4;
                            z9 = r93;
                            c = 3;
                            i3 = 1;
                            z8 = z9;
                            i7 = i5;
                            z3 = z5;
                            eg8Var2 = eg8Var;
                            x34Var2 = x34Var3;
                            r9 = z8;
                            i8 = i4 + 1;
                            this.f = r9;
                            this.g = r9;
                            qz1Var = this.j;
                            if (qz1Var != 0) {
                            }
                            this.j = r9;
                            if (i8 >= 2) {
                            }
                        }
                        hi8 hi8Var = (hi8) g76Var.Y;
                        if (hi8Var != null) {
                            str6 = hi8Var.a;
                        }
                        eg8Var.h0 = str4;
                        eg8Var.i0 = x34Var3;
                        eg8Var.j0 = h13Var3;
                        eg8Var.k0 = r93;
                        eg8Var.l0 = str10;
                        eg8Var.n0 = z5;
                        eg8Var.o0 = z7;
                        eg8Var.p0 = i4;
                        eg8Var.q0 = i5;
                        eg8Var.t0 = 3;
                        h13 h13Var9 = h13Var3;
                        String str11 = str6;
                        h13Var4 = h13Var9;
                        boolean z17 = z7;
                        og8 og8Var2 = og8Var;
                        z6 = z17;
                        eg8Var3 = eg8Var;
                        z10 = z5;
                        ci8 ci8Var3 = ci8Var;
                        x34Var4 = x34Var3;
                        String str12 = str4;
                        str3 = str10;
                        objL = og8Var2.f(ci8Var3, str3, str11, str12, str5, x34Var4, eg8Var3);
                        if (objL != obj) {
                            z5 = z10;
                            h13Var3 = h13Var4;
                            z7 = z6;
                            str4 = str12;
                            x34Var3 = x34Var4;
                            eg8Var = eg8Var3;
                            try {
                            } catch (xg8 unused6) {
                                z6 = z7;
                                h13Var4 = h13Var3;
                                str2 = str4;
                                z9 = false;
                                c = 3;
                                i3 = 1;
                                z8 = z9;
                                i7 = i5;
                                z3 = z5;
                                eg8Var2 = eg8Var;
                                x34Var2 = x34Var3;
                                r9 = z8;
                                i8 = i4 + 1;
                                this.f = r9;
                                this.g = r9;
                                qz1Var = this.j;
                                if (qz1Var != 0) {
                                }
                                this.j = r9;
                                if (i8 >= 2) {
                                }
                            }
                            return h13Var3.b((h34) objL);
                        }
                    }
                    str6 = r93;
                    eg8Var.h0 = str4;
                    eg8Var.i0 = x34Var3;
                    eg8Var.j0 = h13Var3;
                    eg8Var.k0 = r93;
                    eg8Var.l0 = str10;
                    eg8Var.n0 = z5;
                    eg8Var.o0 = z7;
                    eg8Var.p0 = i4;
                    eg8Var.q0 = i5;
                    eg8Var.t0 = 3;
                    h13 h13Var92 = h13Var3;
                    String str112 = str6;
                    h13Var4 = h13Var92;
                    boolean z172 = z7;
                    og8 og8Var22 = og8Var;
                    z6 = z172;
                    eg8Var3 = eg8Var;
                    z10 = z5;
                    ci8 ci8Var32 = ci8Var;
                    x34Var4 = x34Var3;
                    String str122 = str4;
                    str3 = str10;
                    objL = og8Var22.f(ci8Var32, str3, str112, str122, str5, x34Var4, eg8Var3);
                    if (objL != obj) {
                    }
                }
            }
            return obj;
        }
        i5 = eg8Var.q0;
        i4 = eg8Var.p0;
        z7 = eg8Var.o0;
        z5 = eg8Var.n0;
        ci8Var = eg8Var.k0;
        h13Var3 = eg8Var.j0;
        x34Var3 = eg8Var.i0;
        str4 = eg8Var.h0;
        x32.R(objL);
        String str102 = (String) objL;
        str5 = (String) this.p.get(str4);
        if (str5 == null) {
        }
        if (str5 != null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(1:226)|117|118|214|119|(11:122|123|124|206|129|(1:131)|132|(1:134)(4:135|136|200|137)|138|112|(5:141|(4:144|(3:234|146|238)(1:237)|236|142)|235|148|(5:150|151|188|152|(5:155|156|160|172|(0)(0)))(4:159|160|172|(0)(0)))(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02b1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02b2, code lost:
    
        r9 = r24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0217 A[Catch: all -> 0x01f1, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x01f1, blocks: (B:114:0x025b, B:128:0x02b6, B:144:0x030a, B:146:0x031c, B:87:0x01e9, B:90:0x01ee, B:97:0x0207, B:100:0x0217, B:107:0x023a, B:109:0x0247), top: B:216:0x01e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x023a A[Catch: all -> 0x01f1, TRY_ENTER, TryCatch #15 {all -> 0x01f1, blocks: (B:114:0x025b, B:128:0x02b6, B:144:0x030a, B:146:0x031c, B:87:0x01e9, B:90:0x01ee, B:97:0x0207, B:100:0x0217, B:107:0x023a, B:109:0x0247), top: B:216:0x01e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x025b A[Catch: all -> 0x01f1, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x01f1, blocks: (B:114:0x025b, B:128:0x02b6, B:144:0x030a, B:146:0x031c, B:87:0x01e9, B:90:0x01ee, B:97:0x0207, B:100:0x0217, B:107:0x023a, B:109:0x0247), top: B:216:0x01e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02c9 A[Catch: all -> 0x02ed, TRY_LEAVE, TryCatch #10 {all -> 0x02ed, blocks: (B:129:0x02bb, B:132:0x02c0, B:135:0x02c9), top: B:206:0x02bb }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02f1 A[Catch: all -> 0x0363, TRY_ENTER, TryCatch #4 {all -> 0x0363, blocks: (B:112:0x0255, B:141:0x02f1, B:142:0x0304, B:148:0x0328, B:150:0x032e, B:95:0x0200, B:98:0x0210, B:104:0x0223, B:105:0x0234, B:111:0x024b), top: B:194:0x0200 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0102 A[Catch: all -> 0x0392, TRY_LEAVE, TryCatch #17 {all -> 0x0392, blocks: (B:172:0x037f, B:176:0x0389, B:43:0x00f5, B:46:0x0102), top: B:220:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0158 A[Catch: all -> 0x036e, TryCatch #11 {all -> 0x036e, blocks: (B:56:0x0150, B:59:0x0158, B:60:0x015e), top: B:208:0x0150 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0207 A[Catch: all -> 0x01f1, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x01f1, blocks: (B:114:0x025b, B:128:0x02b6, B:144:0x030a, B:146:0x031c, B:87:0x01e9, B:90:0x01ee, B:97:0x0207, B:100:0x0217, B:107:0x023a, B:109:0x0247), top: B:216:0x01e9 }] */
    /* JADX WARN: Type inference failed for: r4v10, types: [tg7] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v19, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r6v4, types: [mr5] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x029b -> B:123:0x02a5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:128:0x02b6 -> B:206:0x02bb). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(boolean z, fk1 fk1Var) {
        fg8 fg8Var;
        long j;
        boolean z2;
        mr5 mr5Var;
        long j2;
        Map map;
        mr5 mr5Var2;
        or5 or5Var;
        Map map2;
        boolean z3;
        ig8 ig8Var;
        Object objG;
        mr5 mr5Var3;
        Map map3;
        boolean z4;
        ig8 ig8Var2;
        long j3;
        hi8 hi8Var;
        Object next;
        String str;
        long j4;
        String str2;
        ig8 ig8Var3;
        boolean z5;
        ig8 ig8Var4;
        Map map4;
        mr5 mr5Var4;
        long j5;
        String str3;
        String str4;
        zc7 zc7Var;
        Iterator it;
        HashMap map5;
        ig8 ig8Var5;
        boolean z6;
        long j6;
        mr5 mr5Var5;
        Map map6;
        ig8 ig8Var6;
        zc7 zc7Var2;
        Iterator it2;
        boolean z7;
        long j7;
        Object tg7Var;
        bg8 bg8Var;
        String str5;
        mr5 mr5Var6;
        long j8;
        if (fk1Var instanceof fg8) {
            fg8Var = (fg8) fk1Var;
            int i = fg8Var.t0;
            if ((i & Integer.MIN_VALUE) != 0) {
                fg8Var.t0 = i - Integer.MIN_VALUE;
            } else {
                fg8Var = new fg8(this, fk1Var);
            }
        }
        fg8 fg8Var2 = fg8Var;
        Object objE = fg8Var2.r0;
        jm1 jm1Var = jm1.X;
        boolean z8 = false;
        switch (fg8Var2.t0) {
            case 0:
                j = 40;
                x32.R(objE);
                or5 or5Var2 = this.r;
                fg8Var2.i0 = or5Var2;
                z2 = z;
                fg8Var2.h0 = z2;
                fg8Var2.t0 = 1;
                if (or5Var2.d(fg8Var2) != jm1Var) {
                    mr5Var = or5Var2;
                    j2 = !z2 ? 1800000L : 600000L;
                    try {
                        if (System.currentTimeMillis() - this.q >= j2) {
                            return Boolean.valueOf(z8);
                        }
                        this.q = System.currentTimeMillis();
                        Map map7 = this.p;
                        try {
                            or5Var = this.n;
                            fg8Var2.i0 = mr5Var;
                            fg8Var2.j0 = map7;
                            fg8Var2.k0 = this;
                            fg8Var2.l0 = or5Var;
                            fg8Var2.m0 = null;
                            fg8Var2.h0 = z2;
                            fg8Var2.q0 = j2;
                            fg8Var2.t0 = 2;
                        } catch (Throwable unused) {
                            z8 = true;
                            map = map7;
                            mr5Var2 = mr5Var;
                            map3 = map;
                            mr5Var = mr5Var2;
                            if (tt3.o0(this.p, map3)) {
                            }
                            return Boolean.valueOf(z8);
                        }
                        if (or5Var.d(fg8Var2) != jm1Var) {
                            map2 = map7;
                            z3 = z2;
                            mr5Var2 = mr5Var;
                            ig8Var = this;
                            try {
                                ig8Var.m = null;
                                try {
                                    or5Var.j(null);
                                    fg8Var2.i0 = mr5Var2;
                                    fg8Var2.j0 = map2;
                                    fg8Var2.k0 = ig8Var;
                                    fg8Var2.l0 = null;
                                    fg8Var2.m0 = null;
                                    fg8Var2.h0 = z3;
                                    fg8Var2.q0 = j2;
                                    fg8Var2.t0 = 3;
                                    objG = ig8Var.g(fg8Var2);
                                } catch (Throwable unused2) {
                                    z8 = true;
                                    map = map2;
                                    map3 = map;
                                    mr5Var = mr5Var2;
                                    if (tt3.o0(this.p, map3)) {
                                    }
                                    return Boolean.valueOf(z8);
                                }
                                if (objG != jm1Var) {
                                    mr5Var3 = mr5Var2;
                                    map3 = map2;
                                    long j9 = j2;
                                    z4 = z3;
                                    ig8Var2 = ig8Var;
                                    j3 = j9;
                                    objE = objG;
                                    try {
                                        hi8Var = (hi8) objE;
                                    } catch (Throwable unused3) {
                                        z8 = z;
                                    }
                                    if (hi8Var != null) {
                                        z8 = true;
                                        mr5Var = mr5Var3;
                                        if (tt3.o0(this.p, map3)) {
                                            z8 = false;
                                        }
                                        return Boolean.valueOf(z8);
                                    }
                                    Iterator it3 = hi8Var.b.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            try {
                                                next = it3.next();
                                                try {
                                                    z = rp8.R((String) next, "/web-player.", false) ? true : true;
                                                } catch (Throwable unused4) {
                                                    map = map3;
                                                    mr5Var2 = mr5Var3;
                                                    z8 = true;
                                                    map3 = map;
                                                    mr5Var = mr5Var2;
                                                    if (tt3.o0(this.p, map3)) {
                                                    }
                                                    return Boolean.valueOf(z8);
                                                }
                                            } catch (Throwable unused5) {
                                                map = map3;
                                                mr5Var2 = mr5Var3;
                                                z8 = z;
                                                map3 = map;
                                                mr5Var = mr5Var2;
                                                if (tt3.o0(this.p, map3)) {
                                                }
                                                return Boolean.valueOf(z8);
                                            }
                                        } else {
                                            next = null;
                                        }
                                    }
                                    try {
                                        str = (String) next;
                                    } catch (Throwable unused6) {
                                        z8 = true;
                                        map = map3;
                                        mr5Var2 = mr5Var3;
                                        map3 = map;
                                        mr5Var = mr5Var2;
                                        if (tt3.o0(this.p, map3)) {
                                        }
                                        return Boolean.valueOf(z8);
                                    }
                                    if (str == null) {
                                        j4 = j3;
                                        map4 = map3;
                                        mr5Var2 = mr5Var3;
                                        str3 = null;
                                        HashMap map8 = new HashMap();
                                        if (str3 != null) {
                                        }
                                        zc7Var = new zc7();
                                        zc7Var.X = 12582912 - (str3 != null ? str3.length() : 0);
                                        Map map9 = ii8.a;
                                        List listA = ii8.a(hi8Var, str3);
                                        ArrayList arrayList = new ArrayList();
                                        while (r0.hasNext()) {
                                        }
                                        it = arrayList.iterator();
                                        map5 = map8;
                                        ig8Var5 = ig8Var2;
                                        z6 = z4;
                                        j6 = j4;
                                        if (it.hasNext()) {
                                        }
                                        return Boolean.valueOf(z8);
                                    }
                                    try {
                                        og8 og8Var = ig8Var2.c;
                                        Duration durationOfSeconds = Duration.ofSeconds(j);
                                        fg8Var2.i0 = mr5Var3;
                                        fg8Var2.j0 = map3;
                                        fg8Var2.k0 = ig8Var2;
                                        fg8Var2.l0 = hi8Var;
                                        fg8Var2.m0 = str;
                                        fg8Var2.n0 = null;
                                        fg8Var2.h0 = z4;
                                        fg8Var2.q0 = j3;
                                        fg8Var2.t0 = 4;
                                        z5 = z4;
                                        ig8Var4 = ig8Var2;
                                        j4 = j3;
                                        try {
                                            objE = og8.e(og8Var, str, null, 12582912L, durationOfSeconds, fg8Var2, 2);
                                        } catch (Throwable th) {
                                            th = th;
                                            str2 = str;
                                            mr5Var2 = mr5Var3;
                                            z4 = z5;
                                            ig8Var3 = ig8Var4;
                                            hi8Var = hi8Var;
                                            try {
                                                ?? tg7Var2 = new tg7(th);
                                                ig8 ig8Var7 = ig8Var3;
                                                str = str2;
                                                ig8Var2 = ig8Var7;
                                                str4 = tg7Var2;
                                                map4 = map3;
                                                try {
                                                    if (str4 instanceof tg7) {
                                                    }
                                                    str3 = str4;
                                                    try {
                                                        HashMap map82 = new HashMap();
                                                        if (str3 != null) {
                                                        }
                                                        zc7Var = new zc7();
                                                        zc7Var.X = 12582912 - (str3 != null ? str3.length() : 0);
                                                        Map map92 = ii8.a;
                                                        List listA2 = ii8.a(hi8Var, str3);
                                                        ArrayList arrayList2 = new ArrayList();
                                                        while (r0.hasNext()) {
                                                        }
                                                        it = arrayList2.iterator();
                                                        map5 = map82;
                                                        ig8Var5 = ig8Var2;
                                                        z6 = z4;
                                                        j6 = j4;
                                                        if (it.hasNext()) {
                                                        }
                                                    } catch (Throwable unused7) {
                                                        z8 = true;
                                                        map = map4;
                                                        map3 = map;
                                                        mr5Var = mr5Var2;
                                                        if (tt3.o0(this.p, map3)) {
                                                        }
                                                        return Boolean.valueOf(z8);
                                                    }
                                                } catch (Throwable unused8) {
                                                    map = map4;
                                                    z8 = true;
                                                    map3 = map;
                                                    mr5Var = mr5Var2;
                                                    if (tt3.o0(this.p, map3)) {
                                                    }
                                                    return Boolean.valueOf(z8);
                                                }
                                            } catch (Throwable unused9) {
                                                map = map3;
                                                z8 = true;
                                                map3 = map;
                                                mr5Var = mr5Var2;
                                                if (tt3.o0(this.p, map3)) {
                                                }
                                                return Boolean.valueOf(z8);
                                            }
                                            return Boolean.valueOf(z8);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j4 = j3;
                                        ig8 ig8Var8 = ig8Var2;
                                        str2 = str;
                                        mr5Var2 = mr5Var3;
                                        ig8Var3 = ig8Var8;
                                    }
                                    if (objE != jm1Var) {
                                        str2 = str;
                                        map4 = map3;
                                        mr5Var4 = mr5Var3;
                                        z4 = z5;
                                        ig8Var3 = ig8Var4;
                                        hi8Var = hi8Var;
                                        j5 = j4;
                                        str4 = (String) objE;
                                        ig8 ig8Var9 = ig8Var3;
                                        str = str2;
                                        ig8Var2 = ig8Var9;
                                        j4 = j5;
                                        mr5Var2 = mr5Var4;
                                        if (str4 instanceof tg7) {
                                            str4 = null;
                                        }
                                        str3 = str4;
                                        HashMap map822 = new HashMap();
                                        if (str3 != null) {
                                            Map map10 = ii8.a;
                                            map822.putAll(ii8.c(str3));
                                        }
                                        zc7Var = new zc7();
                                        zc7Var.X = 12582912 - (str3 != null ? str3.length() : 0);
                                        Map map922 = ii8.a;
                                        List listA22 = ii8.a(hi8Var, str3);
                                        ArrayList arrayList22 = new ArrayList();
                                        for (Object obj : listA22) {
                                            if (!tt3.o0((String) obj, str)) {
                                                arrayList22.add(obj);
                                            }
                                        }
                                        it = arrayList22.iterator();
                                        map5 = map822;
                                        ig8Var5 = ig8Var2;
                                        z6 = z4;
                                        j6 = j4;
                                        if (it.hasNext()) {
                                            String str6 = (String) it.next();
                                            long j10 = zc7Var.X;
                                            if (j10 > 0) {
                                                try {
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    break;
                                                }
                                                og8 og8Var2 = ig8Var5.c;
                                                Duration durationOfSeconds2 = Duration.ofSeconds(j);
                                                fg8Var2.i0 = mr5Var2;
                                                fg8Var2.j0 = map4;
                                                fg8Var2.k0 = ig8Var5;
                                                fg8Var2.l0 = null;
                                                fg8Var2.m0 = null;
                                                fg8Var2.n0 = map5;
                                                fg8Var2.o0 = zc7Var;
                                                fg8Var2.p0 = it;
                                                fg8Var2.h0 = z6;
                                                fg8Var2.q0 = j6;
                                                fg8Var2.t0 = 5;
                                                fg8 fg8Var3 = fg8Var2;
                                                objE = og8.e(og8Var2, str6, null, j10, durationOfSeconds2, fg8Var3, 2);
                                                if (objE != jm1Var) {
                                                    try {
                                                        ig8 ig8Var10 = ig8Var5;
                                                        mr5Var5 = mr5Var2;
                                                        j7 = j6;
                                                        z7 = z6;
                                                        it2 = it;
                                                        zc7Var2 = zc7Var;
                                                        map6 = map4;
                                                        ig8Var6 = ig8Var10;
                                                        if (tg7Var instanceof tg7) {
                                                            tg7Var = null;
                                                        }
                                                        str5 = (String) tg7Var;
                                                        if (str5 != null) {
                                                            mr5Var6 = mr5Var2;
                                                            j8 = j6;
                                                        } else {
                                                            try {
                                                                zc7Var.X -= str5.length();
                                                                Map map11 = ii8.a;
                                                                map5.putAll(ii8.c(str5));
                                                            } catch (Throwable unused10) {
                                                                map = map4;
                                                                mr5Var2 = mr5Var6;
                                                                z8 = true;
                                                                map3 = map;
                                                                mr5Var = mr5Var2;
                                                                if (tt3.o0(this.p, map3)) {
                                                                }
                                                                return Boolean.valueOf(z8);
                                                            }
                                                            mr5Var6 = mr5Var2;
                                                            j8 = j6;
                                                        }
                                                        mr5Var2 = mr5Var6;
                                                        j6 = j8;
                                                    } catch (Throwable unused11) {
                                                        map = map4;
                                                        z8 = true;
                                                        map3 = map;
                                                        mr5Var = mr5Var2;
                                                        if (tt3.o0(this.p, map3)) {
                                                        }
                                                        return Boolean.valueOf(z8);
                                                    }
                                                    Iterator it4 = it2;
                                                    z6 = z7;
                                                    j6 = j7;
                                                    mr5Var2 = mr5Var5;
                                                    ig8Var5 = ig8Var6;
                                                    map4 = map6;
                                                    zc7Var = zc7Var2;
                                                    it = it4;
                                                    tg7Var = (String) objE;
                                                    if (it.hasNext()) {
                                                        Set setKeySet = ii8.a.keySet();
                                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                        for (Map.Entry entry : map5.entrySet()) {
                                                            if (setKeySet.contains((String) entry.getKey())) {
                                                                linkedHashMap.put(entry.getKey(), entry.getValue());
                                                            }
                                                        }
                                                        if (linkedHashMap.isEmpty()) {
                                                            z8 = true;
                                                            mr5Var3 = mr5Var2;
                                                            map3 = map4;
                                                            mr5Var = mr5Var3;
                                                            if (tt3.o0(this.p, map3)) {
                                                            }
                                                        } else {
                                                            ig8Var5.p = q65.j0(map4, linkedHashMap);
                                                            px1 px1Var = w32.a;
                                                            mw1 mw1Var = mw1.Z;
                                                            z8 = true;
                                                            z8 = true;
                                                            try {
                                                                bg8Var = new bg8(ig8Var5, null, z8 ? (byte) 1 : (byte) 0);
                                                                fg8Var2.i0 = mr5Var2;
                                                                fg8Var2.j0 = map4;
                                                                fg8Var2.k0 = null;
                                                                fg8Var2.l0 = null;
                                                                fg8Var2.m0 = null;
                                                                fg8Var2.n0 = null;
                                                                fg8Var2.o0 = null;
                                                                fg8Var2.p0 = null;
                                                                fg8Var2.h0 = z6;
                                                                fg8Var2.q0 = j6;
                                                                fg8Var2.t0 = 6;
                                                            } catch (Throwable unused12) {
                                                                map = map4;
                                                                map3 = map;
                                                                mr5Var = mr5Var2;
                                                                if (tt3.o0(this.p, map3)) {
                                                                }
                                                                return Boolean.valueOf(z8);
                                                            }
                                                            if (rr5.x0(mw1Var, bg8Var, fg8Var2) != jm1Var) {
                                                                map = map4;
                                                                map3 = map;
                                                                mr5Var3 = mr5Var2;
                                                                mr5Var = mr5Var3;
                                                                if (tt3.o0(this.p, map3)) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return Boolean.valueOf(z8);
                                    }
                                }
                            } finally {
                                try {
                                } catch (Throwable unused13) {
                                    map = map2;
                                    map3 = map;
                                    mr5Var = mr5Var2;
                                    if (tt3.o0(this.p, map3)) {
                                    }
                                    return Boolean.valueOf(z8);
                                }
                            }
                        }
                    } finally {
                        mr5Var.j(null);
                    }
                }
                return jm1Var;
            case 1:
                j = 40;
                z2 = fg8Var2.h0;
                mr5Var = fg8Var2.i0;
                x32.R(objE);
                if (!z2) {
                }
                if (System.currentTimeMillis() - this.q >= j2) {
                }
                break;
            case 2:
                j = 40;
                long j11 = fg8Var2.q0;
                boolean z9 = fg8Var2.h0;
                ?? r6 = (mr5) fg8Var2.l0;
                ig8 ig8Var11 = fg8Var2.k0;
                map2 = fg8Var2.j0;
                mr5 mr5Var7 = fg8Var2.i0;
                try {
                    x32.R(objE);
                    z3 = z9;
                    or5Var = r6;
                    j2 = j11;
                    ig8Var = ig8Var11;
                    mr5Var2 = mr5Var7;
                    ig8Var.m = null;
                    or5Var.j(null);
                    fg8Var2.i0 = mr5Var2;
                    fg8Var2.j0 = map2;
                    fg8Var2.k0 = ig8Var;
                    fg8Var2.l0 = null;
                    fg8Var2.m0 = null;
                    fg8Var2.h0 = z3;
                    fg8Var2.q0 = j2;
                    fg8Var2.t0 = 3;
                    objG = ig8Var.g(fg8Var2);
                    if (objG != jm1Var) {
                    }
                    return jm1Var;
                } catch (Throwable unused14) {
                    map = map2;
                    mr5Var2 = mr5Var7;
                    z8 = z;
                    map3 = map;
                    mr5Var = mr5Var2;
                    if (tt3.o0(this.p, map3)) {
                    }
                    return Boolean.valueOf(z8);
                }
            case 3:
                j = 40;
                j3 = fg8Var2.q0;
                z4 = fg8Var2.h0;
                ig8Var2 = fg8Var2.k0;
                Map map12 = fg8Var2.j0;
                mr5 mr5Var8 = fg8Var2.i0;
                try {
                    x32.R(objE);
                    map3 = map12;
                    mr5Var3 = mr5Var8;
                    hi8Var = (hi8) objE;
                    if (hi8Var != null) {
                    }
                } catch (Throwable unused15) {
                    map = map12;
                    mr5Var2 = mr5Var8;
                    z8 = z;
                    map3 = map;
                    mr5Var = mr5Var2;
                    if (tt3.o0(this.p, map3)) {
                    }
                    return Boolean.valueOf(z8);
                }
                break;
            case 4:
                j = 40;
                j5 = fg8Var2.q0;
                z4 = fg8Var2.h0;
                str2 = fg8Var2.m0;
                hi8Var = (hi8) fg8Var2.l0;
                ig8Var3 = fg8Var2.k0;
                map4 = fg8Var2.j0;
                mr5Var4 = fg8Var2.i0;
                try {
                    x32.R(objE);
                    str4 = (String) objE;
                    ig8 ig8Var92 = ig8Var3;
                    str = str2;
                    ig8Var2 = ig8Var92;
                    j4 = j5;
                    mr5Var2 = mr5Var4;
                } catch (Throwable th4) {
                    th = th4;
                    j4 = j5;
                    mr5Var2 = mr5Var4;
                    map3 = map4;
                    ?? tg7Var22 = new tg7(th);
                    ig8 ig8Var72 = ig8Var3;
                    str = str2;
                    ig8Var2 = ig8Var72;
                    str4 = tg7Var22;
                    map4 = map3;
                    if (str4 instanceof tg7) {
                    }
                    str3 = str4;
                    HashMap map8222 = new HashMap();
                    if (str3 != null) {
                    }
                    zc7Var = new zc7();
                    zc7Var.X = 12582912 - (str3 != null ? str3.length() : 0);
                    Map map9222 = ii8.a;
                    List listA222 = ii8.a(hi8Var, str3);
                    ArrayList arrayList222 = new ArrayList();
                    while (r0.hasNext()) {
                    }
                    it = arrayList222.iterator();
                    map5 = map8222;
                    ig8Var5 = ig8Var2;
                    z6 = z4;
                    j6 = j4;
                    if (it.hasNext()) {
                    }
                    return Boolean.valueOf(z8);
                }
                if (str4 instanceof tg7) {
                }
                str3 = str4;
                HashMap map82222 = new HashMap();
                if (str3 != null) {
                }
                zc7Var = new zc7();
                zc7Var.X = 12582912 - (str3 != null ? str3.length() : 0);
                Map map92222 = ii8.a;
                List listA2222 = ii8.a(hi8Var, str3);
                ArrayList arrayList2222 = new ArrayList();
                while (r0.hasNext()) {
                }
                it = arrayList2222.iterator();
                map5 = map82222;
                ig8Var5 = ig8Var2;
                z6 = z4;
                j6 = j4;
                if (it.hasNext()) {
                }
                return Boolean.valueOf(z8);
            case 5:
                j7 = fg8Var2.q0;
                z7 = fg8Var2.h0;
                it2 = fg8Var2.p0;
                zc7Var2 = fg8Var2.o0;
                map5 = fg8Var2.n0;
                ig8Var6 = fg8Var2.k0;
                j = 40;
                map6 = fg8Var2.j0;
                mr5Var5 = fg8Var2.i0;
                try {
                    x32.R(objE);
                } catch (Throwable th5) {
                    th = th5;
                    Iterator it5 = it2;
                    z6 = z7;
                    j6 = j7;
                    mr5Var2 = mr5Var5;
                    ig8Var5 = ig8Var6;
                    map4 = map6;
                    zc7Var = zc7Var2;
                    it = it5;
                    tg7Var = new tg7(th);
                    if (tg7Var instanceof tg7) {
                    }
                    str5 = (String) tg7Var;
                    if (str5 != null) {
                    }
                    mr5Var2 = mr5Var6;
                    j6 = j8;
                    if (it.hasNext()) {
                    }
                    return Boolean.valueOf(z8);
                }
                Iterator it42 = it2;
                z6 = z7;
                j6 = j7;
                mr5Var2 = mr5Var5;
                ig8Var5 = ig8Var6;
                map4 = map6;
                zc7Var = zc7Var2;
                it = it42;
                tg7Var = (String) objE;
                if (tg7Var instanceof tg7) {
                }
                str5 = (String) tg7Var;
                if (str5 != null) {
                }
                mr5Var2 = mr5Var6;
                j6 = j8;
                if (it.hasNext()) {
                }
                return Boolean.valueOf(z8);
            case 6:
                map = fg8Var2.j0;
                mr5Var2 = fg8Var2.i0;
                try {
                    x32.R(objE);
                    z8 = true;
                    map3 = map;
                    mr5Var3 = mr5Var2;
                    mr5Var = mr5Var3;
                } catch (Throwable unused16) {
                    z8 = z;
                    map3 = map;
                    mr5Var = mr5Var2;
                    if (tt3.o0(this.p, map3)) {
                    }
                    return Boolean.valueOf(z8);
                }
                if (tt3.o0(this.p, map3)) {
                }
                return Boolean.valueOf(z8);
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public final Object m(String str, zn znVar) {
        y34 y34Var = new y34();
        s22.b0(y34Var, "searchTerm", str);
        s22.a0(y34Var, "offset", new Integer(0));
        s22.a0(y34Var, "limit", new Integer(10));
        s22.a0(y34Var, "numberOfTopResults", new Integer(5));
        Boolean bool = Boolean.FALSE;
        s22.Z(y34Var, "includeAudiobooks", bool);
        s22.Z(y34Var, "includeArtistHasConcertsField", bool);
        s22.Z(y34Var, "includePreReleases", bool);
        s22.Z(y34Var, "includeLocalConcertsField", bool);
        s22.Z(y34Var, "includeAuthors", bool);
        return k(this, "searchDesktop", y34Var.a(), new tb8((byte) 27), znVar, 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0130, code lost:
    
        if (r0 == r8) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0102 A[Catch: all -> 0x010d, TryCatch #2 {all -> 0x010d, blocks: (B:50:0x00fe, B:52:0x0102, B:60:0x010f), top: B:77:0x00fe }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(fk1 fk1Var) throws bi8, NoSuchAlgorithmException {
        gg8 gg8Var;
        String str;
        String strQ0;
        or5 or5Var;
        or5 or5Var2;
        qz1 qz1VarV;
        if (fk1Var instanceof gg8) {
            gg8Var = (gg8) fk1Var;
            int i = gg8Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                gg8Var.m0 = i - Integer.MIN_VALUE;
            } else {
                gg8Var = new gg8(this, fk1Var);
            }
        }
        gg8 gg8Var2 = gg8Var;
        Object objA = gg8Var2.k0;
        jm1 jm1Var = jm1.X;
        int i2 = gg8Var2.m0;
        byte b = 3;
        ek1 ek1Var = null;
        try {
            if (i2 == 0) {
                x32.R(objA);
                ci8 ci8VarA = a();
                if (ci8VarA != null) {
                    return ci8VarA;
                }
                ai8 ai8Var = this.a;
                gg8Var2.m0 = 1;
                objA = ai8Var.a(gg8Var2);
                if (objA != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 == 1) {
                x32.R(objA);
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(objA);
                    return (ci8) objA;
                }
                or5Var = gg8Var2.j0;
                strQ0 = gg8Var2.i0;
                str = gg8Var2.h0;
                x32.R(objA);
                or5Var2 = or5Var;
                String str2 = str;
                try {
                    qz1VarV = this.j;
                    if (qz1VarV != null) {
                        if (!qz1VarV.d()) {
                            qz1VarV = null;
                        }
                        if (qz1VarV == null) {
                        }
                        or5Var2.j(null);
                        gg8Var2.h0 = null;
                        gg8Var2.i0 = null;
                        gg8Var2.j0 = null;
                        gg8Var2.m0 = 3;
                        objA = qz1VarV.g(gg8Var2);
                    }
                    qz1VarV = rr5.v(this.b, w32.a, new gb(this, str2, strQ0, ek1Var, (byte) 28, false), 2);
                    this.j = qz1VarV;
                    or5Var2.j(null);
                    gg8Var2.h0 = null;
                    gg8Var2.i0 = null;
                    gg8Var2.j0 = null;
                    gg8Var2.m0 = 3;
                    objA = qz1VarV.g(gg8Var2);
                } catch (Throwable th) {
                    or5Var2.j(null);
                    throw th;
                }
            }
            str = (String) objA;
            if (str == null) {
                throw new bi8(((Boolean) this.a.e.X.getValue()).booleanValue() ? new ug8("keystore", null) : new wg8());
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = str.getBytes(cx0.a);
            bytes.getClass();
            byte[] bArrDigest = messageDigest.digest(bytes);
            bArrDigest.getClass();
            strQ0 = i81.Q0(rt.d1(8, bArrDigest), "", null, null, new hg8(b), 30);
            hg9 hg9Var = this.k;
            if (hg9Var != null) {
                String str3 = (String) hg9Var.X;
                long jLongValue = ((Number) hg9Var.Y).longValue();
                yg8 yg8Var = (yg8) hg9Var.Z;
                if (tt3.o0(str3, strQ0) && !(yg8Var instanceof vg8) && System.currentTimeMillis() - jLongValue < 60000) {
                    throw new bi8(yg8Var);
                }
            }
            or5Var = this.i;
            gg8Var2.h0 = str;
            gg8Var2.i0 = strQ0;
            gg8Var2.j0 = or5Var;
            gg8Var2.m0 = 2;
            if (or5Var.d(gg8Var2) != jm1Var) {
                or5Var2 = or5Var;
                String str22 = str;
                qz1VarV = this.j;
                if (qz1VarV != null) {
                }
                qz1VarV = rr5.v(this.b, w32.a, new gb(this, str22, strQ0, ek1Var, (byte) 28, false), 2);
                this.j = qz1VarV;
                or5Var2.j(null);
                gg8Var2.h0 = null;
                gg8Var2.i0 = null;
                gg8Var2.j0 = null;
                gg8Var2.m0 = 3;
                objA = qz1VarV.g(gg8Var2);
            }
            return jm1Var;
        } catch (CancellationException e) {
            throw e;
        } catch (yg8 e2) {
            throw new bi8(e2);
        } catch (Exception e3) {
            throw new bi8(new ug8("token", e3));
        }
    }
}

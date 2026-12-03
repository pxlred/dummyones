package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ln4 {
    public static final ln4 a = new ln4();
    public static final ck1 b = r55.h(bi1.I(ur8.a(), w32.a.F0(1)));
    public static final sj8 c;
    public static final sj8 d;
    public static final sj8 e;
    public static final sj8 f;
    public static final sj8 g;
    public static final sj8 h;
    public static volatile long i;
    public static final sj8 j;
    public static final sj8 k;
    public static final sj8 l;
    public static final sj8 m;
    public static volatile boolean n;
    public static volatile long o;
    public static final LinkedHashSet p;
    public static yi8 q;
    public static volatile b87 r;
    public static volatile bq s;
    public static sy5 t;
    public static final AtomicLong u;
    public static final et v;
    public static final HashMap w;
    public static final CopyOnWriteArrayList x;

    static {
        sj8 sj8VarK = k75.k(en4.X);
        c = sj8VarK;
        d = sj8VarK;
        sj8 sj8VarK2 = k75.k(null);
        e = sj8VarK2;
        f = sj8VarK2;
        sj8 sj8VarK3 = k75.k(0);
        g = sj8VarK3;
        h = sj8VarK3;
        sj8 sj8VarK4 = k75.k(null);
        j = sj8VarK4;
        k = sj8VarK4;
        sj8 sj8VarK5 = k75.k(kp4.f);
        l = sj8VarK5;
        m = sj8VarK5;
        o = -1L;
        p = new LinkedHashSet();
        u = new AtomicLong(1L);
        v = new et();
        w = new HashMap();
        x = new CopyOnWriteArrayList();
    }

    public static void b(bq bqVar, String str) {
        bqVar.getClass();
        s = bqVar;
        LinkedHashSet linkedHashSet = p;
        synchronized (linkedHashSet) {
            linkedHashSet.add(str);
            yi8 yi8Var = q;
            if (yi8Var == null || !yi8Var.d()) {
                e.m(null);
                q = rr5.Y(b, null, null, new i6(bqVar, null, (byte) 17), 3);
            }
        }
    }

    public static void c(String str) {
        boolean zIsEmpty;
        b87 b87Var;
        LinkedHashSet linkedHashSet = p;
        synchronized (linkedHashSet) {
            linkedHashSet.remove(str);
            zIsEmpty = linkedHashSet.isEmpty();
        }
        if (!zIsEmpty || (b87Var = r) == null) {
            return;
        }
        b87Var.b(1000, null);
    }

    public static /* synthetic */ Object e(h13 h13Var, long j2, h13 h13Var2, fk1 fk1Var, int i2) {
        if ((i2 & 2) != 0) {
            j2 = 10000;
        }
        long j3 = j2;
        if ((i2 & 4) != 0) {
            h13Var2 = null;
        }
        return a.d(h13Var, j3, h13Var2, fk1Var);
    }

    public static boolean g(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(cx0.a);
        bytes.getClass();
        if (bytes.length > ((kp4) l.getValue()).b - 192) {
            Log.w("AuvalysLive", "frame too large, not sent");
            return false;
        }
        b87 b87Var = r;
        if (b87Var == null || c.getValue() != en4.Z) {
            return false;
        }
        ci0 ci0Var = ci0.h0;
        ci0 ci0VarG = zh0.g(str);
        synchronized (b87Var) {
            if (!b87Var.t && !b87Var.q) {
                long j2 = b87Var.p;
                byte[] bArr = ci0VarG.X;
                if (bArr.length + j2 > 16777216) {
                    b87Var.b(1001, null);
                    return false;
                }
                b87Var.p = j2 + bArr.length;
                b87Var.o.add(new z77(ci0VarG));
                b87Var.f();
                return true;
            }
            return false;
        }
    }

    public static long h() {
        return SystemClock.elapsedRealtime() + i;
    }

    public static void i() {
        rr5.Y(b, null, null, new kn4(2, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j2, fk1 fk1Var) {
        hn4 hn4Var;
        if (fk1Var instanceof hn4) {
            hn4Var = (hn4) fk1Var;
            int i2 = hn4Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hn4Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                hn4Var = new hn4(this, fk1Var);
            }
        }
        Object objX = hn4Var.h0;
        int i3 = hn4Var.j0;
        ek1 ek1Var = null;
        boolean z = true;
        if (i3 == 0) {
            x32.R(objX);
            if (c.getValue() != en4.Z) {
                b7 b7Var = new b7(2, ek1Var, (byte) 10);
                hn4Var.j0 = 1;
                objX = c0a.x(j2, b7Var, hn4Var);
                jm1 jm1Var = jm1.X;
                if (objX == jm1Var) {
                    return jm1Var;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i3 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(objX);
        if (objX == null) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(h13 h13Var, long j2, h13 h13Var2, fk1 fk1Var) throws Throwable {
        in4 in4Var;
        gn4 gn4Var;
        if (fk1Var instanceof in4) {
            in4Var = (in4) fk1Var;
            int i2 = in4Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                in4Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                in4Var = new in4(this, fk1Var);
            }
        }
        Object objX = in4Var.i0;
        int i3 = in4Var.k0;
        CopyOnWriteArrayList copyOnWriteArrayList = x;
        ek1 ek1Var = null;
        if (i3 != 0) {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gn4Var = in4Var.h0;
            try {
                x32.R(objX);
                copyOnWriteArrayList.remove(gn4Var);
                return objX;
            } catch (Throwable th) {
                th = th;
                copyOnWriteArrayList.remove(gn4Var);
                throw th;
            }
        }
        x32.R(objX);
        String strI = um2.i("a", u.getAndIncrement());
        gn4 gn4Var2 = new gn4(strI, h13Var2, new ed1());
        copyOnWriteArrayList.add(gn4Var2);
        try {
            if (!g((String) h13Var.b(strI))) {
                copyOnWriteArrayList.remove(gn4Var2);
                return null;
            }
            j9 j9Var = new j9(gn4Var2, ek1Var, (byte) 19);
            in4Var.h0 = gn4Var2;
            in4Var.k0 = 1;
            objX = c0a.x(j2, j9Var, in4Var);
            jm1 jm1Var = jm1.X;
            if (objX == jm1Var) {
                return jm1Var;
            }
            gn4Var = gn4Var2;
            copyOnWriteArrayList.remove(gn4Var);
            return objX;
        } catch (Throwable th2) {
            th = th2;
            gn4Var = gn4Var2;
            copyOnWriteArrayList.remove(gn4Var);
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:95|(7:398|101|(1:103)(1:107)|109|(1:111)|112|(3:115|(1:117)(1:118)|(3:120|(1:123)|(17:128|(2:138|(3:140|(1:142)(1:143)|(3:145|(1:148)|(3:153|(1:155)(1:156)|(3:158|(1:161)|(0)(1:167))))))(5:130|(1:132)(1:133)|134|(1:136)|137)|(2:169|(1:171))|172|(5:174|(1:176)(1:177)|178|(2:180|(1:182))|183)(2:184|(3:186|402|(3:192|(1:198)(1:197)|(6:201|(2:202|(1:204)(1:426))|205|(1:207)(2:208|(2:211|(3:212|(1:214)(1:215)|216)))|218|(1:220))))(2:224|(2:226|(2:242|(2:244|241))(2:228|(2:237|(2:240|241))(2:230|(1:236))))))|245|(2:248|(1:250)(1:251))(1:247)|(1:(4:266|(2:267|(2:269|(2:425|423)(1:422))(2:420|274))|275|(1:277)))(4:253|(2:254|(2:256|(1:417)(1:419))(2:418|259))|260|(1:262))|400|278|279|282|(1:284)|404|285|289|(1:291)))))|97|(0)|172|(0)(0)|245|(0)(0)|(0)(0)|400|278|279|282|(0)|404|285|289|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0561, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0562, code lost:
    
        r9 = new defpackage.tg7(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x0584, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0585, code lost:
    
        r8 = new defpackage.tg7(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x0667, code lost:
    
        if (r0.d(r4, r1) == r2) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ff, code lost:
    
        if (r0 == r2) goto L348;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:140:0x0323, B:97:0x02a8], limit reached: 393 */
    /* JADX WARN: Path cross not found for [B:169:0x0377, B:172:0x0388], limit reached: 393 */
    /* JADX WARN: Path cross not found for [B:172:0x0388, B:169:0x0377], limit reached: 393 */
    /* JADX WARN: Path cross not found for [B:242:0x04d7, B:228:0x04b4], limit reached: 393 */
    /* JADX WARN: Path cross not found for [B:298:0x05c1, B:295:0x05b1], limit reached: 393 */
    /* JADX WARN: Path cross not found for [B:398:0x02b4, B:97:0x02a8], limit reached: 393 */
    /* JADX WARN: Path cross not found for [B:40:0x00cd, B:41:0x00cf], limit reached: 393 */
    /* JADX WARN: Path cross not found for [B:97:0x02a8, B:115:0x02d6], limit reached: 393 */
    /* JADX WARN: Path cross not found for [B:97:0x02a8, B:120:0x02e6], limit reached: 393 */
    /* JADX WARN: Path cross not found for [B:97:0x02a8, B:128:0x02f7], limit reached: 393 */
    /* JADX WARN: Path cross not found for [B:97:0x02a8, B:145:0x0333], limit reached: 393 */
    /* JADX WARN: Path cross not found for [B:97:0x02a8, B:153:0x0345], limit reached: 393 */
    /* JADX WARN: Path cross not found for [B:97:0x02a8, B:158:0x0355], limit reached: 393 */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x06fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0288 A[PHI: r0 r3 r4 r5 r9 r10 r12 r13 r14 r26
      0x0288: PHI (r0v13 java.lang.Object) = (r0v116 java.lang.Object), (r0v1 java.lang.Object) binds: [B:89:0x0284, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r3v3 int) = (r3v11 int), (r3v23 int) binds: [B:89:0x0284, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r4v2 bq) = (r4v4 bq), (r4v10 bq) binds: [B:89:0x0284, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r5v1 int) = (r5v14 int), (r5v23 int) binds: [B:89:0x0284, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r9v1 zf0) = (r9v26 zf0), (r9v43 zf0) binds: [B:89:0x0284, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r10v0 fn4) = (r10v6 fn4), (r10v33 fn4) binds: [B:89:0x0284, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r12v4 ??) = (r12v50 ??), (r12v44 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) binds: [B:89:0x0284, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r13v0 int) = (r13v12 int), (r13v19 int) binds: [B:89:0x0284, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r14v0 long) = (r14v1 long), (r14v8 long) binds: [B:89:0x0284, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x0288: PHI (r26v0 long) = (r26v1 long), (r26v4 long) binds: [B:89:0x0284, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0290  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v36, types: [ag7, h13, java.lang.Object, kg7, xf0] */
    /* JADX WARN: Type inference failed for: r12v4, types: [ek1, java.lang.Object, lm1, zl1] */
    /* JADX WARN: Type inference failed for: r12v40, types: [fn4, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r17v0, types: [b87, bq, fn4, java.lang.Long, java.lang.Object, java.lang.String, zf0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:292:0x05a1 -> B:88:0x026b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:297:0x05b9 -> B:88:0x026b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:305:0x05d4 -> B:88:0x026b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:349:0x06c9 -> B:350:0x06cd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(bq bqVar, fk1 fk1Var) {
        jn4 jn4Var;
        yi8 yi8Var;
        LinkedHashSet linkedHashSet;
        boolean zIsEmpty;
        bq bqVar2;
        bq bqVar3;
        int i2;
        long j2;
        long j3;
        int i3;
        fn4 fn4Var;
        zf0 zf0Var;
        int i4;
        bq bqVar4;
        int i5;
        boolean zIsEmpty2;
        int i6;
        zf0 zf0Var2;
        String str;
        int i7;
        String str2;
        Object tg7Var;
        String strA;
        String strA2;
        String strA3;
        Boolean boolB0;
        xo4 eu4Var;
        fn4 fn4Var2;
        Long l2;
        et etVar;
        Object next;
        String str3;
        Object next2;
        Throwable thA;
        Throwable thA2;
        Object next3;
        bq bqVar5;
        String strN;
        String strB;
        long j4;
        fn4 fn4Var3;
        String strC;
        bq bqVar6;
        LinkedHashSet linkedHashSet2;
        boolean zIsEmpty3;
        if (fk1Var instanceof jn4) {
            jn4Var = (jn4) fk1Var;
            int i8 = jn4Var.s0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                jn4Var.s0 = i8 - Integer.MIN_VALUE;
            } else {
                jn4Var = new jn4(this, fk1Var);
            }
        }
        Object objB = jn4Var.q0;
        jm1 jm1Var = jm1.X;
        int i9 = jn4Var.s0;
        int i10 = 2;
        long j5 = 0;
        int i11 = 1;
        ?? r12 = 0;
        ?? r122 = 0;
        ?? r123 = 0;
        boolean z = false;
        if (i9 == 0) {
            x32.R(objB);
            bqVar3 = bqVar;
            i2 = 0;
            linkedHashSet2 = p;
            synchronized (linkedHashSet2) {
            }
        } else if (i9 == 1) {
            j4 = jn4Var.p0;
            i4 = jn4Var.m0;
            bqVar6 = jn4Var.h0;
            x32.R(objB);
            bqVar5 = bqVar6;
            fn4Var3 = z;
            hr7 hr7Var = hr7.a;
            String strG = hr7Var.g();
            if (strG == null) {
            }
            strB = hr7Var.b();
            if (strN != null) {
            }
            sj8 sj8Var = e;
            Object obj = fn4.i0;
            sj8Var.getClass();
            sj8Var.n(fn4Var3, obj);
            yi8Var = fn4Var3;
            sj8 sj8Var2 = c;
            en4 en4Var = en4.X;
            sj8Var2.getClass();
            sj8Var2.n(yi8Var, en4Var);
            linkedHashSet = p;
            synchronized (linkedHashSet) {
            }
        } else if (i9 == 2) {
            j4 = jn4Var.p0;
            i4 = jn4Var.m0;
            strB = jn4Var.j0;
            strN = jn4Var.i0;
            bqVar5 = jn4Var.h0;
            x32.R(objB);
            hb8 hb8Var = (hb8) objB;
            if (hb8Var != null) {
                sj8 sj8Var3 = c;
                en4 en4Var2 = i4 == 0 ? en4.Y : en4.h0;
                sj8Var3.getClass();
                sj8Var3.n(r123, en4Var2);
                hg0 hg0VarC = rr5.c(Integer.MAX_VALUE, r123, r123, 6);
                r81 r81Var = new r81((byte) 14);
                r81Var.P(strN);
                r81Var.z("Authorization", "Bearer " + hb8Var.c);
                r81Var.z("User-Agent", strB);
                df7 df7VarM = r81Var.m();
                sy5 sy5Var = t;
                if (sy5Var == null) {
                    ta8 ta8Var = ta8.a;
                    bqVar5.getClass();
                    ry5 ry5VarA = ta8Var.c(bqVar5).a();
                    ry5VarA.d(j5, TimeUnit.MILLISECONDS);
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    timeUnit.getClass();
                    ry5VarA.z = zn9.b("interval", 30L, timeUnit);
                    sy5 sy5Var2 = new sy5(ry5VarA);
                    t = sy5Var2;
                    sy5Var = sy5Var2;
                }
                j2 = j5;
                b87 b87Var = new b87(yy8.h, df7VarM, new cj4(hg0VarC), new Random(), sy5Var.D0, sy5Var.E0);
                if (df7VarM.c.a("Sec-WebSocket-Extensions") != null) {
                    b87Var.c(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), r123);
                } else {
                    ry5 ry5VarA2 = sy5Var.a();
                    byte[] bArr = zn9.a;
                    ry5VarA2.e = new w57((byte) 18);
                    List list = b87.w;
                    list.getClass();
                    ArrayList arrayList = new ArrayList(list);
                    wz6 wz6Var = wz6.H2_PRIOR_KNOWLEDGE;
                    if (!arrayList.contains(wz6Var) && !arrayList.contains(wz6.HTTP_1_1)) {
                        w57.o("protocols must contain h2_prior_knowledge or http/1.1: ", arrayList);
                        return r123;
                    }
                    if (arrayList.contains(wz6Var) && arrayList.size() > 1) {
                        w57.o("protocols containing h2_prior_knowledge cannot use other protocols: ", arrayList);
                        return r123;
                    }
                    if (arrayList.contains(wz6.HTTP_1_0)) {
                        w57.o("protocols must not contain http/1.0: ", arrayList);
                        return r123;
                    }
                    if (arrayList.contains(r123)) {
                        qi0.n("protocols must not contain null");
                        return null;
                    }
                    arrayList.remove(wz6.SPDY_3);
                    if (!arrayList.equals(ry5VarA2.r)) {
                        ry5VarA2.B = r123;
                    }
                    List listUnmodifiableList = Collections.unmodifiableList(arrayList);
                    listUnmodifiableList.getClass();
                    ry5VarA2.r = listUnmodifiableList;
                    sy5 sy5Var3 = new sy5(ry5VarA2);
                    r81 r81VarA = df7VarM.a();
                    r81VarA.z("Upgrade", "websocket");
                    r81VarA.z("Connection", "Upgrade");
                    r81VarA.z("Sec-WebSocket-Key", b87Var.f);
                    r81VarA.z("Sec-WebSocket-Version", "13");
                    r81VarA.z("Sec-WebSocket-Extensions", "permessage-deflate");
                    df7 df7VarM2 = r81VarA.m();
                    e77 e77Var = new e77(sy5Var3, df7VarM2, true);
                    b87Var.g = e77Var;
                    e77Var.d(new ya4(b87Var, df7VarM2));
                }
                r = b87Var;
                zf0Var = new zf0(hg0VarC);
                j3 = j4;
                fn4Var = r123;
                bqVar4 = bqVar5;
                i5 = 0;
                i3 = 0;
                str2 = r123;
                jn4Var.h0 = bqVar4;
                jn4Var.i0 = str2;
                jn4Var.j0 = str2;
                jn4Var.k0 = fn4Var;
                jn4Var.l0 = zf0Var;
                jn4Var.m0 = i4;
                jn4Var.p0 = j3;
                jn4Var.n0 = i3;
                jn4Var.o0 = i5;
                jn4Var.s0 = 3;
                objB = zf0Var.b(jn4Var);
                r122 = str2;
                if (objB != jm1Var) {
                }
                return jm1Var;
            }
            sj8 sj8Var4 = e;
            fn4 fn4Var4 = fn4.X;
            sj8Var4.getClass();
            sj8Var4.n(r123, fn4Var4);
            yi8Var = r123;
            sj8 sj8Var22 = c;
            en4 en4Var3 = en4.X;
            sj8Var22.getClass();
            sj8Var22.n(yi8Var, en4Var3);
            linkedHashSet = p;
            synchronized (linkedHashSet) {
            }
        } else if (i9 == 3) {
            i5 = jn4Var.o0;
            i3 = jn4Var.n0;
            j3 = jn4Var.p0;
            i4 = jn4Var.m0;
            zf0Var = jn4Var.l0;
            fn4Var = jn4Var.k0;
            bqVar4 = jn4Var.h0;
            x32.R(objB);
            j2 = 0;
            if (!((Boolean) objB).booleanValue()) {
                dn4 dn4Var = (dn4) zf0Var.c();
                if (dn4Var instanceof cn4) {
                    cn4 cn4Var = (cn4) dn4Var;
                    String str4 = cn4Var.a;
                    if (rp8.R(str4, "room.suggestion", false) && str4.length() <= 524288) {
                        try {
                        } catch (Throwable th) {
                            tg7Var = new tg7(th);
                        }
                        Object objD = yo4.a.d(str4);
                        tg7Var = objD instanceof x34 ? (x34) objD : r122;
                        boolean z2 = tg7Var instanceof tg7;
                        Object obj2 = tg7Var;
                        if (z2) {
                            obj2 = r122;
                        }
                        x34 x34Var = (x34) obj2;
                        if (x34Var != null) {
                            Object obj3 = x34Var.get("t");
                            c44 c44Var = obj3 instanceof c44 ? (c44) obj3 : r122;
                            if (c44Var != null) {
                                if (!c44Var.b()) {
                                    c44Var = r122;
                                }
                                if (c44Var != null && (strA = c44Var.a()) != null) {
                                    if (strA.equals("room.suggestions")) {
                                        Object obj4 = x34Var.get("items");
                                        List listJ0 = v62.j0(obj4 instanceof w24 ? (w24) obj4 : r122);
                                        if (listJ0 == null) {
                                            listJ0 = ge2.X;
                                        }
                                        eu4Var = new fu4(listJ0);
                                    } else if (strA.equals("room.suggestion.result")) {
                                        Object obj5 = x34Var.get("id");
                                        c44 c44Var2 = obj5 instanceof c44 ? (c44) obj5 : r122;
                                        if (c44Var2 != null) {
                                            if (!c44Var2.b()) {
                                                c44Var2 = r122;
                                            }
                                            if (c44Var2 != null && (strA2 = c44Var2.a()) != null) {
                                                Object obj6 = x34Var.get("accepted");
                                                c44 c44Var3 = obj6 instanceof c44 ? (c44) obj6 : r122;
                                                if (c44Var3 != null) {
                                                    if (c44Var3.b()) {
                                                        c44Var3 = r122;
                                                    }
                                                    if (c44Var3 != null && (strA3 = c44Var3.a()) != null && (boolB0 = rp8.B0(strA3)) != null) {
                                                        eu4Var = new eu4(strA2, boolB0.booleanValue());
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (eu4Var == null) {
                                        p34 p34Var = yo4.a;
                                        eu4Var = yo4.c(cn4Var.a);
                                        if (eu4Var == null) {
                                            zf0Var2 = zf0Var;
                                            str = r122;
                                            i7 = i3;
                                        }
                                    }
                                    if (eu4Var instanceof wo4) {
                                        zf0Var2 = zf0Var;
                                        if (eu4Var instanceof po4) {
                                            po4 po4Var = (po4) eu4Var;
                                            long j6 = cn4Var.b;
                                            HashMap map = w;
                                            synchronized (map) {
                                                str = r122;
                                                i7 = i3;
                                                l2 = (Long) map.remove(Long.valueOf(po4Var.a));
                                            }
                                            if (l2 != null) {
                                                long jLongValue = l2.longValue();
                                                long j7 = j6 - jLongValue;
                                                Object zm4Var = (j7 < j2 || j7 > 60000) ? str : new zm4(j7, po4Var.b - ((j7 / 2) + jLongValue));
                                                if (zm4Var != null) {
                                                    v.addLast(zm4Var);
                                                    while (true) {
                                                        etVar = v;
                                                        if (etVar.Z <= 5) {
                                                            break;
                                                        }
                                                        etVar.removeFirst();
                                                    }
                                                    Iterator it = i81.s1(etVar).iterator();
                                                    if (it.hasNext()) {
                                                        next = it.next();
                                                        if (it.hasNext()) {
                                                            long j8 = ((zm4) next).a;
                                                            do {
                                                                Object next4 = it.next();
                                                                long j9 = j8;
                                                                j8 = ((zm4) next4).a;
                                                                if (j9 > j8) {
                                                                    next = next4;
                                                                } else {
                                                                    j8 = j9;
                                                                }
                                                            } while (it.hasNext());
                                                        }
                                                    } else {
                                                        next = str;
                                                    }
                                                    zm4 zm4Var2 = (zm4) next;
                                                    if (zm4Var2 != null) {
                                                        i = zm4Var2.b;
                                                        o = zm4Var2.a;
                                                        n = true;
                                                    }
                                                }
                                            }
                                        } else {
                                            str = r122;
                                            i7 = i3;
                                            if (eu4Var instanceof lo4) {
                                                String str5 = ((lo4) eu4Var).a;
                                                int iHashCode = str5.hashCode();
                                                if (iHashCode == -1396343010) {
                                                    if (str5.equals("banned")) {
                                                        fn4Var2 = fn4.Y;
                                                        fn4Var = fn4Var2;
                                                    }
                                                } else if (iHashCode == -430332880) {
                                                    if (str5.equals("replaced")) {
                                                        fn4Var2 = fn4.Z;
                                                        fn4Var = fn4Var2;
                                                    }
                                                } else if (iHashCode == 3035641 && str5.equals("busy")) {
                                                    i5 = 1;
                                                }
                                            }
                                        }
                                    } else {
                                        v.clear();
                                        sj8 sj8Var5 = c;
                                        en4 en4Var4 = en4.Z;
                                        sj8Var5.getClass();
                                        sj8Var5.n(r122, en4Var4);
                                        wo4 wo4Var = (wo4) eu4Var;
                                        j.m(wo4Var.c);
                                        sj8 sj8Var6 = l;
                                        kp4 kp4Var = wo4Var.d;
                                        sj8Var6.getClass();
                                        sj8Var6.n(r122, kp4Var);
                                        ia8 ia8Var = wo4Var.b;
                                        if (ia8Var != null) {
                                            zf0Var2 = zf0Var;
                                            rr5.Y(b, r122, r122, new i53(bqVar4, ia8Var, r122, (byte) 15), 3);
                                        } else {
                                            zf0Var2 = zf0Var;
                                        }
                                        if (!n) {
                                            long j10 = wo4Var.a;
                                            if (j10 > j2) {
                                                i = j10 - cn4Var.b;
                                            }
                                        }
                                        i();
                                        sj8 sj8Var7 = g;
                                        sj8Var7.n(r122, new Integer(((Number) sj8Var7.getValue()).intValue() + 1));
                                        str = r122;
                                        i7 = i3;
                                        i4 = 0;
                                    }
                                    Object obj7 = dj9.a;
                                    CopyOnWriteArrayList copyOnWriteArrayList = x;
                                    boolean z3 = eu4Var instanceof no4;
                                    str3 = !z3 ? eu4Var instanceof lo4 ? ((lo4) eu4Var).b : str : ((no4) eu4Var).a;
                                    if (str3 != null) {
                                        Iterator it2 = copyOnWriteArrayList.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                next3 = str;
                                                break;
                                            }
                                            next3 = it2.next();
                                            if (((gn4) next3).a.equals(str3)) {
                                                break;
                                            }
                                        }
                                        gn4 gn4Var = (gn4) next3;
                                        if (gn4Var != null) {
                                            gn4Var.c.X(eu4Var);
                                        }
                                    } else if (!z3 && !(eu4Var instanceof lo4)) {
                                        Iterator it3 = copyOnWriteArrayList.iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                next2 = str;
                                                break;
                                            }
                                            next2 = it3.next();
                                            h13 h13Var = ((gn4) next2).b;
                                            if (h13Var != null && ((Boolean) h13Var.b(eu4Var)).booleanValue()) {
                                                break;
                                            }
                                        }
                                        gn4 gn4Var2 = (gn4) next2;
                                        if (gn4Var2 != null) {
                                            gn4Var2.c.X(eu4Var);
                                        }
                                    }
                                    gs4.a.m(eu4Var);
                                    Object tg7Var2 = obj7;
                                    thA = ug7.a(tg7Var2);
                                    if (thA != null) {
                                        Log.w("AuvalysLive", "room frame failed: ".concat(thA.getClass().getSimpleName()));
                                    }
                                    sl4 sl4Var = sl4.a;
                                    sl4.f(eu4Var);
                                    Object tg7Var3 = obj7;
                                    thA2 = ug7.a(tg7Var3);
                                    if (thA2 != null) {
                                        Log.w("AuvalysLive", "chat frame failed: ".concat(thA2.getClass().getSimpleName()));
                                    }
                                }
                            }
                        }
                    }
                    eu4Var = r122;
                    if (eu4Var == null) {
                    }
                    if (eu4Var instanceof wo4) {
                    }
                    Object obj72 = dj9.a;
                    CopyOnWriteArrayList copyOnWriteArrayList2 = x;
                    boolean z32 = eu4Var instanceof no4;
                    if (!z32) {
                    }
                    if (str3 != null) {
                    }
                    gs4.a.m(eu4Var);
                    Object tg7Var22 = obj72;
                    thA = ug7.a(tg7Var22);
                    if (thA != null) {
                    }
                    sl4 sl4Var2 = sl4.a;
                    sl4.f(eu4Var);
                    Object tg7Var32 = obj72;
                    thA2 = ug7.a(tg7Var32);
                    if (thA2 != null) {
                    }
                } else {
                    zf0Var2 = zf0Var;
                    str = r122;
                    i7 = i3;
                    if (dn4Var instanceof an4) {
                        if (((an4) dn4Var).a == 1013) {
                            zf0Var = zf0Var2;
                            i3 = i7;
                            str2 = str;
                            i5 = 1;
                        }
                        jn4Var.h0 = bqVar4;
                        jn4Var.i0 = str2;
                        jn4Var.j0 = str2;
                        jn4Var.k0 = fn4Var;
                        jn4Var.l0 = zf0Var;
                        jn4Var.m0 = i4;
                        jn4Var.p0 = j3;
                        jn4Var.n0 = i3;
                        jn4Var.o0 = i5;
                        jn4Var.s0 = 3;
                        objB = zf0Var.b(jn4Var);
                        r122 = str2;
                        if (objB != jm1Var) {
                        }
                        return jm1Var;
                    }
                    if (!(dn4Var instanceof bn4)) {
                        k91.d();
                        return str;
                    }
                    bn4 bn4Var = (bn4) dn4Var;
                    Integer num = bn4Var.a;
                    if (num != null && num.intValue() == 401) {
                        zf0Var = zf0Var2;
                        str2 = str;
                        i3 = 1;
                        jn4Var.h0 = bqVar4;
                        jn4Var.i0 = str2;
                        jn4Var.j0 = str2;
                        jn4Var.k0 = fn4Var;
                        jn4Var.l0 = zf0Var;
                        jn4Var.m0 = i4;
                        jn4Var.p0 = j3;
                        jn4Var.n0 = i3;
                        jn4Var.o0 = i5;
                        jn4Var.s0 = 3;
                        objB = zf0Var.b(jn4Var);
                        r122 = str2;
                        if (objB != jm1Var) {
                            if (!((Boolean) objB).booleanValue()) {
                                ?? r17 = r122;
                                int i12 = i3;
                                r = r17;
                                Iterator it4 = x.iterator();
                                it4.getClass();
                                while (it4.hasNext()) {
                                    gn4 gn4Var3 = (gn4) it4.next();
                                    gn4Var3.c.X(new lo4("offline", gn4Var3.a, r17));
                                }
                                if (i12 == 0) {
                                    if (fn4Var != null) {
                                        sj8 sj8Var8 = e;
                                        sj8Var8.getClass();
                                        sj8Var8.n(null, fn4Var);
                                        if (fn4Var == fn4.h0) {
                                            ta8 ta8Var2 = ta8.a;
                                            ta8.e.i(dj9.a);
                                        }
                                    } else {
                                        LinkedHashSet linkedHashSet3 = p;
                                        synchronized (linkedHashSet3) {
                                            zIsEmpty2 = linkedHashSet3.isEmpty();
                                        }
                                        if (!zIsEmpty2) {
                                            sj8 sj8Var9 = c;
                                            en4 en4Var5 = en4.h0;
                                            sj8Var9.getClass();
                                            sj8Var9.n(null, en4Var5);
                                            int iMax = i5 != 0 ? Math.max(i4, 4) : i4;
                                            long j11 = sd0.j[v62.B(iMax, 0, 5)];
                                            jn4Var.h0 = bqVar4;
                                            jn4Var.i0 = null;
                                            jn4Var.j0 = null;
                                            jn4Var.k0 = null;
                                            jn4Var.l0 = null;
                                            jn4Var.m0 = iMax;
                                            jn4Var.p0 = j3;
                                            jn4Var.n0 = i12;
                                            jn4Var.o0 = i5;
                                            jn4Var.s0 = 5;
                                            if (s38.z0(j11, jn4Var) != jm1Var) {
                                                i6 = iMax;
                                                bqVar3 = bqVar4;
                                                i2 = i6 + 1;
                                                j5 = j2;
                                                i10 = 2;
                                                i11 = 1;
                                                r12 = 0;
                                                linkedHashSet2 = p;
                                                synchronized (linkedHashSet2) {
                                                }
                                            }
                                        }
                                    }
                                    yi8Var = null;
                                    sj8 sj8Var222 = c;
                                    en4 en4Var32 = en4.X;
                                    sj8Var222.getClass();
                                    sj8Var222.n(yi8Var, en4Var32);
                                    linkedHashSet = p;
                                    synchronized (linkedHashSet) {
                                    }
                                } else {
                                    sj8 sj8Var10 = e;
                                    fn4 fn4Var5 = fn4.X;
                                    sj8Var10.getClass();
                                    sj8Var10.n(r17, fn4Var5);
                                    sj8 sj8Var11 = c;
                                    en4 en4Var6 = en4.X;
                                    sj8Var11.getClass();
                                    sj8Var11.n(r17, en4Var6);
                                    fb8 fb8Var = fb8.a;
                                    Context context = bqVar4.a;
                                    jn4Var.h0 = r17;
                                    jn4Var.i0 = r17;
                                    jn4Var.j0 = r17;
                                    jn4Var.k0 = r17;
                                    jn4Var.l0 = r17;
                                    jn4Var.m0 = i4;
                                    jn4Var.p0 = j3;
                                    jn4Var.n0 = i12;
                                    jn4Var.o0 = i5;
                                    jn4Var.s0 = 4;
                                }
                            }
                        }
                        return jm1Var;
                    }
                    Integer num2 = bn4Var.a;
                    if (num2 != null && num2.intValue() == 403 && tt3.o0(bn4Var.b, "need_account")) {
                        fn4Var = fn4.h0;
                    } else {
                        Integer num3 = bn4Var.a;
                        if (num3 != null && num3.intValue() == 403) {
                            fn4Var = fn4.Y;
                        }
                    }
                }
                zf0Var = zf0Var2;
                i3 = i7;
                str2 = str;
                jn4Var.h0 = bqVar4;
                jn4Var.i0 = str2;
                jn4Var.j0 = str2;
                jn4Var.k0 = fn4Var;
                jn4Var.l0 = zf0Var;
                jn4Var.m0 = i4;
                jn4Var.p0 = j3;
                jn4Var.n0 = i3;
                jn4Var.o0 = i5;
                jn4Var.s0 = 3;
                objB = zf0Var.b(jn4Var);
                r122 = str2;
                if (objB != jm1Var) {
                }
                return jm1Var;
            }
        } else {
            if (i9 != 4) {
                if (i9 != 5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6 = jn4Var.m0;
                bq bqVar7 = jn4Var.h0;
                x32.R(objB);
                j2 = 0;
                bqVar3 = bqVar7;
                i2 = i6 + 1;
                j5 = j2;
                i10 = 2;
                i11 = 1;
                r12 = 0;
                linkedHashSet2 = p;
                synchronized (linkedHashSet2) {
                    zIsEmpty3 = linkedHashSet2.isEmpty();
                    yi8Var = r12;
                }
                if (!zIsEmpty3) {
                    ta8 ta8Var3 = ta8.a;
                    long jCurrentTimeMillis = ta8.c - System.currentTimeMillis();
                    if (jCurrentTimeMillis > j5) {
                        jn4Var.h0 = bqVar3;
                        jn4Var.i0 = r12;
                        jn4Var.j0 = r12;
                        jn4Var.k0 = r12;
                        jn4Var.m0 = i2;
                        jn4Var.p0 = jCurrentTimeMillis;
                        jn4Var.s0 = i11;
                        if (s38.z0(jCurrentTimeMillis, jn4Var) != jm1Var) {
                            i4 = i2;
                            j4 = jCurrentTimeMillis;
                            bqVar6 = bqVar3;
                            z = r12;
                            bqVar5 = bqVar6;
                            fn4Var3 = z;
                            hr7 hr7Var2 = hr7.a;
                            String strG2 = hr7Var2.g();
                            strN = (strG2 == null || (strC = hr7Var2.c("server.live")) == null) ? fn4Var3 : u06.n("wss://", strG2, strC);
                            strB = hr7Var2.b();
                            if (strN != null || strB == null) {
                                sj8 sj8Var12 = e;
                                Object obj8 = fn4.i0;
                                sj8Var12.getClass();
                                sj8Var12.n(fn4Var3, obj8);
                                yi8Var = fn4Var3;
                            } else {
                                fb8 fb8Var2 = fb8.a;
                                Context context2 = bqVar5.a;
                                jn4Var.h0 = bqVar5;
                                jn4Var.i0 = strN;
                                jn4Var.j0 = strB;
                                jn4Var.k0 = fn4Var3;
                                jn4Var.m0 = i4;
                                jn4Var.p0 = j4;
                                jn4Var.s0 = i10;
                                objB = fb8Var2.b(context2, jn4Var);
                                r123 = fn4Var3;
                            }
                        }
                        return jm1Var;
                    }
                    i4 = i2;
                    j4 = jCurrentTimeMillis;
                    bqVar5 = bqVar3;
                    fn4Var3 = r12;
                    hr7 hr7Var22 = hr7.a;
                    String strG22 = hr7Var22.g();
                    if (strG22 == null) {
                        strB = hr7Var22.b();
                        if (strN != null) {
                        }
                        sj8 sj8Var122 = e;
                        Object obj82 = fn4.i0;
                        sj8Var122.getClass();
                        sj8Var122.n(fn4Var3, obj82);
                        yi8Var = fn4Var3;
                    }
                    strB = hr7Var22.b();
                    if (strN != null) {
                    }
                    sj8 sj8Var1222 = e;
                    Object obj822 = fn4.i0;
                    sj8Var1222.getClass();
                    sj8Var1222.n(fn4Var3, obj822);
                    yi8Var = fn4Var3;
                }
                sj8 sj8Var2222 = c;
                en4 en4Var322 = en4.X;
                sj8Var2222.getClass();
                sj8Var2222.n(yi8Var, en4Var322);
                linkedHashSet = p;
                synchronized (linkedHashSet) {
                    q = yi8Var;
                }
                synchronized (linkedHashSet) {
                    zIsEmpty = linkedHashSet.isEmpty();
                }
                if (!zIsEmpty && e.getValue() == null && (bqVar2 = s) != null) {
                    synchronized (linkedHashSet) {
                        try {
                            yi8 yi8Var2 = q;
                            if (yi8Var2 == null || !yi8Var2.d()) {
                                q = rr5.Y(b, null, null, new i6(bqVar2, null, (byte) 19), 3);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                return dj9.a;
            }
            x32.R(objB);
            yi8Var = null;
            sj8 sj8Var22222 = c;
            en4 en4Var3222 = en4.X;
            sj8Var22222.getClass();
            sj8Var22222.n(yi8Var, en4Var3222);
            linkedHashSet = p;
            synchronized (linkedHashSet) {
            }
        }
    }
}

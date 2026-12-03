package defpackage;

import android.util.Log;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rw8 {
    public static final rw8 a = new rw8();

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d4, code lost:
    
        if (defpackage.mj7.T0(r1, r9, r2) == r8) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, fk1 fk1Var) throws Exception {
        wv8 wv8Var;
        bq bqVar2 = bqVar;
        if (fk1Var instanceof wv8) {
            wv8Var = (wv8) fk1Var;
            int i = wv8Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wv8Var.k0 = i - Integer.MIN_VALUE;
            } else {
                wv8Var = new wv8(this, fk1Var);
            }
        }
        Object objB = wv8Var.i0;
        int i2 = wv8Var.k0;
        int i3 = 0;
        Object[] objArr = 0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objB);
            yv8 yv8Var = new yv8(bqVar2, ek1Var, objArr == true ? 1 : 0);
            wv8Var.h0 = bqVar2;
            wv8Var.k0 = 1;
            objB = uv8.b(yv8Var, wv8Var);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objB);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bqVar2 = wv8Var.h0;
        x32.R(objB);
        bq bqVar3 = bqVar2;
        x2a x2aVar = (x2a) objB;
        List list = x2aVar.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof yt) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            if (hashSet.add(((yt) obj2).a)) {
                arrayList2.add(obj2);
            }
        }
        f6 f6VarC = bqVar3.a().C();
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet hashSet2 = new HashSet();
        int size2 = arrayList2.size();
        while (i3 < size2) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            hashSet2.add(((yt) obj3).a);
        }
        AuvalysDatabase auvalysDatabaseA = bqVar3.a();
        xv8 xv8Var = new xv8(bqVar3, arrayList2, f6VarC, jCurrentTimeMillis, x2aVar, hashSet2, (ek1) null);
        wv8Var.h0 = null;
        wv8Var.k0 = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(f6 f6Var, String str, fk1 fk1Var) {
        zv8 zv8Var;
        f6 f6Var2;
        String str2;
        Object objV;
        if (fk1Var instanceof zv8) {
            zv8Var = (zv8) fk1Var;
            int i = zv8Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                zv8Var.l0 = i - Integer.MIN_VALUE;
            } else {
                zv8Var = new zv8(this, fk1Var);
            }
        }
        Object obj = zv8Var.j0;
        int i2 = zv8Var.l0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            zv8Var.h0 = f6Var;
            zv8Var.i0 = str;
            zv8Var.l0 = 1;
            Object objV2 = sd0.V(zv8Var, new w5(str, (byte) 16), f6Var.a, false, true);
            if (objV2 != jm1Var) {
                objV2 = dj9Var;
            }
            if (objV2 != jm1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = zv8Var.i0;
            f6Var2 = zv8Var.h0;
            x32.R(obj);
            zv8Var.h0 = null;
            zv8Var.i0 = null;
            zv8Var.l0 = 3;
            objV = sd0.V(zv8Var, new w5(str2, (byte) 15), f6Var2.a, false, true);
            if (objV != jm1Var) {
                objV = dj9Var;
            }
            return objV != jm1Var ? jm1Var : dj9Var;
        }
        str = zv8Var.i0;
        f6Var = zv8Var.h0;
        x32.R(obj);
        zv8Var.h0 = f6Var;
        zv8Var.i0 = str;
        zv8Var.l0 = 2;
        Object objV3 = sd0.V(zv8Var, new w5(str, (byte) 18), f6Var.a, false, true);
        if (objV3 != jm1Var) {
            objV3 = dj9Var;
        }
        if (objV3 != jm1Var) {
            String str3 = str;
            f6Var2 = f6Var;
            str2 = str3;
            zv8Var.h0 = null;
            zv8Var.i0 = null;
            zv8Var.l0 = 3;
            objV = sd0.V(zv8Var, new w5(str2, (byte) 15), f6Var2.a, false, true);
            if (objV != jm1Var) {
            }
            if (objV != jm1Var) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ea, code lost:
    
        if (defpackage.mj7.T0(r1, r11, r2) != r8) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1 A[LOOP:0: B:33:0x00bf->B:34:0x00c1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bq bqVar, fk1 fk1Var) throws Exception {
        aw8 aw8Var;
        qk6 qk6Var;
        bq bqVar2;
        ArrayList arrayList;
        int size;
        int i;
        bq bqVar3 = bqVar;
        if (fk1Var instanceof aw8) {
            aw8Var = (aw8) fk1Var;
            int i2 = aw8Var.m0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aw8Var.m0 = i2 - Integer.MIN_VALUE;
            } else {
                aw8Var = new aw8(this, fk1Var);
            }
        }
        Object objB = aw8Var.k0;
        int i3 = aw8Var.m0;
        byte b = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(objB);
            yv8 yv8Var = new yv8(bqVar3, ek1Var, b);
            aw8Var.h0 = bqVar3;
            aw8Var.m0 = 1;
            objB = uv8.b(yv8Var, aw8Var);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (i3 == 1) {
            bqVar3 = aw8Var.h0;
            x32.R(objB);
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    x32.R(objB);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ArrayList arrayList2 = aw8Var.j0;
            qk6Var = aw8Var.i0;
            bqVar2 = aw8Var.h0;
            x32.R(objB);
            arrayList = arrayList2;
            qk6 qk6Var2 = qk6Var;
            f6 f6VarC = bqVar2.a().C();
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashSet hashSet = new HashSet();
            size = arrayList.size();
            i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hashSet.add(((oc9) obj).a);
            }
            AuvalysDatabase auvalysDatabaseA = bqVar2.a();
            bw8 bw8Var = new bw8(arrayList, f6VarC, jCurrentTimeMillis, qk6Var2, hashSet, null, (byte) 0);
            aw8Var.h0 = null;
            aw8Var.i0 = null;
            aw8Var.j0 = null;
            aw8Var.m0 = 3;
        }
        qk6Var = (qk6) objB;
        List list = qk6Var.b;
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (hashSet2.add(((oc9) obj2).a)) {
                arrayList3.add(obj2);
            }
        }
        aw8Var.h0 = bqVar3;
        aw8Var.i0 = qk6Var;
        aw8Var.j0 = arrayList3;
        aw8Var.m0 = 2;
        px1 px1Var = w32.a;
        if (rr5.x0(mw1.Z, new el8(bqVar3, arrayList3, ek1Var, b), aw8Var) != jm1Var) {
            bqVar2 = bqVar3;
            arrayList = arrayList3;
            qk6 qk6Var22 = qk6Var;
            f6 f6VarC2 = bqVar2.a().C();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            HashSet hashSet3 = new HashSet();
            size = arrayList.size();
            i = 0;
            while (i < size) {
            }
            AuvalysDatabase auvalysDatabaseA2 = bqVar2.a();
            bw8 bw8Var2 = new bw8(arrayList, f6VarC2, jCurrentTimeMillis2, qk6Var22, hashSet3, null, (byte) 0);
            aw8Var.h0 = null;
            aw8Var.i0 = null;
            aw8Var.j0 = null;
            aw8Var.m0 = 3;
        }
        return jm1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0141, code lost:
    
        if (k(r7, r10, r3) == r8) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0141 -> B:33:0x0144). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(bq bqVar, boolean z, fk1 fk1Var) {
        cw8 cw8Var;
        boolean z2;
        int i;
        Iterator it;
        g76 g76Var;
        int i2;
        Iterator it2;
        bq bqVar2;
        boolean z3;
        int i3;
        int i4;
        bq bqVar3 = bqVar;
        if (fk1Var instanceof cw8) {
            cw8Var = (cw8) fk1Var;
            int i5 = cw8Var.p0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                cw8Var.p0 = i5 - Integer.MIN_VALUE;
            } else {
                cw8Var = new cw8(this, fk1Var);
            }
        }
        Object obj = cw8Var.n0;
        int i6 = cw8Var.p0;
        byte b = 2;
        byte b2 = 1;
        ek1 ek1Var = null;
        Object obj2 = jm1.X;
        if (i6 == 0) {
            x32.R(obj);
            z2 = z;
            i = 0;
            it = r55.Z(new g76("liked songs", new yv8(bqVar3, ek1Var, b)), new g76("library songs", new yv8(bqVar3, ek1Var, (byte) 3)), new g76("uploads", new yv8(bqVar3, ek1Var, (byte) 4)), new g76("saved albums", new yv8(bqVar3, ek1Var, (byte) 5)), new g76("uploaded albums", new yv8(bqVar3, ek1Var, (byte) 6)), new g76("artists", new yv8(bqVar3, ek1Var, (byte) 7)), new g76("podcasts", new yv8(bqVar3, ek1Var, (byte) 8)), new g76("episodes for later", new yv8(bqVar3, ek1Var, (byte) 9)), new g76("playlists", new t15(bqVar3, z2, ek1Var, b2))).iterator();
            if (it.hasNext()) {
            }
            return dj9.a;
        }
        if (i6 != 1) {
            if (i6 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i7 = cw8Var.l0;
            boolean z4 = cw8Var.k0;
            it2 = cw8Var.i0;
            bq bqVar4 = cw8Var.h0;
            x32.R(obj);
            z2 = z4;
            i2 = i7;
            bqVar3 = bqVar4;
            i = i2;
            it = it2;
            if (it.hasNext()) {
                i2 = i + 1;
                g76Var = (g76) it.next();
                if (((wq3) bqVar3.f.X).c()) {
                    if (i > 0) {
                        cw8Var.h0 = bqVar3;
                        cw8Var.i0 = it;
                        cw8Var.j0 = g76Var;
                        cw8Var.k0 = z2;
                        cw8Var.l0 = i2;
                        cw8Var.m0 = i;
                        cw8Var.p0 = 1;
                        if (s38.z0(50L, cw8Var) != obj2) {
                            bqVar2 = bqVar3;
                            i4 = i;
                            z3 = z2;
                            i3 = i2;
                            i2 = i3;
                            z2 = z3;
                            i = i4;
                            bqVar3 = bqVar2;
                            it2 = it;
                            String str = (String) g76Var.X;
                            h13 h13Var = (h13) g76Var.Y;
                            cw8Var.h0 = bqVar3;
                            cw8Var.i0 = it2;
                            cw8Var.j0 = null;
                            cw8Var.k0 = z2;
                            cw8Var.l0 = i2;
                            cw8Var.m0 = i;
                            cw8Var.p0 = 2;
                        }
                        return obj2;
                    }
                    it2 = it;
                    String str2 = (String) g76Var.X;
                    h13 h13Var2 = (h13) g76Var.Y;
                    cw8Var.h0 = bqVar3;
                    cw8Var.i0 = it2;
                    cw8Var.j0 = null;
                    cw8Var.k0 = z2;
                    cw8Var.l0 = i2;
                    cw8Var.m0 = i;
                    cw8Var.p0 = 2;
                }
            }
            return dj9.a;
        }
        i4 = cw8Var.m0;
        i3 = cw8Var.l0;
        z3 = cw8Var.k0;
        g76Var = cw8Var.j0;
        it = cw8Var.i0;
        bqVar2 = cw8Var.h0;
        x32.R(obj);
        i2 = i3;
        z2 = z3;
        i = i4;
        bqVar3 = bqVar2;
        it2 = it;
        String str22 = (String) g76Var.X;
        h13 h13Var22 = (h13) g76Var.Y;
        cw8Var.h0 = bqVar3;
        cw8Var.i0 = it2;
        cw8Var.j0 = null;
        cw8Var.k0 = z2;
        cw8Var.l0 = i2;
        cw8Var.m0 = i;
        cw8Var.p0 = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0110 A[LOOP:0: B:42:0x010e->B:43:0x0110, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bq bqVar, fk1 fk1Var) throws Exception {
        dw8 dw8Var;
        x2a x2aVar;
        bq bqVar2;
        ArrayList arrayList;
        int size;
        int i;
        AuvalysDatabase auvalysDatabaseA;
        ew8 ew8Var;
        w98 w98Var;
        HashSet hashSet;
        int i2;
        bq bqVar3 = bqVar;
        if (fk1Var instanceof dw8) {
            dw8Var = (dw8) fk1Var;
            int i3 = dw8Var.p0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dw8Var.p0 = i3 - Integer.MIN_VALUE;
            } else {
                dw8Var = new dw8(this, fk1Var);
            }
        }
        Object objB = dw8Var.n0;
        int i4 = dw8Var.p0;
        byte b = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i4 == 0) {
            x32.R(objB);
            yv8 yv8Var = new yv8(bqVar3, ek1Var, (byte) 10);
            dw8Var.h0 = bqVar3;
            dw8Var.p0 = 1;
            objB = uv8.b(yv8Var, dw8Var);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = dw8Var.m0;
                hashSet = dw8Var.l0;
                w98Var = dw8Var.k0;
                x32.R(objB);
                if (i2 != 0) {
                    w98Var.c("library", hashSet);
                }
                return dj9.a;
            }
            ArrayList arrayList2 = dw8Var.j0;
            x2aVar = dw8Var.i0;
            bqVar2 = dw8Var.h0;
            x32.R(objB);
            arrayList = arrayList2;
            f6 f6VarC = bqVar2.a().C();
            w98 w98VarO = w98.b.o(bqVar2.a);
            Set setB = w98VarO.b("library");
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashSet hashSet2 = new HashSet();
            size = arrayList.size();
            i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hashSet2.add(((oc9) obj).a);
            }
            boolean z = (x2aVar.b || arrayList.isEmpty()) ? false : true;
            auvalysDatabaseA = bqVar2.a();
            ew8Var = new ew8(arrayList, f6VarC, jCurrentTimeMillis, z, setB, hashSet2, null);
            boolean z2 = z;
            dw8Var.h0 = null;
            dw8Var.i0 = null;
            dw8Var.j0 = null;
            dw8Var.k0 = w98VarO;
            dw8Var.l0 = hashSet2;
            dw8Var.m0 = z2 ? 1 : 0;
            dw8Var.p0 = 3;
            if (mj7.T0(auvalysDatabaseA, ew8Var, dw8Var) != jm1Var) {
                w98Var = w98VarO;
                hashSet = hashSet2;
                i2 = z2 ? 1 : 0;
                if (i2 != 0) {
                }
                return dj9.a;
            }
            return jm1Var;
        }
        bqVar3 = dw8Var.h0;
        x32.R(objB);
        x2aVar = (x2a) objB;
        List list = x2aVar.a;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof oc9) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj3 = arrayList3.get(i5);
            i5++;
            if (!xk1.c(((oc9) obj3).a)) {
                arrayList4.add(obj3);
            }
        }
        HashSet hashSet3 = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList4.size();
        int i6 = 0;
        while (i6 < size3) {
            Object obj4 = arrayList4.get(i6);
            i6++;
            if (hashSet3.add(((oc9) obj4).a)) {
                arrayList5.add(obj4);
            }
        }
        dw8Var.h0 = bqVar3;
        dw8Var.i0 = x2aVar;
        dw8Var.j0 = arrayList5;
        dw8Var.p0 = 2;
        px1 px1Var = w32.a;
        if (rr5.x0(mw1.Z, new el8(bqVar3, arrayList5, ek1Var, b), dw8Var) != jm1Var) {
            bqVar2 = bqVar3;
            arrayList = arrayList5;
            f6 f6VarC2 = bqVar2.a().C();
            w98 w98VarO2 = w98.b.o(bqVar2.a);
            Set setB2 = w98VarO2.b("library");
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            HashSet hashSet22 = new HashSet();
            size = arrayList.size();
            i = 0;
            while (i < size) {
            }
            if (x2aVar.b) {
            }
            auvalysDatabaseA = bqVar2.a();
            ew8Var = new ew8(arrayList, f6VarC2, jCurrentTimeMillis2, z, setB2, hashSet22, null);
            boolean z22 = z;
            dw8Var.h0 = null;
            dw8Var.i0 = null;
            dw8Var.j0 = null;
            dw8Var.k0 = w98VarO2;
            dw8Var.l0 = hashSet22;
            dw8Var.m0 = z22 ? 1 : 0;
            dw8Var.p0 = 3;
            if (mj7.T0(auvalysDatabaseA, ew8Var, dw8Var) != jm1Var) {
            }
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00fa A[LOOP:0: B:38:0x00f8->B:39:0x00fa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(bq bqVar, fk1 fk1Var) throws Exception {
        fw8 fw8Var;
        qk6 qk6Var;
        bq bqVar2;
        ArrayList arrayList;
        w98 w98VarO;
        HashSet hashSet;
        int size;
        int i;
        AuvalysDatabase auvalysDatabaseA;
        xv8 xv8Var;
        qk6 qk6Var2;
        bq bqVar3 = bqVar;
        if (fk1Var instanceof fw8) {
            fw8Var = (fw8) fk1Var;
            int i2 = fw8Var.o0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fw8Var.o0 = i2 - Integer.MIN_VALUE;
            } else {
                fw8Var = new fw8(this, fk1Var);
            }
        }
        Object objB = fw8Var.m0;
        int i3 = fw8Var.o0;
        byte b = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(objB);
            yv8 yv8Var = new yv8(bqVar3, ek1Var, (byte) 11);
            fw8Var.h0 = bqVar3;
            fw8Var.o0 = 1;
            objB = uv8.b(yv8Var, fw8Var);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hashSet = fw8Var.l0;
                w98VarO = fw8Var.k0;
                qk6Var2 = fw8Var.i0;
                x32.R(objB);
                if (qk6Var2.c) {
                    w98VarO.c("liked", hashSet);
                }
                return dj9.a;
            }
            ArrayList arrayList2 = fw8Var.j0;
            qk6Var = fw8Var.i0;
            bqVar2 = fw8Var.h0;
            x32.R(objB);
            arrayList = arrayList2;
            qk6 qk6Var3 = qk6Var;
            f6 f6VarC = bqVar2.a().C();
            w98VarO = w98.b.o(bqVar2.a);
            Set setB = w98VarO.b("liked");
            long jCurrentTimeMillis = System.currentTimeMillis();
            hashSet = new HashSet();
            size = arrayList.size();
            i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hashSet.add(((oc9) obj).a);
            }
            auvalysDatabaseA = bqVar2.a();
            xv8Var = new xv8(arrayList, f6VarC, jCurrentTimeMillis, qk6Var3, setB, hashSet, (ek1) null);
            fw8Var.h0 = null;
            fw8Var.i0 = qk6Var3;
            fw8Var.j0 = null;
            fw8Var.k0 = w98VarO;
            fw8Var.l0 = hashSet;
            fw8Var.o0 = 3;
            if (mj7.T0(auvalysDatabaseA, xv8Var, fw8Var) != jm1Var) {
                qk6Var2 = qk6Var3;
                if (qk6Var2.c) {
                }
                return dj9.a;
            }
            return jm1Var;
        }
        bqVar3 = fw8Var.h0;
        x32.R(objB);
        qk6Var = (qk6) objB;
        List list = qk6Var.b;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (!xk1.c(((oc9) obj2).a)) {
                arrayList3.add(obj2);
            }
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj3 = arrayList3.get(i4);
            i4++;
            if (hashSet2.add(((oc9) obj3).a)) {
                arrayList4.add(obj3);
            }
        }
        fw8Var.h0 = bqVar3;
        fw8Var.i0 = qk6Var;
        fw8Var.j0 = arrayList4;
        fw8Var.o0 = 2;
        px1 px1Var = w32.a;
        if (rr5.x0(mw1.Z, new el8(bqVar3, arrayList4, ek1Var, b), fw8Var) != jm1Var) {
            bqVar2 = bqVar3;
            arrayList = arrayList4;
            qk6 qk6Var32 = qk6Var;
            f6 f6VarC2 = bqVar2.a().C();
            w98VarO = w98.b.o(bqVar2.a);
            Set setB2 = w98VarO.b("liked");
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            hashSet = new HashSet();
            size = arrayList.size();
            i = 0;
            while (i < size) {
            }
            auvalysDatabaseA = bqVar2.a();
            xv8Var = new xv8(arrayList, f6VarC2, jCurrentTimeMillis2, qk6Var32, setB2, hashSet, (ek1) null);
            fw8Var.h0 = null;
            fw8Var.i0 = qk6Var32;
            fw8Var.j0 = null;
            fw8Var.k0 = w98VarO;
            fw8Var.l0 = hashSet;
            fw8Var.o0 = 3;
            if (mj7.T0(auvalysDatabaseA, xv8Var, fw8Var) != jm1Var) {
            }
        }
        return jm1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [bq, f6, fk6, java.lang.String, qk6] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(bq bqVar, fk6 fk6Var, boolean z, fk1 fk1Var) throws Exception {
        gw8 gw8Var;
        long j;
        Object objA;
        String str;
        boolean z2;
        bq bqVar2;
        f6 f6Var;
        dj9 dj9Var;
        String str2;
        bq bqVar3;
        fk6 fk6Var2;
        boolean z3;
        long j2;
        qk6 qk6Var;
        Object objA2;
        qk6 qk6Var2;
        bq bqVar4;
        String str3;
        fk6 fk6Var3;
        f6 f6Var2;
        rk6 rk6Var;
        jm1 jm1Var;
        ?? r13;
        f6 f6Var3;
        fk6 fk6Var4 = fk6Var;
        if (fk1Var instanceof gw8) {
            gw8Var = (gw8) fk1Var;
            int i = gw8Var.q0;
            if ((i & Integer.MIN_VALUE) != 0) {
                gw8Var.q0 = i - Integer.MIN_VALUE;
            } else {
                gw8Var = new gw8(this, fk1Var);
            }
        }
        Object obj = gw8Var.o0;
        int i2 = gw8Var.q0;
        byte b = 4;
        dj9 dj9Var2 = dj9.a;
        ek1 ek1Var = null;
        jm1 jm1Var2 = jm1.X;
        if (i2 == 0) {
            j = 0;
            x32.R(obj);
            String str4 = fk6Var4.e;
            if (str4 == null) {
                return dj9Var2;
            }
            f6 f6VarC = bqVar.a().C();
            String str5 = fk6Var4.a;
            gw8Var.h0 = bqVar;
            gw8Var.i0 = fk6Var4;
            gw8Var.j0 = str4;
            gw8Var.k0 = f6VarC;
            gw8Var.m0 = z;
            gw8Var.q0 = 1;
            objA = f6VarC.a(str5, gw8Var);
            if (objA != jm1Var2) {
                str = str4;
                z2 = z;
                bqVar2 = bqVar;
                f6Var = f6VarC;
            }
            return jm1Var2;
        }
        if (i2 == 1) {
            j = 0;
            boolean z4 = gw8Var.m0;
            f6 f6Var4 = gw8Var.k0;
            String str6 = gw8Var.j0;
            fk6 fk6Var5 = gw8Var.i0;
            bqVar2 = gw8Var.h0;
            x32.R(obj);
            z2 = z4;
            fk6Var4 = fk6Var5;
            f6Var = f6Var4;
            str = str6;
            objA = obj;
        } else {
            if (i2 == 2) {
                j = 0;
                j2 = gw8Var.n0;
                z3 = gw8Var.m0;
                f6Var = gw8Var.k0;
                str2 = gw8Var.j0;
                fk6Var2 = gw8Var.i0;
                bq bqVar5 = gw8Var.h0;
                x32.R(obj);
                dj9Var = dj9Var2;
                bqVar3 = bqVar5;
                qk6Var = (qk6) obj;
                if (qk6Var.b.isEmpty()) {
                    Integer num = qk6Var.a.g;
                    if ((num != null ? num.intValue() : 0) > 0) {
                        return dj9Var;
                    }
                }
                String str7 = fk6Var2.a;
                gw8Var.h0 = bqVar3;
                gw8Var.i0 = fk6Var2;
                gw8Var.j0 = str2;
                gw8Var.k0 = f6Var;
                gw8Var.l0 = qk6Var;
                gw8Var.m0 = z3;
                gw8Var.n0 = j2;
                gw8Var.q0 = 3;
                objA2 = f6Var.a(str7, gw8Var);
                if (objA2 != jm1Var2) {
                    f6 f6Var5 = f6Var;
                    qk6Var2 = qk6Var;
                    obj = objA2;
                    bqVar4 = bqVar3;
                    str3 = str2;
                    fk6Var3 = fk6Var2;
                    f6Var2 = f6Var5;
                    rk6Var = (rk6) obj;
                    jm1Var = jm1Var2;
                    if ((rk6Var == null ? rk6Var.d : j) <= System.currentTimeMillis()) {
                    }
                }
                return jm1Var2;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        x32.R(obj);
                        return dj9Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = gw8Var.n0;
                z3 = gw8Var.m0;
                qk6Var2 = gw8Var.l0;
                f6 f6Var6 = gw8Var.k0;
                str3 = gw8Var.j0;
                fk6Var3 = gw8Var.i0;
                bqVar4 = gw8Var.h0;
                x32.R(obj);
                f6Var3 = f6Var6;
                dj9Var = dj9Var2;
                jm1Var = jm1Var2;
                r13 = 0;
                long j3 = j2;
                qk6 qk6Var3 = qk6Var2;
                String str8 = str3;
                fk6 fk6Var6 = fk6Var3;
                tj6 tj6VarW = bqVar4.a().w();
                AuvalysDatabase auvalysDatabaseA = bqVar4.a();
                hw8 hw8Var = new hw8(f6Var3, fk6Var6, tj6VarW, qk6Var3, str8, j3, null);
                gw8Var.h0 = r13;
                gw8Var.i0 = r13;
                gw8Var.j0 = r13;
                gw8Var.k0 = r13;
                gw8Var.l0 = r13;
                gw8Var.m0 = z3;
                gw8Var.n0 = j3;
                gw8Var.q0 = 5;
                return mj7.T0(auvalysDatabaseA, hw8Var, gw8Var) != jm1Var ? jm1Var : dj9Var;
            }
            long j4 = gw8Var.n0;
            z3 = gw8Var.m0;
            qk6 qk6Var4 = gw8Var.l0;
            f6Var2 = gw8Var.k0;
            String str9 = gw8Var.j0;
            j = 0;
            fk6 fk6Var7 = gw8Var.i0;
            bq bqVar6 = gw8Var.h0;
            x32.R(obj);
            bqVar4 = bqVar6;
            dj9Var = dj9Var2;
            qk6Var2 = qk6Var4;
            fk6Var3 = fk6Var7;
            j2 = j4;
            str3 = str9;
            rk6Var = (rk6) obj;
            jm1Var = jm1Var2;
            if ((rk6Var == null ? rk6Var.d : j) <= System.currentTimeMillis()) {
                return dj9Var;
            }
            il6 il6Var = il6.a;
            if (il6.i(fk6Var3.a)) {
                return dj9Var;
            }
            List list = qk6Var2.b;
            gw8Var.h0 = bqVar4;
            gw8Var.i0 = fk6Var3;
            gw8Var.j0 = str3;
            gw8Var.k0 = f6Var2;
            gw8Var.l0 = qk6Var2;
            gw8Var.m0 = z3;
            gw8Var.n0 = j2;
            gw8Var.q0 = 4;
            px1 px1Var = w32.a;
            r13 = 0;
            if (rr5.x0(mw1.Z, new el8(bqVar4, list, 0 == true ? 1 : 0, (byte) 1), gw8Var) == jm1Var) {
                return jm1Var;
            }
            f6Var3 = f6Var2;
            long j32 = j2;
            qk6 qk6Var32 = qk6Var2;
            String str82 = str3;
            fk6 fk6Var62 = fk6Var3;
            tj6 tj6VarW2 = bqVar4.a().w();
            AuvalysDatabase auvalysDatabaseA2 = bqVar4.a();
            hw8 hw8Var2 = new hw8(f6Var3, fk6Var62, tj6VarW2, qk6Var32, str82, j32, null);
            gw8Var.h0 = r13;
            gw8Var.i0 = r13;
            gw8Var.j0 = r13;
            gw8Var.k0 = r13;
            gw8Var.l0 = r13;
            gw8Var.m0 = z3;
            gw8Var.n0 = j32;
            gw8Var.q0 = 5;
            if (mj7.T0(auvalysDatabaseA2, hw8Var2, gw8Var) != jm1Var) {
            }
        }
        rk6 rk6Var2 = (rk6) objA;
        dj9Var = dj9Var2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (rk6Var2 != null && rk6Var2.d > jCurrentTimeMillis) {
            return dj9Var;
        }
        il6 il6Var2 = il6.a;
        if (il6.i(fk6Var4.a)) {
            return dj9Var;
        }
        if (!z2 && rk6Var2 != null) {
            long j5 = jCurrentTimeMillis - rk6Var2.c;
            if (j <= j5 && j5 < 300000) {
                return dj9Var;
            }
        }
        jn3 jn3Var = new jn3(bqVar2, str, ek1Var, b);
        gw8Var.h0 = bqVar2;
        gw8Var.i0 = fk6Var4;
        gw8Var.j0 = str;
        gw8Var.k0 = f6Var;
        gw8Var.m0 = z2;
        gw8Var.n0 = jCurrentTimeMillis;
        gw8Var.q0 = 2;
        Object objB = uv8.b(jn3Var, gw8Var);
        if (objB != jm1Var2) {
            str2 = str;
            bqVar3 = bqVar2;
            fk6Var2 = fk6Var4;
            z3 = z2;
            obj = objB;
            j2 = jCurrentTimeMillis;
            qk6Var = (qk6) obj;
            if (qk6Var.b.isEmpty()) {
            }
            String str72 = fk6Var2.a;
            gw8Var.h0 = bqVar3;
            gw8Var.i0 = fk6Var2;
            gw8Var.j0 = str2;
            gw8Var.k0 = f6Var;
            gw8Var.l0 = qk6Var;
            gw8Var.m0 = z3;
            gw8Var.n0 = j2;
            gw8Var.q0 = 3;
            objA2 = f6Var.a(str72, gw8Var);
            if (objA2 != jm1Var2) {
            }
        }
        return jm1Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0242, code lost:
    
        if (k(r6, r11, r3) != r13) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0242 -> B:16:0x0047). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(bq bqVar, boolean z, boolean z2, fk1 fk1Var) throws Exception {
        iw8 iw8Var;
        boolean z3;
        boolean z4;
        x2a x2aVar;
        HashSet hashSet;
        long j;
        bq bqVar2;
        boolean z5;
        w98 w98Var;
        f6 f6Var;
        boolean z6;
        bq bqVar3;
        long j2;
        Iterator it;
        bq bqVar4;
        fk6 fk6Var;
        bq bqVar5 = bqVar;
        if (fk1Var instanceof iw8) {
            iw8Var = (iw8) fk1Var;
            int i = iw8Var.t0;
            if ((i & Integer.MIN_VALUE) != 0) {
                iw8Var.t0 = i - Integer.MIN_VALUE;
            } else {
                iw8Var = new iw8(this, fk1Var);
            }
        }
        Object objB = iw8Var.r0;
        int i2 = iw8Var.t0;
        ek1 ek1Var = null;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objB);
            yv8 yv8Var = new yv8(bqVar5, ek1Var, (byte) 12);
            iw8Var.h0 = bqVar5;
            z3 = z;
            iw8Var.o0 = z3;
            z4 = z2;
            iw8Var.p0 = z4;
            iw8Var.t0 = 1;
            objB = uv8.b(yv8Var, iw8Var);
            if (objB != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            boolean z7 = iw8Var.p0;
            z3 = iw8Var.o0;
            bq bqVar6 = iw8Var.h0;
            x32.R(objB);
            z4 = z7;
            bqVar5 = bqVar6;
        } else {
            if (i2 == 2) {
                long j3 = iw8Var.q0;
                z5 = iw8Var.p0;
                z3 = iw8Var.o0;
                hashSet = iw8Var.l0;
                w98Var = iw8Var.k0;
                f6Var = iw8Var.j0;
                x2aVar = iw8Var.i0;
                bqVar2 = iw8Var.h0;
                x32.R(objB);
                j = j3;
                if (x2aVar.b) {
                    w98Var.c("playlists", hashSet);
                }
                if (z3) {
                    iw8Var.h0 = bqVar2;
                    iw8Var.i0 = null;
                    iw8Var.j0 = null;
                    iw8Var.k0 = null;
                    iw8Var.l0 = null;
                    iw8Var.o0 = z3;
                    iw8Var.p0 = z5;
                    iw8Var.q0 = j;
                    iw8Var.t0 = 3;
                    objB = sd0.V(iw8Var, new a6((byte) 6), f6Var.a, true, false);
                    if (objB != obj) {
                        z6 = z3;
                        bqVar3 = bqVar2;
                        j2 = j;
                        it = ((List) objB).iterator();
                        while (it.hasNext()) {
                        }
                    }
                    return obj;
                }
                return dj9.a;
            }
            if (i2 == 3) {
                j2 = iw8Var.q0;
                z5 = iw8Var.p0;
                z6 = iw8Var.o0;
                bqVar3 = iw8Var.h0;
                x32.R(objB);
                it = ((List) objB).iterator();
                while (it.hasNext()) {
                }
                return dj9.a;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = iw8Var.q0;
                z5 = iw8Var.p0;
                z6 = iw8Var.o0;
                Iterator it2 = iw8Var.m0;
                bqVar4 = iw8Var.h0;
                x32.R(objB);
                it = it2;
                bqVar3 = bqVar4;
                while (it.hasNext()) {
                    fk6 fk6Var2 = (fk6) it.next();
                    if (!((wq3) bqVar3.f.X).c()) {
                        break;
                    }
                    if (!i81.D0(uv8.a, fk6Var2.e)) {
                        iw8Var.h0 = bqVar3;
                        iw8Var.i0 = null;
                        iw8Var.j0 = null;
                        iw8Var.k0 = null;
                        iw8Var.l0 = null;
                        iw8Var.m0 = it;
                        iw8Var.n0 = fk6Var2;
                        iw8Var.o0 = z6;
                        iw8Var.p0 = z5;
                        iw8Var.q0 = j2;
                        iw8Var.t0 = 4;
                        if (s38.z0(50L, iw8Var) != obj) {
                            bqVar4 = bqVar3;
                            fk6Var = fk6Var2;
                            String strM = u06.m("playlist ", fk6Var.a);
                            h13 kw8Var = new kw8(bqVar4, fk6Var, z5, (ek1) null);
                            iw8Var.h0 = bqVar4;
                            iw8Var.i0 = null;
                            iw8Var.j0 = null;
                            iw8Var.k0 = null;
                            iw8Var.l0 = null;
                            iw8Var.m0 = it;
                            iw8Var.n0 = null;
                            iw8Var.o0 = z6;
                            iw8Var.p0 = z5;
                            iw8Var.q0 = j2;
                            iw8Var.t0 = 5;
                        }
                        return obj;
                    }
                }
                return dj9.a;
            }
            j2 = iw8Var.q0;
            z5 = iw8Var.p0;
            z6 = iw8Var.o0;
            fk6Var = iw8Var.n0;
            Iterator it3 = iw8Var.m0;
            bq bqVar7 = iw8Var.h0;
            x32.R(objB);
            it = it3;
            bqVar4 = bqVar7;
            String strM2 = u06.m("playlist ", fk6Var.a);
            h13 kw8Var2 = new kw8(bqVar4, fk6Var, z5, (ek1) null);
            iw8Var.h0 = bqVar4;
            iw8Var.i0 = null;
            iw8Var.j0 = null;
            iw8Var.k0 = null;
            iw8Var.l0 = null;
            iw8Var.m0 = it;
            iw8Var.n0 = null;
            iw8Var.o0 = z6;
            iw8Var.p0 = z5;
            iw8Var.q0 = j2;
            iw8Var.t0 = 5;
        }
        x2a x2aVar2 = (x2a) objB;
        List list = x2aVar2.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof nj6) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            nj6 nj6Var = (nj6) obj3;
            boolean z8 = nj6Var.f;
            String str = nj6Var.a;
            if (!z8 && !zp8.N(str, "MPSP", false) && !uv8.a.contains(str)) {
                arrayList2.add(obj3);
            }
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj4 = arrayList2.get(i4);
            i4++;
            if (hashSet2.add(((nj6) obj4).a)) {
                arrayList3.add(obj4);
            }
        }
        f6 f6VarC = bqVar5.a().C();
        w98 w98VarO = w98.b.o(bqVar5.a);
        Set setB = w98VarO.b("playlists");
        HashSet hashSet3 = new HashSet();
        int size3 = arrayList3.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj5 = arrayList3.get(i5);
            i5++;
            hashSet3.add(((nj6) obj5).a);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AuvalysDatabase auvalysDatabaseA = bqVar5.a();
        jw8 jw8Var = new jw8(f6VarC, x2aVar2, setB, hashSet3, arrayList3, jCurrentTimeMillis, null);
        x2aVar = x2aVar2;
        hashSet = hashSet3;
        j = jCurrentTimeMillis;
        iw8Var.h0 = bqVar5;
        iw8Var.i0 = x2aVar;
        iw8Var.j0 = f6VarC;
        iw8Var.k0 = w98VarO;
        iw8Var.l0 = hashSet;
        iw8Var.o0 = z3;
        iw8Var.p0 = z4;
        iw8Var.q0 = j;
        iw8Var.t0 = 2;
        if (mj7.T0(auvalysDatabaseA, jw8Var, iw8Var) != obj) {
            bqVar2 = bqVar5;
            z5 = z4;
            w98Var = w98VarO;
            f6Var = f6VarC;
            if (x2aVar.b) {
            }
            if (z3) {
            }
            return dj9.a;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0204 A[LOOP:6: B:105:0x01fe->B:107:0x0204, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x021f A[LOOP:7: B:109:0x0219->B:111:0x021f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ce A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a5  */
    /* JADX WARN: Type inference failed for: r1v25, types: [x2a] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [x2a] */
    /* JADX WARN: Type inference failed for: r1v6, types: [x2a] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(bq bqVar, fk1 fk1Var) throws v4a {
        lw8 lw8Var;
        Object tg7Var;
        Object tg7Var2;
        bq bqVar2;
        bq bqVar3;
        ?? r1;
        bq bqVar4;
        ?? r12;
        x2a x2aVar;
        Set setB;
        x2a x2aVar2;
        bq bqVar5;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        Iterator it2;
        AuvalysDatabase auvalysDatabaseA;
        hw8 hw8Var;
        HashSet hashSet;
        x2a x2aVar3;
        w98 w98Var;
        Set set;
        ArrayList arrayList3;
        bq bqVar6 = bqVar;
        if (fk1Var instanceof lw8) {
            lw8Var = (lw8) fk1Var;
            int i = lw8Var.o0;
            if ((i & Integer.MIN_VALUE) != 0) {
                lw8Var.o0 = i - Integer.MIN_VALUE;
            } else {
                lw8Var = new lw8(this, fk1Var);
            }
        }
        Object objB = lw8Var.m0;
        ?? r3 = lw8Var.o0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            try {
            } catch (Throwable th) {
                tg7Var2 = new tg7(th);
                r12 = bqVar6;
                bqVar4 = r3;
            }
        } catch (Throwable th2) {
            tg7Var = new tg7(th2);
            bqVar2 = bqVar6;
        }
        if (r3 == 0) {
            x32.R(objB);
            yv8 yv8Var = new yv8(bqVar6, ek1Var, (byte) 14);
            lw8Var.h0 = bqVar6;
            lw8Var.i0 = null;
            lw8Var.o0 = 1;
            objB = uv8.b(yv8Var, lw8Var);
            bqVar6 = bqVar6;
            if (objB == jm1Var) {
                return jm1Var;
            }
        } else {
            if (r3 != 1) {
                if (r3 == 2) {
                    x2a x2aVar4 = lw8Var.i0;
                    bq bqVar7 = lw8Var.h0;
                    x32.R(objB);
                    r1 = x2aVar4;
                    bqVar3 = bqVar7;
                    yv8 yv8Var2 = new yv8(bqVar3, ek1Var, (byte) 13);
                    lw8Var.h0 = bqVar3;
                    lw8Var.i0 = r1;
                    lw8Var.o0 = 3;
                    objB = uv8.b(yv8Var2, lw8Var);
                    bqVar6 = r1;
                    r3 = bqVar3;
                    if (objB == jm1Var) {
                        return jm1Var;
                    }
                    tg7Var2 = (x2a) objB;
                    r12 = bqVar6;
                    bqVar4 = r3;
                    if (tg7Var2 instanceof tg7) {
                    }
                    x2aVar = (x2a) tg7Var2;
                    if (r12 != 0) {
                    }
                    f6 f6VarC = bqVar4.a().C();
                    w98 w98VarO = w98.b.o(bqVar4.a);
                    setB = w98VarO.b("podcast_unsaved");
                    if (setB == null) {
                    }
                    Set set2 = setB;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (r12 != 0) {
                    }
                    List list = ge2.X;
                    if (arrayList == null) {
                    }
                    if (x2aVar != null) {
                    }
                    x2a x2aVar5 = x2aVar;
                    if (arrayList2 != null) {
                    }
                    HashSet hashSet2 = new HashSet();
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                    HashSet hashSet3 = new HashSet();
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                    }
                    auvalysDatabaseA = bqVar5.a();
                    x2a x2aVar6 = x2aVar2;
                    hw8Var = new hw8(list, set2, f6VarC, jCurrentTimeMillis, list, x2aVar6, x2aVar5, hashSet2, hashSet3, null);
                    hashSet = hashSet2;
                    lw8Var.h0 = null;
                    lw8Var.i0 = x2aVar6;
                    lw8Var.j0 = w98VarO;
                    lw8Var.k0 = set2;
                    lw8Var.l0 = hashSet;
                    lw8Var.o0 = 4;
                    if (mj7.T0(auvalysDatabaseA, hw8Var, lw8Var) != jm1Var) {
                    }
                    return jm1Var;
                }
                if (r3 != 3) {
                    if (r3 != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hashSet = lw8Var.l0;
                    set = lw8Var.k0;
                    w98Var = lw8Var.j0;
                    x2aVar3 = lw8Var.i0;
                    x32.R(objB);
                    if (x2aVar3 != null && x2aVar3.b && !set.isEmpty()) {
                        arrayList3 = new ArrayList();
                        for (Object obj : set) {
                            if (hashSet.contains((String) obj)) {
                                arrayList3.add(obj);
                            }
                        }
                        if (arrayList3.size() != set.size()) {
                            w98Var.c("podcast_unsaved", arrayList3);
                        }
                    }
                    return dj9.a;
                }
                ?? r13 = lw8Var.i0;
                bq bqVar8 = lw8Var.h0;
                x32.R(objB);
                bqVar6 = r13;
                r3 = bqVar8;
                tg7Var2 = (x2a) objB;
                r12 = bqVar6;
                bqVar4 = r3;
                if (tg7Var2 instanceof tg7) {
                    tg7Var2 = null;
                }
                x2aVar = (x2a) tg7Var2;
                if (r12 != 0 && x2aVar == null) {
                    throw new v4a(0, "podcast lists could not be read");
                }
                f6 f6VarC2 = bqVar4.a().C();
                w98 w98VarO2 = w98.b.o(bqVar4.a);
                setB = w98VarO2.b("podcast_unsaved");
                if (setB == null) {
                    setB = le2.X;
                }
                Set set22 = setB;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (r12 != 0) {
                    List list2 = r12.a;
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : list2) {
                        if (obj2 instanceof nj6) {
                            arrayList4.add(obj2);
                        }
                    }
                    ArrayList arrayList5 = new ArrayList(j81.r0(arrayList4, 10));
                    int size = arrayList4.size();
                    int i2 = 0;
                    x2a x2aVar7 = r12;
                    bq bqVar9 = bqVar4;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        nj6 nj6Var = (nj6) obj3;
                        String strConcat = nj6Var.a;
                        strConcat.getClass();
                        x2a x2aVar8 = x2aVar7;
                        bq bqVar10 = bqVar9;
                        if (!zp8.N(strConcat, "MPSP", false)) {
                            strConcat = "MPSP".concat(rp8.m0(strConcat, "VL"));
                        }
                        arrayList5.add(nj6.b(nj6Var, strConcat, null, null, null, null, 126));
                        x2aVar7 = x2aVar8;
                        bqVar9 = bqVar10;
                    }
                    x2aVar2 = x2aVar7;
                    bqVar5 = bqVar9;
                    HashSet hashSet4 = new HashSet();
                    arrayList = new ArrayList();
                    int size2 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj4 = arrayList5.get(i3);
                        i3++;
                        if (hashSet4.add(((nj6) obj4).a)) {
                            arrayList.add(obj4);
                        }
                    }
                } else {
                    x2aVar2 = r12;
                    bqVar5 = bqVar4;
                    arrayList = null;
                }
                List list3 = ge2.X;
                List list4 = arrayList == null ? list3 : arrayList;
                if (x2aVar != null) {
                    List list5 = x2aVar.a;
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj5 : list5) {
                        if (obj5 instanceof yt) {
                            arrayList6.add(obj5);
                        }
                    }
                    HashSet hashSet5 = new HashSet();
                    arrayList2 = new ArrayList();
                    int size3 = arrayList6.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj6 = arrayList6.get(i4);
                        i4++;
                        x2a x2aVar9 = x2aVar;
                        if (hashSet5.add(((yt) obj6).a)) {
                            arrayList2.add(obj6);
                        }
                        x2aVar = x2aVar9;
                    }
                } else {
                    arrayList2 = null;
                }
                x2a x2aVar52 = x2aVar;
                if (arrayList2 != null) {
                    list3 = arrayList2;
                }
                HashSet hashSet22 = new HashSet();
                it = list4.iterator();
                while (it.hasNext()) {
                    hashSet22.add(((nj6) it.next()).a);
                }
                HashSet hashSet32 = new HashSet();
                it2 = list3.iterator();
                while (it2.hasNext()) {
                    hashSet32.add(((yt) it2.next()).a);
                }
                auvalysDatabaseA = bqVar5.a();
                x2a x2aVar62 = x2aVar2;
                hw8Var = new hw8(list4, set22, f6VarC2, jCurrentTimeMillis2, list3, x2aVar62, x2aVar52, hashSet22, hashSet32, null);
                hashSet = hashSet22;
                lw8Var.h0 = null;
                lw8Var.i0 = x2aVar62;
                lw8Var.j0 = w98VarO2;
                lw8Var.k0 = set22;
                lw8Var.l0 = hashSet;
                lw8Var.o0 = 4;
                if (mj7.T0(auvalysDatabaseA, hw8Var, lw8Var) != jm1Var) {
                    x2aVar3 = x2aVar62;
                    w98Var = w98VarO2;
                    set = set22;
                    if (x2aVar3 != null) {
                        arrayList3 = new ArrayList();
                        while (r0.hasNext()) {
                        }
                        if (arrayList3.size() != set.size()) {
                        }
                    }
                    return dj9.a;
                }
                return jm1Var;
            }
            bq bqVar11 = lw8Var.h0;
            x32.R(objB);
            bqVar6 = bqVar11;
        }
        tg7Var = (x2a) objB;
        bqVar2 = bqVar6;
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        x2a x2aVar10 = (x2a) tg7Var;
        lw8Var.h0 = bqVar2;
        lw8Var.i0 = x2aVar10;
        lw8Var.o0 = 2;
        if (s38.z0(50L, lw8Var) != jm1Var) {
            bqVar3 = bqVar2;
            r1 = x2aVar10;
            yv8 yv8Var22 = new yv8(bqVar3, ek1Var, (byte) 13);
            lw8Var.h0 = bqVar3;
            lw8Var.i0 = r1;
            lw8Var.o0 = 3;
            objB = uv8.b(yv8Var22, lw8Var);
            bqVar6 = r1;
            r3 = bqVar3;
            if (objB == jm1Var) {
            }
            tg7Var2 = (x2a) objB;
            r12 = bqVar6;
            bqVar4 = r3;
            if (tg7Var2 instanceof tg7) {
            }
            x2aVar = (x2a) tg7Var2;
            if (r12 != 0) {
            }
            f6 f6VarC22 = bqVar4.a().C();
            w98 w98VarO22 = w98.b.o(bqVar4.a);
            setB = w98VarO22.b("podcast_unsaved");
            if (setB == null) {
            }
            Set set222 = setB;
            long jCurrentTimeMillis22 = System.currentTimeMillis();
            if (r12 != 0) {
            }
            List list32 = ge2.X;
            if (arrayList == null) {
            }
            if (x2aVar != null) {
            }
            x2a x2aVar522 = x2aVar;
            if (arrayList2 != null) {
            }
            HashSet hashSet222 = new HashSet();
            it = list4.iterator();
            while (it.hasNext()) {
            }
            HashSet hashSet322 = new HashSet();
            it2 = list32.iterator();
            while (it2.hasNext()) {
            }
            auvalysDatabaseA = bqVar5.a();
            x2a x2aVar622 = x2aVar2;
            hw8Var = new hw8(list4, set222, f6VarC22, jCurrentTimeMillis22, list32, x2aVar622, x2aVar522, hashSet222, hashSet322, null);
            hashSet = hashSet222;
            lw8Var.h0 = null;
            lw8Var.i0 = x2aVar622;
            lw8Var.j0 = w98VarO22;
            lw8Var.k0 = set222;
            lw8Var.l0 = hashSet;
            lw8Var.o0 = 4;
            if (mj7.T0(auvalysDatabaseA, hw8Var, lw8Var) != jm1Var) {
            }
        }
        return jm1Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:70|28|89|71|72|73|(3:76|77|(4:80|84|62|(0)))) */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x020b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0209  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0209 -> B:84:0x0227). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(bq bqVar, fk1 fk1Var) throws Exception {
        mw8 mw8Var;
        w98 w98Var;
        ArrayList arrayList;
        long j;
        HashSet hashSet;
        bq bqVar2;
        int i;
        Iterator it;
        bq bqVar3;
        Iterator it2;
        String str;
        int i2;
        Iterator it3;
        String str2;
        n69 n69Var;
        bq bqVar4;
        Boolean bool;
        bq bqVar5 = bqVar;
        if (fk1Var instanceof mw8) {
            mw8Var = (mw8) fk1Var;
            int i3 = mw8Var.t0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mw8Var.t0 = i3 - Integer.MIN_VALUE;
            } else {
                mw8Var = new mw8(this, fk1Var);
            }
        }
        Object objB = mw8Var.r0;
        int i4 = mw8Var.t0;
        byte b = 5;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            if (i4 == 0) {
                x32.R(objB);
                yv8 yv8Var = new yv8(bqVar5, ek1Var, (byte) 15);
                mw8Var.h0 = bqVar5;
                mw8Var.t0 = 1;
                objB = uv8.b(yv8Var, mw8Var);
                if (objB != jm1Var) {
                }
                return jm1Var;
            }
            if (i4 != 1) {
                if (i4 == 2) {
                    i = mw8Var.q0;
                    j = mw8Var.p0;
                    arrayList = mw8Var.k0;
                    hashSet = mw8Var.j0;
                    w98Var = mw8Var.i0;
                    bqVar2 = mw8Var.h0;
                    x32.R(objB);
                    if (i != 0) {
                        w98Var.c("albums", hashSet);
                    }
                    it = i81.m1(arrayList, 300).iterator();
                    if (it.hasNext()) {
                    }
                    return dj9.a;
                }
                if (i4 == 3) {
                    i = mw8Var.q0;
                    long j2 = mw8Var.p0;
                    String str3 = mw8Var.m0;
                    Iterator it4 = mw8Var.l0;
                    bq bqVar6 = mw8Var.h0;
                    x32.R(objB);
                    bqVar3 = bqVar6;
                    it2 = it4;
                    str = str3;
                    j = j2;
                    i2 = i;
                    n69 n69Var2 = n69.t0;
                    jn3 jn3Var = new jn3(bqVar3, str, ek1Var, b);
                    mw8Var.h0 = bqVar3;
                    mw8Var.i0 = null;
                    mw8Var.j0 = null;
                    mw8Var.k0 = null;
                    mw8Var.l0 = it2;
                    mw8Var.m0 = str;
                    mw8Var.n0 = n69Var2;
                    mw8Var.o0 = bqVar3;
                    mw8Var.p0 = j;
                    mw8Var.q0 = i2;
                    mw8Var.t0 = 4;
                    objB = uv8.b(jn3Var, mw8Var);
                    if (objB != jm1Var) {
                    }
                    return jm1Var;
                }
                if (i4 == 4) {
                    i2 = mw8Var.q0;
                    j = mw8Var.p0;
                    bqVar4 = mw8Var.o0;
                    n69Var = mw8Var.n0;
                    str2 = mw8Var.m0;
                    it3 = mw8Var.l0;
                    bqVar2 = mw8Var.h0;
                    try {
                        x32.R(objB);
                    } catch (Exception e) {
                        it = it3;
                        Log.w("Auvalys", "account sync: album " + str2 + " failed", e);
                    }
                    bool = Boolean.TRUE;
                    mw8Var.h0 = bqVar2;
                    mw8Var.i0 = null;
                    mw8Var.j0 = null;
                    mw8Var.k0 = null;
                    mw8Var.l0 = it3;
                    mw8Var.m0 = str2;
                    mw8Var.n0 = null;
                    mw8Var.o0 = null;
                    mw8Var.p0 = j;
                    mw8Var.q0 = i2;
                    mw8Var.t0 = 5;
                    if (n69Var.B(bqVar4, (gc) objB, bool, mw8Var) != jm1Var) {
                    }
                    return jm1Var;
                }
                if (i4 != 5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = mw8Var.q0;
                j = mw8Var.p0;
                str = mw8Var.m0;
                it2 = mw8Var.l0;
                bqVar3 = mw8Var.h0;
                try {
                    x32.R(objB);
                    it = it2;
                    bqVar2 = bqVar3;
                } catch (Exception e2) {
                    e = e2;
                    it = it2;
                    bqVar2 = bqVar3;
                    Log.w("Auvalys", "account sync: album " + str + " failed", e);
                    i = i2;
                    if (it.hasNext()) {
                    }
                    return dj9.a;
                }
                i = i2;
                if (it.hasNext()) {
                    String str4 = (String) it.next();
                    if (((wq3) bqVar2.f.X).c()) {
                        mw8Var.h0 = bqVar2;
                        mw8Var.i0 = null;
                        mw8Var.j0 = null;
                        mw8Var.k0 = null;
                        mw8Var.l0 = it;
                        mw8Var.m0 = str4;
                        mw8Var.n0 = null;
                        mw8Var.o0 = null;
                        mw8Var.p0 = j;
                        mw8Var.q0 = i;
                        mw8Var.t0 = 3;
                        if (s38.z0(50L, mw8Var) != jm1Var) {
                            it2 = it;
                            str = str4;
                            bqVar3 = bqVar2;
                            i2 = i;
                            n69 n69Var22 = n69.t0;
                            jn3 jn3Var2 = new jn3(bqVar3, str, ek1Var, b);
                            mw8Var.h0 = bqVar3;
                            mw8Var.i0 = null;
                            mw8Var.j0 = null;
                            mw8Var.k0 = null;
                            mw8Var.l0 = it2;
                            mw8Var.m0 = str;
                            mw8Var.n0 = n69Var22;
                            mw8Var.o0 = bqVar3;
                            mw8Var.p0 = j;
                            mw8Var.q0 = i2;
                            mw8Var.t0 = 4;
                            objB = uv8.b(jn3Var2, mw8Var);
                            if (objB != jm1Var) {
                                bqVar2 = bqVar3;
                                it3 = it2;
                                str2 = str;
                                n69Var = n69Var22;
                                bqVar4 = bqVar2;
                                bool = Boolean.TRUE;
                                mw8Var.h0 = bqVar2;
                                mw8Var.i0 = null;
                                mw8Var.j0 = null;
                                mw8Var.k0 = null;
                                mw8Var.l0 = it3;
                                mw8Var.m0 = str2;
                                mw8Var.n0 = null;
                                mw8Var.o0 = null;
                                mw8Var.p0 = j;
                                mw8Var.q0 = i2;
                                mw8Var.t0 = 5;
                                if (n69Var.B(bqVar4, (gc) objB, bool, mw8Var) != jm1Var) {
                                    it = it3;
                                    i = i2;
                                    if (it.hasNext()) {
                                    }
                                }
                            }
                        }
                        return jm1Var;
                    }
                }
                return dj9.a;
            }
            bqVar5 = mw8Var.h0;
            x32.R(objB);
            x2a x2aVar = (x2a) objB;
            List list = x2aVar.a;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof bc) {
                    arrayList2.add(obj);
                }
            }
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                if (hashSet2.add(((bc) obj2).a)) {
                    arrayList3.add(obj2);
                }
            }
            f6 f6VarC = bqVar5.a().C();
            w98 w98VarO = w98.b.o(bqVar5.a);
            Set setB = w98VarO.b("albums");
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashSet hashSet3 = new HashSet();
            int size2 = arrayList3.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj3 = arrayList3.get(i6);
                i6++;
                hashSet3.add(((bc) obj3).a);
            }
            boolean z = x2aVar.b && !arrayList3.isEmpty();
            ArrayList arrayList4 = new ArrayList();
            AuvalysDatabase auvalysDatabaseA = bqVar5.a();
            nw8 nw8Var = new nw8(arrayList3, f6VarC, jCurrentTimeMillis, arrayList4, z, setB, hashSet3, null);
            boolean z2 = z;
            mw8Var.h0 = bqVar5;
            mw8Var.i0 = w98VarO;
            mw8Var.j0 = hashSet3;
            mw8Var.k0 = arrayList4;
            mw8Var.p0 = jCurrentTimeMillis;
            mw8Var.q0 = z2 ? 1 : 0;
            mw8Var.t0 = 2;
            if (mj7.T0(auvalysDatabaseA, nw8Var, mw8Var) != jm1Var) {
                w98Var = w98VarO;
                arrayList = arrayList4;
                j = jCurrentTimeMillis;
                hashSet = hashSet3;
                bqVar2 = bqVar5;
                i = z2 ? 1 : 0;
                if (i != 0) {
                }
                it = i81.m1(arrayList, 300).iterator();
                if (it.hasNext()) {
                }
                return dj9.a;
            }
            return jm1Var;
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, jm1] */
    /* JADX WARN: Type inference failed for: r6v0, types: [h13] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, h13 h13Var, fk1 fk1Var) {
        ow8 ow8Var;
        if (fk1Var instanceof ow8) {
            ow8Var = (ow8) fk1Var;
            int i = ow8Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ow8Var.k0 = i - Integer.MIN_VALUE;
            } else {
                ow8Var = new ow8(this, fk1Var);
            }
        }
        Object obj = ow8Var.i0;
        int i2 = ow8Var.k0;
        try {
            if (i2 == 0) {
                x32.R(obj);
                ow8Var.h0 = str;
                ow8Var.k0 = 1;
                Object objB = h13Var.b(ow8Var);
                ?? r5 = jm1.X;
                str = r5;
                if (objB == r5) {
                    return r5;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str2 = ow8Var.h0;
                x32.R(obj);
                str = str2;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w("Auvalys", "account sync: " + str + " failed", e2);
        }
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c8, code lost:
    
        if (defpackage.mj7.T0(r11, r5, r0) == r4) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(bq bqVar, fk1 fk1Var) throws Exception {
        pw8 pw8Var;
        if (fk1Var instanceof pw8) {
            pw8Var = (pw8) fk1Var;
            int i = pw8Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                pw8Var.k0 = i - Integer.MIN_VALUE;
            } else {
                pw8Var = new pw8(this, fk1Var);
            }
        }
        Object objB = pw8Var.i0;
        int i2 = pw8Var.k0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objB);
            yv8 yv8Var = new yv8(bqVar, ek1Var, (byte) 16);
            pw8Var.h0 = bqVar;
            pw8Var.k0 = 1;
            objB = uv8.b(yv8Var, pw8Var);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objB);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bqVar = pw8Var.h0;
        x32.R(objB);
        x2a x2aVar = (x2a) objB;
        List list = x2aVar.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof bc) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            if (hashSet.add(((bc) obj2).a)) {
                arrayList2.add(obj2);
            }
        }
        f6 f6VarC = bqVar.a().C();
        HashSet hashSet2 = new HashSet();
        int size2 = arrayList2.size();
        while (i3 < size2) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            hashSet2.add(((bc) obj3).a);
        }
        AuvalysDatabase auvalysDatabaseA = bqVar.a();
        fl6 fl6Var = new fl6(arrayList2, f6VarC, x2aVar, hashSet2, null);
        pw8Var.h0 = null;
        pw8Var.k0 = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0108, code lost:
    
        if (defpackage.mj7.T0(r1, r12, r2) != r9) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00df A[LOOP:0: B:38:0x00dd->B:39:0x00df, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(bq bqVar, fk1 fk1Var) throws Exception {
        qw8 qw8Var;
        x2a x2aVar;
        bq bqVar2;
        ArrayList arrayList;
        int size;
        bq bqVar3 = bqVar;
        if (fk1Var instanceof qw8) {
            qw8Var = (qw8) fk1Var;
            int i = qw8Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qw8Var.m0 = i - Integer.MIN_VALUE;
            } else {
                qw8Var = new qw8(this, fk1Var);
            }
        }
        Object objB = qw8Var.k0;
        int i2 = qw8Var.m0;
        int i3 = 0;
        byte b = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objB);
            yv8 yv8Var = new yv8(bqVar3, ek1Var, (byte) 17);
            qw8Var.h0 = bqVar3;
            qw8Var.m0 = 1;
            objB = uv8.b(yv8Var, qw8Var);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 == 1) {
            bqVar3 = qw8Var.h0;
            x32.R(objB);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    x32.R(objB);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ArrayList arrayList2 = qw8Var.j0;
            x2aVar = qw8Var.i0;
            bqVar2 = qw8Var.h0;
            x32.R(objB);
            arrayList = arrayList2;
            x2a x2aVar2 = x2aVar;
            f6 f6VarC = bqVar2.a().C();
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashSet hashSet = new HashSet();
            size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(((oc9) obj).a);
            }
            AuvalysDatabase auvalysDatabaseA = bqVar2.a();
            bw8 bw8Var = new bw8(arrayList, f6VarC, jCurrentTimeMillis, x2aVar2, hashSet, null, (byte) 1);
            qw8Var.h0 = null;
            qw8Var.i0 = null;
            qw8Var.j0 = null;
            qw8Var.m0 = 3;
        }
        x2aVar = (x2a) objB;
        List list = x2aVar.a;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof oc9) {
                arrayList3.add(obj2);
            }
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj3 = arrayList3.get(i4);
            i4++;
            if (hashSet2.add(((oc9) obj3).a)) {
                arrayList4.add(obj3);
            }
        }
        qw8Var.h0 = bqVar3;
        qw8Var.i0 = x2aVar;
        qw8Var.j0 = arrayList4;
        qw8Var.m0 = 2;
        px1 px1Var = w32.a;
        if (rr5.x0(mw1.Z, new el8(bqVar3, arrayList4, ek1Var, b), qw8Var) != jm1Var) {
            bqVar2 = bqVar3;
            arrayList = arrayList4;
            x2a x2aVar22 = x2aVar;
            f6 f6VarC2 = bqVar2.a().C();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            HashSet hashSet3 = new HashSet();
            size = arrayList.size();
            while (i3 < size) {
            }
            AuvalysDatabase auvalysDatabaseA2 = bqVar2.a();
            bw8 bw8Var2 = new bw8(arrayList, f6VarC2, jCurrentTimeMillis2, x2aVar22, hashSet3, null, (byte) 1);
            qw8Var.h0 = null;
            qw8Var.i0 = null;
            qw8Var.j0 = null;
            qw8Var.m0 = 3;
        }
        return jm1Var;
    }
}

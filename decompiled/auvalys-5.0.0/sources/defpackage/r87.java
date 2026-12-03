package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r87 extends vt8 implements v13 {
    public j67 i0;
    public File j0;
    public HashMap k0;
    public ArrayList l0;
    public List m0;
    public long n0;
    public boolean o0;
    public /* synthetic */ Object p0;
    public final /* synthetic */ j67 q0;
    public final /* synthetic */ Context r0;
    public final /* synthetic */ bq s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r87(j67 j67Var, Context context, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.q0 = j67Var;
        this.r0 = context;
        this.s0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((r87) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        r87 r87Var = new r87(this.q0, this.r0, this.s0, ek1Var);
        r87Var.p0 = obj;
        return r87Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0158 A[Catch: all -> 0x01ac, TryCatch #1 {all -> 0x01ac, blocks: (B:6:0x001e, B:47:0x0104, B:49:0x0108, B:51:0x010f, B:53:0x0129, B:54:0x0132, B:55:0x0136, B:56:0x0138, B:58:0x013c, B:61:0x013f, B:62:0x0140, B:64:0x0143, B:65:0x0152, B:67:0x0158, B:69:0x016e, B:74:0x017a, B:77:0x0186, B:78:0x0188, B:80:0x0195, B:81:0x0199, B:82:0x01a2, B:11:0x0036, B:12:0x0041, B:14:0x0047, B:16:0x0056, B:17:0x005a, B:19:0x0064, B:20:0x0068, B:21:0x0075, B:26:0x008d, B:27:0x008e, B:28:0x009b, B:30:0x00a1, B:32:0x00b8, B:40:0x00d6, B:41:0x00da, B:43:0x00e0, B:84:0x01aa, B:85:0x01ab, B:22:0x0076, B:25:0x0082, B:57:0x0139), top: B:97:0x000e, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c6  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object tg7Var;
        Throwable thA;
        j67 j67Var;
        List<e67> listM1;
        HashMap map;
        long jCurrentTimeMillis;
        ArrayList arrayList;
        Object objX;
        List list;
        File file;
        HashMap map2;
        Map mapB;
        jm1 jm1Var = jm1.X;
        boolean z = this.o0;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (!z) {
            x32.R(obj);
            j67Var = this.q0;
            Context context = this.r0;
            bq bqVar = this.s0;
            List list2 = j67Var.b;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (((e67) obj2).f > 0) {
                    arrayList2.add(obj2);
                }
            }
            listM1 = i81.m1(arrayList2, 10);
            if (listM1.isEmpty()) {
                tg7Var = n87.c;
                thA = ug7.a(tg7Var);
                if (thA != null) {
                    Log.w("RecapGenres", "genres failed", thA);
                }
                return tg7Var instanceof tg7 ? n87.c : tg7Var;
            }
            File file2 = new File(context.getFilesDir(), "recap_genres.tsv");
            synchronized (s87.b) {
                map = new HashMap();
                if (file2.exists()) {
                    kp2.x0(file2, cx0.a, new z00(map, (byte) 4));
                }
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            arrayList = new ArrayList();
            for (Object obj3 : listM1) {
                gd7 gd7Var = ku.d;
                o87 o87Var = (o87) map.get(y06.W(((e67) obj3).c));
                if (o87Var == null) {
                    arrayList.add(obj3);
                } else if (jCurrentTimeMillis - o87Var.a > (o87Var.c.isEmpty() ? 1814400000L : 10368000000L)) {
                    arrayList.add(obj3);
                }
            }
            if (!arrayList.isEmpty()) {
                qd6 qd6Var = new qd6(bqVar, arrayList, null, (byte) 12);
                this.p0 = null;
                this.i0 = j67Var;
                this.j0 = file2;
                this.k0 = map;
                this.l0 = arrayList;
                this.m0 = listM1;
                this.n0 = jCurrentTimeMillis;
                this.o0 = true;
                objX = c0a.x(20000L, qd6Var, this);
                if (objX == jm1Var) {
                    return jm1Var;
                }
                list = listM1;
                file = file2;
                map2 = map;
            }
            ArrayList arrayList3 = new ArrayList(j81.r0(listM1, 10));
            for (e67 e67Var : listM1) {
                gd7 gd7Var2 = ku.d;
                o87 o87Var2 = (o87) map.get(y06.W(e67Var.c));
                if (o87Var2 == null) {
                    mapB = null;
                } else {
                    if (o87Var2.c.isEmpty()) {
                        o87Var2 = null;
                    }
                    if (o87Var2 != null) {
                        mapB = y12.G(o87Var2.c, o87Var2.b);
                    }
                }
                if (mapB == null) {
                    mapB = he2.X;
                }
                Long l = new Long(e67Var.f);
                if (mapB.isEmpty()) {
                    mapB = s87.b(e67Var, j67Var);
                }
                arrayList3.add(new g76(l, mapB));
            }
            tg7Var = y12.O(arrayList3, j67Var.d);
            thA = ug7.a(tg7Var);
            if (thA != null) {
            }
            if (tg7Var instanceof tg7) {
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j = this.n0;
            list = this.m0;
            arrayList = this.l0;
            map2 = this.k0;
            file = this.j0;
            j67 j67Var2 = this.i0;
            x32.R(obj);
            jCurrentTimeMillis = j;
            j67Var = j67Var2;
            objX = obj;
        }
        Map map3 = (Map) objX;
        if (map3 != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj4 = arrayList.get(i);
                i++;
                e67 e67Var2 = (e67) obj4;
                gd7 gd7Var3 = ku.d;
                String strW = y06.W(e67Var2.c);
                o87 o87Var3 = (o87) map3.get(e67Var2.c);
                if (o87Var3 == null) {
                    o87Var3 = new o87(jCurrentTimeMillis, r26.i0, ge2.X);
                }
                map2.put(strW, o87Var3);
            }
            synchronized (s87.b) {
                s87.d(file, map2);
            }
        }
        listM1 = list;
        map = map2;
        ArrayList arrayList32 = new ArrayList(j81.r0(listM1, 10));
        while (r1.hasNext()) {
        }
        tg7Var = y12.O(arrayList32, j67Var.d);
        thA = ug7.a(tg7Var);
        if (thA != null) {
        }
        if (tg7Var instanceof tg7) {
        }
    }
}

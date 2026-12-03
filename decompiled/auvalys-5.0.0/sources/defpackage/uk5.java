package defpackage;

import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uk5 {
    public static File e;
    public static ScheduledFuture f;
    public static volatile int h;
    public static final uk5 a = new uk5();
    public static final Object b = new Object();
    public static final ku c = new ku();
    public static final HashMap d = new HashMap();
    public static final ScheduledExecutorService g = Executors.newSingleThreadScheduledExecutor(new qz0((byte) 2));

    public static ArrayList c(String str) {
        List listS0 = rp8.s0(str, new String[]{", "}, 6);
        ArrayList arrayList = new ArrayList(j81.r0(listS0, 10));
        Iterator it = listS0.iterator();
        while (it.hasNext()) {
            um2.u((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a8  */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList d(ArrayList arrayList, List list, boolean z, Integer num) {
        x57 x57Var;
        al5 al5Var;
        Object objB;
        List<List> listY;
        Iterator it;
        int i;
        Map map;
        x57 x57Var2 = y57.X;
        long jCurrentTimeMillis = System.currentTimeMillis();
        al5[] al5VarArr = new al5[arrayList.size()];
        float[] fArr = new float[arrayList.size()];
        synchronized (b) {
            try {
                Iterator it2 = arrayList.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    int i3 = i2 + 1;
                    rk5 rk5Var = (rk5) it2.next();
                    String str = (String) i81.L0(rk5Var.c);
                    String str2 = rk5Var.b;
                    List list2 = rk5Var.c;
                    ScheduledExecutorService scheduledExecutorService = wl5.a;
                    x57 x57Var3 = x57Var2;
                    Float fB = wl5.b(rk5Var.a);
                    if (str != null) {
                        it = it2;
                        i = i2;
                        map = (Map) c.b.get(y06.W(str));
                        if (map == null) {
                            map = he2.X;
                        }
                    } else {
                        it = it2;
                        i = i2;
                        map = null;
                    }
                    if (map == null) {
                        map = he2.X;
                    }
                    he2 he2VarG = str != null ? c.g(str) : null;
                    if (he2VarG == null) {
                        he2VarG = he2.X;
                    }
                    al5VarArr[i] = y32.S(str2, list2, fB, map, he2VarG);
                    fArr[i] = e(rk5Var.a, jCurrentTimeMillis);
                    i2 = i3;
                    x57Var2 = x57Var3;
                    it2 = it;
                }
                x57Var = x57Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        bo4 bo4Var = new bo4(new HashMap(), new HashMap(), (byte) 17);
        g94 g94Var = new g94(al5VarArr, (byte) 19);
        HashSet hashSet = new HashSet(list);
        if (num != null) {
            hashSet.add(Integer.valueOf(num.intValue()));
        }
        ps3 ps3VarQ = r55.Q(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = ps3VarQ.iterator();
        while (true) {
            os3 os3Var = (os3) it3;
            if (!os3Var.Z) {
                break;
            }
            Object next = os3Var.next();
            if (!hashSet.contains(Integer.valueOf(((Number) next).intValue()))) {
                arrayList2.add(next);
            }
        }
        Integer num2 = (Integer) i81.S0(list);
        if (num2 != null) {
            objB = g94Var.b(num2);
        } else {
            if (num == null) {
                al5Var = null;
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                n81.v0(arrayList3, list);
                if (z) {
                    listY = r55.Y(arrayList2);
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        if (((rk5) arrayList.get(((Number) obj).intValue())).d) {
                            arrayList4.add(obj);
                        }
                    }
                    ArrayList arrayList5 = new ArrayList();
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        if (!((rk5) arrayList.get(((Number) obj2).intValue())).d) {
                            arrayList5.add(obj2);
                        }
                    }
                    listY = r55.Z(arrayList4, arrayList5);
                }
                al5 al5Var2 = al5Var;
                for (List list3 : listY) {
                    if (!list3.isEmpty()) {
                        List listI = x32.I(list3, g94Var, al5Var2, bo4Var, x57Var, new sv3(fArr, (byte) 2));
                        n81.v0(arrayList3, listI);
                        al5Var2 = (al5) g94Var.b(i81.R0(listI));
                    }
                }
                if (num != null) {
                    arrayList3.add(Integer.valueOf(num.intValue()));
                }
                return arrayList3;
            }
            objB = g94Var.b(num);
        }
        al5Var = (al5) objB;
        ArrayList arrayList32 = new ArrayList(arrayList.size());
        n81.v0(arrayList32, list);
        if (z) {
        }
        al5 al5Var22 = al5Var;
        while (r0.hasNext()) {
        }
        if (num != null) {
        }
        return arrayList32;
    }

    public static float e(String str, long j) {
        if (((Long) d.get(str)) != null) {
            return v62.A(1.0f - ((j - r3.longValue()) / 2.592E8f), 0.0f, 1.0f);
        }
        return 0.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        if (r11 == r13) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0107, code lost:
    
        if (r11 == r13) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0109, code lost:
    
        return r13;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0107 -> B:40:0x010a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, fk1 fk1Var) {
        sk5 sk5Var;
        LinkedHashMap linkedHashMap;
        HashMap map;
        bq bqVar2;
        Iterator it;
        Integer num;
        if (fk1Var instanceof sk5) {
            sk5Var = (sk5) fk1Var;
            int i = sk5Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                sk5Var.n0 = i - Integer.MIN_VALUE;
            } else {
                sk5Var = new sk5(this, fk1Var);
            }
        }
        Object objV = sk5Var.l0;
        jm1 jm1Var = jm1.X;
        int i2 = sk5Var.n0;
        int i3 = 0;
        if (i2 == 0) {
            x32.R(objV);
            id3 id3VarD = bqVar.a().D();
            sk5Var.h0 = bqVar;
            sk5Var.n0 = 1;
            objV = sd0.V(sk5Var, new sc3((byte) 4), id3VarD.a, true, false);
        } else if (i2 == 1) {
            bqVar = sk5Var.h0;
            x32.R(objV);
        } else {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = sk5Var.k0;
            map = sk5Var.j0;
            linkedHashMap = sk5Var.i0;
            bqVar2 = sk5Var.h0;
            x32.R(objV);
            for (xb8 xb8Var : (List) objV) {
                map.put(xb8Var.a, new g76(xb8Var.b, c(xb8Var.c)));
            }
            if (it.hasNext()) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        g76 g76Var = (g76) map.get((String) it2.next());
                        if (g76Var != null) {
                            arrayList.add(g76Var);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        synchronized (b) {
                            try {
                                ku kuVar = c;
                                g76 g76Var2 = (g76) map.get(str);
                                List list2 = g76Var2 != null ? (List) g76Var2.Y : null;
                                if (list2 == null) {
                                    list2 = ge2.X;
                                }
                                kuVar.c(str, arrayList, list2);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        i3++;
                    }
                }
                synchronized (b) {
                    num = new Integer(c.a.size());
                }
                Log.i("MixBook", "learned " + i3 + " stored related lists, " + num + " artists");
                return dj9.a;
            }
            List list3 = (List) it.next();
            vb8 vb8VarA = bqVar2.a().A();
            sk5Var.h0 = bqVar2;
            sk5Var.i0 = linkedHashMap;
            sk5Var.j0 = map;
            sk5Var.k0 = it;
            sk5Var.n0 = 2;
            objV = vb8VarA.d(list3, sk5Var);
        }
        List<ud7> list4 = (List) objV;
        if (list4.isEmpty()) {
            return dj9.a;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (ud7 ud7Var : list4) {
            String str2 = ud7Var.a;
            Object arrayList2 = linkedHashMap2.get(str2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap2.put(str2, arrayList2);
            }
            ((Collection) arrayList2).add(ud7Var.b);
        }
        Set setKeySet = linkedHashMap2.keySet();
        setKeySet.getClass();
        ArrayList arrayList3 = new ArrayList(j81.r0(list4, 10));
        Iterator it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((ud7) it3.next()).b);
        }
        List listS1 = i81.s1(i81.w1(kz7.s0(setKeySet, arrayList3)));
        linkedHashMap = linkedHashMap2;
        map = new HashMap(listS1.size() * 2);
        bqVar2 = bqVar;
        it = i81.C0(listS1, 500).iterator();
        if (it.hasNext()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bq bqVar, String str, List list, fk1 fk1Var) {
        tk5 tk5Var;
        Object tg7Var;
        boolean zContains;
        if (fk1Var instanceof tk5) {
            tk5Var = (tk5) fk1Var;
            int i = tk5Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                tk5Var.l0 = i - Integer.MIN_VALUE;
            } else {
                tk5Var = new tk5(this, fk1Var);
            }
        }
        Object objC = tk5Var.j0;
        jm1 jm1Var = jm1.X;
        int i2 = tk5Var.l0;
        try {
            if (i2 == 0) {
                x32.R(objC);
                if (list.isEmpty()) {
                    return dj9.a;
                }
                synchronized (b) {
                    ku kuVar = c;
                    kuVar.getClass();
                    str.getClass();
                    zContains = kuVar.c.contains(str);
                }
                if (zContains) {
                    return dj9.a;
                }
                vb8 vb8VarA = bqVar.a().A();
                tk5Var.h0 = str;
                tk5Var.i0 = list;
                tk5Var.l0 = 1;
                objC = vb8VarA.c(str, tk5Var);
                if (objC == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list = tk5Var.i0;
                str = tk5Var.h0;
                x32.R(objC);
            }
            tg7Var = (xb8) objC;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        xb8 xb8Var = (xb8) tg7Var;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        for (oc9 oc9Var : list) {
            String str2 = oc9Var.b;
            List list2 = oc9Var.c;
            ArrayList arrayList2 = new ArrayList(j81.r0(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((fv) it.next()).a);
            }
            arrayList.add(new g76(str2, arrayList2));
        }
        synchronized (b) {
            try {
                ku kuVar2 = c;
                List listC = xb8Var != null ? c(xb8Var.c) : null;
                if (listC == null) {
                    listC = ge2.X;
                }
                kuVar2.c(str, arrayList, listC);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        h++;
        ScheduledFuture scheduledFuture = f;
        if (scheduledFuture == null || scheduledFuture.isDone()) {
            f = g.schedule(new kg((byte) 11), 10L, TimeUnit.SECONDS);
        }
        return dj9.a;
    }
}

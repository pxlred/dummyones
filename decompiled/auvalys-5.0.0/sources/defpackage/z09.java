package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class z09 {
    public static final p34 a = o32.e(new mu8(18));
    public static final gd7 b = new gd7("^[A-Za-z0-9_-]{1,64}$");

    public static s09 a(s09 s09Var) {
        List list = s09Var.e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!rp8.e0(((h19) obj).a)) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (hashSet.add(((h19) obj2).a)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            h19 h19Var = (h19) obj3;
            String strA0 = rp8.A0(60, rp8.D0(h19Var.b).toString());
            String str = h19Var.a;
            long j = h19Var.c;
            Long l = h19Var.d;
            String str2 = h19Var.e;
            str.getClass();
            arrayList3.add(new h19(str, strA0, j, l, str2));
        }
        String str3 = s09Var.a;
        String str4 = s09Var.b;
        long j2 = s09Var.c;
        String str5 = s09Var.d;
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new s09(str3, str4, j2, str5, arrayList3);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static p09 b(String str) {
        Object tg7Var;
        Object tg7Var2;
        Object tg7Var3;
        p34 p34Var = a;
        if (str == null || rp8.e0(str)) {
            tg7Var = null;
        } else {
            try {
                Object objD = p34Var.d(str);
                tg7Var = objD instanceof x34 ? (x34) objD : null;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
            }
        }
        x34 x34Var = (x34) tg7Var;
        if (x34Var != null) {
            try {
                tg7Var2 = (s09) p34Var.a(s09.Companion.serializer(), x34Var);
            } catch (Throwable th2) {
                tg7Var2 = new tg7(th2);
            }
            if (tg7Var2 instanceof tg7) {
                tg7Var2 = null;
            }
            s09 s09Var = (s09) tg7Var2;
            if (s09Var != null) {
                if (rp8.e0(s09Var.a)) {
                    s09Var = null;
                }
                if (s09Var != null) {
                    s09 s09VarA = a(s09Var);
                    List list = s09VarA.e;
                    HashSet hashSet = new HashSet();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        hashSet.add(((h19) it.next()).a);
                    }
                    Object obj = x34Var.get("tastes");
                    x34 x34Var2 = obj instanceof x34 ? (x34) obj : null;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (x34Var2 != null) {
                        for (Map.Entry entry : x34Var2.X.entrySet()) {
                            String str2 = (String) entry.getKey();
                            h34 h34Var = (h34) entry.getValue();
                            if (hashSet.contains(str2)) {
                                p34 p34Var2 = ez8.a;
                                h34Var.getClass();
                                try {
                                    tg7Var3 = ez8.b((nz8) ez8.a.a(nz8.Companion.serializer(), h34Var));
                                } catch (Throwable th3) {
                                    tg7Var3 = new tg7(th3);
                                }
                                if (tg7Var3 instanceof tg7) {
                                    tg7Var3 = null;
                                }
                                nz8 nz8Var = (nz8) tg7Var3;
                                if (nz8Var != null) {
                                    linkedHashMap.put(str2, nz8Var);
                                }
                            }
                        }
                    }
                    return new p09(s09VarA, linkedHashMap);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static s09 c(String str) {
        Object tg7Var;
        if (rp8.e0(str)) {
            tg7Var = null;
        } else {
            try {
                tg7Var = (s09) a.b(s09.Companion.serializer(), str);
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
            }
        }
        s09 s09Var = (s09) tg7Var;
        if (s09Var == null) {
            return null;
        }
        if (rp8.e0(s09Var.a)) {
            s09Var = null;
        }
        if (s09Var != null) {
            return a(s09Var);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList d(String str) {
        Object tg7Var;
        if (str == null || rp8.e0(str)) {
            tg7Var = null;
        } else {
            try {
                tg7Var = ((y09) a.b(y09.Companion.serializer(), str)).a;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
            }
        }
        List list = (List) tg7Var;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!rp8.e0(((s09) obj).a)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(a((s09) obj2));
        }
        return arrayList2;
    }

    public static String e(s09 s09Var) {
        return i81.Q0(i81.k1(s09Var.e, new sp7((byte) 16)), ";", null, null, new mu8((byte) 17), 30);
    }
}

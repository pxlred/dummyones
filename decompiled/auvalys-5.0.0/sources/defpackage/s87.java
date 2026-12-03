package defpackage;

import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class s87 {
    public static final p34 a = o32.e(new n07((byte) 11));
    public static final Object b = new Object();
    public static final Set c = rt.i1(new String[]{"Q5", "Q215380", "Q5741069", "Q641066", "Q216337", "Q9212979", "Q2088357"});

    public static final String a(String str, sy5 sy5Var, String str2) {
        t77 t77Var;
        r81 r81Var = new r81((byte) 14);
        r81Var.P(str2);
        r81Var.z("User-Agent", str);
        r81Var.z("Accept", "application/json");
        kg7 kg7VarE = new e77(sy5Var, r81Var.m(), false).e();
        try {
            String strS = null;
            if (kg7VarE.j() && (t77Var = kg7VarE.k0) != null) {
                strS = t77Var.s();
            }
            kg7VarE.close();
            return strS;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map b(e67 e67Var, j67 j67Var) {
        int i;
        Object next;
        s33 s33Var;
        Object tg7Var;
        s33 s33Var2;
        Float fValueOf = Float.valueOf(1.0f);
        String str = e67Var.c;
        j67Var.getClass();
        List list = j67Var.a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            f67 f67Var = (f67) next2;
            if (f67Var.d.contains(e67Var.a) || rp8.R(f67Var.a.c, str, false)) {
                arrayList.add(next2);
            }
        }
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(((f67) obj).a.b);
        }
        Map mapSingletonMap = null;
        if (arrayList2.isEmpty()) {
            s33Var = null;
        } else {
            HashMap map = new HashMap();
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                String str2 = (String) obj2;
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                Pattern patternCompile = Pattern.compile("[^a-z0-9]+");
                patternCompile.getClass();
                String strReplaceAll = patternCompile.matcher(lowerCase).replaceAll(" ");
                strReplaceAll.getClass();
                String strN = u06.n(" ", strReplaceAll, " ");
                s33 s33Var3 = (rp8.R(strN, " koplo ", false) || rp8.R(strN, " dangdut ", false)) ? s33.Z : rp8.R(strN, " campursari ", false) ? s33.h0 : (k64.a(str2) || rp8.R(strN, " sholawat ", false) || rp8.R(strN, " shalawat ", false)) ? s33.w0 : ((zp8.N(strN, " dj ", false) || rp8.R(strN, " remix ", false)) && (rp8.R(strN, " dj ", false) || rp8.R(strN, " jedag ", false) || rp8.R(strN, " breakbeat ", false) || rp8.R(strN, " funkot ", false))) ? s33.t0 : null;
                if (s33Var3 != null) {
                    Integer num = (Integer) map.get(s33Var3);
                    map.put(s33Var3, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                }
            }
            Iterator it2 = map.entrySet().iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                    do {
                        Object next3 = it2.next();
                        int iIntValue2 = ((Number) ((Map.Entry) next3).getValue()).intValue();
                        if (iIntValue < iIntValue2) {
                            next = next3;
                            iIntValue = iIntValue2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null && ((Number) entry.getValue()).intValue() * 2 > arrayList2.size()) {
                s33Var = (s33) entry.getKey();
            }
        }
        if (s33Var != null) {
            Map mapSingletonMap2 = Collections.singletonMap(s33Var, fValueOf);
            mapSingletonMap2.getClass();
            return mapSingletonMap2;
        }
        try {
            uk5 uk5Var = uk5.a;
            str.getClass();
            synchronized (uk5.b) {
                tg7Var = uk5.c.b(str);
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        d64 d64VarB = (d64) tg7Var;
        if (d64VarB == null) {
            Set set = k64.a;
            HashMap map2 = new HashMap();
            int size3 = arrayList2.size();
            while (i < size3) {
                Object obj3 = arrayList2.get(i);
                i++;
                for (Map.Entry entry2 : k64.e((String) obj3).entrySet()) {
                    d64 d64Var = (d64) entry2.getKey();
                    float fFloatValue = ((Number) entry2.getValue()).floatValue();
                    Float f = (Float) map2.get(d64Var);
                    map2.put(d64Var, Float.valueOf((f != null ? f.floatValue() : 0.0f) + fFloatValue));
                }
            }
            d64VarB = k64.b(map2, 2.0f);
        }
        switch (d64VarB == null ? -1 : q87.a[d64VarB.ordinal()]) {
            case 1:
                s33Var2 = s33.j0;
                break;
            case 2:
                s33Var2 = s33.k0;
                break;
            case 3:
            case 4:
                s33Var2 = s33.Y;
                break;
            case 5:
                s33Var2 = s33.X;
                break;
            case 6:
                s33Var2 = s33.w0;
                break;
            default:
                s33Var2 = null;
                break;
        }
        if (s33Var2 != null) {
            mapSingletonMap = Collections.singletonMap(s33Var2, fValueOf);
            mapSingletonMap.getClass();
        }
        return mapSingletonMap == null ? he2.X : mapSingletonMap;
    }

    public static final String c(x34 x34Var, String str) {
        h34 h34Var;
        Object obj = x34Var.get(str);
        x34 x34Var2 = obj instanceof x34 ? (x34) obj : null;
        if (x34Var2 == null || (h34Var = (h34) x34Var2.get("value")) == null) {
            return null;
        }
        c44 c44VarG = i34.g(h34Var);
        if (c44VarG instanceof u34) {
            return null;
        }
        return c44VarG.a();
    }

    public static void d(File file, HashMap map) {
        Object tg7Var;
        try {
            File file2 = new File(file.getParentFile(), "recap_genres.tsv.tmp");
            kp2.B0(file2, i81.Q0(i81.m1(i81.k1(map.entrySet(), new sg5((byte) 24)), 400), "\n", null, null, new n07((byte) 12), 30), cx0.a);
            if (!file2.renameTo(file)) {
                file.delete();
                file2.renameTo(file);
            }
            tg7Var = dj9.a;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            Log.w("RecapGenres", "cache not saved", thA);
        }
    }
}

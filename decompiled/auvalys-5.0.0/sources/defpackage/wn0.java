package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wn0 implements et3 {
    public final zn0 a;
    public final Object b;
    public mq0 c;
    public final ArrayList d;
    public boolean e;
    public boolean f;

    public wn0(tp0 tp0Var, zn0 zn0Var) {
        zn0Var.getClass();
        this.a = zn0Var;
        this.b = new Object();
        this.d = new ArrayList();
    }

    @Override // defpackage.et3
    public final void a(List list) throws or0 {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Set<Set> setC = this.a.c();
            if (setC == null) {
                setC = le2.X;
            }
            for (Set set : setC) {
                Set set2 = set;
                ArrayList arrayList = new ArrayList(j81.r0(set2, 10));
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((vo0) it.next()).a);
                }
                Set setX1 = i81.x1(arrayList);
                if (list.containsAll(setX1)) {
                    List listS1 = i81.s1(set);
                    if (listS1.size() >= 2) {
                        String str = ((vo0) listS1.get(0)).a;
                        String str2 = ((vo0) listS1.get(1)).a;
                        try {
                            if (s55.D(str, this.a) && s55.D(str2, this.a)) {
                                linkedHashSet.add(set);
                                if (!linkedHashMap.containsKey(str)) {
                                    linkedHashMap.put(str, new ArrayList());
                                }
                                Object obj = linkedHashMap.get(str);
                                obj.getClass();
                                ((List) obj).add(str2);
                                if (!linkedHashMap.containsKey(str2)) {
                                    linkedHashMap.put(str2, new ArrayList());
                                }
                                Object obj2 = linkedHashMap.get(str2);
                                obj2.getClass();
                                ((List) obj2).add(str);
                            }
                        } catch (zp3 e) {
                            if (o32.P(5, "CXCP")) {
                                Log.w("CXCP", "Skipping incompatible concurrent pair: " + set + " due to " + e.getMessage());
                            }
                        }
                    }
                } else if (o32.P(5, "CXCP")) {
                    Log.w("CXCP", "Failed to retrieve concurrent camera: " + setX1 + " from " + list);
                }
            }
            synchronized (this.b) {
            }
        } catch (Exception e2) {
            throw new or0("Failed to retrieve concurrent camera id info for camera-pipe.", e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [ge2] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [wn0] */
    public final void b(mq0 mq0Var) throws or0 {
        ?? arrayList;
        mq0Var.getClass();
        synchronized (this.b) {
            this.c = mq0Var;
        }
        ArrayList arrayListA = this.a.a();
        if (arrayListA != null) {
            arrayList = new ArrayList(j81.r0(arrayListA, 10));
            int size = arrayListA.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListA.get(i);
                i++;
                arrayList.add(((vo0) obj).a);
            }
        } else {
            arrayList = ge2.X;
        }
        a(arrayList);
    }
}

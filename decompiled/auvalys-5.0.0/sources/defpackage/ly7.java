package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ly7 {
    public static final List j = Arrays.asList(1, 5, 3);
    public final ArrayList a;
    public final x30 b;
    public final List c;
    public final List d;
    public final List e;
    public final jy7 f;
    public final ut0 g;
    public final int h;
    public final InputConfiguration i;

    public ly7(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ut0 ut0Var, jy7 jy7Var, InputConfiguration inputConfiguration, int i, x30 x30Var) {
        this.a = arrayList;
        this.c = Collections.unmodifiableList(arrayList2);
        this.d = Collections.unmodifiableList(arrayList3);
        this.e = Collections.unmodifiableList(arrayList4);
        this.f = jy7Var;
        this.g = ut0Var;
        this.i = inputConfiguration;
        this.h = i;
        this.b = x30Var;
    }

    public static ly7 a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        mq5 mq5VarV = mq5.v();
        ArrayList arrayList5 = new ArrayList();
        br5 br5VarA = br5.a();
        ArrayList arrayList6 = new ArrayList(hashSet);
        k26 k26VarM = k26.m(mq5VarV);
        ArrayList arrayList7 = new ArrayList(arrayList5);
        rx8 rx8Var = rx8.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = br5VarA.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        return new ly7(arrayList, arrayList2, arrayList3, arrayList4, new ut0(arrayList6, k26VarM, -1, arrayList7, new rx8(arrayMap)), null, null, 0, null);
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            x30 x30Var = (x30) obj;
            arrayList.add(x30Var.a);
            Iterator it = x30Var.b.iterator();
            while (it.hasNext()) {
                arrayList.add((oz1) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}

package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h57 {
    public final ArrayList a;

    public h57(ArrayList arrayList) {
        this.a = new ArrayList(arrayList);
    }

    public static String d(h57 h57Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = h57Var.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((d57) obj).getClass().getSimpleName());
        }
        return String.join(" | ", arrayList);
    }

    public final boolean a(Class cls) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (cls.isAssignableFrom(((d57) obj).getClass())) {
                return true;
            }
        }
        return false;
    }

    public final d57 b(Class cls) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            d57 d57Var = (d57) obj;
            if (d57Var.getClass() == cls) {
                return d57Var;
            }
        }
        return null;
    }

    public final ArrayList c(Class cls) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            d57 d57Var = (d57) obj;
            if (cls.isAssignableFrom(d57Var.getClass())) {
                arrayList.add(d57Var);
            }
        }
        return arrayList;
    }
}

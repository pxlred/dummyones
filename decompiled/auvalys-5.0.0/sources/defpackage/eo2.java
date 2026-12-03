package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class eo2 {
    public static final sw8 a = new sw8(new dh2(9));

    public static List a() {
        return (List) a.getValue();
    }

    public static ArrayList b() {
        List listA = a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            n81.v0(arrayList, ((qn2) it.next()).e());
        }
        return arrayList;
    }

    public static ArrayList c() {
        List listA = a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            qi6 qi6VarA = ((qn2) it.next()).a();
            if (qi6VarA != null) {
                arrayList.add(qi6VarA);
            }
        }
        return arrayList;
    }

    public static co2 d(String str) {
        str.getClass();
        Iterator it = a().iterator();
        while (it.hasNext()) {
            co2 co2Var = (co2) ((qn2) it.next()).c().get(str);
            if (co2Var != null) {
                return co2Var;
            }
        }
        return null;
    }
}

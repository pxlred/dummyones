package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class dx2 {
    public static final HashMap a = new HashMap();

    public static final aw2 a(aq aqVar) {
        Object tg7Var;
        Object objA;
        aqVar.getClass();
        Integer num = aqVar.Z;
        dw1 dw1Var = aw2.X;
        if (num == null) {
            return dw1Var;
        }
        int iIntValue = num.intValue();
        HashMap map = a;
        Object obj = map.get(aqVar);
        if (obj == null) {
            try {
                ps3 ps3Var = new ps3(1, 9, 1);
                ArrayList arrayList = new ArrayList(j81.r0(ps3Var, 10));
                Iterator it = ps3Var.iterator();
                while (((os3) it).Z) {
                    int iNextInt = ((os3) it).nextInt() * 100;
                    ax2 ax2Var = new ax2(iNextInt);
                    List listAsList = Arrays.asList(u02.A(iNextInt));
                    listAsList.getClass();
                    arrayList.add(new eg7(iIntValue, ax2Var, new zw2(listAsList)));
                }
                tg7Var = new ew2(arrayList);
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (ug7.a(tg7Var) == null) {
                objA = tg7Var;
            } else {
                aq aqVar2 = aq.k0;
                objA = dw1Var;
                if (aqVar != aqVar2) {
                    objA = a(aqVar2);
                }
            }
            obj = (aw2) objA;
            map.put(aqVar, obj);
        }
        return (aw2) obj;
    }
}

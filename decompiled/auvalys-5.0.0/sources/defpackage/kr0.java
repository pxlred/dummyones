package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kr0 implements et3 {
    public final Context a;
    public final ir1 b;
    public final Object c;
    public final cn2 d;
    public Map e;

    public kr0(Context context, Object obj, Set set, String str) throws zp3 {
        context.getClass();
        this.a = context;
        obj.getClass();
        this.b = (ir1) obj;
        this.c = new Object();
        this.d = new cn2(str);
        this.e = he2.X;
        try {
            a(i81.s1(set));
        } catch (or0 e) {
            throw new zp3(e);
        }
    }

    @Override // defpackage.et3
    public final void a(List list) throws or0 {
        List<String> listS1;
        sn2 eqVar;
        synchronized (this.c) {
            Set setKeySet = this.e.keySet();
            setKeySet.getClass();
            Set setS1 = setKeySet instanceof Collection ? setKeySet : i81.s1(setKeySet);
            if (setS1.isEmpty()) {
                listS1 = i81.s1(list);
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!setS1.contains(obj)) {
                        arrayList.add(obj);
                    }
                }
                listS1 = arrayList;
            }
        }
        if (!listS1.isEmpty() && o32.P(3, "CXCP")) {
            Log.d("CXCP", "Creating new surface combinations for: " + listS1);
        }
        ir1 ir1Var = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!listS1.isEmpty()) {
            try {
                for (String str : listS1) {
                    zn0 zn0VarA = ir1Var.a();
                    vo0.a(str);
                    lp0 lp0VarB = zn0VarA.b(str);
                    CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                    key.getClass();
                    lq0 lq0Var = new lq0(lp0VarB, new ln8((StreamConfigurationMap) ((uk0) lp0VarB).h(key), lp0VarB));
                    Context context = this.a;
                    qe2 qe2Var = new qe2(str, lq0Var.a());
                    if (Build.VERSION.SDK_INT >= 35) {
                        tp0 tp0Var = (tp0) ir1Var.a.c;
                        kz7.P(tp0Var);
                        eqVar = new eq(lp0VarB, tp0Var, lq0Var, (byte) 25);
                    } else {
                        eqVar = sn2.p;
                    }
                    linkedHashMap.put(str, new ms8(context, lp0VarB, qe2Var, eqVar, this.d));
                }
            } catch (y42 e) {
                throw new or0("Failed to query camera metadata", e);
            } catch (Exception e2) {
                throw new or0("Failed to build surface combinations", e2);
            }
        }
        synchronized (this.c) {
            try {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (this.e.containsKey(str2)) {
                        Object obj2 = this.e.get(str2);
                        obj2.getClass();
                        linkedHashMap2.put(str2, obj2);
                    }
                }
                linkedHashMap2.putAll(linkedHashMap);
                this.e = linkedHashMap2;
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "Committed new surface combination map. Total cameras: " + linkedHashMap2.size());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

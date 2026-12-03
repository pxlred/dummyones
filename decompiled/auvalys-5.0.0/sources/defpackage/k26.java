package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class k26 implements wg1 {
    public static final tg Y;
    public static final k26 Z;
    public final TreeMap X;

    static {
        tg tgVar = new tg((byte) 29);
        Y = tgVar;
        Z = new k26(new TreeMap(tgVar));
    }

    public k26(TreeMap treeMap) {
        this.X = treeMap;
    }

    public static k26 m(wg1 wg1Var) {
        if (k26.class.equals(wg1Var.getClass())) {
            return (k26) wg1Var;
        }
        TreeMap treeMap = new TreeMap(Y);
        for (i30 i30Var : wg1Var.c()) {
            Set<vg1> setE = wg1Var.e(i30Var);
            ArrayMap arrayMap = new ArrayMap();
            for (vg1 vg1Var : setE) {
                arrayMap.put(vg1Var, wg1Var.f(i30Var, vg1Var));
            }
            treeMap.put(i30Var, arrayMap);
        }
        return new k26(treeMap);
    }

    @Override // defpackage.wg1
    public final Object a(i30 i30Var, Object obj) {
        Map map = (Map) this.X.get(i30Var);
        return map == null ? obj : map.get((vg1) Collections.min(map.keySet()));
    }

    @Override // defpackage.wg1
    public final Set c() {
        return Collections.unmodifiableSet(this.X.keySet());
    }

    @Override // defpackage.wg1
    public final Object d(i30 i30Var) {
        Map map = (Map) this.X.get(i30Var);
        if (map != null) {
            return map.get((vg1) Collections.min(map.keySet()));
        }
        w57.g("Option does not exist: ", i30Var);
        return null;
    }

    @Override // defpackage.wg1
    public final Set e(i30 i30Var) {
        Map map = (Map) this.X.get(i30Var);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // defpackage.wg1
    public final Object f(i30 i30Var, vg1 vg1Var) {
        Map map = (Map) this.X.get(i30Var);
        if (map == null) {
            w57.g("Option does not exist: ", i30Var);
            return null;
        }
        if (map.containsKey(vg1Var)) {
            return map.get(vg1Var);
        }
        df5.s("Option does not exist: ", i30Var, " with priority=", vg1Var);
        return null;
    }

    @Override // defpackage.wg1
    public final boolean g(i30 i30Var) {
        return this.X.containsKey(i30Var);
    }

    @Override // defpackage.wg1
    public final void h(tc tcVar) {
        for (Map.Entry entry : this.X.tailMap(new i30("camera2.captureRequest.option.", Void.class, null)).entrySet()) {
            if (!((i30) entry.getKey()).a.startsWith("camera2.captureRequest.option.")) {
                return;
            }
            i30 i30Var = (i30) entry.getKey();
            gm0 gm0Var = (gm0) tcVar.Z;
            wg1 wg1Var = (wg1) tcVar.Y;
            i30Var.getClass();
            gm0Var.Y.x(i30Var, wg1Var.i(i30Var), wg1Var.d(i30Var));
        }
    }

    @Override // defpackage.wg1
    public final vg1 i(i30 i30Var) {
        Map map = (Map) this.X.get(i30Var);
        if (map != null) {
            return (vg1) Collections.min(map.keySet());
        }
        w57.g("Option does not exist: ", i30Var);
        return null;
    }
}

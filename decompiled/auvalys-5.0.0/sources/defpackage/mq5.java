package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mq5 extends k26 {
    public static mq5 v() {
        return new mq5(new TreeMap(k26.Y));
    }

    public static mq5 w(wg1 wg1Var) {
        TreeMap treeMap = new TreeMap(k26.Y);
        for (i30 i30Var : wg1Var.c()) {
            Set<vg1> setE = wg1Var.e(i30Var);
            ArrayMap arrayMap = new ArrayMap();
            for (vg1 vg1Var : setE) {
                arrayMap.put(vg1Var, wg1Var.f(i30Var, vg1Var));
            }
            treeMap.put(i30Var, arrayMap);
        }
        return new mq5(treeMap);
    }

    public final void x(i30 i30Var, vg1 vg1Var, Object obj) {
        vg1 vg1Var2;
        TreeMap treeMap = this.X;
        Map map = (Map) treeMap.get(i30Var);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(i30Var, arrayMap);
            arrayMap.put(vg1Var, obj);
            return;
        }
        vg1 vg1Var3 = (vg1) Collections.min(map.keySet());
        if (Objects.equals(map.get(vg1Var3), obj) || vg1Var3 != (vg1Var2 = vg1.Z) || vg1Var != vg1Var2) {
            map.put(vg1Var, obj);
            return;
        }
        StringBuilder sb = new StringBuilder("Option values conflicts: ");
        sb.append(i30Var.a);
        sb.append(", existing value (");
        sb.append(vg1Var3);
        Object obj2 = map.get(vg1Var3);
        sb.append(")=");
        sb.append(obj2);
        sb.append(", conflicting (");
        sb.append(vg1Var);
        sb.append(")=");
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public final void y(i30 i30Var, Object obj) {
        x(i30Var, vg1.h0, obj);
    }

    public final void z(i30 i30Var) {
        this.X.remove(i30Var);
    }
}

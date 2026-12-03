package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wj8 implements Map.Entry, q44 {
    public final Object X;
    public Object Y;
    public final /* synthetic */ xj8 Z;

    public wj8(xj8 xj8Var) {
        this.Z = xj8Var;
        Map.Entry entry = (Map.Entry) xj8Var.i0;
        entry.getClass();
        this.X = entry.getKey();
        Map.Entry entry2 = (Map.Entry) xj8Var.i0;
        entry2.getClass();
        this.Y = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.X;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.Y;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        xj8 xj8Var = this.Z;
        t98 t98Var = (t98) xj8Var.Z;
        if (t98Var.d().d != xj8Var.Y) {
            qi0.i();
            return null;
        }
        Object obj2 = this.Y;
        t98Var.put(this.X, obj);
        this.Y = obj;
        return obj2;
    }
}

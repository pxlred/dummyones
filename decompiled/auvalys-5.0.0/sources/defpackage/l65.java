package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l65 extends p2 {
    public final /* synthetic */ Map.Entry X;
    public final /* synthetic */ o65 Y;

    public l65(Map.Entry entry, o65 o65Var) {
        this.X = entry;
        this.Y = o65Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.X.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.X;
        return this.Y.d(entry.getKey(), entry.getValue());
    }
}

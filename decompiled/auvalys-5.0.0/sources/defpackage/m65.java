package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m65 implements r13 {
    public final /* synthetic */ o65 a;

    public m65(o65 o65Var) {
        this.a = o65Var;
    }

    @Override // defpackage.r13
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        entry.getClass();
        return new l65(entry, this.a);
    }
}

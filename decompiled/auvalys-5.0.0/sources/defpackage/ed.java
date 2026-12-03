package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ed implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ md Y;

    public /* synthetic */ ed(md mdVar, byte b) {
        this.X = b;
        this.Y = mdVar;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        md mdVar = this.Y;
        switch (b) {
            case 0:
                mdVar.h.setValue((dc) obj);
                break;
            default:
                mdVar.i.setValue((List) obj);
                mdVar.j.setValue(Boolean.TRUE);
                break;
        }
        return dj9Var;
    }
}

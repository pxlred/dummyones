package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h14 extends vd9 {
    public final /* synthetic */ r13 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h14(Iterator it, r13 r13Var) {
        super(it);
        this.Y = r13Var;
    }

    @Override // defpackage.vd9
    public final Object a(Object obj) {
        return this.Y.apply(obj);
    }
}

package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f44 implements gx7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Iterator b;

    public /* synthetic */ f44(Iterator it, byte b) {
        this.a = b;
        this.b = it;
    }

    @Override // defpackage.gx7
    public final Iterator iterator() {
        byte b = this.a;
        return this.b;
    }
}

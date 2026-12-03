package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tt implements gx7 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ tt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.gx7
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new u1((Object[]) obj);
            case 1:
                return ((Iterable) obj).iterator();
            case 2:
                return new hj4(this);
            case 3:
                return m52.H((v13) obj);
            case 4:
                return new px7((String) obj);
            default:
                return new gj4((CharSequence) obj);
        }
    }
}

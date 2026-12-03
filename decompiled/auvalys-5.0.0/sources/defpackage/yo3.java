package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yo3 implements Iterable, o44 {
    public final /* synthetic */ byte X;
    public final Object Y;

    public /* synthetic */ yo3(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                return new ja2((Iterator) ((f13) obj).a());
            case 1:
                return new o02((p02) obj);
            default:
                return new u1((bg2) obj);
        }
    }
}

package defpackage;

import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w2 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Collection Y;

    public /* synthetic */ w2(Collection collection, byte b) {
        this.X = b;
        this.Y = collection;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        boolean zContains;
        byte b = this.X;
        Collection<?> collection = this.Y;
        switch (b) {
            case 0:
                zContains = collection.contains(obj);
                break;
            case 1:
                zContains = collection.contains(obj);
                break;
            default:
                zContains = ((List) obj).retainAll(collection);
                break;
        }
        return Boolean.valueOf(zContains);
    }
}

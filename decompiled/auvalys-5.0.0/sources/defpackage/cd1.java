package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cd1 implements Comparator {
    public final /* synthetic */ Comparator X;
    public final /* synthetic */ Comparator Y;

    public /* synthetic */ cd1(Comparator comparator, Comparator comparator2) {
        this.X = comparator;
        this.Y = comparator2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.X.compare(obj, obj2);
        return iCompare != 0 ? iCompare : this.Y.compare(obj, obj2);
    }
}

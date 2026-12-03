package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hw1 implements tt6 {
    public final /* synthetic */ byte X;

    public /* synthetic */ hw1(byte b) {
        this.X = b;
    }

    @Override // defpackage.tt6
    public final boolean apply(Object obj) {
        boolean zIsEmpty;
        switch (this.X) {
            case 0:
                return ((Map.Entry) obj).getKey() != null;
            case 1:
                return ((String) obj) != null;
            case 2:
                zIsEmpty = ((vc2) obj).f.b.isEmpty();
                break;
            default:
                zIsEmpty = ((vc2) obj).f.a.isEmpty();
                break;
        }
        return !zIsEmpty;
    }
}

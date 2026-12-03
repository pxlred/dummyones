package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mg4 implements Comparator {
    public final /* synthetic */ byte X;
    public final /* synthetic */ tg Y;

    public /* synthetic */ mg4(tg tgVar, byte b) {
        this.X = b;
        this.Y = tgVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.X;
        tg tgVar = this.Y;
        switch (b) {
            case 0:
                return tgVar.compare(((gk6) obj).a.b, ((gk6) obj2).a.b);
            case 1:
                return tgVar.compare(((xb8) obj).b, ((xb8) obj2).b);
            case 2:
                return tgVar.compare(((cu) obj).b, ((cu) obj2).b);
            default:
                return tgVar.compare(((ec) obj).b, ((ec) obj2).b);
        }
    }
}

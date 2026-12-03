package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cb3 implements p73 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Iterable Y;

    public /* synthetic */ cb3(Iterable iterable, byte b) {
        this.X = b;
        this.Y = iterable;
    }

    @Override // defpackage.p73
    public final String a(Object obj) {
        switch (this.X) {
            case 0:
                return ((ef6) obj).b;
            default:
                return ((if6) obj).b;
        }
    }

    @Override // defpackage.p73
    public final Iterator g() {
        switch (this.X) {
        }
        return this.Y.iterator();
    }
}

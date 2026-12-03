package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class od2 implements Runnable {
    public final ArrayList X;
    public final byte Y;

    /* JADX WARN: Multi-variable type inference failed */
    public od2(List list, int i, Throwable th) {
        d6.v("initCallbacks cannot be null", list);
        this.X = new ArrayList(list);
        this.Y = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.X;
        int size = arrayList.size();
        int i = 0;
        if (this.Y != 1) {
            while (i < size) {
                ((kw1) arrayList.get(i)).b.Y = s38.r;
                i++;
            }
            return;
        }
        while (i < size) {
            kw1 kw1Var = (kw1) arrayList.get(i);
            kw1Var.a.setValue(Boolean.TRUE);
            kw1Var.b.Y = new wl3(true);
            i++;
        }
    }
}

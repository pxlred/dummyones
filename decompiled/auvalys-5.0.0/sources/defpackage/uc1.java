package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uc1 implements Iterator {
    public int X;
    public int Y;
    public int Z;
    public final /* synthetic */ vc1 h0;

    public uc1(vc1 vc1Var) {
        this.h0 = vc1Var;
        this.X = vc1Var.h0;
        this.Y = vc1Var.isEmpty() ? -1 : 0;
        this.Z = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Y >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        vc1 vc1Var = this.h0;
        if (vc1Var.h0 != this.X) {
            qi0.i();
            return null;
        }
        if (!hasNext()) {
            ju1.p();
            return null;
        }
        int i = this.Y;
        this.Z = i;
        Object obj = vc1Var.e()[i];
        int i2 = this.Y + 1;
        if (i2 >= vc1Var.i0) {
            i2 = -1;
        }
        this.Y = i2;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        vc1 vc1Var = this.h0;
        if (vc1Var.h0 != this.X) {
            qi0.i();
            return;
        }
        w02.K("no calls to next() since the last call to remove()", this.Z >= 0);
        this.X += 32;
        vc1Var.remove(vc1Var.e()[this.Z]);
        this.Y--;
        this.Z = -1;
    }
}

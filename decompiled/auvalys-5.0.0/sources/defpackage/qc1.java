package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qc1 implements Iterator {
    public int X;
    public int Y;
    public int Z;
    public final /* synthetic */ tc1 h0;
    public final /* synthetic */ byte i0;
    public final /* synthetic */ tc1 j0;

    public qc1(tc1 tc1Var, byte b) {
        this.i0 = b;
        this.j0 = tc1Var;
        this.h0 = tc1Var;
        this.X = tc1Var.i0;
        this.Y = tc1Var.isEmpty() ? -1 : 0;
        this.Z = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Y >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object sc1Var;
        tc1 tc1Var = this.h0;
        if (tc1Var.i0 != this.X) {
            qi0.i();
            return null;
        }
        if (!hasNext()) {
            ju1.p();
            return null;
        }
        int i = this.Y;
        this.Z = i;
        byte b = this.i0;
        tc1 tc1Var2 = this.j0;
        switch (b) {
            case 0:
                sc1Var = tc1Var2.j()[i];
                break;
            case 1:
                sc1Var = new sc1(tc1Var2, i);
                break;
            default:
                sc1Var = tc1Var2.k()[i];
                break;
        }
        int i2 = this.Y + 1;
        if (i2 >= tc1Var.j0) {
            i2 = -1;
        }
        this.Y = i2;
        return sc1Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        tc1 tc1Var = this.h0;
        if (tc1Var.i0 != this.X) {
            qi0.i();
            return;
        }
        w02.K("no calls to next() since the last call to remove()", this.Z >= 0);
        this.X += 32;
        int i = this.Z;
        Object obj = tc1.n0;
        tc1Var.remove(tc1Var.j()[i]);
        this.Y--;
        this.Z = -1;
    }
}

package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g14 extends jj9 {
    public int X;
    public Object Y;
    public final /* synthetic */ byte Z;
    public final Iterator h0;
    public final /* synthetic */ Object i0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g14(gz7 gz7Var) {
        this();
        this.Z = (byte) 1;
        this.i0 = gz7Var;
        this.h0 = gz7Var.Z.iterator();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        w02.L(this.X != 4);
        int iD = wl1.D(this.X);
        if (iD == 0) {
            return true;
        }
        if (iD != 2) {
            this.X = 4;
            byte b = this.Z;
            Object obj = null;
            Object obj2 = this.i0;
            Iterator it = this.h0;
            switch (b) {
                case 0:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((tt6) obj2).apply(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.X = 3;
                    break;
                case 1:
                    while (it.hasNext()) {
                        next = it.next();
                        if (((gz7) obj2).h0.contains(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.X = 3;
                    break;
                default:
                    while (it.hasNext()) {
                        next = it.next();
                        if (!((b68) ((gz7) obj2).h0).h0.equals(next)) {
                            obj = next;
                            break;
                        }
                    }
                    this.X = 3;
                    break;
            }
            this.Y = obj;
            if (this.X != 3) {
                this.X = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ju1.p();
            return null;
        }
        this.X = 2;
        Object obj = this.Y;
        this.Y = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g14(Iterator it, tt6 tt6Var) {
        this();
        this.Z = (byte) 0;
        this.h0 = it;
        this.i0 = tt6Var;
    }

    public g14() {
        this.X = 2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g14(gz7 gz7Var, byte b) {
        this();
        this.Z = (byte) 2;
        this.i0 = gz7Var;
        this.h0 = gz7Var.Z.iterator();
    }
}

package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kt implements Iterator, o44 {
    public int X;
    public int Y;
    public boolean Z;
    public final /* synthetic */ byte h0;
    public final /* synthetic */ Object i0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public kt(ot otVar, byte b) {
        this(otVar.Z);
        this.h0 = b;
        switch (b) {
            case 1:
                this.i0 = otVar;
                this(otVar.Z);
                break;
            default:
                this.i0 = otVar;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Y < this.X;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objE;
        if (!hasNext()) {
            ju1.p();
            return null;
        }
        int i = this.Y;
        byte b = this.h0;
        Object obj = this.i0;
        switch (b) {
            case 0:
                objE = ((ot) obj).e(i);
                break;
            case 1:
                objE = ((ot) obj).h(i);
                break;
            default:
                objE = ((qt) obj).Y[i];
                break;
        }
        this.Y++;
        this.Z = true;
        return objE;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.Z) {
            qi0.p("Call next() before removing an element.");
            return;
        }
        int i = this.Y - 1;
        this.Y = i;
        byte b = this.h0;
        Object obj = this.i0;
        switch (b) {
            case 0:
                ((ot) obj).f(i);
                break;
            case 1:
                ((ot) obj).f(i);
                break;
            default:
                ((qt) obj).a(i);
                break;
        }
        this.X--;
        this.Z = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public kt(qt qtVar) {
        this(qtVar.Z);
        this.h0 = (byte) 2;
        this.i0 = qtVar;
    }

    public kt(int i) {
        this.X = i;
    }
}

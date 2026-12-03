package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kx7 implements Iterator, ek1, o44 {
    public byte X;
    public Object Y;
    public ek1 Z;

    public final RuntimeException a() {
        byte b = this.X;
        if (b == 4) {
            return new NoSuchElementException();
        }
        if (b == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + ((int) this.X));
    }

    public final void b(ek1 ek1Var, Object obj) {
        this.Y = obj;
        this.X = (byte) 3;
        this.Z = ek1Var;
        ek1Var.getClass();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b;
        while (true) {
            b = this.X;
            if (b != 0) {
                break;
            }
            this.X = (byte) 5;
            ek1 ek1Var = this.Z;
            ek1Var.getClass();
            this.Z = null;
            ek1Var.u(dj9.a);
        }
        if (b == 1) {
            throw null;
        }
        if (b == 2 || b == 3) {
            return true;
        }
        if (b == 4) {
            return false;
        }
        throw a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.X;
        if (b == 0 || b == 1) {
            if (hasNext()) {
                return next();
            }
            ju1.p();
            return null;
        }
        if (b == 2) {
            this.X = (byte) 1;
            throw null;
        }
        if (b != 3) {
            throw a();
        }
        this.X = (byte) 0;
        Object obj = this.Y;
        this.Y = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.ek1
    public final void u(Object obj) {
        x32.R(obj);
        this.X = (byte) 4;
    }

    @Override // defpackage.ek1
    public final zl1 z() {
        return de2.X;
    }
}

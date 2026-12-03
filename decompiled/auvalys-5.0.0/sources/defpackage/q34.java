package defpackage;

import java.nio.charset.CharacterCodingException;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q34 implements Iterator, o44 {
    public final u24 X;
    public final u67 Y;
    public final w44 Z;
    public boolean h0 = true;
    public boolean i0;

    public q34(u24 u24Var, u67 u67Var, w44 w44Var) {
        this.X = u24Var;
        this.Y = u67Var;
        this.Z = w44Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.i0) {
            return false;
        }
        u67 u67Var = this.Y;
        if (u67Var.w() == 9) {
            this.i0 = true;
            u67Var.h((byte) 9);
            if (u67Var.w() == 10) {
                return false;
            }
            if (u67Var.w() != 8) {
                u67Var.p();
                return false;
            }
            s1.r(u67Var, "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn't merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead.", 0, null, 6);
            throw null;
        }
        if (u67Var.w() != 10 || this.i0) {
            return true;
        }
        String strI0 = eh9.I0((byte) 9);
        int i = u67Var.Y;
        int i2 = i > 0 ? i - 1 : i;
        dt dtVar = u67Var.m0;
        s1.r(u67Var, u06.o("Expected ", strI0, ", but had '", (i == dtVar.Y || i2 < 0) ? "EOF" : String.valueOf(dtVar.X[i2]), "' instead"), i2, null, 4);
        throw null;
    }

    @Override // java.util.Iterator
    public final Object next() throws CharacterCodingException {
        boolean z = this.h0;
        u67 u67Var = this.Y;
        if (z) {
            this.h0 = false;
        } else {
            u67Var.i(',');
        }
        w44 w44Var = this.Z;
        return new dp8(this.X, v1a.Z, u67Var, w44Var.d(), null).a(w44Var);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gj4 implements Iterator, o44 {
    public final CharSequence X;
    public byte Y;
    public int Z;
    public int h0;
    public int i0;

    public gj4(CharSequence charSequence) {
        this.X = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        byte b = this.Y;
        if (b != 0) {
            return b == 1;
        }
        if (this.i0 < 0) {
            this.Y = (byte) 2;
            return false;
        }
        CharSequence charSequence = this.X;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i3 = this.Z; i3 < length2; i3++) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i3 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i3;
                this.Y = (byte) 1;
                this.i0 = i;
                this.h0 = length;
                return true;
            }
        }
        i = -1;
        this.Y = (byte) 1;
        this.i0 = i;
        this.h0 = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ju1.p();
            return null;
        }
        this.Y = (byte) 0;
        int i = this.h0;
        int i2 = this.Z;
        this.Z = this.i0 + i;
        return this.X.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

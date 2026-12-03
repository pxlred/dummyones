package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wf8 implements Iterator {
    public String Y;
    public final CharSequence Z;
    public final xw0 h0;
    public final /* synthetic */ tc7 k0;
    public int X = 2;
    public int i0 = 0;
    public int j0 = Integer.MAX_VALUE;

    public wf8(tc7 tc7Var, ya4 ya4Var, CharSequence charSequence) {
        this.k0 = tc7Var;
        this.h0 = (xw0) ya4Var.X;
        this.Z = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        int i;
        xw0 xw0Var;
        w02.L(this.X != 4);
        int iD = wl1.D(this.X);
        if (iD == 0) {
            return true;
        }
        if (iD != 2) {
            this.X = 4;
            int i2 = this.i0;
            while (true) {
                int length = this.i0;
                if (length == -1) {
                    this.X = 3;
                    string = null;
                    break;
                }
                uw0 uw0Var = (uw0) this.k0.Y;
                CharSequence charSequence = this.Z;
                int length2 = charSequence.length();
                w02.H(length, length2);
                while (true) {
                    if (length >= length2) {
                        length = -1;
                        break;
                    }
                    if (uw0Var.b(charSequence.charAt(length))) {
                        break;
                    }
                    length++;
                }
                if (length == -1) {
                    length = charSequence.length();
                    this.i0 = -1;
                    i = -1;
                } else {
                    i = length + 1;
                    this.i0 = i;
                }
                if (i == i2) {
                    int i3 = i + 1;
                    this.i0 = i3;
                    if (i3 > charSequence.length()) {
                        this.i0 = -1;
                    }
                } else {
                    while (true) {
                        xw0Var = this.h0;
                        if (i2 >= length || !xw0Var.b(charSequence.charAt(i2))) {
                            break;
                        }
                        i2++;
                    }
                    while (length > i2 && xw0Var.b(charSequence.charAt(length - 1))) {
                        length--;
                    }
                    int i4 = this.j0;
                    if (i4 == 1) {
                        length = charSequence.length();
                        this.i0 = -1;
                        while (length > i2 && xw0Var.b(charSequence.charAt(length - 1))) {
                            length--;
                        }
                    } else {
                        this.j0 = i4 - 1;
                    }
                    string = charSequence.subSequence(i2, length).toString();
                }
            }
            this.Y = string;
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
        String str = this.Y;
        this.Y = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}

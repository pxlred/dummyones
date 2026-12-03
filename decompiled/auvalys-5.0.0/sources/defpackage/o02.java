package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o02 implements Iterator, o44 {
    public int X = -1;
    public int Y;
    public int Z;
    public ps3 h0;
    public int i0;
    public final /* synthetic */ p02 j0;

    public o02(p02 p02Var) {
        this.j0 = p02Var;
        int iB = v62.B(0, 0, p02Var.a.length());
        this.Y = iB;
        this.Z = iB;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        p02 p02Var = this.j0;
        CharSequence charSequence = p02Var.a;
        int i = this.Z;
        if (i < 0) {
            this.X = 0;
            this.h0 = null;
            return;
        }
        int i2 = p02Var.b;
        if (i2 > 0) {
            int i3 = this.i0 + 1;
            this.i0 = i3;
            if (i3 < i2) {
                if (i > charSequence.length()) {
                    int i4 = this.Y;
                    charSequence.getClass();
                    this.h0 = new ps3(i4, charSequence.length() - 1, 1);
                    this.Z = -1;
                } else {
                    g76 g76Var = (g76) p02Var.c.l(charSequence, Integer.valueOf(this.Z));
                    if (g76Var == null) {
                        int i5 = this.Y;
                        charSequence.getClass();
                        this.h0 = new ps3(i5, charSequence.length() - 1, 1);
                        this.Z = -1;
                    } else {
                        int iIntValue = ((Number) g76Var.X).intValue();
                        int iIntValue2 = ((Number) g76Var.Y).intValue();
                        this.h0 = v62.n0(this.Y, iIntValue);
                        int i6 = iIntValue + iIntValue2;
                        this.Y = i6;
                        this.Z = i6 + (iIntValue2 == 0 ? 1 : 0);
                    }
                }
            }
        }
        this.X = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.X == -1) {
            a();
        }
        return this.X == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.X == -1) {
            a();
        }
        if (this.X == 0) {
            ju1.p();
            return null;
        }
        ps3 ps3Var = this.h0;
        ps3Var.getClass();
        this.h0 = null;
        this.X = -1;
        return ps3Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

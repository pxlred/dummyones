package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xm7 extends an7 implements Iterator {
    public ym7 X;
    public ym7 Y;

    @Override // defpackage.an7
    public final void a(ym7 ym7Var) {
        ym7 ym7Var2 = this.X;
        ym7 ym7Var3 = null;
        if (ym7Var2 == ym7Var && ym7Var == this.Y) {
            this.Y = null;
            this.X = null;
            ym7Var2 = null;
        }
        ym7 ym7Var4 = ym7Var2;
        if (ym7Var2 == ym7Var) {
            ym7Var4 = ym7Var2.h0;
            this.X = ym7Var4;
        }
        ym7 ym7Var5 = this.Y;
        if (ym7Var5 == ym7Var) {
            if (ym7Var5 != ym7Var4 && ym7Var4 != null) {
                ym7Var3 = ym7Var5.Z;
            }
            this.Y = ym7Var3;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Y != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ym7 ym7Var = this.Y;
        ym7 ym7Var2 = this.X;
        this.Y = (ym7Var == ym7Var2 || ym7Var2 == null) ? null : ym7Var.Z;
        return ym7Var;
    }
}

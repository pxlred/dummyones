package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zm7 extends an7 implements Iterator {
    public ym7 X;
    public boolean Y = true;
    public final /* synthetic */ bn7 Z;

    public zm7(bn7 bn7Var) {
        this.Z = bn7Var;
    }

    @Override // defpackage.an7
    public final void a(ym7 ym7Var) {
        ym7 ym7Var2 = this.X;
        if (ym7Var == ym7Var2) {
            ym7 ym7Var3 = ym7Var2.h0;
            this.X = ym7Var3;
            this.Y = ym7Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.Y) {
            return this.Z.X != null;
        }
        ym7 ym7Var = this.X;
        return (ym7Var == null || ym7Var.Z == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.Y) {
            this.Y = false;
            ym7 ym7Var = this.Z.X;
            this.X = ym7Var;
            return ym7Var;
        }
        ym7 ym7Var2 = this.X;
        ym7 ym7Var3 = ym7Var2 != null ? ym7Var2.Z : null;
        this.X = ym7Var3;
        return ym7Var3;
    }
}

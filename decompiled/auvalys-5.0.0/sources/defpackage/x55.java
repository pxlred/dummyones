package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x55 extends z55 implements Iterator, o44 {
    public final /* synthetic */ byte i0;

    public x55(a65 a65Var, byte b) {
        this.i0 = b;
        this.h0 = a65Var;
        this.Y = -1;
        this.Z = a65Var.l0;
        c();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.i0) {
            case 0:
                b();
                int i = this.X;
                a65 a65Var = (a65) this.h0;
                if (i >= a65Var.j0) {
                    ju1.p();
                    break;
                } else {
                    this.X = i + 1;
                    this.Y = i;
                    y55 y55Var = new y55(a65Var, i);
                    c();
                    break;
                }
            case 1:
                b();
                int i2 = this.X;
                a65 a65Var2 = (a65) this.h0;
                if (i2 >= a65Var2.j0) {
                    ju1.p();
                    break;
                } else {
                    this.X = i2 + 1;
                    this.Y = i2;
                    Object obj = a65Var2.X[i2];
                    c();
                    break;
                }
            default:
                b();
                int i3 = this.X;
                a65 a65Var3 = (a65) this.h0;
                if (i3 >= a65Var3.j0) {
                    ju1.p();
                    break;
                } else {
                    this.X = i3 + 1;
                    this.Y = i3;
                    Object[] objArr = a65Var3.Y;
                    objArr.getClass();
                    Object obj2 = objArr[this.Y];
                    c();
                    break;
                }
        }
        return null;
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qo9 extends ro9 implements Iterable, o44 {
    public final String X;
    public final float Y;
    public final float Z;
    public final float h0;
    public final float i0;
    public final float j0;
    public final float k0;
    public final float l0;
    public final List m0;
    public final ArrayList n0;

    public qo9(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, ArrayList arrayList) {
        this.X = str;
        this.Y = f;
        this.Z = f2;
        this.h0 = f3;
        this.i0 = f4;
        this.j0 = f5;
        this.k0 = f6;
        this.l0 = f7;
        this.m0 = list;
        this.n0 = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof qo9)) {
            return false;
        }
        qo9 qo9Var = (qo9) obj;
        return tt3.o0(this.X, qo9Var.X) && this.Y == qo9Var.Y && this.Z == qo9Var.Z && this.h0 == qo9Var.h0 && this.i0 == qo9Var.i0 && this.j0 == qo9Var.j0 && this.k0 == qo9Var.k0 && this.l0 == qo9Var.l0 && tt3.o0(this.m0, qo9Var.m0) && this.n0.equals(qo9Var.n0);
    }

    public final int hashCode() {
        return this.n0.hashCode() + fo0.f(yf9.b(this.l0, yf9.b(this.k0, yf9.b(this.j0, yf9.b(this.i0, yf9.b(this.h0, yf9.b(this.Z, yf9.b(this.Y, this.X.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.m0);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new yb6(this);
    }
}

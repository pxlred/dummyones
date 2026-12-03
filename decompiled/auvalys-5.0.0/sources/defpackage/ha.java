package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ha implements g23, Serializable {
    public final Object X;
    public final Class Y;
    public final String Z;
    public final String h0;
    public final boolean i0 = false;
    public final byte j0;
    public final int k0;

    /* JADX WARN: Multi-variable type inference failed */
    public ha(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.X = obj;
        this.Y = cls;
        this.Z = str;
        this.h0 = str2;
        this.j0 = i;
        this.k0 = i2 >> 1;
    }

    @Override // defpackage.g23
    public final int c() {
        return this.j0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ha)) {
            return false;
        }
        ha haVar = (ha) obj;
        return this.i0 == haVar.i0 && this.j0 == haVar.j0 && this.k0 == haVar.k0 && this.X.equals(haVar.X) && this.Y.equals(haVar.Y) && this.Z.equals(haVar.Z) && this.h0.equals(haVar.h0);
    }

    public final int hashCode() {
        return ((((u06.c(u06.c((this.Y.hashCode() + (this.X.hashCode() * 31)) * 31, 31, this.Z), 31, this.h0) + (this.i0 ? 1231 : 1237)) * 31) + this.j0) * 31) + this.k0;
    }

    public final String toString() {
        dd7.a.getClass();
        return ed7.a(this);
    }
}

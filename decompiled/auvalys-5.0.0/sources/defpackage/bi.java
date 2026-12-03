package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bi implements j46 {
    public final Context a;
    public final r02 b;
    public final z46 c;

    public bi(Context context, r02 r02Var, z46 z46Var) {
        this.a = context;
        this.b = r02Var;
        this.c = z46Var;
    }

    @Override // defpackage.j46
    public final i46 a() {
        return new ai(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!bi.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        bi biVar = (bi) obj;
        return tt3.o0(this.a, biVar.a) && tt3.o0(this.b, biVar.b) && di9.a(-43234558140743680L, -43234558140743680L) && this.c.equals(biVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + wl1.c(-43234558140743680L, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }
}

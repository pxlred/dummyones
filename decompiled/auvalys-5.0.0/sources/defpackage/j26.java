package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j26 {
    public final Context a;
    public final e68 b;
    public final zo7 c;
    public final nt6 d;
    public final String e;
    public final ap2 f;
    public final ri0 g;
    public final ri0 h;
    public final ri0 i;
    public final in2 j;

    public j26(Context context, e68 e68Var, zo7 zo7Var, nt6 nt6Var, String str, ap2 ap2Var, ri0 ri0Var, ri0 ri0Var2, ri0 ri0Var3, in2 in2Var) {
        this.a = context;
        this.b = e68Var;
        this.c = zo7Var;
        this.d = nt6Var;
        this.e = str;
        this.f = ap2Var;
        this.g = ri0Var;
        this.h = ri0Var2;
        this.i = ri0Var3;
        this.j = in2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j26)) {
            return false;
        }
        j26 j26Var = (j26) obj;
        return tt3.o0(this.a, j26Var.a) && tt3.o0(this.b, j26Var.b) && this.c == j26Var.c && this.d == j26Var.d && tt3.o0(this.e, j26Var.e) && tt3.o0(this.f, j26Var.f) && this.g == j26Var.g && this.h == j26Var.h && this.i == j26Var.i && tt3.o0(this.j, j26Var.j);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        String str = this.e;
        return this.j.a.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Options(context=" + this.a + ", size=" + this.b + ", scale=" + this.c + ", precision=" + this.d + ", diskCacheKey=" + this.e + ", fileSystem=" + this.f + ", memoryCachePolicy=" + this.g + ", diskCachePolicy=" + this.h + ", networkCachePolicy=" + this.i + ", extras=" + this.j + ")";
    }
}

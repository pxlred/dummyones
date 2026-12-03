package defpackage;

import android.util.Size;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rn8 {
    public final int a;
    public final Size b;
    public final int c;
    public final String d;
    public final s36 e;
    public final w36 f;
    public final r36 g;
    public final u36 h;
    public final js5 i;
    public final v36 j;
    public ir0 k;

    public rn8(int i, Size size, int i2, String str, s36 s36Var, w36 w36Var, r36 r36Var, u36 u36Var, js5 js5Var, v36 v36Var) {
        size.getClass();
        str.getClass();
        this.a = i;
        this.b = size;
        this.c = i2;
        this.d = str;
        this.e = s36Var;
        this.f = w36Var;
        this.g = r36Var;
        this.h = u36Var;
        this.i = js5Var;
        this.j = v36Var;
    }

    public final boolean a() {
        v36 v36Var;
        u36 u36Var = this.h;
        if (u36Var == null) {
            return true;
        }
        long j = u36Var.a;
        if (u36.a(j, 0L) || u36.a(j, 1L) || u36.a(j, 3L) || (v36Var = this.j) == null) {
            return true;
        }
        long j2 = v36Var.a;
        return v36.a(j2, 0L) || v36.a(j2, 1L);
    }

    public final String toString() {
        return u06.k(this.a, "Output-");
    }
}

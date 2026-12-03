package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m77 {
    public final Context a;
    public final wk3 b;
    public final sw8 c;
    public final sw8 d;
    public final sw8 e;
    public final zd1 f;

    public m77(Context context, wk3 wk3Var, sw8 sw8Var, sw8 sw8Var2, sw8 sw8Var3, zd1 zd1Var) {
        this.a = context;
        this.b = wk3Var;
        this.c = sw8Var;
        this.d = sw8Var2;
        this.e = sw8Var3;
        this.f = zd1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m77) {
            m77 m77Var = (m77) obj;
            return tt3.o0(this.a, m77Var.a) && this.b.equals(m77Var.b) && this.c == m77Var.c && this.d == m77Var.d && this.e == m77Var.e && this.f == m77Var.f;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f.hashCode() + ((qi0.h0.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
    }

    public final String toString() {
        return "Options(application=" + this.a + ", defaults=" + this.b + ", mainCoroutineContextLazy=" + this.c + ", memoryCacheLazy=" + this.d + ", diskCacheLazy=" + this.e + ", eventListenerFactory=" + qi0.h0 + ", componentRegistry=" + this.f + ", logger=null)";
    }
}

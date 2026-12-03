package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r31 implements f74 {
    @Override // defpackage.f74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        float fJ0 = e85Var.j0(qi1.g(j));
        xp5 xp5Var = aa9.a;
        int iM0 = e85Var.M0(d72.a(fJ0, 384.0f) >= 0 ? 256.0f : d72.a(fJ0, 330.0f) >= 0 ? 238.0f : 200.0f);
        if (!((iM0 >= 0) & (iM0 >= 0))) {
            iq3.a("width and height must be >= 0");
        }
        ud6 ud6VarS = x75Var.S(ri1.h(iM0, iM0, iM0, iM0));
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 4));
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface h74 extends b02 {
    default int G0(iz4 iz4Var, x75 x75Var, int i) {
        return j(new zt3(iz4Var, iz4Var.getLayoutDirection()), new lw1(x75Var, bw5.X, cw5.Y, (byte) 2), ri1.b(0, i, 0, 0, 13)).a();
    }

    default int O0(iz4 iz4Var, x75 x75Var, int i) {
        return j(new zt3(iz4Var, iz4Var.getLayoutDirection()), new lw1(x75Var, bw5.X, cw5.X, (byte) 2), ri1.b(0, 0, 0, i, 7)).b();
    }

    c85 j(e85 e85Var, x75 x75Var, long j);

    default int u(iz4 iz4Var, x75 x75Var, int i) {
        return j(new zt3(iz4Var, iz4Var.getLayoutDirection()), new lw1(x75Var, bw5.Y, cw5.X, (byte) 2), ri1.b(0, 0, 0, i, 7)).b();
    }

    default int x0(iz4 iz4Var, x75 x75Var, int i) {
        return j(new zt3(iz4Var, iz4Var.getLayoutDirection()), new lw1(x75Var, bw5.Y, cw5.Y, (byte) 2), ri1.b(0, i, 0, 0, 13)).a();
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class th4 implements ai4 {
    public final uh4 X;
    public final bi4 Y;

    public th4(bi4 bi4Var, uh4 uh4Var) {
        this.Y = bi4Var;
        this.X = uh4Var;
    }

    @yz5(nh4.ON_DESTROY)
    public void onDestroy(bi4 bi4Var) {
        this.X.m(bi4Var);
    }

    @yz5(nh4.ON_START)
    public void onStart(bi4 bi4Var) {
        this.X.g(bi4Var);
    }

    @yz5(nh4.ON_STOP)
    public void onStop(bi4 bi4Var) {
        this.X.h(bi4Var);
    }
}

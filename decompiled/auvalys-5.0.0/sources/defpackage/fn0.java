package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fn0 implements ak3 {
    public final en0 a;

    public fn0(en0 en0Var) {
        this.a = en0Var;
    }

    @Override // defpackage.ak3
    public final rx8 d() {
        return this.a.d();
    }

    @Override // defpackage.ak3
    public final int f() {
        int iD = wl1.D(this.a.f());
        if (iD == 1) {
            return 2;
        }
        if (iD != 2) {
            return iD != 3 ? 0 : 1;
        }
        return 3;
    }

    @Override // defpackage.ak3
    public final long g() {
        return this.a.g();
    }
}

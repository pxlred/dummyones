package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class hs8 implements rm7 {
    public final bz2 X;
    public final String Y;
    public boolean Z;

    public hs8(bz2 bz2Var, String str) {
        this.X = bz2Var;
        this.Y = str;
    }

    public final void d() {
        if (this.Z) {
            w02.B0(21, "statement is closed");
            throw null;
        }
    }

    @Override // defpackage.rm7
    public void i() {
        d();
    }

    @Override // defpackage.rm7
    public void reset() {
        d();
    }
}

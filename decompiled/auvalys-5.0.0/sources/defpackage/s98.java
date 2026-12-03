package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s98 extends bk8 {
    public tb6 c;
    public int d;

    public s98(long j, tb6 tb6Var) {
        super(j);
        this.c = tb6Var;
    }

    @Override // defpackage.bk8
    public final void a(bk8 bk8Var) {
        bk8Var.getClass();
        s98 s98Var = (s98) bk8Var;
        synchronized (sd0.q) {
            this.c = s98Var.c;
            this.d = s98Var.d;
        }
    }

    @Override // defpackage.bk8
    public final bk8 b(long j) {
        return new s98(j, this.c);
    }
}

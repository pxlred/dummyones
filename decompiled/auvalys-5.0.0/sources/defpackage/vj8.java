package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vj8 extends bk8 {
    public x2 c;
    public int d;
    public int e;

    public vj8(long j, x2 x2Var) {
        super(j);
        this.c = x2Var;
    }

    @Override // defpackage.bk8
    public final void a(bk8 bk8Var) {
        synchronized (l80.u) {
            bk8Var.getClass();
            this.c = ((vj8) bk8Var).c;
            this.d = ((vj8) bk8Var).d;
            this.e = ((vj8) bk8Var).e;
        }
    }

    @Override // defpackage.bk8
    public final bk8 b(long j) {
        return new vj8(j, this.c);
    }
}

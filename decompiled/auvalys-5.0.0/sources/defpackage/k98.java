package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k98 extends bk8 {
    public long c;

    public k98(long j, long j2) {
        super(j);
        this.c = j2;
    }

    @Override // defpackage.bk8
    public final void a(bk8 bk8Var) {
        bk8Var.getClass();
        this.c = ((k98) bk8Var).c;
    }

    @Override // defpackage.bk8
    public final bk8 b(long j) {
        return new k98(j, this.c);
    }
}

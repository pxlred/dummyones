package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m98 extends bk8 {
    public Object c;

    public m98(long j, Object obj) {
        super(j);
        this.c = obj;
    }

    @Override // defpackage.bk8
    public final void a(bk8 bk8Var) {
        bk8Var.getClass();
        this.c = ((m98) bk8Var).c;
    }

    @Override // defpackage.bk8
    public final bk8 b(long j) {
        return new m98(j, this.c);
    }
}

package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fj8 extends tx2 {
    public final /* synthetic */ ht7 b;
    public final /* synthetic */ uy0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj8(uy0 uy0Var, ht7 ht7Var, ht7 ht7Var2) {
        super(ht7Var);
        this.c = uy0Var;
        this.b = ht7Var2;
    }

    @Override // defpackage.tx2, defpackage.ht7
    public final gt7 e(long j) {
        gt7 gt7VarE = this.b.e(j);
        jt7 jt7Var = gt7VarE.a;
        long j2 = jt7Var.a;
        long j3 = jt7Var.b;
        long j4 = this.c.X;
        jt7 jt7Var2 = new jt7(j2, j3 + j4);
        jt7 jt7Var3 = gt7VarE.b;
        return new gt7(jt7Var2, new jt7(jt7Var3.a, jt7Var3.b + j4));
    }
}

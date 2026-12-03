package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ob4 extends df1 {
    public final mb4 b;
    public final na4 c;
    public final long d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ na4 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ lb0 i;
    public final /* synthetic */ mb0 j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ long n;
    public final /* synthetic */ wb4 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob4(long j, boolean z, mb4 mb4Var, na4 na4Var, int i, int i2, lb0 lb0Var, mb0 mb0Var, boolean z2, int i3, int i4, long j2, wb4 wb4Var) {
        super((byte) 1);
        this.e = z;
        this.f = na4Var;
        this.g = i;
        this.h = i2;
        this.i = lb0Var;
        this.j = mb0Var;
        this.k = z2;
        this.l = i3;
        this.m = i4;
        this.n = j2;
        this.o = wb4Var;
        this.b = mb4Var;
        this.c = na4Var;
        this.d = ri1.b(0, z ? qi1.h(j) : Integer.MAX_VALUE, 0, z ? Integer.MAX_VALUE : qi1.g(j), 5);
    }

    @Override // defpackage.df1
    public final oa4 f(int i, int i2, int i3, long j) {
        return w(i, j);
    }

    public final rb4 w(int i, long j) {
        mb4 mb4Var = this.b;
        Object objC = mb4Var.c(i);
        Object objU = mb4Var.b.u(i);
        return new rb4(i, j(this.c, i, j), this.e, this.i, this.j, this.f.Y.getLayoutDirection(), this.k, this.l, this.m, i == this.g + (-1) ? 0 : this.h, this.n, objC, objU, this.o.o, j);
    }
}

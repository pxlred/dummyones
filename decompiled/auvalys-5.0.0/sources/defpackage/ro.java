package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ro implements pj8 {
    public final bh9 X;
    public final e86 Y;
    public wo Z;
    public long h0;
    public long i0;
    public boolean j0;

    public ro(bh9 bh9Var, Object obj, wo woVar, long j, long j2, boolean z) {
        wo woVarE;
        this.X = bh9Var;
        this.Y = n62.N(obj);
        if (woVar != null) {
            woVarE = l80.E(woVar);
        } else {
            woVarE = (wo) bh9Var.a.b(obj);
            woVarE.d();
        }
        this.Z = woVarE;
        this.h0 = j;
        this.i0 = j2;
        this.j0 = z;
    }

    public final Object a() {
        return this.X.b.b(this.Z);
    }

    @Override // defpackage.pj8
    public final Object getValue() {
        return this.Y.getValue();
    }

    public final String toString() {
        Object value = this.Y.getValue();
        Object objA = a();
        boolean z = this.j0;
        long j = this.h0;
        long j2 = this.i0;
        StringBuilder sb = new StringBuilder("AnimationState(value=");
        sb.append(value);
        sb.append(", velocity=");
        sb.append(objA);
        sb.append(", isRunning=");
        sb.append(z);
        sb.append(", lastFrameTimeNanos=");
        sb.append(j);
        return u06.r(sb, ", finishedTimeNanos=", j2, ")");
    }

    public /* synthetic */ ro(bh9 bh9Var, Object obj, wo woVar, int i) {
        this(bh9Var, obj, (i & 4) != 0 ? null : woVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}

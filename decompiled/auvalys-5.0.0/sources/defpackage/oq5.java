package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oq5 extends sg7 implements v13 {
    public n33 Z;
    public pq5 h0;
    public long[] i0;
    public int j0;
    public boolean k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ pq5 m0;
    public final /* synthetic */ n33 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq5(pq5 pq5Var, n33 n33Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = pq5Var;
        this.n0 = n33Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((oq5) o((ek1) obj2, (kx7) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        oq5 oq5Var = new oq5(this.m0, this.n0, ek1Var);
        oq5Var.l0 = obj;
        return oq5Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        kx7 kx7Var;
        pq5 pq5Var;
        long[] jArr;
        int i;
        n33 n33Var;
        boolean z = this.k0;
        if (!z) {
            x32.R(obj);
            kx7Var = (kx7) this.l0;
            pq5Var = this.m0;
            nq5 nq5Var = pq5Var.Y;
            jArr = nq5Var.c;
            i = nq5Var.e;
            n33Var = this.n0;
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.j0;
            jArr = this.i0;
            pq5Var = this.h0;
            n33Var = this.Z;
            kx7Var = (kx7) this.l0;
            x32.R(obj);
        }
        if (i == Integer.MAX_VALUE) {
            return dj9.a;
        }
        int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
        n33Var.Y = i;
        Object obj2 = pq5Var.Y.b[i];
        this.l0 = kx7Var;
        this.Z = n33Var;
        this.h0 = pq5Var;
        this.i0 = jArr;
        this.j0 = i2;
        this.k0 = true;
        kx7Var.b(this, obj2);
        return jm1.X;
    }
}

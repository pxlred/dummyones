package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ji0 implements yr1 {
    public b58 a;
    public final lo2 b = new lo2();
    public boolean c;
    public gw1 d;
    public byte e;

    @Override // defpackage.yr1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ki0 a() {
        gw1 gw1Var = this.d;
        ii0 ii0Var = null;
        as1 as1VarA = gw1Var != null ? gw1Var.a() : null;
        byte b = this.e;
        b58 b58Var = this.a;
        b58Var.getClass();
        if (!this.c && as1VarA != null) {
            ii0Var = new ii0(b58Var);
        }
        return new ki0(b58Var, as1VarA, this.b.a(), ii0Var, b);
    }
}

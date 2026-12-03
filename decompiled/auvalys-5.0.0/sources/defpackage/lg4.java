package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lg4 extends vt8 implements x13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ boolean j0;
    public /* synthetic */ boolean k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lg4(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = 3;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                lg4 lg4Var = new lg4(i, (ek1) obj3, (byte) 0);
                lg4Var.j0 = zBooleanValue;
                lg4Var.k0 = zBooleanValue2;
                return lg4Var.q(dj9Var);
            case 1:
                boolean zBooleanValue3 = bool.booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                lg4 lg4Var2 = new lg4(i, (ek1) obj3, (byte) 1);
                lg4Var2.j0 = zBooleanValue3;
                lg4Var2.k0 = zBooleanValue4;
                return lg4Var2.q(dj9Var);
            default:
                boolean zBooleanValue5 = bool.booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                lg4 lg4Var3 = new lg4(i, (ek1) obj3, (byte) 2);
                lg4Var3.j0 = zBooleanValue5;
                lg4Var3.k0 = zBooleanValue6;
                return lg4Var3.q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                boolean z = this.j0;
                boolean z2 = this.k0;
                x32.R(obj);
                return new g76(Boolean.valueOf(z), Boolean.valueOf(z2));
            case 1:
                boolean z3 = this.j0;
                boolean z4 = this.k0;
                x32.R(obj);
                return new g76(Boolean.valueOf(z3), Boolean.valueOf(z4));
            default:
                boolean z5 = this.j0;
                boolean z6 = this.k0;
                x32.R(obj);
                return Boolean.valueOf(z5 && !z6);
        }
    }
}

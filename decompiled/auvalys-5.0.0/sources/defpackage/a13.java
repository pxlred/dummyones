package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a13 extends vt8 implements x13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ float j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a13(Object obj, ek1 ek1Var, byte b) {
        super(3, ek1Var);
        this.i0 = b;
        this.k0 = obj;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.k0;
        float fFloatValue = ((Number) obj2).floatValue();
        ek1 ek1Var = (ek1) obj3;
        switch (b) {
            case 0:
                a13 a13Var = new a13((ej6) obj4, ek1Var, (byte) 0);
                a13Var.j0 = fFloatValue;
                a13Var.q(dj9Var);
                break;
            default:
                a13 a13Var2 = new a13((h13) obj4, ek1Var, (byte) 1);
                a13Var2.j0 = fFloatValue;
                a13Var2.q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.k0;
        float f = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                ((ej6) obj2).g(-f);
                break;
            default:
                x32.R(obj);
                ((h13) obj2).b(new Float(-f));
                break;
        }
        return dj9Var;
    }
}

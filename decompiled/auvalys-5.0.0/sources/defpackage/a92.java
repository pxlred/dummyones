package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a92 extends vt8 implements x13 {
    public final /* synthetic */ byte i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a92(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = 3;
        switch (b) {
            case 0:
                long j = ((dy5) obj2).a;
                new a92(i, (ek1) obj3, (byte) 0).q(dj9Var);
                break;
            case 1:
                ((Number) obj2).floatValue();
                new a92(i, (ek1) obj3, (byte) 1).q(dj9Var);
                break;
            default:
                long j2 = ((dy5) obj2).a;
                new a92(i, (ek1) obj3, (byte) 2).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                x32.R(obj);
                break;
            case 1:
                x32.R(obj);
                break;
            default:
                x32.R(obj);
                break;
        }
        return dj9Var;
    }
}

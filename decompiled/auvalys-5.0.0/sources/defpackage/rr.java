package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rr extends vt8 implements x13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ String j0;
    public /* synthetic */ String k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rr(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = 3;
        String str = (String) obj;
        String str2 = (String) obj2;
        ek1 ek1Var = (ek1) obj3;
        switch (b) {
            case 0:
                rr rrVar = new rr(i, ek1Var, (byte) 0);
                rrVar.j0 = str;
                rrVar.k0 = str2;
                return rrVar.q(dj9Var);
            default:
                rr rrVar2 = new rr(i, ek1Var, (byte) 1);
                rrVar2.j0 = str;
                rrVar2.k0 = str2;
                return rrVar2.q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                String str = this.j0;
                String str2 = this.k0;
                x32.R(obj);
                return new g76(str, str2);
            default:
                String str3 = this.j0;
                String str4 = this.k0;
                x32.R(obj);
                return new g76(str3, str4);
        }
    }
}

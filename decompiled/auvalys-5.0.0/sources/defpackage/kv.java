package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kv extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ String k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kv(String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((kv) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        String str = this.k0;
        switch (b) {
            case 0:
                kv kvVar = new kv(str, ek1Var, (byte) 0);
                kvVar.j0 = obj;
                return kvVar;
            default:
                kv kvVar2 = new kv(str, ek1Var, (byte) 1);
                kvVar2.j0 = obj;
                return kvVar2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        Object tg7Var2;
        byte b = this.i0;
        String str = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                try {
                    tg7Var = (iv) xk1.a.b(iv.Companion.serializer(), str);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    return null;
                }
                return tg7Var;
            default:
                x32.R(obj);
                try {
                    tg7Var2 = kz7.Y(str, q65.i0(new g76(me2.Z, new Integer(0)), new g76(me2.X, ni2.M)));
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (tg7Var2 instanceof tg7) {
                    return null;
                }
                return tg7Var2;
        }
    }
}

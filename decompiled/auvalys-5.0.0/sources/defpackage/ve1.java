package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ve1 extends vt8 implements x13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Object j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ve1(Object obj, ek1 ek1Var, byte b) {
        super(3, ek1Var);
        this.i0 = b;
        this.j0 = obj;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.j0;
        switch (b) {
            case 0:
                new ve1((vc7) obj4, (ek1) obj3, (byte) 0).q(dj9Var);
                break;
            case 1:
                new ve1((gu3) obj4, (ek1) obj3, (byte) 1).q(dj9Var);
                break;
            case 2:
                long j = ((dy5) obj2).a;
                new ve1((v05) obj4, (ek1) obj3, (byte) 2).q(dj9Var);
                break;
            default:
                long j2 = ((dy5) obj2).a;
                new ve1((s47) obj4, (ek1) obj3, (byte) 3).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                ((vc7) obj2).X = true;
                break;
            case 1:
                x32.R(obj);
                ((gu3) obj2).e.decrementAndGet();
                break;
            case 2:
                x32.R(obj);
                v05 v05Var = (v05) obj2;
                v05Var.M = true;
                v05Var.X.i(System.nanoTime());
                break;
            default:
                x32.R(obj);
                ((s47) obj2).d(true);
                break;
        }
        return dj9Var;
    }
}

package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tm extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Object j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tm(Object obj, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.j0 = obj;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws InterruptedException {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.j0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                new tm((um) obj2, ek1Var, (byte) 0).q(dj9Var);
                return dj9Var;
            case 1:
                return new tm((ad7) obj2, ek1Var, (byte) 1).q(dj9Var);
            case 2:
                new tm((nu0) obj2, ek1Var, (byte) 2).q(dj9Var);
                return dj9Var;
            default:
                return new tm((zq5) obj2, ek1Var, (byte) 3).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws InterruptedException {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                ((um) obj2).d();
                return dj9Var;
            case 1:
                x32.R(obj);
                ((ad7) obj2).X = null;
                return new w06(null, new ao0(13), 1);
            case 2:
                x32.R(obj);
                ((nu0) obj2).x.await();
                return dj9Var;
            default:
                x32.R(obj);
                List list = (List) ((zq5) obj2).getValue();
                return list == null ? ge2.X : list;
        }
    }
}

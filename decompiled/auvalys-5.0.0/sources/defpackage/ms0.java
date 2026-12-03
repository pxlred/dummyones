package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ms0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ um k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms0(up7 up7Var, um umVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.k0 = umVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                return ((ms0) o(ek1Var, im1Var)).q(dj9Var);
            case 1:
                return ((ms0) o(ek1Var, im1Var)).q(dj9Var);
            case 2:
                return ((ms0) o(ek1Var, im1Var)).q(dj9Var);
            case 3:
                ((ms0) o(ek1Var, im1Var)).q(dj9Var);
                return jm1.X;
            default:
                return ((ms0) o(ek1Var, im1Var)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new ms0((up7) null, this.k0, ek1Var);
            case 1:
                return new ms0(this.k0, ek1Var, (byte) 1);
            case 2:
                return new ms0(this.k0, ek1Var, (byte) 2);
            case 3:
                return new ms0(this.k0, ek1Var, (byte) 3);
            default:
                return new ms0(this.k0, ek1Var, (byte) 4);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x009c -> B:26:0x0069). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object q(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms0.q(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ms0(um umVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = umVar;
    }
}

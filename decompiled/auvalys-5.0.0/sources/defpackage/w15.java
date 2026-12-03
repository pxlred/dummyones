package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w15 extends sg7 implements v13 {
    public final /* synthetic */ byte Z;
    public boolean h0;
    public /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w15(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.Z = b;
        this.j0 = obj;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.Z;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        bu8 bu8Var = (bu8) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((w15) o(ek1Var, bu8Var)).q(dj9Var);
                return jm1Var;
            case 1:
                ((w15) o(ek1Var, bu8Var)).q(dj9Var);
                return jm1Var;
            case 2:
                return ((w15) o(ek1Var, bu8Var)).q(dj9Var);
            default:
                ((w15) o(ek1Var, bu8Var)).q(dj9Var);
                return jm1Var;
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.Z;
        Object obj2 = this.j0;
        switch (b) {
            case 0:
                w15 w15Var = new w15((f13) obj2, ek1Var, (byte) 0);
                w15Var.i0 = obj;
                return w15Var;
            case 1:
                w15 w15Var2 = new w15((float[]) obj2, ek1Var, (byte) 1);
                w15Var2.i0 = obj;
                return w15Var2;
            case 2:
                w15 w15Var3 = new w15((zq5) obj2, ek1Var, (byte) 2);
                w15Var3.i0 = obj;
                return w15Var3;
            default:
                w15 w15Var4 = new w15((h13) obj2, ek1Var, (byte) 3);
                w15Var4.i0 = obj;
                return w15Var4;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002f -> B:14:0x0033). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x009f -> B:38:0x00a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0117 -> B:59:0x011b). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object q(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w15.q(java.lang.Object):java.lang.Object");
    }
}

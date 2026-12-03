package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bw3 extends sg7 implements v13 {
    public final /* synthetic */ byte Z;
    public boolean h0;
    public /* synthetic */ Object i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bw3(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.Z = b;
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
                ((bw3) o(ek1Var, bu8Var)).q(dj9Var);
                return jm1Var;
            case 1:
                ((bw3) o(ek1Var, bu8Var)).q(dj9Var);
                return jm1Var;
            default:
                return ((bw3) o(ek1Var, bu8Var)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.Z) {
            case 0:
                bw3 bw3Var = new bw3(2, ek1Var, (byte) 0);
                bw3Var.i0 = obj;
                return bw3Var;
            case 1:
                bw3 bw3Var2 = new bw3(2, ek1Var, (byte) 1);
                bw3Var2.i0 = obj;
                return bw3Var2;
            default:
                bw3 bw3Var3 = new bw3(2, ek1Var, (byte) 2);
                bw3Var3.i0 = obj;
                return bw3Var3;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Path cross not found for [B:38:0x0085, B:41:0x008c], limit reached: 66 */
    /* JADX WARN: Path cross not found for [B:41:0x008c, B:38:0x0085], limit reached: 66 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002a -> B:13:0x002e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0074 -> B:36:0x0078). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object q(java.lang.Object r7) {
        /*
            r6 = this;
            byte r0 = r6.Z
            r1 = 0
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r3 = 1
            switch(r0) {
                case 0: goto La4;
                case 1: goto L53;
                default: goto L9;
            }
        L9:
            java.lang.Object r0 = r6.i0
            bu8 r0 = (defpackage.bu8) r0
            jm1 r4 = defpackage.jm1.X
            boolean r5 = r6.h0
            if (r5 == 0) goto L1d
            if (r5 != r3) goto L19
            defpackage.x32.R(r7)
            goto L2e
        L19:
            defpackage.qi0.p(r2)
            goto L52
        L1d:
            defpackage.x32.R(r7)
        L20:
            kn6 r7 = defpackage.kn6.X
            r6.i0 = r0
            r6.h0 = r3
            java.lang.Object r7 = r0.d(r7, r6)
            if (r7 != r4) goto L2e
            r1 = r4
            goto L52
        L2e:
            jn6 r7 = (defpackage.jn6) r7
            java.util.List r7 = r7.a
            if (r7 == 0) goto L3b
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto L3b
            goto L50
        L3b:
            java.util.Iterator r7 = r7.iterator()
        L3f:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L50
            java.lang.Object r1 = r7.next()
            rn6 r1 = (defpackage.rn6) r1
            boolean r1 = r1.d
            if (r1 == 0) goto L3f
            goto L20
        L50:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
        L52:
            return r1
        L53:
            java.lang.Object r0 = r6.i0
            bu8 r0 = (defpackage.bu8) r0
            jm1 r4 = defpackage.jm1.X
            boolean r5 = r6.h0
            if (r5 == 0) goto L67
            if (r5 != r3) goto L63
            defpackage.x32.R(r7)
            goto L78
        L63:
            defpackage.qi0.p(r2)
            goto L77
        L67:
            defpackage.x32.R(r7)
        L6a:
            kn6 r7 = defpackage.kn6.X
            r6.i0 = r0
            r6.h0 = r3
            java.lang.Object r7 = r0.d(r7, r6)
            if (r7 != r4) goto L78
            r1 = r4
        L77:
            return r1
        L78:
            jn6 r7 = (defpackage.jn6) r7
            long r1 = android.os.SystemClock.uptimeMillis()
            defpackage.u02.y0 = r1
            java.util.List r7 = r7.a
            r1 = 0
            if (r7 == 0) goto L8c
            boolean r2 = r7.isEmpty()
            if (r2 == 0) goto L8c
            goto La1
        L8c:
            java.util.Iterator r7 = r7.iterator()
        L90:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto La1
            java.lang.Object r2 = r7.next()
            rn6 r2 = (defpackage.rn6) r2
            boolean r2 = r2.d
            if (r2 == 0) goto L90
            r1 = r3
        La1:
            defpackage.u02.z0 = r1
            goto L6a
        La4:
            java.lang.Object r0 = r6.i0
            bu8 r0 = (defpackage.bu8) r0
            jm1 r4 = defpackage.jm1.X
            boolean r5 = r6.h0
            if (r5 == 0) goto Lb5
            if (r5 != r3) goto Lb1
            goto Lb5
        Lb1:
            defpackage.qi0.p(r2)
            goto Lc5
        Lb5:
            defpackage.x32.R(r7)
        Lb8:
            r6.i0 = r0
            r6.h0 = r3
            kn6 r7 = defpackage.kn6.Y
            java.lang.Object r7 = r0.d(r7, r6)
            if (r7 != r4) goto Lb8
            r1 = r4
        Lc5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw3.q(java.lang.Object):java.lang.Object");
    }
}

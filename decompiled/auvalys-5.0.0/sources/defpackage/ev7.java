package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ev7 extends sg7 implements v13 {
    public final /* synthetic */ byte Z = 0;
    public long h0;
    public boolean i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev7(long j, zc7 zc7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.h0 = j;
        this.k0 = zc7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.Z;
        dj9 dj9Var = dj9.a;
        bu8 bu8Var = (bu8) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((ev7) o(ek1Var, bu8Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.Z;
        Object obj2 = this.k0;
        switch (b) {
            case 0:
                ev7 ev7Var = new ev7(this.h0, (zc7) obj2, ek1Var);
                ev7Var.j0 = obj;
                return ev7Var;
            default:
                ev7 ev7Var2 = new ev7((rn6) obj2, ek1Var);
                ev7Var2.j0 = obj;
                return ev7Var2;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0042 -> B:13:0x0046). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object q(java.lang.Object r10) {
        /*
            r9 = this;
            byte r0 = r9.Z
            java.lang.Object r1 = r9.k0
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            jm1 r4 = defpackage.jm1.X
            r5 = 1
            switch(r0) {
                case 0: goto L50;
                default: goto Ld;
            }
        Ld:
            boolean r0 = r9.i0
            if (r0 == 0) goto L21
            if (r0 != r5) goto L1d
            long r0 = r9.h0
            java.lang.Object r2 = r9.j0
            bu8 r2 = (defpackage.bu8) r2
            defpackage.x32.R(r10)
            goto L46
        L1d:
            defpackage.qi0.p(r3)
            goto L4f
        L21:
            defpackage.x32.R(r10)
            java.lang.Object r10 = r9.j0
            bu8 r10 = (defpackage.bu8) r10
            rn6 r1 = (defpackage.rn6) r1
            long r0 = r1.b
            cu9 r2 = r10.l()
            long r2 = r2.b()
            long r2 = r2 + r0
            r0 = r2
            r2 = r10
        L37:
            r9.j0 = r2
            r9.h0 = r0
            r9.i0 = r5
            r10 = 3
            java.lang.Object r10 = defpackage.ly8.b(r2, r9, r10)
            if (r10 != r4) goto L46
            r2 = r4
            goto L4f
        L46:
            rn6 r10 = (defpackage.rn6) r10
            long r6 = r10.b
            int r3 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r3 < 0) goto L37
            r2 = r10
        L4f:
            return r2
        L50:
            zc7 r1 = (defpackage.zc7) r1
            boolean r0 = r9.i0
            if (r0 == 0) goto L64
            if (r0 != r5) goto L60
            java.lang.Object r9 = r9.j0
            bu8 r9 = (defpackage.bu8) r9
            defpackage.x32.R(r10)
            goto L83
        L60:
            defpackage.qi0.p(r3)
            goto Lb5
        L64:
            defpackage.x32.R(r10)
            java.lang.Object r10 = r9.j0
            bu8 r10 = (defpackage.bu8) r10
            long r2 = r9.h0
            gk5 r0 = new gk5
            r6 = 13
            r0.<init>(r1, r6)
            r9.j0 = r10
            r9.i0 = r5
            java.lang.Object r9 = defpackage.kz7.J(r10, r2, r0, r9)
            if (r9 != r4) goto L80
            r2 = r4
            goto Lb5
        L80:
            r8 = r10
            r10 = r9
            r9 = r8
        L83:
            rn6 r10 = (defpackage.rn6) r10
            if (r10 == 0) goto L9b
            long r0 = r1.X
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r0 = r0 & r2
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 == 0) goto L9b
            j52 r2 = defpackage.j52.Y
            goto Lb5
        L9b:
            cu8 r9 = r9.i0
            jn6 r9 = r9.x0
            java.util.List r9 = r9.a
            java.lang.Object r9 = defpackage.i81.J0(r9)
            rn6 r9 = (defpackage.rn6) r9
            boolean r10 = defpackage.s22.s(r9)
            if (r10 == 0) goto Lb3
            r9.a()
            j52 r2 = defpackage.j52.X
            goto Lb5
        Lb3:
            j52 r2 = defpackage.j52.h0
        Lb5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ev7.q(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev7(rn6 rn6Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = rn6Var;
    }
}

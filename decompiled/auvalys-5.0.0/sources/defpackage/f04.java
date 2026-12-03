package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f04 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public byte j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ boolean m0;
    public final /* synthetic */ String n0;
    public Object o0;
    public Object p0;
    public final /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;
    public final /* synthetic */ Object s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f04(bq bqVar, String str, bc bcVar, String str2, boolean z, boolean z2, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.q0 = bqVar;
        this.k0 = str;
        this.r0 = bcVar;
        this.n0 = str2;
        this.l0 = z;
        this.m0 = z2;
        this.s0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((f04) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.s0;
        Object obj3 = this.r0;
        Object obj4 = this.q0;
        switch (b) {
            case 0:
                f04 f04Var = new f04((bq) obj4, this.k0, (bc) obj3, this.n0, this.l0, this.m0, (Context) obj2, ek1Var);
                f04Var.p0 = obj;
                return f04Var;
            default:
                boolean z = this.m0;
                String str = this.n0;
                return new f04((tr7) obj4, (xg7) obj3, this.k0, (bj1) obj2, this.l0, z, str, ek1Var);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // defpackage.t90
    public final java.lang.Object q(java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f04.q(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f04(tr7 tr7Var, xg7 xg7Var, String str, bj1 bj1Var, boolean z, boolean z2, String str2, ek1 ek1Var) {
        super(2, ek1Var);
        this.q0 = tr7Var;
        this.r0 = xg7Var;
        this.k0 = str;
        this.s0 = bj1Var;
        this.l0 = z;
        this.m0 = z2;
        this.n0 = str2;
    }
}

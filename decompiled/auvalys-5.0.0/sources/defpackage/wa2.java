package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wa2 implements w44 {
    public static final wa2 a = new wa2();
    public static final tv6 b = new tv6("kotlin.time.Duration", rv6.q);

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        ww1 ww1Var = ta2.Y;
        String strR = pt1Var.r();
        strR.getClass();
        try {
            long jT = o32.T(strR);
            if (jT == ta2.i0) {
                throw new IllegalStateException("invariant failed");
            }
            return new ta2(jT);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(u06.n("Invalid ISO duration string format: '", strR, "'."), e);
        }
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        long j = ((ta2) obj).X;
        ww1 ww1Var = ta2.Y;
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append('-');
        }
        sb.append("PT");
        long jL = j < 0 ? ta2.l(j) : j;
        long j2 = ta2.j(jL, xa2.HOURS);
        boolean z = false;
        int iJ = ta2.f(jL) ? 0 : (int) (ta2.j(jL, xa2.MINUTES) % 60);
        int iJ2 = ta2.f(jL) ? 0 : (int) (ta2.j(jL, xa2.SECONDS) % 60);
        int iE = ta2.e(jL);
        if (ta2.f(j)) {
            j2 = 9999999999999L;
        }
        boolean z2 = j2 != 0;
        boolean z3 = (iJ2 == 0 && iE == 0) ? false : true;
        if (iJ != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(j2);
            sb.append('H');
        }
        if (z) {
            sb.append(iJ);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            ta2.b(sb, iJ2, iE, 9, "S", true);
        }
        ep8Var.v(sb.toString());
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return b;
    }
}

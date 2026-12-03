package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qa9 extends rp7 implements Runnable {
    public final long j0;

    public qa9(long j, fk1 fk1Var) {
        super(fk1Var, fk1Var.z());
        this.j0 = j;
    }

    @Override // defpackage.a1, defpackage.g24
    public final String Z() {
        return super.Z() + "(timeMillis=" + this.j0 + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        zl1 zl1Var = this.h0;
        s38.H0(zl1Var);
        em1 em1Var = (em1) zl1Var.k0(em1.Z);
        String str = em1Var != null ? em1Var.Y : null;
        String strP = fo0.p(this.j0, "Timed out waiting for ", " ms");
        if (str != null) {
            StringBuilder sb = new StringBuilder("Coroutine \"");
            sb.append(str);
            sb.append("\" ");
            if (strP.length() > 0) {
                strP = Character.toLowerCase(strP.charAt(0)) + strP.substring(1);
            }
            sb.append(strP);
            strP = sb.toString();
        }
        h(new pa9(strP, this));
    }
}

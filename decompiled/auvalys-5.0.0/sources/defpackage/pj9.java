package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pj9 extends m86 {
    public final fm3 Z;

    public pj9(String str, jd7 jd7Var) {
        super(str, null, false, 1);
        this.Z = fm3.k(jd7Var);
    }

    @Override // defpackage.m86, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        fm3 fm3Var = this.Z;
        if (fm3Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + fm3Var;
    }
}

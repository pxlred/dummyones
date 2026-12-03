package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class of1 extends as0 {
    public final boolean Z;

    public of1(jd1 jd1Var, boolean z) {
        super(jd1Var);
        this.Z = z;
    }

    @Override // defpackage.as0
    public final void i(byte b) {
        if (this.Z) {
            q(String.valueOf(b & 255));
            return;
        }
        String strValueOf = String.valueOf(b & 255);
        strValueOf.getClass();
        ((jd1) this.Y).B(strValueOf);
    }

    @Override // defpackage.as0
    public final void n(int i) {
        boolean z = this.Z;
        String unsignedString = Integer.toUnsignedString(i);
        if (z) {
            q(unsignedString);
        } else {
            unsignedString.getClass();
            ((jd1) this.Y).B(unsignedString);
        }
    }

    @Override // defpackage.as0
    public final void o(long j) {
        boolean z = this.Z;
        String unsignedString = Long.toUnsignedString(j);
        if (z) {
            q(unsignedString);
        } else {
            unsignedString.getClass();
            ((jd1) this.Y).B(unsignedString);
        }
    }

    @Override // defpackage.as0
    public final void p(short s) {
        if (this.Z) {
            q(String.valueOf(s & 65535));
            return;
        }
        String strValueOf = String.valueOf(s & 65535);
        strValueOf.getClass();
        ((jd1) this.Y).B(strValueOf);
    }
}

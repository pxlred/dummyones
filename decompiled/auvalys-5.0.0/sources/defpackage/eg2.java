package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eg2 implements w44 {
    public final Enum[] a;
    public final sw8 b;

    public eg2(String str, Enum[] enumArr) {
        enumArr.getClass();
        this.a = enumArr;
        this.b = new sw8(new by1(this, str, (byte) 3));
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        int iT = pt1Var.t(d());
        Enum[] enumArr = this.a;
        if (iT >= 0 && iT < enumArr.length) {
            return enumArr[iT];
        }
        throw new yx7(iT + " is not among valid " + d().a() + " enum values, values size is " + enumArr.length);
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        Enum r5 = (Enum) obj;
        r5.getClass();
        Enum[] enumArr = this.a;
        int iQ0 = rt.Q0(enumArr, r5);
        if (iQ0 != -1) {
            tx7 tx7VarD = d();
            tx7VarD.getClass();
            ep8Var.v(tx7VarD.g(iQ0));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r5);
        String strA = d().a();
        String string = Arrays.toString(enumArr);
        string.getClass();
        sb.append(" is not a valid enum ");
        sb.append(strA);
        sb.append(", must be one of ");
        sb.append(string);
        throw new yx7(sb.toString());
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return (tx7) this.b.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + d().a() + '>';
    }
}

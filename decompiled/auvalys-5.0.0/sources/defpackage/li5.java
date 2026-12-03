package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class li5 {
    public final ji5[] a;
    public final long b;

    public li5(List list) {
        this((ji5[]) list.toArray(new ji5[0]));
    }

    public final li5 a(ji5... ji5VarArr) {
        if (ji5VarArr.length == 0) {
            return this;
        }
        String str = ao9.a;
        ji5[] ji5VarArr2 = this.a;
        Object[] objArrCopyOf = Arrays.copyOf(ji5VarArr2, ji5VarArr2.length + ji5VarArr.length);
        System.arraycopy(ji5VarArr, 0, objArrCopyOf, ji5VarArr2.length, ji5VarArr.length);
        return new li5(this.b, (ji5[]) objArrCopyOf);
    }

    public final li5 b(li5 li5Var) {
        return li5Var == null ? this : a(li5Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && li5.class == obj.getClass()) {
            li5 li5Var = (li5) obj;
            if (Arrays.equals(this.a, li5Var.a) && this.b == li5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return a52.L(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j;
        }
        sb.append(str);
        return sb.toString();
    }

    public li5(long j, ji5... ji5VarArr) {
        this.b = j;
        this.a = ji5VarArr;
    }

    public li5(ji5... ji5VarArr) {
        this(-9223372036854775807L, ji5VarArr);
    }
}

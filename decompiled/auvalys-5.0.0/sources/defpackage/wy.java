package defpackage;

import android.os.Build;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wy {
    public static final wy d;
    public final int a;
    public final int b;
    public final qm3 c;

    static {
        wy wyVar;
        if (Build.VERSION.SDK_INT >= 33) {
            pm3 pm3Var = new pm3(4);
            for (int i = 1; i <= 10; i++) {
                pm3Var.c(Integer.valueOf(ao9.q(i)));
            }
            wyVar = new wy(2, pm3Var.h());
        } else {
            wyVar = new wy(2, 10);
        }
        d = wyVar;
    }

    public wy(int i, Set set) {
        this.a = i;
        qm3 qm3VarK = qm3.k(set);
        this.c = qm3VarK;
        jj9 it = qm3VarK.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.b = iMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wy)) {
            return false;
        }
        wy wyVar = (wy) obj;
        return this.a == wyVar.a && this.b == wyVar.b && Objects.equals(this.c, wyVar.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        qm3 qm3Var = this.c;
        return i + (qm3Var == null ? 0 : qm3Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public wy(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}

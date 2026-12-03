package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lw7 implements ww7, Iterable, o44 {
    public final tq5 X;
    public i65 Y;
    public boolean Z;
    public boolean h0;

    public lw7() {
        long[] jArr = jp7.a;
        this.X = new tq5();
    }

    @Override // defpackage.ww7
    public final void a(vw7 vw7Var, Object obj) {
        boolean z = obj instanceof u3;
        tq5 tq5Var = this.X;
        if (z && tq5Var.c(vw7Var)) {
            Object objG = tq5Var.g(vw7Var);
            objG.getClass();
            u3 u3Var = (u3) objG;
            u3 u3Var2 = (u3) obj;
            String str = u3Var2.a;
            if (str == null) {
                str = u3Var.a;
            }
            w13 w13Var = u3Var2.b;
            if (w13Var == null) {
                w13Var = u3Var.b;
            }
            tq5Var.m(vw7Var, new u3(str, w13Var));
        } else {
            tq5Var.m(vw7Var, obj);
        }
        vw7Var.getClass();
    }

    public final Object b(vw7 vw7Var) {
        Object objG = this.X.g(vw7Var);
        if (objG != null) {
            return objG;
        }
        df5.m("Key not present: ", vw7Var, " - consider getOrElse or getOrNull");
        return null;
    }

    public final void c(lw7 lw7Var) {
        tq5 tq5Var = lw7Var.X;
        Object[] objArr = tq5Var.b;
        Object[] objArr2 = tq5Var.c;
        long[] jArr = tq5Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        vw7 vw7Var = (vw7) obj;
                        tq5 tq5Var2 = this.X;
                        Object objG = tq5Var2.g(vw7Var);
                        vw7Var.getClass();
                        Object objL = vw7Var.b.l(objG, obj2);
                        if (objL != null) {
                            tq5Var2.m(vw7Var, objL);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lw7)) {
            return false;
        }
        lw7 lw7Var = (lw7) obj;
        return this.X.equals(lw7Var.X) && this.Z == lw7Var.Z && this.h0 == lw7Var.h0;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h0) + u06.d(this.X.hashCode() * 31, 31, this.Z);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        i65 i65Var = this.Y;
        if (i65Var == null) {
            i65Var = new i65(this.X);
            this.Y = i65Var;
        }
        return ((xf2) i65Var.entrySet()).iterator();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0078 A[PHI: r2
      0x0078: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x003f, B:20:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.Z) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.h0) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        tq5 tq5Var = this.X;
        Object[] objArr = tq5Var.b;
        Object[] objArr2 = tq5Var.c;
        long[] jArr = tq5Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            sb.append(str);
                            sb.append(((vw7) obj).a);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return t32.O(this) + "{ " + ((Object) sb) + " }";
    }
}

package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bc4 implements qn7, nn7 {
    public final rn7 X;
    public final nn7 Y;
    public final uq5 Z;

    public bc4(qn7 qn7Var, Map map, nn7 nn7Var) {
        g94 g94Var = new g94(qn7Var, (byte) 5);
        rb2 rb2Var = sn7.a;
        this.X = new rn7(map, g94Var);
        this.Y = nn7Var;
        uq5 uq5Var = lp7.a;
        this.Z = new uq5();
    }

    @Override // defpackage.qn7
    public final pn7 a(String str, f13 f13Var) {
        return this.X.a(str, f13Var);
    }

    @Override // defpackage.nn7
    public final void b(Object obj, ce1 ce1Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-858296452);
        if ((i & 6) == 0) {
            i2 = (b33Var.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(ce1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(this) ? 256 : 128;
        }
        byte b = 0;
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            this.Y.b(obj, ce1Var, b33Var, i2 & 126);
            boolean zI = b33Var.i(this) | b33Var.i(obj);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new ac4(this, obj, b);
                b33Var.k0(objP);
            }
            mj7.R(obj, (h13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) this, obj, (w13) ce1Var, i, (byte) 11);
        }
    }

    @Override // defpackage.qn7
    public final boolean c(Object obj) {
        return this.X.c(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    @Override // defpackage.qn7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map d() {
        uq5 uq5Var = this.Z;
        Object[] objArr = uq5Var.b;
        long[] jArr = uq5Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            this.Y.f(objArr[(i << 3) + i3]);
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
        return this.X.d();
    }

    @Override // defpackage.qn7
    public final Object e(String str) {
        return this.X.e(str);
    }

    @Override // defpackage.nn7
    public final void f(Object obj) {
        this.Y.f(obj);
    }
}

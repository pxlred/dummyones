package defpackage;

import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z5a extends ap2 {
    public static final v86 j0;
    public final v86 Z;
    public final ap2 h0;
    public final LinkedHashMap i0;

    static {
        String str = v86.Y;
        j0 = r24.x("/");
    }

    public z5a(v86 v86Var, ap2 ap2Var, LinkedHashMap linkedHashMap) {
        ap2Var.getClass();
        this.Z = v86Var;
        this.h0 = ap2Var;
        this.i0 = linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00cf  */
    @Override // defpackage.ap2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ro2 E(v86 v86Var) throws Throwable {
        boolean z;
        Long lValueOf;
        Long lValueOf2;
        Long l;
        Long lValueOf3;
        Throwable th;
        Throwable th2;
        v86Var.getClass();
        v86 v86Var2 = j0;
        v86Var2.getClass();
        y5a y5aVarW = (y5a) this.i0.get(c.a(v86Var2, v86Var, true));
        if (y5aVarW == null) {
            return null;
        }
        long j = y5aVarW.h;
        if (j != -1) {
            l44 l44VarH = this.h0.H(this.Z);
            try {
                a77 a77Var = new a77(l44VarH.d(j));
                try {
                    y5aVarW = kl8.w(a77Var, y5aVarW);
                    y5aVarW.getClass();
                    try {
                        a77Var.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        a77Var.close();
                    } catch (Throwable th5) {
                        x32.e(th4, th5);
                    }
                    th2 = th4;
                    y5aVarW = null;
                }
            } catch (Throwable th6) {
                if (l44VarH != null) {
                    try {
                        l44VarH.close();
                    } catch (Throwable th7) {
                        x32.e(th6, th7);
                    }
                }
                th = th6;
                y5aVarW = null;
            }
            if (th2 != null) {
                throw th2;
            }
            try {
                l44VarH.close();
                th = null;
            } catch (Throwable th8) {
                th = th8;
            }
            if (th != null) {
                throw th;
            }
        }
        boolean z2 = y5aVarW.b;
        boolean z3 = !z2;
        Long lValueOf4 = z2 ? null : Long.valueOf(y5aVarW.f);
        Long l2 = y5aVarW.m;
        if (l2 != null) {
            lValueOf = Long.valueOf((l2.longValue() / 10000) - 11644473600000L);
            z = true;
        } else {
            if (y5aVarW.p != null) {
                z = true;
                lValueOf = Long.valueOf(r0.intValue() * 1000);
            } else {
                z = true;
                lValueOf = null;
            }
        }
        Long l3 = y5aVarW.k;
        if (l3 != null) {
            lValueOf2 = Long.valueOf((l3.longValue() / 10000) - 11644473600000L);
        } else {
            if (y5aVarW.n != null) {
                lValueOf2 = Long.valueOf(r2.intValue() * 1000);
            } else {
                int i = y5aVarW.j;
                if (i != -1) {
                    int i2 = y5aVarW.i;
                    if (i == -1) {
                        lValueOf2 = null;
                    } else {
                        int i3 = (i >> 11) & 31;
                        int i4 = (i >> 5) & 63;
                        int i5 = (i & 31) << 1;
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        gregorianCalendar.set(14, 0);
                        gregorianCalendar.set(((i2 >> 9) & 127) + 1980, ((i2 >> 5) & 15) - 1, i2 & 31, i3, i4, i5);
                        lValueOf2 = Long.valueOf(gregorianCalendar.getTime().getTime());
                    }
                }
            }
        }
        Long l4 = y5aVarW.l;
        if (l4 != null) {
            lValueOf3 = Long.valueOf((l4.longValue() / 10000) - 11644473600000L);
        } else {
            if (y5aVarW.o == null) {
                l = null;
                return new ro2(z3, z2, null, lValueOf4, lValueOf, lValueOf2, l);
            }
            lValueOf3 = Long.valueOf(r1.intValue() * 1000);
        }
        l = lValueOf3;
        return new ro2(z3, z2, null, lValueOf4, lValueOf, lValueOf2, l);
    }

    @Override // defpackage.ap2
    public final l44 H(v86 v86Var) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // defpackage.ap2
    public final c68 K(v86 v86Var, boolean z) throws IOException {
        v86Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.ap2
    public final zd8 N(v86 v86Var) throws Throwable {
        Throwable th;
        a77 a77Var;
        v86Var.getClass();
        v86 v86Var2 = j0;
        v86Var2.getClass();
        y5a y5aVar = (y5a) this.i0.get(c.a(v86Var2, v86Var, true));
        if (y5aVar == null) {
            ju1.s("no such file: ", v86Var);
            return null;
        }
        long j = y5aVar.f;
        l44 l44VarH = this.h0.H(this.Z);
        try {
            a77Var = new a77(l44VarH.d(y5aVar.h));
            try {
                l44VarH.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (l44VarH != null) {
                try {
                    l44VarH.close();
                } catch (Throwable th4) {
                    x32.e(th3, th4);
                }
            }
            th = th3;
            a77Var = null;
        }
        if (th != null) {
            throw th;
        }
        a77Var.getClass();
        kl8.w(a77Var, null);
        if (y5aVar.g == 0) {
            return new ti4(a77Var, j, false);
        }
        return new ti4(new xp3(new a77(new ti4(a77Var, y5aVar.e, false)), new Inflater(true)), j, true);
    }

    @Override // defpackage.ap2
    public final c68 d(v86 v86Var) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.ap2
    public final void j(v86 v86Var, v86 v86Var2) throws IOException {
        v86Var2.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.ap2
    public final void l(v86 v86Var) throws IOException {
        v86Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.ap2
    public final void p(v86 v86Var) throws IOException {
        v86Var.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.ap2
    public final List y(v86 v86Var) throws IOException {
        v86 v86Var2 = j0;
        v86Var2.getClass();
        y5a y5aVar = (y5a) this.i0.get(c.a(v86Var2, v86Var, true));
        if (y5aVar != null) {
            return i81.s1(y5aVar.q);
        }
        w57.q("not a directory: ", v86Var);
        return null;
    }
}

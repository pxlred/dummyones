package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fr8 implements dn2 {
    public final jr8 a;
    public vc9 f;
    public int g;
    public byte[] e = ao9.b;
    public final i86 d = new i86();
    public final jx2 b = null;
    public final ArrayList c = new ArrayList();
    public byte h = 0;
    public long[] i = ao9.c;
    public long j = -9223372036854775807L;

    public fr8(jr8 jr8Var) {
        this.a = jr8Var;
    }

    @Override // defpackage.dn2
    public final void a() {
        if (this.h == 5) {
            return;
        }
        this.a.reset();
        this.h = (byte) 5;
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x007b A[EXC_TOP_SPLITTER, PHI: r22
      0x007b: PHI (r22v4 int) = (r22v5 int), (r22v6 int) binds: [B:32:0x0079, B:29:0x0074] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // defpackage.dn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(en2 en2Var, nk nkVar) throws m86 {
        int i;
        byte b = this.h;
        w02.L((b == 0 || b == 5) ? false : true);
        byte b2 = this.h;
        if (b2 == 1) {
            int iN = en2Var.f() != -1 ? i52.n(en2Var.f()) : 1024;
            if (iN > this.e.length) {
                this.e = new byte[iN];
            }
            this.g = 0;
            this.h = (byte) 2;
            b2 = 2;
        }
        ArrayList arrayList = this.c;
        if (b2 == 2) {
            byte[] bArrCopyOf = this.e;
            if (bArrCopyOf.length == this.g) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length + 1024);
                this.e = bArrCopyOf;
            }
            int i2 = this.g;
            int i3 = en2Var.read(bArrCopyOf, i2, bArrCopyOf.length - i2);
            if (i3 != -1) {
                this.g += i3;
            }
            long jF = en2Var.f();
            if (jF != -1) {
                i = 0;
                if (this.g == jF) {
                    try {
                        long j = this.j;
                        this.a.E(this.e, 0, this.g, j != -9223372036854775807L ? new ir8(j, true) : ir8.c, new dp5(this, (byte) 6));
                        Collections.sort(arrayList);
                        this.i = new long[arrayList.size()];
                        for (int i4 = i; i4 < arrayList.size(); i4++) {
                            this.i[i4] = ((er8) arrayList.get(i4)).X;
                        }
                        this.e = ao9.b;
                        this.h = (byte) 4;
                    } catch (RuntimeException e) {
                        throw m86.a(e, "SubtitleParser failed.");
                    }
                }
            } else {
                i = 0;
            }
            if (i3 == -1) {
            }
        } else {
            i = 0;
        }
        if (this.h == 3) {
            if (en2Var.p(en2Var.f() != -1 ? i52.n(en2Var.f()) : 1024) == -1) {
                long j2 = this.j;
                for (int iD = j2 == -9223372036854775807L ? i : ao9.d(this.i, j2, true); iD < arrayList.size(); iD++) {
                    g((er8) arrayList.get(iD));
                }
                this.h = (byte) 4;
            }
        }
        if (this.h == 4) {
            return -1;
        }
        return i;
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        byte b = this.h;
        byte b2 = 1;
        w02.L((b == 0 || b == 5) ? false : true);
        this.j = j2;
        byte b3 = this.h;
        if (b3 == 2) {
            this.h = (byte) 1;
        } else {
            b2 = b3;
        }
        if (b2 == 4) {
            this.h = (byte) 3;
        }
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        w02.L(this.h == 0);
        vc9 vc9VarE = fn2Var.E(0, 3);
        this.f = vc9VarE;
        jx2 jx2Var = this.b;
        if (jx2Var != null) {
            vc9VarE.g(jx2Var);
            fn2Var.r();
            fn2Var.H(new uo3(-9223372036854775807L, new long[]{0}, new long[]{0}));
        }
        this.h = (byte) 1;
    }

    public final void g(er8 er8Var) {
        this.f.getClass();
        byte[] bArr = er8Var.Y;
        int length = bArr.length;
        int length2 = bArr.length;
        i86 i86Var = this.d;
        i86Var.L(length2, bArr);
        this.f.e(length, i86Var);
        this.f.a(er8Var.X, 1, length, 0, null);
    }
}

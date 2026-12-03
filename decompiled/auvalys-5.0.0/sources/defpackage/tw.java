package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tw extends kl5 implements h74 {
    public float s0;
    public boolean t0;

    @Override // defpackage.h74
    public final int G0(iz4 iz4Var, x75 x75Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.s0) : x75Var.s0(i);
    }

    @Override // defpackage.h74
    public final int O0(iz4 iz4Var, x75 x75Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.s0) : x75Var.E(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00bf  */
    @Override // defpackage.h74
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        long jR1;
        if (this.t0) {
            jR1 = r1(j, true);
            if (us3.a(jR1, 0L)) {
                jR1 = s1(j, true);
                if (us3.a(jR1, 0L)) {
                    jR1 = t1(j, true);
                    if (us3.a(jR1, 0L)) {
                        jR1 = u1(j, true);
                        if (us3.a(jR1, 0L)) {
                            jR1 = r1(j, false);
                            if (us3.a(jR1, 0L)) {
                                jR1 = s1(j, false);
                                if (us3.a(jR1, 0L)) {
                                    jR1 = t1(j, false);
                                    if (us3.a(jR1, 0L)) {
                                        jR1 = u1(j, false);
                                        if (us3.a(jR1, 0L)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            jR1 = s1(j, true);
            if (us3.a(jR1, 0L)) {
                jR1 = r1(j, true);
                if (us3.a(jR1, 0L)) {
                    jR1 = u1(j, true);
                    if (us3.a(jR1, 0L)) {
                        jR1 = t1(j, true);
                        if (us3.a(jR1, 0L)) {
                            jR1 = s1(j, false);
                            if (us3.a(jR1, 0L)) {
                                jR1 = r1(j, false);
                                if (us3.a(jR1, 0L)) {
                                    jR1 = u1(j, false);
                                    if (us3.a(jR1, 0L)) {
                                        jR1 = t1(j, false);
                                        if (us3.a(jR1, 0L)) {
                                            jR1 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!us3.a(jR1, 0L)) {
            int i = (int) (jR1 >> 32);
            int i2 = (int) (4294967295L & jR1);
            if (!((i >= 0) & (i2 >= 0))) {
                iq3.a("width and height must be >= 0");
            }
            j = ri1.h(i, i, i2, i2);
        }
        ud6 ud6VarS = x75Var.S(j);
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 3));
    }

    public final long r1(long j, boolean z) {
        int iRound;
        int iG = qi1.g(j);
        if (iG == Integer.MAX_VALUE || (iRound = Math.round(iG * this.s0)) <= 0) {
            return 0L;
        }
        if (!z || oz.s0(j, iRound, iG)) {
            return (iRound << 32) | (iG & 4294967295L);
        }
        return 0L;
    }

    public final long s1(long j, boolean z) {
        int iRound;
        int iH = qi1.h(j);
        if (iH == Integer.MAX_VALUE || (iRound = Math.round(iH / this.s0)) <= 0) {
            return 0L;
        }
        if (!z || oz.s0(j, iH, iRound)) {
            return (iH << 32) | (iRound & 4294967295L);
        }
        return 0L;
    }

    public final long t1(long j, boolean z) {
        int i = qi1.i(j);
        int iRound = Math.round(i * this.s0);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || oz.s0(j, iRound, i)) {
            return (iRound << 32) | (i & 4294967295L);
        }
        return 0L;
    }

    @Override // defpackage.h74
    public final int u(iz4 iz4Var, x75 x75Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.s0) : x75Var.P(i);
    }

    public final long u1(long j, boolean z) {
        int iJ = qi1.j(j);
        int iRound = Math.round(iJ / this.s0);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || oz.s0(j, iJ, iRound)) {
            return (iJ << 32) | (iRound & 4294967295L);
        }
        return 0L;
    }

    @Override // defpackage.h74
    public final int x0(iz4 iz4Var, x75 x75Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.s0) : x75Var.j(i);
    }
}

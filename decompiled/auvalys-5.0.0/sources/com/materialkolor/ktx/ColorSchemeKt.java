package com.materialkolor.ktx;

import defpackage.b33;
import defpackage.b91;
import defpackage.bh9;
import defpackage.c91;
import defpackage.d91;
import defpackage.e86;
import defpackage.e91;
import defpackage.fo0;
import defpackage.h13;
import defpackage.h91;
import defpackage.hq2;
import defpackage.je1;
import defpackage.jk;
import defpackage.kf1;
import defpackage.kk;
import defpackage.kl8;
import defpackage.le9;
import defpackage.lf1;
import defpackage.o98;
import defpackage.oe9;
import defpackage.p81;
import defpackage.pj8;
import defpackage.r55;
import defpackage.u06;
import defpackage.ww6;
import defpackage.x13;
import defpackage.yx0;
import defpackage.z88;
import defpackage.zh0;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ColorSchemeKt {
    public static final long A(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final List B(oe9 oe9Var, x13 x13Var, lf1 lf1Var, int i) {
        Object objM;
        Object objM2;
        le9 le9Var;
        boolean z;
        Object objM3;
        boolean z2;
        Object objM4;
        z88 z88VarC;
        h13 h13VarE;
        z88 z88VarG;
        jk jkVar = jk.Z;
        int i2 = (i & 14) | 384 | (i & 112);
        e86 e86Var = oe9Var.d;
        b91 b91Var = (b91) e86Var.getValue();
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(193446150);
        long j = b91Var.j;
        boolean z3 = false;
        b33Var.q(false);
        h91 h91VarF = p81.f(j);
        boolean zG = b33Var.g(h91VarF);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = u06.i(jkVar, new kk(h91VarF, (byte) 2), b33Var);
        }
        bh9 bh9Var = (bh9) objP;
        int i3 = ((i2 << 3) & 896) | (i2 & 14) | 3072;
        boolean z4 = true;
        if (oe9Var.h()) {
            objM = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z5 = (((i3 & 14) ^ 6) > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM = b33Var.P();
            if (z5 || objM == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC);
                    objM = objC;
                } finally {
                }
            }
            b33Var.q(false);
        }
        b33Var.b0(193446150);
        p81 p81VarF = u06.f(b33Var, false, ((b91) objM).j);
        int i4 = i3 & 14;
        int i5 = i4 ^ 6;
        boolean z6 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP2 = b33Var.P();
        if (z6 || objP2 == zh0Var) {
            objP2 = o98.b(new d91(oe9Var, (byte) 22));
            b33Var.k0(objP2);
        }
        b91 b91Var2 = (b91) ((pj8) objP2).getValue();
        b33Var.b0(193446150);
        p81 p81VarF2 = u06.f(b33Var, false, b91Var2.j);
        boolean z7 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP3 = b33Var.P();
        if (z7 || objP3 == zh0Var) {
            objP3 = o98.b(new d91(oe9Var, (byte) 23));
            b33Var.k0(objP3);
        }
        Object value = ((pj8) objP3).getValue();
        int i6 = (i3 >> 3) & 112;
        int i7 = i4 | 196608;
        le9 le9VarL = kl8.l(oe9Var, p81VarF, p81VarF2, (hq2) x13Var.d(value, b33Var, Integer.valueOf(i6)), bh9Var, b33Var, i7);
        b91 b91Var3 = (b91) e86Var.getValue();
        b33Var.b0(-971161369);
        long j2 = b91Var3.k;
        b33Var.q(false);
        h91 h91VarF2 = p81.f(j2);
        boolean zG2 = b33Var.g(h91VarF2);
        Object objP4 = b33Var.P();
        if (zG2 || objP4 == zh0Var) {
            objP4 = u06.i(jkVar, new kk(h91VarF2, (byte) 2), b33Var);
        }
        bh9 bh9Var2 = (bh9) objP4;
        if (oe9Var.h()) {
            objM2 = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z8 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM2 = b33Var.P();
            if (z8 || objM2 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC2 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC2);
                    objM2 = objC2;
                    z3 = false;
                } finally {
                }
            }
            b33Var.q(z3);
        }
        b33Var.b0(-971161369);
        p81 p81VarF3 = u06.f(b33Var, z3, ((b91) objM2).k);
        boolean z9 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP5 = b33Var.P();
        if (z9 || objP5 == zh0Var) {
            objP5 = o98.b(new d91(oe9Var, (byte) 24));
            b33Var.k0(objP5);
        }
        b91 b91Var4 = (b91) ((pj8) objP5).getValue();
        b33Var.b0(-971161369);
        p81 p81VarF4 = u06.f(b33Var, false, b91Var4.k);
        boolean z10 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP6 = b33Var.P();
        if (z10 || objP6 == zh0Var) {
            objP6 = o98.b(new d91(oe9Var, (byte) 25));
            b33Var.k0(objP6);
        }
        le9 le9VarL2 = kl8.l(oe9Var, p81VarF3, p81VarF4, (hq2) x13Var.d(((pj8) objP6).getValue(), b33Var, Integer.valueOf(i6)), bh9Var2, b33Var, i7);
        b91 b91Var5 = (b91) e86Var.getValue();
        b33Var.b0(-639376011);
        long j3 = b91Var5.l;
        b33Var.q(false);
        h91 h91VarF3 = p81.f(j3);
        boolean zG3 = b33Var.g(h91VarF3);
        Object objP7 = b33Var.P();
        if (zG3 || objP7 == zh0Var) {
            objP7 = u06.i(jkVar, new kk(h91VarF3, (byte) 2), b33Var);
        }
        bh9 bh9Var3 = (bh9) objP7;
        if (oe9Var.h()) {
            le9Var = le9VarL2;
            z = false;
            objM3 = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z11 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM3 = b33Var.P();
            if (z11 || objM3 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                le9Var = le9VarL2;
                try {
                    Object objC3 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC3);
                    objM3 = objC3;
                } finally {
                }
            } else {
                le9Var = le9VarL2;
            }
            z = false;
            b33Var.q(false);
        }
        b33Var.b0(-639376011);
        p81 p81VarF5 = u06.f(b33Var, z, ((b91) objM3).l);
        boolean z12 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP8 = b33Var.P();
        if (z12 || objP8 == zh0Var) {
            objP8 = o98.b(new d91(oe9Var, (byte) 26));
            b33Var.k0(objP8);
        }
        b91 b91Var6 = (b91) ((pj8) objP8).getValue();
        b33Var.b0(-639376011);
        p81 p81VarF6 = u06.f(b33Var, false, b91Var6.l);
        boolean z13 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP9 = b33Var.P();
        if (z13 || objP9 == zh0Var) {
            objP9 = o98.b(new d91(oe9Var, (byte) 27));
            b33Var.k0(objP9);
        }
        le9 le9Var2 = le9Var;
        le9 le9VarL3 = kl8.l(oe9Var, p81VarF5, p81VarF6, (hq2) x13Var.d(((pj8) objP9).getValue(), b33Var, Integer.valueOf(i6)), bh9Var3, b33Var, i7);
        b91 b91Var7 = (b91) e86Var.getValue();
        b33Var.b0(1520022196);
        long j4 = b91Var7.m;
        b33Var.q(false);
        h91 h91VarF4 = p81.f(j4);
        boolean zG4 = b33Var.g(h91VarF4);
        Object objP10 = b33Var.P();
        if (zG4 || objP10 == zh0Var) {
            objP10 = u06.i(jkVar, new kk(h91VarF4, (byte) 2), b33Var);
        }
        bh9 bh9Var4 = (bh9) objP10;
        if (oe9Var.h()) {
            z2 = false;
            objM4 = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z14 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM4 = b33Var.P();
            if (z14 || objM4 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC4 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC4);
                    objM4 = objC4;
                } finally {
                }
            }
            z2 = false;
            b33Var.q(false);
        }
        b33Var.b0(1520022196);
        p81 p81VarF7 = u06.f(b33Var, z2, ((b91) objM4).m);
        boolean z15 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP11 = b33Var.P();
        if (z15 || objP11 == zh0Var) {
            objP11 = o98.b(new d91(oe9Var, (byte) 28));
            b33Var.k0(objP11);
        }
        b91 b91Var8 = (b91) ((pj8) objP11).getValue();
        b33Var.b0(1520022196);
        p81 p81VarF8 = u06.f(b33Var, false, b91Var8.m);
        if ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) {
            z4 = false;
        }
        Object objP12 = b33Var.P();
        if (z4 || objP12 == zh0Var) {
            objP12 = o98.b(new d91(oe9Var, (byte) 29));
            b33Var.k0(objP12);
        }
        le9 le9VarL4 = kl8.l(oe9Var, p81VarF7, p81VarF8, (hq2) x13Var.d(((pj8) objP12).getValue(), b33Var, Integer.valueOf(i6)), bh9Var4, b33Var, i7);
        p81 p81Var = (p81) le9VarL.l0.getValue();
        long j5 = p81Var.a;
        p81 p81Var2 = (p81) le9Var2.l0.getValue();
        long j6 = p81Var2.a;
        p81 p81Var3 = (p81) le9VarL3.l0.getValue();
        long j7 = p81Var3.a;
        p81 p81Var4 = (p81) le9VarL4.l0.getValue();
        long j8 = p81Var4.a;
        return r55.Z(p81Var, p81Var2, p81Var3, p81Var4);
    }

    public static final List C(oe9 oe9Var, x13 x13Var, lf1 lf1Var, int i) {
        Object objM;
        boolean z;
        Object objB;
        Object objM2;
        Object objM3;
        bh9 bh9Var;
        boolean z2;
        Object objM4;
        boolean z3;
        Object objM5;
        z88 z88VarC;
        h13 h13VarE;
        z88 z88VarG;
        jk jkVar = jk.Z;
        int i2 = (i & 14) | 384 | (i & 112);
        e86 e86Var = oe9Var.d;
        b91 b91Var = (b91) e86Var.getValue();
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(-129903265);
        long j = b91Var.u;
        boolean z4 = false;
        b33Var.q(false);
        h91 h91VarF = p81.f(j);
        boolean zG = b33Var.g(h91VarF);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = u06.i(jkVar, new kk(h91VarF, (byte) 2), b33Var);
        }
        bh9 bh9Var2 = (bh9) objP;
        int i3 = ((i2 << 3) & 896) | (i2 & 14) | 3072;
        if (oe9Var.h()) {
            objM = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z5 = (((i3 & 14) ^ 6) > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM = b33Var.P();
            if (z5 || objM == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC);
                    objM = objC;
                } finally {
                }
            }
            b33Var.q(false);
        }
        b33Var.b0(-129903265);
        p81 p81VarF = u06.f(b33Var, false, ((b91) objM).u);
        int i4 = i3 & 14;
        int i5 = i4 ^ 6;
        boolean z6 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP2 = b33Var.P();
        if (z6 || objP2 == zh0Var) {
            z = true;
            objB = o98.b(new e91(oe9Var, (byte) 1));
            b33Var.k0(objB);
        } else {
            objB = objP2;
            z = true;
        }
        b91 b91Var2 = (b91) ((pj8) objB).getValue();
        b33Var.b0(-129903265);
        p81 p81VarF2 = u06.f(b33Var, false, b91Var2.u);
        boolean z7 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? false : z;
        Object objP3 = b33Var.P();
        if (z7 || objP3 == zh0Var) {
            objP3 = o98.b(new e91(oe9Var, (byte) 2));
            b33Var.k0(objP3);
        }
        int i6 = (i3 >> 3) & 112;
        hq2 hq2Var = (hq2) x13Var.d(((pj8) objP3).getValue(), b33Var, Integer.valueOf(i6));
        int i7 = i4 | 196608;
        le9 le9VarL = kl8.l(oe9Var, p81VarF, p81VarF2, hq2Var, bh9Var2, b33Var, i7);
        b91 b91Var3 = (b91) e86Var.getValue();
        b33Var.b0(-917575040);
        long j2 = b91Var3.v;
        b33Var.q(false);
        h91 h91VarF2 = p81.f(j2);
        boolean zG2 = b33Var.g(h91VarF2);
        Object objP4 = b33Var.P();
        if (zG2 || objP4 == zh0Var) {
            objP4 = u06.i(jkVar, new kk(h91VarF2, (byte) 2), b33Var);
        }
        bh9 bh9Var3 = (bh9) objP4;
        if (oe9Var.h()) {
            objM2 = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z8 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM2 = b33Var.P();
            if (z8 || objM2 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC2 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC2);
                    objM2 = objC2;
                } finally {
                }
            }
            b33Var.q(false);
        }
        b33Var.b0(-917575040);
        p81 p81VarF3 = u06.f(b33Var, false, ((b91) objM2).v);
        boolean z9 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP5 = b33Var.P();
        if (z9 || objP5 == zh0Var) {
            objP5 = o98.b(new e91(oe9Var, (byte) 3));
            b33Var.k0(objP5);
        }
        b91 b91Var4 = (b91) ((pj8) objP5).getValue();
        b33Var.b0(-917575040);
        p81 p81VarF4 = u06.f(b33Var, false, b91Var4.v);
        boolean z10 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP6 = b33Var.P();
        if (z10 || objP6 == zh0Var) {
            objP6 = o98.b(new e91(oe9Var, (byte) 4));
            b33Var.k0(objP6);
        }
        le9 le9VarL2 = kl8.l(oe9Var, p81VarF3, p81VarF4, (hq2) x13Var.d(((pj8) objP6).getValue(), b33Var, Integer.valueOf(i6)), bh9Var3, b33Var, i7);
        b91 b91Var5 = (b91) e86Var.getValue();
        b33Var.b0(736165112);
        long j3 = b91Var5.A;
        b33Var.q(false);
        h91 h91VarF3 = p81.f(j3);
        boolean zG3 = b33Var.g(h91VarF3);
        Object objP7 = b33Var.P();
        if (zG3 || objP7 == zh0Var) {
            objP7 = u06.i(jkVar, new kk(h91VarF3, (byte) 2), b33Var);
        }
        bh9 bh9Var4 = (bh9) objP7;
        if (oe9Var.h()) {
            objM3 = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z11 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM3 = b33Var.P();
            if (z11 || objM3 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC3 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC3);
                    objM3 = objC3;
                    z4 = false;
                } finally {
                }
            }
            b33Var.q(z4);
        }
        b33Var.b0(736165112);
        p81 p81VarF5 = u06.f(b33Var, z4, ((b91) objM3).A);
        boolean z12 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP8 = b33Var.P();
        if (z12 || objP8 == zh0Var) {
            objP8 = o98.b(new e91(oe9Var, (byte) 5));
            b33Var.k0(objP8);
        }
        b91 b91Var6 = (b91) ((pj8) objP8).getValue();
        b33Var.b0(736165112);
        p81 p81VarF6 = u06.f(b33Var, false, b91Var6.A);
        boolean z13 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP9 = b33Var.P();
        if (z13 || objP9 == zh0Var) {
            objP9 = o98.b(new e91(oe9Var, (byte) 6));
            b33Var.k0(objP9);
        }
        le9 le9VarL3 = kl8.l(oe9Var, p81VarF5, p81VarF6, (hq2) x13Var.d(((pj8) objP9).getValue(), b33Var, Integer.valueOf(i6)), bh9Var4, b33Var, i7);
        b91 b91Var7 = (b91) e86Var.getValue();
        b33Var.b0(598084837);
        long j4 = b91Var7.B;
        b33Var.q(false);
        h91 h91VarF4 = p81.f(j4);
        boolean zG4 = b33Var.g(h91VarF4);
        Object objP10 = b33Var.P();
        if (zG4 || objP10 == zh0Var) {
            objP10 = u06.i(jkVar, new kk(h91VarF4, (byte) 2), b33Var);
        }
        bh9 bh9Var5 = (bh9) objP10;
        if (oe9Var.h()) {
            bh9Var = bh9Var5;
            z2 = false;
            objM4 = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z14 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM4 = b33Var.P();
            if (z14 || objM4 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                bh9Var = bh9Var5;
                try {
                    Object objC4 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC4);
                    objM4 = objC4;
                } finally {
                }
            } else {
                bh9Var = bh9Var5;
            }
            z2 = false;
            b33Var.q(false);
        }
        b33Var.b0(598084837);
        p81 p81VarF7 = u06.f(b33Var, z2, ((b91) objM4).B);
        boolean z15 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP11 = b33Var.P();
        if (z15 || objP11 == zh0Var) {
            objP11 = o98.b(new e91(oe9Var, (byte) 7));
            b33Var.k0(objP11);
        }
        b91 b91Var8 = (b91) ((pj8) objP11).getValue();
        b33Var.b0(598084837);
        p81 p81VarF8 = u06.f(b33Var, false, b91Var8.B);
        boolean z16 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP12 = b33Var.P();
        if (z16 || objP12 == zh0Var) {
            objP12 = o98.b(new e91(oe9Var, (byte) 8));
            b33Var.k0(objP12);
        }
        le9 le9VarL4 = kl8.l(oe9Var, p81VarF7, p81VarF8, (hq2) x13Var.d(((pj8) objP12).getValue(), b33Var, Integer.valueOf(i6)), bh9Var, b33Var, i7);
        b91 b91Var9 = (b91) e86Var.getValue();
        b33Var.b0(-1333650948);
        long j5 = b91Var9.C;
        b33Var.q(false);
        h91 h91VarF5 = p81.f(j5);
        boolean zG5 = b33Var.g(h91VarF5);
        Object objP13 = b33Var.P();
        if (zG5 || objP13 == zh0Var) {
            objP13 = u06.i(jkVar, new kk(h91VarF5, (byte) 2), b33Var);
        }
        bh9 bh9Var6 = (bh9) objP13;
        if (oe9Var.h()) {
            z3 = false;
            objM5 = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z17 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM5 = b33Var.P();
            if (z17 || objM5 == zh0Var) {
                z88 z88VarC2 = ww6.c();
                h13 h13VarE2 = z88VarC2 != null ? z88VarC2.e() : null;
                z88 z88VarG2 = ww6.g(z88VarC2);
                try {
                    Object objC5 = oe9Var.c();
                    ww6.v(z88VarC2, z88VarG2, h13VarE2);
                    b33Var.k0(objC5);
                    objM5 = objC5;
                } catch (Throwable th) {
                    ww6.v(z88VarC2, z88VarG2, h13VarE2);
                    throw th;
                }
            }
            z3 = false;
            b33Var.q(false);
        }
        b33Var.b0(-1333650948);
        p81 p81VarF9 = u06.f(b33Var, z3, ((b91) objM5).C);
        boolean z18 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP14 = b33Var.P();
        if (z18 || objP14 == zh0Var) {
            objP14 = o98.b(new e91(oe9Var, (byte) 9));
            b33Var.k0(objP14);
        }
        b91 b91Var10 = (b91) ((pj8) objP14).getValue();
        b33Var.b0(-1333650948);
        p81 p81VarF10 = u06.f(b33Var, false, b91Var10.C);
        boolean z19 = (i5 > 4 && b33Var.g(oe9Var)) || (6 & i3) == 4;
        Object objP15 = b33Var.P();
        if (z19 || objP15 == zh0Var) {
            objP15 = o98.b(new e91(oe9Var, (byte) 0));
            b33Var.k0(objP15);
        }
        le9 le9VarL5 = kl8.l(oe9Var, p81VarF9, p81VarF10, (hq2) x13Var.d(((pj8) objP15).getValue(), b33Var, Integer.valueOf(i6)), bh9Var6, b33Var, i7);
        p81 p81Var = (p81) le9VarL.l0.getValue();
        long j6 = p81Var.a;
        p81 p81Var2 = (p81) le9VarL2.l0.getValue();
        long j7 = p81Var2.a;
        p81 p81Var3 = (p81) le9VarL3.l0.getValue();
        long j8 = p81Var3.a;
        p81 p81Var4 = (p81) le9VarL4.l0.getValue();
        long j9 = p81Var4.a;
        p81 p81Var5 = (p81) le9VarL5.l0.getValue();
        long j10 = p81Var5.a;
        return r55.Z(p81Var, p81Var2, p81Var3, p81Var4, p81Var5);
    }

    public static final List a(oe9 oe9Var, x13 x13Var, lf1 lf1Var, int i) {
        Object objM;
        Object objM2;
        Object objM3;
        bh9 bh9Var;
        boolean z;
        Object objM4;
        le9 le9Var;
        bh9 bh9Var2;
        boolean z2;
        Object objM5;
        le9 le9Var2;
        boolean z3;
        Object objM6;
        byte b;
        z88 z88VarC;
        h13 h13VarE;
        z88 z88VarG;
        jk jkVar = jk.Z;
        int i2 = (i & 14) | 384 | (i & 112);
        e86 e86Var = oe9Var.d;
        b91 b91Var = (b91) e86Var.getValue();
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(-835464483);
        long j = b91Var.n;
        boolean z4 = false;
        b33Var.q(false);
        h91 h91VarF = p81.f(j);
        boolean zG = b33Var.g(h91VarF);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = u06.i(jkVar, new kk(h91VarF, (byte) 2), b33Var);
        }
        bh9 bh9Var3 = (bh9) objP;
        int i3 = ((i2 << 3) & 896) | (i2 & 14) | 3072;
        boolean z5 = true;
        if (oe9Var.h()) {
            objM = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z6 = (((i3 & 14) ^ 6) > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM = b33Var.P();
            if (z6 || objM == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC);
                    objM = objC;
                } finally {
                }
            }
            b33Var.q(false);
        }
        b33Var.b0(-835464483);
        p81 p81VarF = u06.f(b33Var, false, ((b91) objM).n);
        int i4 = i3 & 14;
        int i5 = i4 ^ 6;
        boolean z7 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP2 = b33Var.P();
        if (z7 || objP2 == zh0Var) {
            objP2 = o98.b(new yx0(oe9Var, (byte) 7));
            b33Var.k0(objP2);
        }
        b91 b91Var2 = (b91) ((pj8) objP2).getValue();
        b33Var.b0(-835464483);
        p81 p81VarF2 = u06.f(b33Var, false, b91Var2.n);
        boolean z8 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP3 = b33Var.P();
        if (z8 || objP3 == zh0Var) {
            objP3 = o98.b(new yx0(oe9Var, (byte) 8));
            b33Var.k0(objP3);
        }
        int i6 = (i3 >> 3) & 112;
        hq2 hq2Var = (hq2) x13Var.d(((pj8) objP3).getValue(), b33Var, Integer.valueOf(i6));
        int i7 = 196608 | i4;
        le9 le9VarL = kl8.l(oe9Var, p81VarF, p81VarF2, hq2Var, bh9Var3, b33Var, i7);
        b91 b91Var3 = (b91) e86Var.getValue();
        b33Var.b0(-223639234);
        long j2 = b91Var3.o;
        b33Var.q(false);
        h91 h91VarF2 = p81.f(j2);
        boolean zG2 = b33Var.g(h91VarF2);
        Object objP4 = b33Var.P();
        if (zG2 || objP4 == zh0Var) {
            objP4 = u06.i(jkVar, new kk(h91VarF2, (byte) 2), b33Var);
        }
        bh9 bh9Var4 = (bh9) objP4;
        if (oe9Var.h()) {
            objM2 = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z9 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM2 = b33Var.P();
            if (z9 || objM2 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC2 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC2);
                    objM2 = objC2;
                } finally {
                }
            }
            b33Var.q(false);
        }
        b33Var.b0(-223639234);
        p81 p81VarF3 = u06.f(b33Var, false, ((b91) objM2).o);
        boolean z10 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP5 = b33Var.P();
        if (z10 || objP5 == zh0Var) {
            objP5 = o98.b(new yx0(oe9Var, (byte) 9));
            b33Var.k0(objP5);
        }
        b91 b91Var4 = (b91) ((pj8) objP5).getValue();
        b33Var.b0(-223639234);
        p81 p81VarF4 = u06.f(b33Var, false, b91Var4.o);
        boolean z11 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP6 = b33Var.P();
        if (z11 || objP6 == zh0Var) {
            objP6 = o98.b(new yx0(oe9Var, (byte) 10));
            b33Var.k0(objP6);
        }
        le9 le9VarL2 = kl8.l(oe9Var, p81VarF3, p81VarF4, (hq2) x13Var.d(((pj8) objP6).getValue(), b33Var, Integer.valueOf(i6)), bh9Var4, b33Var, i7);
        b91 b91Var5 = (b91) e86Var.getValue();
        b33Var.b0(-2038357105);
        long j3 = b91Var5.w;
        b33Var.q(false);
        h91 h91VarF3 = p81.f(j3);
        boolean zG3 = b33Var.g(h91VarF3);
        Object objP7 = b33Var.P();
        if (zG3 || objP7 == zh0Var) {
            objP7 = u06.i(jkVar, new kk(h91VarF3, (byte) 2), b33Var);
        }
        bh9 bh9Var5 = (bh9) objP7;
        if (oe9Var.h()) {
            objM3 = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z12 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM3 = b33Var.P();
            if (z12 || objM3 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC3 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC3);
                    objM3 = objC3;
                    z4 = false;
                } finally {
                }
            }
            b33Var.q(z4);
        }
        b33Var.b0(-2038357105);
        p81 p81VarF5 = u06.f(b33Var, z4, ((b91) objM3).w);
        boolean z13 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP8 = b33Var.P();
        if (z13 || objP8 == zh0Var) {
            objP8 = o98.b(new yx0(oe9Var, (byte) 11));
            b33Var.k0(objP8);
        }
        b91 b91Var6 = (b91) ((pj8) objP8).getValue();
        b33Var.b0(-2038357105);
        p81 p81VarF6 = u06.f(b33Var, false, b91Var6.w);
        boolean z14 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP9 = b33Var.P();
        if (z14 || objP9 == zh0Var) {
            objP9 = o98.b(new yx0(oe9Var, (byte) 12));
            b33Var.k0(objP9);
        }
        le9 le9VarL3 = kl8.l(oe9Var, p81VarF5, p81VarF6, (hq2) x13Var.d(((pj8) objP9).getValue(), b33Var, Integer.valueOf(i6)), bh9Var5, b33Var, i7);
        b91 b91Var7 = (b91) e86Var.getValue();
        b33Var.b0(-1401473906);
        long j4 = b91Var7.x;
        b33Var.q(false);
        h91 h91VarF4 = p81.f(j4);
        boolean zG4 = b33Var.g(h91VarF4);
        Object objP10 = b33Var.P();
        if (zG4 || objP10 == zh0Var) {
            objP10 = u06.i(jkVar, new kk(h91VarF4, (byte) 2), b33Var);
        }
        bh9 bh9Var6 = (bh9) objP10;
        if (oe9Var.h()) {
            bh9Var = bh9Var6;
            z = false;
            objM4 = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z15 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM4 = b33Var.P();
            if (z15 || objM4 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                bh9Var = bh9Var6;
                try {
                    Object objC4 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC4);
                    objM4 = objC4;
                } finally {
                }
            } else {
                bh9Var = bh9Var6;
            }
            z = false;
            b33Var.q(false);
        }
        b33Var.b0(-1401473906);
        p81 p81VarF7 = u06.f(b33Var, z, ((b91) objM4).x);
        boolean z16 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP11 = b33Var.P();
        if (z16 || objP11 == zh0Var) {
            objP11 = o98.b(new yx0(oe9Var, (byte) 13));
            b33Var.k0(objP11);
        }
        b91 b91Var8 = (b91) ((pj8) objP11).getValue();
        b33Var.b0(-1401473906);
        p81 p81VarF8 = u06.f(b33Var, false, b91Var8.x);
        boolean z17 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP12 = b33Var.P();
        if (z17 || objP12 == zh0Var) {
            objP12 = o98.b(new yx0(oe9Var, (byte) 14));
            b33Var.k0(objP12);
        }
        le9 le9VarL4 = kl8.l(oe9Var, p81VarF7, p81VarF8, (hq2) x13Var.d(((pj8) objP12).getValue(), b33Var, Integer.valueOf(i6)), bh9Var, b33Var, i7);
        b91 b91Var9 = (b91) e86Var.getValue();
        b33Var.b0(1510356562);
        long j5 = b91Var9.y;
        b33Var.q(false);
        h91 h91VarF5 = p81.f(j5);
        boolean zG5 = b33Var.g(h91VarF5);
        Object objP13 = b33Var.P();
        if (zG5 || objP13 == zh0Var) {
            objP13 = u06.i(jkVar, new kk(h91VarF5, (byte) 2), b33Var);
        }
        bh9 bh9Var7 = (bh9) objP13;
        if (oe9Var.h()) {
            le9Var = le9VarL4;
            bh9Var2 = bh9Var7;
            z2 = false;
            objM5 = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z18 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM5 = b33Var.P();
            if (z18 || objM5 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                le9Var = le9VarL4;
                z88VarG = ww6.g(z88VarC);
                bh9Var2 = bh9Var7;
                try {
                    Object objC5 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC5);
                    objM5 = objC5;
                } finally {
                }
            } else {
                le9Var = le9VarL4;
                bh9Var2 = bh9Var7;
            }
            z2 = false;
            b33Var.q(false);
        }
        b33Var.b0(1510356562);
        p81 p81VarF9 = u06.f(b33Var, z2, ((b91) objM5).y);
        boolean z19 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP14 = b33Var.P();
        if (z19 || objP14 == zh0Var) {
            objP14 = o98.b(new yx0(oe9Var, (byte) 15));
            b33Var.k0(objP14);
        }
        b91 b91Var10 = (b91) ((pj8) objP14).getValue();
        b33Var.b0(1510356562);
        p81 p81VarF10 = u06.f(b33Var, false, b91Var10.y);
        boolean z20 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP15 = b33Var.P();
        if (z20 || objP15 == zh0Var) {
            objP15 = o98.b(new yx0(oe9Var, (byte) 4));
            b33Var.k0(objP15);
        }
        le9 le9Var3 = le9Var;
        le9 le9VarL5 = kl8.l(oe9Var, p81VarF9, p81VarF10, (hq2) x13Var.d(((pj8) objP15).getValue(), b33Var, Integer.valueOf(i6)), bh9Var2, b33Var, i7);
        b91 b91Var11 = (b91) e86Var.getValue();
        b33Var.b0(1963578419);
        long j6 = b91Var11.z;
        b33Var.q(false);
        h91 h91VarF6 = p81.f(j6);
        boolean zG6 = b33Var.g(h91VarF6);
        Object objP16 = b33Var.P();
        if (zG6 || objP16 == zh0Var) {
            objP16 = u06.i(jkVar, new kk(h91VarF6, (byte) 2), b33Var);
        }
        bh9 bh9Var8 = (bh9) objP16;
        if (oe9Var.h()) {
            le9Var2 = le9VarL5;
            z3 = false;
            objM6 = fo0.m(b33Var, 1666827533, false, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z21 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objM6 = b33Var.P();
            if (z21 || objM6 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                le9Var2 = le9VarL5;
                try {
                    Object objC6 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC6);
                    objM6 = objC6;
                } finally {
                }
            } else {
                le9Var2 = le9VarL5;
            }
            z3 = false;
            b33Var.q(false);
        }
        b33Var.b0(1963578419);
        p81 p81VarF11 = u06.f(b33Var, z3, ((b91) objM6).z);
        boolean z22 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP17 = b33Var.P();
        if (z22 || objP17 == zh0Var) {
            objP17 = o98.b(new yx0(oe9Var, (byte) 5));
            b33Var.k0(objP17);
        }
        b91 b91Var12 = (b91) ((pj8) objP17).getValue();
        b33Var.b0(1963578419);
        p81 p81VarF12 = u06.f(b33Var, false, b91Var12.z);
        if (i5 <= 4 || !b33Var.g(oe9Var)) {
            b = 6;
            if ((i3 & 6) != 4) {
                z5 = false;
            }
        } else {
            b = 6;
        }
        Object objP18 = b33Var.P();
        if (z5 || objP18 == zh0Var) {
            objP18 = o98.b(new yx0(oe9Var, b));
            b33Var.k0(objP18);
        }
        le9 le9VarL6 = kl8.l(oe9Var, p81VarF11, p81VarF12, (hq2) x13Var.d(((pj8) objP18).getValue(), b33Var, Integer.valueOf(i6)), bh9Var8, b33Var, i7);
        p81 p81Var = (p81) le9VarL.l0.getValue();
        long j7 = p81Var.a;
        p81 p81Var2 = (p81) le9VarL2.l0.getValue();
        long j8 = p81Var2.a;
        p81 p81Var3 = (p81) le9VarL3.l0.getValue();
        long j9 = p81Var3.a;
        p81 p81Var4 = (p81) le9Var3.l0.getValue();
        long j10 = p81Var4.a;
        p81 p81Var5 = (p81) le9Var2.l0.getValue();
        long j11 = p81Var5.a;
        p81 p81Var6 = (p81) le9VarL6.l0.getValue();
        long j12 = p81Var6.a;
        return r55.Z(p81Var, p81Var2, p81Var3, p81Var4, p81Var5, p81Var6);
    }

    public static final b91 animateColorScheme(b91 b91Var, x13 x13Var, String str, lf1 lf1Var, int i, int i2) {
        Object objM;
        Object objM2;
        Object objM3;
        Object objM4;
        le9 le9Var;
        boolean z;
        Object objM5;
        boolean z2;
        Object objM6;
        boolean z3;
        Object objM7;
        boolean z4;
        Object objM8;
        boolean z5;
        Object objM9;
        z88 z88VarC;
        h13 h13VarE;
        z88 z88VarG;
        b91Var.getClass();
        x13 je1Var = (i2 & 2) != 0 ? new je1((byte) 6) : x13Var;
        boolean z6 = false;
        oe9 oe9VarA = kl8.A(b91Var, (i2 & 4) != 0 ? "ColorSchemeAnimation" : str, lf1Var, (i & 14) | ((i >> 3) & 112), 0);
        e86 e86Var = oe9VarA.d;
        int i3 = i & 112;
        jk jkVar = jk.Z;
        int i4 = 384 | i3;
        b91 b91Var2 = (b91) e86Var.getValue();
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(999586274);
        long j = b91Var2.a;
        b33Var.q(false);
        h91 h91VarF = p81.f(j);
        boolean zG = b33Var.g(h91VarF);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = u06.i(jkVar, new kk(h91VarF, (byte) 2), b33Var);
        }
        bh9 bh9Var = (bh9) objP;
        int i5 = ((i4 << 3) & 896) | 3072;
        if (oe9VarA.h()) {
            objM = fo0.m(b33Var, 1666827533, false, oe9VarA);
        } else {
            b33Var.b0(1666573488);
            boolean zG2 = b33Var.g(oe9VarA);
            objM = b33Var.P();
            if (zG2 || objM == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC = oe9VarA.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC);
                    objM = objC;
                } finally {
                }
            }
            b33Var.q(false);
        }
        b33Var.b0(999586274);
        p81 p81VarF = u06.f(b33Var, false, ((b91) objM).a);
        boolean zG3 = b33Var.g(oe9VarA);
        Object objP2 = b33Var.P();
        if (zG3 || objP2 == zh0Var) {
            objP2 = o98.b(new c91(oe9VarA, (byte) 11));
            b33Var.k0(objP2);
        }
        b91 b91Var3 = (b91) ((pj8) objP2).getValue();
        b33Var.b0(999586274);
        p81 p81VarF2 = u06.f(b33Var, false, b91Var3.a);
        boolean zG4 = b33Var.g(oe9VarA);
        Object objP3 = b33Var.P();
        if (zG4 || objP3 == zh0Var) {
            objP3 = o98.b(new c91(oe9VarA, (byte) 12));
            b33Var.k0(objP3);
        }
        int i6 = (i5 >> 3) & 112;
        le9 le9VarL = kl8.l(oe9VarA, p81VarF, p81VarF2, (hq2) je1Var.d(((pj8) objP3).getValue(), b33Var, Integer.valueOf(i6)), bh9Var, b33Var, 196608);
        b91 b91Var4 = (b91) e86Var.getValue();
        b33Var.b0(-543523325);
        long j2 = b91Var4.b;
        b33Var.q(false);
        h91 h91VarF2 = p81.f(j2);
        boolean zG5 = b33Var.g(h91VarF2);
        Object objP4 = b33Var.P();
        if (zG5 || objP4 == zh0Var) {
            objP4 = u06.i(jkVar, new kk(h91VarF2, (byte) 2), b33Var);
        }
        bh9 bh9Var2 = (bh9) objP4;
        if (oe9VarA.h()) {
            objM2 = fo0.m(b33Var, 1666827533, false, oe9VarA);
        } else {
            b33Var.b0(1666573488);
            boolean zG6 = b33Var.g(oe9VarA);
            objM2 = b33Var.P();
            if (zG6 || objM2 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC2 = oe9VarA.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC2);
                    objM2 = objC2;
                } finally {
                }
            }
            b33Var.q(false);
        }
        b33Var.b0(-543523325);
        p81 p81VarF3 = u06.f(b33Var, false, ((b91) objM2).b);
        boolean zG7 = b33Var.g(oe9VarA);
        Object objP5 = b33Var.P();
        if (zG7 || objP5 == zh0Var) {
            objP5 = o98.b(new c91(oe9VarA, (byte) 13));
            b33Var.k0(objP5);
        }
        b91 b91Var5 = (b91) ((pj8) objP5).getValue();
        b33Var.b0(-543523325);
        p81 p81VarF4 = u06.f(b33Var, false, b91Var5.b);
        boolean zG8 = b33Var.g(oe9VarA);
        Object objP6 = b33Var.P();
        if (zG8 || objP6 == zh0Var) {
            objP6 = o98.b(new c91(oe9VarA, (byte) 14));
            b33Var.k0(objP6);
        }
        le9 le9VarL2 = kl8.l(oe9VarA, p81VarF3, p81VarF4, (hq2) je1Var.d(((pj8) objP6).getValue(), b33Var, Integer.valueOf(i6)), bh9Var2, b33Var, 196608);
        b91 b91Var6 = (b91) e86Var.getValue();
        b33Var.b0(-158641333);
        long j3 = b91Var6.c;
        b33Var.q(false);
        h91 h91VarF3 = p81.f(j3);
        boolean zG9 = b33Var.g(h91VarF3);
        Object objP7 = b33Var.P();
        if (zG9 || objP7 == zh0Var) {
            objP7 = u06.i(jkVar, new kk(h91VarF3, (byte) 2), b33Var);
        }
        bh9 bh9Var3 = (bh9) objP7;
        if (oe9VarA.h()) {
            objM3 = fo0.m(b33Var, 1666827533, false, oe9VarA);
        } else {
            b33Var.b0(1666573488);
            boolean zG10 = b33Var.g(oe9VarA);
            objM3 = b33Var.P();
            if (zG10 || objM3 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC3 = oe9VarA.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC3);
                    objM3 = objC3;
                } finally {
                }
            }
            b33Var.q(false);
        }
        b33Var.b0(-158641333);
        p81 p81VarF5 = u06.f(b33Var, false, ((b91) objM3).c);
        boolean zG11 = b33Var.g(oe9VarA);
        Object objP8 = b33Var.P();
        if (zG11 || objP8 == zh0Var) {
            objP8 = o98.b(new c91(oe9VarA, (byte) 15));
            b33Var.k0(objP8);
        }
        b91 b91Var7 = (b91) ((pj8) objP8).getValue();
        b33Var.b0(-158641333);
        p81 p81VarF6 = u06.f(b33Var, false, b91Var7.c);
        boolean zG12 = b33Var.g(oe9VarA);
        Object objP9 = b33Var.P();
        if (zG12 || objP9 == zh0Var) {
            objP9 = o98.b(new c91(oe9VarA, (byte) 16));
            b33Var.k0(objP9);
        }
        le9 le9VarL3 = kl8.l(oe9VarA, p81VarF5, p81VarF6, (hq2) je1Var.d(((pj8) objP9).getValue(), b33Var, Integer.valueOf(i6)), bh9Var3, b33Var, 196608);
        b91 b91Var8 = (b91) e86Var.getValue();
        b33Var.b0(478241866);
        long j4 = b91Var8.d;
        b33Var.q(false);
        h91 h91VarF4 = p81.f(j4);
        boolean zG13 = b33Var.g(h91VarF4);
        Object objP10 = b33Var.P();
        if (zG13 || objP10 == zh0Var) {
            objP10 = u06.i(jkVar, new kk(h91VarF4, (byte) 2), b33Var);
        }
        bh9 bh9Var4 = (bh9) objP10;
        if (oe9VarA.h()) {
            objM4 = fo0.m(b33Var, 1666827533, false, oe9VarA);
        } else {
            b33Var.b0(1666573488);
            boolean zG14 = b33Var.g(oe9VarA);
            objM4 = b33Var.P();
            if (zG14 || objM4 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC4 = oe9VarA.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC4);
                    objM4 = objC4;
                    z6 = false;
                } finally {
                }
            }
            b33Var.q(z6);
        }
        b33Var.b0(478241866);
        p81 p81VarF7 = u06.f(b33Var, z6, ((b91) objM4).d);
        boolean zG15 = b33Var.g(oe9VarA);
        Object objP11 = b33Var.P();
        if (zG15 || objP11 == zh0Var) {
            objP11 = o98.b(new c91(oe9VarA, (byte) 17));
            b33Var.k0(objP11);
        }
        b91 b91Var9 = (b91) ((pj8) objP11).getValue();
        b33Var.b0(478241866);
        p81 p81VarF8 = u06.f(b33Var, false, b91Var9.d);
        boolean zG16 = b33Var.g(oe9VarA);
        Object objP12 = b33Var.P();
        if (zG16 || objP12 == zh0Var) {
            objP12 = o98.b(new c91(oe9VarA, (byte) 18));
            b33Var.k0(objP12);
        }
        le9 le9VarL4 = kl8.l(oe9VarA, p81VarF7, p81VarF8, (hq2) je1Var.d(((pj8) objP12).getValue(), b33Var, Integer.valueOf(i6)), bh9Var4, b33Var, 196608);
        b91 b91Var10 = (b91) e86Var.getValue();
        b33Var.b0(-314960546);
        long j5 = b91Var10.e;
        b33Var.q(false);
        h91 h91VarF5 = p81.f(j5);
        boolean zG17 = b33Var.g(h91VarF5);
        Object objP13 = b33Var.P();
        if (zG17 || objP13 == zh0Var) {
            objP13 = u06.i(jkVar, new kk(h91VarF5, (byte) 2), b33Var);
        }
        bh9 bh9Var5 = (bh9) objP13;
        if (oe9VarA.h()) {
            le9Var = le9VarL4;
            z = false;
            objM5 = fo0.m(b33Var, 1666827533, false, oe9VarA);
        } else {
            b33Var.b0(1666573488);
            boolean zG18 = b33Var.g(oe9VarA);
            objM5 = b33Var.P();
            if (zG18 || objM5 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                le9Var = le9VarL4;
                try {
                    Object objC5 = oe9VarA.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC5);
                    objM5 = objC5;
                } finally {
                }
            } else {
                le9Var = le9VarL4;
            }
            z = false;
            b33Var.q(false);
        }
        b33Var.b0(-314960546);
        p81 p81VarF9 = u06.f(b33Var, z, ((b91) objM5).e);
        boolean zG19 = b33Var.g(oe9VarA);
        Object objP14 = b33Var.P();
        if (zG19 || objP14 == zh0Var) {
            objP14 = o98.b(new c91(oe9VarA, (byte) 19));
            b33Var.k0(objP14);
        }
        b91 b91Var11 = (b91) ((pj8) objP14).getValue();
        b33Var.b0(-314960546);
        p81 p81VarF10 = u06.f(b33Var, false, b91Var11.e);
        boolean zG20 = b33Var.g(oe9VarA);
        Object objP15 = b33Var.P();
        if (zG20 || objP15 == zh0Var) {
            objP15 = o98.b(new c91(oe9VarA, (byte) 10));
            b33Var.k0(objP15);
        }
        le9 le9VarL5 = kl8.l(oe9VarA, p81VarF9, p81VarF10, (hq2) je1Var.d(((pj8) objP15).getValue(), b33Var, Integer.valueOf(i6)), bh9Var5, b33Var, 196608);
        p81 p81Var = (p81) le9VarL.l0.getValue();
        long j6 = p81Var.a;
        p81 p81Var2 = (p81) le9VarL2.l0.getValue();
        long j7 = p81Var2.a;
        p81 p81Var3 = (p81) le9VarL3.l0.getValue();
        long j8 = p81Var3.a;
        p81 p81Var4 = (p81) le9Var.l0.getValue();
        long j9 = p81Var4.a;
        p81 p81Var5 = (p81) le9VarL5.l0.getValue();
        long j10 = p81Var5.a;
        List listZ = r55.Z(p81Var, p81Var2, p81Var3, p81Var4, p81Var5);
        b91 b91Var12 = (b91) e86Var.getValue();
        b33Var.b0(-864381662);
        long j11 = b91Var12.f;
        b33Var.q(false);
        h91 h91VarF6 = p81.f(j11);
        boolean zG21 = b33Var.g(h91VarF6);
        Object objP16 = b33Var.P();
        if (zG21 || objP16 == zh0Var) {
            objP16 = u06.i(jkVar, new kk(h91VarF6, (byte) 2), b33Var);
        }
        bh9 bh9Var6 = (bh9) objP16;
        if (oe9VarA.h()) {
            z2 = false;
            objM6 = fo0.m(b33Var, 1666827533, false, oe9VarA);
        } else {
            b33Var.b0(1666573488);
            boolean zG22 = b33Var.g(oe9VarA);
            objM6 = b33Var.P();
            if (zG22 || objM6 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC6 = oe9VarA.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC6);
                    objM6 = objC6;
                } finally {
                }
            }
            z2 = false;
            b33Var.q(false);
        }
        b33Var.b0(-864381662);
        p81 p81VarF11 = u06.f(b33Var, z2, ((b91) objM6).f);
        boolean zG23 = b33Var.g(oe9VarA);
        Object objP17 = b33Var.P();
        if (zG23 || objP17 == zh0Var) {
            objP17 = o98.b(new c91(oe9VarA, (byte) 20));
            b33Var.k0(objP17);
        }
        b91 b91Var13 = (b91) ((pj8) objP17).getValue();
        b33Var.b0(-864381662);
        p81 p81VarF12 = u06.f(b33Var, false, b91Var13.f);
        boolean zG24 = b33Var.g(oe9VarA);
        Object objP18 = b33Var.P();
        if (zG24 || objP18 == zh0Var) {
            objP18 = o98.b(new c91(oe9VarA, (byte) 21));
            b33Var.k0(objP18);
        }
        le9 le9VarL6 = kl8.l(oe9VarA, p81VarF11, p81VarF12, (hq2) je1Var.d(((pj8) objP18).getValue(), b33Var, Integer.valueOf(i6)), bh9Var6, b33Var, 196608);
        b91 b91Var14 = (b91) e86Var.getValue();
        b33Var.b0(934256835);
        long j12 = b91Var14.g;
        b33Var.q(false);
        h91 h91VarF7 = p81.f(j12);
        boolean zG25 = b33Var.g(h91VarF7);
        Object objP19 = b33Var.P();
        if (zG25 || objP19 == zh0Var) {
            objP19 = u06.i(jkVar, new kk(h91VarF7, (byte) 2), b33Var);
        }
        bh9 bh9Var7 = (bh9) objP19;
        if (oe9VarA.h()) {
            z3 = false;
            objM7 = fo0.m(b33Var, 1666827533, false, oe9VarA);
        } else {
            b33Var.b0(1666573488);
            boolean zG26 = b33Var.g(oe9VarA);
            objM7 = b33Var.P();
            if (zG26 || objM7 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC7 = oe9VarA.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC7);
                    objM7 = objC7;
                } finally {
                }
            }
            z3 = false;
            b33Var.q(false);
        }
        b33Var.b0(934256835);
        p81 p81VarF13 = u06.f(b33Var, z3, ((b91) objM7).g);
        boolean zG27 = b33Var.g(oe9VarA);
        Object objP20 = b33Var.P();
        if (zG27 || objP20 == zh0Var) {
            objP20 = o98.b(new c91(oe9VarA, (byte) 22));
            b33Var.k0(objP20);
        }
        b91 b91Var15 = (b91) ((pj8) objP20).getValue();
        b33Var.b0(934256835);
        p81 p81VarF14 = u06.f(b33Var, false, b91Var15.g);
        boolean zG28 = b33Var.g(oe9VarA);
        Object objP21 = b33Var.P();
        if (zG28 || objP21 == zh0Var) {
            objP21 = o98.b(new c91(oe9VarA, (byte) 23));
            b33Var.k0(objP21);
        }
        le9 le9VarL7 = kl8.l(oe9VarA, p81VarF13, p81VarF14, (hq2) je1Var.d(((pj8) objP21).getValue(), b33Var, Integer.valueOf(i6)), bh9Var7, b33Var, 196608);
        b91 b91Var16 = (b91) e86Var.getValue();
        b33Var.b0(765186471);
        long j13 = b91Var16.h;
        b33Var.q(false);
        h91 h91VarF8 = p81.f(j13);
        boolean zG29 = b33Var.g(h91VarF8);
        Object objP22 = b33Var.P();
        if (zG29 || objP22 == zh0Var) {
            objP22 = u06.i(jkVar, new kk(h91VarF8, (byte) 2), b33Var);
        }
        bh9 bh9Var8 = (bh9) objP22;
        if (oe9VarA.h()) {
            z4 = false;
            objM8 = fo0.m(b33Var, 1666827533, false, oe9VarA);
        } else {
            b33Var.b0(1666573488);
            boolean zG30 = b33Var.g(oe9VarA);
            objM8 = b33Var.P();
            if (zG30 || objM8 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC8 = oe9VarA.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC8);
                    objM8 = objC8;
                } finally {
                }
            }
            z4 = false;
            b33Var.q(false);
        }
        b33Var.b0(765186471);
        p81 p81VarF15 = u06.f(b33Var, z4, ((b91) objM8).h);
        boolean zG31 = b33Var.g(oe9VarA);
        Object objP23 = b33Var.P();
        if (zG31 || objP23 == zh0Var) {
            objP23 = o98.b(new c91(oe9VarA, (byte) 24));
            b33Var.k0(objP23);
        }
        b91 b91Var17 = (b91) ((pj8) objP23).getValue();
        b33Var.b0(765186471);
        p81 p81VarF16 = u06.f(b33Var, false, b91Var17.h);
        boolean zG32 = b33Var.g(oe9VarA);
        Object objP24 = b33Var.P();
        if (zG32 || objP24 == zh0Var) {
            objP24 = o98.b(new c91(oe9VarA, (byte) 25));
            b33Var.k0(objP24);
        }
        le9 le9VarL8 = kl8.l(oe9VarA, p81VarF15, p81VarF16, (hq2) je1Var.d(((pj8) objP24).getValue(), b33Var, Integer.valueOf(i6)), bh9Var8, b33Var, 196608);
        b91 b91Var18 = (b91) e86Var.getValue();
        b33Var.b0(1477659430);
        long j14 = b91Var18.i;
        b33Var.q(false);
        h91 h91VarF9 = p81.f(j14);
        boolean zG33 = b33Var.g(h91VarF9);
        Object objP25 = b33Var.P();
        if (zG33 || objP25 == zh0Var) {
            objP25 = u06.i(jkVar, new kk(h91VarF9, (byte) 2), b33Var);
        }
        bh9 bh9Var9 = (bh9) objP25;
        if (oe9VarA.h()) {
            z5 = false;
            objM9 = fo0.m(b33Var, 1666827533, false, oe9VarA);
        } else {
            b33Var.b0(1666573488);
            boolean zG34 = b33Var.g(oe9VarA);
            objM9 = b33Var.P();
            if (zG34 || objM9 == zh0Var) {
                z88 z88VarC2 = ww6.c();
                h13 h13VarE2 = z88VarC2 != null ? z88VarC2.e() : null;
                z88 z88VarG2 = ww6.g(z88VarC2);
                try {
                    Object objC9 = oe9VarA.c();
                    ww6.v(z88VarC2, z88VarG2, h13VarE2);
                    b33Var.k0(objC9);
                    objM9 = objC9;
                } catch (Throwable th) {
                    ww6.v(z88VarC2, z88VarG2, h13VarE2);
                    throw th;
                }
            }
            z5 = false;
            b33Var.q(false);
        }
        b33Var.b0(1477659430);
        p81 p81VarF17 = u06.f(b33Var, z5, ((b91) objM9).i);
        boolean zG35 = b33Var.g(oe9VarA);
        Object objP26 = b33Var.P();
        if (zG35 || objP26 == zh0Var) {
            objP26 = o98.b(new c91(oe9VarA, (byte) 26));
            b33Var.k0(objP26);
        }
        b91 b91Var19 = (b91) ((pj8) objP26).getValue();
        b33Var.b0(1477659430);
        p81 p81VarF18 = u06.f(b33Var, false, b91Var19.i);
        boolean zG36 = b33Var.g(oe9VarA);
        Object objP27 = b33Var.P();
        if (zG36 || objP27 == zh0Var) {
            objP27 = o98.b(new c91(oe9VarA, (byte) 27));
            b33Var.k0(objP27);
        }
        le9 le9VarL9 = kl8.l(oe9VarA, p81VarF17, p81VarF18, (hq2) je1Var.d(((pj8) objP27).getValue(), b33Var, Integer.valueOf(i6)), bh9Var9, b33Var, 196608);
        p81 p81Var6 = (p81) le9VarL6.l0.getValue();
        long j15 = p81Var6.a;
        p81 p81Var7 = (p81) le9VarL7.l0.getValue();
        long j16 = p81Var7.a;
        p81 p81Var8 = (p81) le9VarL8.l0.getValue();
        long j17 = p81Var8.a;
        p81 p81Var9 = (p81) le9VarL9.l0.getValue();
        long j18 = p81Var9.a;
        List listZ2 = r55.Z(p81Var6, p81Var7, p81Var8, p81Var9);
        List listB = B(oe9VarA, je1Var, lf1Var, i3);
        List listO = o(oe9VarA, je1Var, lf1Var, i3);
        List listA = a(oe9VarA, je1Var, lf1Var, i3);
        List listC = C(oe9VarA, je1Var, lf1Var, i3);
        List listB2 = b(oe9VarA, je1Var, lf1Var, i3);
        return new b91(((p81) listZ.get(0)).a, ((p81) listZ.get(1)).a, ((p81) listZ.get(2)).a, ((p81) listZ.get(3)).a, ((p81) listZ.get(4)).a, ((p81) listZ2.get(0)).a, ((p81) listZ2.get(1)).a, ((p81) listZ2.get(2)).a, ((p81) listZ2.get(3)).a, ((p81) listB.get(0)).a, ((p81) listB.get(1)).a, ((p81) listB.get(2)).a, ((p81) listB.get(3)).a, ((p81) listA.get(0)).a, ((p81) listA.get(1)).a, ((p81) listO.get(0)).a, ((p81) listO.get(1)).a, ((p81) listO.get(2)).a, ((p81) listO.get(3)).a, ((p81) listO.get(4)).a, ((p81) listC.get(0)).a, ((p81) listC.get(1)).a, ((p81) listA.get(2)).a, ((p81) listA.get(3)).a, ((p81) listA.get(4)).a, ((p81) listA.get(5)).a, ((p81) listC.get(2)).a, ((p81) listC.get(3)).a, ((p81) listC.get(4)).a, ((p81) listO.get(5)).a, ((p81) listO.get(6)).a, ((p81) listO.get(7)).a, ((p81) listO.get(8)).a, ((p81) listO.get(9)).a, ((p81) listO.get(10)).a, ((p81) listO.get(11)).a, ((p81) listB2.get(0)).a, ((p81) listB2.get(1)).a, ((p81) listB2.get(2)).a, ((p81) listB2.get(3)).a, ((p81) listB2.get(4)).a, ((p81) listB2.get(5)).a, ((p81) listB2.get(6)).a, ((p81) listB2.get(7)).a, ((p81) listB2.get(8)).a, ((p81) listB2.get(9)).a, ((p81) listB2.get(10)).a, ((p81) listB2.get(11)).a);
    }

    public static final List b(oe9 oe9Var, x13 x13Var, lf1 lf1Var, int i) {
        Object objL;
        Object objL2;
        Object objL3;
        Object objL4;
        Object objL5;
        Object objL6;
        Object objL7;
        Object objL8;
        Object objL9;
        Object objL10;
        Object objL11;
        Object objL12;
        Object objB;
        z88 z88VarC;
        h13 h13VarE;
        z88 z88VarG;
        jk jkVar = jk.Z;
        int i2 = (i & 14) | 384 | (i & 112);
        b91 b91Var = (b91) oe9Var.g();
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(705124748);
        long j = b91Var.K;
        b33Var.t();
        h91 h91VarF = p81.f(j);
        boolean zG = b33Var.g(h91VarF);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = u06.i(jkVar, new kk(h91VarF, (byte) 2), b33Var);
        }
        bh9 bh9Var = (bh9) objP;
        int i3 = ((i2 << 3) & 896) | (i2 & 14) | 3072;
        if (oe9Var.h()) {
            objL = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z = (((i3 & 14) ^ 6) > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL = b33Var.P();
            if (z || objL == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC);
                    objL = objC;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(705124748);
        long j2 = ((b91) objL).K;
        b33Var.t();
        p81 p81VarA = p81.a(j2);
        int i4 = i3 & 14;
        int i5 = i4 ^ 6;
        boolean z2 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP2 = b33Var.P();
        if (z2 || objP2 == zh0Var) {
            objP2 = o98.b(new yx0(oe9Var, (byte) 26));
            b33Var.k0(objP2);
        }
        b91 b91Var2 = (b91) ((pj8) objP2).getValue();
        b33Var.b0(705124748);
        long j3 = b91Var2.K;
        b33Var.t();
        p81 p81VarA2 = p81.a(j3);
        boolean z3 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP3 = b33Var.P();
        if (z3 || objP3 == zh0Var) {
            objP3 = o98.b(new c91(oe9Var, (byte) 2));
            b33Var.k0(objP3);
        }
        Object value = ((pj8) objP3).getValue();
        int i6 = (i3 >> 3) & 112;
        int i7 = i4 | 196608;
        le9 le9VarL = kl8.l(oe9Var, p81VarA, p81VarA2, (hq2) x13Var.d(value, b33Var, Integer.valueOf(i6)), bh9Var, b33Var, i7);
        b91 b91Var3 = (b91) oe9Var.g();
        b33Var.b0(-1062804668);
        long j4 = b91Var3.L;
        b33Var.t();
        h91 h91VarF2 = p81.f(j4);
        boolean zG2 = b33Var.g(h91VarF2);
        Object objP4 = b33Var.P();
        if (zG2 || objP4 == zh0Var) {
            objP4 = u06.i(jkVar, new kk(h91VarF2, (byte) 2), b33Var);
        }
        bh9 bh9Var2 = (bh9) objP4;
        if (oe9Var.h()) {
            objL2 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z4 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL2 = b33Var.P();
            if (z4 || objL2 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC2 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC2);
                    objL2 = objC2;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(-1062804668);
        long j5 = ((b91) objL2).L;
        b33Var.t();
        p81 p81VarA3 = p81.a(j5);
        boolean z5 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP5 = b33Var.P();
        if (z5 || objP5 == zh0Var) {
            objP5 = o98.b(new c91(oe9Var, (byte) 3));
            b33Var.k0(objP5);
        }
        b91 b91Var4 = (b91) ((pj8) objP5).getValue();
        b33Var.b0(-1062804668);
        long j6 = b91Var4.L;
        b33Var.t();
        p81 p81VarA4 = p81.a(j6);
        boolean z6 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP6 = b33Var.P();
        if (z6 || objP6 == zh0Var) {
            objP6 = o98.b(new c91(oe9Var, (byte) 4));
            b33Var.k0(objP6);
        }
        le9 le9VarL2 = kl8.l(oe9Var, p81VarA3, p81VarA4, (hq2) x13Var.d(((pj8) objP6).getValue(), b33Var, Integer.valueOf(i6)), bh9Var2, b33Var, i7);
        b91 b91Var5 = (b91) oe9Var.g();
        b33Var.b0(-1037969973);
        long j7 = b91Var5.M;
        b33Var.t();
        h91 h91VarF3 = p81.f(j7);
        boolean zG3 = b33Var.g(h91VarF3);
        Object objP7 = b33Var.P();
        if (zG3 || objP7 == zh0Var) {
            objP7 = u06.i(jkVar, new kk(h91VarF3, (byte) 2), b33Var);
        }
        bh9 bh9Var3 = (bh9) objP7;
        if (oe9Var.h()) {
            objL3 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z7 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL3 = b33Var.P();
            if (z7 || objL3 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC3 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC3);
                    objL3 = objC3;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(-1037969973);
        long j8 = ((b91) objL3).M;
        b33Var.t();
        p81 p81VarA5 = p81.a(j8);
        boolean z8 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP8 = b33Var.P();
        if (z8 || objP8 == zh0Var) {
            objP8 = o98.b(new c91(oe9Var, (byte) 5));
            b33Var.k0(objP8);
        }
        b91 b91Var6 = (b91) ((pj8) objP8).getValue();
        b33Var.b0(-1037969973);
        long j9 = b91Var6.M;
        b33Var.t();
        p81 p81VarA6 = p81.a(j9);
        boolean z9 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP9 = b33Var.P();
        if (z9 || objP9 == zh0Var) {
            objP9 = o98.b(new c91(oe9Var, (byte) 6));
            b33Var.k0(objP9);
        }
        le9 le9VarL3 = kl8.l(oe9Var, p81VarA5, p81VarA6, (hq2) x13Var.d(((pj8) objP9).getValue(), b33Var, Integer.valueOf(i6)), bh9Var3, b33Var, i7);
        b91 b91Var7 = (b91) oe9Var.g();
        b33Var.b0(-1429178142);
        long j10 = b91Var7.N;
        b33Var.t();
        h91 h91VarF4 = p81.f(j10);
        boolean zG4 = b33Var.g(h91VarF4);
        Object objP10 = b33Var.P();
        if (zG4 || objP10 == zh0Var) {
            objP10 = u06.i(jkVar, new kk(h91VarF4, (byte) 2), b33Var);
        }
        bh9 bh9Var4 = (bh9) objP10;
        if (oe9Var.h()) {
            objL4 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z10 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL4 = b33Var.P();
            if (z10 || objL4 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC4 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC4);
                    objL4 = objC4;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(-1429178142);
        long j11 = ((b91) objL4).N;
        b33Var.t();
        p81 p81VarA7 = p81.a(j11);
        boolean z11 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP11 = b33Var.P();
        if (z11 || objP11 == zh0Var) {
            objP11 = o98.b(new c91(oe9Var, (byte) 7));
            b33Var.k0(objP11);
        }
        b91 b91Var8 = (b91) ((pj8) objP11).getValue();
        b33Var.b0(-1429178142);
        long j12 = b91Var8.N;
        b33Var.t();
        p81 p81VarA8 = p81.a(j12);
        boolean z12 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP12 = b33Var.P();
        if (z12 || objP12 == zh0Var) {
            objP12 = o98.b(new c91(oe9Var, (byte) 8));
            b33Var.k0(objP12);
        }
        le9 le9VarL4 = kl8.l(oe9Var, p81VarA7, p81VarA8, (hq2) x13Var.d(((pj8) objP12).getValue(), b33Var, Integer.valueOf(i6)), bh9Var4, b33Var, i7);
        b91 b91Var9 = (b91) oe9Var.g();
        b33Var.b0(-489786278);
        long j13 = b91Var9.O;
        b33Var.t();
        h91 h91VarF5 = p81.f(j13);
        boolean zG5 = b33Var.g(h91VarF5);
        Object objP13 = b33Var.P();
        if (zG5 || objP13 == zh0Var) {
            objP13 = u06.i(jkVar, new kk(h91VarF5, (byte) 2), b33Var);
        }
        bh9 bh9Var5 = (bh9) objP13;
        if (oe9Var.h()) {
            objL5 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z13 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL5 = b33Var.P();
            if (z13 || objL5 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC5 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC5);
                    objL5 = objC5;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(-489786278);
        long j14 = ((b91) objL5).O;
        b33Var.t();
        p81 p81VarA9 = p81.a(j14);
        boolean z14 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP14 = b33Var.P();
        if (z14 || objP14 == zh0Var) {
            objP14 = o98.b(new c91(oe9Var, (byte) 9));
            b33Var.k0(objP14);
        }
        b91 b91Var10 = (b91) ((pj8) objP14).getValue();
        b33Var.b0(-489786278);
        long j15 = b91Var10.O;
        b33Var.t();
        p81 p81VarA10 = p81.a(j15);
        boolean z15 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP15 = b33Var.P();
        if (z15 || objP15 == zh0Var) {
            objP15 = o98.b(new yx0(oe9Var, (byte) 16));
            b33Var.k0(objP15);
        }
        le9 le9VarL5 = kl8.l(oe9Var, p81VarA9, p81VarA10, (hq2) x13Var.d(((pj8) objP15).getValue(), b33Var, Integer.valueOf(i6)), bh9Var5, b33Var, i7);
        b91 b91Var11 = (b91) oe9Var.g();
        b33Var.b0(-1968230986);
        long j16 = b91Var11.P;
        b33Var.t();
        h91 h91VarF6 = p81.f(j16);
        boolean zG6 = b33Var.g(h91VarF6);
        Object objP16 = b33Var.P();
        if (zG6 || objP16 == zh0Var) {
            objP16 = u06.i(jkVar, new kk(h91VarF6, (byte) 2), b33Var);
        }
        bh9 bh9Var6 = (bh9) objP16;
        if (oe9Var.h()) {
            objL6 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z16 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL6 = b33Var.P();
            if (z16 || objL6 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC6 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC6);
                    objL6 = objC6;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(-1968230986);
        long j17 = ((b91) objL6).P;
        b33Var.t();
        p81 p81VarA11 = p81.a(j17);
        boolean z17 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP17 = b33Var.P();
        if (z17 || objP17 == zh0Var) {
            objP17 = o98.b(new yx0(oe9Var, (byte) 17));
            b33Var.k0(objP17);
        }
        b91 b91Var12 = (b91) ((pj8) objP17).getValue();
        b33Var.b0(-1968230986);
        long j18 = b91Var12.P;
        b33Var.t();
        p81 p81VarA12 = p81.a(j18);
        boolean z18 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP18 = b33Var.P();
        if (z18 || objP18 == zh0Var) {
            objP18 = o98.b(new yx0(oe9Var, (byte) 18));
            b33Var.k0(objP18);
        }
        le9 le9VarL6 = kl8.l(oe9Var, p81VarA11, p81VarA12, (hq2) x13Var.d(((pj8) objP18).getValue(), b33Var, Integer.valueOf(i6)), bh9Var6, b33Var, i7);
        b91 b91Var13 = (b91) oe9Var.g();
        b33Var.b0(-566567719);
        long j19 = b91Var13.Q;
        b33Var.t();
        h91 h91VarF7 = p81.f(j19);
        boolean zG7 = b33Var.g(h91VarF7);
        Object objP19 = b33Var.P();
        if (zG7 || objP19 == zh0Var) {
            objP19 = u06.i(jkVar, new kk(h91VarF7, (byte) 2), b33Var);
        }
        bh9 bh9Var7 = (bh9) objP19;
        if (oe9Var.h()) {
            objL7 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z19 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL7 = b33Var.P();
            if (z19 || objL7 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC7 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC7);
                    objL7 = objC7;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(-566567719);
        long j20 = ((b91) objL7).Q;
        b33Var.t();
        p81 p81VarA13 = p81.a(j20);
        boolean z20 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP20 = b33Var.P();
        if (z20 || objP20 == zh0Var) {
            objP20 = o98.b(new yx0(oe9Var, (byte) 19));
            b33Var.k0(objP20);
        }
        b91 b91Var14 = (b91) ((pj8) objP20).getValue();
        b33Var.b0(-566567719);
        long j21 = b91Var14.Q;
        b33Var.t();
        p81 p81VarA14 = p81.a(j21);
        boolean z21 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP21 = b33Var.P();
        if (z21 || objP21 == zh0Var) {
            objP21 = o98.b(new yx0(oe9Var, (byte) 20));
            b33Var.k0(objP21);
        }
        le9 le9VarL7 = kl8.l(oe9Var, p81VarA13, p81VarA14, (hq2) x13Var.d(((pj8) objP21).getValue(), b33Var, Integer.valueOf(i6)), bh9Var7, b33Var, i7);
        b91 b91Var15 = (b91) oe9Var.g();
        b33Var.b0(1193412116);
        long j22 = b91Var15.R;
        b33Var.t();
        h91 h91VarF8 = p81.f(j22);
        boolean zG8 = b33Var.g(h91VarF8);
        Object objP22 = b33Var.P();
        if (zG8 || objP22 == zh0Var) {
            objP22 = u06.i(jkVar, new kk(h91VarF8, (byte) 2), b33Var);
        }
        bh9 bh9Var8 = (bh9) objP22;
        if (oe9Var.h()) {
            objL8 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z22 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL8 = b33Var.P();
            if (z22 || objL8 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC8 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC8);
                    objL8 = objC8;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(1193412116);
        long j23 = ((b91) objL8).R;
        b33Var.t();
        p81 p81VarA15 = p81.a(j23);
        boolean z23 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP23 = b33Var.P();
        if (z23 || objP23 == zh0Var) {
            objP23 = o98.b(new yx0(oe9Var, (byte) 21));
            b33Var.k0(objP23);
        }
        b91 b91Var16 = (b91) ((pj8) objP23).getValue();
        b33Var.b0(1193412116);
        long j24 = b91Var16.R;
        b33Var.t();
        p81 p81VarA16 = p81.a(j24);
        boolean z24 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP24 = b33Var.P();
        if (z24 || objP24 == zh0Var) {
            objP24 = o98.b(new yx0(oe9Var, (byte) 22));
            b33Var.k0(objP24);
        }
        le9 le9VarL8 = kl8.l(oe9Var, p81VarA15, p81VarA16, (hq2) x13Var.d(((pj8) objP24).getValue(), b33Var, Integer.valueOf(i6)), bh9Var8, b33Var, i7);
        b91 b91Var17 = (b91) oe9Var.g();
        b33Var.b0(426203248);
        long j25 = b91Var17.S;
        b33Var.t();
        h91 h91VarF9 = p81.f(j25);
        boolean zG9 = b33Var.g(h91VarF9);
        Object objP25 = b33Var.P();
        if (zG9 || objP25 == zh0Var) {
            objP25 = u06.i(jkVar, new kk(h91VarF9, (byte) 2), b33Var);
        }
        bh9 bh9Var9 = (bh9) objP25;
        if (oe9Var.h()) {
            objL9 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z25 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL9 = b33Var.P();
            if (z25 || objL9 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC9 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC9);
                    objL9 = objC9;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(426203248);
        long j26 = ((b91) objL9).S;
        b33Var.t();
        p81 p81VarA17 = p81.a(j26);
        boolean z26 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP26 = b33Var.P();
        if (z26 || objP26 == zh0Var) {
            objP26 = o98.b(new yx0(oe9Var, (byte) 23));
            b33Var.k0(objP26);
        }
        b91 b91Var18 = (b91) ((pj8) objP26).getValue();
        b33Var.b0(426203248);
        long j27 = b91Var18.S;
        b33Var.t();
        p81 p81VarA18 = p81.a(j27);
        boolean z27 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP27 = b33Var.P();
        if (z27 || objP27 == zh0Var) {
            objP27 = o98.b(new yx0(oe9Var, (byte) 24));
            b33Var.k0(objP27);
        }
        le9 le9VarL9 = kl8.l(oe9Var, p81VarA17, p81VarA18, (hq2) x13Var.d(((pj8) objP27).getValue(), b33Var, Integer.valueOf(i6)), bh9Var9, b33Var, i7);
        b91 b91Var19 = (b91) oe9Var.g();
        b33Var.b0(348506592);
        long j28 = b91Var19.T;
        b33Var.t();
        h91 h91VarF10 = p81.f(j28);
        boolean zG10 = b33Var.g(h91VarF10);
        Object objP28 = b33Var.P();
        if (zG10 || objP28 == zh0Var) {
            objP28 = u06.i(jkVar, new kk(h91VarF10, (byte) 2), b33Var);
        }
        bh9 bh9Var10 = (bh9) objP28;
        if (oe9Var.h()) {
            objL10 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z28 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL10 = b33Var.P();
            if (z28 || objL10 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC10 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC10);
                    objL10 = objC10;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(348506592);
        long j29 = ((b91) objL10).T;
        b33Var.t();
        p81 p81VarA19 = p81.a(j29);
        boolean z29 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP29 = b33Var.P();
        if (z29 || objP29 == zh0Var) {
            objP29 = o98.b(new yx0(oe9Var, (byte) 25));
            b33Var.k0(objP29);
        }
        b91 b91Var20 = (b91) ((pj8) objP29).getValue();
        b33Var.b0(348506592);
        long j30 = b91Var20.T;
        b33Var.t();
        p81 p81VarA20 = p81.a(j30);
        boolean z30 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP30 = b33Var.P();
        if (z30 || objP30 == zh0Var) {
            objP30 = o98.b(new yx0(oe9Var, (byte) 27));
            b33Var.k0(objP30);
        }
        le9 le9VarL10 = kl8.l(oe9Var, p81VarA19, p81VarA20, (hq2) x13Var.d(((pj8) objP30).getValue(), b33Var, Integer.valueOf(i6)), bh9Var10, b33Var, i7);
        b91 b91Var21 = (b91) oe9Var.g();
        b33Var.b0(-2070125551);
        long j31 = b91Var21.U;
        b33Var.t();
        h91 h91VarF11 = p81.f(j31);
        boolean zG11 = b33Var.g(h91VarF11);
        Object objP31 = b33Var.P();
        if (zG11 || objP31 == zh0Var) {
            objP31 = u06.i(jkVar, new kk(h91VarF11, (byte) 2), b33Var);
        }
        bh9 bh9Var11 = (bh9) objP31;
        if (oe9Var.h()) {
            objL11 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z31 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL11 = b33Var.P();
            if (z31 || objL11 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC11 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC11);
                    objL11 = objC11;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(-2070125551);
        long j32 = ((b91) objL11).U;
        b33Var.t();
        p81 p81VarA21 = p81.a(j32);
        boolean z32 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP32 = b33Var.P();
        if (z32 || objP32 == zh0Var) {
            objP32 = o98.b(new yx0(oe9Var, (byte) 28));
            b33Var.k0(objP32);
        }
        b91 b91Var22 = (b91) ((pj8) objP32).getValue();
        b33Var.b0(-2070125551);
        long j33 = b91Var22.U;
        b33Var.t();
        p81 p81VarA22 = p81.a(j33);
        boolean z33 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP33 = b33Var.P();
        if (z33 || objP33 == zh0Var) {
            objP33 = o98.b(new yx0(oe9Var, (byte) 29));
            b33Var.k0(objP33);
        }
        le9 le9VarL11 = kl8.l(oe9Var, p81VarA21, p81VarA22, (hq2) x13Var.d(((pj8) objP33).getValue(), b33Var, Integer.valueOf(i6)), bh9Var11, b33Var, i7);
        b91 b91Var23 = (b91) oe9Var.g();
        b33Var.b0(1502375900);
        long j34 = b91Var23.V;
        b33Var.t();
        h91 h91VarF12 = p81.f(j34);
        boolean zG12 = b33Var.g(h91VarF12);
        Object objP34 = b33Var.P();
        if (zG12 || objP34 == zh0Var) {
            objP34 = u06.i(jkVar, new kk(h91VarF12, (byte) 2), b33Var);
        }
        bh9 bh9Var12 = (bh9) objP34;
        if (oe9Var.h()) {
            objL12 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z34 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL12 = b33Var.P();
            if (z34 || objL12 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC12 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC12);
                    objL12 = objC12;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(1502375900);
        long j35 = ((b91) objL12).V;
        b33Var.t();
        p81 p81VarA23 = p81.a(j35);
        boolean z35 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP35 = b33Var.P();
        if (z35 || objP35 == zh0Var) {
            objB = o98.b(new c91(oe9Var, (byte) 0));
            b33Var.k0(objB);
        } else {
            objB = objP35;
        }
        b91 b91Var24 = (b91) ((pj8) objB).getValue();
        b33Var.b0(1502375900);
        long j36 = b91Var24.V;
        b33Var.t();
        p81 p81VarA24 = p81.a(j36);
        boolean z36 = (i5 > 4 && b33Var.g(oe9Var)) || (6 & i3) == 4;
        Object objP36 = b33Var.P();
        if (z36 || objP36 == zh0Var) {
            objP36 = o98.b(new c91(oe9Var, (byte) 1));
            b33Var.k0(objP36);
        }
        return r55.Z(p81.a(c(le9VarL)), p81.a(k(le9VarL2)), p81.a(l(le9VarL3)), p81.a(m(le9VarL4)), p81.a(n(le9VarL5)), p81.a(d(le9VarL6)), p81.a(e(le9VarL7)), p81.a(f(le9VarL8)), p81.a(g(le9VarL9)), p81.a(h(le9VarL10)), p81.a(i(le9VarL11)), p81.a(j(kl8.l(oe9Var, p81VarA23, p81VarA24, (hq2) x13Var.d(((pj8) objP36).getValue(), b33Var, Integer.valueOf(i6)), bh9Var12, b33Var, i7))));
    }

    public static final long c(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long d(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long e(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long f(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long g(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long h(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long i(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long j(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long k(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long l(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long m(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long n(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final List o(oe9 oe9Var, x13 x13Var, lf1 lf1Var, int i) {
        Object objL;
        Object objL2;
        Object objL3;
        Object objL4;
        Object objL5;
        Object objL6;
        Object objB;
        boolean z;
        Object objL7;
        Object objB2;
        Object objL8;
        Object objL9;
        Object objL10;
        Object objL11;
        Object objL12;
        z88 z88VarC;
        h13 h13VarE;
        z88 z88VarG;
        jk jkVar = jk.Z;
        int i2 = (i & 14) | 384 | (i & 112);
        b91 b91Var = (b91) oe9Var.g();
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(1645312066);
        long j = b91Var.p;
        b33Var.t();
        h91 h91VarF = p81.f(j);
        boolean zG = b33Var.g(h91VarF);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = u06.i(jkVar, new kk(h91VarF, (byte) 2), b33Var);
        }
        bh9 bh9Var = (bh9) objP;
        int i3 = ((i2 << 3) & 896) | (i2 & 14) | 3072;
        if (oe9Var.h()) {
            objL = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z2 = (((i3 & 14) ^ 6) > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL = b33Var.P();
            if (z2 || objL == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC);
                    objL = objC;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(1645312066);
        long j2 = ((b91) objL).p;
        b33Var.t();
        p81 p81VarA = p81.a(j2);
        int i4 = i3 & 14;
        int i5 = i4 ^ 6;
        boolean z3 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP2 = b33Var.P();
        if (z3 || objP2 == zh0Var) {
            objP2 = o98.b(new d91(oe9Var, (byte) 8));
            b33Var.k0(objP2);
        }
        b91 b91Var2 = (b91) ((pj8) objP2).getValue();
        b33Var.b0(1645312066);
        long j3 = b91Var2.p;
        b33Var.t();
        p81 p81VarA2 = p81.a(j3);
        boolean z4 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP3 = b33Var.P();
        if (z4 || objP3 == zh0Var) {
            objP3 = o98.b(new d91(oe9Var, (byte) 14));
            b33Var.k0(objP3);
        }
        Object value = ((pj8) objP3).getValue();
        int i6 = (i3 >> 3) & 112;
        int i7 = i4 | 196608;
        le9 le9VarL = kl8.l(oe9Var, p81VarA, p81VarA2, (hq2) x13Var.d(value, b33Var, Integer.valueOf(i6)), bh9Var, b33Var, i7);
        b91 b91Var3 = (b91) oe9Var.g();
        b33Var.b0(102202467);
        long j4 = b91Var3.q;
        b33Var.t();
        h91 h91VarF2 = p81.f(j4);
        boolean zG2 = b33Var.g(h91VarF2);
        Object objP4 = b33Var.P();
        if (zG2 || objP4 == zh0Var) {
            objP4 = u06.i(jkVar, new kk(h91VarF2, (byte) 2), b33Var);
        }
        bh9 bh9Var2 = (bh9) objP4;
        if (oe9Var.h()) {
            objL2 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z5 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL2 = b33Var.P();
            if (z5 || objL2 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC2 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC2);
                    objL2 = objC2;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(102202467);
        long j5 = ((b91) objL2).q;
        b33Var.t();
        p81 p81VarA3 = p81.a(j5);
        boolean z6 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP5 = b33Var.P();
        if (z6 || objP5 == zh0Var) {
            objP5 = o98.b(new d91(oe9Var, (byte) 15));
            b33Var.k0(objP5);
        }
        b91 b91Var4 = (b91) ((pj8) objP5).getValue();
        b33Var.b0(102202467);
        long j6 = b91Var4.q;
        b33Var.t();
        p81 p81VarA4 = p81.a(j6);
        boolean z7 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP6 = b33Var.P();
        if (z7 || objP6 == zh0Var) {
            objP6 = o98.b(new d91(oe9Var, (byte) 16));
            b33Var.k0(objP6);
        }
        le9 le9VarL2 = kl8.l(oe9Var, p81VarA3, p81VarA4, (hq2) x13Var.d(((pj8) objP6).getValue(), b33Var, Integer.valueOf(i6)), bh9Var2, b33Var, i7);
        b91 b91Var5 = (b91) oe9Var.g();
        b33Var.b0(-835141639);
        long j7 = b91Var5.r;
        b33Var.t();
        h91 h91VarF3 = p81.f(j7);
        boolean zG3 = b33Var.g(h91VarF3);
        Object objP7 = b33Var.P();
        if (zG3 || objP7 == zh0Var) {
            objP7 = u06.i(jkVar, new kk(h91VarF3, (byte) 2), b33Var);
        }
        bh9 bh9Var3 = (bh9) objP7;
        if (oe9Var.h()) {
            objL3 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z8 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL3 = b33Var.P();
            if (z8 || objL3 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC3 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC3);
                    objL3 = objC3;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(-835141639);
        long j8 = ((b91) objL3).r;
        b33Var.t();
        p81 p81VarA5 = p81.a(j8);
        boolean z9 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP8 = b33Var.P();
        if (z9 || objP8 == zh0Var) {
            objP8 = o98.b(new d91(oe9Var, (byte) 17));
            b33Var.k0(objP8);
        }
        b91 b91Var6 = (b91) ((pj8) objP8).getValue();
        b33Var.b0(-835141639);
        long j9 = b91Var6.r;
        b33Var.t();
        p81 p81VarA6 = p81.a(j9);
        boolean z10 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP9 = b33Var.P();
        if (z10 || objP9 == zh0Var) {
            objP9 = o98.b(new d91(oe9Var, (byte) 18));
            b33Var.k0(objP9);
        }
        le9 le9VarL3 = kl8.l(oe9Var, p81VarA5, p81VarA6, (hq2) x13Var.d(((pj8) objP9).getValue(), b33Var, Integer.valueOf(i6)), bh9Var3, b33Var, i7);
        b91 b91Var7 = (b91) oe9Var.g();
        b33Var.b0(-1607662408);
        long j10 = b91Var7.s;
        b33Var.t();
        h91 h91VarF4 = p81.f(j10);
        boolean zG4 = b33Var.g(h91VarF4);
        Object objP10 = b33Var.P();
        if (zG4 || objP10 == zh0Var) {
            objP10 = u06.i(jkVar, new kk(h91VarF4, (byte) 2), b33Var);
        }
        bh9 bh9Var4 = (bh9) objP10;
        if (oe9Var.h()) {
            objL4 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z11 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL4 = b33Var.P();
            if (z11 || objL4 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC4 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC4);
                    objL4 = objC4;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(-1607662408);
        long j11 = ((b91) objL4).s;
        b33Var.t();
        p81 p81VarA7 = p81.a(j11);
        boolean z12 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP11 = b33Var.P();
        if (z12 || objP11 == zh0Var) {
            objP11 = o98.b(new d91(oe9Var, (byte) 19));
            b33Var.k0(objP11);
        }
        b91 b91Var8 = (b91) ((pj8) objP11).getValue();
        b33Var.b0(-1607662408);
        long j12 = b91Var8.s;
        b33Var.t();
        p81 p81VarA8 = p81.a(j12);
        boolean z13 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP12 = b33Var.P();
        if (z13 || objP12 == zh0Var) {
            objP12 = o98.b(new d91(oe9Var, (byte) 20));
            b33Var.k0(objP12);
        }
        le9 le9VarL4 = kl8.l(oe9Var, p81VarA7, p81VarA8, (hq2) x13Var.d(((pj8) objP12).getValue(), b33Var, Integer.valueOf(i6)), bh9Var4, b33Var, i7);
        b91 b91Var9 = (b91) oe9Var.g();
        b33Var.b0(561656925);
        long j13 = b91Var9.t;
        b33Var.t();
        h91 h91VarF5 = p81.f(j13);
        boolean zG5 = b33Var.g(h91VarF5);
        Object objP13 = b33Var.P();
        if (zG5 || objP13 == zh0Var) {
            objP13 = u06.i(jkVar, new kk(h91VarF5, (byte) 2), b33Var);
        }
        bh9 bh9Var5 = (bh9) objP13;
        if (oe9Var.h()) {
            objL5 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z14 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL5 = b33Var.P();
            if (z14 || objL5 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC5 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC5);
                    objL5 = objC5;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(561656925);
        long j14 = ((b91) objL5).t;
        b33Var.t();
        p81 p81VarA9 = p81.a(j14);
        boolean z15 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP14 = b33Var.P();
        if (z15 || objP14 == zh0Var) {
            objP14 = o98.b(new d91(oe9Var, (byte) 21));
            b33Var.k0(objP14);
        }
        b91 b91Var10 = (b91) ((pj8) objP14).getValue();
        b33Var.b0(561656925);
        long j15 = b91Var10.t;
        b33Var.t();
        p81 p81VarA10 = p81.a(j15);
        boolean z16 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP15 = b33Var.P();
        if (z16 || objP15 == zh0Var) {
            objP15 = o98.b(new c91(oe9Var, (byte) 28));
            b33Var.k0(objP15);
        }
        le9 le9VarL5 = kl8.l(oe9Var, p81VarA9, p81VarA10, (hq2) x13Var.d(((pj8) objP15).getValue(), b33Var, Integer.valueOf(i6)), bh9Var5, b33Var, i7);
        b91 b91Var11 = (b91) oe9Var.g();
        b33Var.b0(1343000860);
        long j16 = b91Var11.D;
        b33Var.t();
        h91 h91VarF6 = p81.f(j16);
        boolean zG6 = b33Var.g(h91VarF6);
        Object objP16 = b33Var.P();
        if (zG6 || objP16 == zh0Var) {
            objP16 = u06.i(jkVar, new kk(h91VarF6, (byte) 2), b33Var);
        }
        bh9 bh9Var6 = (bh9) objP16;
        if (oe9Var.h()) {
            objL6 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z17 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
            objL6 = b33Var.P();
            if (z17 || objL6 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC6 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC6);
                    objL6 = objC6;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(1343000860);
        long j17 = ((b91) objL6).D;
        b33Var.t();
        p81 p81VarA11 = p81.a(j17);
        boolean z18 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP17 = b33Var.P();
        if (z18 || objP17 == zh0Var) {
            objP17 = o98.b(new c91(oe9Var, (byte) 29));
            b33Var.k0(objP17);
        }
        b91 b91Var12 = (b91) ((pj8) objP17).getValue();
        b33Var.b0(1343000860);
        long j18 = b91Var12.D;
        b33Var.t();
        p81 p81VarA12 = p81.a(j18);
        boolean z19 = (i5 > 4 && b33Var.g(oe9Var)) || (i3 & 6) == 4;
        Object objP18 = b33Var.P();
        if (z19 || objP18 == zh0Var) {
            objB = o98.b(new d91(oe9Var, (byte) 0));
            b33Var.k0(objB);
        } else {
            objB = objP18;
        }
        le9 le9VarL6 = kl8.l(oe9Var, p81VarA11, p81VarA12, (hq2) x13Var.d(((pj8) objB).getValue(), b33Var, Integer.valueOf(i6)), bh9Var6, b33Var, i7);
        b91 b91Var13 = (b91) oe9Var.g();
        b33Var.b0(-495778564);
        long j19 = b91Var13.E;
        b33Var.t();
        h91 h91VarF7 = p81.f(j19);
        boolean zG7 = b33Var.g(h91VarF7);
        Object objP19 = b33Var.P();
        if (zG7 || objP19 == zh0Var) {
            z = false;
            objP19 = u06.i(jkVar, new kk(h91VarF7, (byte) 2), b33Var);
        } else {
            z = false;
        }
        bh9 bh9Var7 = (bh9) objP19;
        if (oe9Var.h()) {
            objL7 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z20 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
            objL7 = b33Var.P();
            if (z20 || objL7 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC7 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC7);
                    objL7 = objC7;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(-495778564);
        long j20 = ((b91) objL7).E;
        b33Var.t();
        p81 p81VarA13 = p81.a(j20);
        boolean z21 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
        Object objP20 = b33Var.P();
        if (z21 || objP20 == zh0Var) {
            objB2 = o98.b(new d91(oe9Var, (byte) 1));
            b33Var.k0(objB2);
        } else {
            objB2 = objP20;
        }
        b91 b91Var14 = (b91) ((pj8) objB2).getValue();
        b33Var.b0(-495778564);
        long j21 = b91Var14.E;
        b33Var.t();
        p81 p81VarA14 = p81.a(j21);
        boolean z22 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
        Object objP21 = b33Var.P();
        if (z22 || objP21 == zh0Var) {
            objP21 = o98.b(new d91(oe9Var, (byte) 2));
            b33Var.k0(objP21);
        }
        boolean z23 = true;
        le9 le9VarL7 = kl8.l(oe9Var, p81VarA13, p81VarA14, (hq2) x13Var.d(((pj8) objP21).getValue(), b33Var, Integer.valueOf(i6)), bh9Var7, b33Var, i7);
        b91 b91Var15 = (b91) oe9Var.g();
        b33Var.b0(213451701);
        long j22 = b91Var15.F;
        b33Var.t();
        h91 h91VarF8 = p81.f(j22);
        boolean zG8 = b33Var.g(h91VarF8);
        Object objP22 = b33Var.P();
        if (zG8 || objP22 == zh0Var) {
            objP22 = u06.i(jkVar, new kk(h91VarF8, (byte) 2), b33Var);
        }
        bh9 bh9Var8 = (bh9) objP22;
        if (oe9Var.h()) {
            objL8 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z24 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
            objL8 = b33Var.P();
            if (z24 || objL8 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC8 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC8);
                    objL8 = objC8;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(213451701);
        long j23 = ((b91) objL8).F;
        b33Var.t();
        p81 p81VarA15 = p81.a(j23);
        boolean z25 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
        Object objP23 = b33Var.P();
        if (z25 || objP23 == zh0Var) {
            objP23 = o98.b(new d91(oe9Var, (byte) 3));
            b33Var.k0(objP23);
        }
        b91 b91Var16 = (b91) ((pj8) objP23).getValue();
        b33Var.b0(213451701);
        long j24 = b91Var16.F;
        b33Var.t();
        p81 p81VarA16 = p81.a(j24);
        boolean z26 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
        Object objP24 = b33Var.P();
        if (z26 || objP24 == zh0Var) {
            objP24 = o98.b(new d91(oe9Var, (byte) 4));
            b33Var.k0(objP24);
        }
        le9 le9VarL8 = kl8.l(oe9Var, p81VarA15, p81VarA16, (hq2) x13Var.d(((pj8) objP24).getValue(), b33Var, Integer.valueOf(i6)), bh9Var8, b33Var, i7);
        b91 b91Var17 = (b91) oe9Var.g();
        b33Var.b0(-1129354377);
        long j25 = b91Var17.G;
        b33Var.t();
        h91 h91VarF9 = p81.f(j25);
        boolean zG9 = b33Var.g(h91VarF9);
        Object objP25 = b33Var.P();
        if (zG9 || objP25 == zh0Var) {
            objP25 = u06.i(jkVar, new kk(h91VarF9, (byte) 2), b33Var);
        }
        bh9 bh9Var9 = (bh9) objP25;
        if (oe9Var.h()) {
            objL9 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z27 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
            objL9 = b33Var.P();
            if (z27 || objL9 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC9 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC9);
                    objL9 = objC9;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(-1129354377);
        long j26 = ((b91) objL9).G;
        b33Var.t();
        p81 p81VarA17 = p81.a(j26);
        boolean z28 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
        Object objP26 = b33Var.P();
        if (z28 || objP26 == zh0Var) {
            objP26 = o98.b(new d91(oe9Var, (byte) 5));
            b33Var.k0(objP26);
        }
        b91 b91Var18 = (b91) ((pj8) objP26).getValue();
        b33Var.b0(-1129354377);
        long j27 = b91Var18.G;
        b33Var.t();
        p81 p81VarA18 = p81.a(j27);
        boolean z29 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
        Object objP27 = b33Var.P();
        if (z29 || objP27 == zh0Var) {
            objP27 = o98.b(new d91(oe9Var, (byte) 6));
            b33Var.k0(objP27);
        }
        le9 le9VarL9 = kl8.l(oe9Var, p81VarA17, p81VarA18, (hq2) x13Var.d(((pj8) objP27).getValue(), b33Var, Integer.valueOf(i6)), bh9Var9, b33Var, i7);
        b91 b91Var19 = (b91) oe9Var.g();
        b33Var.b0(468788165);
        long j28 = b91Var19.H;
        b33Var.t();
        h91 h91VarF10 = p81.f(j28);
        boolean zG10 = b33Var.g(h91VarF10);
        Object objP28 = b33Var.P();
        if (zG10 || objP28 == zh0Var) {
            objP28 = u06.i(jkVar, new kk(h91VarF10, (byte) 2), b33Var);
        }
        bh9 bh9Var10 = (bh9) objP28;
        if (oe9Var.h()) {
            objL10 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z30 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
            objL10 = b33Var.P();
            if (z30 || objL10 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC10 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC10);
                    objL10 = objC10;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(468788165);
        long j29 = ((b91) objL10).H;
        b33Var.t();
        p81 p81VarA19 = p81.a(j29);
        boolean z31 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
        Object objP29 = b33Var.P();
        if (z31 || objP29 == zh0Var) {
            objP29 = o98.b(new d91(oe9Var, (byte) 7));
            b33Var.k0(objP29);
        }
        b91 b91Var20 = (b91) ((pj8) objP29).getValue();
        b33Var.b0(468788165);
        long j30 = b91Var20.H;
        b33Var.t();
        p81 p81VarA20 = p81.a(j30);
        boolean z32 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
        Object objP30 = b33Var.P();
        if (z32 || objP30 == zh0Var) {
            objP30 = o98.b(new d91(oe9Var, (byte) 9));
            b33Var.k0(objP30);
        }
        le9 le9VarL10 = kl8.l(oe9Var, p81VarA19, p81VarA20, (hq2) x13Var.d(((pj8) objP30).getValue(), b33Var, Integer.valueOf(i6)), bh9Var10, b33Var, i7);
        b91 b91Var21 = (b91) oe9Var.g();
        b33Var.b0(-1518988939);
        long j31 = b91Var21.I;
        b33Var.t();
        h91 h91VarF11 = p81.f(j31);
        boolean zG11 = b33Var.g(h91VarF11);
        Object objP31 = b33Var.P();
        if (zG11 || objP31 == zh0Var) {
            objP31 = u06.i(jkVar, new kk(h91VarF11, (byte) 2), b33Var);
        }
        bh9 bh9Var11 = (bh9) objP31;
        if (oe9Var.h()) {
            objL11 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z33 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
            objL11 = b33Var.P();
            if (z33 || objL11 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC11 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC11);
                    objL11 = objC11;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(-1518988939);
        long j32 = ((b91) objL11).I;
        b33Var.t();
        p81 p81VarA21 = p81.a(j32);
        boolean z34 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
        Object objP32 = b33Var.P();
        if (z34 || objP32 == zh0Var) {
            objP32 = o98.b(new d91(oe9Var, (byte) 10));
            b33Var.k0(objP32);
        }
        b91 b91Var22 = (b91) ((pj8) objP32).getValue();
        b33Var.b0(-1518988939);
        long j33 = b91Var22.I;
        b33Var.t();
        p81 p81VarA22 = p81.a(j33);
        boolean z35 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
        Object objP33 = b33Var.P();
        if (z35 || objP33 == zh0Var) {
            objP33 = o98.b(new d91(oe9Var, (byte) 11));
            b33Var.k0(objP33);
        }
        le9 le9VarL11 = kl8.l(oe9Var, p81VarA21, p81VarA22, (hq2) x13Var.d(((pj8) objP33).getValue(), b33Var, Integer.valueOf(i6)), bh9Var11, b33Var, i7);
        b91 b91Var23 = (b91) oe9Var.g();
        b33Var.b0(-2132814585);
        long j34 = b91Var23.J;
        b33Var.t();
        h91 h91VarF12 = p81.f(j34);
        boolean zG12 = b33Var.g(h91VarF12);
        Object objP34 = b33Var.P();
        if (zG12 || objP34 == zh0Var) {
            objP34 = u06.i(jkVar, new kk(h91VarF12, (byte) 2), b33Var);
        }
        bh9 bh9Var12 = (bh9) objP34;
        if (oe9Var.h()) {
            objL12 = fo0.l(b33Var, 1666827533, oe9Var);
        } else {
            b33Var.b0(1666573488);
            boolean z36 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
            objL12 = b33Var.P();
            if (z36 || objL12 == zh0Var) {
                z88VarC = ww6.c();
                h13VarE = z88VarC != null ? z88VarC.e() : null;
                z88VarG = ww6.g(z88VarC);
                try {
                    Object objC12 = oe9Var.c();
                    ww6.v(z88VarC, z88VarG, h13VarE);
                    b33Var.k0(objC12);
                    objL12 = objC12;
                } finally {
                }
            }
            b33Var.t();
        }
        b33Var.b0(-2132814585);
        long j35 = ((b91) objL12).J;
        b33Var.t();
        p81 p81VarA23 = p81.a(j35);
        boolean z37 = ((i5 <= 4 || !b33Var.g(oe9Var)) && (i3 & 6) != 4) ? z : true;
        Object objP35 = b33Var.P();
        if (z37 || objP35 == zh0Var) {
            objP35 = o98.b(new d91(oe9Var, (byte) 12));
            b33Var.k0(objP35);
        }
        b91 b91Var24 = (b91) ((pj8) objP35).getValue();
        b33Var.b0(-2132814585);
        long j36 = b91Var24.J;
        b33Var.t();
        p81 p81VarA24 = p81.a(j36);
        if ((i5 <= 4 || !b33Var.g(oe9Var)) && (6 & i3) != 4) {
            z23 = z;
        }
        Object objP36 = b33Var.P();
        if (z23 || objP36 == zh0Var) {
            objP36 = o98.b(new d91(oe9Var, (byte) 13));
            b33Var.k0(objP36);
        }
        return r55.Z(p81.a(p(le9VarL)), p81.a(x(le9VarL2)), p81.a(y(le9VarL3)), p81.a(z(le9VarL4)), p81.a(A(le9VarL5)), p81.a(q(le9VarL6)), p81.a(r(le9VarL7)), p81.a(s(le9VarL8)), p81.a(t(le9VarL9)), p81.a(u(le9VarL10)), p81.a(v(le9VarL11)), p81.a(w(kl8.l(oe9Var, p81VarA23, p81VarA24, (hq2) x13Var.d(((pj8) objP36).getValue(), b33Var, Integer.valueOf(i6)), bh9Var12, b33Var, i7))));
    }

    public static final long p(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long q(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long r(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long s(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long t(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long u(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long v(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long w(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long x(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long y(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }

    public static final long z(le9 le9Var) {
        return ((p81) le9Var.l0.getValue()).a;
    }
}

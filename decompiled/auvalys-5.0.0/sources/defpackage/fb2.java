package defpackage;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fb2 implements jd2 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public fb2(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new vc9[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override // defpackage.jd2
    public final void b(i86 i86Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (i86Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (i86Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (i86Var.a() == 0) {
                            z = false;
                        } else {
                            if (i86Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = i86Var.b;
                    int iA = i86Var.a();
                    for (vc9 vc9Var : (vc9[]) this.g) {
                        i86Var.N(i);
                        vc9Var.e(iA, i86Var);
                    }
                    this.e += iA;
                    break;
                }
                break;
            default:
                i86 i86Var2 = (i86) this.f;
                ((vc9) this.g).getClass();
                if (this.b) {
                    int iA2 = i86Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int iMin = Math.min(iA2, 10 - i2);
                        System.arraycopy(i86Var.a, i86Var.b, i86Var2.a, this.e, iMin);
                        if (this.e + iMin == 10) {
                            i86Var2.N(0);
                            if (73 != i86Var2.A() || 68 != i86Var2.A() || 51 != i86Var2.A()) {
                                r55.p0("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                break;
                            } else {
                                i86Var2.O(3);
                                this.d = i86Var2.z() + 10;
                            }
                        }
                    }
                    int iMin2 = Math.min(iA2, this.d - this.e);
                    ((vc9) this.g).e(iMin2, i86Var);
                    this.e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.jd2
    public final void d() {
        switch (this.a) {
            case 0:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
            default:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
        }
    }

    @Override // defpackage.jd2
    public final void e(boolean z) {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    w02.L(this.c != -9223372036854775807L);
                    for (vc9 vc9Var : (vc9[]) this.g) {
                        vc9Var.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ((vc9) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    w02.L(this.c != -9223372036854775807L);
                    ((vc9) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.jd2
    public final void f(int i, long j) {
        switch (this.a) {
            case 0:
                if ((i & 4) != 0) {
                    this.b = true;
                    this.c = j;
                    this.e = 0;
                    this.d = 2;
                    break;
                }
                break;
            default:
                if ((i & 4) != 0) {
                    this.b = true;
                    this.c = j;
                    this.d = 0;
                    this.e = 0;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.jd2
    public final void g(fn2 fn2Var, pg9 pg9Var) {
        switch (this.a) {
            case 0:
                vc9[] vc9VarArr = (vc9[]) this.g;
                for (int i = 0; i < vc9VarArr.length; i++) {
                    og9 og9Var = (og9) ((List) this.f).get(i);
                    pg9Var.a();
                    pg9Var.b();
                    vc9 vc9VarE = fn2Var.E(pg9Var.d, 3);
                    ix2 ix2Var = new ix2();
                    pg9Var.b();
                    ix2Var.a = pg9Var.e;
                    ix2Var.m = tj5.k("video/mp2t");
                    ix2Var.n = tj5.k("application/dvbsubs");
                    ix2Var.q = Collections.singletonList(og9Var.b);
                    ix2Var.d = og9Var.a;
                    fo0.v(ix2Var, vc9VarE);
                    vc9VarArr[i] = vc9VarE;
                }
                break;
            default:
                pg9Var.a();
                pg9Var.b();
                vc9 vc9VarE2 = fn2Var.E(pg9Var.d, 5);
                this.g = vc9VarE2;
                ix2 ix2Var2 = new ix2();
                pg9Var.b();
                ix2Var2.a = pg9Var.e;
                ix2Var2.m = tj5.k("video/mp2t");
                ix2Var2.n = tj5.k("application/id3");
                fo0.v(ix2Var2, vc9VarE2);
                break;
        }
    }

    public fb2() {
        this.a = (byte) 1;
        this.f = new i86(10);
        this.c = -9223372036854775807L;
    }
}

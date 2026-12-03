package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h21 implements be {
    public final /* synthetic */ byte X;
    public int Y;
    public int Z;
    public int h0;
    public Object i0;

    public h21(byte b) {
        this.X = b;
        switch (b) {
            case 2:
                this.h0 = 0;
                this.i0 = new ae[100];
                break;
            case 3:
            default:
                this.h0 = 7;
                this.i0 = new int[8];
                break;
            case 4:
                break;
        }
    }

    public void A(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 0) {
            do {
                ((vz6) ct3Var).add(Integer.valueOf(d71Var.v()));
                if (d71Var.d()) {
                    return;
                } else {
                    iZ = d71Var.z();
                }
            } while (iZ == this.Y);
            this.h0 = iZ;
            return;
        }
        if (i != 2) {
            throw cu3.b();
        }
        int iB = d71Var.b() + d71Var.A();
        do {
            ((vz6) ct3Var).add(Integer.valueOf(d71Var.v()));
        } while (d71Var.b() < iB);
        F(iB);
    }

    public void B(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 0) {
            do {
                ((vz6) ct3Var).add(Long.valueOf(d71Var.w()));
                if (d71Var.d()) {
                    return;
                } else {
                    iZ = d71Var.z();
                }
            } while (iZ == this.Y);
            this.h0 = iZ;
            return;
        }
        if (i != 2) {
            throw cu3.b();
        }
        int iB = d71Var.b() + d71Var.A();
        do {
            ((vz6) ct3Var).add(Long.valueOf(d71Var.w()));
        } while (d71Var.b() < iB);
        F(iB);
    }

    public void C(ct3 ct3Var, boolean z) throws bu3 {
        String strX;
        int iZ;
        d71 d71Var = (d71) this.i0;
        if ((this.Y & 7) != 2) {
            throw cu3.b();
        }
        do {
            if (z) {
                G(2);
                strX = d71Var.y();
            } else {
                G(2);
                strX = d71Var.x();
            }
            ((vz6) ct3Var).add(strX);
            if (d71Var.d()) {
                return;
            } else {
                iZ = d71Var.z();
            }
        } while (iZ == this.Y);
        this.h0 = iZ;
    }

    public void D(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 0) {
            do {
                ((vz6) ct3Var).add(Integer.valueOf(d71Var.A()));
                if (d71Var.d()) {
                    return;
                } else {
                    iZ = d71Var.z();
                }
            } while (iZ == this.Y);
            this.h0 = iZ;
            return;
        }
        if (i != 2) {
            throw cu3.b();
        }
        int iB = d71Var.b() + d71Var.A();
        do {
            ((vz6) ct3Var).add(Integer.valueOf(d71Var.A()));
        } while (d71Var.b() < iB);
        F(iB);
    }

    public void E(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 0) {
            do {
                ((vz6) ct3Var).add(Long.valueOf(d71Var.B()));
                if (d71Var.d()) {
                    return;
                } else {
                    iZ = d71Var.z();
                }
            } while (iZ == this.Y);
            this.h0 = iZ;
            return;
        }
        if (i != 2) {
            throw cu3.b();
        }
        int iB = d71Var.b() + d71Var.A();
        do {
            ((vz6) ct3Var).add(Long.valueOf(d71Var.B()));
        } while (d71Var.b() < iB);
        F(iB);
    }

    public void F(int i) throws cu3 {
        if (((d71) this.i0).b() != i) {
            throw cu3.e();
        }
    }

    public void G(int i) throws bu3 {
        if ((this.Y & 7) != i) {
            throw cu3.b();
        }
    }

    public synchronized void H(int i) {
        boolean z = i < this.Y;
        this.Y = i;
        if (z) {
            h();
        }
    }

    public boolean I() {
        int i;
        d71 d71Var = (d71) this.i0;
        if (d71Var.d() || (i = this.Y) == this.Z) {
            return false;
        }
        return d71Var.C(i);
    }

    @Override // defpackage.be
    public synchronized void a(ie0 ie0Var) {
        while (ie0Var != null) {
            ae[] aeVarArr = (ae[]) this.i0;
            int i = this.h0;
            this.h0 = i + 1;
            ae aeVar = (ae) ie0Var.Z;
            aeVar.getClass();
            aeVarArr[i] = aeVar;
            this.Z--;
            ie0Var = (ie0) ie0Var.h0;
            if (ie0Var == null || ((ae) ie0Var.Z) == null) {
                ie0Var = null;
            }
        }
    }

    public void b(int i) {
        int[] iArr = (int[]) this.i0;
        int i2 = this.Z;
        iArr[i2] = i;
        int i3 = this.h0 & (i2 + 1);
        this.Z = i3;
        int i4 = this.Y;
        if (i3 == i4) {
            int length = iArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            int[] iArr2 = new int[i6];
            System.arraycopy(iArr, i4, iArr2, 0, i5);
            System.arraycopy((int[]) this.i0, 0, iArr2, i5, this.Y);
            this.i0 = iArr2;
            this.Y = 0;
            this.Z = length;
            this.h0 = i6 - 1;
        }
    }

    @Override // defpackage.be
    public synchronized void c(ae aeVar) {
        ae[] aeVarArr = (ae[]) this.i0;
        int i = this.h0;
        this.h0 = i + 1;
        aeVarArr[i] = aeVar;
        this.Z--;
    }

    public q12 d() {
        w02.A(this.Z <= this.h0);
        return new q12(this);
    }

    public int e() {
        return this.h0 - this.Z;
    }

    public int f() {
        int iZ = this.h0;
        if (iZ != 0) {
            this.Y = iZ;
            this.h0 = 0;
        } else {
            iZ = ((d71) this.i0).z();
            this.Y = iZ;
        }
        if (iZ == 0 || iZ == this.Z) {
            return Integer.MAX_VALUE;
        }
        return iZ >>> 3;
    }

    @Override // defpackage.be
    public synchronized ae g() {
        ae aeVar;
        try {
            int i = this.Z + 1;
            this.Z = i;
            int i2 = this.h0;
            if (i2 > 0) {
                ae[] aeVarArr = (ae[]) this.i0;
                int i3 = i2 - 1;
                this.h0 = i3;
                aeVar = aeVarArr[i3];
                aeVar.getClass();
                ((ae[]) this.i0)[this.h0] = null;
            } else {
                ae aeVar2 = new ae(0, new byte[65536]);
                ae[] aeVarArr2 = (ae[]) this.i0;
                if (i > aeVarArr2.length) {
                    this.i0 = (ae[]) Arrays.copyOf(aeVarArr2, aeVarArr2.length * 2);
                }
                aeVar = aeVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return aeVar;
    }

    @Override // defpackage.be
    public synchronized void h() {
        int iMax = Math.max(0, ao9.e(this.Y, 65536) - this.Z);
        int i = this.h0;
        if (iMax >= i) {
            return;
        }
        Arrays.fill((ae[]) this.i0, iMax, i, (Object) null);
        this.h0 = iMax;
    }

    @Override // defpackage.be
    public int i() {
        return 65536;
    }

    public int j(int i) {
        return ((h26) this.i0).h[this.Z + i];
    }

    public Object k(int i) {
        return ((h26) this.i0).j[this.h0 + i];
    }

    public void l(Object obj, op7 op7Var, qm2 qm2Var) {
        int i = this.Z;
        this.Z = ((this.Y >>> 3) << 3) | 4;
        try {
            op7Var.h(obj, this, qm2Var);
            if (this.Y == this.Z) {
            } else {
                throw new cu3("Failed to parse the message.");
            }
        } finally {
            this.Z = i;
        }
    }

    public void m(Object obj, op7 op7Var, qm2 qm2Var) throws cu3 {
        d71 d71Var = (d71) this.i0;
        int iA = d71Var.A();
        if (d71Var.X >= 100) {
            throw new cu3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iJ = d71Var.j(iA);
        d71Var.X++;
        op7Var.h(obj, this, qm2Var);
        d71Var.a(0);
        d71Var.X--;
        d71Var.i(iJ);
    }

    public void n(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 0) {
            do {
                ((vz6) ct3Var).add(Boolean.valueOf(d71Var.k()));
                if (d71Var.d()) {
                    return;
                } else {
                    iZ = d71Var.z();
                }
            } while (iZ == this.Y);
            this.h0 = iZ;
            return;
        }
        if (i != 2) {
            throw cu3.b();
        }
        int iB = d71Var.b() + d71Var.A();
        do {
            ((vz6) ct3Var).add(Boolean.valueOf(d71Var.k()));
        } while (d71Var.b() < iB);
        F(iB);
    }

    public bi0 o() throws bu3 {
        G(2);
        return ((d71) this.i0).l();
    }

    public void p(ct3 ct3Var) throws bu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        if ((this.Y & 7) != 2) {
            throw cu3.b();
        }
        do {
            ((vz6) ct3Var).add(o());
            if (d71Var.d()) {
                return;
            } else {
                iZ = d71Var.z();
            }
        } while (iZ == this.Y);
        this.h0 = iZ;
    }

    public void q(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 1) {
            do {
                ((vz6) ct3Var).add(Double.valueOf(d71Var.m()));
                if (d71Var.d()) {
                    return;
                } else {
                    iZ = d71Var.z();
                }
            } while (iZ == this.Y);
            this.h0 = iZ;
            return;
        }
        if (i != 2) {
            throw cu3.b();
        }
        int iA = d71Var.A();
        if ((iA & 7) != 0) {
            throw new cu3("Failed to parse the message.");
        }
        int iB = d71Var.b() + iA;
        do {
            ((vz6) ct3Var).add(Double.valueOf(d71Var.m()));
        } while (d71Var.b() < iB);
    }

    public void r(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 0) {
            do {
                ((vz6) ct3Var).add(Integer.valueOf(d71Var.n()));
                if (d71Var.d()) {
                    return;
                } else {
                    iZ = d71Var.z();
                }
            } while (iZ == this.Y);
            this.h0 = iZ;
            return;
        }
        if (i != 2) {
            throw cu3.b();
        }
        int iB = d71Var.b() + d71Var.A();
        do {
            ((vz6) ct3Var).add(Integer.valueOf(d71Var.n()));
        } while (d71Var.b() < iB);
        F(iB);
    }

    public Object s(f1a f1aVar, Class cls, qm2 qm2Var) throws cu3 {
        d71 d71Var = (d71) this.i0;
        switch (f1aVar.ordinal()) {
            case 0:
                G(1);
                return Double.valueOf(d71Var.m());
            case 1:
                G(5);
                return Float.valueOf(d71Var.q());
            case 2:
                G(0);
                return Long.valueOf(d71Var.s());
            case 3:
                G(0);
                return Long.valueOf(d71Var.B());
            case 4:
                G(0);
                return Integer.valueOf(d71Var.r());
            case 5:
                G(1);
                return Long.valueOf(d71Var.p());
            case 6:
                G(5);
                return Integer.valueOf(d71Var.o());
            case 7:
                G(0);
                return Boolean.valueOf(d71Var.k());
            case 8:
                G(2);
                return d71Var.y();
            case 9:
            default:
                qi0.n("unsupported field type.");
                return null;
            case DictionaryEntry.BASE_FORM /* 10 */:
                G(2);
                op7 op7VarA = uz6.c.a(cls);
                l33 l33VarI = op7VarA.i();
                m(l33VarI, op7VarA, qm2Var);
                op7VarA.b(l33VarI);
                return l33VarI;
            case DictionaryEntry.READING /* 11 */:
                return o();
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                G(0);
                return Integer.valueOf(d71Var.A());
            case 13:
                G(0);
                return Integer.valueOf(d71Var.n());
            case 14:
                G(5);
                return Integer.valueOf(d71Var.t());
            case 15:
                G(1);
                return Long.valueOf(d71Var.u());
            case 16:
                G(0);
                return Integer.valueOf(d71Var.v());
            case 17:
                G(0);
                return Long.valueOf(d71Var.w());
        }
    }

    public void t(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 2) {
            int iA = d71Var.A();
            if ((iA & 3) != 0) {
                throw new cu3("Failed to parse the message.");
            }
            int iB = d71Var.b() + iA;
            do {
                ((vz6) ct3Var).add(Integer.valueOf(d71Var.o()));
            } while (d71Var.b() < iB);
            return;
        }
        if (i != 5) {
            throw cu3.b();
        }
        do {
            ((vz6) ct3Var).add(Integer.valueOf(d71Var.o()));
            if (d71Var.d()) {
                return;
            } else {
                iZ = d71Var.z();
            }
        } while (iZ == this.Y);
        this.h0 = iZ;
    }

    public String toString() {
        switch (this.X) {
            case 4:
                return "";
            default:
                return super.toString();
        }
    }

    public void u(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 1) {
            do {
                ((vz6) ct3Var).add(Long.valueOf(d71Var.p()));
                if (d71Var.d()) {
                    return;
                } else {
                    iZ = d71Var.z();
                }
            } while (iZ == this.Y);
            this.h0 = iZ;
            return;
        }
        if (i != 2) {
            throw cu3.b();
        }
        int iA = d71Var.A();
        if ((iA & 7) != 0) {
            throw new cu3("Failed to parse the message.");
        }
        int iB = d71Var.b() + iA;
        do {
            ((vz6) ct3Var).add(Long.valueOf(d71Var.p()));
        } while (d71Var.b() < iB);
    }

    public void v(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 2) {
            int iA = d71Var.A();
            if ((iA & 3) != 0) {
                throw new cu3("Failed to parse the message.");
            }
            int iB = d71Var.b() + iA;
            do {
                ((vz6) ct3Var).add(Float.valueOf(d71Var.q()));
            } while (d71Var.b() < iB);
            return;
        }
        if (i != 5) {
            throw cu3.b();
        }
        do {
            ((vz6) ct3Var).add(Float.valueOf(d71Var.q()));
            if (d71Var.d()) {
                return;
            } else {
                iZ = d71Var.z();
            }
        } while (iZ == this.Y);
        this.h0 = iZ;
    }

    public void w(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 0) {
            do {
                ((vz6) ct3Var).add(Integer.valueOf(d71Var.r()));
                if (d71Var.d()) {
                    return;
                } else {
                    iZ = d71Var.z();
                }
            } while (iZ == this.Y);
            this.h0 = iZ;
            return;
        }
        if (i != 2) {
            throw cu3.b();
        }
        int iB = d71Var.b() + d71Var.A();
        do {
            ((vz6) ct3Var).add(Integer.valueOf(d71Var.r()));
        } while (d71Var.b() < iB);
        F(iB);
    }

    public void x(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 0) {
            do {
                ((vz6) ct3Var).add(Long.valueOf(d71Var.s()));
                if (d71Var.d()) {
                    return;
                } else {
                    iZ = d71Var.z();
                }
            } while (iZ == this.Y);
            this.h0 = iZ;
            return;
        }
        if (i != 2) {
            throw cu3.b();
        }
        int iB = d71Var.b() + d71Var.A();
        do {
            ((vz6) ct3Var).add(Long.valueOf(d71Var.s()));
        } while (d71Var.b() < iB);
        F(iB);
    }

    public void y(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 2) {
            int iA = d71Var.A();
            if ((iA & 3) != 0) {
                throw new cu3("Failed to parse the message.");
            }
            int iB = d71Var.b() + iA;
            do {
                ((vz6) ct3Var).add(Integer.valueOf(d71Var.t()));
            } while (d71Var.b() < iB);
            return;
        }
        if (i != 5) {
            throw cu3.b();
        }
        do {
            ((vz6) ct3Var).add(Integer.valueOf(d71Var.t()));
            if (d71Var.d()) {
                return;
            } else {
                iZ = d71Var.z();
            }
        } while (iZ == this.Y);
        this.h0 = iZ;
    }

    public void z(ct3 ct3Var) throws cu3 {
        int iZ;
        d71 d71Var = (d71) this.i0;
        int i = this.Y & 7;
        if (i == 1) {
            do {
                ((vz6) ct3Var).add(Long.valueOf(d71Var.u()));
                if (d71Var.d()) {
                    return;
                } else {
                    iZ = d71Var.z();
                }
            } while (iZ == this.Y);
            this.h0 = iZ;
            return;
        }
        if (i != 2) {
            throw cu3.b();
        }
        int iA = d71Var.A();
        if ((iA & 7) != 0) {
            throw new cu3("Failed to parse the message.");
        }
        int iB = d71Var.b() + iA;
        do {
            ((vz6) ct3Var).add(Long.valueOf(d71Var.u()));
        } while (d71Var.b() < iB);
    }

    public h21(d71 d71Var) {
        this.X = (byte) 1;
        this.h0 = 0;
        Charset charset = dt3.a;
        this.i0 = d71Var;
        d71Var.Y = this;
    }

    public h21(int i) {
        this.X = (byte) 3;
        this.Y = i;
    }

    public h21(h26 h26Var) {
        this.X = (byte) 5;
        this.i0 = h26Var;
    }
}

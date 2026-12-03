package defpackage;

import android.media.AudioDeviceInfo;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hd2 implements o00 {
    public final uu1 a;
    public final uu1 b;
    public final db9 c;
    public final db9 d;
    public final yz e;
    public xd5 f;
    public xd5 g;
    public boolean h;
    public boolean i;
    public boolean j;
    public ByteBuffer k;
    public long l;
    public long m;
    public volatile boolean n;
    public volatile cs2 o;

    public hd2(uu1 uu1Var, ArrayList arrayList) {
        this.a = uu1Var;
        this.b = uu1Var;
        db9 db9Var = new db9((byte) 0);
        db9Var.j = true;
        this.c = db9Var;
        db9 db9Var2 = new db9((byte) 1);
        this.d = db9Var2;
        cm3 cm3VarJ = fm3.j();
        cm3VarJ.c(db9Var);
        cm3VarJ.d(arrayList);
        cm3VarJ.c(db9Var2);
        this.e = new yz(cm3VarJ.f());
    }

    @Override // defpackage.o00
    public final void A(wh6 wh6Var) {
        this.a.o = wh6Var;
    }

    @Override // defpackage.o00
    public final void B(x00 x00Var) throws IllegalStateException {
        this.a.B(x00Var);
    }

    @Override // defpackage.o00
    public final void C() throws IllegalStateException {
        this.a.C();
    }

    @Override // defpackage.o00
    public final xy D() {
        return this.a.D();
    }

    @Override // defpackage.o00
    public final void E(y50 y50Var) {
        this.a.E(y50Var);
    }

    @Override // defpackage.o00
    public final void F(int i) throws IllegalStateException {
        this.a.F(i);
    }

    @Override // defpackage.o00
    public final void G(boolean z) {
        this.a.G(z);
    }

    @Override // defpackage.o00
    public final void H(zw8 zw8Var) {
        this.a.t.f = zw8Var;
    }

    @Override // defpackage.o00
    public final void I(cj4 cj4Var) {
        this.a.p = cj4Var;
    }

    @Override // defpackage.o00
    public final void a() {
        this.a.a();
    }

    @Override // defpackage.o00
    public final void b(cg6 cg6Var) {
        this.a.b(cg6Var);
    }

    @Override // defpackage.o00
    public final boolean c() {
        if (this.h) {
            if (!this.j || !this.e.e()) {
                return false;
            }
            ByteBuffer byteBuffer = this.k;
            if (byteBuffer != null && byteBuffer.hasRemaining()) {
                return false;
            }
        }
        return this.b.c();
    }

    @Override // defpackage.o00
    public final cg6 d() {
        return this.a.z;
    }

    @Override // defpackage.o00
    public final void e() throws IllegalStateException {
        this.a.e();
    }

    @Override // defpackage.o00
    public final void f(float f) {
        this.a.f(f);
    }

    @Override // defpackage.o00
    public final void flush() throws IllegalStateException, k00 {
        this.k = null;
        this.j = false;
        this.i = false;
        this.b.flush();
        xd5 xd5Var = this.g;
        this.g = null;
        if (xd5Var != null) {
            g(xd5Var);
        } else if (this.h) {
            this.e.b(a00.b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(xd5 xd5Var) throws k00 {
        zz zzVarA;
        cs2 cs2Var = cs2.Y;
        this.f = xd5Var;
        this.j = false;
        this.i = false;
        this.k = null;
        jx2 jx2Var = (jx2) xd5Var.Y;
        if (!"audio/raw".equals(jx2Var.o) || !ao9.E(jx2Var.I)) {
            this.h = false;
            this.n = false;
            this.b.w(jx2Var, (int[]) xd5Var.Z);
            return;
        }
        cs2 cs2Var2 = k75.C ? cs2Var : k75.z == vk7.X ? cs2.X : null;
        if (cs2Var2 == null) {
            ix2 ix2VarA = jx2Var.a();
            ix2VarA.H = 4;
            if (this.b.r(new jx2(ix2VarA)) == 2) {
                cs2Var = cs2Var2;
            }
        }
        this.c.j = cs2Var == null;
        this.d.j = cs2Var != null;
        try {
            zzVarA = this.e.a(new zz(jx2Var));
        } catch (b00 e) {
            Log.w("AuvalysOutput", "effects cannot take " + jx2Var + "; it plays untouched", e);
            zzVarA = null;
        }
        if (zzVarA != null) {
            this.e.b(a00.b);
        }
        boolean z = zzVarA != null && this.e.f();
        this.h = z;
        if (z && zzVarA != null) {
            ix2 ix2VarA2 = jx2Var.a();
            ix2VarA2.H = zzVarA.c;
            ix2VarA2.G = zzVarA.a;
            ix2VarA2.F = zzVarA.b;
            jx2Var = new jx2(ix2VarA2);
        }
        this.n = jx2Var.I == 4;
        this.o = this.n ? null : cs2Var;
        this.b.w(jx2Var, (int[]) xd5Var.Z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001b, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h() {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i >= 64 || !i()) {
                break;
            }
            if (this.e.e()) {
                return true;
            }
            i = i2;
        }
    }

    public final boolean i() throws IllegalStateException, l00, n00 {
        ByteBuffer byteBufferD = this.k;
        if (byteBufferD == null || !byteBufferD.hasRemaining()) {
            byteBufferD = this.e.d();
            if (byteBufferD.hasRemaining()) {
                this.l = this.m;
            }
        }
        if (!byteBufferD.hasRemaining()) {
            this.k = null;
            return true;
        }
        this.k = byteBufferD;
        this.b.n(1, this.l, byteBufferD);
        if (byteBufferD.hasRemaining()) {
            return false;
        }
        this.k = null;
        return true;
    }

    @Override // defpackage.o00
    public final void j() throws IllegalStateException {
        this.a.j();
    }

    @Override // defpackage.o00
    public final boolean k(jx2 jx2Var) {
        jx2Var.getClass();
        return r(jx2Var) != 0;
    }

    @Override // defpackage.o00
    public final void l() throws IllegalStateException {
        if (this.h) {
            if (!i()) {
                return;
            }
            if (!this.j) {
                this.e.h();
                this.j = true;
            }
            if (!h()) {
                return;
            }
        }
        this.b.l();
    }

    @Override // defpackage.o00
    public final boolean m() {
        ByteBuffer byteBuffer;
        return this.b.m() || ((byteBuffer = this.k) != null && byteBuffer.hasRemaining());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0054 A[Catch: l00 -> 0x0014, TryCatch #0 {l00 -> 0x0014, blocks: (B:3:0x0005, B:5:0x0009, B:7:0x000d, B:11:0x0017, B:14:0x001f, B:16:0x0023, B:18:0x0027, B:20:0x002b, B:21:0x0032, B:24:0x003a, B:26:0x0044, B:28:0x004b, B:29:0x004e, B:31:0x0054, B:33:0x005a, B:36:0x006c, B:38:0x0072, B:42:0x0081), top: B:54:0x0005 }] */
    @Override // defpackage.o00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(int i, long j, ByteBuffer byteBuffer) throws IllegalStateException, k00, l00 {
        byteBuffer.getClass();
        try {
        } catch (l00 e) {
            if (!this.n || k75.C) {
                throw e;
            }
            Log.w("AuvalysOutput", "float output refused; 16-bit from now on", e);
            k75.C = true;
            xd5 xd5Var = this.f;
            if (xd5Var != null) {
                this.b.flush();
                g(xd5Var);
            }
        }
        if (this.g == null && !this.h) {
            return this.b.n(i, j, byteBuffer);
        }
        if (i()) {
            xd5 xd5Var2 = this.g;
            if (xd5Var2 != null) {
                if (this.h) {
                    if (!this.j) {
                        this.e.h();
                        this.j = true;
                    }
                    if (!h()) {
                    }
                }
                this.g = null;
                g(xd5Var2);
                if (!this.h) {
                    return this.b.n(i, j, byteBuffer);
                }
                this.m = j;
                int i2 = 0;
                while (byteBuffer.hasRemaining()) {
                }
                return !byteBuffer.hasRemaining();
            }
            this.m = j;
            int i22 = 0;
            while (byteBuffer.hasRemaining()) {
                int i3 = i22 + 1;
                if (i22 >= 64) {
                    break;
                }
                int iRemaining = byteBuffer.remaining();
                this.e.i(byteBuffer);
                this.i = true;
                if (i()) {
                    if (byteBuffer.remaining() == iRemaining && !this.e.d().hasRemaining()) {
                        break;
                    }
                    i22 = i3;
                }
            }
            return !byteBuffer.hasRemaining();
        }
        return false;
    }

    @Override // defpackage.o00
    public final void o(int i) throws IllegalStateException {
        this.a.o(i);
    }

    @Override // defpackage.o00
    public final long p() {
        return this.a.p();
    }

    @Override // defpackage.o00
    public final void q(int i, int i2) {
        this.a.q(i, i2);
    }

    @Override // defpackage.o00
    public final int r(jx2 jx2Var) {
        uu1 uu1Var = this.b;
        jx2Var.getClass();
        if (!"audio/raw".equals(jx2Var.o) || !ao9.E(jx2Var.I)) {
            return uu1Var.r(jx2Var);
        }
        int i = (k75.C ? cs2.Y : k75.z == vk7.X ? cs2.X : null) == null ? 4 : 2;
        ix2 ix2VarA = jx2Var.a();
        ix2VarA.H = i;
        int iR = uu1Var.r(new jx2(ix2VarA));
        if (iR == 0 || jx2Var.I == i) {
            return iR;
        }
        return 1;
    }

    @Override // defpackage.o00
    public final void reset() throws IllegalStateException {
        this.k = null;
        this.g = null;
        this.f = null;
        this.h = false;
        this.j = false;
        this.i = false;
        this.e.j();
        this.b.reset();
    }

    @Override // defpackage.o00
    public final qz s(jx2 jx2Var) {
        return this.a.s(jx2Var);
    }

    @Override // defpackage.o00
    public final void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.a.setPreferredDevice(audioDeviceInfo);
    }

    @Override // defpackage.o00
    public final void t(int i) {
        this.a.t(i);
    }

    @Override // defpackage.o00
    public final long u(boolean z) {
        return this.a.u(z);
    }

    @Override // defpackage.o00
    public final void v() throws IllegalStateException {
        this.a.v();
    }

    @Override // defpackage.o00
    public final void w(jx2 jx2Var, int[] iArr) throws k00 {
        jx2Var.getClass();
        xd5 xd5Var = new xd5(jx2Var, iArr);
        if (this.h && this.i) {
            this.g = xd5Var;
        } else {
            this.g = null;
            g(xd5Var);
        }
    }

    @Override // defpackage.o00
    public final void x(ty tyVar) throws IllegalStateException {
        this.a.x(tyVar);
    }

    @Override // defpackage.o00
    public final void z() {
        this.a.G = true;
    }

    @Override // defpackage.o00
    public final void y(long j) {
    }
}

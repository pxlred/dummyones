package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import java.nio.ByteBuffer;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h00 extends fn7 {
    public final y61 e;
    public final zz f;
    public final ut1 g;
    public final ut1 h;
    public final lz i;
    public final nz j;
    public final jx2 k;
    public boolean l;
    public long m;
    public ut1 n;

    public h00(jx2 jx2Var, jx2 jx2Var2, td9 td9Var, vc2 vc2Var, fm3 fm3Var, zh0 zh0Var, x61 x61Var, xr5 xr5Var, w30 w30Var, LogSessionId logSessionId) throws gm2 {
        super(jx2Var, xr5Var);
        rd8 rd8Var = new rd8(false);
        cm3 cm3Var = new cm3(4);
        cm3Var.d(fm3Var);
        cm3Var.c(rd8Var);
        lz lzVar = new lz(zh0Var, cm3Var.f());
        this.i = lzVar;
        this.k = jx2Var2;
        nz nzVarC = lzVar.c(vc2Var, jx2Var2);
        yz yzVar = lzVar.c;
        zz zzVar = yzVar.d;
        boolean zEquals = zzVar.equals(zz.e);
        int i = zzVar.a;
        boolean z = true;
        w02.L(!zEquals);
        ix2 ix2Var = new ix2();
        td9 td9VarB = td9Var;
        String str = td9VarB.b;
        if (str == null) {
            str = jx2Var.o;
            str.getClass();
        }
        ix2Var.n = tj5.k(str);
        ix2Var.G = i;
        ix2Var.F = zzVar.b;
        ix2Var.H = zzVar.c;
        ix2Var.j = jx2Var2.k;
        jx2 jx2Var3 = new jx2(ix2Var);
        ix2 ix2VarA = jx2Var3.a();
        ix2VarA.n = tj5.k(fn7.h(jx2Var3, xr5Var.b.c(1)));
        y61 y61VarD = x61Var.d(new jx2(ix2VarA), logSessionId);
        this.e = y61VarD;
        int i2 = new zz(y61VarD.b()).a;
        if (i2 != i) {
            lzVar.d();
            if (i2 != -1 && i2 <= 0) {
                z = false;
            }
            w02.A(z);
            rd8Var.c = i2;
            nzVarC = lzVar.c(vc2Var, jx2Var2);
            zzVar = yzVar.d;
        }
        this.j = nzVarC;
        this.f = zzVar;
        this.g = new ut1(0);
        this.h = new ut1(0);
        jx2 jx2VarL = y61VarD.l();
        if (!Objects.equals(jx2Var3.o, jx2VarL.o)) {
            n86 n86VarA = td9VarB.a();
            n86VarA.r(jx2VarL.o);
            td9VarB = n86VarA.b();
        }
        w30Var.l(td9VarB);
    }

    @Override // defpackage.fn7
    public final z53 i(vc2 vc2Var, jx2 jx2Var, int i) {
        if (this.l) {
            return this.i.c(vc2Var, jx2Var);
        }
        this.l = true;
        w02.L(jx2Var.equals(this.k));
        return this.j;
    }

    @Override // defpackage.fn7
    public final ut1 j() {
        y61 y61Var = this.e;
        ByteBuffer byteBufferE = y61Var.e();
        ut1 ut1Var = this.h;
        ut1Var.i0 = byteBufferE;
        if (byteBufferE == null) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfoH = y61Var.h();
        bufferInfoH.getClass();
        ut1Var.k0 = bufferInfoH.presentationTimeUs;
        ut1Var.Y = 1;
        return ut1Var;
    }

    @Override // defpackage.fn7
    public final jx2 k() {
        return this.e.d();
    }

    @Override // defpackage.fn7
    public final boolean l() {
        return this.e.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    @Override // defpackage.fn7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m() throws gm2 {
        boolean z;
        ut1 ut1Var = this.n;
        ut1 ut1Var2 = this.g;
        y61 y61Var = this.e;
        if (ut1Var == null && !y61Var.g(ut1Var2)) {
            return false;
        }
        lz lzVar = this.i;
        yz yzVar = lzVar.c;
        if (!(yzVar.f() ? yzVar.e() : lzVar.b())) {
            return p();
        }
        if (this.n != null) {
            p();
        }
        et1.a();
        if (this.n == null) {
            ByteBuffer byteBuffer = ut1Var2.i0;
            byteBuffer.getClass();
            z = byteBuffer.position() == 0;
        }
        w02.L(z);
        long j = this.m;
        zz zzVar = this.f;
        ut1Var2.k0 = ((j / zzVar.d) * 1000000) / zzVar.a;
        ut1Var2.a(4);
        ut1Var2.h();
        y61Var.j(ut1Var2);
        return false;
    }

    @Override // defpackage.fn7
    public final void n() {
        this.i.d();
        this.e.a();
    }

    @Override // defpackage.fn7
    public final void o() {
        this.e.k();
    }

    public final boolean p() throws gm2 {
        lz lzVar = this.i;
        yz yzVar = lzVar.c;
        ut1 ut1Var = this.n;
        if (ut1Var == null) {
            ut1Var = this.g;
        }
        ByteBuffer byteBuffer = ut1Var.i0;
        byteBuffer.getClass();
        while (true) {
            if ((yzVar.f() ? yzVar.e() : lzVar.b()) || !lzVar.a().hasRemaining() || byteBuffer.remaining() <= 0) {
                break;
            }
            ByteBuffer byteBufferA = lzVar.a();
            int iMin = Math.min(byteBufferA.remaining(), byteBuffer.remaining());
            int iLimit = byteBufferA.limit();
            byteBufferA.limit(byteBufferA.position() + iMin);
            byteBuffer.put(byteBufferA);
            byteBufferA.limit(iLimit);
        }
        if (byteBuffer.remaining() != 0) {
            if (!(yzVar.f() ? yzVar.e() : lzVar.b())) {
                this.n = ut1Var;
                return false;
            }
        }
        long j = this.m;
        zz zzVar = this.f;
        ut1Var.k0 = ((j / zzVar.d) * 1000000) / zzVar.a;
        this.m = j + byteBuffer.position();
        ut1Var.Y = 0;
        ut1Var.h();
        this.e.j(ut1Var);
        this.n = null;
        return true;
    }
}

package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bx9 implements Closeable {
    public final lg0 X;
    public final b87 Y;
    public final boolean Z;
    public final boolean h0;
    public boolean i0;
    public int j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public final tf0 o0;
    public final tf0 p0;
    public di5 q0;
    public final byte[] r0;

    public bx9(lg0 lg0Var, b87 b87Var, boolean z, boolean z2) {
        b87Var.getClass();
        this.X = lg0Var;
        this.Y = b87Var;
        this.Z = z;
        this.h0 = z2;
        this.o0 = new tf0();
        this.p0 = new tf0();
        this.r0 = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        di5 di5Var = this.q0;
        if (di5Var != null) {
            di5Var.close();
        }
    }

    public final void d() throws IOException {
        String strN;
        short s;
        h77 h77Var;
        bx9 bx9Var;
        cx9 cx9Var;
        long j = this.k0;
        if (j > 0) {
            this.X.B0(this.o0, j);
        }
        switch (this.j0) {
            case 8:
                tf0 tf0Var = this.o0;
                long j2 = tf0Var.Y;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (j2 != 0) {
                    s = tf0Var.readShort();
                    strN = this.o0.N();
                    String strK = (s < 1000 || s >= 5000) ? u06.k(s, "Code must be in range [1000,5000): ") : ((1004 > s || s >= 1007) && (1015 > s || s >= 3000)) ? null : u06.l("Code ", s, " is reserved and may not be used.");
                    if (strK != null) {
                        throw new ProtocolException(strK);
                    }
                } else {
                    strN = "";
                    s = 1005;
                }
                b87 b87Var = this.Y;
                b87Var.getClass();
                if (s == -1) {
                    qi0.n("Failed requirement.");
                    return;
                }
                synchronized (b87Var) {
                    if (b87Var.r != -1) {
                        throw new IllegalStateException("already closed");
                    }
                    b87Var.r = s;
                    b87Var.s = strN;
                    if (b87Var.q && b87Var.o.isEmpty()) {
                        h77Var = b87Var.m;
                        b87Var.m = null;
                        bx9Var = b87Var.i;
                        b87Var.i = null;
                        cx9Var = b87Var.j;
                        b87Var.j = null;
                        b87Var.k.e();
                    } else {
                        h77Var = null;
                        bx9Var = null;
                        cx9Var = null;
                    }
                }
                try {
                    b87Var.b(1000, null);
                    if (h77Var != null) {
                        hg0 hg0Var = (hg0) b87Var.a.X;
                        hg0Var.b(new an4(s));
                        hg0Var.d(null);
                    }
                    this.i0 = true;
                    return;
                } finally {
                    if (h77Var != null) {
                        zn9.d(h77Var);
                    }
                    if (bx9Var != null) {
                        zn9.d(bx9Var);
                    }
                    if (cx9Var != null) {
                        zn9.d(cx9Var);
                    }
                }
            case 9:
                b87 b87Var2 = this.Y;
                tf0 tf0Var2 = this.o0;
                ci0 ci0VarM = tf0Var2.m(tf0Var2.Y);
                synchronized (b87Var2) {
                    try {
                        ci0VarM.getClass();
                        if (!b87Var2.t && (!b87Var2.q || !b87Var2.o.isEmpty())) {
                            b87Var2.n.add(ci0VarM);
                            b87Var2.f();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                b87 b87Var3 = this.Y;
                tf0 tf0Var3 = this.o0;
                ci0 ci0VarM2 = tf0Var3.m(tf0Var3.Y);
                synchronized (b87Var3) {
                    ci0VarM2.getClass();
                    b87Var3.v = false;
                }
                return;
            default:
                int i = this.j0;
                byte[] bArr = zn9.a;
                String hexString = Integer.toHexString(i);
                hexString.getClass();
                throw new ProtocolException("Unknown control opcode: ".concat(hexString));
        }
    }

    public final void j() throws IOException {
        boolean z;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (this.i0) {
            ju1.q("closed");
            return;
        }
        lg0 lg0Var = this.X;
        long jH = lg0Var.f().h();
        lg0Var.f().b();
        try {
            byte b = lg0Var.readByte();
            byte[] bArr = zn9.a;
            lg0Var.f().g(jH, timeUnit);
            int i = b & 15;
            this.j0 = i;
            boolean z2 = (b & 128) != 0;
            this.l0 = z2;
            boolean z3 = (b & 8) != 0;
            this.m0 = z3;
            if (z3 && !z2) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z4 = (b & 64) != 0;
            if (i == 1 || i == 2) {
                if (!z4) {
                    z = false;
                } else {
                    if (!this.Z) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z = true;
                }
                this.n0 = z;
            } else if (z4) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((b & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((b & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte b2 = lg0Var.readByte();
            boolean z5 = (b2 & 128) != 0;
            if (z5) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j = b2 & 127;
            this.k0 = j;
            if (j == 126) {
                j = lg0Var.readShort() & 65535;
                this.k0 = j;
            } else if (j == 127) {
                j = lg0Var.readLong();
                this.k0 = j;
                if (j < 0) {
                    String hexString = Long.toHexString(this.k0);
                    hexString.getClass();
                    throw new ProtocolException("Frame length 0x" + hexString + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.m0 && j > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z5) {
                byte[] bArr2 = this.r0;
                bArr2.getClass();
                lg0Var.readFully(bArr2);
            }
        } catch (Throwable th) {
            lg0Var.f().g(jH, timeUnit);
            throw th;
        }
    }
}

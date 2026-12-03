package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ig3 implements Closeable {
    public static final Logger h0;
    public final lg0 X;
    public final hg3 Y;
    public final kt1 Z;

    static {
        Logger logger = Logger.getLogger(uf3.class.getName());
        logger.getClass();
        h0 = logger;
    }

    public ig3(a77 a77Var) {
        a77Var.getClass();
        this.X = a77Var;
        hg3 hg3Var = new hg3(a77Var);
        this.Y = hg3Var;
        this.Z = new kt1(hg3Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.X.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x023c, code lost:
    
        defpackage.ju1.q(defpackage.u06.k(r13, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0245, code lost:
    
        return r17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(boolean z, w8 w8Var) throws IOException {
        int i;
        int i2;
        int i3;
        Object[] array;
        try {
            this.X.v0(9L);
            int iT = zn9.t(this.X);
            if (iT > 16384) {
                ju1.q(u06.k(iT, "FRAME_SIZE_ERROR: "));
                return false;
            }
            int i4 = this.X.readByte() & 255;
            byte b = this.X.readByte();
            int i5 = b & 255;
            int i6 = this.X.readInt();
            int i7 = i6 & Integer.MAX_VALUE;
            Logger logger = h0;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(uf3.a(true, i7, iT, i4, i5));
            }
            if (z && i4 != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = uf3.b;
                sb.append(i4 < strArr.length ? strArr[i4] : zn9.i("0x%02x", Integer.valueOf(i4)));
                throw new IOException(sb.toString());
            }
            byte b2 = 2;
            switch (i4) {
                case 0:
                    j(w8Var, iT, i5, i7);
                    return true;
                case 1:
                    p(w8Var, iT, i5, i7);
                    return true;
                case 2:
                    if (iT != 5) {
                        ju1.q(u06.l("TYPE_PRIORITY length: ", iT, " != 5"));
                        return false;
                    }
                    if (i7 == 0) {
                        ju1.q("TYPE_PRIORITY streamId == 0");
                        return false;
                    }
                    lg0 lg0Var = this.X;
                    lg0Var.readInt();
                    lg0Var.readByte();
                    return true;
                case 3:
                    if (iT != 4) {
                        ju1.q(u06.l("TYPE_RST_STREAM length: ", iT, " != 4"));
                        return false;
                    }
                    if (i7 == 0) {
                        ju1.q("TYPE_RST_STREAM streamId == 0");
                        return false;
                    }
                    int i8 = this.X.readInt();
                    int[] iArrE = wl1.E(14);
                    int length = iArrE.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 < length) {
                            int i10 = iArrE[i9];
                            if (fo0.b(i10) == i8) {
                                i = i10;
                            } else {
                                i9++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    if (i == 0) {
                        ju1.q(u06.k(i8, "TYPE_RST_STREAM unexpected error code: "));
                        return false;
                    }
                    fg3 fg3Var = (fg3) w8Var.Z;
                    if (i7 != 0 && (i6 & 1) == 0) {
                        fg3Var.m0.c(new zf3(fg3Var.Z + '[' + i7 + "] onReset", fg3Var, i7, i, (byte) 1), 0L);
                        return true;
                    }
                    mg3 mg3VarL = fg3Var.l(i7);
                    if (mg3VarL == null) {
                        return true;
                    }
                    synchronized (mg3VarL) {
                        if (i == 0) {
                            throw null;
                        }
                        if (mg3VarL.m == 0) {
                            mg3VarL.m = i;
                            mg3VarL.notifyAll();
                        }
                    }
                    return true;
                case 4:
                    lg0 lg0Var2 = this.X;
                    if (i7 != 0) {
                        ju1.q("TYPE_SETTINGS streamId != 0");
                        return false;
                    }
                    if ((b & 1) == 0) {
                        if (iT % 6 != 0) {
                            ju1.q(u06.k(iT, "TYPE_SETTINGS length % 6 != 0: "));
                            return false;
                        }
                        mz7 mz7Var = new mz7();
                        ns3 ns3VarI0 = v62.i0(v62.n0(0, iT), 6);
                        int i11 = ns3VarI0.X;
                        int i12 = ns3VarI0.Y;
                        int i13 = ns3VarI0.Z;
                        if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                            while (true) {
                                short s = lg0Var2.readShort();
                                byte[] bArr = zn9.a;
                                int i14 = s & 65535;
                                int i15 = lg0Var2.readInt();
                                if (i14 == 2) {
                                    boolean z2 = i;
                                    i2 = z2;
                                    i2 = z2;
                                    if (i15 != 0 && i15 != 1) {
                                        ju1.q("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                        return z2;
                                    }
                                } else if (i14 == 3) {
                                    i2 = i;
                                    i14 = 4;
                                } else if (i14 == 4) {
                                    boolean z3 = i;
                                    if (i15 < 0) {
                                        ju1.q("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        return z3;
                                    }
                                    i14 = 7;
                                    i2 = z3;
                                } else if (i14 == 5) {
                                    boolean z4 = i;
                                    if (i15 < 16384) {
                                        break;
                                    } else {
                                        i2 = z4;
                                        if (i15 > 16777215) {
                                            break;
                                        }
                                    }
                                } else {
                                    i2 = i;
                                }
                                mz7Var.b(i14, i15);
                                if (i11 != i12) {
                                    i11 += i13;
                                    i = i2;
                                }
                            }
                        }
                        fg3 fg3Var2 = (fg3) w8Var.Z;
                        fg3Var2.l0.c(new yf3(b2, w8Var, mz7Var, u06.s(new StringBuilder(), fg3Var2.Z, " applyAndAckSettings")), 0L);
                        return true;
                    }
                    if (iT != 0) {
                        ju1.q("FRAME_SIZE_ERROR ack frame should be empty!");
                        return false;
                    }
                    break;
                case 5:
                    s(w8Var, iT, i5, i7);
                    return true;
                case 6:
                    if (iT != 8) {
                        ju1.q(u06.k(iT, "TYPE_PING length != 8: "));
                        return false;
                    }
                    if (i7 != 0) {
                        ju1.q("TYPE_PING streamId != 0");
                        return false;
                    }
                    int i16 = this.X.readInt();
                    int i17 = this.X.readInt();
                    i = (b & 1) != 0 ? 1 : 0;
                    fg3 fg3Var3 = (fg3) w8Var.Z;
                    if (i == 0) {
                        fg3Var3.l0.c(new zf3(u06.s(new StringBuilder(), ((fg3) w8Var.Z).Z, " ping"), (fg3) w8Var.Z, i16, i17, (byte) 0), 0L);
                        return true;
                    }
                    synchronized (fg3Var3) {
                        try {
                            if (i16 == 1) {
                                fg3Var3.q0++;
                            } else if (i16 == 2) {
                                fg3Var3.s0++;
                            } else if (i16 == 3) {
                                fg3Var3.notifyAll();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                case 7:
                    if (iT < 8) {
                        ju1.q(u06.k(iT, "TYPE_GOAWAY length < 8: "));
                        return false;
                    }
                    if (i7 != 0) {
                        ju1.q("TYPE_GOAWAY streamId != 0");
                        return false;
                    }
                    int i18 = this.X.readInt();
                    int i19 = this.X.readInt();
                    int i20 = iT - 8;
                    int[] iArrE2 = wl1.E(14);
                    int length2 = iArrE2.length;
                    int i21 = 0;
                    while (true) {
                        if (i21 < length2) {
                            i3 = iArrE2[i21];
                            if (fo0.b(i3) != i19) {
                                i21++;
                            }
                        } else {
                            i3 = 0;
                        }
                    }
                    if (i3 == 0) {
                        ju1.q(u06.k(i19, "TYPE_GOAWAY unexpected error code: "));
                        return false;
                    }
                    ci0 ci0VarM = ci0.h0;
                    if (i20 > 0) {
                        ci0VarM = this.X.m(i20);
                    }
                    ci0VarM.getClass();
                    ci0VarM.d();
                    fg3 fg3Var4 = (fg3) w8Var.Z;
                    synchronized (fg3Var4) {
                        array = fg3Var4.Y.values().toArray(new mg3[0]);
                        fg3Var4.j0 = true;
                    }
                    mg3[] mg3VarArr = (mg3[]) array;
                    int length3 = mg3VarArr.length;
                    while (i < length3) {
                        mg3 mg3Var = mg3VarArr[i];
                        if (mg3Var.a > i18 && mg3Var.g()) {
                            synchronized (mg3Var) {
                                if (mg3Var.m == 0) {
                                    mg3Var.m = 8;
                                    mg3Var.notifyAll();
                                }
                            }
                            ((fg3) w8Var.Z).l(mg3Var.a);
                        }
                        i++;
                    }
                    break;
                    break;
                case 8:
                    if (iT != 4) {
                        ju1.q(u06.k(iT, "TYPE_WINDOW_UPDATE length !=4: "));
                        return false;
                    }
                    long j = 2147483647L & this.X.readInt();
                    if (j == 0) {
                        ju1.q("windowSizeIncrement was 0");
                        return false;
                    }
                    fg3 fg3Var5 = (fg3) w8Var.Z;
                    if (i7 == 0) {
                        synchronized (fg3Var5) {
                            fg3Var5.z0 += j;
                            fg3Var5.notifyAll();
                        }
                        return true;
                    }
                    mg3 mg3VarJ = fg3Var5.j(i7);
                    if (mg3VarJ != null) {
                        synchronized (mg3VarJ) {
                            mg3VarJ.f += j;
                            if (j > 0) {
                                mg3VarJ.notifyAll();
                            }
                        }
                        return true;
                    }
                    break;
                default:
                    this.X.skip(iT);
                    return true;
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x010e, code lost:
    
        if (r7 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0110, code lost:
    
        r9.i(defpackage.zn9.b, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(w8 w8Var, int i, int i2, int i3) throws IOException {
        int i4;
        boolean z;
        boolean z2;
        if (i3 == 0) {
            ju1.q("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        boolean z3 = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            ju1.q("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.X.readByte();
            byte[] bArr = zn9.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int iK = n72.K(i, i2, i4);
        lg0 lg0Var = this.X;
        fg3 fg3Var = (fg3) w8Var.Z;
        if (!(i3 != 0 && (i3 & 1) == 0)) {
            mg3 mg3VarJ = fg3Var.j(i3);
            if (mg3VarJ != null) {
                byte[] bArr2 = zn9.a;
                kg3 kg3Var = mg3VarJ.i;
                long j = iK;
                kg3Var.getClass();
                long j2 = j;
                while (true) {
                    mg3 mg3Var = kg3Var.j0;
                    if (j2 <= 0) {
                        byte[] bArr3 = zn9.a;
                        mg3Var.b.s(j);
                        break;
                    }
                    synchronized (mg3Var) {
                        z = kg3Var.Y;
                        z2 = kg3Var.h0.Y + j2 > kg3Var.X;
                    }
                    if (z2) {
                        lg0Var.skip(j2);
                        kg3Var.j0.e(4);
                        break;
                    }
                    if (z) {
                        lg0Var.skip(j2);
                        break;
                    }
                    long jM = lg0Var.M(kg3Var.Z, j2);
                    if (jM == -1) {
                        throw new EOFException();
                    }
                    j2 -= jM;
                    mg3 mg3Var2 = kg3Var.j0;
                    synchronized (mg3Var2) {
                        try {
                            if (kg3Var.i0) {
                                tf0 tf0Var = kg3Var.Z;
                                tf0Var.skip(tf0Var.Y);
                            } else {
                                tf0 tf0Var2 = kg3Var.h0;
                                boolean z4 = tf0Var2.Y == 0;
                                tf0Var2.k0(kg3Var.Z);
                                if (z4) {
                                    mg3Var2.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                ((fg3) w8Var.Z).y(i3, 2);
                long j3 = iK;
                ((fg3) w8Var.Z).s(j3);
                lg0Var.skip(j3);
            }
        } else {
            tf0 tf0Var3 = new tf0();
            long j4 = iK;
            lg0Var.v0(j4);
            lg0Var.M(tf0Var3, j4);
            fg3Var.m0.c(new ag3(fg3Var.Z + '[' + i3 + "] onData", fg3Var, i3, tf0Var3, iK, z3), 0L);
        }
        this.X.skip(i4);
    }

    public final List l(int i, int i2, int i3, int i4) throws IOException {
        hg3 hg3Var = this.Y;
        hg3Var.i0 = i;
        hg3Var.Y = i;
        hg3Var.j0 = i2;
        hg3Var.Z = i3;
        hg3Var.h0 = i4;
        kt1 kt1Var = this.Z;
        a77 a77Var = (a77) kt1Var.f;
        ArrayList arrayList = (ArrayList) kt1Var.e;
        while (!a77Var.d()) {
            byte b = a77Var.readByte();
            byte[] bArr = zn9.a;
            int i5 = b & 255;
            if (i5 == 128) {
                ju1.q("index == 0");
                return null;
            }
            if ((b & 128) == 128) {
                int iF = kt1Var.f(i5, 127);
                int i6 = iF - 1;
                if (i6 >= 0) {
                    h93[] h93VarArr = nf3.a;
                    if (i6 <= h93VarArr.length - 1) {
                        arrayList.add(h93VarArr[i6]);
                    }
                }
                int length = kt1Var.b + 1 + (i6 - nf3.a.length);
                if (length >= 0) {
                    h93[] h93VarArr2 = (h93[]) kt1Var.g;
                    if (length < h93VarArr2.length) {
                        h93 h93Var = h93VarArr2[length];
                        h93Var.getClass();
                        arrayList.add(h93Var);
                    }
                }
                ju1.q(u06.k(iF, "Header index too large "));
                return null;
            }
            if (i5 == 64) {
                h93[] h93VarArr3 = nf3.a;
                ci0 ci0VarE = kt1Var.e();
                nf3.a(ci0VarE);
                kt1Var.c(new h93(ci0VarE, kt1Var.e()));
            } else if ((b & 64) == 64) {
                kt1Var.c(new h93(kt1Var.b(kt1Var.f(i5, 63) - 1), kt1Var.e()));
            } else if ((b & 32) == 32) {
                int iF2 = kt1Var.f(i5, 31);
                kt1Var.a = iF2;
                if (iF2 < 0 || iF2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + kt1Var.a);
                }
                int i7 = kt1Var.d;
                if (iF2 < i7) {
                    if (iF2 == 0) {
                        h93[] h93VarArr4 = (h93[]) kt1Var.g;
                        rt.F0(0, h93VarArr4.length, null, h93VarArr4);
                        kt1Var.b = ((h93[]) kt1Var.g).length - 1;
                        kt1Var.c = 0;
                        kt1Var.d = 0;
                    } else {
                        kt1Var.a(i7 - iF2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                h93[] h93VarArr5 = nf3.a;
                ci0 ci0VarE2 = kt1Var.e();
                nf3.a(ci0VarE2);
                arrayList.add(new h93(ci0VarE2, kt1Var.e()));
            } else {
                arrayList.add(new h93(kt1Var.b(kt1Var.f(i5, 15) - 1), kt1Var.e()));
            }
        }
        List listS1 = i81.s1(arrayList);
        arrayList.clear();
        return listS1;
    }

    public final void p(w8 w8Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            ju1.q("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        byte b = 1;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte b2 = this.X.readByte();
            byte[] bArr = zn9.a;
            i4 = b2 & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            lg0 lg0Var = this.X;
            lg0Var.readInt();
            lg0Var.readByte();
            byte[] bArr2 = zn9.a;
            i -= 5;
        }
        List listL = l(n72.K(i, i2, i4), i4, i2, i3);
        fg3 fg3Var = (fg3) w8Var.Z;
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            fg3Var.m0.c(new bg3(fg3Var.Z + '[' + i3 + "] onHeaders", fg3Var, i3, listL, z2), 0L);
            return;
        }
        synchronized (fg3Var) {
            mg3 mg3VarJ = fg3Var.j(i3);
            if (mg3VarJ != null) {
                mg3VarJ.i(zn9.v(listL), z2);
                return;
            }
            if (fg3Var.j0) {
                return;
            }
            if (i3 <= fg3Var.h0) {
                return;
            }
            if (i3 % 2 == fg3Var.i0 % 2) {
                return;
            }
            mg3 mg3Var = new mg3(i3, fg3Var, false, z2, zn9.v(listL));
            fg3Var.h0 = i3;
            fg3Var.Y.put(Integer.valueOf(i3), mg3Var);
            fg3Var.k0.d().c(new yf3(b, fg3Var, mg3Var, fg3Var.Z + '[' + i3 + "] onStream"), 0L);
        }
    }

    public final void s(w8 w8Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            ju1.q("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.X.readByte();
            byte[] bArr = zn9.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int i5 = this.X.readInt() & Integer.MAX_VALUE;
        List listL = l(n72.K(i - 4, i2, i4), i4, i2, i3);
        fg3 fg3Var = (fg3) w8Var.Z;
        synchronized (fg3Var) {
            if (fg3Var.D0.contains(Integer.valueOf(i5))) {
                fg3Var.y(i5, 2);
                return;
            }
            fg3Var.D0.add(Integer.valueOf(i5));
            fg3Var.m0.c(new bg3(fg3Var.Z + '[' + i5 + "] onRequest", fg3Var, i5, listL), 0L);
        }
    }
}

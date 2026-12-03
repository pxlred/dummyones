package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uy5 extends u90 implements wg3 {
    public final sy5 i0;
    public final yq3 j0;
    public final String k0;
    public final yq3 l0;
    public hs1 m0;
    public kg7 n0;
    public InputStream o0;
    public boolean p0;
    public long q0;
    public long r0;

    static {
        gc5.a("media3.datasource.okhttp");
    }

    public uy5(sy5 sy5Var, String str, yq3 yq3Var) {
        super(true);
        sy5Var.getClass();
        this.i0 = sy5Var;
        this.k0 = str;
        this.l0 = yq3Var;
        this.j0 = new yq3((byte) 25);
    }

    @Override // defpackage.as1
    public final void close() throws IOException {
        if (this.p0) {
            this.p0 = false;
            b();
            e();
        }
        this.n0 = null;
        this.m0 = null;
    }

    public final void e() throws IOException {
        kg7 kg7Var = this.n0;
        if (kg7Var != null) {
            t77 t77Var = kg7Var.k0;
            t77Var.getClass();
            t77Var.close();
        }
        this.o0 = null;
    }

    @Override // defpackage.as1
    public final Map g() {
        kg7 kg7Var = this.n0;
        return kg7Var == null ? Collections.EMPTY_MAP : kg7Var.j0.e();
    }

    public final void h(long j) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            try {
                int iMin = (int) Math.min(j, 4096L);
                InputStream inputStream = this.o0;
                String str = ao9.a;
                int i = inputStream.read(bArr, 0, iMin);
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (i == -1) {
                    throw new tg3(2008);
                }
                j -= i;
                a(i);
            } catch (IOException e) {
                if (!(e instanceof tg3)) {
                    throw new tg3(2000);
                }
                throw ((tg3) e);
            }
        }
    }

    @Override // defpackage.as1
    public final long j(hs1 hs1Var) throws IOException {
        zg3 zg3VarC;
        long j;
        hf7 hf7Var;
        this.m0 = hs1Var;
        this.r0 = 0L;
        this.q0 = 0L;
        c();
        long j2 = hs1Var.f;
        byte b = hs1Var.c;
        long j3 = hs1Var.g;
        String string = hs1Var.a.toString();
        string.getClass();
        try {
            yg3 yg3Var = new yg3();
            yg3Var.f(null, string);
            zg3VarC = yg3Var.c();
        } catch (IllegalArgumentException unused) {
            zg3VarC = null;
        }
        if (zg3VarC == null) {
            throw new tg3("Malformed URL", 1004);
        }
        r81 r81Var = new r81((byte) 14);
        r81Var.X = zg3VarC;
        HashMap map = new HashMap();
        map.putAll(this.l0.V());
        map.putAll(this.j0.V());
        map.putAll(hs1Var.e);
        for (Map.Entry entry : map.entrySet()) {
            r81Var.z((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = ah3.a(j2, j3);
        if (strA != null) {
            tl2 tl2Var = (tl2) r81Var.Z;
            tl2Var.getClass();
            d6.u("Range");
            d6.x(strA, "Range");
            tl2Var.i("Range", strA);
        }
        String str = this.k0;
        if (str != null) {
            tl2 tl2Var2 = (tl2) r81Var.Z;
            tl2Var2.getClass();
            d6.u("User-Agent");
            d6.x(str, "User-Agent");
            tl2Var2.i("User-Agent", str);
        }
        if ((hs1Var.i & 1) != 1) {
            tl2 tl2Var3 = (tl2) r81Var.Z;
            tl2Var3.getClass();
            d6.u("Accept-Encoding");
            d6.x("identity", "Accept-Encoding");
            tl2Var3.i("Accept-Encoding", "identity");
        }
        byte[] bArr = hs1Var.d;
        if (bArr != null) {
            int length = bArr.length;
            j = 0;
            zn9.c(bArr.length, 0L, length);
            hf7Var = new hf7(null, length, bArr);
        } else {
            j = 0;
            if (b == 2) {
                byte[] bArr2 = ao9.b;
                bArr2.getClass();
                int length2 = bArr2.length;
                zn9.c(bArr2.length, 0L, length2);
                hf7Var = new hf7(null, length2, bArr2);
            } else {
                hf7Var = null;
            }
        }
        r81Var.B(hs1.b(b), hf7Var);
        df7 df7VarM = r81Var.m();
        sy5 sy5Var = this.i0;
        sy5Var.getClass();
        e77 e77Var = new e77(sy5Var, df7VarM, false);
        try {
            lz7 lz7Var = new lz7();
            e77Var.d(new cj4(lz7Var));
            try {
                try {
                    kg7 kg7Var = (kg7) lz7Var.get();
                    this.n0 = kg7Var;
                    t77 t77Var = kg7Var.k0;
                    t77Var.getClass();
                    this.o0 = t77Var.d();
                    int i = kg7Var.h0;
                    if (!kg7Var.j()) {
                        if (i == 416 && j2 == ah3.b(kg7Var.j0.a("Content-Range"))) {
                            this.p0 = true;
                            d(hs1Var);
                            return j3 != -1 ? j3 : j;
                        }
                        try {
                            InputStream inputStream = this.o0;
                            inputStream.getClass();
                            xh0.b(inputStream);
                        } catch (IOException unused2) {
                            String str2 = ao9.a;
                        }
                        TreeMap treeMapE = kg7Var.j0.e();
                        e();
                        throw new vg3(i, i == 416 ? new es1(2008) : null, treeMapE);
                    }
                    t77Var.p();
                    if (i != 200 || j2 == j) {
                        j2 = j;
                    }
                    if (j3 != -1) {
                        this.q0 = j3;
                    } else {
                        long jL = t77Var.l();
                        this.q0 = jL != -1 ? jL - j2 : -1L;
                    }
                    this.p0 = true;
                    d(hs1Var);
                    try {
                        h(j2);
                        return this.q0;
                    } catch (tg3 e) {
                        e();
                        throw e;
                    }
                } catch (ExecutionException e2) {
                    throw new IOException(e2);
                }
            } catch (InterruptedException unused3) {
                e77Var.c();
                throw new InterruptedIOException();
            }
        } catch (IOException e3) {
            throw tg3.a(1, e3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // defpackage.wr1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.q0;
            if (j != -1) {
                long j2 = j - this.r0;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                    InputStream inputStream = this.o0;
                    String str = ao9.a;
                    i3 = inputStream.read(bArr, i, i2);
                    if (i3 != -1) {
                        this.r0 += i3;
                        a(i3);
                        return i3;
                    }
                }
            } else {
                InputStream inputStream2 = this.o0;
                String str2 = ao9.a;
                i3 = inputStream2.read(bArr, i, i2);
                if (i3 != -1) {
                }
            }
            return -1;
        } catch (IOException e) {
            String str3 = ao9.a;
            throw tg3.a(2, e);
        }
    }

    @Override // defpackage.as1
    public final Uri x() {
        kg7 kg7Var = this.n0;
        if (kg7Var != null) {
            return Uri.parse(kg7Var.X.a.h);
        }
        hs1 hs1Var = this.m0;
        if (hs1Var != null) {
            return hs1Var.a;
        }
        return null;
    }
}

package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b67 implements as1 {
    public final wg3 X;
    public boolean Y;
    public hs1 Z;
    public long h0;
    public long i0 = -1;
    public long j0 = -1;
    public long k0;
    public long l0;
    public boolean m0;

    public b67(wg3 wg3Var) {
        this.X = wg3Var;
    }

    public static String a(String str, Map map) {
        Object next;
        List list;
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (zp8.G((String) ((Map.Entry) next).getKey(), str)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || (list = (List) entry.getValue()) == null) {
            return null;
        }
        return (String) i81.L0(list);
    }

    public final void b() throws IOException {
        String lowerCase;
        hs1 hs1Var = this.Z;
        if (hs1Var == null) {
            ju1.q("not open");
            return;
        }
        long j = this.i0;
        long jMin = j != -1 ? Math.min(1048576L, j - this.h0) : 1048576L;
        gs1 gs1VarA = hs1Var.a();
        gs1VarA.f = this.h0;
        gs1VarA.g = jMin;
        hs1 hs1VarA = gs1VarA.a();
        wg3 wg3Var = this.X;
        long j2 = wg3Var.j(hs1VarA);
        this.m0 = true;
        Map mapG = wg3Var.g();
        mapG.getClass();
        String strA = a("Content-Type", mapG);
        if (strA != null) {
            lowerCase = strA.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (lowerCase != null && (zp8.N(lowerCase, "text/", false) || rp8.R(lowerCase, "json", false) || rp8.R(lowerCase, "html", false))) {
            throw new a67("range answered with ".concat(lowerCase), 2004);
        }
        String strA2 = a("Content-Range", mapG);
        if (strA2 != null) {
            String string = rp8.D0(rp8.u0(strA2, "bytes ", strA2)).toString();
            Long lQ = zp8.Q(rp8.D0(rp8.w0(string, '-')).toString());
            if (lQ != null) {
                if (lQ.longValue() != this.h0) {
                    throw new a67("range starts at " + lQ + " instead of " + this.h0, 2004);
                }
            }
            Long lQ2 = zp8.Q(rp8.D0(rp8.t0('/', string, string)).toString());
            if (lQ2 != null) {
                this.j0 = lQ2.longValue();
            }
        }
        if (j2 != -1) {
            jMin = j2;
        }
        this.k0 = jMin;
        this.l0 = 0L;
    }

    @Override // defpackage.as1
    public final void close() {
        boolean z = this.Y;
        wg3 wg3Var = this.X;
        if (!z) {
            wg3Var.close();
        } else if (this.m0) {
            this.m0 = false;
            wg3Var.close();
        }
        this.Z = null;
    }

    @Override // defpackage.as1
    public final Map g() {
        Map mapG = this.X.g();
        mapG.getClass();
        return mapG;
    }

    @Override // defpackage.as1
    public final long j(hs1 hs1Var) throws IOException {
        long j = hs1Var.f;
        String host = hs1Var.a.getHost();
        boolean z = false;
        if (host != null && zp8.F(host, "googlevideo.com", false)) {
            z = true;
        }
        this.Y = z;
        if (!z) {
            return this.X.j(hs1Var);
        }
        this.Z = hs1Var;
        this.h0 = j;
        this.j0 = -1L;
        long j2 = hs1Var.g;
        this.i0 = j2 != -1 ? j2 + j : -1L;
        b();
        long j3 = this.i0;
        if (j3 == -1) {
            long j4 = this.j0;
            if (j4 != -1) {
                this.i0 = j4;
                j3 = j4;
            }
        }
        if (j3 == -1) {
            return -1L;
        }
        return j3 - j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
    
        if (r12.h0 < r0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    @Override // defpackage.wr1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        bArr.getClass();
        boolean z = this.Y;
        wg3 wg3Var = this.X;
        if (!z) {
            return wg3Var.read(bArr, i, i2);
        }
        if (i2 == 0) {
            return 0;
        }
        long j = this.i0;
        if (j == -1 || this.h0 < j) {
            if (this.k0 > 0) {
                i3 = wg3Var.read(bArr, i, (int) Math.min(i2, this.k0));
                if (i3 == -1) {
                    long j2 = i3;
                    this.h0 += j2;
                    this.k0 -= j2;
                    this.l0 += j2;
                    return i3;
                }
                long j3 = this.i0;
                if (j3 == -1 || this.h0 >= j3) {
                    long j4 = this.j0;
                    if (j4 != -1) {
                    }
                }
                if (this.l0 == 0) {
                    throw new es1(2001);
                }
                this.k0 = 0L;
                return read(bArr, i, i2);
            }
            if (this.m0) {
                this.m0 = false;
                wg3Var.close();
            }
            long j5 = this.j0;
            if (j5 == -1 || this.h0 < j5) {
                b();
                i3 = wg3Var.read(bArr, i, (int) Math.min(i2, this.k0));
                if (i3 == -1) {
                }
            }
        }
        return -1;
    }

    @Override // defpackage.as1
    public final Uri x() {
        return this.X.x();
    }

    @Override // defpackage.as1
    public final void y(wu1 wu1Var) {
        wu1Var.getClass();
        ((u90) this.X).y(wu1Var);
    }
}

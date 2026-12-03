package defpackage;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xr1 extends u90 {
    public hs1 i0;
    public byte[] j0;
    public int k0;
    public int l0;

    @Override // defpackage.as1
    public final void close() {
        if (this.j0 != null) {
            this.j0 = null;
            b();
        }
        this.i0 = null;
    }

    @Override // defpackage.as1
    public final long j(hs1 hs1Var) throws es1, m86 {
        byte[] bArrDecode;
        c();
        this.i0 = hs1Var;
        Uri uri = hs1Var.a;
        long j = hs1Var.g;
        Uri uriNormalizeScheme = uri.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        w02.C("data".equals(scheme), "Unsupported scheme: %s", scheme);
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        String str = ao9.a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            throw new m86("Unexpected URI format: " + uriNormalizeScheme, null, true, 0);
        }
        String str2 = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                bArrDecode = Base64.decode(str2, 0);
                this.j0 = bArrDecode;
            } catch (IllegalArgumentException e) {
                throw new m86(u06.m("Error while parsing Base64 encoded string: ", str2), e, true, 0);
            }
        } else {
            bArrDecode = URLDecoder.decode(str2, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
            this.j0 = bArrDecode;
        }
        long j2 = hs1Var.f;
        if (j2 > bArrDecode.length) {
            this.j0 = null;
            throw new es1(2008);
        }
        int i = (int) j2;
        this.k0 = i;
        int length = bArrDecode.length - i;
        this.l0 = length;
        if (j != -1) {
            this.l0 = (int) Math.min(length, j);
        }
        d(hs1Var);
        return j != -1 ? j : this.l0;
    }

    @Override // defpackage.wr1
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.l0;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        byte[] bArr2 = this.j0;
        String str = ao9.a;
        System.arraycopy(bArr2, this.k0, bArr, i, iMin);
        this.k0 += iMin;
        this.l0 -= iMin;
        a(iMin);
        return iMin;
    }

    @Override // defpackage.as1
    public final Uri x() {
        hs1 hs1Var = this.i0;
        if (hs1Var != null) {
            return hs1Var.a;
        }
        return null;
    }
}

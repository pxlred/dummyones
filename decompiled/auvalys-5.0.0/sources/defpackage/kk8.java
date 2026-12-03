package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kk8 implements as1 {
    public final as1 X;
    public long Y;
    public Uri Z;
    public Map h0;

    public kk8(as1 as1Var) {
        as1Var.getClass();
        this.X = as1Var;
        this.Z = Uri.EMPTY;
        this.h0 = Collections.EMPTY_MAP;
    }

    @Override // defpackage.as1
    public final void close() {
        this.X.close();
    }

    @Override // defpackage.as1
    public final Map g() {
        return this.X.g();
    }

    @Override // defpackage.as1
    public final long j(hs1 hs1Var) {
        as1 as1Var = this.X;
        this.Z = hs1Var.a;
        this.h0 = Collections.EMPTY_MAP;
        try {
            return as1Var.j(hs1Var);
        } finally {
            Uri uriX = as1Var.x();
            if (uriX != null) {
                this.Z = uriX;
            }
            this.h0 = as1Var.g();
        }
    }

    @Override // defpackage.wr1
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.X.read(bArr, i, i2);
        if (i3 != -1) {
            this.Y += i3;
        }
        return i3;
    }

    @Override // defpackage.as1
    public final Uri x() {
        return this.X.x();
    }

    @Override // defpackage.as1
    public final void y(wu1 wu1Var) {
        wu1Var.getClass();
        this.X.y(wu1Var);
    }
}

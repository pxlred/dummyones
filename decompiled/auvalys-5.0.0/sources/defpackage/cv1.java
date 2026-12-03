package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cv1 implements as1 {
    public final Context X;
    public final ArrayList Y;
    public final as1 Z;
    public no2 h0;
    public xw i0;
    public aj1 j0;
    public as1 k0;
    public oi9 l0;
    public xr1 m0;
    public q67 n0;
    public as1 o0;

    public cv1(Context context, as1 as1Var) {
        this.X = context.getApplicationContext();
        as1Var.getClass();
        this.Z = as1Var;
        this.Y = new ArrayList();
    }

    public static void b(as1 as1Var, wu1 wu1Var) {
        if (as1Var != null) {
            as1Var.y(wu1Var);
        }
    }

    public final void a(as1 as1Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Y;
            if (i >= arrayList.size()) {
                return;
            }
            as1Var.y((wu1) arrayList.get(i));
            i++;
        }
    }

    @Override // defpackage.as1
    public final void close() {
        as1 as1Var = this.o0;
        if (as1Var != null) {
            try {
                as1Var.close();
            } finally {
                this.o0 = null;
            }
        }
    }

    @Override // defpackage.as1
    public final Map g() {
        as1 as1Var = this.o0;
        return as1Var == null ? Collections.EMPTY_MAP : as1Var.g();
    }

    @Override // defpackage.as1
    public final long j(hs1 hs1Var) {
        as1 as1Var;
        w02.L(this.o0 == null);
        Uri uri = hs1Var.a;
        String scheme = uri.getScheme();
        String str = ao9.a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.X;
        if (zIsEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.h0 == null) {
                    no2 no2Var = new no2(false);
                    this.h0 = no2Var;
                    a(no2Var);
                }
                as1Var = this.h0;
                this.o0 = as1Var;
            } else {
                if (this.i0 == null) {
                    xw xwVar = new xw(context);
                    this.i0 = xwVar;
                    a(xwVar);
                }
                as1Var = this.i0;
                this.o0 = as1Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.i0 == null) {
                xw xwVar2 = new xw(context);
                this.i0 = xwVar2;
                a(xwVar2);
            }
            as1Var = this.i0;
            this.o0 = as1Var;
        } else if ("content".equals(scheme)) {
            if (this.j0 == null) {
                aj1 aj1Var = new aj1(context);
                this.j0 = aj1Var;
                a(aj1Var);
            }
            as1Var = this.j0;
            this.o0 = as1Var;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            as1 as1Var2 = this.Z;
            if (zEquals) {
                as1Var = this.k0;
                if (as1Var == null) {
                    try {
                        as1 as1Var3 = (as1) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.k0 = as1Var3;
                        a(as1Var3);
                    } catch (ClassNotFoundException unused) {
                        r55.p0("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        df5.p("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    as1 as1Var4 = this.k0;
                    if (as1Var4 == null) {
                        this.k0 = as1Var2;
                    } else {
                        as1Var2 = as1Var4;
                    }
                    as1Var = as1Var2;
                }
                this.o0 = as1Var;
            } else if ("udp".equals(scheme)) {
                if (this.l0 == null) {
                    oi9 oi9Var = new oi9();
                    this.l0 = oi9Var;
                    a(oi9Var);
                }
                as1Var = this.l0;
                this.o0 = as1Var;
            } else if ("data".equals(scheme)) {
                if (this.m0 == null) {
                    xr1 xr1Var = new xr1(false);
                    this.m0 = xr1Var;
                    a(xr1Var);
                }
                as1Var = this.m0;
                this.o0 = as1Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.n0 == null) {
                    q67 q67Var = new q67(context);
                    this.n0 = q67Var;
                    a(q67Var);
                }
                as1Var = this.n0;
                this.o0 = as1Var;
            } else {
                this.o0 = as1Var2;
                as1Var = as1Var2;
            }
        }
        return as1Var.j(hs1Var);
    }

    @Override // defpackage.wr1
    public final int read(byte[] bArr, int i, int i2) {
        as1 as1Var = this.o0;
        as1Var.getClass();
        return as1Var.read(bArr, i, i2);
    }

    @Override // defpackage.as1
    public final Uri x() {
        as1 as1Var = this.o0;
        if (as1Var == null) {
            return null;
        }
        return as1Var.x();
    }

    @Override // defpackage.as1
    public final void y(wu1 wu1Var) {
        wu1Var.getClass();
        this.Z.y(wu1Var);
        this.Y.add(wu1Var);
        b(this.h0, wu1Var);
        b(this.i0, wu1Var);
        b(this.j0, wu1Var);
        b(this.k0, wu1Var);
        b(this.l0, wu1Var);
        b(this.m0, wu1Var);
        b(this.n0, wu1Var);
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gl3 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final fl3 j;
    public boolean k;

    public gl3(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        long jD = (i2 & 32) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j;
        int i3 = (i2 & 64) != 0 ? 5 : i;
        boolean z2 = (i2 & 128) != 0 ? false : z;
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = jD;
        this.g = i3;
        this.h = z2;
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        fl3 fl3Var = new fl3(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.j = fl3Var;
        arrayList.add(fl3Var);
    }

    public static void b(gl3 gl3Var, String str, float f, List list, int i) {
        if ((i & 1) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i & 128) != 0) {
            f = 0.0f;
        }
        float f2 = f;
        if ((i & 256) != 0) {
            list = ge2.X;
        }
        gl3Var.a(str2, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, f2, list);
    }

    public static void c(gl3 gl3Var, List list, int i, nf0 nf0Var, nf0 nf0Var2, float f, int i2, int i3, float f2, int i4) {
        int i5 = (i4 & 2) != 0 ? 0 : i;
        nf0 nf0Var3 = (i4 & 8) != 0 ? null : nf0Var;
        nf0 nf0Var4 = (i4 & 32) != 0 ? null : nf0Var2;
        float f3 = (i4 & 128) != 0 ? 0.0f : f;
        int i6 = (i4 & 256) != 0 ? 0 : i2;
        int i7 = (i4 & 512) != 0 ? 0 : i3;
        float f4 = (i4 & 1024) != 0 ? 4.0f : f2;
        if (gl3Var.k) {
            gq3.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ((fl3) gl3Var.i.get(r0.size() - 1)).j.add(new to9("", list, i5, nf0Var3, 1.0f, nf0Var4, 1.0f, f3, i6, i7, f4, 0.0f, 1.0f, 0.0f));
    }

    public final void a(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list) {
        if (this.k) {
            gq3.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        this.i.add(new fl3(str, f, f2, f3, f4, f5, f6, f7, list, 512));
    }

    public final hl3 d() {
        if (this.k) {
            gq3.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while (this.i.size() > 1) {
            e();
        }
        fl3 fl3Var = this.j;
        hl3 hl3Var = new hl3(this.a, this.b, this.c, this.d, this.e, new qo9(fl3Var.a, fl3Var.b, fl3Var.c, fl3Var.d, fl3Var.e, fl3Var.f, fl3Var.g, fl3Var.h, fl3Var.i, fl3Var.j), this.f, this.g, this.h);
        this.k = true;
        return hl3Var;
    }

    public final void e() {
        if (this.k) {
            gq3.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ArrayList arrayList = this.i;
        fl3 fl3Var = (fl3) arrayList.remove(arrayList.size() - 1);
        ((fl3) arrayList.get(arrayList.size() - 1)).j.add(new qo9(fl3Var.a, fl3Var.b, fl3Var.c, fl3Var.d, fl3Var.e, fl3Var.f, fl3Var.g, fl3Var.h, fl3Var.i, fl3Var.j));
    }
}

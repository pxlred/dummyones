package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k32 {
    public final String a;
    public final long[] b = new long[2];
    public final ArrayList c = new ArrayList(2);
    public final ArrayList d = new ArrayList(2);
    public boolean e;
    public boolean f;
    public eq2 g;
    public int h;
    public final /* synthetic */ n32 i;

    public k32(n32 n32Var, String str) {
        this.i = n32Var;
        this.a = str;
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i = 0; i < 2; i++) {
            sb.append(i);
            this.c.add(this.i.X.e(sb.toString()));
            sb.append(".tmp");
            this.d.add(this.i.X.e(sb.toString()));
            sb.setLength(length);
        }
    }

    public final l32 a() {
        if (!this.e || this.g != null || this.f) {
            return null;
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            n32 n32Var = this.i;
            if (i >= size) {
                this.h++;
                return new l32(n32Var, this);
            }
            if (!n32Var.u0.w((v86) arrayList.get(i))) {
                try {
                    n32Var.H(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i++;
        }
    }
}

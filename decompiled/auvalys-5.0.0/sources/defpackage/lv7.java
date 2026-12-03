package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lv7 {
    public final long a;
    public final long b;
    public final x64 c;
    public final boolean d;
    public final nu7 e;
    public final kv7 f;
    public final iu g;
    public final boolean h;
    public final cq5 i;
    public final ArrayList j;
    public int k;
    public int l;
    public int m;

    public lv7(long j, long j2, x64 x64Var, boolean z, nu7 nu7Var, kv7 kv7Var, iu iuVar, boolean z2) {
        this.a = j;
        this.b = j2;
        this.c = x64Var;
        this.d = z;
        this.e = nu7Var;
        this.f = kv7Var;
        this.g = iuVar;
        this.h = z2;
        int i = vx4.a;
        this.i = new cq5(6);
        this.j = new ArrayList();
        this.k = -1;
        this.l = -1;
        this.m = -1;
    }

    public final int a(int i, c32 c32Var, c32 c32Var2) {
        if (i == -1) {
            int iOrdinal = o32.Y(c32Var, c32Var2).ordinal();
            if (iOrdinal == 0) {
                return this.m - 1;
            }
            if (iOrdinal == 1) {
                return this.m;
            }
            if (iOrdinal != 2) {
                k91.d();
                return 0;
            }
        }
        return i;
    }
}

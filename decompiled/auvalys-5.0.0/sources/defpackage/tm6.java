package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class tm6 implements tx7, dj0 {
    public final String a;
    public final m33 b;
    public final int c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final g84 i;
    public final g84 j;
    public final g84 k;

    public tm6(String str, m33 m33Var, int i) {
        this.a = str;
        this.b = m33Var;
        this.c = i;
        String[] strArr = new String[i];
        final byte b = 0;
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.g = new boolean[i3];
        this.h = he2.X;
        f13 f13Var = new f13(this) { // from class: sm6
            public final /* synthetic */ tm6 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b2 = b;
                tm6 tm6Var = this.Y;
                switch (b2) {
                    case 0:
                        m33 m33Var2 = tm6Var.b;
                        return m33Var2 != null ? m33Var2.c() : bi1.h;
                    case 1:
                        return oz.d0(tm6Var.b != null ? new ArrayList(0) : null);
                    default:
                        return Integer.valueOf(d6.N(tm6Var, (tx7[]) tm6Var.j.getValue()));
                }
            }
        };
        fc4 fc4Var = fc4.X;
        this.i = q42.I(fc4Var, f13Var);
        final byte b2 = 1;
        this.j = q42.I(fc4Var, new f13(this) { // from class: sm6
            public final /* synthetic */ tm6 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b2;
                tm6 tm6Var = this.Y;
                switch (b22) {
                    case 0:
                        m33 m33Var2 = tm6Var.b;
                        return m33Var2 != null ? m33Var2.c() : bi1.h;
                    case 1:
                        return oz.d0(tm6Var.b != null ? new ArrayList(0) : null);
                    default:
                        return Integer.valueOf(d6.N(tm6Var, (tx7[]) tm6Var.j.getValue()));
                }
            }
        });
        final byte b3 = 2;
        this.k = q42.I(fc4Var, new f13(this) { // from class: sm6
            public final /* synthetic */ tm6 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b3;
                tm6 tm6Var = this.Y;
                switch (b22) {
                    case 0:
                        m33 m33Var2 = tm6Var.b;
                        return m33Var2 != null ? m33Var2.c() : bi1.h;
                    case 1:
                        return oz.d0(tm6Var.b != null ? new ArrayList(0) : null);
                    default:
                        return Integer.valueOf(d6.N(tm6Var, (tx7[]) tm6Var.j.getValue()));
                }
            }
        });
    }

    @Override // defpackage.tx7
    public final String a() {
        return this.a;
    }

    @Override // defpackage.dj0
    public final Set b() {
        return this.h.keySet();
    }

    @Override // defpackage.tx7
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.tx7
    public v62 e() {
        return cq8.i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tm6) {
            tx7 tx7Var = (tx7) obj;
            if (this.a.equals(tx7Var.a()) && Arrays.equals((tx7[]) this.j.getValue(), (tx7[]) ((tm6) obj).j.getValue())) {
                int iF = tx7Var.f();
                int i = this.c;
                if (i == iF) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (tt3.o0(j(i2).a(), tx7Var.j(i2).a()) && tt3.o0(j(i2).e(), tx7Var.j(i2).e())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.tx7
    public final int f() {
        return this.c;
    }

    @Override // defpackage.tx7
    public final String g(int i) {
        return this.e[i];
    }

    @Override // defpackage.tx7
    public final List getAnnotations() {
        return ge2.X;
    }

    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // defpackage.tx7
    public final List i(int i) {
        List list = this.f[i];
        return list == null ? ge2.X : list;
    }

    @Override // defpackage.tx7
    public tx7 j(int i) {
        return ((w44[]) this.i.getValue())[i].d();
    }

    @Override // defpackage.tx7
    public final boolean k(int i) {
        return this.g[i];
    }

    public final void l(String str, boolean z) {
        str.getClass();
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = map;
        }
    }

    public String toString() {
        return d6.f0(this);
    }
}

package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cu8 extends kl5 implements vn6, r02, un6 {
    public final dr5 A0;
    public jn6 B0;
    public long C0;
    public Object s0;
    public Object t0;
    public Object[] u0;
    public PointerInputEventHandler v0;
    public yi8 w0;
    public jn6 x0 = xt8.a;
    public final dr5 y0;
    public final dr5 z0;

    public cu8(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.s0 = obj;
        this.t0 = obj2;
        this.u0 = objArr;
        this.v0 = pointerInputEventHandler;
        dr5 dr5Var = new dr5(new bu8[16]);
        this.y0 = dr5Var;
        this.z0 = dr5Var;
        this.A0 = new dr5(new bu8[16]);
        this.C0 = 0L;
    }

    @Override // defpackage.un6
    public final void P(jn6 jn6Var, kn6 kn6Var, long j) {
        this.C0 = j;
        if (kn6Var == kn6.X) {
            this.x0 = jn6Var;
        }
        ek1 ek1Var = null;
        if (this.w0 == null) {
            this.w0 = rr5.Y(f1(), null, lm1.h0, new lv(this, ek1Var, (byte) 10), 1);
        }
        s1(jn6Var, kn6Var);
        List list = jn6Var.a;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                jn6Var = null;
                break;
            } else if (!s22.s((rn6) list.get(i))) {
                break;
            } else {
                i++;
            }
        }
        this.B0 = jn6Var;
    }

    @Override // defpackage.un6
    public final void V0() {
        t1();
    }

    @Override // defpackage.un6
    public final void Z() {
        jn6 jn6Var = this.B0;
        if (jn6Var == null) {
            return;
        }
        List list = jn6Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((rn6) list.get(i)).d) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    rn6 rn6Var = (rn6) list.get(i2);
                    long j = rn6Var.a;
                    long j2 = rn6Var.c;
                    long j3 = rn6Var.b;
                    float f = rn6Var.e;
                    boolean z = rn6Var.d;
                    arrayList.add(new rn6(j, j3, j2, false, f, j3, j2, z, z, rn6Var.i, 0L, 1.0f, 0L));
                }
                jn6 jn6Var2 = new jn6(arrayList, null);
                this.x0 = jn6Var2;
                s1(jn6Var2, kn6.X);
                s1(jn6Var2, kn6.Y);
                s1(jn6Var2, kn6.Z);
                this.B0 = null;
                return;
            }
        }
    }

    @Override // defpackage.r02
    public final float a() {
        return eh9.A0(this).C0.a();
    }

    @Override // defpackage.kl5
    public final void k1() {
        t1();
    }

    @Override // defpackage.b02, defpackage.un6
    public final void l() {
        t1();
    }

    public final Object r1(v13 v13Var, ek1 ek1Var) {
        dt0 dt0Var = new dt0(1, a52.N(ek1Var));
        dt0Var.q();
        bu8 bu8Var = new bu8(this, dt0Var);
        synchronized (this.z0) {
            this.y0.b(bu8Var);
            new wm7(a52.N(a52.u(bu8Var, bu8Var, v13Var))).u(dj9.a);
        }
        dt0Var.s(new kk(bu8Var, (byte) 11));
        return dt0Var.o();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004c A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:6:0x000d, B:13:0x001b, B:14:0x0020, B:17:0x0023, B:20:0x002f, B:22:0x0037, B:24:0x003b, B:25:0x0040, B:26:0x0043, B:28:0x004c, B:30:0x0054, B:32:0x0058), top: B:41:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s1(jn6 jn6Var, kn6 kn6Var) {
        int i;
        int i2;
        dt0 dt0Var;
        dt0 dt0Var2;
        synchronized (this.z0) {
            dr5 dr5Var = this.A0;
            dr5Var.c(dr5Var.Z, this.y0);
        }
        try {
            int iOrdinal = kn6Var.ordinal();
            if (iOrdinal == 0) {
                dr5 dr5Var2 = this.A0;
                Object[] objArr = dr5Var2.X;
                i = dr5Var2.Z;
                for (i2 = 0; i2 < i; i2++) {
                    bu8 bu8Var = (bu8) objArr[i2];
                    if (kn6Var == bu8Var.h0 && (dt0Var = bu8Var.Z) != null) {
                        bu8Var.Z = null;
                        dt0Var.u(jn6Var);
                    }
                }
            } else if (iOrdinal == 1) {
                dr5 dr5Var3 = this.A0;
                int i3 = dr5Var3.Z - 1;
                Object[] objArr2 = dr5Var3.X;
                if (i3 < objArr2.length) {
                    while (i3 >= 0) {
                        bu8 bu8Var2 = (bu8) objArr2[i3];
                        if (kn6Var == bu8Var2.h0 && (dt0Var2 = bu8Var2.Z) != null) {
                            bu8Var2.Z = null;
                            dt0Var2.u(jn6Var);
                        }
                        i3--;
                    }
                }
            } else {
                if (iOrdinal != 2) {
                    throw new id1();
                }
                dr5 dr5Var22 = this.A0;
                Object[] objArr3 = dr5Var22.X;
                i = dr5Var22.Z;
                while (i2 < i) {
                }
            }
            this.A0.g();
        } catch (Throwable th) {
            this.A0.g();
            throw th;
        }
    }

    public final void t1() {
        yi8 yi8Var = this.w0;
        if (yi8Var != null) {
            yi8Var.i(new ol5("Pointer input was reset", (byte) 1));
            this.w0 = null;
        }
    }

    @Override // defpackage.r02
    public final float w0() {
        return eh9.A0(this).C0.w0();
    }
}

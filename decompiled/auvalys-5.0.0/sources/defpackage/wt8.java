package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wt8 extends pl5 {
    public final Object b;
    public final Object c;
    public final Object[] d;
    public final PointerInputEventHandler e;

    public wt8(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler, int i) {
        obj = (i & 1) != 0 ? null : obj;
        obj2 = (i & 2) != 0 ? null : obj2;
        objArr = (i & 4) != 0 ? null : objArr;
        this.b = obj;
        this.c = obj2;
        this.d = objArr;
        this.e = pointerInputEventHandler;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new cu8(this.b, this.c, this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt8)) {
            return false;
        }
        wt8 wt8Var = (wt8) obj;
        if (!tt3.o0(this.b, wt8Var.b) || !tt3.o0(this.c, wt8Var.c)) {
            return false;
        }
        Object[] objArr = wt8Var.d;
        Object[] objArr2 = this.d;
        if (objArr2 != null) {
            if (objArr == null || !Arrays.equals(objArr2, objArr)) {
                return false;
            }
        } else if (objArr != null) {
            return false;
        }
        return this.e == wt8Var.e;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        cu8 cu8Var = (cu8) kl5Var;
        Object obj = cu8Var.s0;
        Object obj2 = this.b;
        boolean z = !tt3.o0(obj, obj2);
        cu8Var.s0 = obj2;
        Object obj3 = cu8Var.t0;
        Object obj4 = this.c;
        if (!tt3.o0(obj3, obj4)) {
            z = true;
        }
        cu8Var.t0 = obj4;
        Object[] objArr = cu8Var.u0;
        Object[] objArr2 = this.d;
        if (objArr != null && objArr2 == null) {
            z = true;
        }
        if (objArr == null && objArr2 != null) {
            z = true;
        }
        if (objArr != null && objArr2 != null && !Arrays.equals(objArr2, objArr)) {
            z = true;
        }
        cu8Var.u0 = objArr2;
        Class<?> cls = cu8Var.v0.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.e;
        if (cls == pointerInputEventHandler.getClass() ? z : true) {
            cu8Var.t1();
        }
        cu8Var.v0 = pointerInputEventHandler;
    }

    public final int hashCode() {
        Object obj = this.b;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.c;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.d;
        return this.e.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }
}

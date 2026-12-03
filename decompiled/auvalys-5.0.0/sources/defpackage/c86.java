package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c86 extends zj8 implements Parcelable, l98, pj8, zq5 {
    public static final Parcelable.Creator<c86> CREATOR = new m9((byte) 18);
    public k98 Y;

    public c86(long j) {
        z88 z88VarH = g98.h();
        k98 k98Var = new k98(z88VarH.g(), j);
        if (!(z88VarH instanceof h53)) {
            k98Var.b = new k98(1L, j);
        }
        this.Y = k98Var;
    }

    @Override // defpackage.yj8
    public final bk8 a() {
        return this.Y;
    }

    @Override // defpackage.yj8
    public final bk8 b(bk8 bk8Var, bk8 bk8Var2, bk8 bk8Var3) {
        if (((k98) bk8Var2).c == ((k98) bk8Var3).c) {
            return bk8Var2;
        }
        return null;
    }

    @Override // defpackage.l98
    public final n98 d() {
        return s57.J0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.yj8
    public final void e(bk8 bk8Var) {
        this.Y = (k98) bk8Var;
    }

    @Override // defpackage.pj8
    public final Object getValue() {
        return Long.valueOf(h());
    }

    public final long h() {
        return ((k98) g98.s(this.Y, this)).c;
    }

    public final void i(long j) {
        z88 z88VarH;
        k98 k98Var = (k98) g98.g(this.Y, this);
        if (k98Var.c != j) {
            k98 k98Var2 = this.Y;
            synchronized (g98.c) {
                z88VarH = g98.h();
                ((k98) g98.n(k98Var2, this, z88VarH, k98Var)).c = j;
            }
            g98.l(z88VarH, this);
        }
    }

    @Override // defpackage.zq5
    public final void setValue(Object obj) {
        i(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((k98) g98.g(this.Y, this)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(h());
    }
}

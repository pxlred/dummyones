package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b86 extends zj8 implements Parcelable, l98, pj8, zq5 {
    public static final Parcelable.Creator<b86> CREATOR = new m9((byte) 17);
    public j98 Y;

    public b86(int i) {
        z88 z88VarH = g98.h();
        j98 j98Var = new j98(z88VarH.g(), i);
        if (!(z88VarH instanceof h53)) {
            j98Var.b = new j98(1L, i);
        }
        this.Y = j98Var;
    }

    @Override // defpackage.yj8
    public final bk8 a() {
        return this.Y;
    }

    @Override // defpackage.yj8
    public final bk8 b(bk8 bk8Var, bk8 bk8Var2, bk8 bk8Var3) {
        if (((j98) bk8Var2).c == ((j98) bk8Var3).c) {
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
        this.Y = (j98) bk8Var;
    }

    @Override // defpackage.pj8
    public final Object getValue() {
        return Integer.valueOf(h());
    }

    public final int h() {
        return ((j98) g98.s(this.Y, this)).c;
    }

    public final void i(int i) {
        z88 z88VarH;
        j98 j98Var = (j98) g98.g(this.Y, this);
        if (j98Var.c != i) {
            j98 j98Var2 = this.Y;
            synchronized (g98.c) {
                z88VarH = g98.h();
                ((j98) g98.n(j98Var2, this, z88VarH, j98Var)).c = i;
            }
            g98.l(z88VarH, this);
        }
    }

    @Override // defpackage.zq5
    public final void setValue(Object obj) {
        i(((Number) obj).intValue());
    }

    public final String toString() {
        return u06.j(((j98) g98.g(this.Y, this)).c, hashCode(), "MutableIntState(value=", ")@");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(h());
    }
}

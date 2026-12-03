package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a86 extends zj8 implements Parcelable, l98, pj8, zq5 {
    public static final Parcelable.Creator<a86> CREATOR = new m9((byte) 16);
    public i98 Y;

    public a86(float f) {
        z88 z88VarH = g98.h();
        i98 i98Var = new i98(z88VarH.g(), f);
        if (!(z88VarH instanceof h53)) {
            i98Var.b = new i98(1L, f);
        }
        this.Y = i98Var;
    }

    @Override // defpackage.yj8
    public final bk8 a() {
        return this.Y;
    }

    @Override // defpackage.yj8
    public final bk8 b(bk8 bk8Var, bk8 bk8Var2, bk8 bk8Var3) {
        if (((i98) bk8Var2).c == ((i98) bk8Var3).c) {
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
        this.Y = (i98) bk8Var;
    }

    @Override // defpackage.pj8
    public final Object getValue() {
        return Float.valueOf(h());
    }

    public final float h() {
        return ((i98) g98.s(this.Y, this)).c;
    }

    public final void i(float f) {
        z88 z88VarH;
        i98 i98Var = (i98) g98.g(this.Y, this);
        if (i98Var.c == f) {
            return;
        }
        i98 i98Var2 = this.Y;
        synchronized (g98.c) {
            z88VarH = g98.h();
            ((i98) g98.n(i98Var2, this, z88VarH, i98Var)).c = f;
        }
        g98.l(z88VarH, this);
    }

    @Override // defpackage.zq5
    public final void setValue(Object obj) {
        i(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((i98) g98.g(this.Y, this)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(h());
    }
}

package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e86 extends zj8 implements Parcelable, l98 {
    public static final Parcelable.Creator<e86> CREATOR = new d86(0);
    public final n98 Y;
    public m98 Z;

    public e86(Object obj, n98 n98Var) {
        this.Y = n98Var;
        z88 z88VarH = g98.h();
        m98 m98Var = new m98(z88VarH.g(), obj);
        if (!(z88VarH instanceof h53)) {
            m98Var.b = new m98(1L, obj);
        }
        this.Z = m98Var;
    }

    @Override // defpackage.yj8
    public final bk8 a() {
        return this.Z;
    }

    @Override // defpackage.yj8
    public final bk8 b(bk8 bk8Var, bk8 bk8Var2, bk8 bk8Var3) {
        if (this.Y.e(((m98) bk8Var2).c, ((m98) bk8Var3).c)) {
            return bk8Var2;
        }
        return null;
    }

    @Override // defpackage.l98
    public final n98 d() {
        return this.Y;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.yj8
    public final void e(bk8 bk8Var) {
        this.Z = (m98) bk8Var;
    }

    @Override // defpackage.pj8
    public final Object getValue() {
        return ((m98) g98.s(this.Z, this)).c;
    }

    @Override // defpackage.zq5
    public final void setValue(Object obj) {
        z88 z88VarH;
        m98 m98Var = (m98) g98.g(this.Z, this);
        if (this.Y.e(m98Var.c, obj)) {
            return;
        }
        m98 m98Var2 = this.Z;
        synchronized (g98.c) {
            z88VarH = g98.h();
            ((m98) g98.n(m98Var2, this, z88VarH, m98Var)).c = obj;
        }
        g98.l(z88VarH, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((m98) g98.g(this.Z, this)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        js5 js5Var = js5.Z;
        n98 n98Var = this.Y;
        if (tt3.o0(n98Var, js5Var)) {
            i2 = 0;
        } else if (tt3.o0(n98Var, s57.J0)) {
            i2 = 1;
        } else {
            if (!tt3.o0(n98Var, s57.i0)) {
                qi0.p("Only known types of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}

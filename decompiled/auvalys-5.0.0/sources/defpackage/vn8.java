package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vn8 implements Comparable, Parcelable {
    public static final Parcelable.Creator<vn8> CREATOR = new m9((byte) 26);
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public final int X;
    public final int Y;
    public final int Z;

    static {
        String str = ao9.a;
        h0 = Integer.toString(0, 36);
        i0 = Integer.toString(1, 36);
        j0 = Integer.toString(2, 36);
    }

    public vn8(Parcel parcel) {
        this.X = parcel.readInt();
        this.Y = parcel.readInt();
        this.Z = parcel.readInt();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        vn8 vn8Var = (vn8) obj;
        int i = this.X - vn8Var.X;
        return (i == 0 && (i = this.Y - vn8Var.Y) == 0) ? this.Z - vn8Var.Z : i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vn8.class == obj.getClass()) {
            vn8 vn8Var = (vn8) obj;
            if (this.X == vn8Var.X && this.Y == vn8Var.Y && this.Z == vn8Var.Z) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.X * 31) + this.Y) * 31) + this.Z;
    }

    public final String toString() {
        return this.X + "." + this.Y + "." + this.Z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.X);
        parcel.writeInt(this.Y);
        parcel.writeInt(this.Z);
    }

    public vn8(int i, int i2, int i3) {
        this.X = i;
        this.Y = i2;
        this.Z = i3;
    }
}

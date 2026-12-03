package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z92 implements Comparator, Parcelable {
    public static final Parcelable.Creator<z92> CREATOR = new m9((byte) 2);
    public final y92[] X;
    public int Y;
    public final String Z;
    public final int h0;

    public z92(Parcel parcel) {
        this.Z = parcel.readString();
        y92[] y92VarArr = (y92[]) parcel.createTypedArray(y92.CREATOR);
        String str = ao9.a;
        this.X = y92VarArr;
        this.h0 = y92VarArr.length;
    }

    public final z92 a(String str) {
        return Objects.equals(this.Z, str) ? this : new z92(str, false, this.X);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        y92 y92Var = (y92) obj;
        y92 y92Var2 = (y92) obj2;
        UUID uuid = di0.b;
        return uuid.equals(y92Var.Y) ? uuid.equals(y92Var2.Y) ? 0 : 1 : y92Var.Y.compareTo(y92Var2.Y);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z92.class == obj.getClass()) {
            z92 z92Var = (z92) obj;
            if (Objects.equals(this.Z, z92Var.Z) && Arrays.equals(this.X, z92Var.X)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.Y;
        if (i != 0) {
            return i;
        }
        String str = this.Z;
        int iHashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.X);
        this.Y = iHashCode;
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.Z);
        parcel.writeTypedArray(this.X, 0);
    }

    public z92(String str, boolean z, y92... y92VarArr) {
        this.Z = str;
        y92VarArr = z ? (y92[]) y92VarArr.clone() : y92VarArr;
        this.X = y92VarArr;
        this.h0 = y92VarArr.length;
        Arrays.sort(y92VarArr, this);
    }
}

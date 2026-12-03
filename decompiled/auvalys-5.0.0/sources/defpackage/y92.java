package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y92 implements Parcelable {
    public static final Parcelable.Creator<y92> CREATOR = new m9((byte) 3);
    public int X;
    public final UUID Y;
    public final String Z;
    public final String h0;
    public final byte[] i0;

    public y92(Parcel parcel) {
        this.Y = new UUID(parcel.readLong(), parcel.readLong());
        this.Z = parcel.readString();
        String string = parcel.readString();
        String str = ao9.a;
        this.h0 = string;
        this.i0 = parcel.createByteArray();
    }

    public final boolean a(UUID uuid) {
        UUID uuid2 = di0.b;
        UUID uuid3 = this.Y;
        return uuid2.equals(uuid3) || uuid.equals(uuid3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y92)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        y92 y92Var = (y92) obj;
        return Objects.equals(this.Z, y92Var.Z) && Objects.equals(this.h0, y92Var.h0) && Objects.equals(this.Y, y92Var.Y) && Arrays.equals(this.i0, y92Var.i0);
    }

    public final int hashCode() {
        int i = this.X;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.Y.hashCode() * 31;
        String str = this.Z;
        int iHashCode2 = Arrays.hashCode(this.i0) + u06.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.h0);
        this.X = iHashCode2;
        return iHashCode2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        UUID uuid = this.Y;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.Z);
        parcel.writeString(this.h0);
        parcel.writeByteArray(this.i0);
    }

    public y92(UUID uuid, String str, String str2, byte[] bArr) {
        uuid.getClass();
        this.Y = uuid;
        this.Z = str;
        str2.getClass();
        this.h0 = tj5.k(str2);
        this.i0 = bArr;
    }
}

package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m85 implements Parcelable {
    public static final Parcelable.Creator<m85> CREATOR = new m9((byte) 5);
    public final int X;
    public final pb5 Y;

    public m85(pb5 pb5Var, int i) {
        if (TextUtils.isEmpty(pb5Var.X)) {
            qi0.n("description must have a non-empty media id");
            throw null;
        }
        this.X = i;
        this.Y = pb5Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaItem{mFlags=" + this.X + ", mDescription=" + this.Y + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.X);
        this.Y.writeToParcel(parcel, i);
    }

    public m85(Parcel parcel) {
        this.X = parcel.readInt();
        this.Y = pb5.CREATOR.createFromParcel(parcel);
    }
}

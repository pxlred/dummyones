package defpackage;

import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m67 implements Parcelable {
    public static final Parcelable.Creator<m67> CREATOR = new m9((byte) 23);
    public final int X;
    public final float Y;
    public Object Z;

    public m67(float f, int i) {
        this.X = i;
        this.Y = f;
    }

    public static m67 a(Parcelable parcelable) {
        m67 m67Var;
        m67 m67Var2 = null;
        if (parcelable != null) {
            Rating rating = (Rating) parcelable;
            int ratingStyle = rating.getRatingStyle();
            if (!rating.isRated()) {
                switch (ratingStyle) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        m67Var2 = new m67(-1.0f, ratingStyle);
                        break;
                }
            } else {
                switch (ratingStyle) {
                    case 1:
                        m67Var = new m67(rating.hasHeart() ? 1.0f : 0.0f, 1);
                        break;
                    case 2:
                        m67Var = new m67(rating.isThumbUp() ? 1.0f : 0.0f, 2);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        m67Var2 = e(rating.getStarRating(), ratingStyle);
                        break;
                    case 6:
                        m67Var2 = d(rating.getPercentRating());
                        break;
                }
                m67Var2 = m67Var;
            }
            m67Var2.getClass();
            m67Var2.Z = parcelable;
        }
        return m67Var2;
    }

    public static m67 d(float f) {
        if (f >= 0.0f && f <= 100.0f) {
            return new m67(f, 6);
        }
        r55.M("Rating", "Invalid percentage-based rating value");
        return null;
    }

    public static m67 e(float f, int i) {
        float f2;
        if (i == 3) {
            f2 = 3.0f;
        } else if (i == 4) {
            f2 = 4.0f;
        } else {
            if (i != 5) {
                r55.M("Rating", "Invalid rating style (" + i + ") for a star rating");
                return null;
            }
            f2 = 5.0f;
        }
        if (f >= 0.0f && f <= f2) {
            return new m67(f, i);
        }
        r55.M("Rating", "Trying to set out of range star-based rating");
        return null;
    }

    public final float b() {
        int i = this.X;
        if ((i == 3 || i == 4 || i == 5) && c()) {
            return this.Y;
        }
        return -1.0f;
    }

    public final boolean c() {
        return this.Y >= 0.0f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.X;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.X);
        sb.append(" rating=");
        float f = this.Y;
        sb.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.X);
        parcel.writeFloat(this.Y);
    }
}

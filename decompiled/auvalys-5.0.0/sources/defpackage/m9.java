package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import defpackage.m9;
import defpackage.u06;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m9 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ m9(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        zh3 zh3Var = null;
        Bundle bundle = null;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new n9(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 1:
                return new ow1(parcel.readInt());
            case 2:
                return new z92(parcel);
            case 3:
                return new y92(parcel);
            case 4:
                parcel.getClass();
                return new vs3(parcel);
            case 5:
                return new m85(parcel);
            case 6:
                return new MediaBrowserCompat$MediaItem(parcel);
            case 7:
                return pb5.a((MediaDescription) MediaDescription.CREATOR.createFromParcel(parcel));
            case 8:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                String strG = nb5.g(mediaDescription);
                CharSequence charSequenceI = nb5.i(mediaDescription);
                CharSequence charSequenceH = nb5.h(mediaDescription);
                CharSequence charSequenceC = nb5.c(mediaDescription);
                Bitmap bitmapE = nb5.e(mediaDescription);
                Uri uriF = nb5.f(mediaDescription);
                Bundle bundleD = nb5.d(mediaDescription);
                if (bundleD != null) {
                    bundleD = yd5.P(bundleD);
                }
                Uri uriA = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
                if (uriA == null) {
                    bundle = bundleD;
                } else if (!bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleD.size() != 2) {
                    bundleD.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle = bundleD;
                }
                if (uriA == null) {
                    uriA = ob5.a(mediaDescription);
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(strG, charSequenceI, charSequenceH, charSequenceC, bitmapE, uriF, bundle, uriA);
                mediaDescriptionCompat.m0 = mediaDescription;
                return mediaDescriptionCompat;
            case 9:
                return new xc5(parcel);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new MediaMetadataCompat(parcel);
            case DictionaryEntry.READING /* 11 */:
                return new vd5(parcel);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new Parcelable(parcel) { // from class: android.support.v4.media.session.MediaSessionCompat$QueueItem
                    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new m9(12);
                    public final MediaDescriptionCompat X;
                    public final long Y;

                    {
                        this.X = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        this.Y = parcel.readLong();
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
                        sb.append(this.X);
                        sb.append(", Id=");
                        return u06.q(sb, this.Y, " }");
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        this.X.writeToParcel(parcel2, i);
                        parcel2.writeLong(this.Y);
                    }
                };
            case 13:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new wd5(token, null);
            case 14:
                final Parcelable parcelable = parcel.readParcelable(null);
                return new Parcelable(parcelable) { // from class: android.support.v4.media.session.MediaSessionCompat$Token
                    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new m9(14);
                    public final Object X = new Object();
                    public final Object Y;

                    {
                        this.Y = parcelable;
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof MediaSessionCompat$Token)) {
                            return false;
                        }
                        Object obj2 = ((MediaSessionCompat$Token) obj).Y;
                        Object obj3 = this.Y;
                        if (obj3 == null) {
                            return obj2 == null;
                        }
                        if (obj2 == null) {
                            return false;
                        }
                        return obj3.equals(obj2);
                    }

                    public final int hashCode() {
                        Object obj = this.Y;
                        if (obj == null) {
                            return 0;
                        }
                        return obj.hashCode();
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        parcel2.writeParcelable((Parcelable) this.Y, i);
                    }
                };
            case 15:
                return new ParcelImpl(parcel);
            case 16:
                return new a86(parcel.readFloat());
            case 17:
                return new b86(parcel.readInt());
            case 18:
                return new c86(parcel.readLong());
            case 19:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.X = parcel.readInt();
                parcelableVolumeInfo.Z = parcel.readInt();
                parcelableVolumeInfo.h0 = parcel.readInt();
                parcelableVolumeInfo.i0 = parcel.readInt();
                parcelableVolumeInfo.Y = parcel.readInt();
                return parcelableVolumeInfo;
            case 20:
                return new zg6(parcel);
            case 21:
                return new PlaybackStateCompat(parcel);
            case 22:
                return new yg6(parcel);
            case 23:
                return new m67(parcel.readFloat(), parcel.readInt());
            case 24:
                return new RatingCompat(parcel.readFloat(), parcel.readInt());
            case 25:
                ch7 ch7Var = new ch7();
                IBinder strongBinder = parcel.readStrongBinder();
                int i = bh7.h;
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(zh3.f);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof zh3)) {
                        yh3 yh3Var = new yh3();
                        yh3Var.g = strongBinder;
                        zh3Var = yh3Var;
                    } else {
                        zh3Var = (zh3) iInterfaceQueryLocalInterface;
                    }
                }
                ch7Var.X = zh3Var;
                return ch7Var;
            default:
                return new vn8(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new n9[i];
            case 1:
                return new ow1[i];
            case 2:
                return new z92[i];
            case 3:
                return new y92[i];
            case 4:
                return new vs3[i];
            case 5:
                return new m85[i];
            case 6:
                return new MediaBrowserCompat$MediaItem[i];
            case 7:
                return new pb5[i];
            case 8:
                return new MediaDescriptionCompat[i];
            case 9:
                return new xc5[i];
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new MediaMetadataCompat[i];
            case DictionaryEntry.READING /* 11 */:
                return new vd5[i];
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new MediaSessionCompat$QueueItem[i];
            case 13:
                return new wd5[i];
            case 14:
                return new MediaSessionCompat$Token[i];
            case 15:
                return new ParcelImpl[i];
            case 16:
                return new a86[i];
            case 17:
                return new b86[i];
            case 18:
                return new c86[i];
            case 19:
                return new ParcelableVolumeInfo[i];
            case 20:
                return new zg6[i];
            case 21:
                return new PlaybackStateCompat[i];
            case 22:
                return new yg6[i];
            case 23:
                return new m67[i];
            case 24:
                return new RatingCompat[i];
            case 25:
                return new ch7[i];
            default:
                return new vn8[i];
        }
    }
}

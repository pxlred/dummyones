package defpackage;

import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xc5 implements Parcelable {
    public static final Parcelable.Creator<xc5> CREATOR;
    public static final ot h0;
    public static final String[] i0;
    public final Bundle X;
    public MediaMetadata Y;
    public byte[] Z;

    static {
        ot otVar = new ot();
        h0 = otVar;
        otVar.put("android.media.metadata.TITLE", 1);
        otVar.put("android.media.metadata.ARTIST", 1);
        otVar.put("android.media.metadata.DURATION", 0);
        otVar.put("android.media.metadata.ALBUM", 1);
        otVar.put("android.media.metadata.AUTHOR", 1);
        otVar.put("android.media.metadata.WRITER", 1);
        otVar.put("android.media.metadata.COMPOSER", 1);
        otVar.put("android.media.metadata.COMPILATION", 1);
        otVar.put("android.media.metadata.DATE", 1);
        otVar.put("android.media.metadata.YEAR", 0);
        otVar.put("android.media.metadata.GENRE", 1);
        otVar.put("android.media.metadata.TRACK_NUMBER", 0);
        otVar.put("android.media.metadata.NUM_TRACKS", 0);
        otVar.put("android.media.metadata.DISC_NUMBER", 0);
        otVar.put("android.media.metadata.ALBUM_ARTIST", 1);
        otVar.put("android.media.metadata.ART", 2);
        otVar.put("android.media.metadata.ART_URI", 1);
        otVar.put("android.media.metadata.ALBUM_ART", 2);
        otVar.put("android.media.metadata.ALBUM_ART_URI", 1);
        otVar.put("android.media.metadata.USER_RATING", 3);
        otVar.put("android.media.metadata.RATING", 3);
        otVar.put("android.media.metadata.DISPLAY_TITLE", 1);
        otVar.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        otVar.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        otVar.put("android.media.metadata.DISPLAY_ICON", 2);
        otVar.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        otVar.put("android.media.metadata.MEDIA_ID", 1);
        otVar.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        otVar.put("android.media.metadata.MEDIA_URI", 1);
        otVar.put("android.media.metadata.ADVERTISEMENT", 0);
        otVar.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        i0 = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION"};
        CREATOR = new m9((byte) 9);
    }

    public xc5(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.X = bundle2;
        ClassLoader classLoader = xd5.class.getClassLoader();
        classLoader.getClass();
        bundle2.setClassLoader(classLoader);
    }

    public final long a(String str) {
        return this.X.getLong(str, 0L);
    }

    public final Bitmap b() {
        String[] strArr = {"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ALBUM_ART", "android.media.metadata.ART"};
        for (int i = 0; i < 3; i++) {
            String str = strArr[i];
            Bundle bundle = this.X;
            if (bundle.containsKey(str)) {
                try {
                    return (Bitmap) bundle.getParcelable(str);
                } catch (Exception e) {
                    r55.q0("MediaMetadata", "Failed to retrieve a key as Bitmap.", e);
                    return null;
                }
            }
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.X);
    }

    public xc5(Parcel parcel) {
        Bundle bundle = parcel.readBundle(xd5.class.getClassLoader());
        bundle.getClass();
        this.X = bundle;
    }
}

package androidx.media3.session;

import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.BundleListRetriever;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaLibraryService;
import coil3.util.UtilsKt;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class LibraryResult {
    public static final String FIELD_COMPLETION_TIME_MS;
    public static final String FIELD_PARAMS;
    public static final String FIELD_RESULT_CODE;
    public static final String FIELD_SESSION_ERROR;
    public static final String FIELD_VALUE;
    public static final String FIELD_VALUE_TYPE;
    public final long completionTimeMs;
    public final MediaLibraryService.LibraryParams params;
    public final int resultCode;
    public final SessionError sessionError;
    public final Object value;
    public final int valueType;

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_RESULT_CODE = Integer.toString(0, 36);
        FIELD_COMPLETION_TIME_MS = Integer.toString(1, 36);
        FIELD_PARAMS = Integer.toString(2, 36);
        FIELD_VALUE = Integer.toString(3, 36);
        FIELD_VALUE_TYPE = Integer.toString(4, 36);
        FIELD_SESSION_ERROR = Integer.toString(5, 36);
    }

    public LibraryResult(int i, long j, MediaLibraryService.LibraryParams libraryParams, SessionError sessionError, Object obj, int i2) {
        this.resultCode = i;
        this.completionTimeMs = j;
        this.params = libraryParams;
        this.sessionError = sessionError;
        this.value = obj;
        this.valueType = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LibraryResult fromUnknownBundle(int i, Bundle bundle) {
        SessionError sessionError;
        SessionError sessionError2;
        int i2;
        int i3 = bundle.getInt(FIELD_RESULT_CODE, 0);
        long j = bundle.getLong(FIELD_COMPLETION_TIME_MS, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(FIELD_PARAMS);
        Object objFromBundle = null;
        MediaLibraryService.LibraryParams libraryParamsFromBundle = bundle2 == null ? null : MediaLibraryService.LibraryParams.fromBundle(bundle2);
        Bundle bundle3 = bundle.getBundle(FIELD_SESSION_ERROR);
        if (bundle3 != null) {
            sessionError2 = SessionError.fromBundle(bundle3);
        } else {
            if (i3 == 0) {
                sessionError = null;
                i2 = bundle.getInt(FIELD_VALUE_TYPE);
                if (i2 != 1) {
                    String str = FIELD_VALUE;
                    if (i2 == 2) {
                        Bundle bundle4 = bundle.getBundle(str);
                        if (bundle4 != null) {
                            objFromBundle = MediaItem.fromBundle(i, bundle4);
                        }
                    } else if (i2 == 3) {
                        IBinder binder = bundle.getBinder(str);
                        if (binder != null) {
                            ImmutableList list = BundleListRetriever.getList(binder);
                            ImmutableList.Builder builder = ImmutableList.builder();
                            for (int i4 = 0; i4 < list.size(); i4++) {
                                Bundle bundle5 = (Bundle) list.get(i4);
                                bundle5.getClass();
                                builder.add((Object) MediaItem.fromBundle(i, bundle5));
                            }
                            objFromBundle = builder.build();
                        }
                    } else if (i2 != 4) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m();
                        return null;
                    }
                }
                return new LibraryResult(i3, j, libraryParamsFromBundle, sessionError, objFromBundle, i2);
            }
            sessionError2 = new SessionError(i3);
        }
        sessionError = sessionError2;
        i2 = bundle.getInt(FIELD_VALUE_TYPE);
        if (i2 != 1) {
        }
        return new LibraryResult(i3, j, libraryParamsFromBundle, sessionError, objFromBundle, i2);
    }

    public static LibraryResult ofError(int i) {
        SessionError sessionError = new SessionError("no error message provided", i, Bundle.EMPTY);
        return new LibraryResult(sessionError.code, SystemClock.elapsedRealtime(), null, sessionError, null, 4);
    }

    public static LibraryResult ofItemList(List list, MediaLibraryService.LibraryParams libraryParams) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            verifyMediaItem((MediaItem) it.next());
        }
        return new LibraryResult(0, SystemClock.elapsedRealtime(), libraryParams, null, ImmutableList.copyOf((Collection) list), 3);
    }

    public static void verifyMediaItem(MediaItem mediaItem) {
        UtilsKt.checkArgument("mediaId must not be empty", !TextUtils.isEmpty(mediaItem.mediaId));
        MediaMetadata mediaMetadata = mediaItem.mediaMetadata;
        UtilsKt.checkArgument("mediaMetadata must specify isBrowsable", mediaMetadata.isBrowsable != null);
        UtilsKt.checkArgument("mediaMetadata must specify isPlayable", mediaMetadata.isPlayable != null);
    }

    public static LibraryResult ofError(int i, MediaLibraryService.LibraryParams libraryParams) {
        return new LibraryResult(i, SystemClock.elapsedRealtime(), libraryParams, new SessionError("no error message provided", i, Bundle.EMPTY), null, 4);
    }
}

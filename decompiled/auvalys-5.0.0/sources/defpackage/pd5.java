package defpackage;

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import androidx.versionedparcelable.ParcelImpl;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pd5 extends MediaSession.Callback {
    public final /* synthetic */ qd5 a;

    public pd5(qd5 qd5Var) {
        this.a = qd5Var;
    }

    public static void b(sd5 sd5Var) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        MediaSession mediaSession = sd5Var.a;
        String str = null;
        try {
            str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
        } catch (Exception e) {
            r55.N("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        sd5Var.c(new te5(str, -1, -1));
    }

    public final sd5 a() {
        sd5 sd5Var;
        qd5 qd5Var;
        synchronized (this.a.b) {
            sd5Var = (sd5) ((WeakReference) this.a.d).get();
        }
        if (sd5Var == null) {
            return null;
        }
        qd5 qd5Var2 = this.a;
        synchronized (sd5Var.d) {
            qd5Var = sd5Var.l;
        }
        if (qd5Var2 == qd5Var) {
            return sd5Var;
        }
        return null;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        rp9 rp9Var;
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        Bundle bundleK = ao9.k(bundle);
        b(sd5VarA);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    wd5 wd5Var = sd5VarA.c;
                    oh3 oh3VarA = wd5Var.a();
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", oh3VarA == null ? null : oh3VarA.asBinder());
                    synchronized (wd5Var.X) {
                        rp9Var = wd5Var.h0;
                    }
                    if (rp9Var != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(rp9Var));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (bundleK != null) {
                    this.a.c((pb5) o32.v(bundleK.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), pb5.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (bundleK != null) {
                    this.a.d((pb5) o32.v(bundleK.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), pb5.CREATOR), bundleK.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (bundleK != null) {
                    this.a.s((pb5) o32.v(bundleK.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), pb5.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                List list = sd5VarA.h;
                if (list != null && bundleK != null) {
                    int i = bundleK.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    vd5 vd5Var = (i < 0 || i >= list.size()) ? null : (vd5) list.get(i);
                    if (vd5Var != null) {
                        this.a.s(vd5Var.X);
                    }
                }
            } else {
                this.a.e(str, bundleK, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            r55.M("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCustomAction(String str, Bundle bundle) {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        Bundle bundleK = ao9.k(bundle);
        b(sd5VarA);
        try {
            boolean zEquals = str.equals("android.support.v4.media.session.action.PLAY_FROM_URI");
            qd5 qd5Var = this.a;
            if (zEquals) {
                if (bundleK != null) {
                    qd5Var.m((Uri) bundleK.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), ao9.k(bundleK.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                }
            } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                qd5Var.o();
            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                if (bundleK != null) {
                    qd5Var.p(bundleK.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), ao9.k(bundleK.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                }
            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                if (bundleK != null) {
                    qd5Var.q(bundleK.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), ao9.k(bundleK.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                }
            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                if (bundleK != null) {
                    qd5Var.r((Uri) bundleK.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), ao9.k(bundleK.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                }
            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                if (bundleK != null) {
                    bundleK.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                }
            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                if (bundleK != null) {
                    qd5Var.z(bundleK.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                }
            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                if (bundleK != null) {
                    qd5Var.A(bundleK.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                }
            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                if (bundleK != null) {
                    m67 m67Var = (m67) o32.v(bundleK.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), m67.CREATOR);
                    ao9.k(bundleK.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                    qd5Var.y(m67Var);
                }
            } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                qd5Var.f(str, bundleK);
            } else if (bundleK != null) {
                qd5Var.w(bundleK.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
            }
        } catch (BadParcelableException unused) {
            r55.M("MediaSessionCompat", "Could not unparcel the data.");
        }
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onFastForward() {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        b(sd5VarA);
        this.a.g();
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final boolean onMediaButtonEvent(Intent intent) {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return false;
        }
        b(sd5VarA);
        boolean zH = this.a.h(intent);
        sd5VarA.c(null);
        return zH || super.onMediaButtonEvent(intent);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPause() {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        b(sd5VarA);
        this.a.i();
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlay() {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        b(sd5VarA);
        this.a.j();
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromMediaId(String str, Bundle bundle) {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        Bundle bundleK = ao9.k(bundle);
        b(sd5VarA);
        this.a.k(str, bundleK);
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromSearch(String str, Bundle bundle) {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        Bundle bundleK = ao9.k(bundle);
        b(sd5VarA);
        this.a.l(str, bundleK);
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromUri(Uri uri, Bundle bundle) {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        Bundle bundleK = ao9.k(bundle);
        b(sd5VarA);
        this.a.m(uri, bundleK);
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepare() {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        b(sd5VarA);
        this.a.o();
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromMediaId(String str, Bundle bundle) {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        Bundle bundleK = ao9.k(bundle);
        b(sd5VarA);
        this.a.p(str, bundleK);
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromSearch(String str, Bundle bundle) {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        Bundle bundleK = ao9.k(bundle);
        b(sd5VarA);
        this.a.q(str, bundleK);
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromUri(Uri uri, Bundle bundle) {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        Bundle bundleK = ao9.k(bundle);
        b(sd5VarA);
        this.a.r(uri, bundleK);
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onRewind() {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        b(sd5VarA);
        this.a.t();
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSeekTo(long j) {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        b(sd5VarA);
        this.a.v(j);
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetPlaybackSpeed(float f) {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        b(sd5VarA);
        this.a.w(f);
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetRating(Rating rating) {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        b(sd5VarA);
        this.a.x(m67.a(rating));
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToNext() {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        b(sd5VarA);
        this.a.B();
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToPrevious() {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        b(sd5VarA);
        this.a.C();
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToQueueItem(long j) {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        b(sd5VarA);
        this.a.D(j);
        sd5VarA.c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onStop() {
        sd5 sd5VarA = a();
        if (sd5VarA == null) {
            return;
        }
        b(sd5VarA);
        this.a.E();
        sd5VarA.c(null);
    }
}

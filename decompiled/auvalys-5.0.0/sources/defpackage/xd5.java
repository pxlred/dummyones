package defpackage;

import android.app.PendingIntent;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.SQLException;
import android.graphics.Bitmap;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.MediaCodec;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import android.view.View;
import androidx.camera.camera2.compat.quirk.DngCreatorSizeMismatchQuirk;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xd5 implements f31, yw, sq8 {
    public static final xd5 h0;
    public final /* synthetic */ byte X;
    public Object Y;
    public Object Z;

    static {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        h0 = new xd5((Object) new h76(fValueOf2, fValueOf2), (Object) new h76(fValueOf, fValueOf), (byte) 1);
    }

    public xd5(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        sd5 sd5Var;
        this.X = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            qi0.n("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = y85.a;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (listQueryBroadcastReceivers.size() > 1) {
                r55.p0("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                r55.V("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            sd5Var = new ud5(context, bundle, str);
            this.Y = sd5Var;
        } else if (i2 >= 28) {
            sd5Var = new td5(context, bundle, str);
            this.Y = sd5Var;
        } else {
            sd5Var = new sd5(context, bundle, str);
            this.Y = sd5Var;
        }
        Looper looperMyLooper = Looper.myLooper();
        J(new od5(), new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper));
        sd5Var.a.setMediaButtonReceiver(pendingIntent);
        this.Z = new ka4(context, sd5Var.c);
    }

    public static final void Y(TreeMap treeMap, yc7 yc7Var, yy2 yy2Var, yc7 yc7Var2, long[] jArr) {
        int i = yc7Var2.X;
        if (i != 0) {
            yy2Var.x(new w41(yc7Var.X, jArr, i * 2), "plays");
            yc7Var2.X = 0;
        }
        if (treeMap.isEmpty()) {
            return;
        }
        byte b = 3;
        long[] jArr2 = new long[treeMap.size() * 3];
        int i2 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            long[] jArr3 = (long[]) entry.getValue();
            jArr2[i2] = iIntValue;
            int i3 = i2 + 2;
            jArr2[i2 + 1] = jArr3[0];
            i2 += 3;
            jArr2[i3] = jArr3[1];
        }
        yy2Var.x(new oc(yc7Var.X, jArr2, b), "old");
        treeMap.clear();
    }

    public static void e(SQLException sQLException) {
        String message = sQLException.getMessage();
        if (message == null) {
            throw sQLException;
        }
        if (!rp8.R(message, "unique", true) && !rp8.R(message, "2067", false) && !rp8.R(message, "1555", false)) {
            throw sQLException;
        }
    }

    public static z61 i(z61 z61Var, List list) {
        z61Var.getClass();
        Map map = z61Var.a;
        HashMap map2 = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                map2.remove(str);
            }
        }
        return new z61(map2);
    }

    public static ei4 k(yk3 yk3Var) {
        py8 py8Var = yk3Var.c;
        Object context = py8Var instanceof r33 ? ((r33) py8Var).getView().getContext() : yk3Var.a;
        while (!(context instanceof bi4)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return ((bi4) context).g();
    }

    public static boolean r(yk3 yk3Var, Bitmap.Config config) {
        if (config == Bitmap.Config.HARDWARE) {
            if (!((Boolean) y12.W(yk3Var, bl3.g)).booleanValue()) {
                return false;
            }
            py8 py8Var = yk3Var.c;
            if (py8Var instanceof r33) {
                View view = ((r33) py8Var).getView();
                if (view.isAttachedToWindow() && !view.isHardwareAccelerated()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static String t(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add("?");
        }
        return i81.Q0(arrayList, ",", null, null, null, 62);
    }

    public void A(String str, CameraDevice.StateCallback stateCallback) {
        x89 x89Var = (x89) this.Z;
        CameraManager cameraManager = (CameraManager) ((a07) this.Y).get();
        try {
            Trace.beginSection(vo0.b(str).concat("#openCamera"));
            if (Build.VERSION.SDK_INT >= 28) {
                cameraManager.getClass();
                Executor executor = (Executor) x89Var.g.getValue();
                executor.getClass();
                cameraManager.openCamera(str, executor, stateCallback);
            } else {
                cameraManager.openCamera(str, stateCallback, x89Var.a());
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j26 B(yk3 yk3Var, e68 e68Var) {
        e68 e68Var2;
        boolean z;
        boolean z2;
        Context context = yk3Var.a;
        zo7 zo7Var = yk3Var.p;
        nt6 nt6Var = yk3Var.q;
        ap2 ap2Var = yk3Var.e;
        ri0 ri0Var = yk3Var.i;
        ri0 ri0Var2 = yk3Var.j;
        ri0 ri0Var3 = yk3Var.k;
        o4 o4Var = bl3.b;
        Bitmap.Config config = (Bitmap.Config) y12.W(yk3Var, o4Var);
        o4 o4Var2 = bl3.h;
        boolean zBooleanValue = ((Boolean) y12.W(yk3Var, o4Var2)).booleanValue();
        o4 o4Var3 = al3.a;
        boolean z3 = ((List) y12.W(yk3Var, o4Var3)).isEmpty() || rt.v0(fo9.a, (Bitmap.Config) y12.W(yk3Var, o4Var));
        if (((Bitmap.Config) y12.W(yk3Var, o4Var)) == Bitmap.Config.HARDWARE) {
            if (r(yk3Var, (Bitmap.Config) y12.W(yk3Var, o4Var))) {
                e68Var2 = e68Var;
                if (((b93) this.Z).a(e68Var2)) {
                }
                if (!z3 || !z) {
                    config = Bitmap.Config.ARGB_8888;
                }
                z2 = zBooleanValue && ((List) y12.W(yk3Var, o4Var3)).isEmpty() && config != Bitmap.Config.ALPHA_8;
                LinkedHashMap linkedHashMap = new LinkedHashMap(q65.j0(yk3Var.t.n.a, yk3Var.r.a));
                if (config != ((Bitmap.Config) y12.W(yk3Var, o4Var))) {
                    if (config != null) {
                        linkedHashMap.put(o4Var, config);
                    } else {
                        linkedHashMap.remove(o4Var);
                    }
                }
                if (z2 != ((Boolean) y12.W(yk3Var, o4Var2)).booleanValue()) {
                    linkedHashMap.put(o4Var2, Boolean.valueOf(z2));
                }
                return new j26(context, e68Var2, zo7Var, nt6Var, null, ap2Var, ri0Var, ri0Var2, ri0Var3, new in2(s55.R(linkedHashMap)));
            }
            e68Var2 = e68Var;
            z = false;
            if (!z3) {
                config = Bitmap.Config.ARGB_8888;
            }
            if (zBooleanValue) {
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(q65.j0(yk3Var.t.n.a, yk3Var.r.a));
            if (config != ((Bitmap.Config) y12.W(yk3Var, o4Var))) {
            }
            if (z2 != ((Boolean) y12.W(yk3Var, o4Var2)).booleanValue()) {
            }
            return new j26(context, e68Var2, zo7Var, nt6Var, null, ap2Var, ri0Var, ri0Var2, ri0Var3, new in2(s55.R(linkedHashMap2)));
        }
        e68Var2 = e68Var;
        z = true;
        if (!z3) {
        }
        if (zBooleanValue) {
        }
        LinkedHashMap linkedHashMap22 = new LinkedHashMap(q65.j0(yk3Var.t.n.a, yk3Var.r.a));
        if (config != ((Bitmap.Config) y12.W(yk3Var, o4Var))) {
        }
        if (z2 != ((Boolean) y12.W(yk3Var, o4Var2)).booleanValue()) {
        }
        return new j26(context, e68Var2, zo7Var, nt6Var, null, ap2Var, ri0Var, ri0Var2, ri0Var3, new in2(s55.R(linkedHashMap22)));
    }

    @Override // defpackage.yw
    public ax C(vc2 vc2Var, Looper looper, zw zwVar, oj2 oj2Var) {
        return new kj3((Context) this.Y, vc2Var, zwVar, (kc0) this.Z, oj2Var.b);
    }

    public tt D(int i, String str, String str2, String str3) {
        return new tt(new d20(str3, str2, str, i, this, null), (byte) 3);
    }

    public Set E(ArrayList arrayList) throws IOException {
        Set setF = f("playlist_song_map");
        if (!setF.contains("playlistId") || !setF.contains("songId") || arrayList.isEmpty()) {
            return le2.X;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayListC0 = i81.C0(i81.s1(i81.w1(arrayList)), 500);
        int size = arrayListC0.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC0.get(i);
            i++;
            List list = (List) obj;
            ArrayList arrayListA = ((ij) this.Y).a(u06.n("SELECT DISTINCT \"songId\" FROM \"playlist_song_map\" WHERE \"playlistId\" IN (", t(list.size()), ")"), list);
            int size2 = arrayListA.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayListA.get(i2);
                i2++;
                String strL = st3.L("songId", (Map) obj2);
                if (strL != null) {
                    hashSet.add(strL);
                }
            }
        }
        return hashSet;
    }

    public List F() {
        return !f("playlist").contains("id") ? ge2.X : nx7.i0(nx7.d0(D(500, "playlist", I(new String[]{"id", "name", "browseId", "createdAt", "lastUpdateTime", "isEditable", "bookmarkedAt", "remoteSongCount", "thumbnailUrl"}, "playlist"), null), new w10((byte) 1)));
    }

    public void G(jv1 jv1Var) {
        ((HashSet) this.Y).add(jv1Var);
        if (((jv1) this.Z) != null) {
            return;
        }
        this.Z = jv1Var;
        fk2 fk2VarG = jv1Var.b.g();
        jv1Var.z = fk2VarG;
        hv1 hv1Var = jv1Var.s;
        String str = ao9.a;
        fk2VarG.getClass();
        hv1Var.getClass();
        hv1Var.obtainMessage(1, new iv1(qu4.f.getAndIncrement(), true, SystemClock.elapsedRealtime(), fk2VarG)).sendToTarget();
    }

    public String H() throws IOException {
        Set setF = f("album");
        ArrayList arrayListJ0 = rt.J0(new String[]{setF.contains("bookmarkedAt") ? "\"bookmarkedAt\" IS NOT NULL" : null, setF.contains("likedDate") ? "\"likedDate\" IS NOT NULL" : null});
        ArrayList arrayList = !arrayListJ0.isEmpty() ? arrayListJ0 : null;
        if (arrayList != null) {
            return i81.Q0(arrayList, " OR ", "(", ")", null, 56);
        }
        return null;
    }

    public String I(String[] strArr, String str) {
        return rt.S0(strArr, ", ", null, null, new c20(f(str), (byte) 0), 30);
    }

    public void J(qd5 qd5Var, Handler handler) {
        sd5 sd5Var = (sd5) this.Y;
        synchronized (sd5Var.d) {
            sd5Var.l = qd5Var;
            sd5Var.a.setCallback((pd5) qd5Var.c, handler);
            synchronized (qd5Var.b) {
                try {
                    qd5Var.d = new WeakReference(sd5Var);
                    fy fyVar = (fy) qd5Var.e;
                    if (fyVar != null) {
                        fyVar.removeCallbacksAndMessages(null);
                    }
                    qd5Var.e = new fy(qd5Var, handler.getLooper(), (byte) 4);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void K(xc5 xc5Var) {
        sd5 sd5Var = (sd5) this.Y;
        sd5Var.i = xc5Var;
        MediaSession mediaSession = sd5Var.a;
        Bundle bundle = xc5Var.X;
        MediaMetadata mediaMetadataBuild = xc5Var.Y;
        if (mediaMetadataBuild == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            for (String str : bundle.keySet()) {
                Integer num = (Integer) xc5.h0.get(str);
                if (num == null) {
                    num = -1;
                }
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    builder.putLong(str, bundle.getLong(str));
                } else if (iIntValue == 1) {
                    builder.putText(str, bundle.getCharSequence(str));
                } else if (iIntValue == 2) {
                    builder.putBitmap(str, (Bitmap) bundle.getParcelable(str));
                } else if (iIntValue != 3) {
                    Object obj = bundle.get(str);
                    if (obj == null || (obj instanceof CharSequence)) {
                        builder.putText(str, (CharSequence) obj);
                    } else if (obj instanceof Long) {
                        builder.putLong(str, ((Long) obj).longValue());
                    }
                } else {
                    builder.putRating(str, (Rating) bundle.getParcelable(str));
                }
            }
            mediaMetadataBuild = builder.build();
            xc5Var.Y = mediaMetadataBuild;
        }
        mediaSession.setMetadata(mediaMetadataBuild);
    }

    @Override // defpackage.sq8
    public boolean L() {
        t96 t96Var;
        v74 v74VarQ = q();
        if (v74VarQ == null || (t96Var = v74VarQ.f) == null) {
            return true;
        }
        return t96Var.c();
    }

    public void M(zg6 zg6Var) {
        RemoteCallbackList remoteCallbackList;
        sd5 sd5Var = (sd5) this.Y;
        sd5Var.g = zg6Var;
        synchronized (sd5Var.d) {
            int iBeginBroadcast = sd5Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = sd5Var.f;
                if (iBeginBroadcast < 0) {
                    break;
                }
                try {
                    ((lh3) remoteCallbackList.getBroadcastItem(iBeginBroadcast)).j(zg6Var);
                } catch (RemoteException | SecurityException e) {
                    r55.N("MediaSessionCompat", "Dead object in setPlaybackState.", e);
                }
                iBeginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = sd5Var.a;
        PlaybackState playbackStateBuild = zg6Var.p0;
        if (playbackStateBuild == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(zg6Var.X, zg6Var.Y, zg6Var.h0, zg6Var.l0);
            builder.setBufferedPosition(zg6Var.Z);
            builder.setActions(zg6Var.i0);
            builder.setErrorMessage(zg6Var.k0);
            for (yg6 yg6Var : zg6Var.m0) {
                PlaybackState.CustomAction customActionBuild = yg6Var.i0;
                if (customActionBuild == null) {
                    PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(yg6Var.X, yg6Var.Y, yg6Var.Z);
                    builder2.setExtras(yg6Var.h0);
                    customActionBuild = builder2.build();
                }
                if (customActionBuild != null) {
                    builder.addCustomAction(customActionBuild);
                }
            }
            builder.setActiveQueueItemId(zg6Var.n0);
            builder.setExtras(zg6Var.o0);
            playbackStateBuild = builder.build();
            zg6Var.p0 = playbackStateBuild;
        }
        mediaSession.setPlaybackState(playbackStateBuild);
    }

    public void N(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((vd5) obj).Y;
                if (hashSet.contains(Long.valueOf(j))) {
                    r55.N("MediaSessionCompat", um2.i("Found duplicate queue id: ", j), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        sd5 sd5Var = (sd5) this.Y;
        MediaSession mediaSession = sd5Var.a;
        sd5Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            vd5 vd5Var = (vd5) obj2;
            MediaSession.QueueItem queueItem = vd5Var.Z;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(vd5Var.X.b(), vd5Var.Y);
                vd5Var.Z = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public ly O() throws IOException {
        File file = (File) this.Z;
        File file2 = (File) this.Y;
        if (file2.exists()) {
            if (file.exists()) {
                file2.delete();
            } else if (!file2.renameTo(file)) {
                r55.p0("AtomicFile", "Couldn't rename file " + file2 + " to backup file " + file);
            }
        }
        try {
            return new ly(file2);
        } catch (FileNotFoundException e) {
            File parentFile = file2.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + file2, e);
            }
            try {
                return new ly(file2);
            } catch (FileNotFoundException e2) {
                throw new IOException("Couldn't create " + file2, e2);
            }
        }
    }

    public iz5 P() throws IOException {
        Long l;
        Set setF = f("song");
        Set setF2 = f("song");
        String strQ = setF2.contains("liked") ? Q("song", "liked") : setF2.contains("likedDate") ? "\"likedDate\" IS NOT NULL" : null;
        int i = 0;
        int iG = strQ != null ? g("song", strQ) : 0;
        int iG2 = setF.contains("inLibrary") ? g("song", "\"inLibrary\" IS NOT NULL".concat(strQ != null ? u06.n(" AND NOT (", strQ, ")") : "")) : 0;
        xi2 xi2VarJ = j();
        long j = xi2VarJ.a;
        int iG3 = j > 0 ? g("event", "\"playTime\" >= " + ((j <= 0 || (l = xi2VarJ.b) == null || l.longValue() >= 3600) ? 30000L : 30L)) : 0;
        String strH = H();
        int iG4 = strH != null ? g("album", strH + " AND NOT " + Q("album", "isLocal")) : 0;
        int iG5 = f("artist").contains("bookmarkedAt") ? g("artist", "\"bookmarkedAt\" IS NOT NULL AND NOT ".concat(Q("artist", "isLocal"))) : 0;
        int iG6 = f("podcast").contains("bookmarkedAt") ? g("podcast", "\"bookmarkedAt\" IS NOT NULL AND \"id\" LIKE 'MPSP%'") : 0;
        int iG7 = f("lyrics").contains("lyrics") ? g("lyrics", "length(\"lyrics\") BETWEEN 1 AND 400000") : 0;
        int iG8 = f("search_history").contains("query") ? g("search_history", null) : 0;
        int iG9 = f("recognition_history").contains("title") ? g("recognition_history", null) : 0;
        Set setF3 = f("song");
        ArrayList arrayListJ0 = rt.J0(new String[]{setF3.contains("isDownloaded") ? Q("song", "isDownloaded") : null, setF3.contains("dateDownload") ? "\"dateDownload\" IS NOT NULL" : null});
        ArrayList arrayList = !arrayListJ0.isEmpty() ? arrayListJ0 : null;
        String strQ0 = arrayList != null ? i81.Q0(arrayList, " OR ", null, null, null, 62) : null;
        int iG10 = strQ0 != null ? g("song", um2.k("(", strQ0, ") AND NOT ", Q("song", "isLocal"))) : 0;
        List<ez5> listF = F();
        Set set = qj5.a;
        if (!listF.isEmpty()) {
            for (ez5 ez5Var : listF) {
                ez5Var.getClass();
                String str = ez5Var.c;
                if (str == null || (!qj5.a.contains(str) && (ez5Var.g != null || ez5Var.f))) {
                    i++;
                    if (i < 0) {
                        r55.k0();
                        throw null;
                    }
                }
            }
        }
        return new iz5(i, iG, iG2, iG3, iG4, iG5, iG6, iG7, iG8, iG9, iG10);
    }

    public String Q(String str, String str2) {
        return f(str).contains(str2) ? u06.o("(\"", str2, "\" = 1 OR \"", str2, "\" = 'true')") : "0";
    }

    public j26 R(j26 j26Var) {
        boolean z;
        in2 in2Var = j26Var.j;
        o4 o4Var = bl3.b;
        if (((Bitmap.Config) y12.X(j26Var, o4Var)) != Bitmap.Config.HARDWARE || ((b93) this.Z).m()) {
            z = false;
        } else {
            in2Var.getClass();
            LinkedHashMap linkedHashMapO0 = q65.o0(in2Var.a);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            if (config != null) {
                linkedHashMapO0.put(o4Var, config);
            } else {
                linkedHashMapO0.remove(o4Var);
            }
            in2Var = new in2(s55.R(linkedHashMapO0));
            z = true;
        }
        return z ? new j26(j26Var.a, j26Var.b, j26Var.c, j26Var.d, j26Var.e, j26Var.f, j26Var.g, j26Var.h, j26Var.i, in2Var) : j26Var;
    }

    public void S(ArrayList arrayList) {
        xx5 xx5Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((wx5) arrayList.get(i)).a == 1) {
                try {
                    xx5Var = new xx5((wx5) arrayList.get(i));
                } catch (vx5 unused) {
                    xx5Var = null;
                }
                this.Z = xx5Var;
            }
        }
    }

    public void T(pm7 pm7Var, Iterable iterable) {
        pm7Var.getClass();
        if (iterable == null) {
            return;
        }
        for (Object obj : iterable) {
            try {
                ((y12) this.Y).f0(pm7Var, obj);
            } catch (SQLException e) {
                e(e);
                ((d6) this.Z).M(pm7Var, obj);
            }
        }
    }

    public void U(pm7 pm7Var, Object obj) {
        pm7Var.getClass();
        try {
            ((y12) this.Y).f0(pm7Var, obj);
        } catch (SQLException e) {
            e(e);
            ((d6) this.Z).M(pm7Var, obj);
        }
    }

    public int V() {
        Object tg7Var;
        try {
            tg7Var = Integer.valueOf(((ij) this.Y).a.getVersion());
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = 0;
        }
        return ((Number) tg7Var).intValue();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:35|36|(7:206|41|(1:43)(1:47)|49|(1:51)|52|(3:55|(1:57)(1:58)|(13:61|(4:64|(1:219)(3:214|68|(1:221)(3:216|72|222))|217|62)|213|73|(0)(1:76)|(1:78)|79|210|80|84|(1:86)|87|(7:90|91|(1:94)|95|(1:97)(1:98)|99|(4:102|(3:104|(1:106)(7:208|107|(1:109)(1:112)|(1:114)(1:116)|118|(1:120)|121)|(1:123))|124|(8:127|128|(1:131)|132|(1:134)|135|(1:138)|(4:141|142|(1:145)|(3:148|(1:151)|(4:21|154|(1:157)|(4:160|161|(1:164)|(3:167|168|(5:171|17|172|(1:175)|(6:178|179|(1:182)|183|(1:186)|(4:189|190|(1:193)|(4:196|197|(1:200)|(3:203|204|205))))))))))))))))|54|(0)|79|210|80|84|(0)|87|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x025c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x025d, code lost:
    
        r0 = new defpackage.tg7(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02ad A[PHI: r0 r6
      0x02ad: PHI (r0v45 java.lang.Object) = (r0v42 java.lang.Object), (r0v1 java.lang.Object) binds: [B:100:0x02a9, B:25:0x0144] A[DONT_GENERATE, DONT_INLINE]
      0x02ad: PHI (r6v32 yy2) = (r6v30 yy2), (r6v33 yy2) binds: [B:100:0x02a9, B:25:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0385 A[PHI: r3 r6 r8 r9
      0x0385: PHI (r3v12 yc7) = (r3v10 yc7), (r3v13 yc7) binds: [B:146:0x0381, B:22:0x011e] A[DONT_GENERATE, DONT_INLINE]
      0x0385: PHI (r6v38 yc7) = (r6v36 yc7), (r6v39 yc7) binds: [B:146:0x0381, B:22:0x011e] A[DONT_GENERATE, DONT_INLINE]
      0x0385: PHI (r8v31 yc7) = (r8v28 yc7), (r8v33 yc7) binds: [B:146:0x0381, B:22:0x011e] A[DONT_GENERATE, DONT_INLINE]
      0x0385: PHI (r9v17 yy2) = (r9v15 yy2), (r9v18 yy2) binds: [B:146:0x0381, B:22:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0117 A[PHI: r3 r6 r8 r9
      0x0117: PHI (r3v14 yc7) = (r3v12 yc7), (r3v18 yc7) binds: [B:152:0x03ab, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r6v40 yc7) = (r6v38 yc7), (r6v42 yc7) binds: [B:152:0x03ab, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r8v34 yc7) = (r8v31 yc7), (r8v37 yc7) binds: [B:152:0x03ab, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r9v19 yy2) = (r9v17 yy2), (r9v21 yy2) binds: [B:152:0x03ab, B:20:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01c6 A[Catch: all -> 0x01c9, TRY_LEAVE, TryCatch #0 {all -> 0x01c9, blocks: (B:41:0x01bc, B:43:0x01c6), top: B:206:0x01bc }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0295  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable W(yy2 yy2Var, fk1 fk1Var) throws IOException {
        a51 a51Var;
        yy2 yy2Var2;
        Object objX0;
        h51 h51Var;
        Object objD;
        yy2 yy2Var3;
        String str;
        w24 w24Var;
        Object tg7Var;
        Object treeMap;
        yy2 yy2Var4;
        Object tg7Var2;
        x34 x34Var;
        Map map;
        byte b;
        String str2;
        yy2 yy2Var5;
        Object tg7Var3;
        String str3;
        Set set;
        Object objX02;
        yc7 yc7Var;
        yc7 yc7Var2;
        yc7 yc7Var3;
        Object objX03;
        Object objX04;
        yc7 yc7Var4;
        yc7 yc7Var5;
        yc7 yc7Var6;
        HashMap map2;
        yy2 yy2Var6;
        yc7 yc7Var7;
        Object objX05;
        yc7 yc7Var8;
        yc7 yc7Var9;
        Object objX06;
        yc7 yc7Var10;
        Object objX;
        yc7 yc7Var11;
        Object objX07;
        HashMap map3;
        yy2 yy2Var7;
        int i;
        yc7 yc7Var12;
        yc7 yc7Var13;
        yc7 yc7Var14;
        yc7 yc7Var15;
        yc7 yc7Var16;
        long[] jArr;
        yc7 yc7Var17;
        yc7 yc7Var18;
        Object objX08;
        yc7 yc7Var19;
        yc7 yc7Var20;
        yc7 yc7Var21;
        int i2;
        yy2 yy2Var8;
        Object objX09;
        yy2 yy2Var9;
        yc7 yc7Var22;
        yc7 yc7Var23;
        yc7 yc7Var24;
        yc7 yc7Var25;
        HashMap map4;
        int i3;
        yc7 yc7Var26;
        Object objX010;
        yc7 yc7Var27;
        yc7 yc7Var28;
        yc7 yc7Var29;
        yc7 yc7Var30;
        yy2 yy2Var10;
        int i4;
        yc7 yc7Var31;
        qc6 qc6Var = (qc6) this.Y;
        bq bqVar = qc6Var.a;
        if (fk1Var instanceof a51) {
            a51Var = (a51) fk1Var;
            int i5 = a51Var.v0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                a51Var.v0 = i5 - Integer.MIN_VALUE;
            } else {
                a51Var = new a51(this, fk1Var);
            }
        }
        zl1 zl1Var = a51Var.Y;
        Object objX011 = a51Var.t0;
        int i6 = a51Var.v0;
        byte b2 = 2;
        jm1 jm1Var = jm1.X;
        byte b3 = 1;
        dj9 dj9Var = dj9.a;
        switch (i6) {
            case 0:
                x32.R(objX011);
                yy2Var2 = yy2Var;
                a51Var.h0 = yy2Var2;
                a51Var.v0 = 1;
                px1 px1Var = w32.a;
                objX0 = rr5.x0(mw1.Z, new cj7(qc6Var, null, b3), a51Var);
                if (objX0 != jm1Var) {
                    ((BufferedWriter) yy2Var2.Z).write("[\n");
                    yy2Var2.x(new p70((Object) this, objX0, (byte) 10), "head");
                    h51Var = h51.a;
                    a51Var.h0 = yy2Var2;
                    a51Var.i0 = h51Var;
                    a51Var.v0 = 2;
                    objD = qc6Var.d(a51Var);
                    if (objD != jm1Var) {
                        yy2Var3 = yy2Var2;
                        objX011 = objD;
                        str = (String) objX011;
                        h51Var.getClass();
                        if (str != null && !rp8.e0(str)) {
                            try {
                                Object objD2 = h51.f.d(str);
                                tg7Var2 = !(objD2 instanceof x34) ? (x34) objD2 : null;
                            } catch (Throwable th) {
                                tg7Var2 = new tg7(th);
                            }
                            if (tg7Var2 instanceof tg7) {
                                tg7Var2 = null;
                            }
                            x34Var = (x34) tg7Var2;
                            if (x34Var != null) {
                                Object obj = x34Var.get("prefs");
                                w24 w24Var2 = obj instanceof w24 ? (w24) obj : null;
                                if (w24Var2 != null) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj2 : w24Var2.X) {
                                        String strA = h51.a((h34) obj2);
                                        if (strA != null && strA.length() > 0) {
                                            h51 h51Var2 = h51.a;
                                            if (h51.c(strA) && !h51.c.contains(strA)) {
                                                arrayList.add(obj2);
                                            }
                                        }
                                    }
                                    List listK1 = i81.k1(arrayList, new vv2((byte) 24));
                                    if (!listK1.isEmpty()) {
                                        w24Var = new w24(listK1);
                                    }
                                    if (w24Var != null) {
                                        yy2Var3.x(new x41(w24Var, b3), "settings");
                                    }
                                    a51Var.h0 = yy2Var3;
                                    a51Var.i0 = null;
                                    a51Var.v0 = 3;
                                    du6 du6Var = zt.a;
                                    tg7Var = zt.b(bqVar.e);
                                    if (tg7Var instanceof tg7) {
                                        tg7Var = he2.X;
                                    }
                                    Map map5 = (Map) tg7Var;
                                    map5.getClass();
                                    treeMap = new TreeMap(map5);
                                    if (treeMap != jm1Var) {
                                        objX011 = treeMap;
                                        yy2Var4 = yy2Var3;
                                        if (((Map) objX011).isEmpty()) {
                                            objX011 = null;
                                        }
                                        map = (Map) objX011;
                                        if (map == null) {
                                            b = 0;
                                            yy2Var4.x(new y41(map, b), "aliases");
                                        } else {
                                            b = 0;
                                        }
                                        a51Var.h0 = yy2Var4;
                                        a51Var.v0 = 4;
                                        px1 px1Var2 = w32.a;
                                        objX011 = rr5.x0(mw1.Z, new cj7(qc6Var, null, b), a51Var);
                                        if (objX011 != jm1Var) {
                                            str2 = (String) objX011;
                                            if (str2 != null) {
                                                p34 p34Var = j51.a;
                                                if (str2.length() > 524288) {
                                                    str3 = null;
                                                } else {
                                                    try {
                                                        h34 h34VarD = j51.a.d(str2);
                                                        x34 x34Var2 = h34VarD instanceof x34 ? (x34) h34VarD : null;
                                                        tg7Var3 = x34Var2 != null ? x34Var2.toString() : null;
                                                    } catch (Throwable th2) {
                                                        tg7Var3 = new tg7(th2);
                                                    }
                                                    if (tg7Var3 instanceof tg7) {
                                                        tg7Var3 = null;
                                                    }
                                                    str3 = (String) tg7Var3;
                                                }
                                                if (str3 != null) {
                                                    yy2Var4.x(new w5(str3, (byte) 26), "eq");
                                                }
                                            }
                                            a51Var.h0 = yy2Var4;
                                            a51Var.v0 = 5;
                                            objX011 = bqVar.e.T0(i2a.e);
                                            if (objX011 != jm1Var) {
                                                yy2Var5 = yy2Var4;
                                                if (((Set) objX011).isEmpty()) {
                                                    objX011 = null;
                                                }
                                                set = (Set) objX011;
                                                if (set != null) {
                                                    yy2Var5.x(new c20(set, b3), "streak");
                                                }
                                                yc7 yc7Var32 = new yc7();
                                                yc7 yc7Var33 = new yc7();
                                                yc7 yc7Var34 = new yc7();
                                                t41 t41Var = new t41(yy2Var5, yc7Var32, (byte) 0);
                                                a51Var.h0 = yy2Var5;
                                                a51Var.i0 = yc7Var32;
                                                a51Var.j0 = yc7Var33;
                                                a51Var.k0 = yc7Var34;
                                                a51Var.v0 = 6;
                                                px1 px1Var3 = w32.a;
                                                objX02 = rr5.x0(mw1.Z, new qd6(qc6Var, t41Var, null, (byte) 15), a51Var);
                                                if (objX02 != jm1Var) {
                                                    objX02 = dj9Var;
                                                }
                                                if (objX02 != jm1Var) {
                                                    yc7Var = yc7Var33;
                                                    yc7Var2 = yc7Var34;
                                                    yc7Var3 = yc7Var32;
                                                    t41 t41Var2 = new t41(yy2Var5, yc7Var, b3);
                                                    a51Var.h0 = yy2Var5;
                                                    a51Var.i0 = yc7Var3;
                                                    a51Var.j0 = yc7Var;
                                                    a51Var.k0 = yc7Var2;
                                                    a51Var.v0 = 7;
                                                    px1 px1Var4 = w32.a;
                                                    objX03 = rr5.x0(mw1.Z, new qd6(qc6Var, t41Var2, null, (byte) 14), a51Var);
                                                    if (objX03 != jm1Var) {
                                                        objX03 = dj9Var;
                                                    }
                                                    if (objX03 != jm1Var) {
                                                        t41 t41Var3 = new t41(yy2Var5, yc7Var2, b2);
                                                        a51Var.h0 = yy2Var5;
                                                        a51Var.i0 = yc7Var3;
                                                        a51Var.j0 = yc7Var;
                                                        a51Var.k0 = yc7Var2;
                                                        a51Var.v0 = 8;
                                                        px1 px1Var5 = w32.a;
                                                        objX04 = rr5.x0(mw1.Z, new qd6(qc6Var, t41Var3, null, (byte) 20), a51Var);
                                                        if (objX04 != jm1Var) {
                                                            objX04 = dj9Var;
                                                        }
                                                        if (objX04 != jm1Var) {
                                                            yc7Var4 = yc7Var;
                                                            yc7Var5 = yc7Var3;
                                                            yy2 yy2Var11 = yy2Var5;
                                                            yc7Var6 = yc7Var2;
                                                            zl1Var.getClass();
                                                            y12.T(zl1Var);
                                                            HashMap map6 = new HashMap();
                                                            yc7 yc7Var35 = new yc7();
                                                            yc7 yc7Var36 = new yc7();
                                                            kb kbVar = new kb((Object) map6, (Object) yy2Var11, (Object) yc7Var35, (Object) yc7Var36, (byte) 6);
                                                            map2 = map6;
                                                            yy2Var6 = yy2Var11;
                                                            yc7Var7 = yc7Var35;
                                                            a51Var.h0 = yy2Var6;
                                                            a51Var.i0 = yc7Var5;
                                                            a51Var.j0 = yc7Var4;
                                                            a51Var.k0 = yc7Var6;
                                                            a51Var.l0 = map2;
                                                            a51Var.m0 = yc7Var7;
                                                            a51Var.n0 = yc7Var36;
                                                            a51Var.v0 = 9;
                                                            px1 px1Var6 = w32.a;
                                                            objX05 = rr5.x0(mw1.Z, new qd6(qc6Var, kbVar, null, (byte) 22), a51Var);
                                                            if (objX05 != jm1Var) {
                                                                objX05 = dj9Var;
                                                            }
                                                            if (objX05 != jm1Var) {
                                                                yc7Var8 = yc7Var36;
                                                                zl1Var.getClass();
                                                                y12.T(zl1Var);
                                                                yc7Var9 = new yc7();
                                                                t4 t4Var = new t4((Object) yy2Var6, (Object) yc7Var9, (Object) map2, (byte) 10);
                                                                a51Var.h0 = yy2Var6;
                                                                a51Var.i0 = yc7Var5;
                                                                a51Var.j0 = yc7Var4;
                                                                a51Var.k0 = yc7Var6;
                                                                a51Var.l0 = map2;
                                                                a51Var.m0 = yc7Var7;
                                                                a51Var.n0 = yc7Var8;
                                                                a51Var.o0 = yc7Var9;
                                                                a51Var.v0 = 10;
                                                                px1 px1Var7 = w32.a;
                                                                yc7 yc7Var37 = yc7Var8;
                                                                objX06 = rr5.x0(mw1.Z, new f81(qc6Var, t4Var, null), a51Var);
                                                                if (objX06 != jm1Var) {
                                                                    objX06 = dj9Var;
                                                                }
                                                                if (objX06 != jm1Var) {
                                                                    yc7Var10 = yc7Var37;
                                                                    zl1Var.getClass();
                                                                    y12.T(zl1Var);
                                                                    a51Var.h0 = yy2Var6;
                                                                    a51Var.i0 = yc7Var5;
                                                                    a51Var.j0 = yc7Var4;
                                                                    a51Var.k0 = yc7Var6;
                                                                    a51Var.l0 = map2;
                                                                    a51Var.m0 = yc7Var7;
                                                                    a51Var.n0 = yc7Var10;
                                                                    a51Var.o0 = yc7Var9;
                                                                    a51Var.v0 = 11;
                                                                    objX = X(yy2Var6, map2, a51Var);
                                                                    if (objX != jm1Var) {
                                                                        yc7Var11 = yc7Var9;
                                                                        objX011 = objX;
                                                                        yc7 yc7Var38 = yc7Var6;
                                                                        yc7 yc7Var39 = yc7Var4;
                                                                        int iIntValue = ((Number) objX011).intValue();
                                                                        zl1Var.getClass();
                                                                        y12.T(zl1Var);
                                                                        long[] jArr2 = new long[1500];
                                                                        yc7 yc7Var40 = new yc7();
                                                                        yc7 yc7Var41 = yc7Var5;
                                                                        yy2 yy2Var12 = yy2Var6;
                                                                        kb kbVar2 = new kb((Object) map2, (Object) jArr2, (Object) yc7Var40, (Object) yy2Var12, (byte) 7);
                                                                        a51Var.h0 = yy2Var12;
                                                                        a51Var.i0 = yc7Var41;
                                                                        a51Var.j0 = yc7Var39;
                                                                        a51Var.k0 = yc7Var38;
                                                                        a51Var.l0 = map2;
                                                                        a51Var.m0 = yc7Var7;
                                                                        a51Var.n0 = yc7Var10;
                                                                        a51Var.o0 = yc7Var11;
                                                                        a51Var.p0 = jArr2;
                                                                        a51Var.q0 = yc7Var40;
                                                                        a51Var.s0 = iIntValue;
                                                                        a51Var.v0 = 12;
                                                                        px1 px1Var8 = w32.a;
                                                                        yc7 yc7Var42 = yc7Var11;
                                                                        yc7 yc7Var43 = yc7Var10;
                                                                        objX07 = rr5.x0(mw1.Z, new qd6(qc6Var, kbVar2, null, (byte) 21), a51Var);
                                                                        if (objX07 != jm1Var) {
                                                                            objX07 = dj9Var;
                                                                        }
                                                                        if (objX07 != jm1Var) {
                                                                            map3 = map2;
                                                                            yy2Var7 = yy2Var12;
                                                                            i = iIntValue;
                                                                            yc7Var12 = yc7Var40;
                                                                            yc7Var13 = yc7Var38;
                                                                            yc7Var14 = yc7Var39;
                                                                            yc7Var15 = yc7Var41;
                                                                            yc7Var16 = yc7Var7;
                                                                            jArr = jArr2;
                                                                            yc7Var17 = yc7Var42;
                                                                            yc7Var18 = yc7Var43;
                                                                            if (yc7Var12.X != 0) {
                                                                                yy2Var7.x(new p70((Object) jArr, (Object) yc7Var12, (byte) 12), "removed");
                                                                                yc7Var12.X = 0;
                                                                            }
                                                                            yc7 yc7Var44 = new yc7();
                                                                            s4 s4Var = new s4((Object) map3, (Object) yy2Var7, (Object) yc7Var44, (byte) 10);
                                                                            a51Var.h0 = yy2Var7;
                                                                            a51Var.i0 = yc7Var15;
                                                                            a51Var.j0 = yc7Var14;
                                                                            a51Var.k0 = yc7Var13;
                                                                            a51Var.l0 = map3;
                                                                            a51Var.m0 = yc7Var16;
                                                                            a51Var.n0 = yc7Var18;
                                                                            a51Var.o0 = yc7Var17;
                                                                            a51Var.p0 = null;
                                                                            a51Var.q0 = null;
                                                                            a51Var.r0 = yc7Var44;
                                                                            a51Var.s0 = i;
                                                                            a51Var.v0 = 13;
                                                                            px1 px1Var9 = w32.a;
                                                                            int i7 = i;
                                                                            objX08 = rr5.x0(mw1.Z, new qd6(qc6Var, s4Var, null, (byte) 16), a51Var);
                                                                            if (objX08 != jm1Var) {
                                                                                objX08 = dj9Var;
                                                                            }
                                                                            if (objX08 != jm1Var) {
                                                                                yc7Var19 = yc7Var44;
                                                                                yc7Var20 = yc7Var17;
                                                                                yc7Var21 = yc7Var18;
                                                                                i2 = i7;
                                                                                yy2Var8 = yy2Var7;
                                                                                p70 p70Var = new p70((Object) map3, (Object) yy2Var8, (byte) 13);
                                                                                a51Var.h0 = yy2Var8;
                                                                                a51Var.i0 = yc7Var15;
                                                                                a51Var.j0 = yc7Var14;
                                                                                a51Var.k0 = yc7Var13;
                                                                                a51Var.l0 = map3;
                                                                                a51Var.m0 = yc7Var16;
                                                                                a51Var.n0 = yc7Var21;
                                                                                a51Var.o0 = yc7Var20;
                                                                                a51Var.p0 = null;
                                                                                a51Var.q0 = null;
                                                                                a51Var.r0 = yc7Var19;
                                                                                a51Var.s0 = i2;
                                                                                a51Var.v0 = 14;
                                                                                px1 px1Var10 = w32.a;
                                                                                int i8 = i2;
                                                                                yc7 yc7Var45 = yc7Var19;
                                                                                objX09 = rr5.x0(mw1.Z, new qd6(qc6Var, p70Var, null, (byte) 17), a51Var);
                                                                                if (objX09 != jm1Var) {
                                                                                    objX09 = dj9Var;
                                                                                }
                                                                                if (objX09 != jm1Var) {
                                                                                    yc7 yc7Var46 = yc7Var15;
                                                                                    yy2Var9 = yy2Var8;
                                                                                    yc7Var22 = yc7Var16;
                                                                                    yc7Var23 = yc7Var14;
                                                                                    yc7Var24 = yc7Var13;
                                                                                    yc7Var25 = yc7Var46;
                                                                                    map4 = map3;
                                                                                    i3 = i8;
                                                                                    yc7Var26 = yc7Var45;
                                                                                    x41 x41Var = new x41((Object) yy2Var9, (byte) 0);
                                                                                    a51Var.h0 = yy2Var9;
                                                                                    a51Var.i0 = yc7Var25;
                                                                                    a51Var.j0 = yc7Var23;
                                                                                    a51Var.k0 = yc7Var24;
                                                                                    a51Var.l0 = map4;
                                                                                    a51Var.m0 = yc7Var22;
                                                                                    a51Var.n0 = yc7Var21;
                                                                                    a51Var.o0 = yc7Var20;
                                                                                    a51Var.p0 = null;
                                                                                    a51Var.q0 = null;
                                                                                    a51Var.r0 = yc7Var26;
                                                                                    a51Var.s0 = i3;
                                                                                    a51Var.v0 = 15;
                                                                                    px1 px1Var11 = w32.a;
                                                                                    int i9 = i3;
                                                                                    yc7 yc7Var47 = yc7Var26;
                                                                                    objX010 = rr5.x0(mw1.Z, new qd6(qc6Var, x41Var, null, (byte) 18), a51Var);
                                                                                    if (objX010 != jm1Var) {
                                                                                        objX010 = dj9Var;
                                                                                    }
                                                                                    if (objX010 != jm1Var) {
                                                                                        yc7Var27 = yc7Var20;
                                                                                        yc7Var28 = yc7Var21;
                                                                                        yc7Var29 = yc7Var22;
                                                                                        yc7Var30 = yc7Var24;
                                                                                        yy2Var10 = yy2Var9;
                                                                                        i4 = i9;
                                                                                        yc7Var31 = yc7Var47;
                                                                                        d51 d51Var = new d51(map4.size(), yc7Var27.X, yc7Var29.X, yc7Var28.X, i4, yc7Var23.X, yc7Var25.X, yc7Var30.X, yc7Var31.X);
                                                                                        int i10 = yy2Var10.Y + 1;
                                                                                        yy2Var10.x(new oc(i10, (Object) d51Var, (byte) 4), "end");
                                                                                        ((BufferedWriter) yy2Var10.Z).write("\n]\n");
                                                                                        return new g76(d51Var, new Integer(i10));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        w24Var = null;
                        if (w24Var != null) {
                        }
                        a51Var.h0 = yy2Var3;
                        a51Var.i0 = null;
                        a51Var.v0 = 3;
                        du6 du6Var2 = zt.a;
                        tg7Var = zt.b(bqVar.e);
                        if (tg7Var instanceof tg7) {
                        }
                        Map map52 = (Map) tg7Var;
                        map52.getClass();
                        treeMap = new TreeMap(map52);
                        if (treeMap != jm1Var) {
                        }
                    }
                }
                return jm1Var;
            case 1:
                yy2 yy2Var13 = a51Var.h0;
                x32.R(objX011);
                objX0 = objX011;
                yy2Var2 = yy2Var13;
                ((BufferedWriter) yy2Var2.Z).write("[\n");
                yy2Var2.x(new p70((Object) this, objX0, (byte) 10), "head");
                h51Var = h51.a;
                a51Var.h0 = yy2Var2;
                a51Var.i0 = h51Var;
                a51Var.v0 = 2;
                objD = qc6Var.d(a51Var);
                if (objD != jm1Var) {
                }
                return jm1Var;
            case 2:
                h51Var = (h51) a51Var.i0;
                yy2Var3 = a51Var.h0;
                x32.R(objX011);
                str = (String) objX011;
                h51Var.getClass();
                if (str != null) {
                    Object objD22 = h51.f.d(str);
                    if (!(objD22 instanceof x34)) {
                    }
                    if (tg7Var2 instanceof tg7) {
                    }
                    x34Var = (x34) tg7Var2;
                    if (x34Var != null) {
                    }
                    break;
                }
                w24Var = null;
                if (w24Var != null) {
                }
                a51Var.h0 = yy2Var3;
                a51Var.i0 = null;
                a51Var.v0 = 3;
                du6 du6Var22 = zt.a;
                tg7Var = zt.b(bqVar.e);
                if (tg7Var instanceof tg7) {
                }
                Map map522 = (Map) tg7Var;
                map522.getClass();
                treeMap = new TreeMap(map522);
                if (treeMap != jm1Var) {
                }
                return jm1Var;
            case 3:
                yy2Var4 = a51Var.h0;
                x32.R(objX011);
                if (((Map) objX011).isEmpty()) {
                }
                map = (Map) objX011;
                if (map == null) {
                }
                a51Var.h0 = yy2Var4;
                a51Var.v0 = 4;
                px1 px1Var22 = w32.a;
                objX011 = rr5.x0(mw1.Z, new cj7(qc6Var, null, b), a51Var);
                if (objX011 != jm1Var) {
                }
                return jm1Var;
            case 4:
                yy2Var4 = a51Var.h0;
                x32.R(objX011);
                str2 = (String) objX011;
                if (str2 != null) {
                }
                a51Var.h0 = yy2Var4;
                a51Var.v0 = 5;
                objX011 = bqVar.e.T0(i2a.e);
                if (objX011 != jm1Var) {
                }
                return jm1Var;
            case 5:
                yy2 yy2Var14 = a51Var.h0;
                x32.R(objX011);
                yy2Var5 = yy2Var14;
                if (((Set) objX011).isEmpty()) {
                }
                set = (Set) objX011;
                if (set != null) {
                }
                yc7 yc7Var322 = new yc7();
                yc7 yc7Var332 = new yc7();
                yc7 yc7Var342 = new yc7();
                t41 t41Var4 = new t41(yy2Var5, yc7Var322, (byte) 0);
                a51Var.h0 = yy2Var5;
                a51Var.i0 = yc7Var322;
                a51Var.j0 = yc7Var332;
                a51Var.k0 = yc7Var342;
                a51Var.v0 = 6;
                px1 px1Var32 = w32.a;
                objX02 = rr5.x0(mw1.Z, new qd6(qc6Var, t41Var4, null, (byte) 15), a51Var);
                if (objX02 != jm1Var) {
                }
                if (objX02 != jm1Var) {
                }
                return jm1Var;
            case 6:
                yc7Var2 = a51Var.k0;
                yc7Var = a51Var.j0;
                yc7Var3 = (yc7) a51Var.i0;
                yy2Var5 = a51Var.h0;
                x32.R(objX011);
                t41 t41Var22 = new t41(yy2Var5, yc7Var, b3);
                a51Var.h0 = yy2Var5;
                a51Var.i0 = yc7Var3;
                a51Var.j0 = yc7Var;
                a51Var.k0 = yc7Var2;
                a51Var.v0 = 7;
                px1 px1Var42 = w32.a;
                objX03 = rr5.x0(mw1.Z, new qd6(qc6Var, t41Var22, null, (byte) 14), a51Var);
                if (objX03 != jm1Var) {
                }
                if (objX03 != jm1Var) {
                }
                return jm1Var;
            case 7:
                yc7Var2 = a51Var.k0;
                yc7Var = a51Var.j0;
                yc7Var3 = (yc7) a51Var.i0;
                yy2Var5 = a51Var.h0;
                x32.R(objX011);
                t41 t41Var32 = new t41(yy2Var5, yc7Var2, b2);
                a51Var.h0 = yy2Var5;
                a51Var.i0 = yc7Var3;
                a51Var.j0 = yc7Var;
                a51Var.k0 = yc7Var2;
                a51Var.v0 = 8;
                px1 px1Var52 = w32.a;
                objX04 = rr5.x0(mw1.Z, new qd6(qc6Var, t41Var32, null, (byte) 20), a51Var);
                if (objX04 != jm1Var) {
                }
                if (objX04 != jm1Var) {
                }
                return jm1Var;
            case 8:
                yc7Var2 = a51Var.k0;
                yc7Var = a51Var.j0;
                yc7Var3 = (yc7) a51Var.i0;
                yy2Var5 = a51Var.h0;
                x32.R(objX011);
                yc7Var4 = yc7Var;
                yc7Var5 = yc7Var3;
                yy2 yy2Var112 = yy2Var5;
                yc7Var6 = yc7Var2;
                zl1Var.getClass();
                y12.T(zl1Var);
                HashMap map62 = new HashMap();
                yc7 yc7Var352 = new yc7();
                yc7 yc7Var362 = new yc7();
                kb kbVar3 = new kb((Object) map62, (Object) yy2Var112, (Object) yc7Var352, (Object) yc7Var362, (byte) 6);
                map2 = map62;
                yy2Var6 = yy2Var112;
                yc7Var7 = yc7Var352;
                a51Var.h0 = yy2Var6;
                a51Var.i0 = yc7Var5;
                a51Var.j0 = yc7Var4;
                a51Var.k0 = yc7Var6;
                a51Var.l0 = map2;
                a51Var.m0 = yc7Var7;
                a51Var.n0 = yc7Var362;
                a51Var.v0 = 9;
                px1 px1Var62 = w32.a;
                objX05 = rr5.x0(mw1.Z, new qd6(qc6Var, kbVar3, null, (byte) 22), a51Var);
                if (objX05 != jm1Var) {
                }
                if (objX05 != jm1Var) {
                }
                return jm1Var;
            case 9:
                yc7Var8 = a51Var.n0;
                yc7Var7 = a51Var.m0;
                map2 = a51Var.l0;
                yc7Var6 = a51Var.k0;
                yc7Var4 = a51Var.j0;
                yc7Var5 = (yc7) a51Var.i0;
                yy2Var6 = a51Var.h0;
                x32.R(objX011);
                zl1Var.getClass();
                y12.T(zl1Var);
                yc7Var9 = new yc7();
                t4 t4Var2 = new t4((Object) yy2Var6, (Object) yc7Var9, (Object) map2, (byte) 10);
                a51Var.h0 = yy2Var6;
                a51Var.i0 = yc7Var5;
                a51Var.j0 = yc7Var4;
                a51Var.k0 = yc7Var6;
                a51Var.l0 = map2;
                a51Var.m0 = yc7Var7;
                a51Var.n0 = yc7Var8;
                a51Var.o0 = yc7Var9;
                a51Var.v0 = 10;
                px1 px1Var72 = w32.a;
                yc7 yc7Var372 = yc7Var8;
                objX06 = rr5.x0(mw1.Z, new f81(qc6Var, t4Var2, null), a51Var);
                if (objX06 != jm1Var) {
                }
                if (objX06 != jm1Var) {
                }
                return jm1Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                yc7 yc7Var48 = a51Var.o0;
                yc7 yc7Var49 = a51Var.n0;
                yc7 yc7Var50 = a51Var.m0;
                HashMap map7 = a51Var.l0;
                yc7 yc7Var51 = a51Var.k0;
                yc7 yc7Var52 = a51Var.j0;
                yc7 yc7Var53 = (yc7) a51Var.i0;
                yy2 yy2Var15 = a51Var.h0;
                x32.R(objX011);
                yc7Var9 = yc7Var48;
                yc7Var10 = yc7Var49;
                yc7Var7 = yc7Var50;
                map2 = map7;
                yc7Var6 = yc7Var51;
                yc7Var4 = yc7Var52;
                yc7Var5 = yc7Var53;
                yy2Var6 = yy2Var15;
                zl1Var.getClass();
                y12.T(zl1Var);
                a51Var.h0 = yy2Var6;
                a51Var.i0 = yc7Var5;
                a51Var.j0 = yc7Var4;
                a51Var.k0 = yc7Var6;
                a51Var.l0 = map2;
                a51Var.m0 = yc7Var7;
                a51Var.n0 = yc7Var10;
                a51Var.o0 = yc7Var9;
                a51Var.v0 = 11;
                objX = X(yy2Var6, map2, a51Var);
                if (objX != jm1Var) {
                }
                return jm1Var;
            case DictionaryEntry.READING /* 11 */:
                yc7Var11 = a51Var.o0;
                yc7Var10 = a51Var.n0;
                yc7Var7 = a51Var.m0;
                map2 = a51Var.l0;
                yc7Var6 = a51Var.k0;
                yc7Var4 = a51Var.j0;
                yc7Var5 = (yc7) a51Var.i0;
                yy2Var6 = a51Var.h0;
                x32.R(objX011);
                yc7 yc7Var382 = yc7Var6;
                yc7 yc7Var392 = yc7Var4;
                int iIntValue2 = ((Number) objX011).intValue();
                zl1Var.getClass();
                y12.T(zl1Var);
                long[] jArr22 = new long[1500];
                yc7 yc7Var402 = new yc7();
                yc7 yc7Var412 = yc7Var5;
                yy2 yy2Var122 = yy2Var6;
                kb kbVar22 = new kb((Object) map2, (Object) jArr22, (Object) yc7Var402, (Object) yy2Var122, (byte) 7);
                a51Var.h0 = yy2Var122;
                a51Var.i0 = yc7Var412;
                a51Var.j0 = yc7Var392;
                a51Var.k0 = yc7Var382;
                a51Var.l0 = map2;
                a51Var.m0 = yc7Var7;
                a51Var.n0 = yc7Var10;
                a51Var.o0 = yc7Var11;
                a51Var.p0 = jArr22;
                a51Var.q0 = yc7Var402;
                a51Var.s0 = iIntValue2;
                a51Var.v0 = 12;
                px1 px1Var82 = w32.a;
                yc7 yc7Var422 = yc7Var11;
                yc7 yc7Var432 = yc7Var10;
                objX07 = rr5.x0(mw1.Z, new qd6(qc6Var, kbVar22, null, (byte) 21), a51Var);
                if (objX07 != jm1Var) {
                }
                if (objX07 != jm1Var) {
                }
                return jm1Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                i = a51Var.s0;
                yc7Var12 = a51Var.q0;
                jArr = a51Var.p0;
                yc7Var17 = a51Var.o0;
                yc7Var18 = a51Var.n0;
                yc7Var16 = a51Var.m0;
                map3 = a51Var.l0;
                yc7Var13 = a51Var.k0;
                yc7 yc7Var54 = a51Var.j0;
                yc7 yc7Var55 = (yc7) a51Var.i0;
                yy2Var7 = a51Var.h0;
                x32.R(objX011);
                yc7Var15 = yc7Var55;
                yc7Var14 = yc7Var54;
                if (yc7Var12.X != 0) {
                }
                yc7 yc7Var442 = new yc7();
                s4 s4Var2 = new s4((Object) map3, (Object) yy2Var7, (Object) yc7Var442, (byte) 10);
                a51Var.h0 = yy2Var7;
                a51Var.i0 = yc7Var15;
                a51Var.j0 = yc7Var14;
                a51Var.k0 = yc7Var13;
                a51Var.l0 = map3;
                a51Var.m0 = yc7Var16;
                a51Var.n0 = yc7Var18;
                a51Var.o0 = yc7Var17;
                a51Var.p0 = null;
                a51Var.q0 = null;
                a51Var.r0 = yc7Var442;
                a51Var.s0 = i;
                a51Var.v0 = 13;
                px1 px1Var92 = w32.a;
                int i72 = i;
                objX08 = rr5.x0(mw1.Z, new qd6(qc6Var, s4Var2, null, (byte) 16), a51Var);
                if (objX08 != jm1Var) {
                }
                if (objX08 != jm1Var) {
                }
                return jm1Var;
            case 13:
                i2 = a51Var.s0;
                yc7Var19 = a51Var.r0;
                yc7Var20 = a51Var.o0;
                yc7Var21 = a51Var.n0;
                yc7Var16 = a51Var.m0;
                map3 = a51Var.l0;
                yc7Var13 = a51Var.k0;
                yc7Var14 = a51Var.j0;
                yc7Var15 = (yc7) a51Var.i0;
                yy2Var8 = a51Var.h0;
                x32.R(objX011);
                p70 p70Var2 = new p70((Object) map3, (Object) yy2Var8, (byte) 13);
                a51Var.h0 = yy2Var8;
                a51Var.i0 = yc7Var15;
                a51Var.j0 = yc7Var14;
                a51Var.k0 = yc7Var13;
                a51Var.l0 = map3;
                a51Var.m0 = yc7Var16;
                a51Var.n0 = yc7Var21;
                a51Var.o0 = yc7Var20;
                a51Var.p0 = null;
                a51Var.q0 = null;
                a51Var.r0 = yc7Var19;
                a51Var.s0 = i2;
                a51Var.v0 = 14;
                px1 px1Var102 = w32.a;
                int i82 = i2;
                yc7 yc7Var452 = yc7Var19;
                objX09 = rr5.x0(mw1.Z, new qd6(qc6Var, p70Var2, null, (byte) 17), a51Var);
                if (objX09 != jm1Var) {
                }
                if (objX09 != jm1Var) {
                }
                return jm1Var;
            case 14:
                i3 = a51Var.s0;
                yc7Var26 = a51Var.r0;
                yc7Var20 = a51Var.o0;
                yc7Var21 = a51Var.n0;
                yc7Var22 = a51Var.m0;
                HashMap map8 = a51Var.l0;
                yc7Var24 = a51Var.k0;
                yc7Var23 = a51Var.j0;
                yc7 yc7Var56 = (yc7) a51Var.i0;
                yy2Var9 = a51Var.h0;
                x32.R(objX011);
                map4 = map8;
                yc7Var25 = yc7Var56;
                x41 x41Var2 = new x41((Object) yy2Var9, (byte) 0);
                a51Var.h0 = yy2Var9;
                a51Var.i0 = yc7Var25;
                a51Var.j0 = yc7Var23;
                a51Var.k0 = yc7Var24;
                a51Var.l0 = map4;
                a51Var.m0 = yc7Var22;
                a51Var.n0 = yc7Var21;
                a51Var.o0 = yc7Var20;
                a51Var.p0 = null;
                a51Var.q0 = null;
                a51Var.r0 = yc7Var26;
                a51Var.s0 = i3;
                a51Var.v0 = 15;
                px1 px1Var112 = w32.a;
                int i92 = i3;
                yc7 yc7Var472 = yc7Var26;
                objX010 = rr5.x0(mw1.Z, new qd6(qc6Var, x41Var2, null, (byte) 18), a51Var);
                if (objX010 != jm1Var) {
                }
                if (objX010 != jm1Var) {
                }
                return jm1Var;
            case 15:
                int i11 = a51Var.s0;
                yc7Var31 = a51Var.r0;
                yc7Var27 = a51Var.o0;
                yc7Var28 = a51Var.n0;
                yc7Var29 = a51Var.m0;
                map4 = a51Var.l0;
                yc7Var30 = a51Var.k0;
                yc7Var23 = a51Var.j0;
                yc7Var25 = (yc7) a51Var.i0;
                yy2Var10 = a51Var.h0;
                x32.R(objX011);
                i4 = i11;
                d51 d51Var2 = new d51(map4.size(), yc7Var27.X, yc7Var29.X, yc7Var28.X, i4, yc7Var23.X, yc7Var25.X, yc7Var30.X, yc7Var31.X);
                int i102 = yy2Var10.Y + 1;
                yy2Var10.x(new oc(i102, (Object) d51Var2, (byte) 4), "end");
                ((BufferedWriter) yy2Var10.Z).write("\n]\n");
                return new g76(d51Var2, new Integer(i102));
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object X(yy2 yy2Var, HashMap map, fk1 fk1Var) throws IOException {
        b51 b51Var;
        yc7 yc7Var;
        long[] jArr;
        TreeMap treeMap;
        TreeSet treeSet;
        yy2 yy2Var2;
        yc7 yc7Var2;
        yc7 yc7Var3;
        if (fk1Var instanceof b51) {
            b51Var = (b51) fk1Var;
            int i = b51Var.q0;
            if ((i & Integer.MIN_VALUE) != 0) {
                b51Var.q0 = i - Integer.MIN_VALUE;
            } else {
                b51Var = new b51(this, fk1Var);
            }
        }
        Object obj = b51Var.o0;
        int i2 = b51Var.q0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            s41 s41Var = (s41) this.Z;
            long j = s41Var.b;
            int i3 = s41Var.a;
            int monthValue = (LocalDate.ofEpochDay(Math.floorDiv(j, 86400000L)).getMonthValue() + ((r3.getYear() - 1970) * 12)) - 1;
            if (i3 < 0) {
                i3 = 0;
            }
            int i4 = monthValue - i3;
            long epochDay = LocalDate.of(Math.floorDiv(i4, 12) + 1970, Math.floorMod(i4, 12) + 1, 1).toEpochDay() * 86400000;
            TreeSet treeSet2 = new TreeSet();
            TreeMap treeMap2 = new TreeMap();
            long[] jArr2 = new long[4000];
            yc7 yc7Var4 = new yc7();
            zc7 zc7Var = new zc7();
            ad7 ad7Var = new ad7();
            yc7 yc7Var5 = new yc7();
            yc7Var5.X = -1;
            yc7 yc7Var6 = new yc7();
            qc6 qc6Var = (qc6) this.Y;
            v41 v41Var = new v41(ad7Var, yc7Var5, map, yc7Var6, epochDay, yc7Var4, jArr2, zc7Var, treeMap2, treeSet2, yy2Var);
            yc7Var = yc7Var4;
            jArr = jArr2;
            treeMap = treeMap2;
            treeSet = treeSet2;
            yy2Var2 = yy2Var;
            b51Var.h0 = yy2Var2;
            b51Var.i0 = treeSet;
            b51Var.j0 = treeMap;
            b51Var.k0 = jArr;
            b51Var.l0 = yc7Var;
            b51Var.m0 = yc7Var5;
            b51Var.n0 = yc7Var6;
            b51Var.q0 = 1;
            px1 px1Var = w32.a;
            Object objX0 = rr5.x0(mw1.Z, new qd6(qc6Var, v41Var, ek1Var, (byte) 19), b51Var);
            Object obj2 = jm1.X;
            if (objX0 != obj2) {
                objX0 = dj9.a;
            }
            if (objX0 == obj2) {
                return obj2;
            }
            yc7Var2 = yc7Var5;
            yc7Var3 = yc7Var6;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yc7Var3 = b51Var.n0;
            yc7Var2 = b51Var.m0;
            yc7Var = b51Var.l0;
            jArr = b51Var.k0;
            treeMap = b51Var.j0;
            treeSet = b51Var.i0;
            yy2 yy2Var3 = b51Var.h0;
            x32.R(obj);
            yy2Var2 = yy2Var3;
        }
        if (yc7Var2.X >= 0) {
            Y(treeMap, yc7Var2, yy2Var2, yc7Var, jArr);
        }
        if (!treeSet.isEmpty()) {
            long[] jArr3 = new long[treeSet.size()];
            long j2 = 0;
            int i5 = 0;
            for (Object obj3 : treeSet) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    r55.l0();
                    throw null;
                }
                long jLongValue = ((Number) obj3).longValue();
                jArr3[i5] = i5 == 0 ? jLongValue : jLongValue - j2;
                i5 = i6;
                j2 = jLongValue;
            }
            BufferedWriter bufferedWriter = (BufferedWriter) yy2Var2.Z;
            StringBuilder sb = (StringBuilder) yy2Var2.h0;
            sb.setLength(0);
            sb.append("{\"k\":");
            a52.V(sb, "days");
            new gc7(sb).d("d", jArr3, jArr3.length);
            sb.append('}');
            if (yy2Var2.Y > 0) {
                bufferedWriter.write(",\n");
            }
            bufferedWriter.append((CharSequence) sb);
            yy2Var2.Y++;
        }
        return new Integer(yc7Var3.X);
    }

    public h69 a(List list) {
        sc2 sc2Var;
        Exception e;
        sc2 sc2Var2;
        try {
            int size = list.size();
            int i = 0;
            sc2Var = null;
            while (i < size) {
                try {
                    sc2Var2 = (sc2) list.get(i);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    sc2Var2.a((xc2) this.Z);
                    i++;
                    sc2Var = sc2Var2;
                } catch (Exception e3) {
                    e = e3;
                    sc2Var = sc2Var2;
                    StringBuilder sb = new StringBuilder();
                    int iE = ((n86) ((xc2) this.Z).f).e();
                    q79 q79VarE = ((xc2) this.Z).e();
                    xc2 xc2Var = (xc2) this.Z;
                    sb.append("Error while applying EditCommand batch to buffer (length=" + iE + ", composition=" + q79VarE + ", selection=" + q79.h(or8.a(xc2Var.b, xc2Var.c)) + "):");
                    sb.append('\n');
                    i81.P0(list, sb, "\n", new x41(sc2Var, this), 60);
                    throw new RuntimeException(sb.toString(), e);
                }
            }
            xc2 xc2Var2 = (xc2) this.Z;
            xc2Var2.getClass();
            cp cpVar = new cp(((n86) xc2Var2.f).toString());
            xc2 xc2Var3 = (xc2) this.Z;
            long jA = or8.a(xc2Var3.b, xc2Var3.c);
            q79 q79Var = q79.g(((h69) this.Y).b) ? null : new q79(jA);
            h69 h69Var = new h69(cpVar, q79Var != null ? q79Var.a : or8.a(q79.e(jA), q79.f(jA)), ((xc2) this.Z).e());
            this.Y = h69Var;
            return h69Var;
        } catch (Exception e4) {
            sc2Var = null;
            e = e4;
        }
    }

    @Override // defpackage.sq8
    public tq8 apply() {
        c84 c84Var = (c84) this.Y;
        v74 v74VarQ = q();
        if (v74VarQ != null) {
            c84Var.c(v74VarQ, false);
        }
        return c84Var.e(this.Z);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(BufferedOutputStream bufferedOutputStream, fk1 fk1Var) throws NoSuchAlgorithmException, IOException {
        z41 z41Var;
        MessageDigest messageDigest;
        pm1 pm1Var;
        MessageDigest messageDigest2;
        GZIPOutputStream gZIPOutputStream;
        pm1 pm1Var2;
        BufferedWriter bufferedWriter;
        if (fk1Var instanceof z41) {
            z41Var = (z41) fk1Var;
            int i = z41Var.p0;
            if ((i & Integer.MIN_VALUE) != 0) {
                z41Var.p0 = i - Integer.MIN_VALUE;
            } else {
                z41Var = new z41(this, fk1Var);
            }
        }
        Object obj = z41Var.n0;
        int i2 = z41Var.p0;
        if (i2 == 0) {
            x32.R(obj);
            MessageDigest messageDigest3 = MessageDigest.getInstance("SHA-256");
            messageDigest = MessageDigest.getInstance("SHA-256");
            bufferedOutputStream.getClass();
            fw5 fw5Var = new fw5(bufferedOutputStream);
            messageDigest3.getClass();
            pm1 pm1Var3 = new pm1(fw5Var, messageDigest3);
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(pm1Var3, 65536);
            messageDigest.getClass();
            pm1 pm1Var4 = new pm1(gZIPOutputStream2, messageDigest);
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(pm1Var4, cx0.a), 65536);
            yy2 yy2Var = new yy2(bufferedWriter2);
            z41Var.h0 = messageDigest3;
            z41Var.i0 = messageDigest;
            z41Var.j0 = pm1Var3;
            z41Var.k0 = gZIPOutputStream2;
            z41Var.l0 = pm1Var4;
            z41Var.m0 = bufferedWriter2;
            z41Var.p0 = 1;
            Serializable serializableW = W(yy2Var, z41Var);
            Serializable serializable = jm1.X;
            if (serializableW == serializable) {
                return serializable;
            }
            pm1Var = pm1Var3;
            messageDigest2 = messageDigest3;
            obj = serializableW;
            gZIPOutputStream = gZIPOutputStream2;
            pm1Var2 = pm1Var4;
            bufferedWriter = bufferedWriter2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bufferedWriter = z41Var.m0;
            pm1Var2 = z41Var.l0;
            gZIPOutputStream = z41Var.k0;
            pm1Var = z41Var.j0;
            messageDigest = z41Var.i0;
            messageDigest2 = z41Var.h0;
            x32.R(obj);
        }
        g76 g76Var = (g76) obj;
        bufferedWriter.flush();
        gZIPOutputStream.finish();
        gZIPOutputStream.flush();
        d51 d51Var = (d51) g76Var.X;
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        byte b = 2;
        String strR0 = rt.R0(bArrDigest, "", new h11(b), 30);
        byte[] bArrDigest2 = messageDigest2.digest();
        bArrDigest2.getClass();
        return new c51(d51Var, strR0, rt.R0(bArrDigest2, "", new h11(b), 30), pm1Var.Y, pm1Var2.Y, ((Number) g76Var.Y).intValue());
    }

    @Override // defpackage.sq8
    public boolean c(nv5 nv5Var) {
        v74 v74VarQ = q();
        t96 t96Var = v74VarQ != null ? v74VarQ.f : null;
        if (t96Var == null || t96Var.c()) {
            return true;
        }
        z88 z88VarC = ww6.c();
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        try {
            return t96Var.e(nv5Var);
        } catch (Throwable th) {
            try {
                v74VarQ.getClass();
                throw th;
            } finally {
                ww6.v(z88VarC, z88VarG, h13VarE);
            }
        }
    }

    @Override // defpackage.sq8
    public void cancel() {
        v74 v74VarQ = q();
        if ((v74VarQ != null ? v74VarQ.f : null) != null) {
            ((c84) this.Y).g(this.Z);
        }
    }

    public void d(String str, Object obj) {
        HashMap map = (HashMap) this.Y;
        obj.getClass();
        map.put(str, obj);
        ((ArrayList) this.Z).remove(str);
    }

    public Set f(String str) throws IOException {
        HashMap map = (HashMap) this.Z;
        Object obj = map.get(str);
        if (obj == null) {
            HashSet hashSet = null;
            Cursor cursorRawQuery = ((ij) this.Y).a.rawQuery("PRAGMA table_info(\"" + str + "\")", null);
            try {
                int columnIndex = cursorRawQuery.getColumnIndex("name");
                if (columnIndex >= 0) {
                    HashSet hashSet2 = new HashSet();
                    while (cursorRawQuery.moveToNext()) {
                        hashSet2.add(cursorRawQuery.getString(columnIndex));
                    }
                    if (!hashSet2.isEmpty()) {
                        hashSet = hashSet2;
                    }
                }
                cursorRawQuery.close();
                obj = hashSet == null ? le2.X : hashSet;
                map.put(str, obj);
            } finally {
            }
        }
        return (Set) obj;
    }

    public int g(String str, String str2) {
        long jH = h(str, str2);
        if (jH > 2147483647L) {
            jH = 2147483647L;
        }
        return (int) jH;
    }

    public long h(String str, String str2) {
        Object tg7Var;
        Long lY;
        if (f(str).isEmpty()) {
            return 0L;
        }
        try {
            Map map = (Map) i81.L0(((ij) this.Y).a("SELECT COUNT(*) AS n FROM \"" + str + "\"" + (str2 != null ? " WHERE ".concat(str2) : ""), ge2.X));
            tg7Var = Long.valueOf((map == null || (lY = st3.y("n", map)) == null) ? 0L : lY.longValue());
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = 0L;
        }
        return ((Number) tg7Var).longValue();
    }

    public xi2 j() throws IOException {
        Map map;
        Set setF = f("event");
        if (!setF.contains("songId") || !setF.contains("timestamp") || !setF.contains("playTime") || (map = (Map) i81.L0(((ij) this.Y).a("SELECT COUNT(*) AS n, MAX(\"playTime\") AS m FROM \"event\"", ge2.X))) == null) {
            return xi2.c;
        }
        Long lY = st3.y("n", map);
        return new xi2(lY != null ? lY.longValue() : 0L, st3.y("m", map));
    }

    public qz l(jx2 jx2Var, ty tyVar) {
        Boolean boolValueOf;
        boolean zBooleanValue;
        jx2Var.getClass();
        int i = jx2Var.H;
        tyVar.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return qz.d;
        }
        Context context = (Context) this.Y;
        Boolean bool = (Boolean) this.Z;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (context != null) {
                String parameters = oz.l0(context).getParameters("offloadVariableRateSupported");
                boolValueOf = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.Z = boolValueOf;
            } else {
                boolValueOf = Boolean.FALSE;
                this.Z = boolValueOf;
            }
            zBooleanValue = boolValueOf.booleanValue();
        }
        String str = jx2Var.o;
        str.getClass();
        int iB = tj5.b(str, jx2Var.k);
        if (iB == 0 || i2 < ao9.p(iB)) {
            return qz.d;
        }
        int iQ = ao9.q(jx2Var.G);
        if (iQ == 0) {
            return qz.d;
        }
        try {
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i).setChannelMask(iQ).setEncoding(iB).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(audioFormatBuild, tyVar.c());
                if ((directPlaybackSupport & 1) == 0) {
                    return qz.d;
                }
                z = (directPlaybackSupport & 3) == 3;
                pz pzVar = new pz();
                pzVar.a = true;
                pzVar.b = z;
                pzVar.c = zBooleanValue;
                return pzVar.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(audioFormatBuild, tyVar.c())) {
                    return qz.d;
                }
                pz pzVar2 = new pz();
                pzVar2.a = true;
                pzVar2.c = zBooleanValue;
                return pzVar2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatBuild, tyVar.c());
            if (playbackOffloadSupport == 0) {
                return qz.d;
            }
            pz pzVar3 = new pz();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                z = true;
            }
            pzVar3.a = true;
            pzVar3.b = z;
            pzVar3.c = zBooleanValue;
            return pzVar3.a();
        } catch (IllegalArgumentException unused) {
            return qz.d;
        }
    }

    public ac0 m() throws nw5 {
        int[] iArr;
        ac0 ac0Var = (ac0) this.Z;
        if (ac0Var != null) {
            return ac0Var;
        }
        aj0 aj0Var = (aj0) this.Y;
        ac0 ac0Var2 = (ac0) aj0Var.h0;
        if (ac0Var2 == null) {
            i05 i05Var = (i05) aj0Var.X;
            int i = i05Var.b;
            int i2 = i05Var.c;
            int i3 = 0;
            boolean z = true;
            if (i < 40 || i2 < 40) {
                ac0 ac0Var3 = new ac0(i, i2);
                if (((byte[]) aj0Var.Y).length < i) {
                    aj0Var.Y = new byte[i];
                }
                int i4 = 0;
                while (true) {
                    iArr = (int[]) aj0Var.Z;
                    if (i4 >= 32) {
                        break;
                    }
                    iArr[i4] = 0;
                    i4++;
                }
                for (int i5 = 1; i5 < 5; i5++) {
                    byte[] bArrD = i05Var.d((i2 * i5) / 5, (byte[]) aj0Var.Y);
                    int i6 = (i * 4) / 5;
                    for (int i7 = i / 5; i7 < i6; i7++) {
                        int i8 = (bArrD[i7] & 255) >> 3;
                        iArr[i8] = iArr[i8] + 1;
                    }
                }
                int length = iArr.length;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < length; i12++) {
                    int i13 = iArr[i12];
                    if (i13 > i9) {
                        i11 = i12;
                        i9 = i13;
                    }
                    if (i13 > i10) {
                        i10 = i13;
                    }
                }
                int i14 = 0;
                int i15 = 0;
                for (int i16 = 0; i16 < length; i16++) {
                    int i17 = i16 - i11;
                    int i18 = iArr[i16] * i17 * i17;
                    if (i18 > i15) {
                        i14 = i16;
                        i15 = i18;
                    }
                }
                if (i11 <= i14) {
                    int i19 = i11;
                    i11 = i14;
                    i14 = i19;
                }
                if (i11 - i14 <= length / 16) {
                    throw nw5.a();
                }
                int i20 = i11 - 1;
                int i21 = -1;
                int i22 = i20;
                while (i20 > i14) {
                    int i23 = i20 - i14;
                    int i24 = (i10 - iArr[i20]) * (i11 - i20) * i23 * i23;
                    if (i24 > i21) {
                        i22 = i20;
                        i21 = i24;
                    }
                    i20--;
                }
                int i25 = i22 << 3;
                byte[] bArrC = i05Var.c();
                for (int i26 = 0; i26 < i2; i26++) {
                    int i27 = i26 * i;
                    for (int i28 = 0; i28 < i; i28++) {
                        if ((bArrC[i27 + i28] & 255) < i25) {
                            ac0Var3.c(i28, i26);
                        }
                    }
                }
                aj0Var.h0 = ac0Var3;
                ac0Var2 = ac0Var3;
            } else {
                byte[] bArrC2 = i05Var.c();
                int i29 = i >> 3;
                if ((i & 7) != 0) {
                    i29++;
                }
                int i30 = i2 >> 3;
                if ((i2 & 7) != 0) {
                    i30++;
                }
                int i31 = i2 - 8;
                int i32 = i - 8;
                int i33 = 2;
                int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i30, i29);
                int i34 = 0;
                while (true) {
                    int i35 = 8;
                    if (i34 >= i30) {
                        break;
                    }
                    int i36 = i3;
                    int i37 = i34 << 3;
                    if (i37 > i31) {
                        i37 = i31;
                    }
                    boolean z2 = z;
                    int i38 = i36;
                    while (i38 < i29) {
                        int i39 = i33;
                        int i40 = i38 << 3;
                        if (i40 > i32) {
                            i40 = i32;
                        }
                        int i41 = (i37 * i) + i40;
                        int i42 = i36;
                        int i43 = i42;
                        int i44 = i43;
                        int i45 = 255;
                        while (i42 < i35) {
                            byte[] bArr = bArrC2;
                            int i46 = i37;
                            int i47 = i36;
                            int i48 = i44;
                            int i49 = i45;
                            while (i47 < i35) {
                                int i50 = i47;
                                int i51 = bArr[i41 + i47] & 255;
                                i43 += i51;
                                if (i51 < i49) {
                                    i49 = i51;
                                }
                                if (i51 > i48) {
                                    i48 = i51;
                                }
                                i47 = i50 + 1;
                                i35 = 8;
                            }
                            if (i48 - i49 > 24) {
                                while (true) {
                                    i42++;
                                    i41 += i;
                                    if (i42 < 8) {
                                        int i52 = i36;
                                        for (int i53 = 8; i52 < i53; i53 = 8) {
                                            i43 += bArr[i41 + i52] & 255;
                                            i52++;
                                            i49 = i49;
                                        }
                                    }
                                }
                            }
                            i42++;
                            i41 += i;
                            i45 = i49;
                            bArrC2 = bArr;
                            i37 = i46;
                            i35 = 8;
                            i44 = i48;
                        }
                        byte[] bArr2 = bArrC2;
                        int i54 = i37;
                        int i55 = i43 >> 6;
                        int i56 = i45;
                        if (i44 - i56 <= 24) {
                            i55 = i56 / 2;
                            if (i34 > 0 && i38 > 0) {
                                int[] iArr3 = iArr2[i34 - 1];
                                int i57 = i38 - 1;
                                int i58 = (((iArr2[i34][i57] * 2) + iArr3[i38]) + iArr3[i57]) / 4;
                                if (i56 < i58) {
                                    i55 = i58;
                                }
                            }
                        }
                        iArr2[i34][i38] = i55;
                        i38++;
                        i33 = i39;
                        bArrC2 = bArr2;
                        i37 = i54;
                        i35 = 8;
                    }
                    i34++;
                    i3 = i36;
                    z = z2;
                }
                byte[] bArr3 = bArrC2;
                int i59 = i3;
                int i60 = i33;
                ac0Var2 = new ac0(i, i2);
                int i61 = i59;
                while (i61 < i30) {
                    int i62 = i61 << 3;
                    if (i62 > i31) {
                        i62 = i31;
                    }
                    int iMin = i61 < i60 ? 2 : Math.min(i61, i30 - 3);
                    int i63 = i59;
                    while (i63 < i29) {
                        int i64 = i63 << 3;
                        if (i64 > i32) {
                            i64 = i32;
                        }
                        int iMin2 = i63 < 2 ? 2 : Math.min(i63, i29 - 3);
                        int i65 = i61;
                        int i66 = -2;
                        int i67 = i59;
                        for (int i68 = 2; i66 <= i68; i68 = 2) {
                            int[] iArr4 = iArr2[iMin + i66];
                            i67 = iArr4[iMin2 - 2] + iArr4[iMin2 - 1] + iArr4[iMin2] + iArr4[iMin2 + 1] + iArr4[iMin2 + 2] + i67;
                            i66++;
                        }
                        int i69 = i67 / 25;
                        int i70 = (i62 * i) + i64;
                        int i71 = i29;
                        int i72 = i59;
                        while (true) {
                            if (i72 < 8) {
                                int i73 = i62;
                                int i74 = i59;
                                for (int i75 = 8; i74 < i75; i75 = 8) {
                                    int i76 = i74;
                                    if ((bArr3[i70 + i74] & 255) <= i69) {
                                        ac0Var2.c(i64 + i76, i73 + i72);
                                    }
                                    i74 = i76 + 1;
                                }
                                i72++;
                                i70 += i;
                                i62 = i73;
                            }
                        }
                        i63++;
                        i61 = i65;
                        i29 = i71;
                    }
                    i60 = 2;
                    i61++;
                }
                aj0Var.h0 = ac0Var2;
            }
        }
        this.Z = ac0Var2;
        return ac0Var2;
    }

    public ClipboardManager n() {
        ClipboardManager clipboardManager = (ClipboardManager) this.Z;
        if (clipboardManager != null) {
            return clipboardManager;
        }
        Object systemService = ((Context) this.Y).getSystemService("clipboard");
        systemService.getClass();
        ClipboardManager clipboardManager2 = (ClipboardManager) systemService;
        this.Z = clipboardManager2;
        return clipboardManager2;
    }

    public dn2 o(Object... objArr) {
        Constructor constructorI;
        synchronized (((AtomicBoolean) this.Z)) {
            if (!((AtomicBoolean) this.Z).get()) {
                try {
                    constructorI = ((ju1) this.Y).i();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.Z).set(true);
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
            constructorI = null;
        }
        if (constructorI == null) {
            return null;
        }
        try {
            return (dn2) constructorI.newInstance(objArr);
        } catch (Exception e2) {
            throw new IllegalStateException("Unexpected error creating extractor", e2);
        }
    }

    public b85 p() {
        return (b85) ((e86) this.Z).getValue();
    }

    public v74 q() {
        c84 c84Var = (c84) this.Y;
        p74 p74Var = (p74) c84Var.n0.g(this.Z);
        if (p74Var != null) {
            return (v74) c84Var.j0.g(p74Var);
        }
        return null;
    }

    public boolean s() {
        return f("song").contains("id") && f("song").contains("title") && f("playlist").contains("id");
    }

    public String toString() {
        switch (this.X) {
            case 7:
                try {
                    return m().toString();
                } catch (nw5 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public int u(String str) {
        str.getClass();
        Integer num = (Integer) ((HashMap) this.Z).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public void v(String str) {
        str.getClass();
        Iterator it = ((List) ((py) this.Z).a).iterator();
        while (it.hasNext()) {
            ((CameraCaptureSession.StateCallback) it.next()).onClosed((rd7) this.Y);
        }
    }

    public void w(String str) {
        str.getClass();
        Iterator it = ((List) ((py) this.Z).a).iterator();
        while (it.hasNext()) {
            ((CameraCaptureSession.StateCallback) it.next()).onConfigureFailed((rd7) this.Y);
        }
    }

    public void x(String str) {
        str.getClass();
        Iterator it = ((List) ((py) this.Z).a).iterator();
        while (it.hasNext()) {
            ((CameraCaptureSession.StateCallback) it.next()).onConfigured((rd7) this.Y);
        }
    }

    public void y(z61 z61Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.Y).entrySet()) {
            if (entry.getKey() != null) {
                df5.b();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!i(z61Var, list).equals(i((z61) this.Z, list))) {
                    throw null;
                }
            }
        }
        this.Z = z61Var;
    }

    public void z(Exception exc, boolean z) {
        this.Z = null;
        HashSet hashSet = (HashSet) this.Y;
        fm3 fm3VarK = fm3.k(hashSet);
        hashSet.clear();
        xt2 xt2VarM = fm3VarK.listIterator(0);
        while (xt2VarM.hasNext()) {
            jv1 jv1Var = (jv1) xt2VarM.next();
            jv1Var.getClass();
            jv1Var.k(exc, z ? 1 : 3);
        }
    }

    public /* synthetic */ xd5(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    public xd5(p74 p74Var, b85 b85Var) {
        this.X = (byte) 27;
        this.Y = p74Var;
        this.Z = n62.N(b85Var);
    }

    public xd5(lp0 lp0Var) {
        this.X = (byte) 18;
        this.Y = lp0Var;
        this.Z = (DngCreatorSizeMismatchQuirk) w12.a().b(DngCreatorSizeMismatchQuirk.class);
    }

    public xd5(p77 p77Var) {
        Object r24Var;
        this.X = (byte) 3;
        this.Y = p77Var;
        byte b = 1;
        char c = 1;
        char c2 = 1;
        if (c93.a) {
            r24Var = new no3(b, false);
        } else {
            int i = Build.VERSION.SDK_INT;
            if (i != 26 && i != 27) {
                r24Var = new no3((byte) (c2 == true ? 1 : 0), (boolean) (c == true ? 1 : 0));
            } else {
                r24Var = new r24((byte) 4);
            }
        }
        this.Z = r24Var;
    }

    public xd5(jx2 jx2Var, int[] iArr) {
        this.X = (byte) 20;
        jx2Var.getClass();
        this.Y = jx2Var;
        this.Z = iArr;
    }

    public xd5(File file) {
        this.X = (byte) 4;
        this.Y = file;
        this.Z = new File(file.getPath() + ".bak");
    }

    public xd5(Context context) {
        this.X = (byte) 14;
        this.Y = context == null ? null : context.getApplicationContext();
    }

    public xd5(byte b) {
        this.X = b;
        switch (b) {
            case DictionaryEntry.BASE_FORM /* 10 */:
                this.Y = new rd7();
                this.Z = rw.w(ge2.X);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                this.Y = new HashMap();
                this.Z = new ArrayList();
                break;
            case 15:
                this.Y = new HashSet();
                break;
            case 19:
                break;
            case 22:
                this.Y = new HashMap();
                this.Z = z61.b;
                break;
            default:
                this.Y = ByteBuffer.allocateDirect(500);
                break;
        }
    }

    public xd5(a07 a07Var, x89 x89Var) {
        this.X = (byte) 9;
        a07Var.getClass();
        x89Var.getClass();
        this.Y = a07Var;
        this.Z = x89Var;
    }

    public xd5(ij ijVar) {
        this.X = (byte) 5;
        this.Y = ijVar;
        this.Z = new HashMap();
    }

    public xd5(MediaCodec.CryptoInfo cryptoInfo) {
        this.X = (byte) 13;
        this.Y = cryptoInfo;
        this.Z = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public xd5(ArrayList arrayList, ArrayList arrayList2) {
        this.X = (byte) 24;
        int size = arrayList.size();
        this.Y = new int[size];
        this.Z = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.Y)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.Z)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public xd5(int i, int i2) {
        this.X = (byte) 24;
        this.Y = new int[]{i, i2};
        this.Z = new float[]{0.0f, 1.0f};
    }

    public xd5(int i, int i2, int i3) {
        this.X = (byte) 24;
        this.Y = new int[]{i, i2, i3};
        this.Z = new float[]{0.0f, 0.5f, 1.0f};
    }

    public xd5(List list) {
        this.X = (byte) 26;
        list.getClass();
        this.Y = list;
        this.Z = new HashMap(list.size() * 2);
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            ((HashMap) this.Z).put((String) it.next(), Integer.valueOf(i));
            i++;
        }
    }

    public xd5(lz1 lz1Var) {
        this.X = (byte) 17;
        this.Z = lz1Var;
    }

    public /* synthetic */ xd5(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    public xd5(ju1 ju1Var) {
        this.X = (byte) 16;
        this.Y = ju1Var;
        this.Z = new AtomicBoolean(false);
    }
}

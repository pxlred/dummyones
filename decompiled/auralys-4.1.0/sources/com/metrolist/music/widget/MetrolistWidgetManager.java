package com.metrolist.music.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.RemoteViews;
import coil3.ImageLoader$Builder$$ExternalSyntheticLambda1;
import com.metrolist.music.MainActivity;
import com.metrolist.music.db.MusicDatabase;
import com.valentinilk.shimmer.ShimmerModifierKt$shimmer$1$1;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MetrolistWidgetManager {
    public Bitmap cachedAlbumArt;
    public String cachedArtworkUri;
    public Bitmap cachedCircularAlbumArt;
    public final Context context;
    public final SynchronizedLazyImpl imageLoader$delegate;
    public final PlaylistWidgetManager playlistWidgetManager;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.widget.MetrolistWidgetManager$updateWidgets$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public long J$0;
        public long J$1;
        public String L$0;
        public String L$1;
        public String L$2;
        public AppWidgetManager L$3;
        public boolean Z$0;
        public boolean Z$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MetrolistWidgetManager.this.updateWidgets(null, null, null, false, false, 0L, 0L, this);
        }
    }

    public MetrolistWidgetManager(Context context, MusicDatabase musicDatabase, PlaylistWidgetManager playlistWidgetManager) {
        musicDatabase.getClass();
        playlistWidgetManager.getClass();
        this.context = context;
        this.playlistWidgetManager = playlistWidgetManager;
        this.imageLoader$delegate = new SynchronizedLazyImpl(new ImageLoader$Builder$$ExternalSyntheticLambda1((byte) 20, this));
    }

    public static Bitmap getCircularBitmap(Bitmap bitmap) {
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin);
        bitmapCreateBitmap.getClass();
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap2.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        float f = iMin / 2.0f;
        canvas.drawCircle(f, f, f, paint);
        if (!bitmapCreateBitmap.equals(bitmap)) {
            bitmapCreateBitmap.recycle();
        }
        return bitmapCreateBitmap2;
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap) {
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin);
        bitmapCreateBitmap.getClass();
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap2.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        float f = iMin;
        canvas.drawRoundRect(new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f, f), 48.0f, 48.0f, paint);
        if (!bitmapCreateBitmap.equals(bitmap)) {
            bitmapCreateBitmap.recycle();
        }
        return bitmapCreateBitmap2;
    }

    public final PendingIntent getOpenAppIntent() {
        Context context = this.context;
        PendingIntent activity = PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) MainActivity.class), 201326592);
        activity.getClass();
        return activity;
    }

    public final PendingIntent getPlayPauseIntent() {
        Context context = this.context;
        Intent intent = new Intent(context, (Class<?>) MusicWidgetReceiver.class);
        intent.setAction("com.metrolist.music.widget.PLAY_PAUSE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 1, intent, 201326592);
        broadcast.getClass();
        return broadcast;
    }

    public final Bitmap getRoundedDefaultIcon() throws PackageManager.NameNotFoundException {
        Context context = this.context;
        Drawable applicationIcon = context.getPackageManager().getApplicationIcon(context.getPackageName());
        applicationIcon.getClass();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(300, 300, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        applicationIcon.setBounds(0, 0, 300, 300);
        applicationIcon.draw(canvas);
        return getRoundedCornerBitmap(bitmapCreateBitmap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateWidgets(String str, String str2, String str3, boolean z, boolean z2, long j, long j2, ContinuationImpl continuationImpl) throws Throwable {
        AnonymousClass1 anonymousClass1;
        boolean z3;
        boolean z4;
        long j3;
        String str4;
        long j4;
        String str5;
        Bitmap bitmap;
        AppWidgetManager appWidgetManager;
        String str6;
        Object obj;
        Bitmap circularBitmap;
        String str7;
        int[] appWidgetIds;
        RemoteViews remoteViews;
        String str8;
        Context context;
        String str9;
        boolean z5;
        boolean z6;
        int[] appWidgetIds2;
        int i;
        int i2;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object obj2 = anonymousClass1.result;
        int i4 = anonymousClass1.label;
        Context context2 = this.context;
        Object[] objArr = 0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj2);
            AppWidgetManager appWidgetManager2 = AppWidgetManager.getInstance(context2);
            if (str3 != null && str3.equals(this.cachedArtworkUri) && (bitmap = this.cachedAlbumArt) != null) {
                str5 = str2;
                z3 = z;
                z4 = z2;
                j3 = j;
                str4 = str3;
                appWidgetManager = appWidgetManager2;
                circularBitmap = this.cachedCircularAlbumArt;
                str6 = str;
                j4 = j2;
                Bitmap bitmap2 = bitmap;
                str7 = str4;
                appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context2, (Class<?>) MusicWidgetReceiver.class));
                appWidgetIds.getClass();
                if (appWidgetIds.length != 0) {
                }
                str9 = str6;
                Context context3 = context2;
                z5 = z3;
                z6 = z4;
                appWidgetIds2 = appWidgetManager.getAppWidgetIds(new ComponentName(context3, (Class<?>) TurntableWidgetReceiver.class));
                appWidgetIds2.getClass();
                if (appWidgetIds2.length != 0) {
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.Z$0 = z5;
                anonymousClass1.Z$1 = z6;
                anonymousClass1.J$0 = j3;
                anonymousClass1.J$1 = j4;
                anonymousClass1.label = 2;
                if (this.playlistWidgetManager.updateWidgets(str9, str5, str7, z5, z6, j3, j4, anonymousClass1) == coroutineSingletons) {
                }
                return Unit.INSTANCE;
            }
            if (str3 == null) {
                z3 = z;
                z4 = z2;
                j3 = j;
                str4 = str3;
                j4 = j2;
                str5 = str2;
                bitmap = null;
                appWidgetManager = appWidgetManager2;
                str6 = str;
                circularBitmap = bitmap != null ? getCircularBitmap(bitmap) : null;
                this.cachedArtworkUri = str4;
                this.cachedAlbumArt = bitmap;
                this.cachedCircularAlbumArt = circularBitmap;
                Bitmap bitmap22 = bitmap;
                str7 = str4;
                appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context2, (Class<?>) MusicWidgetReceiver.class));
                appWidgetIds.getClass();
                if (appWidgetIds.length != 0) {
                    int length = appWidgetIds.length;
                    int i5 = 0;
                    while (i5 < length) {
                        int i6 = i5;
                        int i7 = appWidgetIds[i6];
                        int i8 = length;
                        Bundle appWidgetOptions = appWidgetManager.getAppWidgetOptions(i7);
                        appWidgetOptions.getClass();
                        int i9 = appWidgetOptions.getInt("appWidgetMinWidth");
                        boolean z7 = z4;
                        int i10 = appWidgetOptions.getInt("appWidgetMinHeight");
                        boolean z8 = z3;
                        if (i9 < 180 && i10 < 100) {
                            remoteViews = new RemoteViews(context2.getPackageName(), R.layout.widget_compact_square);
                            if (bitmap22 != null) {
                                remoteViews.setImageViewBitmap(R.id.widget_compact_album_art, getRoundedCornerBitmap(bitmap22));
                            } else {
                                remoteViews.setImageViewBitmap(R.id.widget_compact_album_art, getRoundedDefaultIcon());
                            }
                            remoteViews.setImageViewResource(R.id.widget_compact_play_pause, z8 ? R.drawable.ic_widget_pause_low : R.drawable.ic_widget_play_low);
                            remoteViews.setOnClickPendingIntent(R.id.widget_compact_album_art, getOpenAppIntent());
                            remoteViews.setOnClickPendingIntent(R.id.widget_compact_play_container, getPlayPauseIntent());
                        } else if (i9 < 180 || i10 >= 100) {
                            remoteViews = new RemoteViews(context2.getPackageName(), R.layout.widget_music_player);
                            remoteViews.setTextViewText(R.id.widget_song_title, str6);
                            remoteViews.setTextViewText(R.id.widget_artist_name, str5);
                            if (bitmap22 != null) {
                                remoteViews.setImageViewBitmap(R.id.widget_album_art, getRoundedCornerBitmap(bitmap22));
                            } else {
                                remoteViews.setImageViewBitmap(R.id.widget_album_art, getRoundedDefaultIcon());
                            }
                            remoteViews.setImageViewResource(R.id.widget_play_pause, z8 ? R.drawable.ic_widget_pause : R.drawable.ic_widget_play);
                            remoteViews.setImageViewResource(R.id.widget_like_button, z7 ? R.drawable.ic_widget_heart_nav : R.drawable.ic_widget_heart_outline_nav);
                            str8 = str6;
                            if (j3 > 0) {
                                context = context2;
                                remoteViews.setInt(R.id.widget_progress_fill, "setImageLevel", (int) ((j4 / j3) * 10000.0d));
                            } else {
                                context = context2;
                                remoteViews.setInt(R.id.widget_progress_fill, "setImageLevel", 0);
                            }
                            remoteViews.setOnClickPendingIntent(R.id.widget_album_art, getOpenAppIntent());
                            remoteViews.setOnClickPendingIntent(R.id.widget_play_pause_container, getPlayPauseIntent());
                            Intent intent = new Intent(context, (Class<?>) MusicWidgetReceiver.class);
                            intent.setAction("com.metrolist.music.widget.LIKE");
                            PendingIntent broadcast = PendingIntent.getBroadcast(context, 2, intent, 201326592);
                            broadcast.getClass();
                            remoteViews.setOnClickPendingIntent(R.id.widget_like_button, broadcast);
                            appWidgetManager.updateAppWidget(i7, remoteViews);
                            i5 = i6 + 1;
                            z4 = z7;
                            context2 = context;
                            z3 = z8;
                            str6 = str8;
                            length = i8;
                        } else {
                            remoteViews = new RemoteViews(context2.getPackageName(), R.layout.widget_compact_wide);
                            remoteViews.setTextViewText(R.id.widget_wide_song_title, str6);
                            remoteViews.setTextViewText(R.id.widget_wide_artist_name, str5);
                            if (bitmap22 != null) {
                                remoteViews.setImageViewBitmap(R.id.widget_wide_album_art, getRoundedCornerBitmap(bitmap22));
                            } else {
                                remoteViews.setImageViewBitmap(R.id.widget_wide_album_art, getRoundedDefaultIcon());
                            }
                            remoteViews.setImageViewResource(R.id.widget_wide_play_pause, z8 ? R.drawable.ic_widget_pause_low : R.drawable.ic_widget_play_low);
                            remoteViews.setImageViewResource(R.id.widget_wide_like_button, z7 ? R.drawable.ic_widget_heart_nav : R.drawable.ic_widget_heart_outline_nav);
                            remoteViews.setOnClickPendingIntent(R.id.widget_wide_album_art, getOpenAppIntent());
                            remoteViews.setOnClickPendingIntent(R.id.widget_wide_play_container, getPlayPauseIntent());
                            Intent intent2 = new Intent(context2, (Class<?>) MusicWidgetReceiver.class);
                            intent2.setAction("com.metrolist.music.widget.LIKE");
                            PendingIntent broadcast2 = PendingIntent.getBroadcast(context2, 2, intent2, 201326592);
                            broadcast2.getClass();
                            remoteViews.setOnClickPendingIntent(R.id.widget_wide_like_button, broadcast2);
                        }
                        str8 = str6;
                        context = context2;
                        appWidgetManager.updateAppWidget(i7, remoteViews);
                        i5 = i6 + 1;
                        z4 = z7;
                        context2 = context;
                        z3 = z8;
                        str6 = str8;
                        length = i8;
                    }
                }
                str9 = str6;
                Context context32 = context2;
                z5 = z3;
                z6 = z4;
                appWidgetIds2 = appWidgetManager.getAppWidgetIds(new ComponentName(context32, (Class<?>) TurntableWidgetReceiver.class));
                appWidgetIds2.getClass();
                if (appWidgetIds2.length != 0) {
                    RemoteViews remoteViews2 = new RemoteViews(context32.getPackageName(), R.layout.widget_turntable);
                    if (circularBitmap != null) {
                        remoteViews2.setImageViewBitmap(R.id.widget_turntable_album_art, circularBitmap);
                        i2 = R.id.widget_turntable_album_art;
                        i = 0;
                    } else {
                        Drawable applicationIcon = context32.getPackageManager().getApplicationIcon(context32.getPackageName());
                        applicationIcon.getClass();
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(300, 300, Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap.getClass();
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        i = 0;
                        applicationIcon.setBounds(0, 0, 300, 300);
                        applicationIcon.draw(canvas);
                        Bitmap circularBitmap2 = getCircularBitmap(bitmapCreateBitmap);
                        i2 = R.id.widget_turntable_album_art;
                        remoteViews2.setImageViewBitmap(R.id.widget_turntable_album_art, circularBitmap2);
                    }
                    remoteViews2.setImageViewResource(R.id.widget_turntable_play_pause, z5 ? R.drawable.ic_widget_pause_secondary : R.drawable.ic_widget_play_secondary);
                    remoteViews2.setOnClickPendingIntent(i2, getOpenAppIntent());
                    Intent intent3 = new Intent(context32, (Class<?>) TurntableWidgetReceiver.class);
                    intent3.setAction("com.metrolist.music.widget.TURNTABLE_PLAY_PAUSE");
                    PendingIntent broadcast3 = PendingIntent.getBroadcast(context32, 3, intent3, 201326592);
                    broadcast3.getClass();
                    remoteViews2.setOnClickPendingIntent(R.id.widget_turntable_play_container, broadcast3);
                    Intent intent4 = new Intent(context32, (Class<?>) TurntableWidgetReceiver.class);
                    intent4.setAction("com.metrolist.music.widget.TURNTABLE_PREVIOUS");
                    PendingIntent broadcast4 = PendingIntent.getBroadcast(context32, 5, intent4, 201326592);
                    broadcast4.getClass();
                    remoteViews2.setOnClickPendingIntent(R.id.widget_turntable_prev_button, broadcast4);
                    Intent intent5 = new Intent(context32, (Class<?>) TurntableWidgetReceiver.class);
                    intent5.setAction("com.metrolist.music.widget.TURNTABLE_NEXT");
                    PendingIntent broadcast5 = PendingIntent.getBroadcast(context32, 4, intent5, 201326592);
                    broadcast5.getClass();
                    remoteViews2.setOnClickPendingIntent(R.id.widget_turntable_next_button, broadcast5);
                    int length2 = appWidgetIds2.length;
                    for (int i11 = i; i11 < length2; i11++) {
                        appWidgetManager.updateAppWidget(appWidgetIds2[i11], remoteViews2);
                    }
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.Z$0 = z5;
                anonymousClass1.Z$1 = z6;
                anonymousClass1.J$0 = j3;
                anonymousClass1.J$1 = j4;
                anonymousClass1.label = 2;
                if (this.playlistWidgetManager.updateWidgets(str9, str5, str7, z5, z6, j3, j4, anonymousClass1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.INSTANCE;
            }
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = str2;
            anonymousClass1.L$2 = str3;
            anonymousClass1.L$3 = appWidgetManager2;
            z3 = z;
            anonymousClass1.Z$0 = z3;
            z4 = z2;
            anonymousClass1.Z$1 = z4;
            j3 = j;
            anonymousClass1.J$0 = j3;
            anonymousClass1.J$1 = j2;
            anonymousClass1.label = 1;
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            Object objWithContext = AwaitKt.withContext(DefaultIoScheduler.INSTANCE, new ShimmerModifierKt$shimmer$1$1((Object) this, (Object) str3, (Continuation) (objArr == true ? 1 : 0), (byte) 2), anonymousClass1);
            if (objWithContext == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objWithContext;
            appWidgetManager = appWidgetManager2;
            str6 = str;
            str4 = str3;
            str5 = str2;
            j4 = j2;
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    ResultKt.throwOnFailure(obj2);
                    return Unit.INSTANCE;
                }
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j5 = anonymousClass1.J$1;
            j3 = anonymousClass1.J$0;
            boolean z9 = anonymousClass1.Z$1;
            boolean z10 = anonymousClass1.Z$0;
            appWidgetManager = anonymousClass1.L$3;
            str4 = anonymousClass1.L$2;
            str5 = anonymousClass1.L$1;
            str6 = anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj2);
            z4 = z9;
            z3 = z10;
            obj = obj2;
            j4 = j5;
        }
        bitmap = (Bitmap) obj;
        if (bitmap != null) {
        }
        this.cachedArtworkUri = str4;
        this.cachedAlbumArt = bitmap;
        this.cachedCircularAlbumArt = circularBitmap;
        Bitmap bitmap222 = bitmap;
        str7 = str4;
        appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context2, (Class<?>) MusicWidgetReceiver.class));
        appWidgetIds.getClass();
        if (appWidgetIds.length != 0) {
        }
        str9 = str6;
        Context context322 = context2;
        z5 = z3;
        z6 = z4;
        appWidgetIds2 = appWidgetManager.getAppWidgetIds(new ComponentName(context322, (Class<?>) TurntableWidgetReceiver.class));
        appWidgetIds2.getClass();
        if (appWidgetIds2.length != 0) {
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.Z$0 = z5;
        anonymousClass1.Z$1 = z6;
        anonymousClass1.J$0 = j3;
        anonymousClass1.J$1 = j4;
        anonymousClass1.label = 2;
        if (this.playlistWidgetManager.updateWidgets(str9, str5, str7, z5, z6, j3, j4, anonymousClass1) == coroutineSingletons) {
        }
        return Unit.INSTANCE;
    }
}

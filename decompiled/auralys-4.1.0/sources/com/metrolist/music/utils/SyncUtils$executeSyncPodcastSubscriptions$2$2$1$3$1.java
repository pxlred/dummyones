package com.metrolist.music.utils;

import com.metrolist.innertube.models.Artist;
import com.metrolist.innertube.models.PodcastItem;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.PodcastEntity;
import java.time.LocalDateTime;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okhttp3.ConnectionPool;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ PodcastEntity $dbPodcast;
    public final /* synthetic */ PodcastItem $podcast;
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1(PodcastEntity podcastEntity, PodcastItem podcastItem, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$dbPodcast = podcastEntity;
        this.$podcast = podcastItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        PodcastItem podcastItem = this.$podcast;
        PodcastEntity podcastEntity = this.$dbPodcast;
        switch (b) {
            case 0:
                SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1 syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1 = new SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1(podcastEntity, podcastItem, continuation, (byte) 0);
                syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1.L$0 = obj;
                return syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1;
            default:
                SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1 syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$12 = new SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1(podcastEntity, podcastItem, continuation, (byte) 1);
                syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$12.L$0 = obj;
                return syncUtils$executeSyncPodcastSubscriptions$2$2$1$3$12;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        MusicDatabase musicDatabase = (MusicDatabase) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case 0:
                ((SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1) create(musicDatabase, continuation)).invokeSuspend(unit);
                break;
            default:
                ((SyncUtils$executeSyncPodcastSubscriptions$2$2$1$3$1) create(musicDatabase, continuation)).invokeSuspend(unit);
                break;
        }
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        PodcastEntity podcastEntity = this.$dbPodcast;
        PodcastItem podcastItem = this.$podcast;
        switch (b) {
            case 0:
                String str6 = podcastItem.channelId;
                Artist artist = podcastItem.author;
                MusicDatabase musicDatabase = (MusicDatabase) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (podcastEntity != null) {
                    if (podcastEntity.bookmarkedAt == null) {
                        Timber.Forest.getClass();
                        ConnectionPool.d(new Object[0]);
                        break;
                    } else {
                        Timber.Forest.getClass();
                        ConnectionPool.d(new Object[0]);
                        String str7 = podcastItem.title;
                        String str8 = artist != null ? artist.name : null;
                        String str9 = podcastItem.thumbnail;
                        PodcastEntity podcastEntity2 = this.$dbPodcast;
                        if (str6 != null) {
                            str = str6;
                            LocalDateTime localDateTimeNow = LocalDateTime.now();
                            localDateTimeNow.getClass();
                            PodcastEntity podcastEntityCopy$default = PodcastEntity.copy$default(podcastEntity2, str7, str8, str9, str, null, localDateTimeNow, 417);
                            musicDatabase.getClass();
                            musicDatabase.$$delegate_0.update(podcastEntityCopy$default);
                            break;
                        } else {
                            str2 = artist != null ? artist.id : null;
                            if (str2 == null) {
                                str6 = podcastEntity2.channelId;
                                str = str6;
                                LocalDateTime localDateTimeNow2 = LocalDateTime.now();
                                localDateTimeNow2.getClass();
                                PodcastEntity podcastEntityCopy$default2 = PodcastEntity.copy$default(podcastEntity2, str7, str8, str9, str, null, localDateTimeNow2, 417);
                                musicDatabase.getClass();
                                musicDatabase.$$delegate_0.update(podcastEntityCopy$default2);
                            } else {
                                str = str2;
                                LocalDateTime localDateTimeNow22 = LocalDateTime.now();
                                localDateTimeNow22.getClass();
                                PodcastEntity podcastEntityCopy$default22 = PodcastEntity.copy$default(podcastEntity2, str7, str8, str9, str, null, localDateTimeNow22, 417);
                                musicDatabase.getClass();
                                musicDatabase.$$delegate_0.update(podcastEntityCopy$default22);
                            }
                        }
                    }
                } else {
                    Timber.Forest.getClass();
                    ConnectionPool.d(new Object[0]);
                    String str10 = podcastItem.id;
                    String str11 = podcastItem.title;
                    String str12 = artist != null ? artist.name : null;
                    String str13 = podcastItem.thumbnail;
                    if (str6 == null) {
                        str3 = artist != null ? artist.id : null;
                    } else {
                        str3 = str6;
                    }
                    PodcastEntity podcastEntity3 = new PodcastEntity(str10, str11, str12, str13, str3, LocalDateTime.now(), 448);
                    musicDatabase.getClass();
                    Boxing.boxLong(musicDatabase.$$delegate_0.insert(podcastEntity3));
                    break;
                }
            default:
                String str14 = podcastItem.channelId;
                Artist artist2 = podcastItem.author;
                MusicDatabase musicDatabase2 = (MusicDatabase) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (podcastEntity != null) {
                    if (podcastEntity.bookmarkedAt == null) {
                        Timber.Forest.getClass();
                        ConnectionPool.d(new Object[0]);
                        break;
                    } else {
                        Timber.Forest.getClass();
                        ConnectionPool.d(new Object[0]);
                        String str15 = podcastItem.title;
                        String str16 = artist2 != null ? artist2.name : null;
                        String str17 = podcastItem.thumbnail;
                        PodcastEntity podcastEntity4 = this.$dbPodcast;
                        if (str14 != null) {
                            str4 = str14;
                            LocalDateTime localDateTimeNow3 = LocalDateTime.now();
                            localDateTimeNow3.getClass();
                            PodcastEntity podcastEntityCopy$default3 = PodcastEntity.copy$default(podcastEntity4, str15, str16, str17, str4, null, localDateTimeNow3, 417);
                            musicDatabase2.getClass();
                            musicDatabase2.$$delegate_0.update(podcastEntityCopy$default3);
                            break;
                        } else {
                            str2 = artist2 != null ? artist2.id : null;
                            if (str2 == null) {
                                str14 = podcastEntity4.channelId;
                                str4 = str14;
                                LocalDateTime localDateTimeNow32 = LocalDateTime.now();
                                localDateTimeNow32.getClass();
                                PodcastEntity podcastEntityCopy$default32 = PodcastEntity.copy$default(podcastEntity4, str15, str16, str17, str4, null, localDateTimeNow32, 417);
                                musicDatabase2.getClass();
                                musicDatabase2.$$delegate_0.update(podcastEntityCopy$default32);
                            } else {
                                str4 = str2;
                                LocalDateTime localDateTimeNow322 = LocalDateTime.now();
                                localDateTimeNow322.getClass();
                                PodcastEntity podcastEntityCopy$default322 = PodcastEntity.copy$default(podcastEntity4, str15, str16, str17, str4, null, localDateTimeNow322, 417);
                                musicDatabase2.getClass();
                                musicDatabase2.$$delegate_0.update(podcastEntityCopy$default322);
                            }
                        }
                    }
                } else {
                    Timber.Forest.getClass();
                    ConnectionPool.d(new Object[0]);
                    String str18 = podcastItem.id;
                    String str19 = podcastItem.title;
                    String str20 = artist2 != null ? artist2.name : null;
                    String str21 = podcastItem.thumbnail;
                    if (str14 == null) {
                        str5 = artist2 != null ? artist2.id : null;
                    } else {
                        str5 = str14;
                    }
                    PodcastEntity podcastEntity5 = new PodcastEntity(str18, str19, str20, str21, str5, LocalDateTime.now(), 448);
                    musicDatabase2.getClass();
                    Boxing.boxLong(musicDatabase2.$$delegate_0.insert(podcastEntity5));
                    break;
                }
        }
        return unit;
    }
}

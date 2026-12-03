package okhttp3.internal.connection;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public interface RoutePlanner$Plan {
    void cancel();

    RoutePlanner$ConnectResult connectTcp();

    RoutePlanner$ConnectResult connectTlsEtc();

    RealConnection handleSuccess();

    boolean isReady();

    RoutePlanner$Plan retry();
}

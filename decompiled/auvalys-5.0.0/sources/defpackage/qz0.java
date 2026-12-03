package defpackage;

import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qz0 implements ThreadFactory {
    public final /* synthetic */ byte a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                Thread thread = new Thread(new co0(runnable, (byte) 2), "chord-analysis");
                thread.setDaemon(true);
                return thread;
            case 1:
                Thread thread2 = new Thread(new co0(runnable, (byte) 3), "auvalys-backup");
                thread2.setDaemon(true);
                return thread2;
            case 2:
                Thread thread3 = new Thread(runnable, "mix");
                thread3.setPriority(1);
                return thread3;
            case 3:
                Thread thread4 = new Thread(runnable, "mood");
                thread4.setPriority(1);
                return thread4;
            case 4:
                Thread thread5 = new Thread(runnable, "poster-preview");
                thread5.setPriority(4);
                return thread5;
            case 5:
                Thread thread6 = new Thread(new co0(runnable, (byte) 4), "poster-enhance");
                thread6.setDaemon(true);
                return thread6;
            case 6:
                Thread thread7 = new Thread(new co0(runnable, (byte) 5), "poster-videocut");
                thread7.setDaemon(true);
                return thread7;
            default:
                Thread thread8 = new Thread(new co0(runnable, (byte) 6), "poster-video-read");
                thread8.setDaemon(true);
                return thread8;
        }
    }
}

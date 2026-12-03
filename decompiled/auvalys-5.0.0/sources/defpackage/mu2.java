package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.auvalys.music.playback.PlaybackService;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mu2 {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public Object h;
    public Object i;
    public final Object j;

    public mu2(PlaybackService playbackService, aj0 aj0Var, ck1 ck1Var, eg6 eg6Var, aw9 aw9Var) {
        aj0Var.getClass();
        ck1Var.getClass();
        aw9Var.getClass();
        this.c = aj0Var;
        this.d = ck1Var;
        this.e = eg6Var;
        this.f = aw9Var;
        this.g = (AudioManager) playbackService.getSystemService(AudioManager.class);
        Handler handler = new Handler(Looper.getMainLooper());
        AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setOnAudioFocusChangeListener(new dz(this, (byte) 1), handler).setWillPauseWhenDucked(false).build();
        audioFocusRequestBuild.getClass();
        this.j = audioFocusRequestBuild;
    }

    public void a(Object obj) {
        obj.getClass();
        synchronized (this.j) {
            try {
                if (this.a) {
                    return;
                }
                ((CopyOnWriteArraySet) this.g).add(new dl4(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        dx8 dx8Var = (dx8) this.e;
        ArrayDeque arrayDeque = (ArrayDeque) this.h;
        if (this.b) {
            w02.L(Thread.currentThread() == ((Thread) this.d));
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) this.i;
        if (arrayDeque2.isEmpty()) {
            return;
        }
        if (((cl4) this.f) != null) {
            dx8Var.getClass();
            Handler handler = dx8Var.a;
            if (!handler.hasMessages(1)) {
                cx8 cx8VarA = dx8Var.a(1);
                Message message = cx8VarA.a;
                message.getClass();
                handler.sendMessageAtFrontOfQueue(message);
                cx8VarA.a();
            }
        }
        boolean zIsEmpty = arrayDeque.isEmpty();
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        if (zIsEmpty) {
            while (!arrayDeque.isEmpty()) {
                ((Runnable) arrayDeque.peekFirst()).run();
                arrayDeque.removeFirst();
            }
        }
    }

    public void c() {
        yi8 yi8Var = (yi8) this.h;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        aw9 aw9Var = (aw9) this.f;
        aw9Var.getClass();
        aw9Var.e = v62.A(1.0f, 0.0f, 1.0f);
        aw9Var.a.a();
    }

    public void d(int i, bl4 bl4Var) {
        if (this.b) {
            w02.L(Thread.currentThread() == ((Thread) this.d));
        }
        ((ArrayDeque) this.i).add(new sm0((Object) new CopyOnWriteArraySet((CopyOnWriteArraySet) this.g), i, (Object) bl4Var, (byte) 3));
    }

    public void e() {
        if (this.b) {
            w02.L(Thread.currentThread() == ((Thread) this.d));
        }
        synchronized (this.j) {
            this.a = true;
        }
        Iterator it = ((CopyOnWriteArraySet) this.g).iterator();
        while (it.hasNext()) {
            dl4 dl4Var = (dl4) it.next();
            cl4 cl4Var = (cl4) this.f;
            dl4Var.d = true;
            if (cl4Var != null && dl4Var.c) {
                dl4Var.c = false;
                cl4Var.g(dl4Var.a, dl4Var.b.d());
            }
        }
        ((CopyOnWriteArraySet) this.g).clear();
    }

    public void f(Object obj) {
        if (this.b) {
            w02.L(Thread.currentThread() == ((Thread) this.d));
        }
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.g;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            dl4 dl4Var = (dl4) it.next();
            if (dl4Var.a.equals(obj)) {
                cl4 cl4Var = (cl4) this.f;
                dl4Var.d = true;
                if (cl4Var != null && dl4Var.c) {
                    dl4Var.c = false;
                    cl4Var.g(dl4Var.a, dl4Var.b.d());
                }
                copyOnWriteArraySet.remove(dl4Var);
            }
        }
    }

    public void g(int i, bl4 bl4Var) {
        d(i, bl4Var);
        b();
    }

    public mu2(Looper looper) {
        this(looper.getThread());
    }

    public mu2(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public mu2(Looper looper, zw8 zw8Var, cl4 cl4Var) {
        this(new CopyOnWriteArraySet(), looper, looper.getThread(), zw8Var, cl4Var, true);
    }

    public mu2(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, zw8 zw8Var, cl4 cl4Var, boolean z) {
        this.c = zw8Var;
        this.d = thread;
        this.g = copyOnWriteArraySet;
        this.f = cl4Var;
        this.j = new Object();
        this.h = new ArrayDeque();
        this.i = new ArrayDeque();
        if (looper != null && zw8Var != null && cl4Var != null) {
            this.e = zw8Var.a(looper, new al4(this, (byte) 0));
        } else {
            this.e = null;
        }
        this.b = z;
    }
}

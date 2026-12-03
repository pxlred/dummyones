package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qd2 {
    public static final Object j = new Object();
    public static volatile qd2 k;
    public final ReentrantReadWriteLock a;
    public final qt b;
    public volatile byte c;
    public final Handler d;
    public final nd2 e;
    public final pd2 f;
    public final ww1 g;
    public final boolean h;
    public final fw1 i;

    public qd2(lw2 lw2Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = (byte) 3;
        pd2 pd2Var = lw2Var.a;
        this.f = pd2Var;
        boolean z = lw2Var.b;
        this.h = z;
        this.i = lw2Var.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new qt(0);
        this.g = new ww1();
        nd2 nd2Var = new nd2(this);
        this.e = nd2Var;
        reentrantReadWriteLock.writeLock().lock();
        if (!z) {
            try {
                this.c = (byte) 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (c() == 0) {
            try {
                pd2Var.a(new md2(nd2Var));
            } catch (Throwable th2) {
                f(th2);
            }
        }
    }

    public static qd2 a() {
        qd2 qd2Var;
        synchronized (j) {
            qd2Var = k;
            d6.w("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", qd2Var != null);
        }
        return qd2Var;
    }

    public static boolean d() {
        return k != null;
    }

    public final int b(CharSequence charSequence, int i) {
        d6.w("Not initialized yet", c() == 1);
        d6.v("charSequence cannot be null", charSequence);
        eq eqVar = this.e.b;
        eqVar.getClass();
        if (i < 0 || i >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            mh9[] mh9VarArr = (mh9[]) spanned.getSpans(i, i + 1, mh9.class);
            if (mh9VarArr.length > 0) {
                return spanned.getSpanStart(mh9VarArr[0]);
            }
        }
        return ((xd2) eqVar.M(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new xd2(i))).Y;
    }

    public final int c() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void e() {
        d6.w("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.h);
        if (c() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                return;
            }
            this.c = (byte) 0;
            this.a.writeLock().unlock();
            nd2 nd2Var = this.e;
            qd2 qd2Var = nd2Var.a;
            try {
                qd2Var.f.a(new md2(nd2Var));
            } catch (Throwable th) {
                qd2Var.f(th);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public final void f(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = (byte) 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new od2(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void g(EditorInfo editorInfo) {
        if (c() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        nd2 nd2Var = this.e;
        nd2Var.getClass();
        Bundle bundle = editorInfo.extras;
        qi5 qi5Var = (qi5) nd2Var.c.X;
        int iA = qi5Var.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) qi5Var.h0).getInt(iA + qi5Var.X) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}

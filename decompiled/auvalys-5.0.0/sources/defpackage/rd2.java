package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rd2 implements qw1 {
    public final /* synthetic */ ei4 X;

    public rd2(EmojiCompatInitializer emojiCompatInitializer, ei4 ei4Var) {
        this.X = ei4Var;
    }

    @Override // defpackage.qw1
    public final void onResume(bi4 bi4Var) {
        (Build.VERSION.SDK_INT >= 28 ? qg1.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new td2((byte) 0), 500L);
        this.X.f(this);
    }
}

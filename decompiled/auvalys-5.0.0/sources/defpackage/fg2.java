package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.auvalys.music.playback.PlaybackService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fg2 implements wv9 {
    public final SharedPreferences X;

    public fg2(PlaybackService playbackService) {
        this.X = playbackService.getSharedPreferences("episode_positions", 0);
    }

    @Override // defpackage.wv9
    public String a() {
        return this.X.getString("visitor", null);
    }

    @Override // defpackage.wv9
    public void b(String str) {
        this.X.edit().putString("visitor", str).apply();
    }

    public g76 c() {
        SharedPreferences sharedPreferences = this.X;
        String string = sharedPreferences.getString("token", null);
        if (string == null) {
            return null;
        }
        return new g76(string, Long.valueOf(sharedPreferences.getLong("exp", 0L)));
    }

    public void d(fc5 fc5Var, long j, long j2) {
        if (fc5Var == null || !n72.G(fc5Var) || j2 < 3000) {
            return;
        }
        SharedPreferences sharedPreferences = this.X;
        sharedPreferences.edit().putLong(fc5Var.a, j).apply();
        if (sharedPreferences.getAll().size() > 300) {
            sharedPreferences.edit().remove((String) i81.I0(sharedPreferences.getAll().keySet())).apply();
        }
    }

    public fg2(SharedPreferences sharedPreferences) {
        this.X = sharedPreferences;
    }

    public fg2(Context context) {
        this.X = context.getSharedPreferences("canvas_apple", 0);
    }
}

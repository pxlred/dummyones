package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jb9 {
    public static long b;
    public static final e86 a = n62.N(null);
    public static final Handler c = new Handler(Looper.getMainLooper());
    public static final List d = r55.Z("gagal", "tidak ada koneksi", "tidak ditemukan", "tidak bisa", "error", "galat", "failed", "no connection", "not found", "can't", "cannot", "offline", "kesalahan", "tidak boleh", "tidak valid", "sudah dipakai", "belum tersedia", "terlalu besar", "terlalu sering", "sedang penuh", "kedaluwarsa", "hanya bisa", "perlu masuk", "masuk dulu", "went wrong", "isn't available", "too large", "too often", "is full", "expired", "already taken", "not allowed", "isn't valid", "sign in");

    public static void a(String str, String str2, f13 f13Var) {
        long j = b + 1;
        b = j;
        c.post(new xx8((Object) new ib9(j, str, str2, f13Var, true, null), (byte) 4));
    }

    public static void b(String str, Boolean bool) {
        str.getClass();
        long j = b + 1;
        b = j;
        c.post(new xx8((Object) new ib9(j, str, null, null, false, bool), (byte) 4));
    }
}

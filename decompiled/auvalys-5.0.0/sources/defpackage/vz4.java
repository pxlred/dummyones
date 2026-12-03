package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.lyrics.share.ShareVideoActivity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vz4 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ vz4(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        boolean z;
        boolean z2;
        boolean z3;
        rm7 rm7VarZ0;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                k05 k05Var = (k05) obj;
                k05Var.getClass();
                return k05Var.a;
            case 1:
                String str = (String) obj;
                str.getClass();
                if (str.length() > 0) {
                    z = false;
                    if (zp8.N(str, "[", false) && zp8.F(str, "]", false)) {
                        z3 = true;
                        String strSubstring = str.substring(1, str.length() - 1);
                        int iB0 = rp8.b0(strSubstring, ':', 0, 6);
                        if (iB0 > 0) {
                            String strSubstring2 = strSubstring.substring(0, iB0);
                            for (int i = 0; i < strSubstring2.length(); i++) {
                                if (Character.isLetter(strSubstring2.charAt(i))) {
                                }
                            }
                        }
                    } else {
                        z3 = true;
                    }
                    z2 = z3;
                    return Boolean.valueOf(z2);
                }
                z = false;
                z2 = z;
                return Boolean.valueOf(z2);
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                return new k05(zz4.a(str2), 0L, 0L, (ArrayList) null, (ya) null, 62);
            case 3:
                xo3 xo3Var = (xo3) obj;
                xo3Var.getClass();
                return Long.valueOf(((xz4) i81.J0((List) xo3Var.b)).b);
            case 4:
                xo3 xo3Var2 = (xo3) obj;
                xo3Var2.getClass();
                return Integer.valueOf(xo3Var2.a);
            case 5:
                g76 g76Var = (g76) obj;
                g76Var.getClass();
                return (CharSequence) g76Var.Y;
            case 6:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.W(1);
                return dj9Var;
            case 7:
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                return ni0Var.j(new t43(n69.G(new g76[]{new g76(Float.valueOf(0.0f), new p81(0L)), new g76(Float.valueOf(0.13f), new p81(-72057594037927936L)), new g76(Float.valueOf(0.86f), new p81(-72057594037927936L)), new g76(Float.valueOf(1.0f), new p81(0L))}, 0.0f, 0.0f, 14), (byte) 2));
            case 8:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("DELETE FROM lyrics_pick WHERE songId IN (SELECT songId FROM lyrics_pick ORDER BY pickedAt DESC LIMIT -1 OFFSET ?)");
                try {
                    rm7VarZ0.g(1, 400L);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 9:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("UPDATE lyrics SET pinned = 0 WHERE songId IN (SELECT songId FROM lyrics WHERE pinned = 1 ORDER BY fetchedAt DESC LIMIT -1 OFFSET ?)");
                try {
                    rm7VarZ0.g(1, 450L);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT COUNT(*) FROM lyrics_previous");
                try {
                    int i2 = rm7VarZ0.u0() ? (int) rm7VarZ0.getLong(0) : 0;
                    rm7VarZ0.close();
                    return Integer.valueOf(i2);
                } finally {
                }
            case DictionaryEntry.READING /* 11 */:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT COALESCE(SUM(LENGTH(text)), 0) FROM lyrics_previous");
                try {
                    long j = rm7VarZ0.u0() ? rm7VarZ0.getLong(0) : 0L;
                    rm7VarZ0.close();
                    return Long.valueOf(j);
                } finally {
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                k05 k05Var2 = (k05) obj;
                k05Var2.getClass();
                return k05Var2.a;
            case 13:
                g9 g9Var = (g9) obj;
                g9Var.getClass();
                Context context = g9Var.a;
                fc5 fc5VarC = g9Var.c.c();
                if (fc5VarC != null) {
                    if (n72.G(fc5VarC)) {
                        Toast.makeText(context, R.string.lyrics_video_no_podcast, 0).show();
                    } else {
                        try {
                            int i3 = ShareVideoActivity.A0;
                            context.startActivity(a52.M(context, fc5VarC, ge2.X, pt9.CARD));
                        } catch (Throwable unused) {
                        }
                    }
                }
                return dj9Var;
            case 14:
                return Integer.valueOf(((k67) ((g76) obj).Y).b.ordinal());
            case 15:
                return (Comparable) ((g76) obj).X;
            case 16:
                w86 w86Var = (w86) obj;
                um2.r(w86Var, 6.0f, 6.0f, 18.0f, 18.0f);
                w86Var.j(18.0f, 6.0f);
                w86Var.h(6.0f, 18.0f);
                return dj9Var;
            case 17:
                w86 w86Var2 = (w86) obj;
                um2.w(w86Var2, 4.0f, 7.0f, 14.0f);
                w86Var2.j(4.0f, 12.0f);
                fo0.x(w86Var2, 11.0f, 4.0f, 17.0f, 9.0f);
                w86Var2.j(17.0f, 11.0f);
                w86Var2.b(3.5f, 3.5f, true, true, 0.0f, 7.0f);
                w86Var2.b(3.5f, 3.5f, true, true, 0.0f, -7.0f);
                w86Var2.c();
                w86Var2.j(17.0f, 12.8f);
                w86Var2.m(14.6f);
                w86Var2.h(18.2f, 15.4f);
                return dj9Var;
            case 18:
                w86 w86Var3 = (w86) obj;
                um2.q(w86Var3, 12.0f, 4.0f, 14.5f);
                w86Var3.j(8.0f, 8.0f);
                w86Var3.h(12.0f, 4.0f);
                w86Var3.h(16.0f, 8.0f);
                w86Var3.j(6.0f, 12.0f);
                w86Var3.m(18.5f);
                w86Var3.b(1.5f, 1.5f, false, false, 1.5f, 1.5f);
                w86Var3.f(16.5f);
                w86Var3.b(1.5f, 1.5f, false, false, 1.5f, -1.5f);
                w86Var3.m(12.0f);
                return dj9Var;
            case 19:
                w86 w86Var4 = (w86) obj;
                um2.w(w86Var4, 9.0f, 8.5f, 17.5f);
                w86Var4.b(1.5f, 1.5f, false, true, 1.5f, 1.5f);
                w86Var4.m(18.5f);
                w86Var4.b(1.5f, 1.5f, false, true, -1.5f, 1.5f);
                w86Var4.f(9.0f);
                w86Var4.b(1.5f, 1.5f, false, true, -1.5f, -1.5f);
                w86Var4.m(10.0f);
                w86Var4.b(1.5f, 1.5f, false, true, 1.5f, -1.5f);
                w86Var4.c();
                w86Var4.j(5.0f, 15.0f);
                w86Var4.m(5.5f);
                w86Var4.b(1.5f, 1.5f, false, true, 1.5f, -1.5f);
                w86Var4.f(15.0f);
                return dj9Var;
            case 20:
                w86 w86Var5 = (w86) obj;
                um2.w(w86Var5, 4.0f, 6.0f, 13.0f);
                w86Var5.j(8.5f, 4.0f);
                w86Var5.m(6.0f);
                w86Var5.j(11.0f, 6.0f);
                w86Var5.d(10.2f, 9.5f, 8.0f, 12.5f, 4.5f, 14.5f);
                w86Var5.j(6.5f, 9.0f);
                w86Var5.d(7.6f, 11.0f, 9.2f, 12.6f, 11.2f, 13.6f);
                w86Var5.j(12.5f, 20.0f);
                w86Var5.h(16.2f, 11.0f);
                w86Var5.h(20.0f, 20.0f);
                w86Var5.j(13.7f, 17.2f);
                w86Var5.f(18.8f);
                return dj9Var;
            case 21:
                w86 w86Var6 = (w86) obj;
                w86Var6.getClass();
                w86Var6.j(19.0f, 12.0f);
                w86Var6.b(7.0f, 7.0f, true, true, -2.05f, -4.95f);
                w86Var6.j(19.0f, 4.5f);
                w86Var6.m(8.0f);
                w86Var6.f(15.5f);
                return dj9Var;
            case 22:
                w86 w86Var7 = (w86) obj;
                w86Var7.getClass();
                w86Var7.j(10.8f, 4.2f);
                w86Var7.b(6.6f, 6.6f, true, true, 0.0f, 13.2f);
                w86Var7.b(6.6f, 6.6f, true, true, 0.0f, -13.2f);
                u06.y(w86Var7, 15.6f, 15.6f, 20.0f, 20.0f);
                return dj9Var;
            case 23:
                w86 w86Var8 = (w86) obj;
                w86Var8.getClass();
                w86Var8.j(12.0f, 4.5f);
                w86Var8.b(8.0f, 8.0f, true, true, 0.0f, 16.0f);
                w86Var8.b(8.0f, 8.0f, true, true, 0.0f, -16.0f);
                w86Var8.c();
                w86Var8.j(12.0f, 8.5f);
                w86Var8.m(12.5f);
                w86Var8.h(14.8f, 14.3f);
                w86Var8.j(10.0f, 2.5f);
                w86Var8.f(14.0f);
                return dj9Var;
            case 24:
                w86 w86Var9 = (w86) obj;
                um2.r(w86Var9, 5.0f, 12.5f, 9.8f, 17.0f);
                w86Var9.h(19.0f, 7.0f);
                return dj9Var;
            case 25:
                w86 w86Var10 = (w86) obj;
                w86Var10.getClass();
                w86Var10.j(12.0f, 4.5f);
                w86Var10.b(3.5f, 3.5f, true, true, 0.0f, 7.0f);
                w86Var10.b(3.5f, 3.5f, true, true, 0.0f, -7.0f);
                w86Var10.c();
                w86Var10.j(5.5f, 19.5f);
                w86Var10.d(6.2f, 16.2f, 8.8f, 14.3f, 12.0f, 14.3f);
                w86Var10.d(15.2f, 14.3f, 17.8f, 16.2f, 18.5f, 19.5f);
                return dj9Var;
            case 26:
                w86 w86Var11 = (w86) obj;
                um2.r(w86Var11, 4.0f, 18.0f, 7.5f, 6.0f);
                w86Var11.h(11.0f, 18.0f);
                w86Var11.j(5.2f, 14.0f);
                fo0.x(w86Var11, 9.8f, 13.5f, 9.0f, 20.0f);
                w86Var11.j(16.75f, 6.0f);
                w86Var11.m(9.0f);
                w86Var11.j(19.0f, 9.0f);
                w86Var11.d(18.4f, 12.5f, 16.5f, 15.6f, 13.5f, 18.0f);
                return dj9Var;
            case 27:
                w86 w86Var12 = (w86) obj;
                w86Var12.getClass();
                w86Var12.j(4.5f, 9.0f);
                w86Var12.m(4.5f);
                w86Var12.f(9.0f);
                w86Var12.j(15.0f, 4.5f);
                w86Var12.f(19.5f);
                w86Var12.m(9.0f);
                w86Var12.j(19.5f, 15.0f);
                w86Var12.m(19.5f);
                w86Var12.f(15.0f);
                w86Var12.j(9.0f, 19.5f);
                w86Var12.f(4.5f);
                w86Var12.m(15.0f);
                return dj9Var;
            case 28:
                w86 w86Var13 = (w86) obj;
                um2.r(w86Var13, 4.5f, 19.5f, 5.3f, 15.6f);
                w86Var13.h(15.6f, 5.3f);
                w86Var13.b(1.8f, 1.8f, false, true, 2.6f, 0.0f);
                w86Var13.h(18.7f, 5.8f);
                w86Var13.b(1.8f, 1.8f, false, true, 0.0f, 2.6f);
                w86Var13.h(8.4f, 18.7f);
                w86Var13.c();
                w86Var13.j(13.8f, 7.1f);
                w86Var13.h(16.9f, 10.2f);
                return dj9Var;
            default:
                w86 w86Var14 = (w86) obj;
                um2.w(w86Var14, 7.0f, 10.5f, 17.0f);
                w86Var14.b(1.5f, 1.5f, false, true, 1.5f, 1.5f);
                w86Var14.m(18.5f);
                w86Var14.b(1.5f, 1.5f, false, true, -1.5f, 1.5f);
                w86Var14.f(7.0f);
                w86Var14.b(1.5f, 1.5f, false, true, -1.5f, -1.5f);
                w86Var14.m(12.0f);
                w86Var14.b(1.5f, 1.5f, false, true, 1.5f, -1.5f);
                w86Var14.c();
                w86Var14.j(8.5f, 10.5f);
                w86Var14.m(8.0f);
                w86Var14.b(3.5f, 3.5f, false, true, 7.0f, 0.0f);
                w86Var14.m(10.5f);
                return dj9Var;
        }
    }
}

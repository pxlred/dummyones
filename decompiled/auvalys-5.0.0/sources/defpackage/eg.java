package defpackage;

import android.database.Cursor;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class eg implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ad7 Y;

    public /* synthetic */ eg(ad7 ad7Var, byte b) {
        this.X = b;
        this.Y = ad7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        boolean z = true;
        dj9 dj9Var = dj9.a;
        ad7 ad7Var = this.Y;
        switch (b) {
            case 0:
                ad7Var.X = (sv2) obj;
                return Boolean.TRUE;
            case 1:
                v33 v33Var = (v33) obj;
                if (tt3.o0(v33Var.i0(), "waiting")) {
                    ad7Var.X = v33Var;
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                ef3 ef3Var = (ef3) obj;
                Object obj2 = ad7Var.X;
                if (obj2 == null && ef3Var.u0) {
                    ad7Var.X = ef3Var;
                } else if (obj2 != null) {
                    ef3Var.getClass();
                }
                return Boolean.TRUE;
            case 3:
                ad7Var.X = new jp9();
                return dj9Var;
            case 4:
                b02 b02Var = (of9) obj;
                if (((kl5) b02Var).X.r0) {
                    ad7Var.X = b02Var;
                    z = false;
                }
                return Boolean.valueOf(z);
            case 5:
                of9 of9Var = (of9) obj;
                of9Var.getClass();
                xa4 xa4Var = ((qf9) of9Var).s0;
                List listB0 = (List) ad7Var.X;
                if (listB0 != null) {
                    listB0.add(xa4Var);
                } else {
                    listB0 = r55.b0(xa4Var);
                }
                ad7Var.X = listB0;
                return nf9.Y;
            case 6:
                ad7Var.X = (aj5) obj;
                return dj9Var;
            case 7:
                Cursor cursor = (Cursor) obj;
                ad7Var.X = new d51(cj7.s(cursor, "songs"), cj7.s(cursor, "playlists"), cj7.s(cursor, "liked"), cj7.s(cursor, "library"), cj7.s(cursor, "plays"), cj7.s(cursor, "albums"), cj7.s(cursor, "artists"), cj7.s(cursor, "podcasts"), cj7.s(cursor, "lyrics"));
                return dj9Var;
            default:
                sp5 sp5Var = (sp5) obj;
                sp5Var.getClass();
                yt ytVar = sp5Var instanceof yt ? (yt) sp5Var : null;
                String str = ytVar != null ? ytVar.a : null;
                Object obj3 = ad7Var.X;
                obj3.getClass();
                return Boolean.valueOf(tt3.o0(str, ((yt) obj3).a));
        }
    }
}

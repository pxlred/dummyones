package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hd0 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ hd0(int i, boolean z) {
        this.Z = i;
        this.Y = z;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String strX;
        byte b = this.X;
        int i3 = this.Z;
        boolean z = this.Y;
        switch (b) {
            case 0:
                bf3 bf3Var = oz.z;
                z63 z63Var = (z63) obj;
                float fA = z63Var.a() * 40.0f;
                float fA2 = z63Var.a() * 40.0f;
                z63Var.g((fA <= 0.0f || fA2 <= 0.0f) ? null : new gd0(null, fA, fA2, i3));
                z63Var.B0(bf3Var);
                z63Var.r(z);
                return dj9.a;
            default:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0("SELECT song.*, song.totalPlayMs AS periodMs FROM song WHERE song.totalPlayMs > 0 AND song.blocked = 0 AND (? OR song.isVideo = 0) ORDER BY song.totalPlayMs DESC LIMIT ?");
                try {
                    rm7VarZ0.g(1, z ? 1L : 0L);
                    rm7VarZ0.g(2, i3);
                    int iD = d6.D(rm7VarZ0, "id");
                    int iD2 = d6.D(rm7VarZ0, "title");
                    int iD3 = d6.D(rm7VarZ0, "artistNames");
                    int iD4 = d6.D(rm7VarZ0, "artistIds");
                    int iD5 = d6.D(rm7VarZ0, "albumId");
                    int iD6 = d6.D(rm7VarZ0, "albumTitle");
                    int iD7 = d6.D(rm7VarZ0, "durationSec");
                    int iD8 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD9 = d6.D(rm7VarZ0, "explicit");
                    int iD10 = d6.D(rm7VarZ0, "isVideo");
                    int iD11 = d6.D(rm7VarZ0, "likedAt");
                    int iD12 = d6.D(rm7VarZ0, "addedAt");
                    int iD13 = d6.D(rm7VarZ0, "playCount");
                    int iD14 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD15 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD16 = d6.D(rm7VarZ0, "localUri");
                    int iD17 = d6.D(rm7VarZ0, "blocked");
                    int iD18 = d6.D(rm7VarZ0, "uploaded");
                    int iD19 = d6.D(rm7VarZ0, "episode");
                    int iD20 = d6.D(rm7VarZ0, "periodMs");
                    int i4 = iD14;
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        int i5 = iD12;
                        int i6 = iD13;
                        long j = rm7VarZ0.getLong(iD20);
                        String strX2 = rm7VarZ0.X(iD);
                        String strX3 = rm7VarZ0.X(iD2);
                        String strX4 = rm7VarZ0.X(iD3);
                        String strX5 = rm7VarZ0.X(iD4);
                        String strX6 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                        String strX7 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                        if (rm7VarZ0.isNull(iD7)) {
                            i = iD20;
                            i2 = iD;
                            numValueOf = null;
                        } else {
                            i = iD20;
                            i2 = iD;
                            numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                        }
                        String strX8 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                        boolean z2 = ((int) rm7VarZ0.getLong(iD9)) != 0;
                        int i7 = iD2;
                        boolean z3 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                        Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                        Long lValueOf2 = rm7VarZ0.isNull(i5) ? null : Long.valueOf(rm7VarZ0.getLong(i5));
                        int i8 = (int) rm7VarZ0.getLong(i6);
                        int i9 = i4;
                        long j2 = rm7VarZ0.getLong(i9);
                        int i10 = iD15;
                        Long lValueOf3 = rm7VarZ0.isNull(i10) ? null : Long.valueOf(rm7VarZ0.getLong(i10));
                        iD15 = i10;
                        int i11 = iD16;
                        if (rm7VarZ0.isNull(i11)) {
                            strX = null;
                            iD16 = i11;
                            i4 = i9;
                        } else {
                            strX = rm7VarZ0.X(i11);
                            i4 = i9;
                            iD16 = i11;
                        }
                        int i12 = iD17;
                        int i13 = iD18;
                        int i14 = iD3;
                        int i15 = iD19;
                        arrayList.add(new g67(new xb8(strX2, strX3, strX4, strX5, strX6, strX7, numValueOf, strX8, z2, z3, lValueOf, lValueOf2, i8, j2, lValueOf3, strX, ((int) rm7VarZ0.getLong(i12)) != 0, ((int) rm7VarZ0.getLong(i13)) != 0, ((int) rm7VarZ0.getLong(i15)) != 0), j));
                        iD13 = i6;
                        iD12 = i5;
                        iD = i2;
                        iD20 = i;
                        iD17 = i12;
                        iD3 = i14;
                        iD18 = i13;
                        iD19 = i15;
                        iD2 = i7;
                    }
                    return arrayList;
                } finally {
                    rm7VarZ0.close();
                }
        }
    }

    public /* synthetic */ hd0(boolean z, int i) {
        this.Y = z;
        this.Z = i;
    }
}

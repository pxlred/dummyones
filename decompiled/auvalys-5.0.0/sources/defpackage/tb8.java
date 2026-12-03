package defpackage;

import ai.onnxruntime.R;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tb8 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ tb8(byte b) {
        this.X = b;
    }

    private final Object e(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT song.* FROM song JOIN download ON download.songId = song.id WHERE download.state = 'DONE' AND song.blocked = 0");
        try {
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
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                String strX = rm7VarZ0.X(iD);
                String strX2 = rm7VarZ0.X(iD2);
                String strX3 = rm7VarZ0.X(iD3);
                String strX4 = rm7VarZ0.X(iD4);
                String strX5 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                String strX6 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                if (rm7VarZ0.isNull(iD7)) {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = null;
                } else {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                }
                String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                boolean z = true;
                if (((int) rm7VarZ0.getLong(iD9)) == 0) {
                    z = false;
                }
                boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                Long l = lValueOf;
                int i3 = (int) rm7VarZ0.getLong(iD13);
                long j = rm7VarZ0.getLong(iD14);
                int i4 = iD15;
                Long lValueOf3 = rm7VarZ0.isNull(i4) ? null : Long.valueOf(rm7VarZ0.getLong(i4));
                int i5 = iD;
                int i6 = iD16;
                String strX8 = rm7VarZ0.isNull(i6) ? null : rm7VarZ0.X(i6);
                iD16 = i6;
                int i7 = iD17;
                int i8 = iD18;
                int i9 = iD4;
                int i10 = iD19;
                int i11 = iD5;
                arrayList.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, l, lValueOf2, i3, j, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i7)) != 0, ((int) rm7VarZ0.getLong(i8)) != 0, ((int) rm7VarZ0.getLong(i10)) != 0));
                iD17 = i7;
                iD4 = i9;
                iD5 = i11;
                iD = i5;
                iD18 = i8;
                iD19 = i10;
                iD2 = i;
                iD3 = i2;
                iD15 = i4;
            }
            return arrayList;
        } finally {
            rm7VarZ0.close();
        }
    }

    private final Object g(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM song WHERE uploaded = 1 AND blocked = 0");
        try {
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
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                String strX = rm7VarZ0.X(iD);
                String strX2 = rm7VarZ0.X(iD2);
                String strX3 = rm7VarZ0.X(iD3);
                String strX4 = rm7VarZ0.X(iD4);
                String strX5 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                String strX6 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                if (rm7VarZ0.isNull(iD7)) {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = null;
                } else {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                }
                String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                boolean z = true;
                if (((int) rm7VarZ0.getLong(iD9)) == 0) {
                    z = false;
                }
                boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                Long l = lValueOf;
                int i3 = (int) rm7VarZ0.getLong(iD13);
                long j = rm7VarZ0.getLong(iD14);
                int i4 = iD15;
                Long lValueOf3 = rm7VarZ0.isNull(i4) ? null : Long.valueOf(rm7VarZ0.getLong(i4));
                int i5 = iD;
                int i6 = iD16;
                String strX8 = rm7VarZ0.isNull(i6) ? null : rm7VarZ0.X(i6);
                iD16 = i6;
                int i7 = iD17;
                int i8 = iD18;
                int i9 = iD4;
                int i10 = iD19;
                int i11 = iD5;
                arrayList.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, l, lValueOf2, i3, j, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i7)) != 0, ((int) rm7VarZ0.getLong(i8)) != 0, ((int) rm7VarZ0.getLong(i10)) != 0));
                iD17 = i7;
                iD4 = i9;
                iD5 = i11;
                iD = i5;
                iD18 = i8;
                iD19 = i10;
                iD2 = i;
                iD3 = i2;
                iD15 = i4;
            }
            return arrayList;
        } finally {
            rm7VarZ0.close();
        }
    }

    private final Object h(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM song WHERE likedAt IS NOT NULL AND blocked = 0 ORDER BY likedAt DESC");
        try {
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
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                String strX = rm7VarZ0.X(iD);
                String strX2 = rm7VarZ0.X(iD2);
                String strX3 = rm7VarZ0.X(iD3);
                String strX4 = rm7VarZ0.X(iD4);
                String strX5 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                String strX6 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                if (rm7VarZ0.isNull(iD7)) {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = null;
                } else {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                }
                String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                boolean z = true;
                if (((int) rm7VarZ0.getLong(iD9)) == 0) {
                    z = false;
                }
                boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                Long l = lValueOf;
                int i3 = (int) rm7VarZ0.getLong(iD13);
                long j = rm7VarZ0.getLong(iD14);
                int i4 = iD15;
                Long lValueOf3 = rm7VarZ0.isNull(i4) ? null : Long.valueOf(rm7VarZ0.getLong(i4));
                int i5 = iD;
                int i6 = iD16;
                String strX8 = rm7VarZ0.isNull(i6) ? null : rm7VarZ0.X(i6);
                iD16 = i6;
                int i7 = iD17;
                int i8 = iD18;
                int i9 = iD4;
                int i10 = iD19;
                int i11 = iD5;
                arrayList.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, l, lValueOf2, i3, j, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i7)) != 0, ((int) rm7VarZ0.getLong(i8)) != 0, ((int) rm7VarZ0.getLong(i10)) != 0));
                iD17 = i7;
                iD4 = i9;
                iD5 = i11;
                iD = i5;
                iD18 = i8;
                iD19 = i10;
                iD2 = i;
                iD3 = i2;
                iD15 = i4;
            }
            return arrayList;
        } finally {
            rm7VarZ0.close();
        }
    }

    private final Object i(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT song.* FROM song JOIN cached_song ON cached_song.songId = song.id WHERE song.blocked = 0");
        try {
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
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                String strX = rm7VarZ0.X(iD);
                String strX2 = rm7VarZ0.X(iD2);
                String strX3 = rm7VarZ0.X(iD3);
                String strX4 = rm7VarZ0.X(iD4);
                String strX5 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                String strX6 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                if (rm7VarZ0.isNull(iD7)) {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = null;
                } else {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                }
                String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                boolean z = true;
                if (((int) rm7VarZ0.getLong(iD9)) == 0) {
                    z = false;
                }
                boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                Long l = lValueOf;
                int i3 = (int) rm7VarZ0.getLong(iD13);
                long j = rm7VarZ0.getLong(iD14);
                int i4 = iD15;
                Long lValueOf3 = rm7VarZ0.isNull(i4) ? null : Long.valueOf(rm7VarZ0.getLong(i4));
                int i5 = iD;
                int i6 = iD16;
                String strX8 = rm7VarZ0.isNull(i6) ? null : rm7VarZ0.X(i6);
                iD16 = i6;
                int i7 = iD17;
                int i8 = iD18;
                int i9 = iD4;
                int i10 = iD19;
                int i11 = iD5;
                arrayList.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, l, lValueOf2, i3, j, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i7)) != 0, ((int) rm7VarZ0.getLong(i8)) != 0, ((int) rm7VarZ0.getLong(i10)) != 0));
                iD17 = i7;
                iD4 = i9;
                iD5 = i11;
                iD = i5;
                iD18 = i8;
                iD19 = i10;
                iD2 = i;
                iD3 = i2;
                iD15 = i4;
            }
            return arrayList;
        } finally {
            rm7VarZ0.close();
        }
    }

    private final Object o(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM song WHERE episode = 1 AND addedAt IS NOT NULL AND blocked = 0");
        try {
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
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                String strX = rm7VarZ0.X(iD);
                String strX2 = rm7VarZ0.X(iD2);
                String strX3 = rm7VarZ0.X(iD3);
                String strX4 = rm7VarZ0.X(iD4);
                String strX5 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                String strX6 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                if (rm7VarZ0.isNull(iD7)) {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = null;
                } else {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                }
                String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                boolean z = true;
                if (((int) rm7VarZ0.getLong(iD9)) == 0) {
                    z = false;
                }
                boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                Long l = lValueOf;
                int i3 = (int) rm7VarZ0.getLong(iD13);
                long j = rm7VarZ0.getLong(iD14);
                int i4 = iD15;
                Long lValueOf3 = rm7VarZ0.isNull(i4) ? null : Long.valueOf(rm7VarZ0.getLong(i4));
                int i5 = iD;
                int i6 = iD16;
                String strX8 = rm7VarZ0.isNull(i6) ? null : rm7VarZ0.X(i6);
                iD16 = i6;
                int i7 = iD17;
                int i8 = iD18;
                int i9 = iD4;
                int i10 = iD19;
                int i11 = iD5;
                arrayList.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, l, lValueOf2, i3, j, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i7)) != 0, ((int) rm7VarZ0.getLong(i8)) != 0, ((int) rm7VarZ0.getLong(i10)) != 0));
                iD17 = i7;
                iD4 = i9;
                iD5 = i11;
                iD = i5;
                iD18 = i8;
                iD19 = i10;
                iD2 = i;
                iD3 = i2;
                iD15 = i4;
            }
            return arrayList;
        } finally {
            rm7VarZ0.close();
        }
    }

    private final Object p(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT song.* FROM song JOIN local_file ON local_file.songId = song.id WHERE local_file.missingSince IS NULL AND song.blocked = 0");
        try {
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
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                String strX = rm7VarZ0.X(iD);
                String strX2 = rm7VarZ0.X(iD2);
                String strX3 = rm7VarZ0.X(iD3);
                String strX4 = rm7VarZ0.X(iD4);
                String strX5 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                String strX6 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                if (rm7VarZ0.isNull(iD7)) {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = null;
                } else {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                }
                String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                boolean z = true;
                if (((int) rm7VarZ0.getLong(iD9)) == 0) {
                    z = false;
                }
                boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                Long l = lValueOf;
                int i3 = (int) rm7VarZ0.getLong(iD13);
                long j = rm7VarZ0.getLong(iD14);
                int i4 = iD15;
                Long lValueOf3 = rm7VarZ0.isNull(i4) ? null : Long.valueOf(rm7VarZ0.getLong(i4));
                int i5 = iD;
                int i6 = iD16;
                String strX8 = rm7VarZ0.isNull(i6) ? null : rm7VarZ0.X(i6);
                iD16 = i6;
                int i7 = iD17;
                int i8 = iD18;
                int i9 = iD4;
                int i10 = iD19;
                int i11 = iD5;
                arrayList.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, l, lValueOf2, i3, j, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i7)) != 0, ((int) rm7VarZ0.getLong(i8)) != 0, ((int) rm7VarZ0.getLong(i10)) != 0));
                iD17 = i7;
                iD4 = i9;
                iD5 = i11;
                iD = i5;
                iD18 = i8;
                iD19 = i10;
                iD2 = i;
                iD3 = i2;
                iD15 = i4;
            }
            return arrayList;
        } finally {
            rm7VarZ0.close();
        }
    }

    private final Object q(Object obj) {
        return Integer.valueOf(((Integer) obj).intValue() * 2);
    }

    private final Object r(Object obj) {
        ((Long) obj).getClass();
        return dj9.a;
    }

    private final Object s(Object obj) throws tg8 {
        String strX;
        h34 h34Var = (h34) obj;
        h34Var.getClass();
        h34 h34VarV = i52.V(h34Var, "me", "libraryV3");
        List listR = ym8.r(ym8.f(h34VarV, "items"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (true) {
            kh8Var = null;
            kh8Var = null;
            kh8Var = null;
            kh8 kh8Var = null;
            if (!it.hasNext()) {
                break;
            }
            h34 h34VarF = ym8.f((h34) it.next(), "item");
            if (tt3.o0(ym8.x(ym8.f(h34VarF, "__typename")), "PlaylistResponseWrapper")) {
                h34 h34VarF2 = ym8.f(h34VarF, "data");
                if (tt3.o0(ym8.x(ym8.f(h34VarF2, "__typename")), "Playlist") && (((strX = ym8.x(ym8.f(h34VarF2, "uri"))) != null || (strX = ym8.x(ym8.f(h34VarF, "_uri"))) != null) && zp8.N(strX, "spotify:playlist:", false))) {
                    String strX2 = ym8.x(ym8.f(h34VarF2, "name"));
                    if (strX2 == null) {
                        strX2 = "";
                    }
                    kh8Var = new kh8(strX, strX2, ym8.x(ym8.f(h34VarF2, "ownerV2", "data", "name")), i52.M(ym8.f(h34VarF2, "images", "items", 0, "sources"), 300));
                }
            }
            if (kh8Var != null) {
                arrayList.add(kh8Var);
            }
        }
        Long lU = ym8.u(ym8.f(h34VarV, "totalCount"));
        return new rh8(arrayList, lU != null ? Integer.valueOf((int) lU.longValue()) : null, listR.size());
    }

    private final Object t(Object obj) throws tg8 {
        h34 h34Var = (h34) obj;
        h34Var.getClass();
        h34 h34VarV = i52.V(h34Var, "trackUnion");
        if (ym8.x(ym8.f(h34VarV, "__typename")) == null || !(!r2.equals("Track"))) {
            return ym8.x(ym8.f(h34VarV, "canvas", "url"));
        }
        return null;
    }

    private final Object u(Object obj) {
        h34 h34Var = (h34) obj;
        h34Var.getClass();
        List<h34> listR = ym8.r(ym8.f(i52.V(h34Var, "searchV2"), "tracksV2", "items"));
        ArrayList arrayList = new ArrayList();
        for (h34 h34Var2 : listR) {
            h34 h34VarF = ym8.f(h34Var2, "item", "data");
            if (h34VarF == null && (h34VarF = ym8.f(h34Var2, "item")) == null) {
                h34VarF = ym8.f(h34Var2, "track");
            }
            di8 di8VarD0 = i52.d0(h34VarF);
            if (di8VarD0 != null) {
                arrayList.add(di8VarD0);
            }
        }
        return arrayList;
    }

    private final Object v(Object obj) throws tg8 {
        h34 h34Var = (h34) obj;
        h34Var.getClass();
        h34 h34VarV = i52.V(h34Var, "me", "profile");
        return new th8(ym8.x(ym8.f(h34VarV, "name")), ym8.x(ym8.f(h34VarV, "username")), i52.M(ym8.f(h34VarV, "avatar", "sources"), 160));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0176  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        int i;
        int i2;
        Integer numValueOf;
        int i3;
        int i4;
        Integer numValueOf2;
        int i5;
        int i6;
        Integer numValueOf3;
        int i7;
        int i8;
        Integer numValueOf4;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i9 = 1;
        switch (b) {
            case 0:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT song.albumId AS albumId, MAX(song.albumTitle) AS title, MAX(song.artistNames) AS artistNames, MAX(song.artistIds) AS artistIds, MAX(song.thumbnailUrl) AS thumbnailUrl, COUNT(*) AS count, COALESCE(SUM(song.durationSec), 0) AS totalSec, COALESCE(SUM(song.totalPlayMs), 0) AS playMs, MAX(song.explicit) AS explicit, MAX(song.addedAt) AS lastAdded, SUM(CASE WHEN song.addedAt IS NOT NULL THEN 1 ELSE 0 END) AS libraryCount, SUM(CASE WHEN download.state = 'DONE' THEN 1 ELSE 0 END) AS doneCount, SUM(CASE WHEN download.state IN ('QUEUED', 'RUNNING') THEN 1 ELSE 0 END) AS workingCount FROM song LEFT JOIN download ON download.songId = song.id WHERE song.albumId IS NOT NULL AND song.blocked = 0 GROUP BY song.albumId");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(new nd(rm7VarZ0.X(0), rm7VarZ0.isNull(1) ? null : rm7VarZ0.X(1), rm7VarZ0.isNull(2) ? null : rm7VarZ0.X(2), rm7VarZ0.isNull(3) ? null : rm7VarZ0.X(3), rm7VarZ0.isNull(4) ? null : rm7VarZ0.X(4), (int) rm7VarZ0.getLong(5), rm7VarZ0.getLong(6), rm7VarZ0.getLong(7), ((int) rm7VarZ0.getLong(8)) != 0, rm7VarZ0.isNull(9) ? null : Long.valueOf(rm7VarZ0.getLong(9)), (int) rm7VarZ0.getLong(10), (int) rm7VarZ0.getLong(11), (int) rm7VarZ0.getLong(12)));
                    }
                    return arrayList;
                } finally {
                }
            case 1:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT * FROM song WHERE blocked = 0 AND id IN (SELECT songId FROM playlist_song)");
                try {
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
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX = rm7VarZ0.X(iD);
                        String strX2 = rm7VarZ0.X(iD2);
                        String strX3 = rm7VarZ0.X(iD3);
                        String strX4 = rm7VarZ0.X(iD4);
                        String strX5 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                        String strX6 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                        if (rm7VarZ0.isNull(iD7)) {
                            i = iD4;
                            i2 = iD3;
                            numValueOf = null;
                        } else {
                            i = iD4;
                            i2 = iD3;
                            numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                        }
                        String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                        boolean z = ((int) rm7VarZ0.getLong(iD9)) != 0;
                        boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                        Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                        Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                        int i10 = (int) rm7VarZ0.getLong(iD13);
                        long j = rm7VarZ0.getLong(iD14);
                        int i11 = iD15;
                        Long lValueOf3 = rm7VarZ0.isNull(i11) ? null : Long.valueOf(rm7VarZ0.getLong(i11));
                        int i12 = iD16;
                        String strX8 = rm7VarZ0.isNull(i12) ? null : rm7VarZ0.X(i12);
                        iD16 = i12;
                        int i13 = iD2;
                        int i14 = iD17;
                        int i15 = iD18;
                        int i16 = iD;
                        int i17 = iD19;
                        arrayList2.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, lValueOf, lValueOf2, i10, j, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i14)) != 0, ((int) rm7VarZ0.getLong(i15)) != 0, ((int) rm7VarZ0.getLong(i17)) != 0));
                        iD2 = i13;
                        iD15 = i11;
                        iD17 = i14;
                        iD = i16;
                        iD18 = i15;
                        iD19 = i17;
                        iD3 = i2;
                        iD4 = i;
                    }
                    return arrayList2;
                } finally {
                }
            case 2:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT id, likedAt FROM song WHERE likedAt IS NOT NULL");
                try {
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList3.add(new qi4(rm7VarZ0.X(0), rm7VarZ0.getLong(i9)));
                        i9 = 1;
                    }
                    return arrayList3;
                } finally {
                }
            case 3:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT * FROM song WHERE addedAt IS NOT NULL AND blocked = 0 ORDER BY addedAt DESC");
                try {
                    int iD20 = d6.D(rm7VarZ0, "id");
                    int iD21 = d6.D(rm7VarZ0, "title");
                    int iD22 = d6.D(rm7VarZ0, "artistNames");
                    int iD23 = d6.D(rm7VarZ0, "artistIds");
                    int iD24 = d6.D(rm7VarZ0, "albumId");
                    int iD25 = d6.D(rm7VarZ0, "albumTitle");
                    int iD26 = d6.D(rm7VarZ0, "durationSec");
                    int iD27 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD28 = d6.D(rm7VarZ0, "explicit");
                    int iD29 = d6.D(rm7VarZ0, "isVideo");
                    int iD30 = d6.D(rm7VarZ0, "likedAt");
                    int iD31 = d6.D(rm7VarZ0, "addedAt");
                    int iD32 = d6.D(rm7VarZ0, "playCount");
                    int iD33 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD34 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD35 = d6.D(rm7VarZ0, "localUri");
                    int iD36 = d6.D(rm7VarZ0, "blocked");
                    int iD37 = d6.D(rm7VarZ0, "uploaded");
                    int iD38 = d6.D(rm7VarZ0, "episode");
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX9 = rm7VarZ0.X(iD20);
                        String strX10 = rm7VarZ0.X(iD21);
                        String strX11 = rm7VarZ0.X(iD22);
                        String strX12 = rm7VarZ0.X(iD23);
                        String strX13 = rm7VarZ0.isNull(iD24) ? null : rm7VarZ0.X(iD24);
                        String strX14 = rm7VarZ0.isNull(iD25) ? null : rm7VarZ0.X(iD25);
                        if (rm7VarZ0.isNull(iD26)) {
                            i3 = iD23;
                            i4 = iD22;
                            numValueOf2 = null;
                        } else {
                            i3 = iD23;
                            i4 = iD22;
                            numValueOf2 = Integer.valueOf((int) rm7VarZ0.getLong(iD26));
                        }
                        String strX15 = rm7VarZ0.isNull(iD27) ? null : rm7VarZ0.X(iD27);
                        boolean z3 = ((int) rm7VarZ0.getLong(iD28)) != 0;
                        boolean z4 = ((int) rm7VarZ0.getLong(iD29)) != 0;
                        Long lValueOf4 = rm7VarZ0.isNull(iD30) ? null : Long.valueOf(rm7VarZ0.getLong(iD30));
                        Long lValueOf5 = rm7VarZ0.isNull(iD31) ? null : Long.valueOf(rm7VarZ0.getLong(iD31));
                        int i18 = (int) rm7VarZ0.getLong(iD32);
                        long j2 = rm7VarZ0.getLong(iD33);
                        int i19 = iD34;
                        Long lValueOf6 = rm7VarZ0.isNull(i19) ? null : Long.valueOf(rm7VarZ0.getLong(i19));
                        int i20 = iD35;
                        String strX16 = rm7VarZ0.isNull(i20) ? null : rm7VarZ0.X(i20);
                        iD35 = i20;
                        int i21 = iD21;
                        int i22 = iD36;
                        int i23 = iD37;
                        int i24 = iD20;
                        int i25 = iD38;
                        arrayList4.add(new xb8(strX9, strX10, strX11, strX12, strX13, strX14, numValueOf2, strX15, z3, z4, lValueOf4, lValueOf5, i18, j2, lValueOf6, strX16, ((int) rm7VarZ0.getLong(i22)) != 0, ((int) rm7VarZ0.getLong(i23)) != 0, ((int) rm7VarZ0.getLong(i25)) != 0));
                        iD21 = i21;
                        iD34 = i19;
                        iD36 = i22;
                        iD20 = i24;
                        iD37 = i23;
                        iD38 = i25;
                        iD22 = i4;
                        iD23 = i3;
                    }
                    return arrayList4;
                } finally {
                }
            case 4:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("SELECT * FROM song WHERE episode = 1 AND addedAt IS NOT NULL AND blocked = 0");
                try {
                    int iD39 = d6.D(rm7VarZ0, "id");
                    int iD40 = d6.D(rm7VarZ0, "title");
                    int iD41 = d6.D(rm7VarZ0, "artistNames");
                    int iD42 = d6.D(rm7VarZ0, "artistIds");
                    int iD43 = d6.D(rm7VarZ0, "albumId");
                    int iD44 = d6.D(rm7VarZ0, "albumTitle");
                    int iD45 = d6.D(rm7VarZ0, "durationSec");
                    int iD46 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD47 = d6.D(rm7VarZ0, "explicit");
                    int iD48 = d6.D(rm7VarZ0, "isVideo");
                    int iD49 = d6.D(rm7VarZ0, "likedAt");
                    int iD50 = d6.D(rm7VarZ0, "addedAt");
                    int iD51 = d6.D(rm7VarZ0, "playCount");
                    int iD52 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD53 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD54 = d6.D(rm7VarZ0, "localUri");
                    int iD55 = d6.D(rm7VarZ0, "blocked");
                    int iD56 = d6.D(rm7VarZ0, "uploaded");
                    int iD57 = d6.D(rm7VarZ0, "episode");
                    ArrayList arrayList5 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX17 = rm7VarZ0.X(iD39);
                        String strX18 = rm7VarZ0.X(iD40);
                        String strX19 = rm7VarZ0.X(iD41);
                        String strX20 = rm7VarZ0.X(iD42);
                        String strX21 = rm7VarZ0.isNull(iD43) ? null : rm7VarZ0.X(iD43);
                        String strX22 = rm7VarZ0.isNull(iD44) ? null : rm7VarZ0.X(iD44);
                        if (rm7VarZ0.isNull(iD45)) {
                            i5 = iD42;
                            i6 = iD41;
                            numValueOf3 = null;
                        } else {
                            i5 = iD42;
                            i6 = iD41;
                            numValueOf3 = Integer.valueOf((int) rm7VarZ0.getLong(iD45));
                        }
                        String strX23 = rm7VarZ0.isNull(iD46) ? null : rm7VarZ0.X(iD46);
                        boolean z5 = ((int) rm7VarZ0.getLong(iD47)) != 0;
                        boolean z6 = ((int) rm7VarZ0.getLong(iD48)) != 0;
                        Long lValueOf7 = rm7VarZ0.isNull(iD49) ? null : Long.valueOf(rm7VarZ0.getLong(iD49));
                        Long lValueOf8 = rm7VarZ0.isNull(iD50) ? null : Long.valueOf(rm7VarZ0.getLong(iD50));
                        int i26 = (int) rm7VarZ0.getLong(iD51);
                        long j3 = rm7VarZ0.getLong(iD52);
                        int i27 = iD53;
                        Long lValueOf9 = rm7VarZ0.isNull(i27) ? null : Long.valueOf(rm7VarZ0.getLong(i27));
                        int i28 = iD54;
                        String strX24 = rm7VarZ0.isNull(i28) ? null : rm7VarZ0.X(i28);
                        iD54 = i28;
                        int i29 = iD40;
                        int i30 = iD55;
                        int i31 = iD56;
                        int i32 = iD39;
                        int i33 = iD57;
                        arrayList5.add(new xb8(strX17, strX18, strX19, strX20, strX21, strX22, numValueOf3, strX23, z5, z6, lValueOf7, lValueOf8, i26, j3, lValueOf9, strX24, ((int) rm7VarZ0.getLong(i30)) != 0, ((int) rm7VarZ0.getLong(i31)) != 0, ((int) rm7VarZ0.getLong(i33)) != 0));
                        iD40 = i29;
                        iD53 = i27;
                        iD55 = i30;
                        iD39 = i32;
                        iD56 = i31;
                        iD57 = i33;
                        iD41 = i6;
                        iD42 = i5;
                    }
                    return arrayList5;
                } finally {
                }
            case 5:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7VarZ0 = pm7Var6.z0("SELECT * FROM song WHERE id LIKE 'local:%'");
                try {
                    int iD58 = d6.D(rm7VarZ0, "id");
                    int iD59 = d6.D(rm7VarZ0, "title");
                    int iD60 = d6.D(rm7VarZ0, "artistNames");
                    int iD61 = d6.D(rm7VarZ0, "artistIds");
                    int iD62 = d6.D(rm7VarZ0, "albumId");
                    int iD63 = d6.D(rm7VarZ0, "albumTitle");
                    int iD64 = d6.D(rm7VarZ0, "durationSec");
                    int iD65 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD66 = d6.D(rm7VarZ0, "explicit");
                    int iD67 = d6.D(rm7VarZ0, "isVideo");
                    int iD68 = d6.D(rm7VarZ0, "likedAt");
                    int iD69 = d6.D(rm7VarZ0, "addedAt");
                    int iD70 = d6.D(rm7VarZ0, "playCount");
                    int iD71 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD72 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD73 = d6.D(rm7VarZ0, "localUri");
                    int iD74 = d6.D(rm7VarZ0, "blocked");
                    int iD75 = d6.D(rm7VarZ0, "uploaded");
                    int iD76 = d6.D(rm7VarZ0, "episode");
                    ArrayList arrayList6 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX25 = rm7VarZ0.X(iD58);
                        String strX26 = rm7VarZ0.X(iD59);
                        String strX27 = rm7VarZ0.X(iD60);
                        String strX28 = rm7VarZ0.X(iD61);
                        String strX29 = rm7VarZ0.isNull(iD62) ? null : rm7VarZ0.X(iD62);
                        String strX30 = rm7VarZ0.isNull(iD63) ? null : rm7VarZ0.X(iD63);
                        if (rm7VarZ0.isNull(iD64)) {
                            i7 = iD61;
                            i8 = iD60;
                            numValueOf4 = null;
                        } else {
                            i7 = iD61;
                            i8 = iD60;
                            numValueOf4 = Integer.valueOf((int) rm7VarZ0.getLong(iD64));
                        }
                        String strX31 = rm7VarZ0.isNull(iD65) ? null : rm7VarZ0.X(iD65);
                        boolean z7 = ((int) rm7VarZ0.getLong(iD66)) != 0;
                        boolean z8 = ((int) rm7VarZ0.getLong(iD67)) != 0;
                        Long lValueOf10 = rm7VarZ0.isNull(iD68) ? null : Long.valueOf(rm7VarZ0.getLong(iD68));
                        Long lValueOf11 = rm7VarZ0.isNull(iD69) ? null : Long.valueOf(rm7VarZ0.getLong(iD69));
                        int i34 = (int) rm7VarZ0.getLong(iD70);
                        long j4 = rm7VarZ0.getLong(iD71);
                        int i35 = iD72;
                        Long lValueOf12 = rm7VarZ0.isNull(i35) ? null : Long.valueOf(rm7VarZ0.getLong(i35));
                        int i36 = iD73;
                        String strX32 = rm7VarZ0.isNull(i36) ? null : rm7VarZ0.X(i36);
                        iD73 = i36;
                        int i37 = iD59;
                        int i38 = iD74;
                        int i39 = iD75;
                        int i40 = iD58;
                        int i41 = iD76;
                        arrayList6.add(new xb8(strX25, strX26, strX27, strX28, strX29, strX30, numValueOf4, strX31, z7, z8, lValueOf10, lValueOf11, i34, j4, lValueOf12, strX32, ((int) rm7VarZ0.getLong(i38)) != 0, ((int) rm7VarZ0.getLong(i39)) != 0, ((int) rm7VarZ0.getLong(i41)) != 0));
                        iD59 = i37;
                        iD72 = i35;
                        iD74 = i38;
                        iD58 = i40;
                        iD75 = i39;
                        iD76 = i41;
                        iD60 = i8;
                        iD61 = i7;
                    }
                    return arrayList6;
                } finally {
                }
            case 6:
                return e(obj);
            case 7:
                return g(obj);
            case 8:
                return h(obj);
            case 9:
                return i(obj);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return o(obj);
            case DictionaryEntry.READING /* 11 */:
                return p(obj);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((rk4) obj).getClass();
                return new bh5(null, null, null, false, null, 63);
            case 13:
                ((xb8) obj).getClass();
                return Boolean.FALSE;
            case 14:
                sc8 sc8Var = (sc8) obj;
                sc8Var.getClass();
                Integer num = sc8Var.e;
                if (num != null) {
                    return num;
                }
                return Integer.MAX_VALUE;
            case 15:
                sc8 sc8Var2 = (sc8) obj;
                sc8Var2.getClass();
                return sc8Var2.a.h ? 1 : 0;
            case 16:
                String str = (String) obj;
                str.getClass();
                return rp8.D0(rp8.n0(str, " - Topic")).toString();
            case 17:
                fv fvVar = (fv) obj;
                fvVar.getClass();
                String str2 = fvVar.b;
                return str2 == null ? "" : str2;
            case 18:
                g9 g9Var = (g9) obj;
                g9Var.getClass();
                g9Var.d.b(wd8.b);
                return dj9Var;
            case 19:
                ((g9) obj).getClass();
                rf6 rf6Var = rf6.a;
                rf6.b(pf6.Z);
                return dj9Var;
            case 20:
                g9 g9Var2 = (g9) obj;
                g9Var2.getClass();
                th6 th6Var = g9Var2.c;
                Context context = g9Var2.a;
                th6Var.getClass();
                context.getClass();
                int iIntValue = ((Number) yf6.s.X.getValue()).intValue();
                if (iIntValue == 0) {
                    sj8 sj8Var = yf6.a;
                    String string = context.getString(R.string.playback_msg_no_system_eq);
                    string.getClass();
                    yf6.e.i(string);
                } else {
                    Intent intentPutExtra = new Intent("android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL").putExtra("android.media.extra.AUDIO_SESSION", iIntValue).putExtra("android.media.extra.PACKAGE_NAME", context.getPackageName()).putExtra("android.media.extra.CONTENT_TYPE", 0);
                    intentPutExtra.getClass();
                    if (intentPutExtra.resolveActivity(context.getPackageManager()) != null) {
                        try {
                            context.startActivity(intentPutExtra);
                        } catch (ActivityNotFoundException | SecurityException unused) {
                        }
                    }
                }
                return dj9Var;
            case 21:
                return dj9Var;
            case 22:
                return Integer.valueOf(((Integer) obj).intValue() * 2);
            case 23:
                return q(obj);
            case 24:
                return r(obj);
            case 25:
                return s(obj);
            case 26:
                return t(obj);
            case 27:
                return u(obj);
            case 28:
                return v(obj);
            default:
                h34 h34Var = (h34) obj;
                h34Var.getClass();
                h34 h34VarV = i52.V(h34Var, "me", "library", "tracks");
                List listR = ym8.r(ym8.f(h34VarV, "items"));
                ArrayList arrayList7 = new ArrayList();
                Iterator it = listR.iterator();
                int i42 = 0;
                while (it.hasNext()) {
                    h34 h34VarF = ym8.f((h34) it.next(), "track");
                    di8 di8VarD0 = i52.d0(ym8.f(h34VarF, "data"));
                    if (di8VarD0 == null) {
                        di8VarD0 = null;
                    } else if (di8VarD0.e == null) {
                        di8VarD0 = new di8(di8VarD0.a, di8VarD0.b, di8VarD0.c, di8VarD0.d, ym8.x(ym8.f(h34VarF, "_uri")), di8VarD0.f, di8VarD0.g);
                    }
                    if (di8VarD0 == null) {
                        i42++;
                    }
                    if (di8VarD0 != null) {
                        arrayList7.add(di8VarD0);
                    }
                }
                Long lU = ym8.u(ym8.f(h34VarV, "totalCount"));
                return new ei8(i42, listR.size(), lU != null ? Integer.valueOf((int) lU.longValue()) : null, null, null, null, arrayList7);
        }
    }
}

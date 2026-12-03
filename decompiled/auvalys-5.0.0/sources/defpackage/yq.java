package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yq implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zt5 Y;

    public /* synthetic */ yq(zt5 zt5Var, byte b) {
        this.X = b;
        this.Y = zt5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        if (r3 >= 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        r10.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007e, code lost:
    
        r10.f(false);
        r10.g(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008a, code lost:
    
        if (r0.size() <= (r3 + 1)) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008c, code lost:
    
        defpackage.r55.B(((defpackage.zf2) r0.remove(r0.size() - 1)).c, null);
     */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        int iH;
        int i;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zt5 zt5Var = this.Y;
        switch (b) {
            case 0:
                if (eo2.d("recognition") != null) {
                    zt5Var.d(new kk7("recognition"));
                }
                return dj9Var;
            case 1:
                zt5Var.a();
                return dj9Var;
            case 2:
                zt5Var.a();
                return dj9Var;
            case 3:
                zt5Var.d(new pk7(null, 3));
                return dj9Var;
            case 4:
                zt5Var.a();
                return dj9Var;
            case 5:
                zt5Var.a();
                return dj9Var;
            case 6:
                zt5Var.a();
                return dj9Var;
            case 7:
                iH = zt5Var.d.h();
                break;
            case 8:
                iH = zt5Var.c.h();
                break;
            case 9:
                zt5Var.b();
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                iH = zt5Var.d.h();
                break;
            case DictionaryEntry.READING /* 11 */:
                zt5Var.a();
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                if (zt5Var != null) {
                    r98 r98Var = (r98) zt5Var.b.get(zt5Var.c.h());
                    int size = r98Var.size() - 1;
                    x2 x2Var = l80.W(r98Var).c;
                    int iY = l80.Y(r98Var);
                    while (true) {
                        if (!(size >= 0)) {
                            i = -1;
                            break;
                        } else {
                            if (l80.Y(r98Var) != iY) {
                                qi0.i();
                                return null;
                            }
                            l80.o0(size, x2Var.a());
                            Object obj = x2Var.get(size);
                            size--;
                            tk7 tk7Var = ((zf2) obj).a;
                            boolean z = tk7Var instanceof pk7;
                            pk7 pk7Var = z ? (pk7) tk7Var : null;
                            if ((pk7Var != null ? pk7Var.a : null) == null && z) {
                                i = size + 1;
                                break;
                            }
                        }
                    }
                }
                return dj9Var;
            case 13:
                if (zt5Var != null) {
                    zt5Var.b();
                }
                return dj9Var;
            case 14:
                if (zt5Var != null) {
                    zt5Var.b();
                }
                return dj9Var;
            case 15:
                if (zt5Var != null) {
                    zt5Var.b();
                }
                return dj9Var;
            default:
                zt5Var.b();
                return dj9Var;
        }
        return Integer.valueOf(iH);
    }
}

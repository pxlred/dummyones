package defpackage;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xv6 extends sf8 {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public xv6(byte b, long j, long j2) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = j;
                this.c = j2;
                break;
            default:
                this.b = j2;
                this.c = j;
                break;
        }
    }

    public static long d(long j, i86 i86Var) {
        long jA = i86Var.A();
        if ((128 & jA) != 0) {
            return 8589934591L & ((((jA & 1) << 32) | i86Var.C()) + j);
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.sf8
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return u06.q(sb, this.c, " }");
            case 1:
                StringBuilder sb2 = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
                sb2.append(this.b);
                sb2.append(", programSplicePlaybackPositionUs= ");
                return u06.q(sb2, this.c, " }");
            default:
                StringBuilder sb3 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb3.append(this.b);
                sb3.append(", playbackPositionUs= ");
                return u06.q(sb3, this.c, " }");
        }
    }

    public xv6(long j, long j2, List list) {
        this.a = (byte) 1;
        this.b = j;
        this.c = j2;
        Collections.unmodifiableList(list);
    }
}

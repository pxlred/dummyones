package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class cu3 extends IOException {
    public boolean X;

    public static cu3 a() {
        return new cu3("Protocol message had invalid UTF-8.");
    }

    public static bu3 b() {
        return new bu3("Protocol message tag had invalid wire type.");
    }

    public static cu3 c() {
        return new cu3("CodedInputStream encountered a malformed varint.");
    }

    public static cu3 d() {
        return new cu3("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static cu3 e() {
        return new cu3("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}

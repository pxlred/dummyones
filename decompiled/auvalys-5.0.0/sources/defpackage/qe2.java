package defpackage;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.compat.quirk.InvalidVideoProfilesQuirk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qe2 implements pe2 {
    public final String b;
    public final h57 c;
    public final boolean d;
    public final int e;
    public final LinkedHashMap f;

    public qe2(String str, h57 h57Var) throws NumberFormatException {
        boolean z;
        int i;
        h57Var.getClass();
        this.b = str;
        this.c = h57Var;
        this.f = new LinkedHashMap();
        try {
            i = Integer.parseInt(str);
            z = true;
        } catch (NumberFormatException unused) {
            o32.e0("EncoderProfilesProviderAdapter", "Camera id is not an integer:  " + this.b + ", unable to create EncoderProfilesProviderAdapter.");
            z = false;
            i = -1;
        }
        this.d = z;
        this.e = i;
    }

    @Override // defpackage.pe2
    public final boolean a(int i) {
        return this.d && b(i) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x017a  */
    @Override // defpackage.pe2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final n30 b(int i) {
        CamcorderProfile camcorderProfile;
        String str;
        int i2;
        String str2;
        n30 n30VarA;
        boolean zContains;
        n30 n30Var = null;
        if (this.d) {
            int i3 = this.e;
            if (CamcorderProfile.hasProfile(i3, i)) {
                Integer numValueOf = Integer.valueOf(i);
                LinkedHashMap linkedHashMap = this.f;
                if (linkedHashMap.containsKey(numValueOf)) {
                    return (n30) linkedHashMap.get(Integer.valueOf(i));
                }
                int i4 = Build.VERSION.SDK_INT;
                if (i4 < 31) {
                    try {
                        camcorderProfile = CamcorderProfile.get(i3, i);
                    } catch (RuntimeException e) {
                        o32.f0("EncoderProfilesProviderAdapter", "Unable to get CamcorderProfile by quality: " + i, e);
                        camcorderProfile = null;
                    }
                    if (camcorderProfile == null) {
                        int i5 = Build.VERSION.SDK_INT;
                        if (i5 >= 31) {
                            o32.e0("EncoderProfilesProxyCompat", "Should use from(EncoderProfiles) on API " + i5 + "instead. CamcorderProfile is deprecated on API 31.");
                        }
                        int i6 = camcorderProfile.duration;
                        int i7 = camcorderProfile.fileFormat;
                        ArrayList arrayList = new ArrayList();
                        int i8 = camcorderProfile.audioCodec;
                        switch (i8) {
                            case 1:
                                str = "audio/3gpp";
                                break;
                            case 2:
                                str = "audio/amr-wb";
                                break;
                            case 3:
                            case 4:
                            case 5:
                                str = "audio/mp4a-latm";
                                break;
                            case 6:
                                str = "audio/vorbis";
                                break;
                            case 7:
                                str = "audio/opus";
                                break;
                            default:
                                str = "audio/none";
                                break;
                        }
                        String str3 = str;
                        int i9 = camcorderProfile.audioBitRate;
                        int i10 = camcorderProfile.audioSampleRate;
                        int i11 = camcorderProfile.audioChannels;
                        if (i8 != 3) {
                            i2 = 5;
                            if (i8 != 4) {
                                i2 = i8 != 5 ? -1 : 39;
                            }
                        } else {
                            i2 = 2;
                        }
                        arrayList.add(new m30(i8, str3, i9, i10, i11, i2));
                        ArrayList arrayList2 = new ArrayList();
                        int i12 = camcorderProfile.videoCodec;
                        switch (i12) {
                            case 1:
                                str2 = "video/3gpp";
                                break;
                            case 2:
                                str2 = "video/avc";
                                break;
                            case 3:
                                str2 = "video/mp4v-es";
                                break;
                            case 4:
                                str2 = "video/x-vnd.on2.vp8";
                                break;
                            case 5:
                                str2 = "video/hevc";
                                break;
                            case 6:
                                str2 = "video/x-vnd.on2.vp9";
                                break;
                            case 7:
                                str2 = "video/dolby-vision";
                                break;
                            case 8:
                                str2 = "video/av01";
                                break;
                            default:
                                str2 = "video/none";
                                break;
                        }
                        arrayList2.add(new o30(i12, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                        n30VarA = n30.a(i6, i7, arrayList, arrayList2);
                    } else {
                        n30VarA = null;
                    }
                } else {
                    EncoderProfiles encoderProfilesD = eh.d(i, this.b);
                    if (encoderProfilesD != null) {
                        if (w12.a().b(InvalidVideoProfilesQuirk.class) != null) {
                            o32.z("EncoderProfilesProviderAdapter", "EncoderProfiles contains invalid video profiles, use CamcorderProfile to create EncoderProfilesProxy.");
                        } else {
                            try {
                                if (i4 >= 33) {
                                    n30VarA = l4.c(encoderProfilesD);
                                } else {
                                    if (i4 < 31) {
                                        throw new RuntimeException("Unable to call from(EncoderProfiles) on API " + i4 + ". Version 31 or higher required.");
                                    }
                                    n30VarA = eh.c(encoderProfilesD);
                                }
                            } catch (NullPointerException unused) {
                                o32.z("EncoderProfilesProviderAdapter", "Unable to create EncoderProfilesProxy. Fall back to CamcorderProfile.");
                            }
                        }
                        camcorderProfile = CamcorderProfile.get(i3, i);
                        if (camcorderProfile == null) {
                        }
                    }
                }
                if (n30VarA != null) {
                    CamcorderProfileResolutionQuirk camcorderProfileResolutionQuirk = (CamcorderProfileResolutionQuirk) this.c.b(CamcorderProfileResolutionQuirk.class);
                    if (camcorderProfileResolutionQuirk == null) {
                        zContains = true;
                        if (!zContains) {
                            List list = pe2.a;
                            if (i == 0) {
                                list.getClass();
                                int size = list.size() - 1;
                                while (true) {
                                    if (-1 < size) {
                                        Object obj = list.get(size);
                                        obj.getClass();
                                        n30 n30VarB = b(((Number) obj).intValue());
                                        if (n30VarB != null) {
                                            n30Var = n30VarB;
                                        } else {
                                            size--;
                                        }
                                    }
                                }
                            } else if (i == 1) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Integer num = (Integer) it.next();
                                        num.getClass();
                                        n30 n30VarB2 = b(num.intValue());
                                        if (n30VarB2 != null) {
                                            n30Var = n30VarB2;
                                        }
                                    }
                                }
                            }
                            n30VarA = n30Var;
                        }
                    } else {
                        List list2 = n30VarA.d;
                        list2.getClass();
                        if (!list2.isEmpty()) {
                            o30 o30Var = (o30) list2.get(0);
                            List listS1 = i81.s1((List) camcorderProfileResolutionQuirk.b.getValue());
                            o30Var.getClass();
                            zContains = listS1.contains(new Size(o30Var.e, o30Var.f));
                        }
                        if (!zContains) {
                        }
                    }
                }
                linkedHashMap.put(Integer.valueOf(i), n30VarA);
                return n30VarA;
            }
        }
        return null;
    }
}

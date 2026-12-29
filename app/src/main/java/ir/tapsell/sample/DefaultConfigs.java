package ir.tapsell.sample;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import ir.tapsell.sample.model.Zone;
import ir.tapsell.sample.model.ZoneType;

/**
 * Public sample app key and zones, used for anything {@code assets/tapsell.json}
 * does not provide (see README).
 */
public final class DefaultConfigs {

    public static final String TAPSELL_KEY = "kttjtpmdehsmnhlkkrlfekisnfifqtdallotfeccaspodsnqspelhcinjjdbiqtmhaglsn";

    public static final List<Zone> ZONES = Collections.unmodifiableList(Arrays.asList(
            new Zone("Interstitial banner", ZoneType.INTERSTITIAL, "5caae7c33a2e170001ef9392"),
            new Zone("Interstitial video", ZoneType.INTERSTITIAL, "5caaeffec1ed8b000149cedc"),
            new Zone("Rewarded", ZoneType.REWARDED, "5caaf03dc1ed8b000149cedd"),
            new Zone("Native video", ZoneType.NATIVE, "5caaf094c1ed8b000149cee0"),
            new Zone("Native banner", ZoneType.NATIVE, "5caaf0aec1ed8b000149cee1"),
            new Zone("Standard banner", ZoneType.BANNER, "5ca8aca83a2e170001ef0071"),
            new Zone("Pre-roll", ZoneType.PRE_ROLL, "5cac31e2b4ace90001836d64")));

    private DefaultConfigs() {
    }
}

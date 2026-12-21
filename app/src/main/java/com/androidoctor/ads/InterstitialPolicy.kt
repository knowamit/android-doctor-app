package com.androidoctor.ads

/** Pure frequency-cap logic for the interstitial, kept free of Android types so it can be unit tested. */
fun shouldShowInterstitial(
    optimizeRuns: Int,
    lastShownAt: Long,
    now: Long,
    capMs: Long,
    loaded: Boolean,
    consent: Boolean,
): Boolean =
    loaded && consent &&
        optimizeRuns >= 1 && // only after a finished Optimize
        (lastShownAt == 0L || now - lastShownAt >= capMs)

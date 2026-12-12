plugins {
    id("com.android.application")
}
android {
    namespace = "com.ebgames.majesti"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.ebgames.majesti"
        minSdk = 21
        targetSdk = 35
        versionCode = 2
        versionName = "1.1"
        manifestPlaceholders["TapsellMediationAppKey"] = "maighkehdggmmaslfgfcsnsadpdsrdjdscmejbrbkqpnmnqgicrpmncqjgqqfnocbmcgsq"
    }
}
dependencies {
    implementation("ir.tapsell:tapsell:1.4.0")
    implementation("ir.tapsell.mediation.adapter:legacy:1.4.0")
    implementation("com.google.android.gms:play-services-ads-identifier:18.2.0")
    implementation("com.google.android.gms:play-services-appset:16.1.0")
}
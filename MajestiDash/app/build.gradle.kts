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
        versionCode = 1
        versionName = "1.0"
        manifestPlaceholders["TapsellMediationAppKey"] = "maighkehdggmmaslfgfcsnsadpdsrdjdscmejbrbkqpnmnqgicrpmncqjgqqfnocbmcgsq"
    }
}
dependencies {
    implementation("ir.tapsell:tapsell:1.4.0-alpha05")
    implementation("ir.tapsell.mediation.adapter:legacy:1.4.0-alpha05")
}

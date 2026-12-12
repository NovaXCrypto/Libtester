plugins {
    id("com.android.application")
}
android {
    namespace = "com.ebgames.majesti"
    compileSdk = 36
    buildFeatures { buildConfig = true }
    defaultConfig {
        applicationId = "com.ebgames.majesti"
        minSdk = 21
        targetSdk = 35
        versionCode = 3
        versionName = "1.2"
        buildConfigField("String","TAPSELL_PLUS_APP_KEY","\"maighkehdggmmaslfgfcsnsadpdsrdjdscmejbrbkqpnmnqgicrpmncqjgqqfnocbmcgsq\"")
    }
}
dependencies {
    implementation("ir.tapsell.plus:tapsell-plus-sdk-android:2.3.3")
    implementation("com.google.android.gms:play-services-base:18.5.0")
    implementation("com.google.android.gms:play-services-ads-identifier:18.1.0")
}
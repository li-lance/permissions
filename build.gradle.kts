plugins {
    alias(libs.plugins.seraphim.android.library)
}

android {
    namespace = "com.seraphim.android.core.permissions"
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    // Public permission activities and contracts expose AndroidX base classes.
    api(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
}

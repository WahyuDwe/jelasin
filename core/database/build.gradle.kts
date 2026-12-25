plugins {
  alias(libs.plugins.jelasin.android.library)
  alias(libs.plugins.jelasin.hilt)
  alias(libs.plugins.room)
}

android {
  namespace = "com.dwe.jelasin.core.database"
}

room3 {
  schemaDirectory("$projectDir/schemas")
}

dependencies {
  implementation(libs.androidx.room.runtime)
  ksp(libs.androidx.room.compiler)

  androidTestImplementation(libs.androidx.test.junit)
  androidTestImplementation(libs.kotlinx.coroutines.test)
  androidTestImplementation(libs.turbine)
}

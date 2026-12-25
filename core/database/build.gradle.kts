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

  // SQLite for the laptop, so DAO tests run without a device.
  testImplementation(libs.androidx.sqlite.bundled.jvm)
}

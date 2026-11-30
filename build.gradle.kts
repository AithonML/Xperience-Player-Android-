// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.compose.compiler) apply false
  alias(libs.plugins.kotlin.serialization) apply false
}

val isCi = System.getenv("CI")?.equals("true", ignoreCase = true) == true
val isWindows = System.getProperty("os.name").orEmpty().lowercase().contains("win")
if (!isCi && isWindows) {
  val localBuildRoot = file("C:/Users/aitho/.gradle_builds/XperiencePlayer")
  if (localBuildRoot.parentFile?.exists() == true) {
    allprojects {
      layout.buildDirectory.set(file("$localBuildRoot/${project.name}"))
    }
  }
}

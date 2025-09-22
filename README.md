# MySimpleApp (minimal, Java)

Simple Android app (Java, AppCompatActivity) that demonstrates:
- Day / Night toggle by button (changes background color)
- A vector "tree" that moves left/right when pressing arrows

Project notes:
- compileSdk 36, targetSdk 34, minSdk 24
- Uses Android Gradle Plugin 8.1.0 (Gradle 8.1+). JDK 17 required.
- For Codemagic: the included `codemagic.yaml` uses system `gradle` (set JAVA_HOME to Java 17).
- If you want Gradle Wrapper locally: run `gradle wrapper` (requires Gradle installed) to generate `gradlew` and wrapper files.

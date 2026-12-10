//cmd create wrapper (arahkan pada foler kosong dan cuma diisi file setting.gradle yang juga kosong)
gradle wrapper --gradle-version 8.6

//struktur file pada project PagerAndroidApp
PagerAndroidApp/
├── .github/
│   └── workflows/
│       └── build-apk.yml
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
├── libs/
├── .gitignore
├── gradlew
├── gradlew.bat
├── settings.gradle
├── build.gradle
├── readme.txt
└── app/
    ├── build.gradle
    └── src/
        └── main/
            ├── AndroidManifest.xml
            └── java/
            │   └── com/
            │       └── indolibs/
            │           └── libs/
            │               └── MainActivity.java etc
            └── res/
                └── layout/
                    └── activity_main.xml etc
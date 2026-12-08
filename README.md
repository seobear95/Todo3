# Todo3 (Room DB 버전) 안드로이드 실습 프로젝트

### 실행 방법
1. 본 압축 파일을 해제합니다.
2. Android Studio를 실행하고 **File > Open** 메뉴에서 압축 해제한 `Todo3_Room` 폴더를 선택합니다.
3. Gradle Sync가 완료되면 상단 **Run ('app')** 버튼을 클릭해 에뮬레이터 또는 기기에서 실행합니다.

### 빌드 및 검증

Gradle Wrapper가 Gradle 8.4를 고정하며, Android Gradle Plugin 8.2.2와 Kotlin 1.9.22 조합을 사용합니다. Android Studio의 Gradle JDK는 Java 17 이상으로 설정하세요.

```text
gradlew.bat :app:assembleDebug
gradlew.bat :app:testDebugUnitTest
gradlew.bat :app:lintDebug
```

`local.properties`는 개발 환경별 Android SDK 경로를 담으므로 저장소에 포함하지 않습니다.

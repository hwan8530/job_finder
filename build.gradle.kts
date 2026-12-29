// 플러그인 버전은 여기서만 정하고, 실제 적용은 각 모듈에서 함
plugins {
	id("org.springframework.boot") version "4.2.1" apply false
	id("io.spring.dependency-management") version "1.1.7" apply false
}

// 모든 모듈 공통 설정
subprojects {
	apply(plugin = "java")

	group = "com.hwan8530"
	version = "0.0.1-SNAPSHOT"

	// subprojects 블록 안에서는 java { } 단축 문법을 쓸 수 없어 확장 타입을 직접 지정함
	configure<JavaPluginExtension> {
		toolchain {
			languageVersion = JavaLanguageVersion.of(21)
		}
	}

	repositories {
		mavenCentral()
	}

	tasks.withType<Test>().configureEach {
		useJUnitPlatform()
	}
}

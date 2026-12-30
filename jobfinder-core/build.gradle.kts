import org.springframework.boot.gradle.plugin.SpringBootPlugin

// 순수 Java 모듈: Spring 의존성을 넣지 않음
plugins {
	`java-library`
	id("io.spring.dependency-management")
}

// 라이브러리 버전만 Spring Boot에 맞춤(Spring 자체를 가져오지는 않음)
dependencyManagement {
	imports {
		mavenBom(SpringBootPlugin.BOM_COORDINATES)
	}
}

dependencies {
	implementation("org.jsoup:jsoup:1.24.1")
	testImplementation("org.junit.jupiter:junit-jupiter")
	testImplementation("org.assertj:assertj-core")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	compileOnly("org.projectlombok:lombok")
	annotationProcessor("org.projectlombok:lombok")
	// 테스트 코드에서도 쓰려면
	testCompileOnly("org.projectlombok:lombok")
	testAnnotationProcessor("org.projectlombok:lombok")
}

plugins {
	alias(libs.plugins.android.application)
	alias(libs.plugins.kotlin.android)
	alias(libs.plugins.kotlin.compose)
	alias(libs.plugins.ksp)
	id("com.google.dagger.hilt.android")
}

android {
	namespace = "com.loida.miniPos"
	compileSdk = 36
	
	defaultConfig {
		applicationId = "com.loida.miniPos"
		minSdk = 29
		targetSdk = 36
		versionCode = 1
		versionName = "1.0"
		
		testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
	}
	
	buildTypes {
		release {
			isMinifyEnabled = false
			proguardFiles(
				getDefaultProguardFile("proguard-android-optimize.txt"),
				"proguard-rules.pro"
			)
		}
	}
	compileOptions {
		sourceCompatibility = JavaVersion.VERSION_11
		targetCompatibility = JavaVersion.VERSION_11
	}
	kotlinOptions {
		jvmTarget = "11"
	}
	buildFeatures {
		compose = true
	}
}

dependencies {
	// Core y Compose
	implementation(libs.core.ktx)
	implementation(libs.lifecycle.runtime.ktx)
	implementation(libs.activity.compose)
	implementation(platform(libs.compose.bom))
	implementation(libs.compose.ui)
	implementation(libs.compose.ui.graphics)
	implementation(libs.compose.ui.tooling.preview)
	implementation(libs.compose.material3)
	implementation(libs.compose.material.icons)
	
	// ===== HILT =====
	implementation(libs.hilt.android)
	implementation(libs.room.common.jvm)
	implementation(libs.room.runtime.android)
	ksp(libs.hilt.compiler)
	implementation(libs.hilt.navigation.compose)
	
	
	val room_version = "2.6.1" // Use the latest version
	implementation(libs.room.runtime)
	implementation(libs.room.ktx)
	ksp("androidx.room:room-compiler:$room_version")
	
	
	// Test dependencies
	testImplementation(libs.junit)
	androidTestImplementation(libs.junit.ext)
	androidTestImplementation(libs.espresso.core)
	androidTestImplementation(platform(libs.compose.bom))
	androidTestImplementation(libs.compose.ui.test.junit4)
	
	// Debug dependencies
	debugImplementation(libs.compose.ui.tooling)
	debugImplementation(libs.compose.ui.test.manifest)
}



// OmniMessage_Surgical/build.gradle.kts
// 根项目不应用任何插件，只做全局配置
tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}
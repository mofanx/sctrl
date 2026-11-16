# 更新内容

## 1.0.1

### 修复
- 修复 Shizuku 自授权流程中单个权限授予失败导致整个服务连接中断的问题
- Manifest 补充声明 MIUI 的 GET_INSTALLED_APPS 权限，支持 Shizuku 自动授予读取应用列表

## 1.0.0

### 核心功能
- 基于 Shizuku 的屏幕控制功能（熄屏/亮屏）
- HTTP API 服务器，支持远程控制屏幕
- 无障碍服务支持
- Compose UI 界面

### 技术特性
- 支持 arm64-v8a 和 x86_64 架构
- 最小 SDK 26 (Android 8.0)
- 目标 SDK 37
- Kotlin + Compose 技术栈

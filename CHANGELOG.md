# 更新内容

## 1.0.2

### 修复
- 切换到 App 时不再自动点亮屏幕，亮屏只能通过电源键或显式 UI/API 操作触发
- 息屏状态查询现在会识别用户已通过电源键手动点亮屏幕，避免 UI/API 状态不一致
- Android 15+ 的 cmd display 息屏守护在用户主动锁屏后自动退出，不再阻止电源键正常亮屏
- 修复 cmd display 亮屏后 screen_off_timeout 可能无法恢复的问题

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

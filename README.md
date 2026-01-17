# Weather-Trae 天气预报 App

基于 **Android Jetpack Compose** 和 **Open-Meteo API** 开发的一款现代化天气预报应用。

## 🌟 核心功能

- **实时天气**：展示当前温度、体感温度、天气状况、湿度及风速
- **24小时预报**：横向滚动展示未来 24 小时的气温变化
- **7天天气预报**：提供未来一周的最高/最低气温及天气趋势
- **单日详情**：点击 7 天预报项目可查看具体日期的降水概率等详情
- **城市搜索与切换**：预置国内主要城市（武汉、北京、上海等），支持实时搜索切换
- **下拉刷新**：集成 Accompanist SwipeRefresh，支持手动下拉更新天气数据
- **天气预警**：根据天气代码自动识别并展示极端天气预警信息
- **本地化记忆**：自动保存最后一次选择的城市（基于 DataStore）

## 🛠️ 技术栈

- **UI 框架**：Jetpack Compose (Material 2)
- **网络请求**：Retrofit + OkHttp + Kotlinx Serialization
- **异步处理**：Kotlin Coroutines + Flow
- **生命周期管理**：ViewModel + LiveData/StateFlow
- **持久化存储**：Jetpack DataStore
- **依赖管理**：Gradle Version Catalog (libs.versions.toml)

## 📸 运行环境

- **Android SDK**：Min SDK 24 / Target SDK 34
- **数据源**：Open-Meteo (Free API)

## 🚀 快速开始

### 前置要求
- Android Studio Hedgehog | 2024.1.1 或更高版本
- JDK 8 或更高版本
- Android SDK 34 或更高版本

### 克隆项目
```bash
git clone https://github.com/philipzhang18/Weather-Trae.git
cd Weather-Trae
```

### 打开项目
1. 在 Android Studio 中打开项目
2. 等待 Gradle 同步完成
3. 运行应用到设备或模拟器

## 📱 项目结构

```
app/
├── src/main/
│   ├── java/com/example/weatherapp/
│   │   ├── MainActivity.kt
│   │   ├── data/
│   │   │   ├── model/          # 数据模型
│   │   │   ├── remote/         # 网络请求
│   │   │   └── repository/     # 数据仓库
│   │   ├── ui/
│   │   │   ├── screen/         # UI 界面
│   │   │   ├── utils/          # 工具类
│   │   │   └── viewmodel/      # ViewModel
│   └── res/                    # 资源文件
├── build.gradle.kts
└── proguard-rules.pro
```

## 🔧 配置说明

### 网络权限
确保 `AndroidManifest.xml` 中包含以下权限：
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

### 网络安全配置
项目包含网络安全配置文件 `network_security_config.xml`，用于处理 HTTPS 连接。

### 依赖版本
所有依赖版本在 `gradle/libs.versions.toml` 中统一管理。

## 🎨 UI 设计

### 主题配色
- **主色调**：天蓝色 (#4A90E2)
- **辅助色**：白色、浅灰
- **天气强调色**：橙色（高温）、蓝色（降雨）

### 设计规范
- 遵循 Material Design 设计规范
- 卡片化内容布局
- 清晰的信息层级
- 流畅的交互动画

## 📝 开发说明

### 代码规范
- 遵循 Kotlin 编码规范
- 使用 MVVM 架构模式
- 遵循 Jetpack 最佳实践

### 提交规范
- 提交信息清晰描述变更内容
- 遵循 Conventional Commits 规范

## 🐛 已知问题

### 网络连接问题
如果遇到 "unable to resolve host" 错误：
1. 检查设备网络连接
2. 确认防火墙设置
3. 尝试切换网络（WiFi/移动数据）
4. 重启应用或设备

### API 限制
Open-Meteo API 有以下限制：
- 免费使用，但可能有请求频率限制
- 数据准确性取决于城市位置
- 某些高级功能可能不可用

## 📄 许可证

本项目仅供学习和演示目的。

## 🤝 贡献

欢迎提交 Issue 和 Pull Request！

## 📧 联系方式

- 项目地址：https://github.com/philipzhang18/Weather-Trae

## 🙏 致谢

感谢所有为本项目做出贡献的开发者！

# 使用 Claude Code 制作天气预报 Android App

## 一、项目概述

本文档描述如何使用 **Claude Code** 辅助开发一款 Android 天气预报应用。应用以 **Open-Meteo 免费 API** 为数据源，提供 **当前天气展示**、**未来 7 天预报**、**单日小时级天气详情** 以及 **天气预警信息**，并支持 **城市选择** 与 **下拉刷新**。

目标城市包括但不限于：**武汉、北京** 等中国主要城市。

---

## 二、核心功能需求

### 1. 当前天气
- 实时温度
- 体感温度
- 天气状况（晴 / 多云 / 雨等）
- 风速与风向
- 湿度

### 2. 未来 7 天天气预报
- 每日最高 / 最低温度
- 天气图标与文字描述
- 降水概率

### 3. 单日小时级天气详情
- 24 小时温度变化曲线
- 每小时降水、风速、湿度
- 支持从“7 天预报”点击进入

### 4. 城市选择
- 预置城市：武汉、北京、上海、广州等
- 支持搜索并切换城市
- 记忆最近一次选择的城市（本地存储）

### 5. 天气预警
- 极端天气预警（高温、暴雨、大风等）
- 显示预警级别、发布时间与说明

### 6. 数据刷新
- 下拉刷新（SwipeRefreshLayout）
- 切换城市时自动刷新

---

## 三、数据源设计（Open-Meteo API）

### 1. API 特点
- 免费使用，无需 API Key
- 支持全球经纬度
- 提供当前天气、小时级、日级数据

### 2. 示例请求（武汉）

```http
https://api.open-meteo.com/v1/forecast?
latitude=30.59&longitude=114.30&
current_weather=true&
hourly=temperature_2m,precipitation,weathercode,wind_speed_10m&
daily=weathercode,temperature_2m_max,temperature_2m_min&
timezone=Asia/Shanghai
```

### 3. 城市经纬度管理
- 使用本地 JSON 或常量表维护城市与经纬度映射
- 示例：

```json
{
  "武汉": {"lat": 30.59, "lon": 114.30},
  "北京": {"lat": 39.90, "lon": 116.40}
}
```

---

## 四、技术架构建议

### 1. 架构模式
- MVVM（Model–View–ViewModel）
- Repository 负责数据获取

### 2. 技术选型
- 语言：Kotlin
- UI：Jetpack Compose
- 网络请求：Retrofit + Kotlin Serialization
- 状态管理：StateFlow / LiveData

### 3. Claude Code 的使用方式
- 生成 ViewModel、Repository 模板代码
- 自动生成 Retrofit API 接口
- 优化 Compose UI 结构与状态管理

---

## 五、UI / UX 设计规范

### 1. 主题与配色
- 主色调：**天蓝色（Sky Blue）**
- 辅助色：白色、浅灰
- 天气强调色：橙色（高温）、蓝色（降雨）

### 2. 设计规范
- **遵循 iOS 设计规范（Human Interface Guidelines）**：
  - 大标题（Large Title）
  - 清晰的信息层级
  - 卡片化内容布局

### 3. 单手操作优化
- 核心交互区域集中在屏幕下半区
- 城市切换与刷新操作易触达
- 列表滑动与卡片点击反馈流畅

---

## 六、页面结构设计

### 1. 主页面（Home）
- 顶部：当前城市 + 天气概览
- 中部：当前天气大卡片
- 底部：7 天天气预报列表

### 2. 小时级详情页
- 温度折线图
- 小时天气列表

### 3. 城市选择页
- 搜索框
- 常用城市列表

### 4. 天气预警页 / 弹窗
- 高优先级提示
- 明确的预警说明

---

## 七、下拉刷新实现思路

- 使用 `SwipeRefreshLayout` 或 Compose 对应组件
- 刷新时：
  - 重新请求 Open-Meteo API
  - 更新 ViewModel 状态
  - UI 自动重组

---

## 八、扩展与优化方向

- 本地缓存最近一次天气数据
- 深色模式支持
- 动态天气动画效果
- 多语言支持（中文 / 英文）

---

## 九、总结

通过 Claude Code 的辅助，可以高效完成 Android 天气预报 App 的整体架构设计、API 对接与 UI 构建。本项目在保证 **功能完整性** 的同时，强调 **简洁优雅的界面设计** 与 **流畅的单手操作体验**，适合作为中等复杂度的 Android 实战项目。

# Weather-Trae 天气预报 App

基于 **Android Jetpack Compose** 和 **Open-Meteo API** 开发的一款现代化天气预报应用。

## 🌟 核心功能
- **实时天气**：展示当前温度、体感温度、天气状况、湿度及风速。
- **24小时预报**：横向滚动展示未来 24 小时的气温变化。
- **7天天气预报**：提供未来一周的最高/最低气温及天气趋势。
- **单日详情**：点击 7 天预报项目可查看具体日期的降水概率等详情。
- **城市搜索与切换**：预置国内主要城市（武汉、北京、上海等），支持实时搜索切换。
- **下拉刷新**：集成 Accompanist SwipeRefresh，支持手动下拉更新天气数据。
- **天气预警**：根据天气代码自动识别并展示极端天气预警信息。
- **本地化记忆**：自动保存最后一次选择的城市（基于 DataStore）。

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

# 屿宸网络科技工作室·账号密码生成器 v1.0

![Java](https://img.shields.io/badge/Java-8+-orange.svg)
![Swing](https://img.shields.io/badge/GUI-Swing-blue.svg)
![License](https://img.shields.io/badge/License-MIT-green.svg)
![Version](https://img.shields.io/badge/Version-1.0-brightgreen.svg)

## 📖 项目简介

屿宸网络科技工作室·账号密码生成器是一个功能强大的Java图形化应用程序，专门用于实时生成数字账号和高强度随机密码。该工具采用现代化的Swing界面设计，提供直观易用的操作体验。

### 🎯 核心特性

- **🔐 实时账号生成** - 格式：`数字@yc.vip.vom`
- **🛡️ 高强度密码** - 支持多种字符组合，5级强度检测
- **⚡ 自动生成模式** - 每5秒自动更新账号密码
- **📋 一键复制** - 快速复制到系统剪贴板
- **📚 历史记录** - 保存最近50条生成记录
- **🎨 现代化界面** - 美观的Swing GUI设计

## 🚀 快速开始

### 系统要求

- **Java版本**: JDK 8 或更高版本
- **操作系统**: Windows 7+, macOS, Linux
- **内存**: 至少 256MB 可用内存
- **磁盘空间**: 至少 10MB

### 编译和运行

1. **编译程序**
   ```bash
   javac -encoding UTF-8 *.java
   ```

2. **运行程序**
   ```bash
   java AccountGeneratorApp
   ```

3. **程序启动流程**
   - 显示启动画面
   - 加载主界面
   - 显示欢迎消息
   - 自动生成第一组账号密码

## 🎮 使用指南

### 主界面功能

```
┌─────────────────────────────────────┐
│ 屿宸网络科技工作室·账号密码生成器 v1.0  │
├─────────────────────────────────────┤
│ 当前账号：123456@yc.vip.vom          │
│ 当前密码：Abc123!@#                  │
│ 密码强度：★★★★☆                    │
├─────────────────────────────────────┤
│ [生成新账号] [复制账号] [复制密码]      │
│ [清空显示] [关于程序]                  │
├─────────────────────────────────────┤
│ 设置选项：                            │
│ 账号长度：[4-15] 密码长度：[6-32]     │
│ ☑ 包含特殊字符 ☑ 自动生成模式          │
├─────────────────────────────────────┤
│ 历史记录：                            │
│ [最近生成的账号密码列表]               │
│ [清空历史]                            │
└─────────────────────────────────────┘
```

### 操作步骤

#### 1. 基本生成
- 点击 **"生成新账号"** 按钮
- 系统自动生成新的账号和密码
- 密码强度实时显示

#### 2. 自定义设置
- **账号长度**: 使用滑块调整（4-15位数字）
- **密码长度**: 使用滑块调整（6-32位字符）
- **特殊字符**: 勾选以包含特殊字符增强安全性

#### 3. 自动生成模式
- 勾选 **"自动生成模式"**
- 程序每5秒自动生成新账号密码
- 取消勾选停止自动生成

#### 4. 复制功能
- **复制账号**: 一键复制当前账号到剪贴板
- **复制密码**: 一键复制当前密码到剪贴板
- 复制成功后可直接粘贴使用

#### 5. 历史记录管理
- 查看最近生成的50条记录
- 双击历史记录项重新显示
- 点击 **"清空历史"** 删除所有记录

## 🔧 技术架构

### 核心类结构

#### AccountGenerator.java
```java
public class AccountGenerator {
    // 账号生成核心逻辑
    public static String generateAccount(int length)
    public static String generatePassword(int length, boolean includeSpecial)
    public static int calculatePasswordStrength(String password)
    
    // 内部类：账号信息
    public static class AccountInfo {
        private String account;
        private String password;
        private int strength;
    }
}
```

#### AccountGeneratorGUI.java
```java
public class AccountGeneratorGUI extends JFrame {
    // GUI组件和事件处理
    private void initializeComponents()
    private void setupEventListeners()
    private void generateNewAccount()
    private void copyToClipboard(String text)
}
```

#### AccountGeneratorApp.java
```java
public class AccountGeneratorApp {
    // 程序入口和初始化
    public static void main(String[] args)
    private static void setupLookAndFeel()
    private static void showSplashScreen()
}
```

### 支持的算法

| 功能 | 算法/技术 | 说明 |
|------|-----------|------|
| 账号生成 | 随机数生成 | 使用Java Random生成指定长度数字 |
| 密码生成 | SecureRandom | 高强度随机字符组合 |
| 强度检测 | 字符分析 | 5级强度评估算法 |
| 界面渲染 | Swing | 跨平台GUI框架 |

## 📁 项目结构

```
IDcardvip/
├── AccountGenerator.java          # 核心生成器类
├── AccountGeneratorGUI.java       # 图形用户界面
├── AccountGeneratorApp.java       # 主程序入口
├── 操作说明.txt                   # 详细操作说明
├── README.md                      # 项目文档
└── *.class                        # 编译后的字节码文件
```

## 🔒 安全考虑

### 密码强度等级

| 等级 | 显示 | 特征 | 安全性 |
|------|------|------|--------|
| 1级 | ★☆☆☆☆ | 纯数字或字母 | 很弱 |
| 2级 | ★★☆☆☆ | 数字+字母 | 较弱 |
| 3级 | ★★★☆☆ | 大小写+数字 | 一般 |
| 4级 | ★★★★☆ | 大小写+数字+部分特殊字符 | 较强 |
| 5级 | ★★★★★ | 大小写+数字+丰富特殊字符 | 很强 |

### 安全特性

- ✅ 使用 `SecureRandom` 确保密码随机性
- ✅ 支持特殊字符增强密码复杂度
- ✅ 实时密码强度评估
- ✅ 历史记录仅存储在内存中
- ✅ 无网络连接，本地生成确保安全

## 🎯 使用场景

### 适用场景
- 🌐 **网站注册** - 快速生成安全的注册账号密码
- 🔐 **系统测试** - 为测试环境生成大量测试账号
- 👥 **批量账号** - 为团队或项目批量创建账号
- 🛡️ **密码更新** - 定期更换高强度密码

### 账号格式示例
```
1234@yc.vip.vom
567890@yc.vip.vom
123456789@yc.vip.vom
98765@yc.vip.vom
```

## ❓ 常见问题

### Q: 程序无法启动怎么办？
**A**: 请检查以下几点：
- 确保安装了 JRE 8 或更高版本
- 检查 JAVA_HOME 环境变量设置
- 确认所有 .class 文件在同一目录

### Q: 生成的密码足够安全吗？
**A**: 是的，程序使用以下安全措施：
- Java `SecureRandom` 类确保真随机性
- 支持大小写字母、数字、特殊字符组合
- 实时强度检测，推荐使用4级以上密码

### Q: 可以自定义账号域名吗？
**A**: 当前版本域名固定为 `@yc.vip.vom`，如需自定义请修改源码中的 `DOMAIN` 常量。

### Q: 历史记录会保存到文件吗？
**A**: 不会，历史记录仅在程序运行期间保存在内存中，关闭程序后自动清空，确保安全性。

### Q: 支持批量导出吗？
**A**: 当前版本支持逐个复制，未来版本将考虑添加批量导出功能。

## 🛠️ 开发信息

### 技术栈
- **开发语言**: Java 8+
- **GUI框架**: Swing
- **构建工具**: javac
- **编码格式**: UTF-8

### 开发团队
- **开发者**: 屿宸网络科技工作室
- **版本**: v1.0
- **发布日期**: 2024年

## 📄 许可证

本项目采用 MIT 许可证，详情请参阅 [LICENSE](LICENSE) 文件。

## 🔄 更新日志

### v1.0 (2024)
- 🎉 首次发布
- ✨ 实现基本账号密码生成功能
- 🎨 现代化Swing界面设计
- 🔧 支持自定义参数设置
- 📚 添加历史记录管理功能
- ⚡ 实现自动生成模式
- 🛡️ 集成密码强度检测
- 📋 一键复制到剪贴板功能
- 🌏 完整中文界面支持

## 🤝 贡献

欢迎提交 Issue 和 Pull Request 来改进这个项目！

## 📞 技术支持

如有问题或建议，请联系：
- **开发团队**: 屿宸网络科技工作室
- **项目地址**: [GitHub Repository]
- **技术支持**: 通过 Issue 提交问题

---

<div align="center">

**感谢使用屿宸网络科技工作室·账号密码生成器！**

Made with ❤️ by 屿宸网络科技工作室

</div>
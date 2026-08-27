# RR Edge Atlas Android

> 📱 **Android 独立版** · 💻 [前往 RR Edge Atlas 电脑端](https://github.com/Xiaowu7z/RR-Edge-Atlas) · 💬 [RR-vps 官方交流频道](https://t.me/GMgP4NG7lncwZGE1)

[中文](README.md) · [English](README_EN.md)

RR Edge Atlas Android 是在 Android 设备本机运行的域名质量评估工具。它固定候选 IP，同时保持 SNI、Host 与证书校验，通过 Pre、Micro、Full 分层测试和最差地址优先排序，帮助用户在当前设备、当前网络下筛选更稳定的域名入口。

> 测试结果只代表当前设备、网络出口与本轮状态。更换运营商、Wi-Fi、VPN、代理或网络出口后应重新测试。

## 安装与自动更新

当前正式版：**2.8.0**（versionCode 22）

- [一键加入 Obtainium](https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22com.cfoptimizer%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2FXiaowu7z%2FRR-Edge-Atlas-Android%22%2C%22author%22%3A%22Xiaowu7z%22%2C%22name%22%3A%22RR%20Edge%20Atlas%20Android%22%7D)
- [下载 RR-Edge-Atlas-Android-2.8.0.apk](https://github.com/Xiaowu7z/RR-Edge-Atlas-Android/releases/download/v2.8.0/RR-Edge-Atlas-Android-2.8.0.apk)
- [查看全部 Android Releases](https://github.com/Xiaowu7z/RR-Edge-Atlas-Android/releases)

### Obtainium 安装与添加方法

1. 打开 [Obtainium 官方最新版本](https://github.com/ImranR98/Obtainium/releases/latest)。大多数新款安卓手机选择 `app-arm64-v8a-release.apk`；不确定处理器架构时选择通用版 `app-release.apk`。也可以通过 [F-Droid 安装 Obtainium](https://f-droid.org/packages/dev.imranr.obtainium.fdroid/)。
2. 安装 Obtainium。若系统提示“禁止安装未知应用”，只需按提示允许当前浏览器或文件管理器安装本次 APK。
3. 安装完成后，在手机上点击上方“**一键加入 Obtainium**”，选择使用 Obtainium 打开，并确认添加 `RR Edge Atlas Android`。
4. 首次由 Obtainium 安装或更新本应用时，Android 会要求允许 Obtainium“安装未知应用”；授权后返回 Obtainium，点击“安装”或“更新”。
5. 以后打开 Obtainium 下拉刷新或点击检查更新；发现新版本后即可直接下载并覆盖安装。

如果一键链接没有自动打开，可在 Obtainium 中点击“添加应用”，粘贴下面的仓库地址：

```text
https://github.com/Xiaowu7z/RR-Edge-Atlas-Android
```

APK SHA-256：

```text
3758d8938ba573221caa83a2bd6f148eb43e88ca7f28cd8e74525242172764e7
```

Obtainium 应添加本仓库，而不是混合发布电脑端与 Android 的原仓库。已经在 Obtainium 中添加过 `Xiaowu7z/RR-Edge-Atlas` 的用户，需要删除旧来源或把来源地址改为本仓库；新增独立仓库不会自动迁移旧来源。原 `RR-Edge-Atlas` 仍会同时保留电脑端与 Android 源码，本仓库作为 Android 独立下载和自动更新通道。

> 2.8.0 启用新的正式签名。已安装 2.7.1 的设备需要先卸载旧版再安装；卸载会清除应用本地历史记录。从 2.8.0 开始，后续正式版可以直接覆盖升级。

## 主要功能

- IPv4、IPv6、双栈独立测速。
- 均衡模式与亚洲入口狩猎模式。
- 亚洲入口优先级：HKG > NRT > SIN > ICN > TPE；Full 阶段复核 POP 漂移。
- 1000 个候选域名种子，按 IP、POP、Prefix 发现入口。
- 支持单个或批量自定义域名。
- 支持 TXT、CSV、TSV、JSON、Base64 文件和 HTTP/HTTPS 订阅。
- 自定义模式只测试用户本次载入的域名，不混入内置池或参考域名。
- 测速结果可一键预填为 Cloudflare CNAME 目标。
- 采用 Final Address Floor、失败计 0、成功率、波动率、TTFB 与最佳/最差 IP 综合排序。
- 保存最近 50 条本地历史记录。

应用仅申请联网与网络状态权限，无广告。文件导入使用 Android 系统文件选择器，不申请读取全部存储空间的权限。

## 自定义域名

在首页把“候选域名来源”切换为“自定义域名”后，可以直接输入域名、选择本地文件或填写域名订阅链接。

文件格式按内容识别，不依赖扩展名。域名会统一转小写、去尾点、将国际化域名转为 Punycode，并按原顺序去重；IP、通配符与无效字段会被忽略。单次最多 5000 个域名，源内容最多 1 MiB，支持 UTF-8 和 GB18030。

订阅仅允许 HTTP/HTTPS、公网目标和 80/443 端口；每次跳转都会重新检查目标地址，并把连接固定到本次校验过的公网 IP。HTTP 内容可能被链路篡改，优先使用 HTTPS。

## Cloudflare CNAME

可从首页手动打开 Cloudflare 表单，或在测速结果中点击“将此优选域名设为 CNAME 目标”。程序会精确查询同名 DNS 记录：

1. 不存在时创建 CNAME。
2. 已有一个 CNAME 时安全更新。
3. 内容与代理状态相同则不写入。
4. 同名 A、AAAA、其他类型记录或多个 CNAME 存在时立即停止，不覆盖、不删除。

默认使用 `DNS only` 和自动 TTL。Token 建议只授权目标区域的 `Zone / DNS / Edit`；按区域域名查询 Zone 时再授予 `Zone / Zone / Read`。Token 不写入文件、偏好设置、历史或日志，并在请求发起前从输入框清除。

## 构建与验证

要求 JDK 17 与 Android SDK 34。仓库自带 Gradle Wrapper：

```bash
./gradlew :logic-tests:check :app:lintDebug :app:assembleDebug
```

也可以使用便捷脚本：

```bash
./test.sh
./build.sh
```

`logic-tests` 运行不依赖公网状态的确定性 JVM 回归。需要真实 DNS、网络和取消时序的用例保留在 `test/`，应在受控环境或真机中单独执行，不用于阻断普通提交。

正式签名必须从仓库外注入，证书指纹、环境变量与 GitHub Secrets 说明见 [RELEASE_SIGNING.md](RELEASE_SIGNING.md)。

## 仓库结构

```text
app/           Android 应用源码与资源
logic-tests/   可复现的确定性 JVM 回归任务
test/          其余专项与网络环境测试
gradle/        Gradle Wrapper
```

电脑端源码、下载与使用说明位于 [RR-Edge-Atlas](https://github.com/Xiaowu7z/RR-Edge-Atlas)。原仓库继续同时保留电脑端与 Android 项目；本仓库单独提供 Android 源码镜像、APK Release 与 Obtainium 更新入口。

## 使用边界

本项目仅用于个人在自有或获授权网络中的网络质量评估与域名选择，不提供端口扫描、漏洞探测、压力测试或绕过访问控制能力。请遵守所在地法律、网络提供商政策和相关服务条款。

Cloudflare、Android 等名称与商标归各自权利人所有。本项目是非官方独立工具，与相关服务商不存在隶属、合作、赞助或背书关系。详见 [NOTICE.md](NOTICE.md)。

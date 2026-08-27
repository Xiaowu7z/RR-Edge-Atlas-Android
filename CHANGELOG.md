# Android 更新日志

## Android 独立更新仓库 - 2026-08-27

- 从 `Xiaowu7z/RR-Edge-Atlas` 的 Android 目录建立独立更新仓库 `Xiaowu7z/RR-Edge-Atlas-Android`；原仓库继续同时保留电脑端和 Android 项目。
- 保留 Android 相关 Git 历史；版本标签改为与应用一致的 `v2.7.1`、`v2.8.0`。
- 新增显式携带包名 `com.cfoptimizer` 的 Obtainium 一键添加入口。
- 新增可移植的 Gradle Wrapper、确定性 JVM 回归、Android CI 与正式签名发布流程。
- 原仓库的源码、APK 和 Release 继续保留；新仓库提供更清晰的 Android APK 与 Obtainium 更新通道。

## 2.8.0 - 2026-08-27

- 支持单个和批量自定义域名，并确保自定义模式不混入内置域名池或基准域名。
- 使用系统文件选择器导入 TXT、CSV、TSV、JSON、Base64 内容，无需存储权限。
- 支持安全 HTTP/HTTPS 域名订阅：限制公网目标、80/443 端口、1 MiB 内容，逐跳校验并固定 DNS 结果。
- 新增首页 Cloudflare CNAME 表单及测速结果一键预填。
- CNAME 支持创建、更新、无需修改和同名记录冲突保护；默认 DNS only。
- API Token 不持久化、不进入历史或日志，并在请求发起前从输入框清除。
- 版本升级至 2.8.0（versionCode 22），改用新的专用正式签名。

## 2.7.1 - 2026-08-24

- 首次在 RR Edge Atlas 项目中正式归档 Android 源码、测试和 APK。
- 提供 IPv4、IPv6、双栈、均衡模式与亚洲入口狩猎。
- 采用固定 IP、SNI/证书校验、Pre/Micro/Full 分层测试与 Final Address Floor 排序。

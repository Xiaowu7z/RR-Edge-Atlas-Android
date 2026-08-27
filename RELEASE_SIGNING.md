# Android 正式签名与发布

从 Android `2.8.0` 起，RR Edge Atlas Android 使用专用正式签名。私钥与密码不得保存到 Git 仓库、APK、Release、日志或构建产物中。

## 正式证书

- 证书主体：`CN=RR Edge Atlas Android Release, O=RR Edge Atlas, C=CN`
- SHA-256：`E7:EF:2F:60:DC:8C:0E:74:44:80:2E:BA:A8:53:5C:0C:49:61:F3:6C:8B:A6:51:C0:96:4F:43:D3:62:A4:A4:08`
- 首个版本：Android `2.8.0`
- 包名：`com.cfoptimizer`

旧版 `2.7.1` 的签名证书 SHA-256 为 `55:9B:45:AF:09:30:84:AB:B7:85:07:03:BA:C7:F8:51:BB:8C:20:AB:95:CC:9F:F4:10:10:FD:7E:A1:0B:5F:07`。两把签名不同，因此已安装 `2.7.1` 的设备必须先卸载旧版，再安装 `2.8.0`。从 `2.8.0` 起必须永久保持相同包名与正式签名，且每次发布都递增 `versionCode`。

## 本地正式构建

正式构建从环境变量注入仓库外的签名材料：

```bash
RR_RELEASE_STORE_FILE=/private/path/RR-Edge-Atlas-Android-release.p12 \
RR_RELEASE_KEY_ALIAS=rr-edge-atlas \
RR_RELEASE_STORE_PASSWORD='store-password' \
RR_RELEASE_KEY_PASSWORD='key-password' \
./build.sh
```

如果私钥密码与仓库密码相同，`RR_RELEASE_KEY_PASSWORD` 仍应显式设置。构建脚本不会把这些值写入项目文件。

## GitHub Actions Secrets

自动发布工作流使用以下仓库 Secrets：

| Secret | 内容 |
| --- | --- |
| `ANDROID_KEYSTORE_BASE64` | 正式 `.p12`/`.jks` 文件的 Base64 内容 |
| `ANDROID_KEY_ALIAS` | 私钥别名 |
| `ANDROID_STORE_PASSWORD` | 密钥库密码 |
| `ANDROID_KEY_PASSWORD` | 私钥密码 |

Secrets 只提供给 `vX.Y.Z` 标签触发的正式发布任务；普通 push 和 pull request 只构建 debug APK，不读取签名材料。

## 发布硬性检查

1. 标签必须等于 `v<versionName>`。
2. `applicationId` 必须为 `com.cfoptimizer`。
3. `versionCode` 必须比所有历史正式版更大；`2.8.0` 为 22，所以下一版至少为 23。
4. APK 必须通过 v1、v2、v3 签名校验。
5. 证书 SHA-256 必须与本页正式指纹完全一致。
6. 每个稳定版 Release 只发布一个 universal APK，并另外提供 SHA-256 文件。
7. 每次更新创建新标签和新 Release，禁止覆盖旧版 APK。

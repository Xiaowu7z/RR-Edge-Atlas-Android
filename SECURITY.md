# 安全说明

请勿公开提交包含个人网络信息、Cloudflare API Token、签名材料、节点配置或其他敏感数据的 Issue。

本项目不接收有关绕过访问控制、扫描未授权目标或压力测试的功能请求。安全问题请通过 [RR-vps 官方交流频道](https://t.me/GMgP4NG7lncwZGE1) 与维护者联系，并先隐藏敏感信息。

Android 端 Cloudflare 功能只接受 API Token，不接受全局 API Key。Token 应限制为目标区域的 `DNS Edit` 权限；只有在需要按域名查询区域时才增加 `Zone Read`。Token 不应写入域名文件、订阅链接、Issue、截图或日志。

正式签名私钥只能保存在维护者控制的安全位置或 GitHub Actions Secrets 中。任何证书指纹变化、包名变化或 versionCode 回退都必须阻止发布。

域名订阅拒绝本机、内网、链路本地与保留地址，只允许 HTTP/HTTPS 的 80/443 端口和不超过 1 MiB 的文本内容。

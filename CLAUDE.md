# 高校排课管理系统 (NEWEMSCCS)

## 设计规范

本项目采用 Supabase 风格设计系统，详见项目根目录的 `DESIGN.md`。

**核心要点：**
- 主色：翡翠绿 `#3ecf8e`，仅用于主要 CTA 和关键交互
- 底色：白色画布 `#ffffff` + 极近黑 `#171717` 文字
- 表格：斑马纹行、清晰表头、适中间距
- 字体：Circular / Helvetica Neue 体系
- 每屏最多一个填充绿色按钮（强调稀缺性原则）

在生成或修改任何前端 UI 代码前，优先读取 `DESIGN.md` 确保风格一致。

## 技术栈

- 前端：Vue 3 + Vite 5 + Element Plus
- 后端：Spring Boot 3.2.5 + JDK 21
- 数据库：MySQL 8.0
- 构建工具：Maven

## 目录结构

```
springboot/          # 后端 Java 项目
vue/                 # 前端 Vue 项目
DESIGN.md            # Supabase 风格设计规范
```

## 开发命令

```bash
# 启动后端
cd springboot && mvn spring-boot:run

# 启动前端
cd vue && npm run dev

# 完整启动（前后端同时）
# 后端端口 9090，前端端口 5173，Nginx 代理 8888
```

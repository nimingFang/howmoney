# 🐑 数字牧羊人 · Digital Shepherd

> **AI 辅助开发的轻量级个人订阅与 API 开销记账原型**
>
> 助你管理散落在各个平台的订阅服务和 API 调用费用 — 不再做"糊涂牧羊人"。

---

## ✨ 核心特性

- **📊 数据可视化看板** — ECharts 驱动的饼图（分类占比）与折线图（6 个月趋势），一目了然掌握消费全貌
- **📅 月末锚定扣费算法** — 双层保护机制（JDK 安全回退 + 月末锚定），彻底解决 1/31 → 2/28 → 3/28 的日期漂移问题
- **⚡ 扣费预警与日历** — 未来 7 天即将扣费列表，红色"退订指引"按钮，避免意外扣款
- **🎨 响应式现代 UI** — Vue 3 + Element Plus，极简卡片风格，移动端/桌面端自适应

---

## 🛠 技术栈

| 分层 | 技术 | 版本 |
|------|------|------|
| **前端** | Vue 3 (Composition API) | ^3.4 |
| | Vite | ^5.3 |
| | Element Plus | ^2.7 |
| | ECharts | ^5.5 |
| | Pinia + Vue Router 4 | ^2.1 / ^4.3 |
| | Axios | ^1.7 |
| **后端** | Spring Boot | 3.2.5 |
| | MyBatis-Plus | 3.5.5 |
| | Jakarta Validation | — |
| | Maven | — |
| **数据库** | MySQL | 8.x |
| | 字符集 | utf8mb4 |

---

## 🚀 快速开始

### 环境要求

- **JDK** 17+
- **Maven** 3.8+
- **Node.js** 18+
- **MySQL** 8.0+

### 1. 初始化数据库

在 MySQL 中执行建库建表脚本：

```bash
mysql -u root -p < howmoney-server/src/main/resources/db/init.sql
```

### 2. 修改数据库连接

编辑 `howmoney-server/src/main/resources/application.yml`，将 `username` 和 `password` 修改为你的 MySQL 账号：

```yaml
spring:
  datasource:
    username: fang      
    password: fang123 
```

### 3. 启动后端

```bash
cd howmoney-server
mvn spring-boot:run
```

启动成功后将看到：

```
====== 数字牧羊人 (HowMoney) 后端服务启动成功！ ======
```

API 服务运行在 `http://localhost:8080`。

### 4. 启动前端

```bash
cd howmoney-web
npm install
npm run dev
```

开发服务器运行在 `http://localhost:5173`，已配置 `/api` 代理到后端 8080 端口。

### 5. 验证

浏览器访问 `http://localhost:5173`，应看到 Dashboard 看板页面，包含统计卡片、ECharts 图表和即将扣费列表。

---

## 📁 目录结构

### 后端 `howmoney-server/`

```
howmoney-server/
├── pom.xml
└── src/main/
    ├── java/com/digitalshepherd/howmoney/
    │   ├── HowMoneyApplication.java           # 启动类 + @MapperScan
    │   ├── common/
    │   │   ├── Result.java                     # 统一响应体 {code, message, data}
    │   │   └── ResultCode.java                 # 状态码枚举
    │   ├── config/
    │   │   └── MyMetaObjectHandler.java        # 审计字段自动填充
    │   ├── controller/
    │   │   └── SubscriptionController.java     # POST /api/subscriptions
    │   ├── dto/
    │   │   └── SubscriptionSaveDTO.java        # 请求 DTO + 校验注解
    │   ├── entity/
    │   │   ├── Category.java                   # 分类实体
    │   │   ├── Subscription.java               # 订阅实体 (@TableLogic)
    │   │   └── Bill.java                       # 扣费记录实体
    │   ├── exception/
    │   │   └── GlobalExceptionHandler.java     # @RestControllerAdvice 三层拦截
    │   ├── mapper/
    │   │   ├── CategoryMapper.java
    │   │   ├── SubscriptionMapper.java
    │   │   └── BillMapper.java
    │   └── service/
    │       ├── SubscriptionService.java         # 接口
    │       └── impl/
    │           └── SubscriptionServiceImpl.java # 核心业务 + 日期推算算法
    └── resources/
        ├── application.yml
        └── db/init.sql                          # DDL + 测试数据
```

### 前端 `howmoney-web/`

```
howmoney-web/
├── index.html
├── package.json
├── vite.config.js                               # Vite + 路径别名 + 代理
└── src/
    ├── main.js                                  # 入口: 挂载三大件
    ├── App.vue                                  # 根组件
    ├── api/
    │   ├── request.js                           # Axios 实例 + 拦截器
    │   ├── subscription.js                      # 订阅 API
    │   ├── category.js                          # 分类 API
    │   ├── bill.js                              # 账单 API
    │   └── dashboard.js                         # 看板 API
    ├── assets/styles/global.css
    ├── layout/
    │   ├── AppLayout.vue                        # el-container 整体布局
    │   └── Sidebar.vue                          # 侧边导航菜单
    ├── router/index.js                          # 6 条路由
    ├── stores/
    │   ├── subscription.js                      # 订阅状态
    │   └── dashboard.js                         # 看板状态
    └── views/
        ├── Dashboard.vue                        # 数据看板（统计卡片 + 图表 + 预警列表）
        ├── SubscriptionList.vue                 # 订阅管理
        ├── SubscriptionForm.vue                 # 新增/编辑表单
        ├── BillCalendar.vue                     # 扣费日历
        └── Settings.vue                         # 分类设置
```

---

## 🧠 项目亮点 / AI 辅助声明

本项目采用 **"数据驱动开发"（Data-Driven Development）** 理念，在以下阶段充分利用了大语言模型（LLM）的辅助能力：

| 阶段 | AI 辅助内容 | 产出物 |
|------|------------|--------|
| **需求分析与架构设计** | 分层架构评审、前后端目录结构规划、模块职责划分 | 架构设计方案、目录树定义 |
| **数据库建模** | DDL 约束校验（字符集 / 引擎 / 审计字段 / 逻辑删除）、测试数据真实性审查 | `init.sql`（3 张表 + 11 条初始数据） |
| **核心算法推演** | 月末边界条件穷举（31→30/28、2/29→2/28）、日期漂移问题发现、"月末锚定"方案设计 | `calculateNextBillDate()` 完整 Javadoc |
| **工程规范落地** | Validation 依赖补全、审计字段自动填充、全局异常三层拦截、静态资源审查 | 可编译运行的项目骨架 |
| **前端数据可视化** | ECharts 配置调优（环形图半径 / 渐变面积 / 自适应 resize）、Element Plus 极简卡片风格 | `Dashboard.vue` 完整看板 |

### 核心算法：月末锚定

```
无锚定:  1/31 → 2/28 → 3/28 → 4/28 → …（永久漂移）✗
有锚定:  1/31 → 2/28 → 3/31 → 4/30 → …（始终月底）✓
```

详见 [`SubscriptionServiceImpl.java`](howmoney-server/src/main/java/com/digitalshepherd/howmoney/service/impl/SubscriptionServiceImpl.java) 中 `calculateNextBillDate()` 方法的完整 Javadoc 注释。

---

## 📄 License

MIT — 本项目为课程期末原型项目，仅供学习与演示用途。

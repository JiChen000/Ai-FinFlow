# Ai-FinFlow 智能记账系统 💰

基于 Spring Boot 3 和 AI 大模型的智能记账应用。用户只需输入自然语言（如“中午吃火锅花了120元”），系统即可自动解析金额、分类、日期并存入数据库。

### 环境配置
本项目支持通过环境变量或直接修改 `application.yml` 进行配置：
- `AI_API_KEY`: 你的 API 密钥。
- `AI_BASE_URL`: API 中转地址（本项目开发环境下使用了反向代理地址，如需直连官方请改为原厂地址）。
- `AI_MODEL`: 使用的模型名称（开发测试使用了 `gemini-3-flash` 等兼容 OpenAI 协议的模型）。

> **注意**：本项目后端逻辑完全兼容标准的 OpenAI 接口协议，您可以根据需要自由更换 Provider（如 DeepSeek, GPT-4, Gemini 等）。

## 🌟 核心特性
- **AI 智能识别**：集成大语言模型，精准提取非结构化文本。
- **动态日期解析**：支持“今天”、“昨天”等相对时间自动修正。
- **数据可视化**：基于 ECharts 实现月度/年度消费占比饼图。
- **全栈架构**：后端 Spring Boot 3 + MyBatis-Plus，前端原生 JS + Fetch API。

## 🛠️ 技术栈
- **后端**: Java 21, Spring Boot 3, MyBatis-Plus, MySQL 8.0
- **前端**: HTML5, CSS3, JavaScript, ECharts
- **AI 引擎**: OpenAI Protocol (Gemini / GPT)

## 📸 预览
![Ai-FinFlow 运行截图](docs/demo.png)

## 🚀 快速开始

1. 克隆项目：`git clone https://github.com/JiChen000/Ai-FinFlow.git`
2. 创建数据库 `db_bill` 并运行 `sql/init.sql`。
3. 在 `application.yml` 中配置你的数据库连接和 AI API Key。
4. 运行 `AiFinFlowApplication`，访问 `http://localhost:8080/index.html`。
# GeoStream Platform - 时空数据实时处理平台

## 📖 项目简介

**GeoStream Platform** 是一个基于 **Spring Boot 3** 的生产级时空数据实时处理平台，提供从消息消费、空间数据存储到实时推送的完整解决方案。

## 🎯 核心特性

| 特性 | 说明 |
|------|------|
| **Kafka 消费** | 高性能消息消费，支持批量/实时两种模式 |
| **PostGIS 存储** | 空间数据存储，支持几何计算与空间查询 |
| **双表设计** | latest 表存最新状态，history 表存完整轨迹 |
| **WebSocket 推送** | 实时订阅推送，支持按区域/设备过滤 |
| **REST API** | 完整的查询接口，支持空间范围查询 |
| **JWT 鉴权** | 无状态认证，接口安全控制 |

## 🏗️ 架构图

```
┌──────────┐    ┌──────────┐    ┌──────────┐    ┌──────────┐
│  Kafka   │───▶│ Consumer │───▶│ PostGIS  │───▶│ WebSocket│
│  Topic   │    │  Service │    │ 双表入库 │    │   Push   │
└──────────┘    └──────────┘    └──────────┘    └──────────┘
                                      │
                                      ▼
                               ┌──────────────┐
                               │  REST API    │
                               │  查询接口    │
                               └──────────────┘
```

## 🔧 技术栈

| 技术 | 版本 | 用途 |
|------|------|------|
| Spring Boot | 3.1.5 | 基础框架 |
| Kafka | 3.x | 消息队列 |
| PostGIS | 3.x | 空间数据库 |
| WebSocket | - | 实时推送 |
| JWT | 0.12.3 | 认证鉴权 |
| Redis | 7.x | 缓存（可选）|

## 📦 模块说明

| 模块 | 职责 |
|------|------|
| geostream-consumer | Kafka 消费与数据入库 |
| geostream-api | REST 查询接口 |
| geostream-ws | WebSocket 推送服务 |
| geostream-common | 公共模块（DTO、工具类）|

## 🚀 快速开始

```bash
# 1. 启动 PostGIS
docker run -d --name postgis -p 5432:5432 postgis/postgis

# 2. 启动 Kafka
docker run -d --name kafka -p 9092:9092 apache/kafka

# 3. 启动应用
mvn spring-boot:run
```

## 📊 数据流

```
设备上报 → Kafka → 消费解析 → 更新 latest 表 → 插入 history 表 → WebSocket 推送订阅端
```

## 🔗 相关文档

- [PostGIS 空间查询指南](docs/postgis.md)
- [Kafka 消费配置](docs/kafka.md)
- [WebSocket 订阅协议](docs/websocket.md)
- [API 接口文档](docs/api.md)

---

**一句话总结：Kafka → PostGIS → WebSocket 的完整时空数据实时处理链路。**
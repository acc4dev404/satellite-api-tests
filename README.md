# Satellite API Tests

Автотесты для API управления спутниковыми группировками.

## Требования

- Java 21+
- Maven 3.8+
- Docker 20.10+ (для запуска основного проекта)
- Запущенный основной проект (Server) на порту 8080

## Быстрый старт

### 1. Клонирование репозитория

```bash
git clone https://github.com/acc4dev404/satellite-api-tests
cd satellite-api-tests
```

### 2. Настройка конфигурации

Файл `config.properties` в корне проекта:

```properties
server.base.url=http://localhost:8080
server.api.path=/api
connection.timeout=5000
socket.timeout=60000
```

### 3. Запуск основного проекта

```bash
git clone https://github.com/acc4dev404/SatelliteApp11
cd ../SatelliteApp11
docker-compose up --build
# При первом запуске в конфиге Server установлен флаг app.demo.enabled
# При повторных запусках без пересборки флаг необходимо выключить
# Иначе будут ошибки при добавлении дубликатов данных

# Проверка, что сервер запустился
curl http://localhost:8080/actuator/health
# Ожидаемый ответ: {"status":"UP"}
```

### 4. Запуск тестов

```bash
mvn clean test
```

**Ожидаемый результат:**
```
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

![Отчет 5](assets/5.png "Отчет 5")

### 5. Генерация Allure отчета

```bash
# Генерация HTML отчета
mvn allure:report

# Открытие отчета в браузере
mvn allure:serve
```

После выполнения откроется браузер с Allure отчетом.

![Отчет 1](assets/1.png "Отчет 1")
![Отчет 2](assets/2.png "Отчет 2")
![Отчет 3](assets/3.png "Отчет 3")
![Отчет 4](assets/4.png "Отчет 4")



## Покрытие API

| № | Эндпоинт | Метод | Тест-класс |
|---|----------|-------|------------|
| 1 | `/actuator/health` | GET | `HealthCheckTest` |
| 2 | `/api/constellations` | POST | `ConstellationTest` |
| 3 | `/api/constellations/status` | GET | `ConstellationTest` |
| 4 | `/api/constellations/{name}/status` | GET | `ConstellationTest` |
| 5 | `/api/constellations/satellites` | POST | `SatelliteTest` |
| 6 | `/api/constellations/{cn}/satellites/{sn}` | DELETE | `SatelliteTest` |
| 7 | `/api/missions` | POST | `MissionTest` |
| 8 | `/api/missions/satellite` | POST | `MissionTest` |
| 9 | `/api/missions/full-cycle` | POST | `MissionTest` |
| 10 | `/api/overview` | GET | `OverviewTest` |


## Структура проекта

```
satellite-api-tests/
├── pom.xml                          # Maven конфигурация
├── README.md                        # Документация
├── config.properties                # Конфигурация (URL, таймауты)
└── src/
    ├── main/java/ru/bmstu/dto/      # DTO для API
    │   ├── AddSatelliteRequest.java
    │   ├── CommunicationSatelliteParam.java
    │   ├── ImagingSatelliteParam.java
    │   ├── SatelliteParam.java
    │   ├── SatelliteType.java
    │   ├── CreateConstellationRequest.java
    │   ├── MissionRequest.java
    │   ├── SingleSatelliteMissionRequest.java
    │   └── ConstellationStatusResponse.java
    └── test/java/ru/bmstu/tests/    # Тесты
        ├── BaseTest.java            # Базовый класс (настройки RestAssured)
        ├── ConfigReader.java        # Чтение конфигурации
        ├── HealthCheckTest.java     # Health check endpoint
        ├── ConstellationTest.java   # Тесты группировок
        ├── SatelliteTest.java       # Тесты спутников
        ├── MissionTest.java         # Тесты миссий
        └── OverviewTest.java        # Тесты сводки
```

## Описание тестов

### HealthCheckTest
- **Цель:** Проверка доступности сервера
- **Что проверяет:** Статус 200 и поле `status: UP`

### ConstellationTest
- **createConstellation:** Создание группировки с двумя спутниками
- **getAllConstellationsStatus:** Получение статуса всех группировок
- **getConstellationStatus:** Получение статуса конкретной группировки

### SatelliteTest
- **addSatellite:** Добавление нового спутника в группировку
- **removeSatellite:** Удаление спутника из группировки

### MissionTest
- **executeMission:** Выполнение миссии для группировки
- **executeSatelliteMission:** Выполнение миссии для конкретного спутника
- **fullMissionCycle:** Полный цикл миссии (создание → активация → миссия → статус)

### OverviewTest
- **getOverview:** Получение агрегированной сводки по системе

## Allure отчет

Allure отчет содержит следующую информацию:

| Параметр | Значение |
|----------|----------|
| **Всего тестов** | 10 |
| **Пройдено** | 10 (100%) |
| **Провалено** | 0 |
| **Сломано** | 0 |
| **Время выполнения** | ~5-10 секунд |

**Что включено в отчет:**
- Step-by-step логи выполнения
- Вложения (запросы и ответы REST API)
- Параметры тестов (имена группировок, спутников)
- Графики выполнения
- Классификация по Severity (BLOCKER, CRITICAL, NORMAL)


## Примечания

1. Все тесты используют **уникальные имена** группировок (через UUID)
2. Тесты независимы и не влияют друг на друга
3. Конфигурация вынесена в `config.properties`
4. Allure отчет включает все запросы и ответы
5. Тесты покрывают 100% API эндпоинтов
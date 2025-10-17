# Movie List App 🎬

Android приложение для просмотра списка фильмов, построенное с использованием современных технологий
Android.

## Технологии

- **Kotlin** - язык программирования
- **Jetpack Compose** - современный UI toolkit
- **Hilt** - dependency injection
- **Room** - локальная база данных
- **Retrofit** - сетевые запросы
- **MVVM** - архитектурный паттерн
- **Coroutines** - асинхронное программирование

## Требования

- Android Studio Giraffe или новее
- Java 21 (установлена ✅)
- Android SDK 34
- Минимальная версия Android: API 24 (Android 7.0)

## Как запустить приложение

### Через Android Studio (Рекомендуется)

1. Откройте Android Studio
2. Выберите "Open an existing project"
3. Найдите и откройте папку проекта `MovieList`
4. Дождитесь синхронизации Gradle
5. Подключите устройство Android или запустите эмулятор
6. Нажмите кнопку "Run" (зеленый треугольник) или используйте Shift+F10

### Через командную строку

```bash
# Windows
gradlew.bat assembleDebug

# Установка на устройство
gradlew.bat installDebug
```

## Исправленные проблемы

✅ **JAVA_HOME** - настроена Java 21  
✅ **API URL** - исправлен базовый URL для TMDB API  
✅ **Hilt версии** - синхронизированы версии в build.gradle.kts  
✅ **Зависимости** - обновлены до стабильных версий  
✅ **CompileSDK** - изменен с 36 на 34

## Структура проекта

```
app/
├── src/main/java/com/example/movielist/
│   ├── data/          # Слой данных (API, Database, Repository)
│   ├── domain/        # Бизнес-логика (Models, Repository interfaces)
│   ├── di/            # Dependency Injection модули
│   ├── ui/            # UI компоненты (Compose)
│   ├── util/          # Утилиты
│   ├── App.kt         # Application класс с Hilt
│   └── MainActivity.kt # Главная активность
```

## API

Приложение использует [The Movie Database (TMDB) API](https://api.themoviedb.org/3/) для получения
данных о фильмах.

## Статус

🟢 **Приложение готово к запуску!**

Основные компоненты настроены и готовы к работе. При первом запуске вы увидите экран с
подтверждением успешного запуска.
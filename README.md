# Лабораторная работа №19. Приложение "Моя Библиотека"

ФИО: Федотова В.С.

Группа: ИСП-232

Дата: 05.04.26

---

## Описание

«Моя Библиотека» - это простое Android‑приложение для просмотра каталога книг.
Оно позволяет ознакомиться со списком доступных книг, посмотреть их обложки и открыть детальную информацию о каждой книге.

## Функциональность

- Отображение списка книг с обложками и названиями
- Детальный экран каждой книги: автор, год издания, аннотация
- Навигация между главным экраном, экраном деталей, экраном настроек и экраном профиля пользователя
- Экран профиля пользователя (ФИО, телефон, email)
- Экран настроек

## Технологии

- Kotlin
- Jetpack Compose
- Navigation Component
- Material 3

## Скриншоты

![Главный экран](app/img/home_screen.png)

![Экран деталей книги](app/img/details_screen.png)

![Экран пользователя](app/img/profile_screen.png)

![Экран настроек](app/img/settings_screen.png)

![Кастомная иконка](app/img/custom_icon.png)

## Структура проекта

```
MyLibrary/
├── app
│   ├── src/main/java/com/fedotova/mylibrary/
│   │   ├── MainActivity.kt
│   │   ├── navigation/
│   │   │ ├── NavGraph.kt
│   │   │ └── Screen.kt
│   │   ├── ui_model/
│   │   │ ├── HomeScreen.kt
│   │   │ ├── DetailsScreen.kt
│   │   │ ├── ProfileScreen.kt
│   │   │ └── SettingsScreen.kt
│   │   ├── ui/theme/
│   │   │ ├── Color.kt
│   │   │ ├── Theme.kt
│   │   │ └── Type.kt
│   │   └── data/
│   │       └── Book.kt
│   └── res/
│       ├── drawable/ (обложки книг)
│       ├── mipmap/ (иконка приложения)
│       └── values/
├── README.md
└── img
```

## Как запустить

1. Клонируйте репозиторий: https://github.com/vfedotova418-png/Androidstudio_Lab19_Fedotova.git
2. Откройте проект в Android Studio
3. Дождитесь синхронизации Gradle
4. Подключите эмулятор Android или физическое устройство
5. Нажмите **Run ▶** (зелёный треугольник)
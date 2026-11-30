D1vine — Android-оболочка для вашего существующего chatbyd1vinee.html

В проект включён исходный HTML и Android WebView-оболочка. HTML находится в app/src/main/assets/index.html.

КАК ПОЛУЧИТЬ APK, ЕСЛИ ЕСТЬ ТОЛЬКО ТЕЛЕФОН (БЕЗ ПК)
Сборка выполняется бесплатно в GitHub Actions на облачном компьютере GitHub.

1. Скачайте ZIP проекта и распакуйте его в Downloads на телефоне.
2. Откройте github.com в браузере и войдите/создайте аккаунт.
3. Создайте новый публичный или приватный репозиторий, например d1vine-android. Не добавляйте README, .gitignore или лицензию при создании.
4. Для отправки папки проекта с Android установите Termux из F-Droid или официального GitHub Termux.
5. В Termux выполните:
   termux-setup-storage
   pkg update -y && pkg install git -y
   cd ~/storage/downloads/D1vineAndroid
   git init
   git add .
   git commit -m "Add D1vine Android project"
   git branch -M main
   git remote add origin https://github.com/ВАШ_ЛОГИН/d1vine-android.git
   git push -u origin main
6. При первом push GitHub запросит имя пользователя и пароль. В качестве пароля нужен Personal Access Token GitHub, а не пароль от аккаунта. Создайте токен на github.com/settings/tokens с доступом Contents: Read and write. Не отправляйте токен никому и не вставляйте его в чаты.
7. После push откройте репозиторий на GitHub → Actions → Build D1vine APK. Дождитесь зелёного статуса завершения.
8. Откройте завершённый запуск workflow, пролистайте вниз до Artifacts и скачайте D1vine-debug-apk. Распакуйте скачанный архив — внутри будет app-debug.apk.
9. Откройте APK на телефоне и разрешите установку из этого источника, если Android спросит.

Если команда git push попросит авторизацию, введите GitHub username и используйте Personal Access Token вместо пароля. Не публикуйте токен и удалите его после использования, если он больше не нужен.

ТЕХНИЧЕСКИЕ ПРИМЕЧАНИЯ
- Workflow собирает debug APK в облаке, поэтому Android Studio и ПК не нужны.
- Исходный HTML помещён в assets без переписывания интерфейса.
- Включены JavaScript, DOM Storage и доступ к интернету для Firebase/CDN.
- Это WebView-оболочка, не новая реализация чата.
- Push-уведомления Android не добавляются автоматически; для них нужна отдельная интеграция Firebase Cloud Messaging.
- Перед публикацией проверьте безопасность авторизации и хранения паролей в исходной веб-версии.


ОБНОВЛЕНИЕ: ИКОНКА И PUSH-УВЕДОМЛЕНИЯ

- Имя приложения: Divine Messenger.
- Новая иконка уже добавлена в Android mipmap-ресурсы.
- Добавлен Android-приёмник Firebase Cloud Messaging (FCM), канал уведомлений со звуком/высоким приоритетом и открытие чата по данным chatId/isGroup.

ВАЖНО: для реальной доставки уведомлений нужно подключить Android-приложение в том же Firebase-проекте, где работает HTML-мессенджер:
1. Firebase Console -> Project settings -> Your apps -> Add app -> Android.
2. Android package name укажи ТОЧНО: com.d1vine.chat
3. Скачай google-services.json и положи его в папку app/ рядом с app/build.gradle.
4. После этого запусти GitHub Actions Build D1vine APK.

FCM-сообщения должны отправляться с сервера (например, Firebase Cloud Functions), а не из HTML-клиента. Ожидаемые data-поля: title (имя отправителя), body (текст сообщения), chatId (ID собеседника или группы), isGroup (строка true/false). Для адресной доставки серверу также понадобится сохранять FCM-токены пользователей в базе и отправлять сообщение нужному токену. В текущем проекте приём уведомлений и открытие нужного чата подготовлены; серверная отправка и безопасная регистрация токена требуют настройки Firebase проекта.

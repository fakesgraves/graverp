# GraveRP

Плагин для Spigot/Paper 1.16.5. Отправляет игроку ресурспак при входе на сервер
и отслеживает, принял он его или отклонил. Через PlaceholderAPI можно выводить
разные символы/текст в зависимости от статуса ресурспака:

- `has_pack` — используется, если игрок ПРИНЯЛ ресурспак (кастомные глифы шрифта).
- `no_pack` — используется, если игрок ОТКЛОНИЛ ресурспак или произошла ошибка загрузки
  (обычный текст, указанный в конфиге).

## Сборка

Требуется установленный Maven и Java 8+.

```bash
mvn clean package
```

Готовый файл `GraveRP.jar` появится в папке `target/`.

> Зависимости `spigot-api` и `placeholderapi` подгружаются автоматически из
> публичных репозиториев, указанных в `pom.xml`. Для сборки нужен доступ в интернет.

## Сборка на GitHub Actions

В репозитории есть `.github/workflows/build.yml`. При каждом push/pull request
в ветку `main`/`master` GitHub автоматически соберёт плагин через Maven и
прикрепит `GraveRP.jar` как artifact к запуску workflow (вкладка **Actions**).

Если запушить тег вида `v1.0.0`, дополнительно создастся GitHub Release с
готовым `GraveRP.jar` во вложении. Запустить сборку вручную можно через
**Actions → Build → Run workflow** (`workflow_dispatch`).

## Установка

1. Положите `GraveRP.jar` и `PlaceholderAPI.jar` в папку `plugins/`.
2. Перезапустите сервер — создастся `plugins/GraveRP/config.yml`.
3. Укажите `resource_pack_url` (и при необходимости `resource_pack_hash`) в конфиге.
4. Настройте секции `placeholders` под свои нужды.
5. Используйте плейсхолдеры вида `%graverp_hrp%`, `%graverp_scoreboard_1%` и т.д.
   в скорбордах, чате, меню — где поддерживается PlaceholderAPI.

## Команды

- `/graverp` — краткая справка.
- `/graverp reload` — перезагрузить config.yml (право `graverp.admin`).
- `/graverp status [ник]` — посмотреть статус ресурспака игрока (право `graverp.admin`).

## Права

- `graverp.admin` — доступ к командам администрирования (по умолчанию: op).

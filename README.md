# KubLab · Основы Java

1. Установи [IntelliJ IDEA](https://www.jetbrains.com/idea/download/) и [Git](https://git-scm.com/downloads). В IntelliJ IDEA открой Project Structure → Project SDK и установи JDK 21 через Download JDK.
2. В уроке нажми «Скопировать ссылку для клонирования». В IntelliJ IDEA открой Git → Clone или Clone Repository и вставь адрес. Если хочешь отправлять изменения на GitHub, сначала сделай Fork и скопируй HTTPS-адрес своей копии. Уже клонировал старую структуру? Сохрани свои решения и открой свежий клон в отдельной папке. Перенеси своё решение в новый Main.java, сохранив строку package.
3. Открой корневой pom.xml как проект и импортируй Maven. Каждая папка урока — отдельный модуль, поэтому Main и TaskTests не конфликтуют.
4. Открой описание в README.md урока. Напиши решение в Main.java. Запусти его зелёной стрелкой у main. Для открытых проверок запусти TaskTests из той же папки. Оба файла лежат внутри src/main/java. Зелёная стрелка у main в TaskTests запускает проверку именно этого урока.
5. TaskTests автоматически отправит Main.java на проверку KubLab. Скопируй «Код зачёта» из консоли и вставь его в тот же урок. Форма поставит тире и переведёт буквы в верхний регистр. Код можно использовать один раз, в удобное время.

Локальные тесты показывают открытые примеры. Код выдаёт KubLab после серверной проверки. Ветки для отдельных уроков не нужны.

## Уроки

- [1. JDK и Hello World](lesson-01/README.md)
- [2. Переменные. Примитивные типы данных.](lesson-02/README.md)
- [3. Строки (String) в Java. Ссылочные типы данных.](lesson-03/README.md)
- [7. Ввод данных. Класс Scanner.](lesson-07/README.md)
- [6. Условный оператор if](lesson-06/README.md)
- [10. Оператор switch](lesson-10/README.md)
- [4. Цикл while](lesson-04/README.md)
- [8. Цикл do...while](lesson-08/README.md)
- [5. Цикл for](lesson-05/README.md)
- [9. Операторы break и continue](lesson-09/README.md)
- [11. Массивы в Java](lesson-11/README.md)
- [12. Цикл for each, Массивы строк](lesson-12/README.md)
- [13. Многомерные массивы](lesson-13/README.md)
- [Проект: Чек кофейни](project-101/README.md)

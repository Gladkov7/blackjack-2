# Blackjack — аттестация 3 (вариант 7)

Проект продолжает реализацию второй аттестации. Основная игра находится в
`ru.student.blackjack`; новые возможности вынесены в пакет
`ru.student.blackjack.attestation3`.

## Добавлено
- **JSON-сохранение:** `GameSnapshot` и `JsonGameStorage` сохраняют/загружают
  состояние с именем игрока, банкроллом, ставкой и картами.
- **Базовая стратегия:** `BasicStrategy` принимает решение HIT/STAND по руке
  игрока и открытой карте дилера.
- **Hi-Lo:** `HiLoCounter` ведёт running count, true count и предлагает
  учебный размер ставки от 1x до 5x.
- **Симуляция:** `BlackjackSimulator` поддерживает однопоточный и
  многопоточный прогон, включая 1 000 000 раздач. `SimulationResult`
  содержит победы, проигрыши, ничьи, blackjack, оценку house edge и скорость.
- **Тесты:** `Attestation3Test` содержит 35 тестовых методов.

## Требования
- Java 21
- Maven 3.9+
- Интернет при первой сборке Maven для загрузки Jackson и JUnit

## Проверка и запуск

```bash
mvn clean test
mvn exec:java -Dexec.mainClass="ru.student.blackjack.attestation3.console.Attestation3Demo"
```

Если Maven не находится в PATH на macOS:

```bash
~/Downloads/apache-maven-3.10.3/bin/mvn clean test
~/Downloads/apache-maven-3.10.3/bin/mvn exec:java -Dexec.mainClass="ru.student.blackjack.attestation3.console.Attestation3Demo"
```

Демонстрация создаёт `blackjack-save.json` в корне проекта и выполняет
многопоточную симуляцию 1 000 000 раундов.

## Методологическое примечание
Симулятор — статистическая модель для сравнения запусков, а не сертифицированный
расчёт казино. В текущей версии он использует фиксированное правило игрока
(добор до 17), шесть колод и переключатель soft 17 дилера. Это позволяет
сравнивать режимы воспроизводимо, но не моделирует все особенности реальных
казино, split, double, surrender и страховку. `BasicStrategy` предоставлен
отдельным компонентом и может быть подключён в следующем улучшении симулятора.

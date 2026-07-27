# Java Evolution to Java 26 - Full Speaker Script UA

Цей файл містить повний текст для розповіді по слайдах 1-21.

Презентація: `presentations/Java_Evolution_to_Java_26.pptx`

Формат:

- повна версія тексту для кожного слайду;
- коротша версія, якщо треба говорити швидше;
- live demo references там, де вони доречні.

## Slide 1 - Java evolution: from foundation to Java 26

Сьогодні я хочу поговорити не просто про Java 26 як про черговий реліз, а про те, як Java еволюціонувала до цього моменту.

Java існує вже багато років, і її часто сприймають як дуже стабільну, навіть консервативну платформу. Але це не означає, що вона не змінюється. Навпаки, Java постійно розвивається, просто робить це дуже обережно: через preview features, incubator APIs, регулярні релізи і LTS-версії.

Тому структура презентації буде така: спочатку коротко згадаємо, що таке Java як платформа і де вона використовується. Потім пройдемось по ключових версіях: від ранніх foundation-релізів до Java 8, Java 17, Java 21. І вже після цього зосередимось на Java 26: що вона додає, які ідеї продовжує і як це може впливати на розробку.

Головна думка всієї презентації така: Java сильна не тим, що вона змінюється дуже швидко, а тим, що вона змінюється передбачувано. І саме ця передбачувана еволюція робить її зручною для великих, довготривалих production-систем.

Коротша версія:

> Сьогодні я буду говорити про Java 26, але не як про ізольований реліз. Я хочу показати її як результат довгої еволюції Java: від стабільної JVM-платформи до сучасної мови з records, pattern matching, virtual threads, structured concurrency і новими runtime/API можливостями. Основна ідея проста: Java не змінюється хаотично. Вона рухається повільніше, ніж деякі інші мови, але дуже передбачувано, і саме це робить її сильною для production-розробки.

## Slide 2 - Java as a platform

Коли ми говоримо про Java, важливо розуміти, що Java - це не тільки мова програмування.

Java - це ціла платформа. У неї є сама мова, якою ми пишемо код. Є JVM - віртуальна машина, яка виконує bytecode і дає Java її portability, memory management, JIT compilation і runtime optimizations. Є JDK - набір інструментів для розробника: compiler, launcher, diagnostics tools, standard utilities. І є стандартна бібліотека, яка покриває багато базових задач: collections, concurrency, networking, security, I/O, date/time і так далі.

Але ще є ecosystem. І це, мабуть, одна з найсильніших сторін Java. Навколо Java існують Spring, Jakarta EE, Maven, Gradle, IntelliJ IDEA, monitoring tools, profilers, testing frameworks, libraries для майже будь-якої задачі.

Тому коли команда обирає Java, вона часто обирає не просто синтаксис мови. Вона обирає runtime, tooling, libraries, backward compatibility і величезну кількість production-досвіду, який накопичувався роками.

Головна думка цього слайду: Java - це не тільки language. Це language плюс runtime плюс tooling плюс ecosystem.

Коротша версія:

> Java - це не просто мова. Це платформа: language, JVM, JDK, standard library і великий ecosystem. Саме тому Java часто обирають не тільки через синтаксис, а через стабільний runtime, сильне tooling, mature libraries і довгу історію production-використання.

## Slide 3 - Where Java is used

Java найчастіше використовується там, де системи мають бути стабільними, довгоживучими і добре підтримуваними.

Перше велике застосування - це backend services. Дуже багато API, microservices, internal services і distributed systems написані на Java або JVM-стеку.

Друге - enterprise-системи. Це banking, insurance, telecom, ERP, CRM, internal business platforms. Тобто системи, які живуть роками, мають багато інтеграцій і не можуть просто переписуватись кожні кілька років.

Третє - cloud і data-напрями. Java часто використовується для stream processing, messaging, integration platforms, developer tools, build tools. Наприклад, багато інфраструктурних рішень в JVM ecosystem добре працюють у cloud-native середовищі.

І ще важливий момент: Java сильна в high reliability work. Там, де важливі monitoring, profiling, mature libraries, production diagnostics, backward compatibility і зрозумілий шлях оновлення.

Тобто Java не обов'язково є найкращим вибором для кожної задачі. Але вона дуже сильна там, де потрібна стабільна production-платформа для систем, які будуть жити довго.

Коротша версія:

> Java найчастіше використовується в backend, enterprise, fintech, distributed systems, cloud services і tooling. Її сила не в тому, що вона ідеальна для всього, а в тому, що вона дуже добре підходить для довгоживучих production-систем, де важливі стабільність, observability, ecosystem і підтримуваність.

## Slide 4 - Why teams choose Java

Ключова думка цього слайду така: команди обирають Java не тому, що кожну задачу треба писати саме на Java. Вони обирають Java через передбачуваність.

Java дуже сильна в довгостроковій розробці. Якщо система має жити 5, 10 або навіть більше років, важливо, щоб мова, runtime і tooling не змінювались хаотично. Java якраз дає відчуття стабільної платформи: старий код зазвичай продовжує працювати, tooling добре підтримується, ecosystem великий, а нові можливості додаються поступово.

Ще один важливий фактор - LTS-релізи. Команди можуть не оновлюватися на кожну нову версію, але можуть обрати стабільну точку: Java 8, 11, 17, 21. Це дуже зручно для enterprise і production-систем.

Тобто Java - це вибір не тільки про синтаксис. Це вибір про підтримуваність, compatibility, tooling, production reliability і зрозумілий шлях еволюції.

Фраза, яку варто прямо проговорити:

> Teams choose Java for predictable evolution, not because every problem needs Java.

Коротша версія:

> Команди обирають Java через predictable evolution. Не кожна задача потребує Java, але для великих production-систем важливо мати стабільний runtime, backward compatibility, mature tooling, LTS-релізи і великий ecosystem. Саме це робить Java сильним вибором для довгострокових систем.

## Slide 5 - How Java evolves

Щоб зрозуміти сучасну Java, важливо розуміти, як вона розвивається.

Сьогодні Java має регулярний six-month release cadence. Тобто нові версії виходять приблизно кожні шість місяців. Це дозволяє платформі рухатись поступово: фічі не треба чекати багато років, вони можуть з'являтися маленькими, контрольованими кроками.

Але при цьому не кожна версія стає основною для бізнесу. У реальних production-системах команди часто орієнтуються на LTS-релізи. Саме тому ми часто чуємо про Java 8, Java 11, Java 17 і Java 21. Це стабільні точки, на які компанії можуть планово оновлюватись.

Тобто модель така: регулярні релізи дають платформі швидкість розвитку, а LTS-релізи дають бізнесу стабільні опорні точки.

І це добре пояснює, чому Java може одночасно бути стабільною і сучасною. Вона не змінюється різко, але постійно рухається вперед.

Коротша версія:

> Java розвивається через регулярні six-month releases, але для бізнесу основними орієнтирами часто стають LTS-версії: Java 8, 11, 17, 21. Завдяки цьому платформа може рухатись постійно, але команди все одно мають стабільні точки для production adoption.

## Slide 6 - Preview and incubator features

Перед тим як перейти до конкретних версій Java, треба пояснити важливу річ: що таке preview і incubator features.

У Java нові можливості не завжди одразу стають final. Часто спочатку вони з'являються як preview або incubator.

Preview feature - це фіча мови або платформи, яка вже майже готова, але ще може змінитись. Її можна спробувати, але зазвичай треба явно увімкнути через `--enable-preview`. Це дозволяє розробникам і авторам бібліотек протестувати фічу, дати feedback, і тільки після цього вона може стати final.

Incubator feature - це ще більш експериментальний API або module. Зазвичай це означає: ідея перспективна, але API ще може серйозно змінюватися.

Головна думка тут така:

> Preview and incubator features invite feedback before long-term commitment.

Це дуже характерний Java-підхід. Платформа не хоче швидко зафіксувати невдалий дизайн на багато років. Тому спочатку дає community можливість спробувати фічу, подивитись на реальні use cases, а потім уже стабілізує API або синтаксис.

І саме тому в наших прикладах для Java 21, Java 22-25 і Java 26 частина коду запускається з `--enable-preview`.

Коротша версія:

> Preview features - це майже готові фічі, які ще можуть змінитися. Incubator features - це експериментальні API або модулі. Java використовує їх, щоб отримати feedback до того, як фіча стане довгостроковою частиною платформи. Тому preview/incubator - це не "нестабільність", а механізм обережної еволюції.

## Slide 7 - Java 1-7: the foundation era

Тепер почнемо історію версій. Перший великий період - це Java 1-7. Я б назвав його foundation era, тобто період, коли Java будувала фундамент платформи.

У Java 1.0 з'явилась базова ідея: мова, JVM, standard library і portability. Саме тоді сформувався основний promise Java - код компілюється в bytecode і виконується на JVM.

Далі Java 2, або Java 1.2, принесла дуже важливий елемент - Collections Framework. Сьогодні ми сприймаємо `List`, `Map`, `Set` як щось абсолютно базове, але це був дуже важливий крок для стандартної бібліотеки.

Java 5 була одним із найбільших ранніх релізів. Вона принесла generics, annotations, enums, enhanced for loop і concurrency utilities. Це дуже сильно вплинуло на те, як почали писати Java-код і як почали будуватись framework-и. Наприклад, annotations стали фундаментом для Spring, JPA, dependency injection і багатьох enterprise API.

Java 7 додала try-with-resources, diamond operator, NIO.2 і Fork/Join. Тут Java стала зручнішою для resource management, file APIs і parallel computation.

Головна думка цього слайду: до Java 8 платформа вже мала дуже сильний фундамент - collections, generics, annotations, concurrency utilities, tooling і JVM runtime. Java 8 не з'явилась на порожньому місці, вона будувалась поверх цього foundation.

Коротша версія:

> Java 1-7 - це foundation era. Java отримала JVM і standard library, Collections Framework, generics, annotations, enums, concurrency utilities, try-with-resources, NIO.2 і Fork/Join. До Java 8 платформа вже мала сильний фундамент, на якому потім з'явились lambdas, streams і modern Java стиль.

## Slide 8 - Java 8: functional style enters everyday Java

Java 8 - це один із найважливіших релізів в історії Java, тому що він реально змінив стиль повсякденного коду.

До Java 8 Java була дуже об'єктно-орієнтованою і часто досить verbose. Якщо ми хотіли передати якусь поведінку, наприклад callback або маленьке правило фільтрації, часто доводилось писати anonymous class. Це працювало, але було багато boilerplate.

Java 8 принесла lambdas і functional interfaces. Завдяки цьому ми можемо передавати поведінку коротко і прямо:

```java
name -> name.length() > 3
```

Але найбільше це стало помітно через Streams API. Замість ручного циклу, де ми самі створюємо список, перевіряємо умови, додаємо елементи, Java 8 дозволила писати pipeline:

```java
orders.stream()
    .filter(...)
    .map(...)
    .collect(...)
```

Це змістило стиль коду від "як саме пройти по колекції" до "який результат ми хочемо отримати".

Також Java 8 принесла `Optional`, новий Date/Time API, method references і default methods в інтерфейсах.

Головна думка: Java 8 не зробила Java повністю functional language, але додала функціональні можливості саме там, де вони практично корисні для everyday code.

Live demo:

- `src/java8/lambdas/LambdaAndFunctionalInterfacesDemo.java`
- `src/java8/streams/StreamsDemo.java`

Я б почав із lambda demo: anonymous class vs lambda. Потім перейшов би до streams demo і показав old manual iteration vs stream pipeline.

Коротша версія:

> Java 8 змінила стиль Java-коду. Lambdas дозволили передавати поведінку коротко, а Streams API дав декларативний pipeline для роботи з колекціями. Замість ручної ітерації ми описуємо, що хочемо отримати: filter, map, collect. Java залишилась object-oriented, але отримала дуже практичний functional style для everyday development.

## Slide 9 - Java 10/11: a modern post-Java-8 baseline

Після Java 8 наступним дуже важливим практичним baseline для багатьох команд стала Java 11.

Java 10 принесла `var` для local variables. Це не dynamic typing, і це дуже важливо підкреслити. Java все одно залишається statically typed language. Просто компілятор може вивести тип локальної змінної з правої частини.

Наприклад, якщо справа явно видно тип:

```java
var names = new ArrayList<String>();
```

то писати тип зліва ще раз не завжди потрібно. Але `var` треба використовувати обережно. Якщо тип неочевидний і важливий для розуміння домену, explicit type може бути кращим.

Java 11 важлива тим, що стала LTS після Java 8. Для багатьох команд це була перша реальна точка міграції з Java 8.

Ще одна дуже практична фіча Java 11 - стандартний `HttpClient`. До цього часто використовували third-party libraries або старий `HttpURLConnection`. Java 11 дала сучасний API прямо в JDK: sync і async requests, HTTP/2, `CompletableFuture`.

І це важливо для нашої історії Java 26, бо Java 26 додає HTTP/3 саме до цього `HttpClient`, а не створює новий окремий клієнт.

Live demo:

- `src/java10_11/var/VarDemo.java`
- `src/java10_11/httpclient/HttpClientDemo.java`

У `VarDemo` показати good і bad use cases. У `HttpClientDemo` показати стандартний JDK client, sync request і async request.

Коротша версія:

> Java 10 дала `var`, але це не dynamic typing, а local-variable type inference. Java 11 стала важливим LTS baseline після Java 8 і принесла стандартний modern HTTP Client у JDK. Це важливо, бо в Java 26 саме цей API розширюється підтримкою HTTP/3.

## Slide 10 - Java 14-17: cleaner data and safer control flow

Java 14-17 - це період, де modern Java стала дуже помітною в повсякденному коді.

Тут з'явилось кілька фіч, які сильно зменшили boilerplate і покращили domain modeling.

Перша - switch expressions. Раніше `switch` був statement: треба було створювати змінну, присвоювати їй значення в кожній гілці, не забути `break`, інакше можна отримати fall-through. Modern switch може бути expression:

```java
String label = switch (status) {
    case PAID -> "Paid order";
    case CANCELLED -> "Cancelled";
};
```

Це коротше, безпечніше і краще читається.

Друга велика фіча - records. До records для простого DTO треба було писати поля, constructor, getters, `equals`, `hashCode`, `toString`. Тепер можна написати:

```java
record UserDto(long id, String name) {}
```

І цим ми одразу говоримо: це immutable data carrier.

Третя фіча - sealed classes. Вони дозволяють описати closed domain: тобто явно сказати, які типи можуть наслідувати interface або class. Це дуже добре працює для result types, payment states, commands, domain events.

І ще одна важлива частина - pattern matching for `instanceof`. Замість перевірки типу і ручного cast:

```java
if (value instanceof String) {
    String text = (String) value;
}
```

можна писати:

```java
if (value instanceof String text) {
    System.out.println(text.length());
}
```

Головна думка: Java 17 LTS зробила modern Java реальною production baseline. Код став менш verbose, але залишився strongly typed і читабельним.

Live demo:

- `src/java14_17/records/RecordsDemo.java`
- `src/java14_17/sealed/SealedClassesDemo.java`
- `src/java14_17/patternmatching/PatternMatchingInstanceofDemo.java`

Коротша версія:

> Java 14-17 зробила Java менш verbose і сильнішою для domain modeling. Switch expressions прибрали старий fall-through стиль, records дали короткий спосіб описувати immutable data carriers, sealed classes дозволили моделювати closed domains, а pattern matching for instanceof прибрав ручний cast. Java 17 LTS стала точкою, де modern Java стала реальною production baseline.

## Slide 11 - Java 19-21: concurrency and patterns mature

Java 19-21 - це період, де Java дуже сильно просунулась у двох напрямах: concurrency і pattern matching.

Найважливіша фіча тут - virtual threads, які стали final у Java 21.

До virtual threads у Java була класична проблема: platform threads досить дорогі. Якщо ми хочемо обробляти багато одночасних I/O-bound задач - HTTP calls, database queries, calls to external services - ми або обмежуємось thread pool-ами, або йдемо в reactive/non-blocking style.

Reactive підхід може добре масштабуватись, але часто ускладнює код: callbacks, chains, інший debugging model.

Virtual threads дають інший шлях:

> Virtual threads make blocking code scalable again.

Тобто ми можемо писати простіший blocking-style код, але запускати багато concurrent tasks дешевше. Це особливо корисно для I/O-bound workloads. Важливо підкреслити: virtual threads не роблять CPU-bound алгоритми магічно швидшими. Вони допомагають саме тоді, коли задача багато чекає.

У Java 21 також дозріває pattern matching story:

- pattern matching for `switch`;
- record patterns;
- sequenced collections.

Pattern matching for switch добре працює з sealed classes і records. Ми можемо описати всі варіанти доменної моделі і дозволити компілятору перевіряти, що ми нічого не забули.

Live demo:

- `src/java19_21/virtualthreads/VirtualThreadsDemo.java`
- `src/java19_21/patternswitch/PatternMatchingSwitchDemo.java`

У virtual threads demo важливо показати контраст: fixed platform thread pool займає значно більше часу, а virtual thread per task executor швидше справляється з великою кількістю simulated blocking tasks.

Коротша версія:

> Java 21 LTS дуже важлива через virtual threads. Вони дозволяють писати простіший blocking-style код і масштабувати багато I/O-bound задач без переходу в складний reactive style. Але це не прискорення CPU-bound коду. Паралельно Java 21 доводить pattern matching до зрілішого стану: pattern switch, record patterns і краща робота з sealed domains.

## Slide 12 - Java 22-25: refinement before Java 26

Java 22-25 я б назвав refinement period. Тут немає одного такого величезного переломного моменту, як Java 8 зі streams або Java 21 з virtual threads. Але в цих версіях Java продовжує полірувати кілька важливих напрямів.

Перший напрям - простіший entry point для маленьких програм. Compact source files і instance main methods роблять Java менш verbose для навчання, документації, маленьких demo і scripts. Це не означає, що enterprise-проєкти раптом перестануть мати класи, пакети і структуру. Але для першої програми або маленького прикладу ceremony стає менше.

Другий напрям - readability. Unnamed variables and patterns дозволяють використовувати `_`, коли значення потрібне синтаксично, але ми його навмисно не використовуємо. Це дрібниця, але вона добре показує intent.

Третій напрям - server-side context propagation. Scoped values можна сприймати як більш structured alternative до частини `ThreadLocal` use cases. Наприклад, request id, user id, tenant id, tracing context. Значення прив'язане до scope і не потребує ручного `set` / `remove`.

Четвертий напрям - низькорівнева платформа. Foreign Function & Memory API дає стандартний спосіб працювати з native/off-heap memory і native interop.

П'ятий напрям - продовження Streams story. Stream Gatherers дозволяють робити custom intermediate operations, наприклад fixed windows, sliding windows, running totals.

Live demo:

- `src/java22_25/scopedvalues/ScopedValuesDemo.java`
- `src/java22_25/streamgatherers/StreamGatherersDemo.java`
- optionally `src/java22_25/compactsource/CompactSourceDemo.java`

Головна думка: Java 22-25 не замінює Java 21 story. Вона її доповнює і готує платформу до Java 26.

Коротша версія:

> Java 22-25 - це refinement period. Java зменшує ceremony для маленьких програм, додає unnamed variables для кращого intent, scoped values для безпечнішого context propagation, Foreign Memory API для native/off-heap роботи і Stream Gatherers як продовження Java 8 Streams. Це міст між Java 21 LTS і Java 26.

## Slide 13 - Java 26 overview

Тепер ми підходимо до Java 26.

Java 26 має GA дату 17 березня 2026 року. І якщо подивитись на набір фіч, то видно, що це не один великий синтаксичний реліз, а радше продовження кількох довгих напрямів розвитку Java.

Я б розділив Java 26 на кілька тем.

Перша тема - integrity. Це JEP 500: Prepare to Make Final Mean Final. Ідея в тому, що якщо поле оголошене як `final`, то JVM, libraries і розробники мають право цьому довіряти. Java 26 починає рух до обмеження deep reflection mutation of final fields.

Друга тема - concurrency. Це Structured Concurrency, JEP 525. Ми вже бачили virtual threads у Java 21. Structured concurrency продовжує цю історію: пов'язані concurrent tasks мають жити як один керований scope.

Третя тема - pattern matching. JEP 530 розширює pattern matching у напрямку primitive types, `instanceof` і `switch`. Це логічне продовження того, що почалось із pattern matching for `instanceof`, records, sealed classes і pattern switch.

Четверта тема - platform APIs. Тут HTTP/3 для стандартного HTTP Client, Lazy Constants, PEM API, Vector API.

І п'ята тема - runtime/performance. Це AOT Object Caching і G1 GC improvements. Тобто Java 26 працює не тільки з мовою, а й із startup, GC, runtime поведінкою.

У цій презентації ми не будемо однаково глибоко розбирати всі JEP-и. Ми сфокусуємось на п'яти demo-friendly фічах:

- Final Means Final;
- Structured Concurrency;
- Primitive Patterns;
- HTTP/3 Client;
- Lazy Constants.

Коротша версія:

> Java 26 виходить 17 березня 2026 року і продовжує кілька напрямів modern Java: integrity, concurrency, pattern matching, platform APIs і runtime performance. Для live demo ми сфокусуємось на п'яти речах: Final Means Final, Structured Concurrency, Primitive Patterns, HTTP/3 і Lazy Constants.

## Slide 14 - JEP 500: Final means final

Почнемо Java 26 deep dive з JEP 500: Prepare to Make Final Mean Final.

Ідея тут дуже проста: якщо поле оголошене як `final`, то ми як розробники очікуємо, що після конструктора воно більше не зміниться.

Наприклад:

```java
final class User {
    private final String name;

    User(String name) {
        this.name = name;
    }
}
```

Коли ми бачимо такий код, ми думаємо: `name` встановлюється один раз у constructor, і далі об'єкт має стабільний стан.

Але історично в Java це було не зовсім так. Через deep reflection можна було отримати доступ до private final field і змінити його:

```java
User user = new User("Ada Lovelace");

Field field = User.class.getDeclaredField("name");
field.setAccessible(true);

field.set(user, "Grace Hopper");
```

Тобто поле виглядає як `final`, але фактично сторонній код може його змінити.

І це проблема з кількох причин.

По-перше, це ламає reasoning. Якщо ми бачимо `final`, ми хочемо довіряти, що значення стабільне.

По-друге, це проблема для immutable objects. Об'єкт може виглядати immutable, але через reflection його стан змінюється.

По-третє, це заважає JVM optimization. JVM могла б більше оптимізувати код, якби могла повністю довіряти final fields.

У Java 26 це ще не блокується повністю за замовчуванням. Але Java 26 починає видавати warning, якщо код мутує final field через reflection:

```text
WARNING: Final field name ... has been mutated reflectively
WARNING: Mutating final fields will be blocked in a future release
```

Тобто Java 26 каже: "Зараз я ще дозволяю це, але така поведінка в майбутньому буде обмежена".

Можна запустити код у strict mode:

```bash
--illegal-final-field-mutation=deny
```

І тоді така мутація вже буде rejected:

```text
IllegalAccessException
```

### Що це означає для frameworks

Ця зміна найбільше стосується не звичайного application code, а бібліотек і фреймворків, які використовують reflection.

Наприклад, історично деякі frameworks могли через reflection:

- сетити private fields;
- створювати об'єкти без звичайного constructor flow;
- заповнювати final fields під час deserialization;
- робити mocking або test injection;
- клонувати/відновлювати об'єкти.

Але Java рухається в напрямку integrity by default. Тому фреймворкам доведеться підлаштовуватись.

Перший варіант - перейти на constructor-based initialization. Замість того щоб створити пустий об'єкт і потім через reflection заповнити final fields, framework має викликати constructor:

```java
final class User {
    private final String name;
    private final String email;

    User(String name, String email) {
        this.name = name;
        this.email = email;
    }
}
```

Це особливо актуально для dependency injection. Більшість сучасних DI frameworks і так рекомендують constructor injection:

```java
class OrderService {
    private final PaymentClient paymentClient;

    OrderService(PaymentClient paymentClient) {
        this.paymentClient = paymentClient;
    }
}
```

Замість field injection:

```java
class OrderService {
    @Inject
    private final PaymentClient paymentClient; // problematic
}
```

Другий варіант - не мутувати final fields, а використовувати supported APIs для створення об'єктів. Наприклад, serializers/deserializers можуть краще працювати з canonical constructors у records, normal constructors, builder pattern, factory methods або спеціальними serialization APIs, які Java може дозволити для narrow use case.

Третій варіант - просити користувача явно дозволити final field mutation, якщо framework поки не може без цього працювати.

Для classpath code:

```bash
--enable-final-field-mutation=ALL-UNNAMED
```

Для module path можна дозволити конкретні modules:

```bash
--enable-final-field-mutation=my.framework.module
```

Але важливо: таке рішення має приймати application developer або deployer, а не library сама за себе. Тобто фреймворк не має тихо обходити це. Він має документувати: якщо ви використовуєте такий режим, додайте такий JVM flag.

Четвертий варіант - діагностика. Якщо в application є warning-и, можна запустити з:

```bash
--illegal-final-field-mutation=debug
```

Тоді буде warning зі stack trace, і можна побачити, який саме framework або library мутує final fields. Також JDK Flight Recorder може показувати event `jdk.FinalFieldMutation`, що допомагає знайти джерело проблеми.

Тобто коротко: Java 26 не ламає ecosystem одразу. Вона дає перехідний період. Але сигнал дуже чіткий: libraries і frameworks мають поступово відмовлятися від deep reflection mutation of final fields.

Live demo:

- `src/java26/finalfields/FinalMeansFinalDemo.java`

Головний меседж:

> Java wants final fields to mean what developers already think they mean.

Коротша версія:

> JEP 500 - це про integrity. Якщо поле `final`, Java хоче, щоб йому можна було довіряти. Історично reflection могла змінювати final fields, але Java 26 починає попереджати про такі мутації і дозволяє заборонити їх через `--illegal-final-field-mutation=deny`. Фреймворкам доведеться менше покладатися на mutation через reflection, переходити на constructors, records, builders або явно документувати JVM flags для legacy-сценаріїв.

## Slide 15 - JEP 525: Structured concurrency

Після Final Means Final переходимо до іншого великого напряму Java 26 - concurrency.

Це JEP 525: Structured Concurrency. У Java 26 це все ще preview API, але це вже sixth preview, тобто фіча проходить довгий процес шліфування.

Головна ідея structured concurrency така:

> Related concurrent tasks should be treated as one unit of work.

Тобто якщо в нас є кілька задач, які разом потрібні для одного запиту або однієї операції, вони не мають жити хаотично окремо. Вони мають мати спільний lifecycle.

Наприклад, у backend ми часто маємо такий сценарій: приходить request, і нам треба паралельно отримати кілька частин даних:

```java
fetchUserName(42);
fetchAccountStatus(42);
fetchRecommendation(42);
```

Без structured concurrency ми могли б зробити це через `CompletableFuture`, executor service або вручну керувати threads/futures:

```java
CompletableFuture<String> user =
        CompletableFuture.supplyAsync(() -> fetchUserName(42));

CompletableFuture<String> status =
        CompletableFuture.supplyAsync(() -> fetchAccountStatus(42));

CompletableFuture<String> recommendation =
        CompletableFuture.supplyAsync(() -> fetchRecommendation(42));
```

Це працює, але з часом з'являються проблеми:

- де саме ми чекаємо всі задачі?
- що робити, якщо одна задача впала?
- чи треба скасовувати інші задачі?
- чи точно всі tasks завершились?
- як це виглядає в debugging/thread dump?
- чи не залишилась якась background task жити після request?

Structured concurrency намагається зробити це більш контрольовано.

У Java 26 це виглядає так:

```java
try (var scope = StructuredTaskScope.open(
        Joiner.<String>allSuccessfulOrThrow())) {

    scope.fork(() -> fetchUserName(42));
    scope.fork(() -> fetchAccountStatus(42));
    scope.fork(() -> fetchRecommendation(42));

    List<String> results = scope.join();

    results.forEach(System.out::println);
}
```

Тут є кілька важливих речей.

Перше: ми відкриваємо scope через `StructuredTaskScope.open(...)`. Це означає, що всі subtasks живуть всередині цього scope. Коли scope закривається, ми не залишаємо висячі задачі десь у background.

Друге: ми запускаємо задачі через `fork`. Це означає: ця задача є child task поточного scope.

Третє: ми чекаємо результат через `join`.

І тут є важлива зміна саме Java 26: `Joiner.allSuccessfulOrThrow()` тепер повертає `List<T>`, якщо всі subtasks завершились успішно.

Якщо все добре, ми отримуємо список:

```text
user 42: Ada
user 42: active
user 42: try Java 26 previews carefully
```

Але найцікавіше - failure path. У нашому demo є варіант, де recommendation service падає:

```java
if (fail) {
    throw new IllegalStateException(
            "recommendation service is unavailable");
}
```

І тоді весь scope fail-иться контрольовано:

```java
catch (StructuredTaskScope.FailedException e) {
    System.out.println("The whole operation failed");
    System.out.println("Cause: " + e.getCause());
}
```

Це дуже важливо. Ми не отримуємо ситуацію, де одна задача впала, друга ще працює, третя вже щось записала, а parent code не дуже розуміє, що відбувається.

Structured concurrency дає нам модель: якщо operation складається з кількох concurrent subtasks, то success або failure цієї operation теж має бути structured.

### Як це пов'язано з virtual threads

У Java 21 virtual threads зробили blocking-style concurrency набагато дешевшою. Тобто стало нормально створювати багато lightweight threads для I/O-bound задач.

Але virtual threads відповідають на питання: як дешево запускати багато concurrent tasks?

Structured concurrency відповідає на інше питання: як правильно організувати lifecycle цих tasks?

Virtual threads - це execution model. Structured concurrency - це programming model.

### Як це може вплинути на frameworks і backend code

У backend frameworks це дуже цікава тема. Наприклад, у web request handling часто є fan-out/fan-in сценарій:

- прийшов HTTP request;
- треба паралельно сходити в user service;
- account service;
- recommendation service;
- feature flags;
- pricing service;
- permissions service.

Сьогодні це часто роблять через `CompletableFuture`, reactive chains, custom executor services або framework-specific abstractions.

Structured concurrency потенційно дає стандартний JDK API для таких сценаріїв:

```java
try (var scope = StructuredTaskScope.open(
        Joiner.<ResponsePart>allSuccessfulOrThrow())) {

    scope.fork(() -> loadUser());
    scope.fork(() -> loadPermissions());
    scope.fork(() -> loadOrders());

    List<ResponsePart> parts = scope.join();

    return buildResponse(parts);
}
```

Для frameworks це означає:

- кращий lifecycle management;
- краще cancellation behavior;
- кращу observability;
- менше custom concurrency infrastructure.

Але у Java 26 це все ще preview API. Тому frameworks скоріше будуть експериментувати, робити optional integrations, чекати стабілізації API і дивитись, як це працює разом із virtual threads і scoped values.

### Як це порівняти з CompletableFuture

`CompletableFuture` добре підходить для composition of async computations.

Але structured concurrency краще читається там, де ми хочемо сказати: ось scope однієї операції, ось її child tasks, parent чекає їх, і якщо scope завершився, child tasks теж завершені.

Тобто structured concurrency робить concurrency ближчою до звичайної structured programming.

Ми ж не хочемо, щоб локальна змінна жила після виходу з методу. Так само ми не хочемо, щоб child task жила після завершення parent operation.

Live demo:

- `src/java26/structuredconcurrency/StructuredConcurrencyDemo.java`

Головний меседж:

> Structured concurrency turns scattered concurrent tasks into one controlled unit of work.

Коротша версія:

> Structured concurrency робить пов'язані concurrent tasks частиною однієї операції. Ми відкриваємо scope, запускаємо child tasks через `fork`, чекаємо через `join`, і success/failure обробляється централізовано. Virtual threads відповідають на питання, як дешево запускати багато задач, а structured concurrency - як правильно керувати їх lifecycle.

## Slide 16 - JEP 530: Primitive patterns

На цьому слайді ми говоримо про JEP 530: Primitive Types in Patterns, instanceof, and switch.

Щоб зрозуміти цю фічу, треба згадати попередні кроки.

Спочатку Java додала pattern matching для `instanceof`:

```java
if (value instanceof String text) {
    System.out.println(text.length());
}
```

Потім pattern matching з'явився у `switch`:

```java
return switch (value) {
    case String text -> text.toUpperCase();
    case Integer number -> number * 2;
    default -> value.toString();
};
```

Потім з'явились record patterns, де можна не тільки перевірити тип, а й одразу розпакувати дані.

Java 26 продовжує цю лінію і робить pattern matching більш повним: тепер він краще працює з primitive values.

У нашому demo є приклад, де ми беремо `double` і класифікуємо його через `switch`:

```java
return switch (value) {
    case double d when Double.isNaN(d) -> "not a number";
    case int i when i < 0 -> "negative whole number: " + i;
    case int i -> "whole number that fits in int: " + i;
    case long l -> "whole number that needs long: " + l;
    case double d -> "fractional value: " + d;
};
```

Ідея тут така: якщо `double` фактично є цілим числом і вміщується в `int`, ми можемо обробити його як `int`. Якщо число ціле, але занадто велике для `int`, воно може піти в `long`. Якщо це fractional value, воно залишається `double`.

Наприклад output:

```text
42.0 -> whole number that fits in int: 42
42.5 -> fractional value: 42.5
1.0E12 -> whole number that needs long: 1000000000000
NaN -> not a number
```

Головна думка:

> Pattern matching стає більш універсальним і поступово охоплює не тільки object/record/sealed hierarchies, але й primitive values.

Live demo:

- `src/java26/primitivepatterns/PrimitivePatternsDemo.java`

Тут можна просто запустити demo і сказати: це не фіча, яка змінить весь код завтра. Але вона показує напрям Java: pattern matching стає більш послідовною частиною мови.

Коротша версія:

> JEP 530 продовжує pattern matching story. Java вже навчилась pattern matching для `instanceof`, `switch`, records і sealed classes. У Java 26 ця модель розширюється на primitive values. У demo ми класифікуємо `double`: якщо він точно вміщується в `int`, обробляємо як `int`; якщо потребує `long`, як `long`; якщо має fractional part - як `double`. Це робить pattern matching більш повним і послідовним.

## Slide 17 - JEP 517: HTTP/3 for HttpClient

На цьому слайді говоримо про JEP 517: HTTP/3 for the HTTP Client API.

Тут важливо згадати Java 11. У Java 11 з'явився стандартний `HttpClient` у JDK:

```java
HttpClient client = HttpClient.newHttpClient();
```

До цього часто використовували сторонні бібліотеки або старий `HttpURLConnection`. Java 11 дала сучасний стандартний API для HTTP-запитів.

Java 26 продовжує цю історію: вона додає HTTP/3 support до того самого `HttpClient`.

Тобто нам не треба вчити новий API. Ми просто можемо явно сказати, що хочемо HTTP/3:

```java
HttpClient client = HttpClient.newBuilder()
        .version(HttpClient.Version.HTTP_3)
        .build();
```

І для request також можна вказати preferred version:

```java
HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create("https://example.com/"))
        .version(HttpClient.Version.HTTP_3)
        .GET()
        .build();
```

Важливий момент: HTTP/3 - це opt-in. Тобто Java 26 не робить HTTP/3 default автоматично для всіх запитів.

І ще важливо: реальний request залежить від server support. Якщо server або network path не підтримує HTTP/3, client може домовитись про іншу версію, наприклад HTTP/2 або HTTP/1.1.

Тому в нашому demo ми не робимо реальний network request. Ми показуємо сам API shape:

- `src/java26/http3/Http3ClientDemo.java`

Що показати:

- default client має preferred version `HTTP_2`;
- HTTP/3 client створюється через builder;
- request також має preferred version `HTTP_3`;
- це evolution існуючого Java 11 HTTP Client.

Головний меседж:

> Java 11 gave us a standard HTTP Client. Java 26 evolves the same API with HTTP/3 support.

Коротша версія:

> JEP 517 додає HTTP/3 до стандартного `HttpClient`, який з'явився в Java 11. Це opt-in: ми явно вказуємо `HttpClient.Version.HTTP_3`. Реальний protocol negotiation залежить від server support, але важливо, що Java розвиває існуючий API, а не вводить новий окремий клієнт.

## Slide 18 - JEP 526: Lazy constants

На цьому слайді говоримо про JEP 526: Lazy Constants.

Ідея тут дуже практична: іноді нам треба створити значення не одразу при старті класу або application, а тільки тоді, коли воно реально знадобиться.

Наприклад:

- конфіг;
- metadata;
- expensive lookup;
- service descriptor;
- computed object;
- ресурс, який може взагалі не знадобитись під час роботи application.

До цього в Java часто писали lazy initialization вручну.

Наприклад, умовно:

```java
private static Config config;

static Config config() {
    if (config == null) {
        config = loadConfig();
    }
    return config;
}
```

Але це швидко ускладнюється. Якщо є concurrency, треба думати про synchronization, volatile, double-checked locking, visibility, race conditions.

Java 26 додає `LazyConstant`, який робить цю ідею явною:

```java
static final LazyConstant<Config> CONFIG =
        LazyConstant.of(() -> loadConfig());
```

Тепер значення створюється тільки при першому зверненні:

```java
Config config = CONFIG.get();
```

І можна перевірити, чи воно вже було ініціалізоване:

```java
CONFIG.isInitialized();
```

У нашому demo це добре видно:

- `src/java26/lazyconstants/LazyConstantsDemo.java`

Там є counter:

```java
private static final AtomicInteger INITIALIZATION_COUNT =
        new AtomicInteger();
```

І supplier:

```java
private static final LazyConstant<ServiceConfig> CONFIG =
        LazyConstant.of(() -> {
            int count = INITIALIZATION_COUNT.incrementAndGet();
            System.out.println("Initializing config, count=" + count);
            return new ServiceConfig(...);
        });
```

Коли ми перший раз викликаємо:

```java
CONFIG.get();
```

supplier запускається, і ми бачимо:

```text
Initializing config, count=1
```

Коли викликаємо `CONFIG.get()` вдруге, supplier вже не запускається. Ми отримуємо той самий object, а initialization count залишається `1`.

Головна думка:

> LazyConstant робить lazy initialization явною, контрольованою і читабельною.

Це не означає, що тепер весь код треба писати через `LazyConstant`. Але там, де ми реально хочемо lazy constant value, це краще, ніж hand-written nullable field або складний double-checked locking.

Коротша версія:

> JEP 526 додає `LazyConstant`: стандартний спосіб створити значення тільки при першому використанні. Supplier виконується at most once, можна перевірити `isInitialized()`, і код явно показує, що це lazy value. Це замінює багато ручного boilerplate з nullable fields, synchronization або double-checked locking.

## Slide 19 - Other Java 26 directions

На цьому слайді я коротко згадаю інші напрями Java 26, які ми не демимо вживу, але вони теж важливі.

Перше - AOT Object Caching with Any GC, JEP 516.

Це runtime/startup напрям. Ідея в тому, щоб покращити startup і warmup, використовуючи ahead-of-time cache. В Java 26 ця можливість розширюється так, щоб працювати з будь-яким GC, включно з low-latency collectors. Це не та фіча, яку легко красиво показати в одному `main`, але вона важлива для сервісів, де startup time і warmup мають значення.

Друге - G1 GC throughput improvements, JEP 522.

Це теж не language feature. Це внутрішня runtime optimization. Java продовжує покращувати JVM не тільки через новий синтаксис, а й через GC, synchronization, memory management. Для більшості розробників це може означати "просто краще працює", без змін у коді.

Третє - PEM Encodings of Cryptographic Objects, JEP 524.

PEM - це формат, який часто зустрічається в TLS, certificates, private/public keys, security tooling. Java 26 покращує стандартну підтримку роботи з такими encoded cryptographic objects. Це важливо для security/API ergonomics: менше custom parsing, менше стороннього glue code.

Четверте - Vector API, JEP 529.

Vector API - це incubator API для SIMD/vector computations. Це не everyday backend фіча, але вона важлива для performance-heavy задач: числові обчислення, data processing, machine learning libraries, codecs, crypto-like workloads.

П'яте - Remove the Applet API, JEP 504.

Це історичний момент. Applets давно не є актуальною частиною Java ecosystem, і Java 26 остаточно прибирає цей legacy API. Це показує, що платформа не тільки додає нове, а й поступово прибирає застаріле.

Головний меседж цього слайду:

> Java evolves at several layers: language, APIs, runtime, security, performance, and cleanup of legacy surface.

Тобто Java 26 - це не тільки фічі, які ми бачимо в коді. Частина роботи відбувається нижче: у JVM, GC, startup, networking, security APIs.

Коротша версія:

> На цьому слайді важливо сказати, що Java 26 розвивається не тільки на рівні синтаксису. AOT Object Caching і G1 improvements працюють на runtime/performance рівні. PEM покращує security APIs. Vector API продовжує performance-heavy напрям. А видалення Applet API показує, що Java також прибирає obsolete legacy. Java еволюціонує на кількох шарах одночасно.

## Slide 20 - The story across the versions

На цьому слайді ми збираємо всю історію в одну лінію.

Якщо подивитись на Java не як на набір окремих релізів, а як на поступову еволюцію, то видно кілька великих етапів.

Java 8 змінила стиль повсякденного коду.

Lambdas і Streams дали можливість писати більш декларативно: не тільки "як пройти по колекції", а "який результат ми хочемо отримати". Це був великий shift у developer experience.

Java 17 зробила modern Java більш зрілою для production.

Records, sealed classes, switch expressions і pattern matching for `instanceof` дали менше boilerplate і кращий domain modeling. Java стала краще описувати дані і стани системи.

Java 21 змінила concurrency story.

Virtual threads дозволили повернутись до простішого blocking-style коду для I/O-bound задач, але з набагато кращою scalability. Паралельно pattern matching став зрілішим через pattern switch і record patterns.

Java 26 продовжує ці лінії.

Final fields - це integrity. Structured concurrency - це кращий lifecycle для concurrent tasks. Primitive patterns - це продовження pattern matching. HTTP/3 - це розвиток стандартного HTTP Client. Lazy Constants - це кращий API для lazy initialization.

Тобто Java 26 не виглядає як випадковий набір фіч. Вона логічно продовжує те, що Java робила останні кілька років.

Головна думка:

> Java evolves step by step, but those steps accumulate into a very different developer experience.

Коротша версія:

> Java 8 змінила стиль коду через lambdas і streams. Java 17 зробила modern data modeling production-ready через records, sealed classes і pattern matching. Java 21 змінила concurrency через virtual threads. Java 26 продовжує ці напрями: integrity, structured concurrency, primitive patterns, HTTP/3 і lazy initialization. Це не random feature list, а послідовна еволюція платформи.

## Slide 21 - Conclusion

І фінальна думка презентації така:

> Java's strength is not that it changes fast. Its strength is that it changes carefully.

Java не завжди першою додає нові ідеї. Часто інші мови або платформи експериментують швидше. Але Java має іншу перевагу: коли фіча стає частиною платформи, вона зазвичай приходить із compatibility story, tooling support, runtime thinking і довгостроковим планом підтримки.

Ми це бачили протягом усієї історії:

Java 8 додала lambdas і streams, але зробила це так, щоб воно інтегрувалось із існуючими collections і interfaces.

Java 17 додала records, sealed classes і pattern matching, але залишила Java strongly typed і читабельною.

Java 21 додала virtual threads, але не змусила всіх переписувати код у reactive style. Навпаки, вона дала спосіб масштабувати простіший blocking-style код.

Java 26 продовжує цю філософію. Вона не ламає платформу, а поступово рухає її вперед:

- final fields стають більш trustworthy;
- concurrency отримує кращу структуру;
- pattern matching стає повнішим;
- стандартний HTTP Client отримує HTTP/3;
- lazy initialization отримує зрозумілий API.

Тому Java 26 - це не просто "ще один реліз". Це частина довгої історії, де Java намагається залишатися стабільною платформою, але при цьому поступово ставати сучаснішою.

Фінально можна сказати так:

> Java evolves carefully, and that careful evolution is exactly why many teams still trust it for long-lived production systems.

Коротша версія:

> Java не змінюється найшвидше, але змінюється обережно. Саме це її сила. Java 8, 17, 21 і 26 показують одну лінію: менше boilerplate, кращий domain modeling, масштабованіша concurrency, сильніша platform integrity і сучасніші APIs. Java 26 - це не random набір фіч, а продовження передбачуваної еволюції платформи.

## Useful live demo commands

Java 26 compile:

```bash
jenv exec javac --release 26 --enable-preview -d /tmp/java26-demo-classes $(find src/java26 -name '*.java')
```

Run structured concurrency:

```bash
jenv exec java --enable-preview -cp /tmp/java26-demo-classes java26.structuredconcurrency.StructuredConcurrencyDemo
```

Run final fields in strict mode:

```bash
jenv exec java --enable-preview --illegal-final-field-mutation=deny -cp /tmp/java26-demo-classes java26.finalfields.FinalMeansFinalDemo
```

Run compact source demo:

```bash
jenv exec java --enable-preview src/java22_25/compactsource/CompactSourceDemo.java
```


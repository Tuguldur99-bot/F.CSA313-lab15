# F.CSA313 Лаб 15: Git workflow, PR review ба CI

- **Нэр:** Ц.Төгөлдөр
- **Оюутны код:** B232270050
- **GitHub:** Tuguldur99-bot
- **Хамтрагч:** байхгүй. Ганцаарчилсан хувилбар (Хэсэг 3-ын нөөц хувилбар) хийсэн.
- **Репо:** https://github.com/Tuguldur99-bot/F.CSA313-lab15

## Орчин (`results/versions.txt`)

```
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment (build 17.0.21.1+2-1-24.04.1-Ubuntu)
OpenJDK 64-Bit Server VM (build 17.0.21.1+2-1-24.04.1-Ubuntu, mixed mode, sharing)
Apache Maven 3.9.11 (3e54c93a704957b63ee3494413a2b544fd3d825b)
Maven home: /mnt/d/Program Files/Apache/Maven/apache-maven-3.9.11
Java version: 17.0.21.1, vendor: Ubuntu, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.18.58.1-microsoft-standard-wsl2", arch: "amd64", family: "unix"
```

## AI ашигласан тухай

Энэ лабд Claude (Claude.ai, claude-sonnet-5-5) алхам алхмаар зааварчилж, `multiply`/`divide` ба `percentOf`-ийн код, тестүүд, PR-ын тайлбар, review сэтгэгдлийн текстийн ноорог, README-ийн ноорог бичихэд тусалсан. Би бүх командыг өөрийн машин дээр ажиллуулж, GitHub дээр репо, ruleset, PR-уудыг үүсгэж, review хийж, merge хийсэн. Review-ийн хоёр олдвор (PR #1) ба нэг олдвор (PR #2)-ийн үгийг Claude санал болгосон. Тусдаа AI (ChatGPT-5, шинэ чат) PR #1-ийн diff-ийг review хийсэн: `review-ai.md`.

## Хэсэг 1: Репо ба хамгаалагдсан main

Starter төслийг `main` руу анхны commit-оор (`chore: starter project with CI gates`) оруулсан. Локал нотолгоо (`results/mvn-verify-start.txt`): You have 0 Checkstyle violations. Tests run: 4, Failures: 0, Errors: 0, Skipped: 0. GitHub Actions дээр `ci` ногоон болсон.

Ruleset (Settings → Rules → Rulesets) тохиргоо:

| Тохиргоо | Утга |
|---|---|
| Ruleset нэр | protect-main |
| Enforcement status | Active |
| Bypass list | хоосон |
| Target | main (default branch) |
| Require a pull request before merging | идэвхтэй, Required approvals = 0 (ганцаарчилсан хувилбар: GitHub автор өөрийн PR-ыг approve хийлгэдэггүй) |
| Require status checks to pass | идэвхтэй, `build` шаардлагатай |
| Require branches to be up to date before merging | идэвхтэй |
| Block force pushes | идэвхтэй |

`main` руу шууд push хийж үзэхэд татгалзсан (`results/direct-push-rejected.txt`):

```
error: GH013: Repository rule violations found for refs/heads/main.
- Changes must be made through a pull request.
- Required status check "build" is expected.
! (remote rejected) main -> main (push declined due to repository rule violations)
```

## Хэсэг 2-3: PR #1 (multiply, divide) ба review

- **PR #1:** https://github.com/Tuguldur99-bot/F.CSA313-lab15/pull/1 (squash and merge, commit `fa9594c`)
- PR-ын commit-ууд: `b71443e` feat, `91fcde6` results, `f77e567` review-ийн засвар, `6678def` review-ai.md.
- Локал нотолгоо: анхны хувилбар `results/mvn-verify-pr1.txt`: Tests run: 11, Failures: 0, Errors: 0, Skipped: 0; review-ийн засварын дараа `results/mvn-verify-pr1-fix.txt`: Tests run: 13, Failures: 0, Errors: 0, Skipped: 0.

Ганцаарчилсан хувилбар: өөрийн PR-ыг checklist-ээр шалгаж 2 inline олдвор бичсэн, автор болж хариулсан. Мөн ChatGPT-5-аар diff-ийг review хийлгэсэн.

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| `Calculator.java`: `multiply` нь `a * b` тул `Integer.MAX_VALUE * 2` дээр int хэтэрч чимээгүй буруу утга буцаана, тест байхгүй | Зөв байдал (BVA), Тестүүд | Зассан: `Math.multiplyExact` болгосон, `multiplyOverflowThrows` тест нэмсэн (commit `f77e567`) |
| `divide`: `Integer.MIN_VALUE / -1` хэтэрнэ, javadoc-д дурдаагүй, тестгүй | Зөв байдал, Тестүүд | Зассан: тусгай шалгалт нэмж ArithmeticException шидүүлсэн, `divideMinValueByMinusOneThrows` тест нэмсэн (commit `f77e567`) |
| PR #2, `percentOf`: `divide` нь 0-д хуваахад алдаа шиддэг, `percentOf` чимээгүй 0 буцаадаг (зөрүүтэй дизайн) | Дизайн, Зөв байдал | Няцаасан: энэ PR нь CI-ийг үзүүлэх демо бөгөөд 0 буцаах зан төлөвийг даалгавар заасан; бодит төсөлд нэгтгэнэ гэж хариулсан |

AI-ийн review (`review-ai.md`): 5 олдвор, үүнээс 3 нь жинхэнэ (миний 2 олдвортой давхцсан ба тэдгээрийн тестийн тал), 2 нь худал дохио (AI зөвхөн `src/` diff харсан тул PR тайлбар, CI-г шалгаж чадаагүй; нэмэлт `divideByZero` тест шинэ мэдээлэл өгөөгүй). Худал дохионы хувь 2 / 5 = 40%, дээж жижиг тул Лекц 15-ын ~25%-тай тулгах нь найдваргүй.

## Хэсэг 4: PR #2 (улаан CI үзэх)

- **PR #2:** https://github.com/Tuguldur99-bot/F.CSA313-lab15/pull/2 (squash and merge, commit `dcb3f2e`)
- Commit-ууд ба CI-ийн төлөв: `96e8e99` (улаан, Checkstyle) → `9e8b62b` (улаан, JaCoCo) → `629fce7` (ногоон). Merge товч улаан үед түгжигдсэн.

**Commit 1, `feat: percent (deliberately bad)`**, `results/pr2-1-checkstyle.txt` (замын угтвар, ERROR тэмдэг ба нэршлийн regex загварыг товчилсон, бусад нь логтой ижил):

```
Calculator.java:46:19: Name 'Percent_Of' must match the camelCase method name pattern. (MethodName)
Calculator.java:47:9: 'if' construct must use '{}'s. (NeedBraces)
Calculator.java:48:17: '*' is not followed by whitespace. (WhitespaceAround)
Calculator.java:48:17: '*' is not preceded with whitespace. (WhitespaceAround)
Calculator.java:48:23: '/' is not followed by whitespace. (WhitespaceAround)
Calculator.java:48:23: '/' is not preceded with whitespace. (WhitespaceAround)
Failed to execute goal org.apache.maven.plugins:maven-checkstyle-plugin:3.3.1:check (checkstyle-check) on project lab15-review-ci: You have 6 Checkstyle violations.
```

**Commit 2, `style: fix percentOf ...` (зөвхөн хэв маяг, тестгүй)**, `results/pr2-2-coverage.txt`:

```
You have 0 Checkstyle violations.
Rule violated for bundle lab15-review-ci: lines covered ratio is 0.75, but expected minimum is 0.80
```

**Commit 3, `test: add percentOf tests ...`**, `results/pr2-3-green.txt`:

```
Tests run: 15, Failures: 0, Errors: 0, Skipped: 0
All coverage checks have been met.
BUILD SUCCESS
```

**Яагаад эхний логт JaCoCo гараагүй вэ:** `mvn verify` нь Maven-ий lifecycle-ийн үе шатуудыг дарааллаар ажиллуулдаг. Checkstyle-ийн `check` нь `validate` үе шатанд (хамгийн эхэнд) холбогдсон, харин JaCoCo-ийн `check` нь `verify` үе шатанд (хамгийн сүүлд) холбогдсон. Checkstyle зөрчилтэй бол build `validate` дээр зогсож, тест ба JaCoCo хүртэл хүрдэггүй тул эхний логт JaCoCo-гийн мөр байхгүй. Зөвхөн хэв маягийг зассны дараа л тест, хамралт хүртэл хүрч, `lines covered ratio` мөр гарсан.

## Дүгнэлт

Review нь CI-ийн барьж чадаагүй зүйлийг олсон: `multiply(Integer.MAX_VALUE, 2)` чимээгүй буруу утга буцаах нь Checkstyle, тест, хамралт гурвыг бүгдийг давсан ногоон CI-тай PR-д байсан. Мөн `percentOf` ба `divide`-ийн 0-д хуваах зан төлөвийн зөрүү зэрэг дизайны асуудлыг зөвхөн хүн харна. CI харин хүн хийж чадахгүй хурдтай, ядрахгүйгээр барьсан: нэршил, `{}`, зай (6 зөрчил), хамралтын 0.75 < 0.80 гэсэн дүрмийг commit бүр дээр секундын дотор улаанаар харуулж, merge-ийг түгжсэн. Лекц 15-ын "жижиг PR, түргэн эргэлт" зарчим надад батлагдсан: PR #1 хоёр файлын өөрчлөлт байсан тул review-ийн 2 олдвор, засвар нэг цагийн дотор багтсан, харин PR #2-ын commit бүр нэг хаалгыг л унагасан тул шалтгаан шууд мэдэгдэж байсан. Харин ганцаарчилсан review-ийн хязгаарлалт бий: өөрийн кодыг өөрөө шалгахад ижил сохор цэг гарч, AI-ийн review 5 олдвороос 2 нь худал дохио байсан тул ямар ч шүүлтүүр хангалттай биш. Энэ процессыг (хамгаалагдсан main, шаардлагатай `build` check, PR бүр review) курсын төслүүддээ хэрэглэнэ, гэхдээ жинхэнэ хамтрагчтай байж review-г бодитоор хийлгэнэ.

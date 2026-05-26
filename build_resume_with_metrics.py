from pathlib import Path

from reportlab.lib import colors
from reportlab.lib.enums import TA_LEFT
from reportlab.lib.pagesizes import A4
from reportlab.lib.styles import ParagraphStyle, getSampleStyleSheet
from reportlab.lib.units import mm
from reportlab.pdfbase import pdfmetrics
from reportlab.pdfbase.ttfonts import TTFont
from reportlab.platypus import (
    BaseDocTemplate,
    Frame,
    HRFlowable,
    KeepTogether,
    ListFlowable,
    ListItem,
    PageBreak,
    PageTemplate,
    Paragraph,
    Spacer,
)


OUT = Path("/Users/elenaorlova/Documents/New project/Орлова Алёна - резюме с метриками.pdf")
FONT_REGULAR = "/System/Library/Fonts/Supplemental/Arial.ttf"
FONT_BOLD = "/System/Library/Fonts/Supplemental/Arial Bold.ttf"

pdfmetrics.registerFont(TTFont("ResumeRegular", FONT_REGULAR))
pdfmetrics.registerFont(TTFont("ResumeBold", FONT_BOLD))

styles = getSampleStyleSheet()
styles.add(
    ParagraphStyle(
        name="Name",
        fontName="ResumeBold",
        fontSize=21,
        leading=25,
        spaceAfter=3,
        textColor=colors.HexColor("#222222"),
    )
)
styles.add(
    ParagraphStyle(
        name="Role",
        fontName="ResumeBold",
        fontSize=14,
        leading=17,
        spaceBefore=10,
        spaceAfter=5,
        textColor=colors.HexColor("#222222"),
    )
)
styles.add(
    ParagraphStyle(
        name="Section",
        fontName="ResumeBold",
        fontSize=12,
        leading=15,
        spaceBefore=10,
        spaceAfter=4,
        textColor=colors.HexColor("#222222"),
    )
)
styles.add(
    ParagraphStyle(
        name="Company",
        fontName="ResumeBold",
        fontSize=10,
        leading=12,
        spaceBefore=6,
        spaceAfter=2,
        textColor=colors.HexColor("#222222"),
    )
)
styles.add(
    ParagraphStyle(
        name="Meta",
        fontName="ResumeRegular",
        fontSize=8.2,
        leading=10.2,
        textColor=colors.HexColor("#555555"),
    )
)
styles.add(
    ParagraphStyle(
        name="Body",
        fontName="ResumeRegular",
        fontSize=8.8,
        leading=10.8,
        alignment=TA_LEFT,
        textColor=colors.HexColor("#222222"),
        spaceAfter=3,
    )
)
styles.add(
    ParagraphStyle(
        name="BodyBold",
        parent=styles["Body"],
        fontName="ResumeBold",
    )
)
styles.add(
    ParagraphStyle(
        name="ResumeBullet",
        fontName="ResumeRegular",
        fontSize=8.45,
        leading=10.2,
        leftIndent=0,
        firstLineIndent=0,
        textColor=colors.HexColor("#222222"),
    )
)
styles.add(
    ParagraphStyle(
        name="Skills",
        fontName="ResumeRegular",
        fontSize=8.2,
        leading=10.2,
        textColor=colors.HexColor("#222222"),
    )
)


def p(text, style="Body"):
    return Paragraph(text, styles[style])


def bullets(items):
    return ListFlowable(
        [
            ListItem(Paragraph(item, styles["ResumeBullet"]), bulletColor=colors.HexColor("#444444"))
            for item in items
        ],
        bulletType="bullet",
        start="circle",
        bulletFontName="ResumeRegular",
        bulletFontSize=5.5,
        leftIndent=9,
        bulletIndent=1,
        spaceBefore=1,
        spaceAfter=3,
    )


def header_footer(canvas, doc):
    canvas.saveState()
    canvas.setFont("ResumeRegular", 7.5)
    canvas.setFillColor(colors.HexColor("#777777"))
    canvas.drawString(18 * mm, 10 * mm, "Орлова Алёна")
    canvas.drawRightString(A4[0] - 18 * mm, 10 * mm, f"Страница {doc.page}")
    canvas.restoreState()


doc = BaseDocTemplate(
    str(OUT),
    pagesize=A4,
    leftMargin=18 * mm,
    rightMargin=18 * mm,
    topMargin=16 * mm,
    bottomMargin=16 * mm,
)
frame = Frame(doc.leftMargin, doc.bottomMargin, doc.width, doc.height, id="normal")
doc.addPageTemplates([PageTemplate(id="main", frames=frame, onPage=header_footer)])

story = []

story.append(p("Орлова Алёна", "Name"))
story.append(
    p(
        "Женщина · Санкт-Петербург · готова к переезду и командировкам<br/>"
        "+7 (921) 959-52-37 · al.281290@yandex.ru · Telegram: @OrlovAlena_1",
        "Meta",
    )
)
story.append(HRFlowable(width="100%", thickness=0.6, color=colors.HexColor("#dddddd"), spaceBefore=5, spaceAfter=7))

story.append(p("Middle Java Backend Developer", "Role"))
story.append(
    p(
        "Формат работы: удаленно, на месте работодателя, гибрид · Тип занятости: полная занятость",
        "Meta",
    )
)

story.append(p("Опыт работы — 5 лет 2 месяца", "Section"))

story.append(
    KeepTogether(
        [
            p("IT Implant, Санкт-Петербург · Java-разработчик", "Company"),
            p("Октябрь 2023 — настоящее время · 2 года 8 месяцев", "Meta"),
            p(
                "Разработка внутренней ERP-системы для сети HoReCa на микросервисной архитектуре "
                "(около 15 сервисов) с единым бэкендом для нескольких ресторанов в режиме реального времени. "
                "Самостоятельно спроектировала и реализовала 5 ключевых сервисов: меню, аналитики, склада, заказов и кухни."
            ),
            p("Ключевые достижения:", "BodyBold"),
            bullets(
                [
                    "Сократила время отклика API по p95 на 15% за счет оптимизации JPQL/SQL-запросов в сервисах аналитики и склада.",
                    "Увеличила пропускную способность обработки заказов на 30% благодаря event-driven взаимодействию через Kafka и горизонтальному масштабированию order-service в Docker.",
                    "Снизила количество production-инцидентов на 20% после расширения покрытия unit- и integration-тестами и более строгого code review.",
                    "Покрыла критический функционал заказов, склада и кухни интеграционными тестами на 80%.",
                ]
            ),
            p("Обязанности:", "BodyBold"),
            bullets(
                [
                    "Реализовала маршрутизацию запросов через API Gateway с разграничением доступа на основе JWT-токенов и Spring Security.",
                    "Настроила асинхронное взаимодействие между микросервисами через Kafka, снизив связность между сервисами.",
                    "Участвовала в code review, оценке и планировании задач в команде из 6 человек.",
                ]
            ),
            p(
                "<b>Стек:</b> Java 17, Spring Boot, Spring Web, Spring Security, JWT, Spring Data JPA, JPQL, "
                "PostgreSQL, Kafka, OpenFeign, Liquibase, Docker"
            ),
        ]
    )
)

story.append(
    KeepTogether(
        [
            p("Zerobit · Java-разработчик", "Company"),
            p("Апрель 2021 — сентябрь 2023 · 2 года 6 месяцев", "Meta"),
            p(
                "Разработка и развитие backend-части мобильного приложения для обработки и отслеживания доставок "
                "(более 10 микросервисов). Вошла в действующий проект, разобралась в существующей архитектуре "
                "и быстро стала полноценным участником команды."
            ),
            p("Ключевые достижения:", "BodyBold"),
            bullets(
                [
                    "Успешно участвовала в переносе части функциональности из монолитных компонентов в микросервисную архитектуру без простоя для пользователей.",
                    "Улучшила стабильность сервисов доставки за счет рефакторинга, интеграционных тестов и настройки межсервисного взаимодействия через Kafka.",
                    "Сократила время разбора и доработки legacy-кода за счет повышения читаемости и снижения связности между компонентами.",
                ]
            ),
            p("Обязанности:", "BodyBold"),
            bullets(
                [
                    "Разрабатывала и поддерживала сервисы аутентификации, заказов, распределения доставок, отслеживания статусов, курьеров и уведомлений.",
                    "Реализовала REST API для работы с заказами и статусами доставки.",
                    "Писала модульные и интеграционные тесты, участвовала в code review.",
                ]
            ),
            p(
                "<b>Стек:</b> Java 11, Spring Boot, Spring Web (REST), Spring Security + JWT, Spring Data JPA (JPQL), "
                "PostgreSQL, Kafka, Feign Client, Liquibase, Docker"
            ),
        ]
    )
)

story.append(PageBreak())
story.append(p("Образование", "Section"))
story.append(p("<b>2014 · СПБГУКИ</b><br/>Факультет социально-культурных технологий, специалист по социально-культурному сервису и туризму"))

story.append(p("Навыки", "Section"))
story.append(
    p(
        "Java, Spring Boot, Spring Web/MVC, Spring Security, Spring Data JPA, Hibernate, REST API, Swagger, "
        "PostgreSQL, SQL, JPQL, Apache Kafka, OpenFeign/Feign Client, Liquibase, Docker, Maven, Git, GitLab, "
        "GitHub, JUnit, Mockito, Integration Testing, Logging, Microservices, CI/CD, Redis, Spring Cloud",
        "Skills",
    )
)

story.append(p("Дополнительная информация", "Section"))
story.append(
    p(
        "Middle Java-разработчик с 5-летним опытом в backend-разработке микросервисных систем. Работала над ERP-системой "
        "для сети HoReCa и мобильным приложением доставки — оба проекта на Spring Boot, Kafka, PostgreSQL. Умею проектировать "
        "сервисы с нуля, входить в действующий проект и быстро разбираться в чужой архитектуре. Основной фокус — "
        "микросервисная архитектура и Spring-экосистема; интересны задачи с оптимизацией запросов, интеграцией сервисов "
        "и чистой архитектурой."
    )
)
story.append(p("Английский — B1 · Русский — родной · Права категории B", "Meta"))

doc.build(story)
print(OUT)

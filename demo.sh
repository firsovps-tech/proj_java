#!/usr/bin/env bash
# Сценарий защиты. Сервис должен быть запущен. Запуск: bash demo.sh
URL=http://localhost:8080/api/quizzes
JSON="Content-Type: application/json"

step() { echo; read -r -p "=== $1 (Enter) "; }
# call логин:пароль МЕТОД url [тело]
call() {
  if [ -n "$4" ]; then
    curl -s -w '\nHTTP %{http_code}\n' -u "$1" -X "$2" "$3" -H "$JSON" -d "$4"
  else
    curl -s -w '\nHTTP %{http_code}\n' -u "$1" -X "$2" "$3"
  fi
}

step "1. Преподаватель создаёт тест (ожидаем 201)"
RESPONSE=$(call teacher:teacher123 POST "$URL" '{
  "title": "Основы Java",
  "questions": [
    {"text": "Какая коллекция не допускает дубликатов?", "options": ["ArrayList", "HashSet", "LinkedList"], "correctOption": 1},
    {"text": "Где в Java создаются объекты?", "options": ["В куче", "В стеке"], "correctOption": 0}
  ]
}')
echo "$RESPONSE"
ID=$(echo "$RESPONSE" | sed -n 's/.*"id":\([0-9]*\).*/\1/p' | head -1)
if [ -z "$ID" ]; then echo "Тест не создан. Запущен ли сервис?"; exit 1; fi

step "2. Ученик открывает тест: правильных ответов в нём нет (200)"
call student1:student123 GET "$URL/$ID"

step "3. Первый ученик сдаёт: всё верно (201)"
call student1:student123 POST "$URL/$ID/attempts" '{"answers": [1, 0]}'

step "4. Второй ученик сдаёт: одна ошибка (201)"
call student2:student123 POST "$URL/$ID/attempts" '{"answers": [0, 0]}'

step "5. Повторная попытка отклоняется (409)"
call student1:student123 POST "$URL/$ID/attempts" '{"answers": [1, 0]}'

step "6. Ученик не может смотреть результаты (403)"
call student1:student123 GET "$URL/$ID/results"

step "7. Чужой преподаватель не может закрыть тест (403)"
call teacher2:teacher123 POST "$URL/$ID/close"

step "8. Преподаватель видит результаты (200)"
call teacher:teacher123 GET "$URL/$ID/results"

step "9. Преподаватель закрывает тест (204)"
call teacher:teacher123 POST "$URL/$ID/close"

step "10. Третий ученик пытается сдать закрытый тест (409)"
call student3:student123 POST "$URL/$ID/attempts" '{"answers": [1, 0]}'

step "11. Прежние результаты сохранились, новой записи нет (200)"
call teacher:teacher123 GET "$URL/$ID/results"

# Скрипт для добавления тестовых студентов
$baseUrl = "http://localhost:8080"

# Список студентов для добавления
$students = @(
    @{
        name = "Александр"
        lastName = "Иванов"
        firstName = "Петрович"
        middleName = "Александрович"
    },
    @{
        name = "Мария"
        lastName = "Петрова"
        firstName = "Сергеевна"
        middleName = "Мариевна"
    },
    @{
        name = "Дмитрий"
        lastName = "Сидоров"
        firstName = "Андреевич"
        middleName = "Дмитриевич"
    },
    @{
        name = "Анна"
        lastName = "Козлова"
        firstName = "Владимировна"
        middleName = "Анновна"
    },
    @{
        name = "Сергей"
        lastName = "Новиков"
        firstName = "Игоревич"
        middleName = "Сергеевич"
    },
    @{
        name = "Елена"
        lastName = "Морозова"
        firstName = "Дмитриевна"
        middleName = "Еленовна"
    },
    @{
        name = "Андрей"
        lastName = "Волков"
        firstName = "Сергеевич"
        middleName = "Андреевич"
    },
    @{
        name = "Ольга"
        lastName = "Лебедева"
        firstName = "Александровна"
        middleName = "Ольговна"
    },
    @{
        name = "Иван"
        lastName = "Соколов"
        firstName = "Петрович"
        middleName = "Иванович"
    },
    @{
        name = "Татьяна"
        lastName = "Попова"
        firstName = "Игоревна"
        middleName = "Татьяновна"
    }
)

Write-Host "Добавление тестовых студентов..." -ForegroundColor Green

foreach ($student in $students) {
    try {
        $body = "name=$($student.name)&lastName=$($student.lastName)&firstName=$($student.firstName)&middleName=$($student.middleName)"
        
        $response = Invoke-WebRequest -Uri "$baseUrl/students/add" -Method POST -Body $body -ContentType "application/x-www-form-urlencoded"
        
        if ($response.StatusCode -eq 302) {
            Write-Host "✓ Добавлен: $($student.name) $($student.lastName)" -ForegroundColor Green
        } else {
            Write-Host "✗ Ошибка при добавлении: $($student.name) $($student.lastName)" -ForegroundColor Red
        }
    }
    catch {
        Write-Host "✗ Ошибка при добавлении: $($student.name) $($student.lastName) - $($_.Exception.Message)" -ForegroundColor Red
    }
    
    Start-Sleep -Milliseconds 500
}

Write-Host "`nГотово! Откройте http://localhost:8080/students для просмотра добавленных студентов." -ForegroundColor Cyan

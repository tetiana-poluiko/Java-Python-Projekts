def greet(name):
    return f"Привет, {name}!"

print(greet("Мир"))
print(''Второе изменение файла'')

class BudgetTracker:
    def init(self):
        self.expenses = []

    def add_expense(self, category, amount):
        """Добавляет расход в список и выводит подтверждение"""
        if amount > 0:
            self.expenses.append({'category': category, 'amount': amount})
            print(f"Запись: {category} на сумму {amount} успешно добавлена.")
        else:
            print("Ошибка: сумма должна быть положительной.")

    def get_total_expenses(self):
        """Считает общую сумму всех расходов"""
        return sum(item['amount'] for item in self.expenses)

# Демонстрация работы
tracker = BudgetTracker()
tracker.add_expense("Продукты", 1500)
tracker.add_expense("Транспорт", 300)
print(f"Итого потрачено: {tracker.get_total_expenses()} руб.")

def analyze_text(text):
    words = text.split()
    characters = len(text)
    sentences = text.count('.') + text.count('!') + text.count('?')
    return {
        "words": len(words),
        "characters": characters,
        "sentences": max(1, sentences)
    }

employee = "Анна"
salary = 4000.0
bonus = 600.0
total = salary + bonus

print("Отчет по зарплате")
print(f"Сотрудник: {employee}")
print(f"Оклад: {salary}")
print(f"Премия: {bonus}")
print(f"Итого к выплате: {total}")
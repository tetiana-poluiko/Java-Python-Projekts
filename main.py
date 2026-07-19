class DataProcessor:
    def init(self, items):
        self.items = items

    def get_filtered(self, threshold):
        """Фильтрует список, оставляя только элементы больше порогового значения"""
        return [x for x in self.items if x > threshold]

# Пример использования
data = [10, 25, 30, 45, 50, 5]
processor = DataProcessor(data)
result = processor.get_filtered(25)

print(f"Исходные данные: {data}")
print(f"Отфильтрованные данные: {result}")
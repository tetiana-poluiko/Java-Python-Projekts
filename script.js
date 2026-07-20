const user = "Ученик";
const message = Это тестовый скрипт для ${user};

console.log(message);
console.log(''Второе изменение JS'');

function formatCurrency(amount, currency = 'EUR') {
    return new Intl.NumberFormat('de-DE', {
        style: 'currency',
        currency: currency
    }).format(amount);
}
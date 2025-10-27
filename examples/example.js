/**
 * Приклад JavaScript коду для демонстрації підсвічування синтаксису
 */

class Example {
    constructor(name, value) {
        this.name = name;
        this.value = value;
    }

    printInfo() {
        console.log(`Name: ${this.name}, Value: ${this.value}`);
    }
}

function main() {
    const example = new Example("Test", 42);
    example.printInfo();

    // Цикл з виведенням чисел
    for (let i = 0; i < 10; i++) {
        console.log(`Number: ${i}`);
    }

    // Робота з масивами
    const items = ["Item 1", "Item 2", "Item 3"];
    items.forEach(item => console.log(item));

    // Arrow functions
    const squares = Array.from({length: 10}, (_, i) => i * i);
    console.log(squares);

    // Promise example
    fetch('https://api.example.com/data')
        .then(response => response.json())
        .then(data => console.log(data))
        .catch(error => console.error(error));
}

main();


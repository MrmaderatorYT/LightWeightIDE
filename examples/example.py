#!/usr/bin/env python3
"""
Приклад Python коду для демонстрації підсвічування синтаксису
"""

class Example:
    def __init__(self, name, value):
        self.name = name
        self.value = value
    
    def print_info(self):
        print(f"Name: {self.name}, Value: {self.value}")

def main():
    example = Example("Test", 42)
    example.print_info()
    
    # Цикл з виведенням чисел
    for i in range(10):
        print(f"Number: {i}")
    
    # Робота зі списками
    items = ["Item 1", "Item 2", "Item 3"]
    for item in items:
        print(item)
    
    # List comprehension
    squares = [x**2 for x in range(10)]
    print(squares)

if __name__ == "__main__":
    main()


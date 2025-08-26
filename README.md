# Java Calculator Application

A simple yet powerful console-based calculator written in Java that performs basic arithmetic operations with error handling and user-friendly interface.

## Features

- **Basic Operations**: Addition (+), Subtraction (-), Multiplication (*), Division (/)
- **Error Handling**: 
  - Invalid number inputs
  - Division by zero prevention
  - Invalid operator detection
- **User-Friendly Interface**: Clean console output with emojis and clear messages
- **Continuous Operation**: Runs until user explicitly chooses to exit
- **Input Validation**: Proper handling of various input scenarios

## How to Use

1. **Compile the program**:
   ```bash
   javac Calculator.java
   ```

2. **Run the program**:
   ```bash
   java Calculator
   ```

3. **Follow the prompts**:
   - Enter numbers when prompted
   - Choose an operator (+, -, *, /)
   - Type 'exit' at any time to quit

## Example Usage

```
🎯 JAVA CALCULATOR APPLICATION
================================
Available operations: +, -, *, /
Type 'exit' at any time to quit
================================

Enter first number (or 'exit' to quit): 10
Enter operator (+, -, *, /): *
Enter second number: 5
✅ Result: 10.0 * 5.0 = 50.0

Enter first number (or 'exit' to quit): exit
👋 Thank you for using the Java Calculator!
🌟 Have a great day!
```

## Error Handling Examples

- **Invalid numbers**: "❌ Error: Please enter valid numbers!"
- **Division by zero**: "❌ Error: Division by zero is not allowed!"
- **Invalid operator**: "❌ Error: Invalid operator! Please use +, -, *, or /"

## Code Structure

The application is organized into several methods for better readability and maintainability:

- `main()` - Main entry point and user interaction loop
- `displayWelcomeMessage()` - Shows the welcome banner
- `shouldExit()` - Checks if user wants to quit
- `calculate()` - Performs the arithmetic operations
- `displayResult()` - Shows the calculation result
- `displayGoodbyeMessage()` - Shows the exit message

## Requirements

- Java Development Kit (JDK) 8 or higher
- Basic command line/terminal access

## License

This project is open source and available under the MIT License.

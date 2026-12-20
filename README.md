# <img src="OOPLabs/assets/folder.png" width="32" alt=""> object-oriented programming

Java projects from my Object-Oriented Programming module at TU Dublin. new work gets added as the module goes on.

## <img src="OOPLabs/assets/breakdown.png" width="24" alt=""> projects

this repo holds four Eclipse projects, one folder each:

| project | what it is |
| --- | --- |
| [`OOPLabs`](OOPLabs) | the weekly labs, one package per lab in `src/` (`lab1` to `lab6`). the class with `main` is `Control` (or `HelloWorld` and `C2Java` in lab 1). lab 3 asks for input, so run it from a console that accepts typing |
| [`RepeatLab`](RepeatLab) | library members with inheritance: `StudentMember` and `PremiumMember` extend `LibraryMember`. main class is `MainApp` |
| [`MyMathLibrary`](MyMathLibrary) | a small maths library (`SimpleMath`) with tests |
| [`MathLibraryDemo`](MathLibraryDemo) | demo programs that use `MyMathLibrary`, so import both projects together |

## <img src="OOPLabs/assets/gears.png" width="24" alt=""> running the code

in Eclipse:

1. clone the repo: `git clone https://github.com/nady-lab/object-oriented-programming.git`
2. **File → Import → General → Existing Projects into Workspace**, select the cloned folder and tick all four projects
3. open the main class you want and click **Run**

or from the command line, with Java 21 installed, run this inside a project folder (for example `OOPLabs`):

```bash
javac -d bin $(find src -name "*.java")
java -cp bin lab3.Control
```

change `lab3.Control` to whichever main class you want, like `lab5.Control`. `MathLibraryDemo` needs `MyMathLibrary` on its classpath, so it's easiest to run that one from Eclipse.

## <img src="OOPLabs/assets/tools.png" width="24" alt=""> tools

Java 21, Eclipse IDE

## <img src="OOPLabs/assets/heart.png" width="24" alt=""> credits

feel free to use or learn from any of this code. if you do, a link back to this repo or a mention of [@nady-lab](https://github.com/nady-lab) would be really appreciated!

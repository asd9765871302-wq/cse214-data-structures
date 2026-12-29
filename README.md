# CSE 214 · Data Structures

Java coursework from Fall 2024. Each assignment runs independently with JDK 17. No third-party dependencies are required.

| Project | Entry point | What to try |
| --- | --- | --- |
| [HW1 · Playlist](hw1/src/hw916) | hw916.PlayListOperations | Add two songs, list them and remove the first one. |
| [HW2 · Store inventory](hw2/src/hw2) | hw2.DepartmentStore | Move an RFID-tagged item from a shelf to a cart, then check out. |
| [HW3 · Elevator simulation](hw3/src/hw3) | hw3.Analyzer | Enter 0.3, 10, 3 and 1000 on separate lines to simulate requests. |
| [HW4 · Help tree](hw4/src/hw4) | hw4.TreeDriver | Choose L, enter exampleTextA.txt, then T for preorder traversal. |
| [HW5 · Local mailbox](hw5/src/hw5) | hw5.Mailbox | Create a folder, compose a local message, move it, quit and reopen. |

## Run from the repository root

In PowerShell, replace 5 with the assignment number you want to run.

```powershell
$n = 5
$main = @('', 'hw916.PlayListOperations', 'hw2.DepartmentStore', 'hw3.Analyzer', 'hw4.TreeDriver', 'hw5.Mailbox')
Push-Location "hw$n"
try {
    $sources = Get-ChildItem src -Recurse -Filter *.java
    javac -encoding UTF-8 -d bin $sources.FullName
    if ($LASTEXITCODE -eq 0) { java -cp bin $main[$n] }
} finally { Pop-Location }
```

HW5 uses a local mailbox.obj in its working directory. Only load files created by your own application. No network email service is involved.

## Scope

The coursework retains the original Java logic, including its limitations. Personal identifiers in comments were removed. The HW5 module descriptor was reconstructed for the command-line version. Later GUI and network experiments are excluded.

HW2 prints a fixed cart number in its checkout summary. HW3 uses random requests and can generate one floor above the requested range. Its mean waiting time omits requests still waiting at termination.

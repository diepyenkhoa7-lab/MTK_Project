# Lab05 - Design Patterns

Java examples for the three requested exercises:

- `bai1`: Adapter pattern for VNPay and PayPal payment gateways.
- `bai2`: Composite pattern for files and directories.
- `bai3`: Proxy pattern that lazily loads document content.

Compile and run all examples from the repository root:

```powershell
chcp 65001
javac -encoding UTF-8 -d Lab05\bin (Get-ChildItem Lab05\src -Recurse -Filter *.java).FullName
java -Dfile.encoding=UTF-8 -cp Lab05\bin App
```

Each exercise also has its own demo class with a `main` method.

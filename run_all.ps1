$m = @('Student','Rectangle','InheritanceDemo','PolymorphismDemo','InterfaceDemo','ExceptionDemo','FileDemo','CollectionDemo')
for ($i = 1; $i -le 8; $i++) {
    Push-Location "$PSScriptRoot\exp$i"
    $c = $m[$i-1]
    javac -d out "$c.java"
    java -cp out $c | Tee-Object output.txt
    Pop-Location
    "-----"
}

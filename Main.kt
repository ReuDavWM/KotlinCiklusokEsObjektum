import java.awt.Color

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
  // 1-től 10-ig
    println("For ciklus 1-től 10-ig (1..10 range)")
    for (i in 1..10){
        println(i)
    }
    println("Foreach ciklus tömb elemek kiíratása")
    var SzamokTomb: Array<Int> = arrayOf(1, 2, 345, 69)
    SzamokTomb.forEach { Szam -> println(Szam) }

    var KedvencAllatok: ArrayList<String> =
        arrayListOf<String>("Cica", "Kutya", "Csincsilla", "Dínó", "Patkány")
    var Szamlalo: Int = 0;
    while(Szamlalo < KedvencAllatok.size){
        println("${KedvencAllatok[Szamlalo]}")
        Szamlalo++
    }
    println("Do While ciklus tömb elemek kiíratása")
    Szamlalo = 0;
    do {
        println("${KedvencAllatok[Szamlalo]}")
        Szamlalo++
    } while (Szamlalo < KedvencAllatok.size)

    // Kérjünk be readln() függvénnyel inputot
    // egy tetszőleges ciklussal (inkább while / do while-al most)
    // amíg üres az inout, addig újra kérjen be valamit, ha nem üres
    // írja ki a konzolra
    var inputBekeres: String;
    do {
        print("Kérek valami szöveget írj be, üss entert: ")
        inputBekeres = readln()
    }
    while (inputBekeres.isEmpty() || inputBekeres == "")
    println(inputBekeres)

    // Anonim objektum
    var kutyaObjektum = object {
        //Properties / Tulajdonságok
        var faj: String = "Labrador"
        var szin: Color = Color.BLACK
        var eletKor: Byte = 3
        // metódus / függvény ami az objektum/class-ban van
        fun Ugat(){
            println("woof woof")
        }
        // más adattípusok
        var kutyaObjektumReszletek = object {
            var gazdaNeve: String = "Reucov Dávid"
            var chipSzam: String = "ASD69420"
        }
        // tömb
        var etelErzekenysegek: Array<String> = arrayOf("Glutén", "Laktóz")
    }
    println(kutyaObjektum.faj)
    kutyaObjektum.Ugat()
    // Írasd ki a: gazda nevét, mellé rögtön a chip számot pl: R.. Dávid - ASD...
    // A kutya étel érzékenységeit egymás alá
    // Egy új 'MindenAdat()' metódussal írjunk ki mindent a kutyáról és a gazdáról

}


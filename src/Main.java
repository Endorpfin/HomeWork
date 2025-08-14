//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // дз 2
        //#1
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        //#2
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        //#3
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7639;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        //#4
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);

        //#5
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);

        //#6
        var fighterOne = 78.2;
        var fighterTwo = 82.7;
        var fighterWeight = fighterOne + fighterTwo;
        System.out.println("Общая масса двух бойцов " + fighterWeight);
        var differenceWeight = fighterTwo - fighterOne;
        System.out.println("Разница в весе бойцов " + differenceWeight);

        //#7
        var fighterRemainder = fighterTwo % fighterOne;
        System.out.println("Остаток от деления веса бойцов " + fighterRemainder);

        //#8.1
        var timeWork = 640;
        var timeWorker = 8;
        var worker = timeWork / timeWorker;
        System.out.println("Всего работников в комании " + worker);
        //#8.2
        worker = worker + 94;
        var timeWorker2 = timeWork / timeWorker;
        System.out.println("Если в компании работает " + worker + " человека,то всего " + timeWorker2 + " часов работы может быть поделено между сотрудниками");
    }
}
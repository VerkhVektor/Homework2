public class Main {
    public static void main(String[] args) {
        // Первое задание
        var  dog = 8.0;
        var  cat = 3.6;
        var  papper = 763789;
        System.out.println("Переменная dog равна "+ dog +" Переменная cat равна = "+ cat + " Переменная papepr равна = " + papper);
        // Второе задание
         dog = dog + 4;
         cat = cat + 4;
         papper = papper + 4;
        System.out.println("Переменная dog равна "+ dog +" Переменная cat равна = "+ cat + " Переменная papepr равна = " + papper);
        // Третье задание
         dog = dog - 3.5;
         cat = cat - 1.6;
         papper = papper - 7639;
        System.out.println("Переменная dog равна "+ dog +" Переменная cat равна = "+ cat + " Переменная papepr равна = " + papper);
        // Четвертое задание
        var friend = 19;
        System.out.println("Friend = " + friend);
         friend = friend + 2;
        System.out.println("Friend = " + friend);
         friend = friend /  7;
        System.out.println("Friend = " + friend);
        // Пятое задание
        var frog = 3.5;
        System.out.println("Frog = " + frog);
         frog  = frog  * 10;
        System.out.println("Frog = " + frog);
         frog  = frog  / 3.5;
        System.out.println("Frog = " + frog);
         frog  = frog  + 4;
        System.out.println("Frog = " + frog);
        // Шестое задание
        var firstBoxerWeight = 78.2;
        var secondBoxerWeight = 82.7;
        var summaryWeight = firstBoxerWeight + secondBoxerWeight;
        System.out.println("Общая масса бойцов равна = " + summaryWeight);
        var diffirenceWeght = firstBoxerWeight - secondBoxerWeight;
        System.out.println("Разница между бойцами = " + Math.abs(diffirenceWeght));
        // Седьмое задание
        var weightResult = secondBoxerWeight % firstBoxerWeight;
        System.out.println("Остаток от деления = " + weightResult);
        // Восьмое задание
        var hoursOfWork = 640;
        var hoursPerWorker = 8;
        var Workers = hoursOfWork / hoursPerWorker;
        System.out.println("Всего работников вкомпании - " + Workers);
        var newWorkers = Workers + 94;
        var newHoursOfWork = newWorkers * 8;
        System.out.println("Если в компании работает " + newWorkers + " человек, то всего " + newHoursOfWork + " часов работы может быть поделено между сотрудниками" );

    }
}
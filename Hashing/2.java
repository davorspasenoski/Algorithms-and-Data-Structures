Задача: Мрежни сервери и температури на дисковите

Дадени се повеќе дата-центри, секој со одреден број сервери. Секој дата-центар има единствено име, а секој сервер има идентификатор што е единствен во рамките на неговиот дата-центар. За секој сервер се добиваат мерења на тековно искористениот дисков простор. Потоа е даден каталог со вкупниот дисков капацитет на секој сервер во секој дата-центар. Сите количини се цели броеви изразени во TB.

Потребно е да се зачува последното мерење за секој сервер и да се одговорат M барања. Ако барањето содржи само име на дата-центар, да се испечати вкупниот слободен простор на сите сервери во тој дата-центар, во обликот datacenter totalFreeSpace. Ако барањето содржи име на дата-центар и идентификатор на сервер, да се испечати слободниот простор само за тој сервер, во обликот datacenter server freeSpace. Секој одговор се печати во нов ред, според редоследот на барањата.

Сите дата-центри и сервери во мерењата и барањата постојат во каталогот. За секој сервер има барем едно мерење, а искористениот простор е во интервалот [0, вкупен капацитет]. Новото мерење ја заменува претходната вредност.

Влез: Прво N (број на мерења), па N редови datacenter server usedSpace. Потоа K (број на записи во каталогот), па K редови datacenter server capacity. На крај M (број на барања), па M редови, секој со datacenter или datacenter server.

Излез: По еден ред за секое барање.

Пример за влез
7
dc-skopje srv-1 20
dc-skopje srv-2 15
dc-ohrid srv-1 40
dc-skopje srv-1 35
dc-bitola srv-1 5
dc-ohrid srv-2 10
dc-skopje srv-3 60
6
dc-skopje srv-1 100
dc-skopje srv-2 50
dc-skopje srv-3 80
dc-ohrid srv-1 70
dc-ohrid srv-2 30
dc-bitola srv-1 25
5
dc-skopje
dc-ohrid srv-1
dc-bitola
dc-skopje srv-3
dc-ohrid
  
Излез:

dc-skopje 115
dc-ohrid srv-1 30
dc-bitola 20
dc-skopje srv-3 20
dc-ohrid 50

import java.util.HashMap;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, Integer> serverzafateno = new HashMap<>();
        HashMap<String, Integer> serveriSlobodno = new HashMap<>();
        HashMap<String, Integer> klasterSlobodno = new HashMap<>();

        int n = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < n; i++) {
            String[] delovi = scanner.nextLine().split(" ");
            String imegrad = delovi[0];
            String server = delovi[1];
            int merenje = Integer.parseInt(delovi[2]);

            serverzafateno.put(imegrad + " " + server, merenje);
        }

        int k = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < k; i++) {
            String[] delovi = scanner.nextLine().split(" ");
            String imegrad = delovi[0];
            String server = delovi[1];
            int kapacitet = Integer.parseInt(delovi[2]);

            String kluc = imegrad + " " + server;

            int slobdnoMesto = kapacitet - serverzafateno.get(kluc);

            serveriSlobodno.put(kluc, slobdnoMesto);

            if (klasterSlobodno.containsKey(imegrad)) {
                int staravrednost = klasterSlobodno.get(imegrad);
                klasterSlobodno.put(imegrad, staravrednost + slobdnoMesto);
            } else {
                klasterSlobodno.put(imegrad, slobdnoMesto);
            }
        }

            int m = Integer.parseInt(scanner.nextLine());
            for (int i = 0; i < m; i++) {
                String[] delovi = scanner.nextLine().split(" ");
                if (delovi.length == 1) {
                    String ime = delovi[0];
                    System.out.println(ime + " " + klasterSlobodno.get(ime));
                } else {
                    String ime = delovi[0];
                    String server = delovi[1];
                    System.out.println(ime + " " + server + " " + serveriSlobodno.get(ime + " " + server));
                }
            }

    }
}




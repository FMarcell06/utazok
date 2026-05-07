import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;


public class Main {
    public static void main(String[] args) {
        List<Utazo> utazok = new ArrayList<>();
        try(Scanner scanner = new Scanner(new File("utazok.csv"),"UTF-8")){
            while (scanner.hasNextLine()){
                utazok.add(new Utazo(scanner.nextLine()));
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


        System.out.println("0) "+utazok.size() + " utazó adata sikeresen beolvasva");

        List<String> varosok = utazok.stream().map(obj->obj.getVaros()).distinct().toList();
        System.out.printf("1) Összesen %d városba utaztak",varosok.size());

        Random randNr = new Random();
        String randVaros = varosok.get(randNr.nextInt(varosok.size()));
        System.out.printf("\n\tKözülük egy véletlenszerűem kiválasztott: %s",randVaros);
        long ideUtazok = utazok.stream().filter(obj->obj.getVaros().equals(randVaros)).count();
        System.out.printf("\n\tEbbe a városba %d utazó érkezett",ideUtazok);

        List<String> indulasok = utazok.stream().map(obj->obj.getIndulas()).distinct().sorted().toList();
        System.out.printf("\n2) Legkorábbi indulás: %s",indulasok.getFirst());
        int delelott = 0;
        for(String elem:indulasok){
            int ido = Integer.parseInt(elem.split(":")[0])*60 + Integer.parseInt(elem.split(":")[1]);
            if(ido<12*60){
                delelott++;
            }
        }

        System.out.printf("\n\tÖsszesen %d indulás délelőtt",delelott);

        TreeMap<String,Integer> utazasokHavonta = new TreeMap<>();
        for(Utazo elem:utazok){
            String ho = elem.getIdo().split("\\.")[0];
            if(!utazasokHavonta.containsKey(ho)){
                utazasokHavonta.put(ho,1);
            }else {
                utazasokHavonta.merge(ho,1,(a,b)->a+b);
            }
        }
        System.out.printf("\n3) Utazások száma hónaponként:");
        for(var e:utazasokHavonta.entrySet()){
            System.out.printf("\n\t%s.hó : %d utazás",e.getKey(),e.getValue());
        }

        List<String> veznevek = utazok.stream().map(obj->obj.getNev().split(" ")[0]).sorted().toList();
        TreeMap<String,Integer> nevek = new TreeMap<>();

        for(String elem:veznevek){
            if(!nevek.containsKey(elem.split(" ")[0])){
                nevek.put(elem.split(" ")[0],1);
            }else {
                nevek.merge(elem.split(" ")[0],1,(a,b)->a+b);
            }
        }
        System.out.printf("\n4) Többször előforduló vezetéknevek:\n");
        for(var e:nevek.entrySet()){
            if(e.getValue()>1){
                System.out.printf(" %s",e.getKey());
            }
        }

        TreeMap<String,Integer> utazasokNaponta = new TreeMap<>();
        for(Utazo elem:utazok){
            if(!utazasokNaponta.containsKey(elem.getIdo())){
                utazasokNaponta.put(elem.getIdo(),1);
            }else {
                utazasokNaponta.merge(elem.getIdo(),1,(a,b)->a+b);
            }
        }

        System.out.printf("\n5) Ugyanazon a napon kettőnél több utazás: ");
        for(var e:utazasokNaponta.entrySet()){
            if(e.getValue()>2){
                System.out.printf(" %s (%d)",e.getKey(),e.getValue());
            }
        }

        List<Utazo> szegedreUtaz = utazok.stream().filter(obj->obj.getVaros().equals("Szeged")).toList();
        List<String> szegedreStr = szegedreUtaz.stream().map(obj->obj.toString()).toList();

        try{
            Files.write(Paths.get("szeged.txt"),szegedreStr);
            System.out.println("\n6) Szegedre utazók kiírva a szeged.txt fájlba");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


    }
}
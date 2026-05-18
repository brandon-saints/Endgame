/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main.endgame;

/**
 *
 * @author BRANDON
 */

/**
 *
 * @author mendo
 */
public class EndGame {

    public static void main(String[] args) {
        Heroe blackPanter=new Heroe("Black Panter","Ser el rey de todo wakanda","Garras de Vibranium");
        Villano galactus=new Villano("Galactus","devorar mundos","Usa de Chalan a Silver Surfer");
        Avenger ironMan=new Avenger("Tony Stark","Genio,filantropo,multimillonario,playboy","Mark 42","Prime");
        Thanos thanos=new Thanos("Thanos","El titan loco","EjercitoC Chitaury","Gemas del infinito");
        
        //aplicando polimorfismo
        
        Personaje[]personajes={blackPanter,galactus,ironMan,thanos};
        for(Personaje personaje:personajes){
            personaje.atacar();
        }
        
        //metodo especifico de avenger
        ((Avenger)ironMan).reunirse();
        
        //ejemplo metodo especifico de thanos
        thanos.chasquearDedos();
        
    }
}
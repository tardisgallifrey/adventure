package com.tardisgallifrey.adventure;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.tardisgallifrey.adventure.utils.Direction;
import com.tardisgallifrey.adventure.utils.CmdObj;
import com.tardisgallifrey.adventure.utils.Parser;

public class Game implements Serializable{

        CmdObj cmd; 
        private ArrayList<Room> map;
        private Player player;
        public Game(){

                //  Add all game set up here
                
                ThingList empty_list = new ThingList(); //empty list for altar chest
                ThingList win_list = new ThingList();     // win conditions
                                                          
                // To avoid making slight mistakes, create all the altar items
                // separately and then add their names to the rooms and chests
                // as well as the win_list

                Thing thing1 = new Thing("dagger", " a lovely jewel encrusted dagger", true, true); 
                Treasure thing2 = new Treasure( "ring", " a ring of great power", 600 );
                Treasure thing3 = new Treasure( "ruby", " a fine bright gem", 400 );
                Thing thing4 = new Thing( "bow", " a fine sturdy warrior bow", true, true ); 
                Thing thing5 = new Thing( "quiver", " full of sharp pointy arrows", true, true ); 

                                                          
                // win_list must be filled before adding to ContainerAltar
                win_list.add( thing1 );
                win_list.add( thing2 );
                win_list.add( thing3 );
                win_list.add( thing4 );
                win_list.add( thing5 );

                ContainerAltar altar = new ContainerAltar("altar", " an odd kind of chest", empty_list, win_list, 5);

                // Create all chests, sacks, etc.
                ThingList chest_inventory = new ThingList( );
                chest_inventory.add( new Thing( "key", " a small iron key; it opens something", true, true) );
                chest_inventory.add( new Thing( "jacket", " a warm leather jacket", true, true ) ); 
                chest_inventory.add( thing1 );  // win list item
                ContainerThing chestWood = new ContainerThing( "chest", " a wooden chest", chest_inventory, false, false, true, false);

                // Create rooms
                ThingList forestList = new ThingList();
                ThingList trollList = new ThingList();
                ThingList caveList = new ThingList();
                ThingList dungeonList = new ThingList();

                // Populate room ThingLists with Things/Treasures/Chests
                dungeonList.add(thing2);  // win list item
                dungeonList.add(new Thing("wombat", " a cuddly, furry wombat in the corner squeaking to itself", false, true));
                dungeonList.add( altar );       //  altar added to dungeon

                forestList.add(new Treasure("sword", " a decent short sword", 300));
                forestList.add(thing4);  // win list item
                forestList.add(thing5);  // win list item

                trollList.add(new Treasure("armor", " a suit of worthy chain mail armor", 1100));
                trollList.add(thing3);  // win list item
                trollList.add( chestWood ); 

                caveList.add(new Treasure("helm", " a heavy lidded helm", 980));
                caveList.add(new Treasure("longsword", " a long, gem studded, very sharp sword", 1200));
                caveList.add(new Treasure("diamond", " a very precious carved diamond", 10000));

                // Build map of world
                map = new ArrayList<>();
                map.add(new Room("the Forest", "a leafy woodland",
                                        Direction.NOEXIT, 
                                        Direction.NOEXIT,
                                        Direction.NOEXIT,
                                        Direction.WEST,
                                        forestList));
                map.add(new Room("a Troll's Room", "a dank room that smells of troll",
                                        Direction.NOEXIT,
                                        Direction.SOUTH,
                                        Direction.EAST,
                                        Direction.NOEXIT,
                                        trollList));
                map.add(new Room("a Cave", "a dismal cave with walls covered in luminous moss",
                                        Direction.NORTH,
                                        Direction.NOEXIT,
                                        Direction.EAST,
                                        Direction.NOEXIT,
                                        caveList));
                map.add(new Room("a Dungeon", "a nasty, dark cell",
                                        Direction.NOEXIT,
                                        Direction.NOEXIT,
                                        Direction.NOEXIT,
                                        Direction.WEST,
                                        dungeonList));


                // Build room exits by room in map
                map.get(0).addExit(Direction.WEST, map.get(1));
                map.get(1).addExit(Direction.EAST, map.get(0));
                map.get(1).addExit(Direction.SOUTH, map.get(2));
                map.get(2).addExit(Direction.NORTH, map.get(1));
                map.get(2).addExit(Direction.EAST, map.get(3));
                map.get(3).addExit(Direction.WEST, map.get(2));

                // Create player
                ThingList playerBag = new ThingList();
                player = new Player("Dave", 
                                " a loveable sort", 
                                map.get(0), 
                                playerBag);

        } // End of all game setup



        public String runCommand(String inputstr){
                String s = "ok";
                String lowstr = inputstr.trim().toLowerCase();

                if(lowstr.equals("")){
                        s = "You must enter a command.";
                } else {
                        List<String> wl = Parser.wordList(lowstr);
                        // wl.forEach( (astr) -> System.out.println(astr) );
                        s = getCommand( wl ); 
                }
                return "Status: " + s;
        }

        private String getCommand( List<String> wordlist  ){
                String msg = "Something is not quite right.\n";

                cmd = Parser.parseCommand(wordlist);
                if( cmd != null ){
                        msg = processCommand( cmd );
                }

                return msg;
        }

       private String movePlayer(Player aPlayer, Direction dir){
                Room r = aPlayer.getLocation();

               switch(dir) {
                        case Direction.NORTH -> {
                                if(r.getNorth() == Direction.NORTH){
                                        if(r.exits.containsKey(Direction.NORTH)){
                                                player.setLocation(r.exits.get(dir));
                                        }
                                } else {
                                        return "Not an exit.";
                                }
                        }
                        case Direction.SOUTH -> {
                                if(r.getSouth() == Direction.SOUTH){
                                        if(r.exits.containsKey(Direction.SOUTH)){
                                                player.setLocation(r.exits.get(dir));
                                        }
                                } else {
                                        return "Not an exit.";
                                }
                        }
                        case Direction.EAST -> {
                                if(r.getEast() == Direction.EAST){
                                        if(r.exits.containsKey(Direction.EAST)){
                                                player.setLocation(r.exits.get(dir));
                                        }
                                } else {
                                        return "Not an exit.";
                                }
                        }
                        case Direction.WEST -> {
                                if(r.getWest() == Direction.WEST){
                                        if(r.exits.containsKey(Direction.WEST)){
                                                player.setLocation(r.exits.get(dir));
                                        }
                                } else {
                                        return "Not an exit.";
                                }
                        }
                        case Direction.UP -> { return "Not an exit"; }
                        case Direction.DOWN -> { return "Not an exit"; }
                        case Direction.NOEXIT -> { return "That direction is not an exit"; }

                }
                return player.getLocation().describe();

       }

       private String processCommand(CmdObj command){

               String msg = "Command failed\n";

               switch(command.verb( ) ){
                        case "look"-> { msg = player.getLocation().describe(); }
                        case "take"-> { msg = processPreposition( command ); }
                        case "drop"-> { msg = player.dropObj( command, player.getBag( ) ); }    
                        case "check" -> { msg = player.showInventory(); } 
                        case "go" -> { msg = processMove( command ); } 
                        case "save" -> { msg = saveGame( );   }
                        case "load" -> { msg = loadGame(  );  } 
                        case "give" -> { msg = hint(  ); } 
                        case "open" -> { msg = player.openObject(command); }
                        case "put" -> { msg = processPreposition( command ); }
                        case "close" -> { msg = player.closeObject( command ); } 
                        default-> msg = "I didn't understand that request.";

               }
               return msg;

       }
      
       private String processPreposition( CmdObj command ){
               String msg = "";

               switch( command.preposition( ) ){
                        case "from" -> { 
                                if( !command.noun2( ).isBlank( ) && player.isThingHere( command.noun2( ) ) ){
                                        Thing thing = player.getLocation( ).getThings( ).thisObj( command.noun2( ) );
                                        if( thing != null && thing instanceof ContainerThing ){
                                                ContainerThing container = ( ContainerThing ) thing;
                                                msg = player.takeObj( command, container.getThingList( ) ); 
                                        }
                                } else {
                                        msg = "I'm not sure what you are asking to do.\n";
                                }

                        }
                        case "in", "into" -> { 
                                if( !command.noun2( ).isBlank( )  && player.isThingHere( command.noun2( ) ) ){
                                        for( Thing thing : player.getLocation( ).getThings( ) ){
                                                if( thing.getName( ).equals( command.noun2( ) ) ){
                                                        if( thing instanceof ContainerAltar ){ 
                                                                ContainerAltar altar = ( ContainerAltar ) thing;
                                                                if( altar != null && altar.isOpen( ) ){ 
                                                                        msg = isGameOverYet( altar, command );
                                                                }
                                                                
                                                        } else if( thing instanceof ContainerThing ){
                                                                ContainerThing container = ( ContainerThing ) thing; 
                                                                if( container != null && container.isOpen( ) ){ 
                                                                        msg = player.putObjInto( command, container.getThingList( ) );
                                                                } else {
                                                                        msg = "You can't put something into here if it is closed.";
                                                                } 
                                                        } 
                                                }
                                        }

                                } else {
                                        msg = "I'm not sure what you wish me to do.\nAre you sure " + command.noun2( ) + " is open?\n";
                                }          

                        }
                        default -> {

                                msg =  player.takeObj( command, player.getLocation( ).getThings( ) ); 
                        }
               }
               return msg;
       }

       private String isGameOverYet( ContainerAltar altar, CmdObj command ){
                String msg = "";
                boolean altarNotNull = Objects.nonNull( altar ); 
                boolean isAltarHere = player.isThingHere( altar.getName( ) );
                boolean isAltarOpen = altar.isOpen( );
                boolean isThingHere = player.isThinginInventory( command.noun1( ) );

                if( altarNotNull && isAltarHere && isAltarOpen && isThingHere ){
                       msg = player.putObjInAltar( command, altar ); 
                       
                       if( altar.checkWin( )  == true  ){
                               msg = "You have completed your quest. Hurray!";
                        } else {
                                System.out.println("You have not completed your quest.  Keep trying.");
                        }
                } else {
                        msg = "Nothing happened.\n";
                }
                return msg;
       }


       private String processMove(CmdObj command ){
               String msg = "something failed\n";

               switch(command.noun1( ) ){
                       case "north" -> { msg = movePlayer(player, Direction.NORTH); }
                       case "south" -> { msg = movePlayer(player, Direction.SOUTH); }
                       case "east" -> { msg = movePlayer(player, Direction.EAST); }
                       case "west" -> { msg = movePlayer(player, Direction.WEST); }

               }
               return msg;

               

       }

       private String saveGame( ){
               String msg = "Saving Game";

               try {
                       FileOutputStream fos = new FileOutputStream("./Adv.sav");
                       ObjectOutputStream oos = new ObjectOutputStream(fos);
                       oos.writeObject( this );
                       oos.flush(  );
                       oos.close(  );
                       msg = "Game Saved";
               } catch (Exception e) {
                       msg = "Serialization error! Can't save data.\n"+
                               e.getClass(  ) + ": " + e.getMessage(  ) + "\n";  
               }

                return msg;
       }

       private String loadGame(  ){
               String msg = "Loading Game";


               try {
                       FileInputStream fis = new FileInputStream("./Adv.sav");
                       ObjectInputStream ois = new ObjectInputStream( fis );
                       Game loaded = ( Game ) ois.readObject(  );
                       this.map = loaded.map;
                       this.player = loaded.player;
                       //this.commands = loaded.commands;
                       ois.close(  );
                       msg = "\n---Game Loaded---\n";
               } catch (Exception e) {
                       msg = "Serialization error! Can't load data.\n"+
                               e.getClass(  ) + ": " + e.getMessage(  );  
               }

               return msg;
       }

       private String hint(  ){
               StringBuilder msg = new StringBuilder( ); 

               msg.append( "Try using go and a direction\nOr, try to look around\n" );
               msg.append( "\nIf you are taking something out of something,\n" );
               msg.append( "you might need to say what you are taking it from.\n" );

               return msg.toString( );
       }



}

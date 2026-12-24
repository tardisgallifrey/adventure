7/11/26
    -- changed ThingList, Treasure, Thing, and Game to begin getting ready for taking and dropping items.
7/12/26
    -- finished takeObj and dropObj.  Wrote transferObj.  Fixed architecture to ensure that all methods produce messages that return up the logic tree so that the Main method owns all message output.  
7/19/26
    -- added inventory feature to game and filled out showInventory() player method
    -- refactored runCommand(), processMove(), and processCommand() to allow for smoother command lookups and more flexible wording for player.
8/3/26
    -- added save and load features.
    -- added simple hint
8/23/26
    -- added ContainerThing for chests, sacks
    -- added open verb
8/29/26
    -- refactored from processCommand( verb, noun ) to processCommand( CmdObj command )
    -- added CmdObj object to pass verb noun ( and future words ) 
    -- fixed takeObject to return immediately upon null value in t object
8/30/26
    -- refactored Parser and Game to use vocabulary instead of command list.
9/04/26
    -- added one simple JUnit test, broke gradle
9/05/26
    -- worked with chatGPT, fixed build.gradle.kts 
    -- made some test changes to build.gradle.kts
9/08/26
    -- finished and tested Player.isThinginInventory(), isThinginRoom().
    -- two of three steps finished for isThingHere();
    -- stubs for Player.takeObj, Player.drop, Player.putInTo.
    -- added tests for working new methods.
9/13/26
    -- finished and tested Player.isThingHere(), openObject( )
    -- all player actions are now located in Player.
    -- Game calls Player to take actions.
9/19/26
    -- created processPreposition method in Game
    -- modified takeObj to take from containers
9/20/26
    -- finished putObjIntoWhat method of Player
    -- finished processPreposition method of Game
    -- modifed describe method of Room to alway show open containers
    -- modified README.md
    -- working on github workflow actions
10/03/26
    -- Github, released windows zip with bat file
10/04/26
    -- Changed to github repo only.  Codeberg does not work for releases.
    -- Pushed releases for .rpm, .deb, and Windows zip
    -- updated README and removed unnecessary files
10/10/26
    -- added closeObject( ) method, test, and action in Game.
    -- began construction of ContainerAltar class
    -- added tests to validate ContainerAltar constructor
12/24/26
    -- changed how to add things to altar to avoid confusion
    -- difference in writing one Thing produced a non-winnable game
    -- added quest in Main
    -- rewrote README
    -- tagged to V1.012/24/26
 

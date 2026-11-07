package com.tardisgallifrey.adventure;

import java.io.Serializable;
import java.util.Objects;

public class Thing implements Serializable{

        private String name;
        private String description;
        private boolean takable;
        private boolean movable;

        public Thing(String name, String description, boolean takable, boolean movable){
                this.name = name;
                this.description = description;
                this.takable = takable;
                this.movable = movable;

        }

        public String getName(){
                return this.name;
        }

        public String getDescription(){
                return this.description;
        }

        public boolean getTakable(  ){
                return this.takable;
        }

        public boolean getMovable(  ){
                return this. movable;
        }

        public String describe(){
                return " Here is a " + this.getName() + ": It is" +  this.getDescription();
        }

        @Override
        public boolean equals(Object o) {
                if (this == o) return true; // Check if they are the exact same memory reference
                if (o == null || getClass() != o.getClass()) return false; // Handle null/type mismatch
                Thing thing = (Thing) o;
                return Objects.equals( name, thing.name ) &&
                        Objects.equals( description, thing.description ) ; // Structural match
        }

        @Override
        public int hashCode() {
                return Objects.hash(name, description);
        }


}

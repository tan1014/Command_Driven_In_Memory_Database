package org.example.service;

//import jdk.internal.joptsimple.util.KeyValuePair;
import org.example.exception.InvalidCommandException;
import org.example.entity.Command;
import org.example.entity.CommandType;

import java.util.Locale;

//import static sun.security.pkcs.PKCS8Key.parseKey;

public class CommandService {
    public Command parse(String command){
        String[] arr = command.split(" ");
        CommandType type  = CommandType.valueOf(arr[0].toUpperCase());
        Command cmd = new Command();
        cmd.type = type;

        switch(type){
            case PUT: parsePut(arr, cmd);
            break;
            case GET, DELETE : parseKey(arr, cmd);
            break;
            case START , STOP , EXIT,  SHOW:
                break;
            default:
                throw new InvalidCommandException("Unknown command type");


        }
        return cmd;
    }

    private void parseKey(String[] arr, Command cmd) {
        try{
            int key = Integer.parseInt(arr[1]);
            Command.key = key;
        }catch(Exception e){
            throw new InvalidCommandException("Key value has to be numeric");
        }
    }


    void parsePut(String[] arr , Command command){
        try{
            parseKey(arr, command);
            String value = arr[2];
            command.rawValue = value;
            if(arr.length == 4){
                parseTtl(arr, command);
            }
        }catch(Exception e){
            throw new InvalidCommandException("PUT command is not found.");
        }
    }



    void parseTtl(String[] arr , Command command) {
        try {
            long ttl = Long.parseLong(arr[3]);
            command.ttl = ttl;
        } catch (Exception e) {
            throw new InvalidCommandException("TTl must be numerical");
        }
    }

}

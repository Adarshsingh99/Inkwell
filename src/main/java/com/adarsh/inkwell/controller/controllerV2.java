package com.adarsh.inkwell.controller;

import com.adarsh.inkwell.entity.inkEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping ("/inkwell")
public class controllerV2 {

    @GetMapping
    public List<inkEntry> getAll()
    {
        return null;
    }
    @PostMapping
    public boolean createEntry(@RequestBody inkEntry myEntry)
    {

        return true;
    }
    @GetMapping("/id/{myId}")
   public inkEntry getById(@PathVariable Long myId)
    {
           return null;
    }
    @DeleteMapping("/id/{myId}")
    public inkEntry deleteById(@PathVariable Long myId)
    {
       return null;
    }
    @PutMapping("/id/{myid}")
    public inkEntry updateById(@PathVariable Long myId , @RequestBody inkEntry myEntry)
    {
        return null;
    }
}

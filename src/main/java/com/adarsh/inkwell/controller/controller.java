package com.adarsh.inkwell.controller;

import com.adarsh.inkwell.entity.inkEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping ("/inkwell")
public class controller {

    private Map<Long , inkEntry> inkentries = new HashMap<>();

    @GetMapping
    public List<inkEntry> getAll()
    {
        return new ArrayList<>(inkentries.values());
    }
    @PostMapping
    public boolean createEntry(@RequestBody inkEntry myEntry)
    {
        inkentries.put(myEntry.getId(), myEntry);
        return true;
    }
    @GetMapping("/id/{myId}")
   public inkEntry getById(@PathVariable Long myId)
    {
        return inkentries.get(myId);
    }
    @DeleteMapping("/id/{myId}")
    public inkEntry deleteById(@PathVariable Long myId)
    {
        return inkentries.remove(myId);
    }
    @PutMapping("/id/{myid}")
    public inkEntry updateById(@PathVariable Long myId , @RequestBody inkEntry myEntry)
    {
         return inkentries.put(myId,myEntry);

    }
}

package com.Marvellous.MarvellousPortal.Controller;

import com.Marvellous.MarvellousPortal.Entity.BatchEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;

@RestController
@RequestMapping("/Batches")
public class BatchEntryController
{
    private HashMap<Long, BatchEntry> BatchEntrys = new HashMap<>();

    @GetMapping
    public ArrayList<BatchEntry> getAll()
    {

        return new ArrayList<>(BatchEntrys.values());
    }

    @PostMapping
    public String CreateEntry(@RequestBody BatchEntry MyEntry)
    {
        BatchEntrys.put(MyEntry.getId(), MyEntry);

        return "Batch Information get Successfully Inserted";
    }

    //http://localhost:8080/Batches/id/3
    @DeleteMapping("/id/{Myid}")
    public void DeleteById(@PathVariable("Myid") long Myid)
    {
        BatchEntrys.remove(Myid);
    }

    @PutMapping("/id/{Myid}")
    public void PutEntry(@PathVariable("Myid") long Myid,
                         @RequestBody BatchEntry MyEntry)
    {
        MyEntry.setId(Myid);
        BatchEntrys.put(Myid, MyEntry);
    }
}
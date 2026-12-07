package com.Fruit.Mango;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Laptop
{
    //Composition
    public Harddisk hobj;
    public RAM robj;

    public Laptop()
    {
        this.hobj = new Harddisk();
        this.robj = new RAM();
    }

    @GetMapping("Laptop")
    public String GetLaptop()
    {
        return "Laptop contains " + hobj.GetHarddisk() +" and  "+ robj.GetRAM();
    }
}

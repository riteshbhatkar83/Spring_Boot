package com.marvellous.SpringRoute;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LBBatch
{
    @GetMapping("LBBatch")
    public String DisplayLB()
    {
        return "**** LB is programing batch ****";
    }
}

package com.CI_CD.CI.CD_pipeline;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CIandCDPipelineController {

    @GetMapping("/")
    public String cicd(){
        return "yes cicd pipeline is working";
    }

}

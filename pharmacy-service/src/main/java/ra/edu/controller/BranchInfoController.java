package ra.edu.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BranchInfoController {

    @Value("${app.branch-name}")
    private String branchName;

    @Value("${app.hotline}")
    private String hotline;

    @GetMapping("/branch-info")
    public String getBranchInfo() {
        return "Chi nhánh: " + branchName + ", Hotline: " + hotline;
    }
}

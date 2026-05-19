package com.rbac.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/roles")
// REMOVE THIS LINE: @PreAuthorize("hasRole('ADMIN')")
public class RoleController {
    // Rest of your code remains the same
}
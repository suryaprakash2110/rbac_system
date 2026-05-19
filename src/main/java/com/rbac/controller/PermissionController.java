package com.rbac.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/permissions")
// REMOVE THIS LINE: @PreAuthorize("hasRole('ADMIN')")
public class PermissionController {
    // Rest of your code remains the same
}
package com.fullstackintern.store.controller;

import com.fullstackintern.store.entity.Store;
import com.fullstackintern.store.entity.User;
import com.fullstackintern.store.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;

    @GetMapping("/dashboard")
    public ResponseEntity<?> dashboard() { return ResponseEntity.ok(adminService.dashboardCounts()); }

    @GetMapping("/users")
    public List<User> users() {
        return adminService.listUsers(); }

    @GetMapping("/stores")
    public List<Store> stores() { return adminService.listStores(); }

    @PostMapping("/add-user")
    public ResponseEntity<?> addUser(@RequestBody User u) { var s=adminService.createUser(u); return ResponseEntity.ok(Map.of("id",s.getId())); }

    @PostMapping("/add-store")
    public ResponseEntity<?> addStore(@RequestBody Store s) { var r=adminService.createStore(s); return ResponseEntity.ok(Map.of("id",r.getId())); }
}

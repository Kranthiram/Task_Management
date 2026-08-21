package com. Task_Management.Controller;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org. springframework.web.bind.annotation. RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Task_Management.Entity.WorkFlow;
import com.Task_Management.Entity.WorkFlowTransaction;
import com.Task_Management.Enum.IssueStatus;
import com.Task_Management.Enum.Role;
import com.Task_Management.Service.WorkFlowService;

import lombok. RequiredArgsConstructor;

@RestController
@RequestMapping("/api/work_flows")
@RequiredArgsConstructor
public class WorkFlowController {

	@Autowired
	private WorkFlowService workflowService;

	@PostMapping("/create")
	public ResponseEntity<WorkFlow> createWorkFlow(
	        @RequestBody WorkFlow workFlow) {
	    return ResponseEntity.ok(workflowService.createWork(workFlow));
	}
	@GetMapping("/all")
	public ResponseEntity<List<WorkFlow>>getAllWork(){
	return ResponseEntity.ok(workflowService.listAll());

	}

	@GetMapping("/{id}")
	public ResponseEntity<WorkFlow>getWorkById(@PathVariable Long id){
	return ResponseEntity.ok(workflowService.getWorkById(id));
	}
	
	@GetMapping("/name/{name}")
	public ResponseEntity<Optional<WorkFlow>> getWorkByName(@PathVariable String name) {
	    return ResponseEntity.ok(workflowService.findByName(name));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteWork(@PathVariable Long id){
	workflowService.deleteWork(id);
	return ResponseEntity.ok("work deleted successfully");
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<WorkFlow>updateWork(@PathVariable Long id,
	@RequestBody WorkFlow update) {
	return ResponseEntity.ok(workflowService.updateWork(id, update));
	}
	
	@GetMapping("/{id}/transaction")
	public ResponseEntity<List<WorkFlowTransaction>>allowedTransactions(@PathVariable Long id,
												@RequestParam IssueStatus from) {
	return ResponseEntity.ok(workflowService.allowedTransactions(id, from));
	}
	
	
	@PostMapping("/{id}/validate_transactions")
	public ResponseEntity<Boolean>validateTransactions(@PathVariable Long id,
			@RequestParam IssueStatus from,
			@RequestParam IssueStatus to,
			@RequestBody Set<Role>userRole){
	return ResponseEntity.ok(workflowService. isTransactionAllowed(id, from, to, userRole));
	
}
}
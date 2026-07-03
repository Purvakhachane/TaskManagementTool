
package com.TaskManagementTool_b72.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TaskManagementTool_b72.Service.ReportService;

@RestController
@RequestMapping("/api/reports")

public class ReportController {
	
	@Autowired
	private ReportService reportService;
	
	
	
	@GetMapping("/burnDownData/{sprintId}")
	public ResponseEntity<Map<String,Object>>getBurnDownDataReport(@PathVariable Long sprintId){
		return ResponseEntity.ok(reportService.burnDownData(sprintId));
		
	}

	@GetMapping("/velocity/{sprintId}")
	public ResponseEntity<Map<String,Object>>getVelocityReport(@PathVariable Long sprintId){
		return ResponseEntity.ok(reportService.velocity(sprintId));
	}
	
	@GetMapping("/sprintReport/{sprintId}")
	public ResponseEntity<Map<String,Object>>getSprintReport(@PathVariable Long sprintId){
		return ResponseEntity.ok(reportService.sprintReport(sprintId));
	}
	
	@GetMapping("/epicReport/{sprintId}")
	public ResponseEntity<Map<String,Object>>getEpicReport(@PathVariable Long sprintId){
		return ResponseEntity.ok(reportService.epicProgressReport(sprintId));
	}
	@GetMapping("/workLoadReort/{sprintId}")
	public ResponseEntity<Map<String,Object>>getWorkLoadReport(@PathVariable Long sprintId){
		return ResponseEntity.ok(reportService.workLoadReport(sprintId));
	}
	@GetMapping("/flowDiagram/{sprintId}")
	public ResponseEntity<Map<String,Object>>getFlowDiagramAboutReport(@PathVariable Long sprintId){
		return ResponseEntity.ok(reportService.flowDiagramForReport(sprintId));
	}
}
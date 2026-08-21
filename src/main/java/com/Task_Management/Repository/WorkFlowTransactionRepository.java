package com.Task_Management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;
import com.Task_Management.Entity.WorkFlowTransaction;
import com.Task_Management.Enum.IssueStatus;

@Repository
public interface WorkFlowTransactionRepository extends JpaRepository<WorkFlowTransaction,Long> {

	List<WorkFlowTransaction>findByFromStatus(IssueStatus from);
	List<WorkFlowTransaction>findByToStatus(IssueStatus to);
	List<WorkFlowTransaction>findByWorkFlowIdAndFromStatus(Long workFlowId,IssueStatus fromStatus);
}

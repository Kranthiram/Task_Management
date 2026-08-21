package com.Task_Management.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task_Management.Entity.WorkFlow;
import com.Task_Management.Entity.WorkFlowTransaction;
import com.Task_Management.Enum.IssueStatus;
import com.Task_Management.Enum.Role;
import com.Task_Management.Repository.WorkFlowRepository;
import com.Task_Management.Repository.WorkFlowTransactionRepository;

import jakarta.transaction.Transactional;

@Service
public class WorkFlowService {

    @Autowired
    private WorkFlowRepository workFlowRepo;

    @Autowired
    private WorkFlowTransactionRepository workFlowTransactionRepo;

    @Transactional
    public WorkFlow createWork(WorkFlow wf) {

        if (wf.getTransaction() != null) {

            for (WorkFlowTransaction t : wf.getTransaction()) {
                t.setWorkFlow(wf);
            }
        }

        return workFlowRepo.save(wf);
    }

    public List<WorkFlow> listAll() {
        return workFlowRepo.findAll();
    }

    public WorkFlow getWorkById(Long id) {

        return workFlowRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("WorkFlow not found"));
    }

    public Optional<WorkFlow> findByName(String name) {
        return workFlowRepo.findByName(name);
    }

    @Transactional
    public void deleteWork(Long id) {

        if (!workFlowRepo.existsById(id)) {
            throw new RuntimeException("Workflow not found with id : " + id);
        }

        workFlowRepo.deleteById(id);
    }

    @Transactional
    public WorkFlow updateWork(Long id, WorkFlow update) {

        WorkFlow flow = getWorkById(id);

        flow.setName(update.getName());
        flow.setDescription(update.getDescription());

        flow.getTransaction().clear();

        if (update.getTransaction() != null) {

            for (WorkFlowTransaction t : update.getTransaction()) {

                t.setWorkFlow(flow);
                flow.getTransaction().add(t);
            }
        }

        return workFlowRepo.save(flow);
    }

    public List<WorkFlowTransaction> allowedTransactions(Long workFlowId,
                                                         IssueStatus fromStatus) {

        return workFlowTransactionRepo
                .findByWorkFlowIdAndFromStatus(workFlowId, fromStatus);
    }

    public boolean isTransactionAllowed(Long workFlowId,
                                        IssueStatus fromStatus,
                                        IssueStatus toStatus,
                                        Set<Role> userRole) {

        List<WorkFlowTransaction> transactions =
                workFlowTransactionRepo.findByWorkFlowIdAndFromStatus(workFlowId, fromStatus);

        for (WorkFlowTransaction t : transactions) {

            if (!t.getToStatus().equals(toStatus)) {
                continue;
            }

            if (t.getAllowedRole() == null || t.getAllowedRole().isEmpty()) {
                return true;
            }

            for (Role role : userRole) {

                if (t.getAllowedRole().contains(role)) {
                    return true;
                }
            }

            return false;
        }

        return false;
    }
}
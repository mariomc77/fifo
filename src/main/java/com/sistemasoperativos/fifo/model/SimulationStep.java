package com.sistemasoperativos.fifo.model;

import java.util.List;

public class SimulationStep {

    private int stepNumber;
    private int currentPage;
    private List<String> memoryState;
    private boolean pageFault;
    private String replacedPage;
    private String action;

    public SimulationStep() {
    }

    public SimulationStep(int stepNumber, int currentPage, List<String> memoryState,
                          boolean pageFault, String replacedPage, String action) {
        this.stepNumber = stepNumber;
        this.currentPage = currentPage;
        this.memoryState = memoryState;
        this.pageFault = pageFault;
        this.replacedPage = replacedPage;
        this.action = action;
    }

    public int getStepNumber() {
        return stepNumber;
    }

    public void setStepNumber(int stepNumber) {
        this.stepNumber = stepNumber;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public List<String> getMemoryState() {
        return memoryState;
    }

    public void setMemoryState(List<String> memoryState) {
        this.memoryState = memoryState;
    }

    public boolean isPageFault() {
        return pageFault;
    }

    public void setPageFault(boolean pageFault) {
        this.pageFault = pageFault;
    }

    public String getReplacedPage() {
        return replacedPage;
    }

    public void setReplacedPage(String replacedPage) {
        this.replacedPage = replacedPage;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }
}
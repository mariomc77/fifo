package com.sistemasoperativos.fifo.model;

import java.util.List;

public class SimulationResult {

    private int totalReferences;
    private int frames;
    private int pageFaults;
    private int hits;
    private double faultPercentage;
    private double hitPercentage;
    private List<SimulationStep> steps;
    private List<String> finalMemoryState;

    public SimulationResult() {
    }

    public SimulationResult(int totalReferences, int frames, int pageFaults, int hits,
                            double faultPercentage, double hitPercentage,
                            List<SimulationStep> steps, List<String> finalMemoryState) {
        this.totalReferences = totalReferences;
        this.frames = frames;
        this.pageFaults = pageFaults;
        this.hits = hits;
        this.faultPercentage = faultPercentage;
        this.hitPercentage = hitPercentage;
        this.steps = steps;
        this.finalMemoryState = finalMemoryState;
    }

    public int getTotalReferences() {
        return totalReferences;
    }

    public void setTotalReferences(int totalReferences) {
        this.totalReferences = totalReferences;
    }

    public int getFrames() {
        return frames;
    }

    public void setFrames(int frames) {
        this.frames = frames;
    }

    public int getPageFaults() {
        return pageFaults;
    }

    public void setPageFaults(int pageFaults) {
        this.pageFaults = pageFaults;
    }

    public int getHits() {
        return hits;
    }

    public void setHits(int hits) {
        this.hits = hits;
    }

    public double getFaultPercentage() {
        return faultPercentage;
    }

    public void setFaultPercentage(double faultPercentage) {
        this.faultPercentage = faultPercentage;
    }

    public double getHitPercentage() {
        return hitPercentage;
    }

    public void setHitPercentage(double hitPercentage) {
        this.hitPercentage = hitPercentage;
    }

    public List<SimulationStep> getSteps() {
        return steps;
    }

    public void setSteps(List<SimulationStep> steps) {
        this.steps = steps;
    }

    public List<String> getFinalMemoryState() {
        return finalMemoryState;
    }

    public void setFinalMemoryState(List<String> finalMemoryState) {
        this.finalMemoryState = finalMemoryState;
    }
}
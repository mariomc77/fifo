package com.sistemasoperativos.fifo.model;

public class SimulationForm {

    private int frames;
    private String pageSequence;

    public SimulationForm() {
        this.frames = 3;
        this.pageSequence = "7 0 1 2 0 3 0 4 2 3 0 3 2";
    }

    public SimulationForm(int frames, String pageSequence) {
        this.frames = frames;
        this.pageSequence = pageSequence;
    }

    public int getFrames() {
        return frames;
    }

    public void setFrames(int frames) {
        this.frames = frames;
    }

    public String getPageSequence() {
        return pageSequence;
    }

    public void setPageSequence(String pageSequence) {
        this.pageSequence = pageSequence;
    }
}
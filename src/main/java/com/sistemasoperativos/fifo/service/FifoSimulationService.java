package com.sistemasoperativos.fifo.service;

import com.sistemasoperativos.fifo.model.SimulationForm;
import com.sistemasoperativos.fifo.model.SimulationResult;
import com.sistemasoperativos.fifo.model.SimulationStep;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

@Service
public class FifoSimulationService {

    public SimulationResult simulate(SimulationForm form) {
        int frames = form.getFrames();
        List<Integer> pages = parsePageSequence(form.getPageSequence());

        List<Integer> memory = new ArrayList<>();
        Queue<Integer> fifoQueue = new LinkedList<>();
        List<SimulationStep> steps = new ArrayList<>();

        int pageFaults = 0;
        int hits = 0;

        for (int i = 0; i < pages.size(); i++) {
            int currentPage = pages.get(i);
            boolean pageFault;
            String replacedPage = "-";
            String action;

            if (memory.contains(currentPage)) {
                hits++;
                pageFault = false;
                action = "Acierto: la página " + currentPage + " ya se encontraba en memoria.";
            } else {
                pageFaults++;
                pageFault = true;

                if (memory.size() < frames) {
                    memory.add(currentPage);
                    fifoQueue.add(currentPage);
                    action = "Fallo de página: la página " + currentPage + " se carga en un marco libre.";
                } else {
                    Integer oldestPage = fifoQueue.poll();
                    replacedPage = String.valueOf(oldestPage);

                    int index = memory.indexOf(oldestPage);
                    memory.set(index, currentPage);
                    fifoQueue.add(currentPage);

                    action = "Fallo de página: se reemplaza la página " + oldestPage
                            + " porque fue la primera en entrar a memoria.";
                }
            }

            List<String> memoryState = buildMemoryState(memory, frames);

            steps.add(new SimulationStep(
                    i + 1,
                    currentPage,
                    memoryState,
                    pageFault,
                    replacedPage,
                    action
            ));
        }

        int totalReferences = pages.size();
        double faultPercentage = round((pageFaults * 100.0) / totalReferences);
        double hitPercentage = round((hits * 100.0) / totalReferences);
        List<String> finalMemoryState = steps.get(steps.size() - 1).getMemoryState();

        return new SimulationResult(
                totalReferences,
                frames,
                pageFaults,
                hits,
                faultPercentage,
                hitPercentage,
                steps,
                finalMemoryState
        );
    }

    public void validate(SimulationForm form) {
        if (form == null) {
            throw new IllegalArgumentException("El formulario no puede estar vacío.");
        }

        if (form.getFrames() <= 0) {
            throw new IllegalArgumentException("La cantidad de marcos debe ser mayor a cero.");
        }

        if (form.getFrames() > 10) {
            throw new IllegalArgumentException("Para mantener la visualización clara, use máximo 10 marcos.");
        }

        if (form.getPageSequence() == null || form.getPageSequence().trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar una secuencia de páginas.");
        }

        parsePageSequence(form.getPageSequence());
    }

    private List<Integer> parsePageSequence(String pageSequence) {
        List<Integer> pages = new ArrayList<>();
        String[] values = pageSequence.trim().split("\\s+");

        for (String value : values) {
            try {
                int page = Integer.parseInt(value);

                if (page < 0) {
                    throw new IllegalArgumentException("La secuencia no debe contener números negativos.");
                }

                pages.add(page);
            } catch (NumberFormatException exception) {
                throw new IllegalArgumentException("La secuencia solo debe contener números separados por espacios.");
            }
        }

        return pages;
    }

    private List<String> buildMemoryState(List<Integer> memory, int frames) {
        List<String> state = new ArrayList<>();

        for (int i = 0; i < frames; i++) {
            if (i < memory.size()) {
                state.add(String.valueOf(memory.get(i)));
            } else {
                state.add("-");
            }
        }

        return state;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
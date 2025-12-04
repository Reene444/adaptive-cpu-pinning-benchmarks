package com.reene4444.cpupinning.benchmarks;

import com.reene4444.cpupinning.core.CpuAffinity;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * Performance benchmarks for CPU pinning operations
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Benchmark)
@Warmup(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 10, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(1)
public class CpuPinningBenchmark {

    private Set<Integer> cpuSet;

    @Setup
    public void setup() {
        // Pin to CPUs 0-3 for consistency
        cpuSet = Set.of(0, 1, 2, 3);
        
        // Initial pinning
        CpuAffinity.pinThread(cpuSet);
    }

    /**
     * Benchmark: CPU pinning operation overhead
     */
    @Benchmark
    public void pinThread() {
        CpuAffinity.pinThread(cpuSet);
    }

    /**
     * Benchmark: Getting available CPU count
     */
    @Benchmark
    public int getAvailableCpuCount() {
        return CpuAffinity.getAvailableCpuCount();
    }

    /**
     * Benchmark: Without CPU pinning (baseline)
     */
    @Benchmark
    public long baselineComputation() {
        long sum = 0;
        for (int i = 0; i < 1000; i++) {
            sum += i * i;
        }
        return sum;
    }

    /**
     * Benchmark: With CPU pinning
     */
    @Benchmark
    public long pinnedComputation() {
        CpuAffinity.pinThread(cpuSet);
        long sum = 0;
        for (int i = 0; i < 1000; i++) {
            sum += i * i;
        }
        return sum;
    }

    /**
     * Run benchmarks
     */
    public static void main(String[] args) throws RunnerException {
        Options opt = new OptionsBuilder()
                .include(CpuPinningBenchmark.class.getSimpleName())
                .build();

        new Runner(opt).run();
    }
}


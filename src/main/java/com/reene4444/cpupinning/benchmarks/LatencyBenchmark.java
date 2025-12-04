package com.reene4444.cpupinning.benchmarks;

import com.reene4444.cpupinning.core.CpuAffinity;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * Latency benchmarks comparing pinned vs unpinned threads
 */
@BenchmarkMode({Mode.SampleTime, Mode.Throughput})
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@State(Scope.Thread)
@Warmup(iterations = 3, time = 2, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 2, timeUnit = TimeUnit.SECONDS)
@Fork(1)
public class LatencyBenchmark {

    private Set<Integer> pinnedCpus;
    private volatile long result;

    @Setup
    public void setup() {
        pinnedCpus = Set.of(0, 1);
    }

    /**
     * Baseline: No CPU pinning
     */
    @Benchmark
    public long baselineLatency() {
        result = 0;
        for (int i = 0; i < 10000; i++) {
            result += Math.sqrt(i);
        }
        return result;
    }

    /**
     * With CPU pinning: Should show reduced latency due to cache locality
     */
    @Benchmark
    public long pinnedLatency() {
        CpuAffinity.pinThread(pinnedCpus);
        result = 0;
        for (int i = 0; i < 10000; i++) {
            result += Math.sqrt(i);
        }
        return result;
    }

    public static void main(String[] args) throws RunnerException {
        Options opt = new OptionsBuilder()
                .include(LatencyBenchmark.class.getSimpleName())
                .build();

        new Runner(opt).run();
    }
}


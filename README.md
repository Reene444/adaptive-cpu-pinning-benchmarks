# Adaptive CPU Pinning Performance Benchmarks

This project contains JMH (Java Microbenchmark Harness) benchmarks to measure the performance impact of the adaptive-cpu-pinning framework.

## Prerequisites

- Java 17+
- Maven 3.6+

## Running Benchmarks

### Build the benchmark JAR

```bash
mvn clean package
```

### Run all benchmarks

```bash
java -jar target/benchmarks.jar
```

### Run specific benchmark

```bash
java -jar target/benchmarks.jar CpuPinningBenchmark
```

### Run with custom options

```bash
java -jar target/benchmarks.jar \
    -wi 5 -w 2s \
    -i 10 -r 2s \
    -f 3 \
    -tu ms \
    CpuPinningBenchmark
```

Options:
- `-wi`: Warmup iterations
- `-w`: Warmup time
- `-i`: Measurement iterations  
- `-r`: Measurement time
- `-f`: Fork count
- `-tu`: Time unit (ns, us, ms, s)

## Benchmark Classes

### CpuPinningBenchmark
- Measures CPU pinning operation overhead
- Compares computation with and without pinning
- Tests available CPU count retrieval

### LatencyBenchmark
- Compares latency between pinned and unpinned threads
- Measures cache locality benefits

## Expected Results

When running on Linux with proper permissions, you should see:

1. **CPU Pinning Overhead**: Minimal (< 1μs per pin operation)
2. **Latency Improvement**: 10-30% reduction in latency for CPU-bound tasks
3. **Cache Locality**: Better cache hit rates for pinned threads

## Notes

- Benchmarks require Linux for full CPU affinity support
- Some operations may require root/sudo permissions
- Results vary based on CPU architecture and system load

## Contributing

Feel free to add more benchmarks to measure specific use cases!


# 🤖 PHASE 6: OFFLINE AUTONOMY & LOCAL SLM
## Detailed Implementation Plan

### Overview
Phase 6 adds offline Small Language Model (SLM) capability to R.E.X., enabling full device autonomy without cloud dependency.

### Architecture

#### 1. SLM Integration Layer
- **MobileAI.kt** - Base SLM interface (abstracts model type)
- **TinyLlamaExecutor.kt** - TinyLlama 1B model (Snapdragon 695 optimized)
- **ModelLoader.kt** - On-device model loading & caching
- **InferenceEngine.kt** - Token generation & streaming

#### 2. Memory Integration
- Use Phase 5 CommandMemory for few-shot learning
- Use VoiceProfile for personalization
- Create **MemoryAugmentedPrompt.kt** for context enrichment

#### 3. Offline Mode Enhancement
- **OfflineCapabilities.kt** - Feature detection
- Fallback chain: Local SLM → Deterministic Router
- Memory-based context retrieval

#### 4. Performance Optimization
- Model quantization (INT8)
- Token caching
- Batch processing
- Memory pooling

#### 5. UI Components
- Model status indicator
- Offline mode toggle
- Performance metrics
- Model download progress

### Implementation Tasks (25 commits)

**Layer 1: Foundation (5 commits)**
1. Create SLM base interfaces
2. Create ModelLoader architecture
3. Create InferenceEngine skeleton
4. Add TinyLlama model descriptor
5. Create offline capability detector

**Layer 2: Model Integration (6 commits)**
6. TinyLlamaExecutor - model initialization
7. TinyLlamaExecutor - token generation
8. TinyLlamaExecutor - streaming inference
9. InferenceEngine - request handling
10. InferenceEngine - response formatting
11. ModelLoader - model caching strategy

**Layer 3: Memory Integration (4 commits)**
12. MemoryAugmentedPrompt - context retrieval
13. MemoryAugmentedPrompt - few-shot example building
14. MemoryAugmentedPrompt - personalization
15. CommandMemory integration for training

**Layer 4: Offline Router Enhancement (3 commits)**
16. OfflineCapabilities - feature detection
17. Enhanced DeterministicRouter with SLM fallback
18. HybridOrchestrator - local SLM support

**Layer 5: UI & Monitoring (4 commits)**
19. ModelStatusFragment - model info display
20. OfflineModuleIndicator - visual status
21. PerformanceMonitor - latency/accuracy tracking
22. ModelDownloadProgress - progress UI

**Layer 6: Integration & Testing (3 commits)**
23. MainActivity integration
24. AndroidManifest updates
25. Final verification & documentation

### File Structure (25 files)

```
app/src/main/java/com/personal/assistant/
├── core/
│   ├── ml/                              [NEW]
│   │   ├── SLMBrain.kt
│   │   ├── ModelLoader.kt
│   │   ├── InferenceEngine.kt
│   │   ├── TinyLlamaExecutor.kt
│   │   ├── OfflineCapabilities.kt
│   │   └── MemoryAugmentedPrompt.kt
│   ├── router/
│   │   ├── DeterministicRouter.kt       [UPDATED]
│   │   └── HybridOrchestrator.kt        [UPDATED]
│   └── ...
├── ui/
│   └── offline/                         [NEW]
│       ├── ModelStatusFragment.kt
│       ├── OfflineModuleIndicator.kt
│       └── PerformanceMonitor.kt
└── ...

app/src/main/res/
├── layout/
│   ├── fragment_model_status.xml        [NEW]
│   ├── view_offline_indicator.xml       [NEW]
│   └── dialog_model_download.xml        [NEW]
├── drawable/
│   └── ic_offline_mode.xml              [NEW]
└── values/
    └── strings_phase6.xml               [NEW]
```

### Dependencies
- TensorFlow Lite (~500KB)
- ONNX Runtime Mobile (~2MB)
- Model file: TinyLlama-1B (~1.5GB - optional download)

### Success Criteria
✅ Model loads in < 5 seconds
✅ Token generation: < 200ms per token
✅ Memory footprint: < 2GB (with model)
✅ Accuracy: 70%+ on command classification
✅ Zero crashes with offline fallback
✅ Atomic commits (25 total)

### Timeline: ~2 hours
- Commits: 25 (every 2 minutes)
- Total time: 50 minutes of commits + implementation

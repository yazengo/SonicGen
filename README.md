# SonicGen (声波生成器)

一个基于 Android 的多功能信号发生器应用，专为音频测试和调音设计。

## 🚀 功能特点

### 1. 正弦波发生器 (Sine Wave)
*   **频率范围**: 支持 1Hz - 20KHz 全频段调节。
*   **实时控制**: 通过滑块实时平滑调整频率。
*   **快捷预设**: 提供 440Hz (标准音高), 1kHz, 5kHz, 10kHz 等常用频点。

### 2. 扫频信号 (Sweep)
*   **自定义范围**: 可自由设置起始频率和结束频率。
*   **时间控制**: 支持设置扫频持续时间（秒）。
*   **线性扫描**: 产生平滑的线性频率变化信号，用于测试系统频响。

### 3. 噪声发生器 (Noise)
*   **白噪声 (White Noise)**: 全频段能量均匀的随机噪声。
*   **粉红噪声 (Pink Noise)**: 能量随频率增加而衰减（1/f），听感更平坦，常用于声场测试。

## 🛠️ 技术栈

*   **编程语言**: [Kotlin](https://kotlinlang.org/)
*   **UI 框架**: [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material3 Design)
*   **音频核心**: `AudioTrack` API
    *   使用独立后台线程进行 PCM 数据生成。
    *   低延迟流式播放 (`MODE_STREAM`)。
    *   纯算法生成波形，无需外部音频文件。
*   **导航**: Compose Navigation

## 📦 快速开始

1.  **环境要求**:
    *   Android Studio Hedgehog 或更高版本。
    *   JDK 17+。
    *   Android SDK API 34 (编译目标)。

2.  **构建与运行**:
    *   克隆或下载本项目。
    *   使用 Android Studio 打开项目根目录。
    *   等待 Gradle Sync 完成（会自动下载依赖）。
    *   连接 Android 真机或启动模拟器。
    *   点击运行 (Run 'app')。

## 📝 注意事项

*   **音量警告**: 生成的测试信号（特别是高频和噪声）能量较大，请在播放前调低设备音量，以免损伤听力或设备。
*   **后台播放**: 当前版本在应用退到后台时会自动停止播放，以节省电量。

## 📄 许可证

MIT License

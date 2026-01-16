package simulationCore.basics;

import java.util.ArrayList;
import java.util.List;

public class PhysicalMemory {
    private final List<Frame> frames;
    private final int frameSize;

    public PhysicalMemory(int frameCount, int frameSize) {
        this.frameSize = frameSize;
        this.frames = new ArrayList<>(frameCount);
        for (int i = 0; i < frameCount; i++) {
            frames.add(new Frame(i));
        }
    }

    public Frame getFrame(int id) {
        if (id < 0 || id >= frames.size()) return null;
        return frames.get(id);
    }

    public List<Frame> getFrames() {
        return frames;
    }

    public int findFreeFrameId() {
        for (Frame f : frames) {
            if (f.isFree()) {
                return f.getId();
            }
        }
        return -1;
    }

    public void loadPageIntoFrame(Page page, int frameId, int timestamp) {
        Frame f = getFrame(frameId);
        if (f != null) {
            f.setPage(page, timestamp);
        }
    }

    public Page evictFrame(int frameId) {
        Frame f = getFrame(frameId);
        if (f == null) return null;

        Page evicted = f.getPage();
        f.clear();
        return evicted;
    }

    public int findFrameContainingPage(int pageId) {
        for (Frame f : frames) {
            if (!f.isFree() && f.getPage().getId() == pageId) {
                return f.getId();
            }
        }
        return -1;
    }

    public int getFrameCount() {
        return frames.size();
    }

    public int getFrameSize() {
        return frameSize;
    }

    public int calculatePhysicalAddress(int frameId, int offset) {
        if (frameId < 0 || frameId >= frames.size()) return -1;
        if (offset < 0 || offset >= frameSize) return -1;
        return (frameId * frameSize) + offset;
    }
}
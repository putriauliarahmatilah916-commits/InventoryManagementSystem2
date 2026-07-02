package utils;

import java.util.Stack;
import java.util.function.Consumer;

public class UndoManager<T> {

    private Stack<T> history = new Stack<>();
    private Consumer<T> undoAction;

    public UndoManager(Consumer<T> undoAction) {
        this.undoAction = undoAction;
    }

    // simpan data sebelum perubahan
    public void saveState(T state) {
        history.push(state);
    }

    // undo terakhir
    public void undo() {
        if (!history.isEmpty()) {
            T lastState = history.pop();
            undoAction.accept(lastState);
        } else {
            System.out.println("Tidak ada data untuk di-undo");
        }
    }
}
package mission.util;

import java.io.File;
import java.io.IOException;
import java.util.List;

public abstract class CsvReader<T> {
    public abstract List<T> read(File filePath) throws IOException;
}

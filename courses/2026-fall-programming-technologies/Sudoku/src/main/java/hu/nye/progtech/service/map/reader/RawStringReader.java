package hu.nye.progtech.service.map.reader;

import hu.nye.progtech.service.exceptions.MapReaderException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RawStringReader implements MapReaderInterface {

    private final String rawString;

    public RawStringReader(String rawString) {
        this.rawString = rawString;
    }

    @Override
    public List<String> readMap() {
        return rawString.lines().toList();
    }
}

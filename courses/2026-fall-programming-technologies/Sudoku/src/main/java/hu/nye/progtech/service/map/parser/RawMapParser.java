package hu.nye.progtech.service.map.parser;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RawMapParser {

    private final static Logger LOGGER = LoggerFactory.getLogger(MapParser.class.getName());

    public RawMapParser() {
    }

    public String getRawMap(int[][] map) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < map.length; i++) {
            if (i > 0) sb.append("\n");

            for (int j = 0; j < map[i].length; j++) {
                sb.append(map[i][j]);
            }
        }

        return sb.toString();
    }
}

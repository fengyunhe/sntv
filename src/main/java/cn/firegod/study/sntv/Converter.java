package cn.firegod.study.sntv;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;

public class Converter {

    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static long lastTime = 0L;
    private static String cacheJson = null;

    public static String convert() throws IOException {
        String json = null;
        if (System.currentTimeMillis() - lastTime < 86400000L) {
            json = useLocalCache();
        } else {
            try {
                json = getRespBody();
                lastTime = System.currentTimeMillis();
                cacheJson = json;
                System.out.println(json);
            } catch (IOException e) {
                e.printStackTrace();
                json = useLocalCache();
            }
        }
        JsonNode jsonNode = objectMapper.readTree(json);
        JsonNode data = jsonNode.get("data");
        StringBuilder sb = new StringBuilder("#EXTM3U\n");
        for (JsonNode item : data.get("items")) {
            String channelKey = item.get("channelKey").textValue();
            String channelName = item.get("channelName").textValue();
            String playUrl = item.get("playUrl").textValue();
            String type = item.get("type").textValue();
            sb.append("#EXTINF:-1 tvg-id=\"").append(channelKey).append("\" tvg-name=\"").append(channelName).append("\" group-title=\"").append(type).append("\",").append(channelName).append("\n").append(playUrl).append("\n");
        }
        return sb.toString();
    }

    private static String useLocalCache() throws IOException {
        return cacheJson;
    }

    private static String getRespBody() throws IOException {
        HttpURLConnection connection = null;
        try {
            connection = (HttpURLConnection) new java.net.URL("http://shanxiunicom.livehot.wasu.tv/weekhot_cs2/interfaces/liveChannel.do").openConnection();
            connection.setRequestMethod("GET");
            connection.connect();
            //get response body
            return new String(connection.getInputStream().readAllBytes(), Charset.defaultCharset());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}

package com.mycompany.server;

import static spark.Spark.*;

public class StatsAPI {

    public static void start(MetricsCollector metricsCollector) {
        port(4567); // hoặc port bạn đang dùng
        get("/stats", (req, res) -> {
            res.type("application/json");
            return metricsCollector.toJson();
        });
    }
}

package com.th.cmu.UPBEAT.parser;
import com.th.cmu.UPBEAT.model.*;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigurationReader {

    private String getProperty(String key) throws IOException {
        Properties properties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.txt")) {
            if (input == null) {
                throw new IOException("config.txt not found in classpath");
            }
            properties.load(input);
        } catch (IOException e) {
            e.printStackTrace();
            throw new IOException("Failed to load config.txt", e);
        }
        return properties.getProperty(key);
    }

    public long m() throws IOException { return Integer.parseInt(getProperty("m")); }
    public long n() throws IOException { return Integer.parseInt(getProperty("n")); }
    public long initPlanMin() throws IOException { return Integer.parseInt(getProperty("init_plan_min")); }
    public long initPlanSec() throws IOException { return Integer.parseInt(getProperty("init_plan_sec")); }
    public long initBudget() throws IOException { return Integer.parseInt(getProperty("init_budget")); }
    public long initCenterDep() throws IOException { return Integer.parseInt(getProperty("init_center_dep")); }
    public long planRevMin() throws IOException { return Integer.parseInt(getProperty("plan_rev_min")); }
    public long planRevSec() throws IOException { return Integer.parseInt(getProperty("plan_rev_sec")); }
    public long revCost() throws IOException { return Integer.parseInt(getProperty("rev_cost")); }
    public long maxDep() throws IOException { return Integer.parseInt(getProperty("max_dep")); }
    public long interestPct() throws IOException { return Integer.parseInt(getProperty("interest_pct")); }
}

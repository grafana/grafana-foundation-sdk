package customquery;

import com.grafana.relocated.jackson.core.JsonProcessingException;
import com.grafana.foundation.cog.variants.Registry;
import com.grafana.foundation.dashboard.Dashboard;
import com.grafana.foundation.dashboard.DashboardBuilder;
import com.grafana.foundation.timeseries.TimeseriesPanelBuilder;

public class Main {
    public static void main(String[] args) {
        Registry.registerDataquery("custom-query", CustomQuery.class);

        Dashboard dashboard = new DashboardBuilder("[Example] Custom query").
                uid("example-custom-query").
                withPanel(new TimeseriesPanelBuilder().
                    title("Sample panel").
                    withTarget(new customquery.CustomQueryBuilder("query-here"))
                ).
                build();

        try {
            System.out.println(dashboard.toJSON());
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
    }
}

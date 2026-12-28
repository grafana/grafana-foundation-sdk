# Examples

This folder contains a collection of Grafana dashboards written in Java.

Each example showcases different aspects of building dashboards as code:

* [`alert-rule`](./alert-rule): definition and usage of alert rule and rule group types
* [`custom-panel`](./custom-panel): definition and usage of a _custom_ Panel type
* [`custom-query`](./custom-query): definition and usage of a _custom_ Query type
* [`grafana-agent-overview`](./grafana-agent-overview):
    * reproduction of the "Grafana Agent Overview" dashboard from
      the [Grafana Agent integration](https://grafana.com/docs/grafana-cloud/monitor-infrastructure/integrations/integration-reference/integration-grafana-agent/)
      available in Grafana Cloud.
    * dashboard variables
    * `table` panels
    * `timeseries` panels
    * `prometheus` queries
* [`linux-node-overview`](./linux-node-overview):
    * reproduction of the "Grafana Agent Overview" dashboard from
      the [Linux Server integration](https://grafana.com/docs/grafana-cloud/monitor-infrastructure/integrations/integration-reference/integration-linux-node/#dashboards)
      available in Grafana Cloud.
    * dashboard variables
    * dashboard links
    * `stat` panels
    * `table` panels
    * `timeseries` panels
    * `prometheus` queries
* [`red-method`](./red-method):
    * example of a dashboard following
      the [RED method](https://grafana.com/blog/2018/08/02/the-red-method-how-to-instrument-your-services/#the-red-method)

## Running the examples

The examples don't ship a Gradle wrapper: install a JDK (17 or newer) and [Gradle](https://gradle.org/install/) yourself.
They are built and run in CI with Gradle 8.14.6 (the version pinned in `devbox.json`).

Each example depends on the published `com.grafana:grafana-foundation-sdk` artifact from Maven Central. From an example's folder:

```console
$ gradle run
```

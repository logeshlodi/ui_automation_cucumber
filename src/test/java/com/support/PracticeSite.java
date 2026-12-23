package com.support;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.SimpleFileServer;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;

/**
 * Serves src/test/resources/practice-site over HTTP on a free local port.
 *
 * <p>Public demo sites go down, change their markup and rate-limit CI runners. Bundling the
 * practice pages makes every browser lesson repeatable, offline and fast. It uses the JDK's
 * built-in {@link SimpleFileServer} (Java 18+), so no extra dependency is needed.
 */
public final class PracticeSite {
    private static HttpServer server;

    private PracticeSite() {
    }

    /**
     * Starts the server once per test run. When the browser runs on this machine the server only
     * listens on the loopback address. When a browser in Docker needs to reach it (for example
     * through host.docker.internal), it listens on all interfaces instead.
     */
    public static synchronized URI start(String advertisedHost) {
        boolean loopbackOnly = "127.0.0.1".equals(advertisedHost) || "localhost".equals(advertisedHost);
        if (server == null) {
            InetSocketAddress address = loopbackOnly
                    ? new InetSocketAddress(InetAddress.getLoopbackAddress(), 0)
                    : new InetSocketAddress(0);
            server = SimpleFileServer.createFileServer(
                    address,
                    siteRoot(),
                    SimpleFileServer.OutputLevel.NONE);
            server.start();
        }
        return URI.create("http://%s:%d/".formatted(advertisedHost, server.getAddress().getPort()));
    }

    public static synchronized void stop() {
        if (server != null) {
            server.stop(0);
            server = null;
        }
    }

    private static Path siteRoot() {
        URL root = PracticeSite.class.getResource("/practice-site");
        if (root == null) {
            throw new IllegalStateException("practice-site resources are missing from the test classpath.");
        }
        try {
            return Path.of(root.toURI());
        } catch (URISyntaxException exception) {
            throw new IllegalStateException("Unable to locate the practice-site folder.", exception);
        }
    }
}

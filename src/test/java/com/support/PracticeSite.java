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

    public static synchronized URI start() {
        if (server == null) {
            server = SimpleFileServer.createFileServer(
                    new InetSocketAddress(InetAddress.getLoopbackAddress(), 0),
                    siteRoot(),
                    SimpleFileServer.OutputLevel.NONE);
            server.start();
        }
        return URI.create("http://127.0.0.1:%d/".formatted(server.getAddress().getPort()));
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

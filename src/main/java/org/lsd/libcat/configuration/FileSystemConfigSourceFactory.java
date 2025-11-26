/*
    This file is part of libcat
    Copyright (C) MMXXV Lowbrow Software Development

    libcat is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    libcat is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with libcat.  If not, see <http://www.gnu.org/licenses/>.
 */
package org.lsd.libcat.configuration;

import io.smallrye.config.ConfigSourceContext;
import io.smallrye.config.ConfigSourceFactory;
import io.smallrye.config.PropertiesConfigSource;
import org.eclipse.microprofile.config.spi.ConfigSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOError;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.ResourceBundle;

/**
 * A factory that instantiates a file system based configuration source handler.
 *
 * <p>This class allows to annotate properties in other classes to set their values with the ones contained in a
 * properties file located everywhere in the local file system.</p>
 *
 * @author mnatoni
 * @version 0.8.0
 * @see <a href="https://smallrye.io/smallrye-config/Main/config-sources/factories/>Config Source Factory</a>
 * @since 0.8.0
 */
public class FileSystemConfigSourceFactory implements ConfigSourceFactory {

    /**
     * The logger.
     */
    private static final Logger L = LoggerFactory.getLogger(FileSystemConfigSourceFactory.class);

    /**
     * The key to find the Maven project group identifier in the application properties.
     */
    private static final String K_GID = "project.group.id";

    /**
     * The suffix of the key of the system property with the path to the folder with the profile configurations.
     */
    private static final String K_HOME_DIR = "home.dir";

    /**
     * The name of the folder containing the properties files.
     */
    private static final String F_CFG = "cfg";

    /**
     * Extension of the file with the properties.
     */
    private static final String EXT_PROPERTIES = "properties";

    /**
     * The ordinal of the file system configuration source in the list of the configuration sources: Enough high to
     * do not step on any toes.
     */
    private static final Integer ORDINAL = 5000;

    /**
     * Instantiates the configuration source.
     *
     * @param context {@link ConfigSourceContext} the context of the configuration sources
     * @return {@link Iterable} a collection of configuration sources (actually only one)
     * @throws IllegalArgumentException when one of the configuration source generation step fails
     */
    @Override
    public Iterable<ConfigSource> getConfigSources(ConfigSourceContext context) {
        // retrieves the project group identifier, to prefix the home directory property key
        ResourceBundle r = ResourceBundle.getBundle("application");
        String gid = r.getString(K_GID);

        // gets the property with the path to the home directory
        String key = String.join(".", gid, K_HOME_DIR);
        L.debug("Reading the path to the home directory from property with key {}", key);
        final String folder = System.getProperty(key);
        if (folder == null) {
            L.error("Configuration panic: No property with key {}", K_HOME_DIR);
            throw new IllegalStateException("Configuration panic.");
        }

        // builds a safe path (a path that can be resolved as an absolute URL)
        final String cid = context.getValue("context.id").getValue();
        String filename = String.format("%s.%s", cid, EXT_PROPERTIES);
        Path path = Paths.get(folder).resolve(F_CFG).resolve(filename).toAbsolutePath().normalize();

        // tries to build the absolute URL
        URL url;
        try {
            url = path.toUri().toURL();
        } catch (IOError | IllegalArgumentException | MalformedURLException e) {
            L.error("Configuration panic: Malformed configuration file URL: {}", path);
            throw new IllegalStateException("Configuration panic.");
        }

        L.info("Configuration will be read from {}", url);

        // creates the configuration source
        try {
            return Collections.singletonList(new PropertiesConfigSource(url, ORDINAL));
        } catch (IOException e) {
            L.error("Configuration panic: Trouble in configuration source listing: {}", e.getMessage());
            throw new IllegalStateException("Configuration panic.");
        }

    } // getConfigSources()

} // FileSystemConfigSourceFactory

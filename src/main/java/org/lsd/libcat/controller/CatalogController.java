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
package org.lsd.libcat.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.lsd.libcat.model.Catalog;
import org.lsd.libcat.repository.CatalogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.OffsetDateTime;
import java.util.List;

/**
 * Controller for the catologs
 */
@Path("catalog")
public class CatalogController {

    /**
     * The logger.
     */
    private static final Logger L = LoggerFactory.getLogger(CatalogController.class);

    /**
     * A reference to the catalog repository,
     */
    @Inject
    private CatalogRepository catalogRepository;

    /**
     * Creates a new catalog in the database.
     *
     * @param catalog {@link Catalog} the catalog to create
     * @return {@link Catalog} the created catalog
     */
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Catalog post(Catalog catalog) {
        L.info("Creating catalog with name {}", catalog.getName());
        if (catalog.getOwner() == null)
            catalog.setOwner("OWNER");  // TODO: This value comes from the authentication
        return catalogRepository.create(catalog);
    } // post()

    /**
     * Gets one or more catalogs in the database.
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Catalog> get(@QueryParam("name") String name) {
        return null;
    }


} // CatalogController

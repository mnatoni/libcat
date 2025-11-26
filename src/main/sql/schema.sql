-- A tenant is a person who occupies land or property rented from a landlord. Or an area of a database rented from an
-- administrator. In this area, a tenant can create almost any number of catalogs.
CREATE TABLE tenants (

    -- The username of the tenant (used to log in).
    username VARCHAR(32) NOT NULL,

    -- How the tenant name is displayed in the application.
    display VARCHAR(128) NULL,

    -- When the tenant has been created
    cts TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    -- Flag that determines if the tenant can log in or not.
    active BOOLEAN NOT NULL DEFAULT 'true',

    -- Flag that determines if the tenant can create, enable or disable other tenants.
    admin BOOLEAN NOT NULL DEFAULT 'false',

    -- Constraints.
    CONSTRAINT pk_tenants PRIMARY KEY (username)
    );

-- List of all the passwords used by all the tenants, useful to avoid the reuse of the credentials.
CREATE TABLE passwords (

    -- The tenant the password belongs to.
    tenant VARCHAR(32) NOT NULL,

    -- When the password has been created.
    cts TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP,

    -- The SHA 1 digest of the password
    string CHAR(40) NOT NULL,

    CONSTRAINT pk_passwords  PRIMARY KEY (tenant, cts),
    CONSTRAINT fk_password_1 FOREIGN KEY (tenant) REFERENCES tenants(username) ON UPDATE CASCADE ON DELETE SET NULL
    );

-- Journal of the attempts to log in. Used to lock down tenants after too many failed attempts.
CREATE TABLE attempts (

    -- The tenant that attempts to log in.
    tenant VARCHAR(32) NOT NULL,

    -- When the attempt has been done.
    cts TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    -- The IP address where the connection attempt came from.
    address VARCHAR(15) NOT NULL,

    -- Flag that determines if the attempt has been successful or not.
    valid  BOOLEAN     NOT NULL DEFAULT 'false',

    -- Constraints.
    CONSTRAINT pk_attempts   PRIMARY KEY (tenant, cts),
    CONSTRAINT fk_attempts_1 FOREIGN KEY (tenant) REFERENCES tenants(username) ON UPDATE CASCADE ON DELETE SET NULL
    );

-- A catalog is a coherent list of items.
CREATE TABLE catalogs (

    -- The name of the catalog.
    name VARCHAR(32) NOT NULL,

    -- The tenant who owns the catalog.
    owner VARCHAR(32) NOT NULL,

    -- How the tenant name is displayed in the application.
    display VARCHAR(128) NULL,

    -- When the catalog has been created.
    cts TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    -- Where the catalog physically resides.
    location VARCHAR(128) NULL,

    -- Flag that determines if the catalog can currently be used.
    active BOOLEAN NOT NULL DEFAULT 'true',

    -- Flag that determines if the catalog can be referred by other tenants.
    shared BOOLEAN NOT NULL DEFAULT 'true',

    -- Constraints.
    CONSTRAINT pk_catalogs   PRIMARY KEY (name, owner),
    CONSTRAINT fk_catalogs_1 FOREIGN KEY (owner) REFERENCES tenants(username) ON UPDATE CASCADE ON DELETE SET NULL
    );

-- A range is a group of bays next to each other (see below).
CREATE TABLE ranges (

    -- The name or the code of the range.
    name VARCHAR(32) NOT NULL,

    -- The catalog the range belongs to.
    catalog VARCHAR(32) NOT NULL,

    -- An not so short optional description of the position of the range.
    position VARCHAR(256) NULL,

    -- Flag that determines if the range is currently used.
    active BOOLEAN NOT NULL DEFAULT 'true',

    -- Constraints.
    CONSTRAINT pk_ranges   PRIMARY KEY (name, catalog),
    CONSTRAINT fk_ranges_1 FOREIGN KEY (catalog) REFERENCES catalogs(name) ON UPDATE CASCADE ON DELETE SET NULL
    );

--  A bay is a group of shelves stacked vertically (see below).
CREATE TABLE bays (

    -- The name or the code of the bay.
    name VARCHAR(32) NOT NULL,

    --
    range VARCHAR(32) NOT NULL,

)


-- An item is an object contained in a catalog: It can be a book, a music album or anything else have some relevance in
-- a library.
CREATE TABLE items (

    -- The unique identifier of the item.
    oid CHAR(16) NOT NULL,

    -- Name of the catalog the item belongs to.
    catalog VARCHAR(32) NOT NULL,

    --
    cts       TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    published TIMESTAMP    NULL,
    title     VARCHAR(512) NOT NULL,
    medium    CHAR(1)      NOT NULL,
    language  CHAR(2)      NULL,
    position  VARCHAR(16)  NULL,
    lender    VARCHAR(64)  NULL,
    active    BOOLEAN      NOT NULL DEFAULT 'true',
    metadata  JSON         NULL,
    image     BLOB         NULL,

    CONSTRAINT pk_items   PRIMARY KEY (oid),
    CONSTRAINT fk_items_1 FOREIGN KEY (name, owner)
        REFERENCES catalogs(name, owner)  ON UPDATE CASCADE ON DELETE SET NULL
    );

CREATE TABLE holders (
    name     VARCHAR(128) NOT NULL,
    active   BOOLEAN      NOT NULL DEFAULT 'true',
    metadata JSON         NOT NULL,
    
    CONSTRAINT pk_holders PRIMARY KEY (name)
    );

CREATE TABLE involvements (
    id      INTEGER NOT NULL,
    display VARCHAR(16) NOT NULL,

    CONSTRAINT pk_involvements PRIMARY KEY (id)
    );

CREATE TABLE holders_for_items (
    item        CHAR(16)     NOT NULL,
    holder      VARCHAR(128) NOT NULL,
    involvement VARCHAR(8)   NOT NULL,

    CONSTRAINT pk_holders_for_items   PRIMARY KEY (item, holder),
    CONSTRAINT fk_holders_for_items_1 FOREIGN KEY (item)
        REFERENCES items(oid) ON UPDATE CASCADE ON DELETE SET NULL,
    CONSTRAINT fk_holders_for_items_2 FOREIGN KEY (holder)
        REFERENCES holders(name) ON UPDATE CASCADE ON DELETE SET NULL,
    CONSTRAINT fk_holders_for_items_3 FOREIGN KEY (involvement)
        REFERENCES involvements(id) ON UPDATE CASCADE ON DELETE SET NULL
    );

CREATE TABLE loans (
    item     CHAR(16)     NOT NULL,
    sts      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    ets      TIMESTAMP    NULL,
    borrower VARCHAR(64)  NOT NULL,
    notes    VARCHAR(256) NULL,

    CONSTRAINT pk_loans   PRIMARY KEY (item, sts),
    CONSTRAINT fk_loans_1 FOREIGN KEY (item)
        REFERENCES items(oid) ON UPDATE CASCADE ON DELETE SET NULL
    );

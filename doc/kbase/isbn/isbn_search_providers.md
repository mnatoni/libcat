# ISBN Search Providers

According to [Wikipedia](https://en.wikipedia.org/wiki/ISBN) "The International Standard Book Number (ISBN) is a
numeric commercial book identifier that is intended to be unique". A number of ISBN databases exist online: This
document briefly describes some of them with pros, cons and their user and/or programmatic interfaces.

## ISBN Search

[**ISBN Search**](https://isbnsearch.org/) is a web interface to the **ISBNdb** (see below): It allows apparently
infinite requests but, as would it expected, the responses are in HTML format (one of the is available in
the ```responses``` subdirectory). The request format is very simple:

```console
$ curl --request GET \
       --url https://isbnsearch.org/isbn/<isbn> \
       --output isbnsearch.org.html
```

## ISBNdb

[**ISBNdb**](https://isbndb.com/) offers a powerful but expensive API. The web interface is just the front-end to the
API and is enough tricky to use to not be under consideration.

## Book Finder

[**Book Finder**](https://www.bookfinder.com/isbn_search/) is very similar to **ISBN Search** and the request format
too is quite identical but the service requires
a [token](https://docs.aws.amazon.com/waf/latest/developerguide/waf-tokens.html) to distinguish legitimate user sessions
from malicious ones.




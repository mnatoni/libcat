<%@ page language="java" import="java.util.*" %>
<%@ page import = "java.util.ResourceBundle" %>
<%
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
    ResourceBundle r = ResourceBundle.getBundle("application");
    String name = r.getString("project.name");
    String description = r.getString("project.description");
    String version = r.getString("project.version");
    String url = r.getString("project.url");
    String year = r.getString("project.copyright.year");
 %>
<!DOCTYPE html>
<html lang="en">
	<head>
  		<meta charset="utf-8">
  		<title><%= name %> | Welcome</title>
  		<meta name="description" content="<%= description %>">
  		<meta name="author" content="Steno">
  	</head>
  	<body>
  	    <img style="float: left; margin: 24px;" src="./images/logo.png"/>
  	    <div style="float: left">
            <h1 style="margin: 4px;"><%= name %></h1>
            <h2 style="margin: 4px;"><%= description %></h2>
            <h3 style="margin: 4px;"><%= version %></h3>
            <h4 style="margin: 4px;">
                Copyright &copy; <span style="font-variant: small-caps;"><%= year %></span> Lowbrow Software Development
            </h4>
            <p style="margin: 2px;">
                For more information, see the <a href="<%= url %>">project web page</a>. Also, you can obtain the <a
                href="https://www.openapis.org/">OpenAPI</a> online specifications of the REST web services produced by
                this application <a href="./swagger-ui/index.html">here</a>.
            </p>
        </div>
        <div style="float: left">
            <p>
                <%= name %> is free software: you can redistribute it and/or modify it under the terms of the GNU
                General Public License as published by the Free Software Foundation, either version 3 of the License, or
                (at your option) any later version.<br/>
                <%= name %> is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
                the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU General Public
                License for more details.<br/>
                You should have received a copy of the GNU General Public License along with libcat.  If not, see <a
                href="http://www.gnu.org/licenses/">here</a>.
            </p>
		</div>
	</body>
</html>
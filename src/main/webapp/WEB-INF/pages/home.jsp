<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.shopease.model.Product" %>
<%@ include file="header.jsp" %>

<%
    List<Product> nike = (List<Product>) request.getAttribute("nike");
    List<Product> adidas = (List<Product>) request.getAttribute("adidas");
    List<Product> jordan = (List<Product>) request.getAttribute("jordan");
    List<Product> puma = (List<Product>) request.getAttribute("puma");
    List<Product> nb = (List<Product>) request.getAttribute("nb");
%>

<section class="netflix-hero">
    <div class="netflix-hero-content">
        <span class="hero-badge">Premium Sneaker Store</span>
        <h1>Step Into Style</h1>
        <p>Explore Nike, Adidas, Jordan, Puma and New Balance collections in one place.</p>

        <div class="hero-actions">
            <a class="netflix-btn primary" href="${pageContext.request.contextPath}/products">Shop Now</a>
            <a class="netflix-btn secondary" href="#collections">View Collections</a>
        </div>
    </div>
</section>

<section id="collections" class="netflix-home">

    <div class="brand-row">
        <div class="row-head">
            <h2>Nike Collection</h2>
            <a href="${pageContext.request.contextPath}/products?search=Nike">View All</a>
        </div>

        <div class="netflix-row">
            <% if (nike != null && !nike.isEmpty()) {
                for (Product p : nike) { %>

                <div class="netflix-card">
                    <a href="${pageContext.request.contextPath}/products?id=<%= p.getId() %>">
                        <img src="${pageContext.request.contextPath}/images/products/<%= p.getMainImage() %>" alt="<%= p.getName() %>">
                        <div class="netflix-card-info">
                            <h3><%= p.getName() %></h3>
                            <p>Nike Premium Sneakers</p>
                            <strong>Rs. <%= p.getPrice() %></strong>
                        </div>
                    </a>
                </div>

            <%  }
            } else { %>
                <p class="empty-row">No Nike shoes found.</p>
            <% } %>
        </div>
    </div>

    <div class="brand-row">
        <div class="row-head">
            <h2>Adidas Collection</h2>
            <a href="${pageContext.request.contextPath}/products?search=Adidas">View All</a>
        </div>

        <div class="netflix-row">
            <% if (adidas != null && !adidas.isEmpty()) {
                for (Product p : adidas) { %>

                <div class="netflix-card">
                    <a href="${pageContext.request.contextPath}/products?id=<%= p.getId() %>">
                        <img src="${pageContext.request.contextPath}/images/products/<%= p.getMainImage() %>" alt="<%= p.getName() %>">
                        <div class="netflix-card-info">
                            <h3><%= p.getName() %></h3>
                            <p>Adidas Running & Lifestyle</p>
                            <strong>Rs. <%= p.getPrice() %></strong>
                        </div>
                    </a>
                </div>

            <%  }
            } else { %>
                <p class="empty-row">No Adidas shoes found.</p>
            <% } %>
        </div>
    </div>

    <div class="brand-row">
        <div class="row-head">
            <h2>Jordan Collection</h2>
            <a href="${pageContext.request.contextPath}/products?search=Jordan">View All</a>
        </div>

        <div class="netflix-row">
            <% if (jordan != null && !jordan.isEmpty()) {
                for (Product p : jordan) { %>

                <div class="netflix-card">
                    <a href="${pageContext.request.contextPath}/products?id=<%= p.getId() %>">
                        <img src="${pageContext.request.contextPath}/images/products/<%= p.getMainImage() %>" alt="<%= p.getName() %>">
                        <div class="netflix-card-info">
                            <h3><%= p.getName() %></h3>
                            <p>Jordan Basketball Sneakers</p>
                            <strong>Rs. <%= p.getPrice() %></strong>
                        </div>
                    </a>
                </div>

            <%  }
            } else { %>
                <p class="empty-row">No Jordan shoes found.</p>
            <% } %>
        </div>
    </div>

    <div class="brand-row">
        <div class="row-head">
            <h2>Puma Collection</h2>
            <a href="${pageContext.request.contextPath}/products?search=Puma">View All</a>
        </div>

        <div class="netflix-row">
            <% if (puma != null && !puma.isEmpty()) {
                for (Product p : puma) { %>

                <div class="netflix-card">
                    <a href="${pageContext.request.contextPath}/products?id=<%= p.getId() %>">
                        <img src="${pageContext.request.contextPath}/images/products/<%= p.getMainImage() %>" alt="<%= p.getName() %>">
                        <div class="netflix-card-info">
                            <h3><%= p.getName() %></h3>
                            <p>Puma Sports & Casual Shoes</p>
                            <strong>Rs. <%= p.getPrice() %></strong>
                        </div>
                    </a>
                </div>

            <%  }
            } else { %>
                <p class="empty-row">No Puma shoes found.</p>
            <% } %>
        </div>
    </div>

    <div class="brand-row">
        <div class="row-head">
            <h2>New Balance Collection</h2>
            <a href="${pageContext.request.contextPath}/products?search=New Balance">View All</a>
        </div>

        <div class="netflix-row">
            <% if (nb != null && !nb.isEmpty()) {
                for (Product p : nb) { %>

                <div class="netflix-card">
                    <a href="${pageContext.request.contextPath}/products?id=<%= p.getId() %>">
                        <img src="${pageContext.request.contextPath}/images/products/<%= p.getMainImage() %>" alt="<%= p.getName() %>">
                        <div class="netflix-card-info">
                            <h3><%= p.getName() %></h3>
                            <p>New Balance Comfort Sneakers</p>
                            <strong>Rs. <%= p.getPrice() %></strong>
                        </div>
                    </a>
                </div>

            <%  }
            } else { %>
                <p class="empty-row">No New Balance shoes found.</p>
            <% } %>
        </div>
    </div>

</section>

<%@ include file="footer.jsp" %>
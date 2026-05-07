<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="header.jsp" %>

<section class="page-hero">
    <div>
        <span class="eyebrow">Contact Us</span>
        <h1>Need Help?</h1>
        <p>Send us your message. Our __admin__ team will review it.</p>
    </div>
</section>

<% if (request.getParameter("success") != null) { %>
    <div class="success">Your message has been sent successfully.</div>
<% } %>

<% if (request.getAttribute("error") != null) { %>
    <div class="error"><%= request.getAttribute("error") %></div>
<% } %>

<div style="display: flex; gap: 2rem; align-items: flex-start; max-width: 1200px; margin: 0 auto; padding: 0 1rem;">

    <form method="post" action="${pageContext.request.contextPath}/contact" class="form" style="flex: 1;">
        <label>Name</label>
        <input type="text" name="name" required>

        <label>Email</label>
        <input type="email" name="email" required>

        <label>Subject</label>
        <input type="text" name="subject" required>

        <label>Message</label>
        <textarea name="message" required></textarea>

        <button class="btn" type="submit">Send Message</button>
    </form>

    <div style="flex: 1; border-radius: 12px; overflow: hidden; margin-top: 1rem;">
        <iframe
            src="https://www.google.com/maps/embed?pb=!1m14!1m12!1m3!1d399.9835030522512!2d85.40467704133005!3d27.71537435617687!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!5e1!3m2!1sen!2snp!4v1777983214597!5m2!1sen!2snp"
            width="100%"
            height="450"
            style="border: 0; border-radius: 12px; display: block;"
            allowfullscreen=""
            loading="lazy"
            referrerpolicy="no-referrer-when-downgrade">
        </iframe>
    </div>

</div>

<%@ include file="footer.jsp" %>
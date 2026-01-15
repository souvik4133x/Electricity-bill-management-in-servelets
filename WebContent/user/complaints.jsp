<%@ page import="java.util.*,model.Complaint" %>

<%
List<Complaint> list = (List<Complaint>) request.getAttribute("complaints");
for (Complaint c : list) {
%>
<p>
<%=c.getSubject()%> |
Status: <%=c.getStatus()%>
</p>
<% } %>
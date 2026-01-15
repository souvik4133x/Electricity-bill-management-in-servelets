<%@ page import="java.util.*,model.Complaint" %>

<%
List<Complaint> list = (List<Complaint>) request.getAttribute("complaints");
for (Complaint c : list) {
%>
<form action="solve" method="post">
<%=c.getSubject()%> | <%=c.getStatus()%>
<input type="hidden" name="id" value="<%=c.getId()%>">
<button>Solve</button>
</form>
<% } %>
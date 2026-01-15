<%@ page import="java.util.*,model.Bill" %>

<%
List<Bill> bills = (List<Bill>) request.getAttribute("bills");
for (Bill b : bills) {
%>
<p>
Bill ID: <%=b.getId()%> |
Amount: <%=b.getAmount()%> |
Status: <%=b.getStatus()%>

<% if ("UNPAID".equals(b.getStatus())) { %>
<form action="pay" method="post">
  <input type="hidden" name="billId" value="<%=b.getId()%>">
    <button>Pay</button>
    </form>
    <% } %>
    </p>
    <% } %>
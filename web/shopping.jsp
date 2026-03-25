<%@ page import="Dao.ShoppingDisplayDao" %>
<%@ page import="Bean.Book" %>
<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*,java.util.*" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>我的购物车</title>
<link type="text/css" rel="stylesheet" href="css/style.css" />
</head>
<body>
<div id="header" class="wrap">
	<div id="logo">北大青鸟网上书城</div>
	<div id="navbar">
		<div class="userMenu">
			<ul>
				<li><a href="index.jsp">User首页</a></li>
				<li><a href="orderlist.jsp">我的订单</a></li>
				<li class="current"><a href="shopping.jsp">购物车</a></li>
				<li><a href="#">注销</a></li>
			</ul>
		</div>
		<form method="get" name="search" action="">
			搜索：<input class="input-text" type="text" name="keywords" /><input class="input-btn" type="submit" name="submit" value="" />
		</form>
	</div>
</div>
<div id="content" class="wrap">
	<div class="list bookList">
		<form method="post" name="shoping" action="BoughtServlet">
			<table>
				<tr class="title">
					<th class="view">图片预览</th>
					<th>书名</th>
					<th class="nums">数量</th>
					<th class="price">价格</th>
				</tr>
				<%
					List<Book> cart = (List<Book>) session.getAttribute("cart");
					Double totalprices = (Double) session.getAttribute("totalPrice");
					if (totalprices == null) {
						totalprices = 0.0;
					}
					if (cart != null && !cart.isEmpty())
					{
						for (Book book : cart) {
				%>
				<tr>
					<td class="thumb"><img src="<%=book.getImages()%>"></td>
					<td class="title"><%=book.getBookname()%></td>
					<td><input class="input-text" type="text" name="nums<%=book.getBookid()%>" value="<%=book.getCount()%>"></td>
					<td>￥<span><%=book.getPrice()%></span></td>
				</tr>
				<%
					}
				} else {
				%>
				<tr>
					<td colspan="2">购物车为空</td>
				</tr>
				<%
					}
				%>
			</table>
			<div class="button">
				<h4>总价：￥<span><%=totalprices%></span>元</h4>
				<input class="input-chart" type="submit" name="submit" value="" />
			</div>
		</form>
	</div>
</div>
<div id="footer" class="wrap">
	北大青鸟网上书城 &copy; 版权所有

</div>
</body>
</html>

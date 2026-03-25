<%@ page import="Bean.Item" %>
<%@ page import="Dao.ItemDisplayDao" %>
<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*,java.util.*" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>我的订单</title>
<link type="text/css" rel="stylesheet" href="css/style.css" />
</head>
<%
	ItemDisplayDao itemDisplayDao = new ItemDisplayDao();
	Item iteml = new Item();
	List iList = itemDisplayDao.finditemlist(iteml);
%>-
<body>
<div id="header" class="wrap">
	<div id="logo">北大青鸟网上书城</div>
	<div id="navbar">
		<div class="userMenu">
			<ul>
				<li><a href="index.jsp">User首页</a></li>
				<li class="current"><a href="orderlist.jsp">我的订单</a></li>
				<li><a href="shopping.jsp">购物车</a></li>
				<li><a href="#">注销</a></li>
			</ul>
		</div>
		<form method="get" name="search" action="">
			搜索：<input class="input-text" type="text" name="keywords" /><input class="input-btn" type="submit" name="submit" value="" />
		</form>
	</div>
</div>
<div id="content" class="wrap">
	<div class="list orderList">
			<table>
				<form>
					<tr class="title">
						<th class="orderId">订单编号</th>
						<th>订单商品</th>
						<th class="userName">收货人</th>
						<th class="price">订单金额</th>
						<th class="createTime">下单时间</th>
						<th class="status">订单状态</th>
					</tr>
					<%
						List<Item> items = (List<Item>) iList;
						for (Item item : items) {
					%>
					<tr>
						<td><%=item.getOrderid()%></td>
						<td class="thumb"><img src="<%=item.getImages()%>"></td>
						<td><%=item.getUsername()%></td>
						<td>￥<%=item.getTotalprice()%></td>
						<td><%=item.getCreatedate()%></td>
						<td><%=item.getStatusinfo()%></td>
					</tr>
					<%
						}
					%>

				</form>
			</table>
			<div class="page-spliter">
				<a href="#">&lt;</a>
				<a href="#">首页</a>
				<span class="current">1</span>
				<a href="#">2</a>
				<a href="#">3</a>
				<a href="#">4</a>
				<span>...</span>
				<a href="#">尾页</a>
				<a href="#">&gt;</a>
			</div>
			<div class="button"><input class="input-gray" type="submit" name="submit" value="查看一个月前的订单" /><input class="input-gray" type="submit" name="submit" value="查看一个月前的订单" /></div>
	</div>
</div>
<div id="footer" class="wrap">
	北大青鸟网上书城 &copy; 版权所有

</div>
</body>
</html>

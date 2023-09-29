package vn.paytech.provider.gateway.service.commander;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.paytech.provider.gateway.common.JCode.CommonCode;
import vn.paytech.provider.gateway.common.JConstants.OrderStatus;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.exception.RestException;
import vn.paytech.provider.gateway.service.OrderService;

@Service
public class OrderCommander {

	private static final Logger logger = LoggerFactory.getLogger(OrderCommander.class);

	@Autowired
	private OrderService orderService;

	/**
	 * (Only) Persist order vào database
	 */
	public NamedCommand doPersistOrder(Order order) {
		return new NamedCommand("Persist order", () -> {
			orderService.save(order);
		});
	}

	// @formatter:off
	public NamedCommand doUpdateOrderStatus(Order order, OrderStatus status) {
		return new NamedCommand("Update Order[" + order.getId()+"] status -> " + status.name(), () -> {
			order.setUpdateDate(new Date());
			if (orderService.updateOrderStatus(order.getId(), status, OrderStatus.valueOf(order.getStatus()), order.getUpdateDate()) != 1) {
				logger.error("Update order status failed. Id : {}, Current Status : {}, Incoming Status : {}", order.getId(), order.getStatus(), status.name());
				throw new RestException(CommonCode.SYSTEM_ERROR);
			}
			order.setStatus(status.name());
		});
	}
	// @formatter:on

}

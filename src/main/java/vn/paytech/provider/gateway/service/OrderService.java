package vn.paytech.provider.gateway.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import vn.paytech.provider.gateway.common.JConstants.FormatType;
import vn.paytech.provider.gateway.common.JConstants.OrderStatus;
import vn.paytech.provider.gateway.entity.Order;
import vn.paytech.provider.gateway.io.OrderRequest;
import vn.paytech.provider.gateway.repository.OrderRepository;
import vn.paytech.provider.gateway.utils.Utils;
import vn.paytech.provider.gateway.vo.VO;

@Service
public class OrderService {
	private static final Logger log = LoggerFactory.getLogger(OrderService.class);

	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	ObjectMapper mapper;

	public OrderService() {

	}

	public Optional<Order> findOne(String id) {
		return orderRepository.findById(id);
	}

	public Page<Order> findAll(Pageable pageable) {
		return orderRepository.findAll(pageable);
	}

	public Iterable<Order> findAll() {
		return orderRepository.findAll();
	}

	public Order create(OrderRequest request) {
		Order order = new Order(request);
		order.setCreateDate(new Date());
		this.save(order);
		return order;
	}

	public Order save(Order order) {
		order = orderRepository.save(order);
		return order;
	}

	public List<Map<String, Object>> getBills(Order order){
		List<Map<String, Object>> lstBills = new ArrayList<Map<String, Object>>();
		if(Utils.isNotEmpty(order.getData())) {
			try {
//				log.debug("order getData: " + mapper.writeValueAsString(order.getData()));
				List<List<Map>> lstObj = mapper.readValue(order.getData(), List.class);
				for(List<Map> objects : lstObj) {
					Map<String, Object> bill = new HashMap<String, Object>();
					int i = 0;
					while(i < objects.size()) {
						String item = mapper.writeValueAsString(objects.get(i));
						VO vo = mapper.readValue(item, VO.class);
						if(vo.getType().equalsIgnoreCase(FormatType.BILLID.name()))
							bill.put(FormatType.BILLID.name(), vo.getValue());
						else if(vo.getType().equalsIgnoreCase(FormatType.CURRENCY.name()))
							bill.put(FormatType.CURRENCY.name(), Long.parseLong(vo.getValue()));
						else if(vo.getType().equalsIgnoreCase(FormatType.FEE.name()))
							bill.put(FormatType.FEE.name(), Long.parseLong(vo.getValue()));
						i++;
					}
					lstBills.add(bill);
				}
			} catch (JsonProcessingException e) {
				e.printStackTrace();
			}
		}else {
			Map<String, Object> bill = new HashMap<String, Object>();
			bill.put(FormatType.BILLID.name(), order.getBillId());
			bill.put(FormatType.CURRENCY.name(), order.getAmount());
//			bill.put(FormatType.FEE.name(), order.getFeeFromProvider() != null ? order.getFeeFromProvider() : 0);
			lstBills.add(bill);
		}
//		log.debug("list bills: " + lstBills);
		return lstBills;
	}

	public Optional<Order> findByIdAndChannel(String id, String channel) {
		return orderRepository.findByIdAndChannel(id, channel);
	}
	
	public Optional<Order> findByRefIdAndChannel(String refId, String channel) {
		return orderRepository.findByRefIdAndChannel(refId, channel);
	}
	
	@Transactional
	public int updateOrderStatus(String id, OrderStatus status, Date updateDate) {
		return orderRepository.updateOrderStatus(id, status.name(), updateDate);
	}

	@Transactional
	public int updateOrderStatus(String id, OrderStatus status, OrderStatus currentStatus, Date updateDate) {
		return orderRepository.updateOrderStatus(id, status.name(), currentStatus.name(), updateDate);
	}
	
}

package vn.paytech.provider.gateway.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.paytech.provider.gateway.entity.Area;
import vn.paytech.provider.gateway.repository.AreaRepository;

@Service
public class AreaService {
	@Autowired
	private AreaRepository areaRepository;

	public AreaService() {

	}

	public Area findByRoutingId(int routingId) {
		return areaRepository.findByRoutingId(routingId);
	}

}

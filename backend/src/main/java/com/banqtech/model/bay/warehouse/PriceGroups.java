package com.banqtech.model.bay.warehouse;

import java.util.List;

public interface PriceGroups {
	List<PriceGroup> list();
	PriceGroup add(String groupName , double groupPrice);
}

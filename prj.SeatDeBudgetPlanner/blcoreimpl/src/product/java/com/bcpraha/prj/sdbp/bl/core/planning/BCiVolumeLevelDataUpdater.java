package com.bcpraha.prj.sdbp.bl.core.planning;

import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Supplier;

import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;

/**
 * <p>
 * Title: {@link BCiVolumeLevelDataUpdater}
 * </p>
 * <p>
 * Description: Volume level data updater
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 17.06.2020 13:48
 */
public interface BCiVolumeLevelDataUpdater {

	/**
	 * @param aData data
	 * @param aCustomerCategoryStructureEO customer category structure
	 * @param aItemSupplier item supplier
	 * @param aItemMerger item merger
	 * @param aItemConsumer item consumer
	 * @param <Item> budget item type
	 */
	<Item extends BCiCommonValueLevelData> void update(
			Map<Map.Entry<BCcEffectiveCustomerCategoryStructureEO, BCcCarModelEO>, Item> aData,
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			Supplier<Item> aItemSupplier,
			BiFunction<Item, Item, Item> aItemMerger,
			Consumer<Item> aItemConsumer);
}

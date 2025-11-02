package com.bcpraha.prj.sdbp.bl.core.planning;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.core.customer.BCiCustomerCategoryStructureTraverser;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;

/**
 * <p>
 * Title: {@link BCcValueLevelDataUpdater}
 * </p>
 * <p>
 * Description: Value level data updater
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 17.06.2020 13:41
 */
@Component
public class BCcValueLevelDataUpdater implements BCiVolumeLevelDataUpdater {

	@Autowired
	private BCiCustomerCategoryStructureTraverser customerCategoryStructureTraverser;

	@Override
	public <Item extends BCiCommonValueLevelData> void update(
			Map<Map.Entry<BCcEffectiveCustomerCategoryStructureEO, BCcCarModelEO>, Item> aData,
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			Supplier<Item> aItemSupplier,
			BiFunction<Item, Item, Item> aItemMerger,
			Consumer<Item> aItemConsumer) {

		Map<BCcDataId, BCcCompositeValueLevelData<Item>> itemMap = new HashMap<>();
		Set<BCcDataId> relevantCustomerCategoryIdSet = new HashSet<>();

		aData.entrySet().stream()
				.collect(Collectors.groupingBy(e -> e.getKey().getKey()))
				.forEach((currCustomerCategory, currDataList) -> {

					BCcCompositeValueLevelData<Item> compositeTempItem = new BCcCompositeValueLevelData<>(aItemSupplier);

					relevantCustomerCategoryIdSet.add(currCustomerCategory.getCustomerCategoryId());
					for (Map.Entry<Map.Entry<BCcEffectiveCustomerCategoryStructureEO, BCcCarModelEO>, ? extends Item> e : currDataList) {
						BCcCarModelEO currCarModel = e.getKey().getValue();
						Item item = e.getValue();

						item.setCarModelId(currCarModel.getCarModelId());
						item.setCustomerCategoryId(currCustomerCategory.getCustomerCategoryId());

						compositeTempItem.add(item, aItemMerger);
					}

					compositeTempItem.setCustomerCategoryId(currCustomerCategory.getCustomerCategoryId());
					itemMap.put(currCustomerCategory.getCustomerCategoryId(), compositeTempItem);
				});

		BCcCompositeValueLevelData<Item> rootTempItem = customerCategoryStructureTraverser.traverseCustomerCategoryStructure(
				aCustomerCategoryStructureEO,
				(customerCategoryId) -> {
					BCcCompositeValueLevelData<Item> item;
					if (customerCategoryId != null && itemMap.containsKey(customerCategoryId)) {
						item = itemMap.get(customerCategoryId);
					}
					else {
						item = new BCcCompositeValueLevelData<>(aItemSupplier);
						item.setCustomerCategoryId(customerCategoryId);
					}

					return item;
				},
				(item, effectiveCustomerCategoryStructureEO) -> {
					if (!relevantCustomerCategoryIdSet.contains(effectiveCustomerCategoryStructureEO.getCustomerCategoryId())) {
						return false;
					}

					aItemConsumer.accept(item.getCustomerCategoryTotalItem());
					for (Item carModelItem : item.getCarModelItemList()) {
						carModelItem.setCustomerCategoryId(item.getCustomerCategoryId());
						aItemConsumer.accept(carModelItem);
					}
					return true;
				},
				(parentItem, item) -> {

					parentItem.mergeItems(item, aItemSupplier, aItemMerger);

					BCcDataId customerCategoryId = parentItem.getCustomerCategoryId();
					relevantCustomerCategoryIdSet.add(customerCategoryId);
				});

		aItemConsumer.accept(rootTempItem.getCustomerCategoryTotalItem());
		for (Item carModelItem : rootTempItem.getCarModelItemList()) {
			aItemConsumer.accept(carModelItem);
		}
	}

	private static final class BCcCompositeValueLevelData<Item extends BCiCommonValueLevelData> {

		private Item customerCategoryTotalItem;
		private final List<Item> carModelItemList;

		private BCcCompositeValueLevelData(Supplier<Item> aTempItemSupplier) {
			customerCategoryTotalItem = aTempItemSupplier.get();
			carModelItemList = new ArrayList<>();
		}

		public BCcDataId getCustomerCategoryId() {
			return customerCategoryTotalItem.getCustomerCategoryId();
		}

		public void setCustomerCategoryId(BCcDataId aCustomerCategoryId) {
			customerCategoryTotalItem.setCustomerCategoryId(aCustomerCategoryId);
		}

		public void add(Item aOther, BiFunction<Item, Item, Item> aItemMerger) {
			customerCategoryTotalItem = aItemMerger.apply(customerCategoryTotalItem, aOther);
			carModelItemList.add(aOther);
			carModelItemList.sort(Comparator.comparing(BCiCommonValueLevelData::getCarModelId));
		}

		public Item getCustomerCategoryTotalItem() {
			return customerCategoryTotalItem;
		}

		public List<Item> getCarModelItemList() {
			return Collections.unmodifiableList(carModelItemList);
		}

		public void mergeItems(
				BCcCompositeValueLevelData<Item> aOther,
				Supplier<Item> aItemSupplier,
				BiFunction<Item, Item, Item> aItemMerger) {

			customerCategoryTotalItem = aItemMerger.apply(customerCategoryTotalItem, aOther.getCustomerCategoryTotalItem());
			List<Item> carModelItemList = aOther.getCarModelItemList();

			if (this.carModelItemList.isEmpty()) {
				copyCarModelItems(carModelItemList, aItemSupplier, aItemMerger);
			}
			else {
				mergeCarModelItems(carModelItemList, aItemMerger);
			}
		}

		private void copyCarModelItems(
				List<Item> aOtherCarModelItemList,
				Supplier<Item> aItemSupplier,
				BiFunction<Item, Item, Item> aItemMerger) {
			for (Item otherItem : aOtherCarModelItemList) {
				Item item = aItemSupplier.get();

				item.setCustomerCategoryId(this.getCustomerCategoryId());
				item.setCarModelId(otherItem.getCarModelId());

				item = aItemMerger.apply(item, otherItem);
				this.carModelItemList.add(item);
			}
		}

		private void mergeCarModelItems(List<Item> aOtherCarModelItemList, BiFunction<Item, Item, Item> aItemMerger) {
			if (this.carModelItemList.size() != aOtherCarModelItemList.size()) {
				throw new IllegalStateException("Cant merge incompatible items!");
			}

			for (int i = 0; i < this.carModelItemList.size(); i++) {
				Item carModelItem = this.carModelItemList.get(i);
				Item otherCarModelItem = aOtherCarModelItemList.get(i);

				if (!BCsObjectUtils.objectsEqual(carModelItem.getCarModelId(), otherCarModelItem.getCarModelId(), true)) {
					throw new IllegalStateException("Cant merge incompatible items!");
				}

				this.carModelItemList.set(i, aItemMerger.apply(carModelItem, otherCarModelItem));
			}
		}

	}
}

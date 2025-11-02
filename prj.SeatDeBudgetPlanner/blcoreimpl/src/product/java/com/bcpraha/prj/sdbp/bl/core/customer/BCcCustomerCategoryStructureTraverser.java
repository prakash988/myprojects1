package com.bcpraha.prj.sdbp.bl.core.customer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcAbstractDataId;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiEffectiveCustomerCategoryStructureInfo;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiEffectiveCustomerCategoryStructureTransactionalInfo;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCiEffectiveCustomerCategoryStructureTransactionalItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryStructureTraverser}
 * </p>
 * <p>
 * Description: Customer category structure traverser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.02.2020 11:59
 */
@Component
public class BCcCustomerCategoryStructureTraverser implements BCiCustomerCategoryStructureTraverser {

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	public <T> T traverseCustomerCategoryStructure(
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			Function<BCcDataId, T> aCustomerCategoryDataCreator,
			BiFunction<T, BCiEffectiveCustomerCategoryStructureInfo, Boolean> aFinalCustomerCategoryDataResolver,
			BiConsumer<T, T> aCustomerCategoryDataMerger) {

		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
				aCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
				null,
				false);

		T rootCustomerCategoryData = traverseCustomerCategoryStructure(
				effectiveCustomerCategoryStructureList,
				aCustomerCategoryDataCreator,
				aFinalCustomerCategoryDataResolver::apply,
				aCustomerCategoryDataMerger);
		return rootCustomerCategoryData;
	}

	@Override
	public <T> T traverseCustomerCategoryStructure(
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			BCcTransactionEO aTransactionEO,
			Function<BCcDataId, T> aCustomerCategoryDataCreator,
			BiFunction<T, BCiEffectiveCustomerCategoryStructureTransactionalInfo, Boolean> aFinalCustomerCategoryDataResolver,
			BiConsumer<T, T> aCustomerCategoryDataMerger) {

		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO> effectiveCustomerCategoryStructureTransactionItemList = customerDAO.getEffectiveCustomerCategoryStructureTransactionItemList(
				aCustomerCategoryStructureEO == null ? null : aCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
				aTransactionEO.getTransactionId(),
				null,
				null,
				false,
				false);

		T rootCustomerCategoryData = traverseCustomerCategoryStructure(
				effectiveCustomerCategoryStructureTransactionItemList,
				aCustomerCategoryDataCreator,
				aFinalCustomerCategoryDataResolver::apply,
				aCustomerCategoryDataMerger);
		return rootCustomerCategoryData;
	}

	private <T, S extends BCiEffectiveCustomerCategoryStructureInfo> T traverseCustomerCategoryStructure(
			List<S> aEffectiveCustomerCategoryStructureList,
			Function<BCcDataId, T> aCustomerCategoryDataCreator,
			BiFunction<T, S, Boolean> aFinalCustomerCategoryDataResolver,
			BiConsumer<T, T> aCustomerCategoryDataMerger) {

		T rootCustomerCategoryData = aCustomerCategoryDataCreator.apply(null);
		Map<BCcDataId, T> customerCategoryDataHolder = new HashMap<>();
		for (S effectiveCustomerCategoryStructureEO : aEffectiveCustomerCategoryStructureList) {

			BCcDataId customerCategoryId = effectiveCustomerCategoryStructureEO.getCustomerCategoryId();
			T customerCategoryData = customerCategoryDataHolder.remove(customerCategoryId);
			if (customerCategoryData == null) {
				customerCategoryData = aCustomerCategoryDataCreator.apply(customerCategoryId);
			}
			Boolean mergeWithParent = aFinalCustomerCategoryDataResolver.apply(customerCategoryData, effectiveCustomerCategoryStructureEO);

			if (Boolean.TRUE.equals(mergeWithParent)) {
				BCcDataId parentCustomerCategoryId = effectiveCustomerCategoryStructureEO.getParentCustomerCategoryId();
				T parentCustomerCategoryData =
						parentCustomerCategoryId != null ? customerCategoryDataHolder.get(parentCustomerCategoryId) : rootCustomerCategoryData;

				if (parentCustomerCategoryData == null) {
					parentCustomerCategoryData = aCustomerCategoryDataCreator.apply(parentCustomerCategoryId);
					customerCategoryDataHolder.put(parentCustomerCategoryId, parentCustomerCategoryData);
				}

				aCustomerCategoryDataMerger.accept(parentCustomerCategoryData, customerCategoryData);
			}
		}

		if (!customerCategoryDataHolder.isEmpty()) {
			String expectedIds = customerCategoryDataHolder.keySet().stream()
					.map(BCcAbstractDataId::toString)
					.collect(Collectors.joining(";"));
			throw new IllegalStateException(
					"Inconsitent customer category data structure! Following parent nodes were expected :[" + expectedIds + "]");
		}
		return rootCustomerCategoryData;

	}
}

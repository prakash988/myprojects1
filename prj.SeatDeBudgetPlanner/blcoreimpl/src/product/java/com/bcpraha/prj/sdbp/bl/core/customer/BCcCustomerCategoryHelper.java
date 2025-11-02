package com.bcpraha.prj.sdbp.bl.core.customer;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiCustomerCategoryInfo;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryHelper}
 * </p>
 * <p>
 * Description: Customer category helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.10.2021 17:07
 */
@Component
public class BCcCustomerCategoryHelper {

	@Autowired
	private BCiDaoManager daoManager;

	/**
	 * Normalizes customer category data in context of current structure
	 *
	 * @param aCustomerCategoryDataSourceCollection customer category source collection
	 * @param aCustomerCategoryInfoExtractor customer category info extractor
	 * @param aValueResolver value extractor
	 * @param aCollectionCreator collection creator
	 * @param <T> input data
	 * @param <S> result data
	 * @param <R> result collection
	 * @return customer category data
	 */
	public <T, S, R extends Collection<S>> R normalizeActiveCustomerCategoryData(
			Collection<T> aCustomerCategoryDataSourceCollection,
			Function<T, BCiCustomerCategoryInfo> aCustomerCategoryInfoExtractor,
			BCiCustomerCategoryNormalizedValueResolver<S> aValueResolver,
			Supplier<R> aCollectionCreator) {

		Map<BCcDataId, S> customerCategoryInfoMap = null;
		if (aCustomerCategoryDataSourceCollection != null) {
			customerCategoryInfoMap = aCustomerCategoryDataSourceCollection.stream()
					.map(aCustomerCategoryInfoExtractor)
					.collect(Collectors.toMap(BCiCustomerCategoryInfo::getCustomerCategoryId, e -> aValueResolver.resolveValue(e, false)));
		}

		if (customerCategoryInfoMap == null || customerCategoryInfoMap.isEmpty()) {
			return aCollectionCreator.get();
		}

		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getActiveCustomerCategoryStructure();
		List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				customerCategoryInfoMap.keySet(),
				true);

		R customerCategoryDataCollection = aCollectionCreator.get();
		for (BCcEffectiveCustomerCategoryStructureEO effectiveCustomerCategoryStructureEO : effectiveCustomerCategoryStructureList) {
			customerCategoryInfoMap.remove(effectiveCustomerCategoryStructureEO.getCustomerCategoryId());
			customerCategoryDataCollection.add(aValueResolver.resolveValue(effectiveCustomerCategoryStructureEO, true));
		}

		customerCategoryDataCollection.addAll(customerCategoryInfoMap.values());
		return customerCategoryDataCollection;
	}

}

package com.bcpraha.prj.sdbp.bl.facade.customer;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiCustomerCategoryInfo;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryTOResolver}
 * </p>
 * <p>
 * Description: Customer category TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2021 16:27
 */
public interface BCiCustomerCategoryTOResolver {

	/**
	 * Customer category list
	 *
	 * @param aCustomerCategoryStructureEO customer category structure EO
	 * @param aRelevantCustomerCategoryIdSet relevant customer id set
	 * @param aIsTopLevelSelectable is top level selectable
	 * @param aIncludeRoot include root
	 * @param aIncludeLeafCustomerCategoryCode include customer category code in leave names
	 * @param aAppendedCustomerCategoryIdSet appended categories that might be part of other structures
	 * @return customer category list
	 */
	List<BCiCustomerCategorySelectableTreeItemOTO> getAvailableCustomerCategoryTree(
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			Set<BCcDataId> aRelevantCustomerCategoryIdSet,
			boolean aIsTopLevelSelectable,
			boolean aIncludeRoot,
			boolean aIncludeLeafCustomerCategoryCode, Set<BCcDataId> aAppendedCustomerCategoryIdSet);

	/**
	 * Validates customer category selection. Throws an exception if a customer category belongs to a wrong customer category structure or
	 * if there is a duplicate in the selection
	 *  @param aCustomerCategoryIdList customer category id list
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aRootCustomerCategorySelectable Indicates whether the root customer category can be selected
	 * @param aLeavesOnly selected categories must leaves
	 * @param aAppendedCustomerCategoryIdSet appended categories that might be part of other structures
	 */
	void validateCustomerCategorySelection(
			List<BCcDataId> aCustomerCategoryIdList,
			BCcDataId aCustomerCategoryStructureId,
			boolean aRootCustomerCategorySelectable,
			boolean aLeavesOnly,
			Set<BCcDataId> aAppendedCustomerCategoryIdSet);

	/**
	 * Gets leaf customer categories in current structure
	 *
	 * @param aCustomerCategoryIdSourceCollection customer category id source
	 * @param aCustomerCategoryIdExtractor id extractor
	 * @param <T> source type
	 * @return leaf id set
	 */
	<T> Set<BCcDataId> getCurrentCustomerCategoryLeafSetId(
			Collection<T> aCustomerCategoryIdSourceCollection,
			Function<T, BCcDataId> aCustomerCategoryIdExtractor);

	/**
	 * Gets customer category key value list (in context of active structure)
	 *
	 * @param <T> source type
	 * @param aCustomerCategoryIdSourceCollection customer category id source
	 * @param aCustomerCategoryInfoExtractor id extractor
	 * @return customer category key value list
	 */
	<T> List<BCiKeyValueOTO<BCcDataId, String>> getCustomerCategoryKeyValueList(
			Collection<T> aCustomerCategoryIdSourceCollection,
			Function<T, BCiCustomerCategoryInfo> aCustomerCategoryInfoExtractor);

}

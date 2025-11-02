package com.bcpraha.prj.sdbp.bl.core.extsys.vkf;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalVkfProvider}
 * </p>
 * <p>
 * Description: External Vkf provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.06.2020 11:07
 */
public interface BCiExternalVkfProvider extends BCiExternalCommonProvider {

	/**
	 * Import promote action data
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionIdList the list of promote action ids
	 */
	void importPromoteActionData(BCiSessionUser aSessionUser, List<BCcDataId> aPromoteActionIdList);

	/**
	 * Imports promote action data
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionId the identifier of the promote action
	 */
	void importPromoteActionData(BCiSessionUser aSessionUser, BCcDataId aPromoteActionId);

	/**
	 * Resolves number of external vkf cars
	 *
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryLeafCodeSet the set of the customer category codes
	 * @param aDataSourceType the data source type
	 * @param aReferenceDate the reference date (related to the data source type)
	 * @param aUpeExists Indicates whether the UPE exists or not
	 * @return external vkf car count
	 */
	Long resolveExternalVkfCarCount(
			BCcDataId aCarModelId,
			Set<String> aCustomerCategoryLeafCodeSet,
			BCnDataSourceType aDataSourceType,
			BCcDateRange aReferenceDate,
			Boolean aUpeExists);

	/**
	 * Resolves external vkf car count map
	 *
	 * @param aCarModelIdCollection car model id collection
	 * @param aCustomerCategoryLeafCodeSet customer category leaf code set
	 * @param aDataSourceType data source type
	 * @param aReferenceDate reference date
	 * @param aUpeExists upe exists
	 * @return external vkf car count map
	 */
	Map<BCcDataId, Long> resolveExternalVkfCarCountMap(
			Collection<BCcDataId> aCarModelIdCollection,
			Set<String> aCustomerCategoryLeafCodeSet,
			BCnDataSourceType aDataSourceType,
			BCcDateRange aReferenceDate,
			Boolean aUpeExists);

	/**
	 * Resolves the sum of UPE of external vkf cars
	 *
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryLeafCodeSet the set of the customer category codes
	 * @param aDataSourceType the data source type
	 * @param aReferenceDate the reference date (related to the data source type)
	 * @return external vkf car UPE sum
	 */
	BigDecimal resolveExternalVkfCarUpeSum(
			BCcDataId aCarModelId,
			Set<String> aCustomerCategoryLeafCodeSet,
			BCnDataSourceType aDataSourceType,
			BCcDateRange aReferenceDate);

	/**
	 * Resolves external vkf car upe sum map
	 *
	 * @param aCarModelCollection car model collection
	 * @param aCustomerCategoryLeafCodeSet customer category leaf code set
	 * @param aDataSourceType data source type
	 * @param aReferenceDate reference date
	 * @return external vkf car upe sum map
	 */
	Map<BCcDataId, BigDecimal> resolveExternalVkfCarUpeSumMap(
			Collection<BCcDataId> aCarModelCollection,
			Set<String> aCustomerCategoryLeafCodeSet,
			BCnDataSourceType aDataSourceType,
			BCcDateRange aReferenceDate);

	/**
	 * Resolves the sum of application amounts of external vkf cars
	 *
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryLeafCodeSet the set of the customer category codes
	 * @param aDataSourceType the data source type
	 * @param aReferenceDate the reference date (related to the data source type)
	 * @param aPromoteActionDataSourceTypeCollection the promote action data source type collection
	 * @param aPromoteActionTypeGroupIdCollection the promote action type group collection
	 * @return external vkf application amount sum
	 */
	BigDecimal resolveExternalVkfCarApplicationAmountSum(
			BCcDataId aCarModelId,
			Set<String> aCustomerCategoryLeafCodeSet,
			BCnDataSourceType aDataSourceType,
			BCcDateRange aReferenceDate,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection);

	/**
	 * Resolves external vkf car application amount sum map
	 *
	 * @param aCarModelIdCollection car model id collection
	 * @param aCustomerCategoryLeafCodeSet customer category leaf code set
	 * @param aDataSourceType data source type
	 * @param aReferenceDate reference date
	 * @param aPromoteActionDataSourceTypeCollection promote action data source type collection
	 * @param aPromoteActionTypeGroupIdCollection promote action type group id collection
	 * @return external vkf car application amount sum map
	 */
	Map<BCcDataId, BigDecimal> resolveExternalVkfCarApplicationAmountSumMap(
			Collection<BCcDataId> aCarModelIdCollection,
			Set<String> aCustomerCategoryLeafCodeSet,
			BCnDataSourceType aDataSourceType,
			BCcDateRange aReferenceDate,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection);
}

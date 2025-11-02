package com.bcpraha.prj.sdbp.bl.core.customer;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiCustomerCategoryInfo;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiEffectiveCustomerCategoryStructureInfo;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiEffectiveCustomerCategoryStructureTransactionalInfo;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryCoreService}
 * </p>
 * <p>
 * Description: Customer category core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.06.2020 11:25
 */
public interface BCiCustomerCategoryCoreService {

	/**
	 * Traverse customer category structure
	 *
	 * @param <T> customer category temporary data type
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aCustomerCategoryDataCreator customer category data creator - the dataId is null for root level
	 * @param aFinalCustomerCategoryDataResolver final customer category data resolver. Process the final customer category data. If the returned object is null this node is not consider for any parents
	 * @param aCustomerCategoryDataMerger customer category data merger - merges data of two categories in parent/child relation
	 * @return return ROOT customer category data
	 */
	<T> T traverseCustomerCategoryStructure(
			BCcDataId aCustomerCategoryStructureId,
			Function<BCcDataId, T> aCustomerCategoryDataCreator,
			BiFunction<T, BCiEffectiveCustomerCategoryStructureInfo, Boolean> aFinalCustomerCategoryDataResolver,
			BiConsumer<T, T> aCustomerCategoryDataMerger);

	/**
	 * Traverse customer category structure
	 *
	 * @param <T> customer category temporary data type
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionId transaction id
	 * @param aCustomerCategoryDataCreator customer category data creator - the dataId is null for root level
	 * @param aFinalCustomerCategoryDataResolver final customer category data resolver. Process the final customer category data. If the returned object is null this node is not consider for any parents
	 * @param aCustomerCategoryDataMerger customer category data merger - merges data of two categories in parent/child relation
	 * @return return ROOT customer category data
	 */
	<T> T traverseCustomerCategoryStructure(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			Function<BCcDataId, T> aCustomerCategoryDataCreator,
			BiFunction<T, BCiEffectiveCustomerCategoryStructureTransactionalInfo, Boolean> aFinalCustomerCategoryDataResolver,
			BiConsumer<T, T> aCustomerCategoryDataMerger);

	/**
	 * Gets leaf customer category code map for given nodes in the structure. The result map has following structure - customerCategoryId: set of all leaves descendants of given node
	 *
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aCustomerCategoryIdSet customer categories which leaves descendants are requested
	 * @return leaf map
	 */
	Map<BCcDataId, Set<String>> getLeafCustomerCategoryCodeMap(
			BCcDataId aCustomerCategoryStructureId,
			Set<BCcDataId> aCustomerCategoryIdSet);

	/**
	 * Checks customer category structure compatibility
	 *
	 * @param aCustomerCategoryStructureIdCollection customer category structure id collection
	 * @return incompatible customer categories
	 */
	boolean checkCustomerCategoryStructureCompatibility(Collection<BCcDataId> aCustomerCategoryStructureIdCollection);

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
	<T, S, R extends Collection<S>> R normalizeActiveCustomerCategoryData(
			Collection<T> aCustomerCategoryDataSourceCollection,
			Function<T, BCiCustomerCategoryInfo> aCustomerCategoryInfoExtractor,
			BCiCustomerCategoryNormalizedValueResolver<S> aValueResolver,
			Supplier<R> aCollectionCreator);

	/**
	 * Gets default planning customer category ids
	 *
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aDataSourceType data source type
	 * @return customer category id list
	 */
	List<BCcDataId> getPlanningCustomerCategoryIdList(BCcDataId aCustomerCategoryStructureId, BCnDataSourceType aDataSourceType);

}

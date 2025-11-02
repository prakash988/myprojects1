package com.bcpraha.prj.sdbp.bl.core.customer;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiEffectiveCustomerCategoryStructureInfo;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiEffectiveCustomerCategoryStructureTransactionalInfo;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryStructureTraverser}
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
 * @date 28.02.2020 11:58
 */
public interface BCiCustomerCategoryStructureTraverser {

	/**
	 * Traverse customer category structure
	 *
	 * @param <T> customer category temporary data type
	 * @param aCustomerCategoryStructureEO customer category structure EO
	 * @param aCustomerCategoryDataCreator customer category data creator - the dataId is null for root level
	 * @param aFinalCustomerCategoryDataResolver final customer category data resolver. Process the final customer category data. If null/false is returned then this node is not consider for any parents
	 * @param aCustomerCategoryDataMerger customer category data merger - merges data of two categories in parent/child relation
	 * @return return ROOT customer category data
	 */
	<T> T traverseCustomerCategoryStructure(
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			Function<BCcDataId, T> aCustomerCategoryDataCreator,
			BiFunction<T, BCiEffectiveCustomerCategoryStructureInfo, Boolean> aFinalCustomerCategoryDataResolver,
			BiConsumer<T, T> aCustomerCategoryDataMerger);

	/**
	 * Traverse customer category structure
	 *
	 * @param <T> customer category temporary data type
	 * @param aCustomerCategoryStructureEO customer category structure EO
	 * @param aTransactionEO transaction EO
	 * @param aCustomerCategoryDataCreator customer category data creator - the dataId is null for root level
	 * @param aFinalCustomerCategoryDataResolver final customer category data resolver. Process the final customer category data. If null/false is returned then this node is not consider for any parents
	 * @param aCustomerCategoryDataMerger customer category data merger - merges data of two categories in parent/child relation
	 * @return return ROOT customer category data
	 */
	<T> T traverseCustomerCategoryStructure(
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			BCcTransactionEO aTransactionEO,
			Function<BCcDataId, T> aCustomerCategoryDataCreator,
			BiFunction<T, BCiEffectiveCustomerCategoryStructureTransactionalInfo, Boolean> aFinalCustomerCategoryDataResolver,
			BiConsumer<T, T> aCustomerCategoryDataMerger);

}

package com.bcpraha.prj.sdbp.dal.dao.customer;

import java.util.Collection;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCiCustomerCategoryStructureItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCiEffectiveCustomerCategoryStructureTransactionalItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryKpiEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryLeafEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureCompatibilityEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemContextEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerClusterEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcProcessingTypeEO;

/**
 * <p>
 * Title: {@link BCiCustomerDAO}
 * </p>
 * <p>
 * Description: Customer DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/8/2019 3:13 PM
 */
public interface BCiCustomerDAO extends BCiCommonDAO {

	/* Customer Category */

	/**
	 * Gets customer category
	 *
	 * @param aCustomerCategoryId customer category id
	 * @param aLockMode lock mode
	 * @return the customer category
	 */
	BCcCustomerCategoryEO getCustomerCategory(BCcDataId aCustomerCategoryId, LockMode aLockMode);

	/**
	 * Finds customer category
	 *
	 * @param aCustomerCategoryCode customer category code
	 * @return customer category EO
	 */
	BCcCustomerCategoryEO findCustomerCategory(String aCustomerCategoryCode);

	/**
	 * Inserts customer category
	 *
	 * @param aCustomerCategoryEO customer category
	 * @return inserted EO
	 */
	BCcCustomerCategoryEO insertCustomerCategory(BCcCustomerCategoryEO aCustomerCategoryEO);

	/**
	 * Gets customer category list
	 *
	 * @param aCustomerCategoryIdCollection id collection
	 * @param aExcludedCustomerCategoryIdCollection excluded id collection
	 * @param aIsChannel is customer category a channel
	 * @return customer category list
	 */
	List<BCcCustomerCategoryEO> getCustomerCategoryList(
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			Collection<BCcDataId> aExcludedCustomerCategoryIdCollection,
			Boolean aIsChannel);

	/**
	 * returns all customer category eo ids
	 *
	 * @return all customer category eo ids
	 */
	List<BCcDataId> getCustomerCategoryIdList();

	/**
	 * Gets customer category 2nd level id list
	 *
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aCustomerCategoryIdCollection customer category id collection
	 * @return customer category 2nd level id list
	 */
	List<BCcDataId> getCustomerCategory2ndLevelIdList(
			BCcDataId aCustomerCategoryStructureId,
			Collection<BCcDataId> aCustomerCategoryIdCollection);

	/**
	 * @return customer category name list
	 */
	List<String> getCustomerCategoryNameList();

	/**
	 * Gets the customer category leaf list
	 *
	 * @param aCustomerCategoryStructureId identifier of customer category structure
	 * @return the customer category leaf list
	 */
	List<BCcCustomerCategoryLeafEO> getCustomerCategoryLeafList(BCcDataId aCustomerCategoryStructureId);

	/**
	 * Returns set of leaf customer categories
	 *
	 * @param aCustomerCategoryStructureId identifier of customer category structure
	 * @param aCustomerCategoryIdCollection customer category id collection
	 * @return customer category ids
	 */
	List<BCcDataId> getCustomerCategoryLeafIdList(
			BCcDataId aCustomerCategoryStructureId,
			Collection<BCcDataId> aCustomerCategoryIdCollection);

	/**
	 * @param aActiveCustomerCategoryStructure the activity filter
	 * @return customer category leaf l
	 */
	List<String> getCustomerCategoryLeafCodeList(Boolean aActiveCustomerCategoryStructure);

	/**
	 * @return customer category channel code
	 */
	String generateCustomerCategoryChannelCode();

	/**
	 * Gets customer category kpi EO
	 *
	 * @param aCustomerCategoryKpiId customer category kpi id
	 * @param aLockMode lock mode
	 * @return customer category kpi EO
	 */
	BCcCustomerCategoryKpiEO getCustomerCategoryKpi(BCcDataId aCustomerCategoryKpiId, LockMode aLockMode);

	/**
	 * Gets customer category kpi EOs
	 *
	 * @return list of customer category kpi EOs
	 */
	List<BCcCustomerCategoryKpiEO> getCustomerCategoryKpiList();

	/* Customer Category Structure */

	/**
	 * Gets  customer category structure
	 *
	 * @param aCustomerCategoryStructureId customer category structure  id
	 * @param aLockMode lock mode
	 * @return customer category structure
	 */
	BCcCustomerCategoryStructureEO getCustomerCategoryStructure(BCcDataId aCustomerCategoryStructureId, LockMode aLockMode);

	/**
	 * Inserts customer category structure EO
	 *
	 * @param aCustomerCategoryStructureEO customer category structure EO
	 * @return reloaded customer category structure EO
	 */
	BCcCustomerCategoryStructureEO insertCustomerCategoryStructure(BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO);

	/**
	 * Deletes customer category structure EO
	 *
	 * @param aCustomerCategoryStructureEO customer category structure EO
	 */
	void deleteCustomerCategoryStructure(BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO);

	/**
	 * Gets customer category structure list
	 *
	 * @param aCustomerCategoryStructureIdCollection customer category structure id list
	 * @param aCustomerCategoryStructureStateCollection customer category structure state collection
	 * @return customer category structure list
	 */
	List<BCcCustomerCategoryStructureEO> getCustomerCategoryStructureList(
			Collection<BCcDataId> aCustomerCategoryStructureIdCollection,
			Collection<BCnCustomerCategoryStructureState> aCustomerCategoryStructureStateCollection);

	/**
	 * Gets active customer category structure
	 *
	 * @return the active customer category structure
	 */
	BCcCustomerCategoryStructureEO getActiveCustomerCategoryStructure();

	/**
	 * gets list of customer category structures
	 *
	 * @param aDataFilter data filter
	 * @return list of customer category structures
	 */
	List<BCiCustomerCategoryStructureItemOTO> getCustomerCategoryStructureItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets total count of customer category structres
	 *
	 * @param aDataFilter data filter
	 * @return total count of customer category structres
	 */
	Long getCustomerCategoryStructureItemCount(BCiDataFilterITO<?> aDataFilter);

	/* Customer Category Structure Item */

	/**
	 * Finds Customer Category Structure Item EO
	 *
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aCustomerCategoryId customer category id
	 * @return customer category structure item eo
	 */
	BCcCustomerCategoryStructureItemEO findCustomerCategoryStructureItem(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aCustomerCategoryId);

	/**
	 * Inserts Customer Category Structure Item EO
	 *
	 * @param aCustomerCategoryStructureItemEO Customer Category Structure Item EO
	 * @return reloaded Customer Category Structure Item EO
	 */
	BCcCustomerCategoryStructureItemEO insertCustomerCategoryStructureItem(
			BCcCustomerCategoryStructureItemEO aCustomerCategoryStructureItemEO);

	/**
	 * Deletes customer category structure item EO
	 *
	 * @param aCustomerCategoryStructureItemEO customer category structure item EO
	 */
	void deleteCustomerCategoryStructureItem(
			BCcCustomerCategoryStructureItemEO aCustomerCategoryStructureItemEO);

	/**
	 * Gets list of customer category structure items
	 *
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aCustomerCategoryIdList customer categories of items
	 * @param aAscendingOrder ascending order
	 * @return list of customer category structure items
	 */
	List<BCcCustomerCategoryStructureItemEO> getCustomerCategoryStructureItemList(
			BCcDataId aCustomerCategoryStructureId,
			List<BCcDataId> aCustomerCategoryIdList,
			Boolean aAscendingOrder);

	/* Customer Category Structure Item Transaction */

	/**
	 * Finds Customer Category Structure Item Transaction EO
	 *
	 * @param aTransactionId transaction id
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aCustomerCategoryId customer category id
	 * @return customer category structure item transaction eo
	 */
	BCcCustomerCategoryStructureItemTransactionEO findCustomerCategoryStructureItemTransactionEO(
			BCcDataId aTransactionId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aCustomerCategoryId);

	/**
	 * Inserts customer category structure item transaction EO
	 *
	 * @param aTransactionEO EO to insert
	 * @return reloaded EO
	 */
	BCcCustomerCategoryStructureItemTransactionEO insertCustomerCategoryStructureItemTransaction(
			BCcCustomerCategoryStructureItemTransactionEO aTransactionEO);

	/**
	 * Retrieves list of Customer Category Structure Item Transaction EO
	 *
	 * @param aTransactionId transaction id
	 * @param aIsDeleted is deleted
	 * @return list of Customer Category Structure Item Transaction EO
	 */
	List<BCcCustomerCategoryStructureItemTransactionEO> getCustomerCategoryStructureItemTransactionList(
			BCcDataId aTransactionId,
			Boolean aIsDeleted);

	/* Customer category structure item context */

	/**
	 * inserts Customer category structure item context
	 *
	 * @param aCustomerCategoryStructureItemContextEO Customer category structure item context
	 * @return refreshed Customer category structure item context
	 */
	BCcCustomerCategoryStructureItemContextEO insertCustomerCategoryStructureItemContext(BCcCustomerCategoryStructureItemContextEO aCustomerCategoryStructureItemContextEO);

	/**
	 * Gets customer category structure item context list
	 *
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aDataSourceType data source type
	 * @return customer category structure item context list
	 */
	List<BCcCustomerCategoryStructureItemContextEO> getCustomerCategoryStructureItemContextList(
			BCcDataId aCustomerCategoryStructureId, BCnDataSourceType aDataSourceType);

	/* Effective Customer Category Structure */

	/**
	 * Finds the effective customer category structure according to the customer category code
	 *
	 * @param aCustomerCategoryStructureId the identifier of customer category structure
	 * @param aCustomerCategoryCode the customer category code
	 * @return the effective customer category structure or null
	 */
	BCcEffectiveCustomerCategoryStructureEO findEffectiveCustomerCategoryStructure(
			BCcDataId aCustomerCategoryStructureId,
			String aCustomerCategoryCode);

	/**
	 * Gets effective customer category structure list
	 *
	 * @param aCustomerCategoryStructureId identifier of customer category structure
	 * @param aCustomerCategoryIdCollection the collection of customer category identifiers
	 * @param aAscendingOrder ascending/descending order
	 * @return the effective customer category structure list
	 */
	List<BCcEffectiveCustomerCategoryStructureEO> getEffectiveCustomerCategoryStructureList(
			BCcDataId aCustomerCategoryStructureId,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			Boolean aAscendingOrder);

	/**
	 * Gets customer category ids list
	 *
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @return id list
	 */
	List<BCcDataId> getEffectiveCustomerCategoryStructureIdList(BCcDataId aCustomerCategoryStructureId);

	/**
	 * Gets customer category structure EO
	 *
	 * @param aCustomerCategoryId customer category identifier
	 * @param aCustomerCategoryStructureId customer category structure idetifier
	 * @return customer category structure EO
	 */
	BCcEffectiveCustomerCategoryStructureEO getEffectiveCustomerCategoryStructure(
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId);

	/* Effective Customer Category Structure Transaction */

	/**
	 * Gets customer category structure transaction EO
	 *
	 * @param aTransactionId transaction identifier
	 * @param aCustomerCategoryId customer category identifier
	 * @param aCustomerCategoryStructureId customer category structure identifier
	 * @return customer category structure transaction EO
	 */
	BCcEffectiveCustomerCategoryStructureTransactionEO findEffectiveCustomerCategoryStructureTransaction(
			BCcDataId aTransactionId,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId);

	/* Effective Customer Category Structure Transaction Item */

	/**
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionalId transaction id
	 * @param aIsCustomerCategoryChannel is customer category channel
	 * @param aParentCustomerCategoryId parent customer category id
	 * @param aParentCustomerCategoryFilterEnabled if true the null value of aParentCustomerCategoryId is used to identify tree top level
	 * @param aAscendingOrder ascending/descending order
	 * @return the effective customer category structure transaction list
	 */
	List<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO> getEffectiveCustomerCategoryStructureTransactionItemList(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionalId,
			Boolean aIsCustomerCategoryChannel,
			BCcDataId aParentCustomerCategoryId,
			boolean aParentCustomerCategoryFilterEnabled,
			Boolean aAscendingOrder);

	/**
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionalId transaction id
	 * @param aCustomerCategoryId customer category id
	 * @return effective customer category structure item
	 */
	BCiEffectiveCustomerCategoryStructureTransactionalItemOTO findEffectiveCustomerCategoryStructureTransactionItem(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionalId,
			BCcDataId aCustomerCategoryId);

	/**
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aTransactionalId transaction id
	 * @param aCustomerCategoryId customer category id
	 * @return effective customer category structure item
	 */
	BCiEffectiveCustomerCategoryStructureTransactionalItemOTO getEffectiveCustomerCategoryStructureTransactionItem(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionalId,
			BCcDataId aCustomerCategoryId);

	/* Rest */

	/**
	 * Inserts customer category structure compatibility EO
	 *
	 * @param aCustomerCategoryStructureCompatibilityEO customer category structure compatibility EO
	 * @return inserted EO
	 */
	BCcCustomerCategoryStructureCompatibilityEO insertCustomerCategoryStructureCompatibility(BCcCustomerCategoryStructureCompatibilityEO aCustomerCategoryStructureCompatibilityEO);

	/**
	 * Gets processing type EOs
	 *
	 * @return list of processing type EOs
	 */
	List<BCcProcessingTypeEO> getProcessingTypeList();

	/**
	 * Gets customer cluster EO
	 *
	 * @param aCustomerClusterId customer cluster id
	 * @param aLockMode lock mode
	 * @return customer cluster EO
	 */
	BCcCustomerClusterEO getCustomerCluster(BCcDataId aCustomerClusterId, LockMode aLockMode);

}

package com.bcpraha.prj.sdsc.dal.dao.dealer;

import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDealerPartnershipEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalGsDealerEO;

/**
 * <p>
 * Title: {@link BCiDealerDAO}
 * </p>
 * <p>
 * Description: Dealer DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1527 $
 * @date 2.6.2016 21:51:21
 */
public interface BCiDealerDAO extends BCiCommonDAO {

	/**
	 * Gets the dealer
	 *
	 * @param aDealerId the identifier of the dealer
	 * @param aLockMode the lock mode
	 * @return the dealer
	 */
	BCcDealerEO getDealer(BCcDataId aDealerId, LockMode aLockMode);

	/**
	 * Finds the dealer according to the dealer number
	 *
	 * @param aDealerNumber the dealer number
	 * @return the dealer or <code>null</code>
	 */
	BCcDealerEO findDealer(String aDealerNumber);

	/**
	 * Finds the dealer according to the external GS dealer
	 *
	 * @param aExternalGsDealerIdent the external GS dealer Id
	 * @return the dealer or <code>null</code>
	 */
	BCcDealerEO findDealer(Long aExternalGsDealerIdent);

	/**
	 * Inserts dealer
	 *
	 * @param aDealerEO dealer EO
	 * @return inserted dealer
	 */
	BCcDealerEO insertDealer(BCcDealerEO aDealerEO);

	/**
	 * Gets dealer list
	 *
	 * @return dealer list
	 */
	List<BCcDealerEO> getDealerList();

	/**
	 * Gets id list of dealer ids
	 *
	 * @return List of dealer ids
	 */
	List<BCcDataId> getDealerIdList();

	/* Dealer partnership */

	/**
	 * Finds dealer partnership
	 *
	 * @param aYear the year
	 * @param aExternalDealerGroupIdent Identifier of external dealer group
	 * @return dealer partnership or <code>null</code> (if the external dealer group was not found)
	 */
	BCcDealerPartnershipEO findDealerPartnership(Integer aYear, Long aExternalDealerGroupIdent);

	/**
	 * Gets dealer partnership EO
	 *
	 * @param aDealerPartnershipId the dealer partnership
	 * @param aLockMode lock mode
	 * @return dealer partnership
	 */
	BCcDealerPartnershipEO getDealerPartnership(BCcDataId aDealerPartnershipId, LockMode aLockMode);

	/**
	 * Inserts dealer partnership
	 *
	 * @param aDealerPartnershipEO dealer partnership
	 * @return inserted dealer partnership
	 */
	BCcDealerPartnershipEO insertDealerPartnership(BCcDealerPartnershipEO aDealerPartnershipEO);

	/**
	 * Deletes dealer partnership
	 *
	 * @param aDealerPartnershipEO dealer partnership
	 */
	void deleteDealerPartnership(BCcDealerPartnershipEO aDealerPartnershipEO);

	/**
	 * Gets dealer partnership
	 *
	 * @return dealer partnership list
	 */
	List<BCcDealerPartnershipEO> getDealerPartnershipList();

	/**
	 * Gets dealer partnership ids
	 *
	 * @return dealer partnership id list
	 */
	List<BCcDataId> getDealerPartnershipIdList();


	/* External GS dealer */

	/**
	 * Finds external GS dealer
	 *
	 * @param aDealerIdent Dealer ident
	 * @return external GS dealer or <code>null</code> if the record was not found
	 */
	BCcExternalGsDealerEO findExternalGsDealer(Long aDealerIdent);

	/**
	 * Finds external GS dealer
	 *
	 * @param aDealerNumber Dealer number
	 * @return external GS dealer or <code>null</code> if the record was not found
	 */
	BCcExternalGsDealerEO findExternalGsDealer(String aDealerNumber);

	/**
	 * Resolves list of the external GS dealers from the same dealer group
	 *
	 * @param aDealerGroupId Identifier of the dealer group
	 * @param aYear the year
	 * @return list of the external GS dealers
	 */
	List<BCcExternalGsDealerEO> getExternalGsDealerList(Long aDealerGroupId, Integer aYear);

	/**
	 * Resolves list of the external GS dealers according to the filter criteria
	 *
	 * @param aIsADealer Indicates whether only A-Dealers are resolved
	 * @param aDealerExist Indicates whether local dealer record exist
	 * @return list of the external GS dealers
	 */
	List<BCcExternalGsDealerEO> getExternalGsDealerList(
			Boolean aIsADealer,
			Boolean aDealerExist);

	/**
	 * Resolves dealer number list of the external GS dealers
	 *
	 * @param aIsADealer Indicates whether only A-Dealers are resolved
	 * @param aDealerExist Indicates whether local dealer record exist
	 * @return list of dealer number of the external GS dealers
	 */
	List<String> getExternalGsDealerNumberList(
			Boolean aIsADealer,
			Boolean aDealerExist);

}

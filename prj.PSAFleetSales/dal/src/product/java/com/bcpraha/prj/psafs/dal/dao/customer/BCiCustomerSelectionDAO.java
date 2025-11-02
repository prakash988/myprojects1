package com.bcpraha.prj.psafs.dal.dao.customer;

import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSelectionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSelectionMemberItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSelectionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSelectionMemberEO;

/**
 * <p>
 * Title: {@link BCiCustomerSelectionDAO}
 * </p>
 * <p>
 * Description: Customer selection DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1591 $
 * @date 13.8.2014 23:43:21
 */
public interface BCiCustomerSelectionDAO extends BCiCommonDAO {

	/* Customer selection */

	/**
	 * Gets customer selection
	 *
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @param aLockMode Lock mode
	 * @return customer selection
	 */
	BCcCustomerSelectionEO getCustomerSelection(BCcDataId aCustomerSelectionId, LockMode aLockMode);

	/**
	 * Finds the customer selection according to the customer selection name
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerSelectionName The customer selection name
	 * @return found customer selection of <code>null</code>
	 */
	BCcCustomerSelectionEO findCustomerSelection(BCcDataId aMandantId, String aCustomerSelectionName);

	/**
	 * Inserts customer selection
	 *
	 * @param aCustomerSelectionEO Customer selection EO
	 * @return reloaded customer selection
	 */
	BCcCustomerSelectionEO insertCustomerSelection(BCcCustomerSelectionEO aCustomerSelectionEO);

	/**
	 * Deletes customer selection data
	 *
	 * @param aCustomerSelectionEO Customer selection EO
	 */
	void deleteCustomerSelection(BCcCustomerSelectionEO aCustomerSelectionEO);

	/**
	 * Finds customer selection data according to specified search pattern
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aSearchPattern Search pattern
	 * @return List of found customer selections
	 */
	List<BCcCustomerSelectionEO> resolveCustomerSelectionList(BCcDataId aMandantId, String aSearchPattern);

	/**
	 * Get list of currently filtered customer selections
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter customer selection data filter
	 * @return customer selection item list
	 */
	List<BCiCustomerSelectionItemOTO> getCustomerSelectionItemList(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available customer selections.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter customer selection data filter
	 * @return total count of available customer selections.
	 */
	Long getCustomerSelectionItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);

	/* Customer selection member */

	/**
	 * Gets customer selection member
	 *
	 * @param aCustomerSelectionMemberId Identifier of the customer selection member
	 * @param aLockMode Lock mode
	 * @return customer selection member
	 */
	BCcCustomerSelectionMemberEO getCustomerSelectionMember(BCcDataId aCustomerSelectionMemberId, LockMode aLockMode);

	/**
	 * Finds the customer selection member
	 *
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerPersonId Identifier of the customer person
	 * @param aIsPreferredCustomerPersonInterest Indicates whether the customer person interest is
	 * 		preferred or not
	 * @return found customer selection member or <code>null</code>
	 */
	BCcCustomerSelectionMemberEO findCustomerSelectionMember(
			BCcDataId aCustomerSelectionId,
			BCcDataId aCustomerId,
			BCcDataId aCustomerPersonId,
			boolean aIsPreferredCustomerPersonInterest);

	/**
	 * Inserts customer selection member
	 *
	 * @param aCustomerSelectionMemberEO Customer selection member EO
	 * @return reloaded customer selection member
	 */
	BCcCustomerSelectionMemberEO insertCustomerSelectionMember(BCcCustomerSelectionMemberEO aCustomerSelectionMemberEO);

	/**
	 * Deletes customer selection member data
	 *
	 * @param aCustomerSelectionMemberEO Customer selection member EO
	 */
	void deleteCustomerSelectionMember(BCcCustomerSelectionMemberEO aCustomerSelectionMemberEO);

	/**
	 * Gets the list of customer selection members for the customer selection
	 *
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @return the list of customer selection members
	 */
	List<BCcCustomerSelectionMemberEO> getCustomerSelectionMemberList(BCcDataId aCustomerSelectionId);

	/**
	 * Counts the customer selection members
	 *
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @param aCustomerPersons Indicates whether the records with customer persons are considered or
	 * 		not
	 * @return the number of customer selection members
	 */
	Integer countCustomerSelectionMembers(BCcDataId aCustomerSelectionId, Boolean aCustomerPersons);

	/**
	 * Get list of currently filtered customer selection members
	 *
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @param aDataFilter customer selection member data filter
	 * @return customer selection member item list
	 */
	List<BCiCustomerSelectionMemberItemOTO> getCustomerSelectionMemberItemList(
			BCcDataId aCustomerSelectionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available customer selection members.
	 *
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @param aDataFilter customer selection member data filter
	 * @return total count of available customer selection members
	 */
	Long getCustomerSelectionMemberItemCount(
			BCcDataId aCustomerSelectionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Resolves the list of customers from the given selection which are connected with the customer
	 * interest (or not connected)
	 *
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @param aCustomerInterestId The identifier of the customer interest
	 * @param aCustomerInterestExists Indicates whether the customer interest should exist or not
	 * @return the list of customers
	 */
	List<BCcCustomerEO> resolveCustomerList(BCcDataId aCustomerSelectionId, BCcDataId aCustomerInterestId, boolean aCustomerInterestExists);

	/**
	 * Resolves the list of customer persons from the given selection which are connected with the customer
	 * interest (or not connected)
	 *
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @param aCustomerInterestId The identifier of the customer interest
	 * @param aCustomerInterestExists Indicates whether the customer interest should exist or not
	 * @return the list of customer persons
	 */
	List<BCcCustomerPersonEO> resolveCustomerPersonList(
			BCcDataId aCustomerSelectionId,
			BCcDataId aCustomerInterestId,
			boolean aCustomerInterestExists);

}

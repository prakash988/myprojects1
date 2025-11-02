package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.BCiGroupedKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCiCustomerTOResolver}
 * </p>
 * <p>
 * Description: Customer TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 19.3.2013 22:05:41
 * @version $Rev: 163 $
 */
public interface BCiCustomerTOResolver {

	/**
	 * Finds customers data according to specified search pattern
	 * 
	 * @param aSessionUser Session user
	 * @param aMandant Mandant
	 * @param aCustomerRelationTypes Array of the customer relation types
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerClassificationId Identifier of the customer classification
	 * @param aLastCustomerContractMinimalDate the last customer contract minimal date
	 * @param aSearchPattern Search pattern
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return List of found customers
	 */
	List<BCiCustomerKeyValueOTO> findCustomers(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aExcludedCustomerIds,
			BCcDataId aCustomerClassificationId,
			Date aLastCustomerContractMinimalDate,
			String aSearchPattern, 
			boolean aWriteableAccess);

	/**
	 * Finds customer persons data according to specified search pattern
	 * 
	 * @param aSessionUser Session user
	 * @param aMandant Mandant
	 * @param aSearchPattern Search pattern
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return List of found customer persons
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> findCustomerPersons(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			String aSearchPattern,
			boolean aWriteableAccess);

	/**
	 * Gets the list of customer branches
	 * 
	 * @param aSessionUser Session user
	 * @param aActive Activity flag
	 * @return the list of customer branches
	 */
	List<BCiGroupedKeyValueOTO<BCcDataId, String>> getCustomerBranchList(BCiSessionUser aSessionUser, Boolean aActive);

	/**
	 * Gets the other mandant customer links
	 * 
	 * @param aSessionUser Session user
	 * @param aCustomerId The identifier of the customer
	 * @return the other mandant customer link
	 */
	BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> getOtherMandantCustomerLinks(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves customer vehicle segment data
	 * 
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer data
	 * @return vehicle segment data
	 */
	BCcCustomerVehicleSegmentData resolveCustomerVehicleSegmentData(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO);

	/**
	 * Finds the responsible KAM user for given customer
	 * 
	 * @param aCustomerEO the customer EO
	 * @return the responsible KAM user or <code>null</code>
	 */
	BCcUserEO findSalesAreaResponsibleKamUser(BCcCustomerEO aCustomerEO);

	/**
	 * Finds the responsible B2B user for given customer
	 * 
	 * @param aCustomerEO the customer EO
	 * @return the responsible B2B user or <code>null</code>
	 */
	BCcUserEO findSalesAreaResponsibleB2bUser(BCcCustomerEO aCustomerEO);

}

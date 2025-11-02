package com.bcpraha.prj.sdsc.bl.facade.system;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSalesmanContextSelectionDataOTO;

/**
 * <p>
 * Title: {@link BCiSystemFacade}
 * </p>
 * <p>
 * Description: System facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 715 $
 * @date 7.2.2013 16:19:18
 */
@Validated
public interface BCiSystemFacade {

	/**
	 * Gets salesman context selection data
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @return salesman context selection data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSalesmanContextSelectionDataOTO getSalesmanContextSelectionData(BCcDataId aCompetitionId);

	/**
	 * Update user state
	 */
	void updateUsersState();

	/**
	 * Withdraws incactive users
	 *
	 * @param aInactiveMaxDayCount max days in inactive state
	 */
	void withdrawInactiveUsers(int aInactiveMaxDayCount);

	/**
	 * Confirms that the user has read the system message
	 *
	 * @param aSystemMessageId Identifier of the system message
	 */
	void confirmSystemMessage(@NotNull BCcDataId aSystemMessageId);

	/* Support methods */

	/**
	 * Gets the URL according to the application module
	 *
	 * @param aApplicationModule the application module
	 * @return the URL
	 */
	String getApplicationUrl(BCnApplicationModule aApplicationModule);

	/**
	 * Gets list of available salesmen
	 *
	 * @param aSearchPattern search pattern
	 * @param aOnlyActive only active
	 * @return list of available salesman
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSalesmanList(String aSearchPattern, boolean aOnlyActive);

	/**
	 * Gets list of available salesmen
	 *
	 * @param aSearchPattern search pattern
	 * @return list of available salesman
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableRegionList(String aSearchPattern);

	/**
	 * Gets list of available salesmen
	 *
	 * @param aSearchPattern search pattern
	 * @return list of available salesman
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableDistrictList(String aSearchPattern);

	/**
	 * Updates data of all salesmans
	 */
	void updateSalesmanData();

	/**
	 * Imports the dealers data
	 */
	void importDealerData();
}

package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCentralAccountGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiCentralAccountBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiCentralAccountDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiCentralAccountRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiChangedCentralAccountITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiNewCentralAccountITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiCentralAccountFacade}
 * </p>
 * <p>
 * Description: Central Account Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.07.2024 12:50
 */
@Validated
public interface BCiCentralAccountFacade {

	/**
	 * gets central account browse view
	 *
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCentralAccountBrowseViewOTO getCentralAccountBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies central account grid configuration
	 *
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration
	 * @return central account grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCentralAccountGridConfiguration(
			@NotNull BCnCentralAccountGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Gets protocol mass operation browse export async process
	 *
	 * @param aFilter filter
	 * @return protocol mass operation browse export async process
	 */
	@NotNull
	String getCentralAccountExportAsyncProcess(
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * gets central account detail
	 *
	 * @param aCentralAccountId central account detail
	 * @return central account detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCentralAccountDetailOTO getCentralAccountDetail(@NotNull BCcDataId aCentralAccountId);

	/**
	 * gets central account detail for new
	 *
	 * @return central account detail for new
	 */
	@NotNull
	@ValidTO
	BCiCentralAccountDetailOTO getCentralAccountDetailForNew();

	/**
	 * Creates central account
	 *
	 * @param aNewCentralAccountITO new central account ito
	 * @return central account id
	 */
	@NotNull
	BCcDataId createCentralAccount(@NotNull @Valid @ValidTO BCiNewCentralAccountITO aNewCentralAccountITO);

	/**
	 * Finds the list of particular RRDI numbers
	 *
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aSearchPattern search pattern
	 * @return the list of particular RRDI numbers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCentralAccountRrdiNumberKeyValueOTO> findRrdiNumbers(
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			String aSearchPattern);

	/**
	 * Modifies central account
	 *
	 * @param aChangedCentralAccountITO changed central account ITO
	 */
	void modifyCentralAccount(@NotNull @Valid @ValidTO BCiChangedCentralAccountITO aChangedCentralAccountITO);

	/**
	 * Deletes central account
	 *
	 * @param aCentralAccountId central account id
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteCentralAccount(@NotNull BCcDataId aCentralAccountId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets available market list
	 *
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

	/**
	 * Gets available mandant list
	 *
	 * @param aMarketId market id
	 * @return available mandant list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantList(@NotNull BCcDataId aMarketId);

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

	/**
	 * @return available mandant list for filter
	 */
	@NotNull
	List<BCnMandant> getAvailableFilterMandantList();

	/**
	 * @return available filter protocol sales type list
	 */
	@NotNull
	List<BCnProtocolSalesType> getAvailableFilterProtocolSaleTypeList();

}

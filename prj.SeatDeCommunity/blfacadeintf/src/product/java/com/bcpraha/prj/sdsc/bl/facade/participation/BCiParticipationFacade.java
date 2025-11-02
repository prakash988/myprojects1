package com.bcpraha.prj.sdsc.bl.facade.participation;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnUserGridViewType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiSalesmanRegistrationITO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocDealerAgreementOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocUserAgreementITO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocUserAgreementOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocUserSummaryOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiUserBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiParticipationFacade}
 * </p>
 * <p>
 * Description: Participation facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.01.2019 16:24
 */
@Validated
public interface BCiParticipationFacade {

	/**
	 * Modifies the view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyParticipationViewConfiguration(
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets user agreement
	 *
	 * @return user agreement
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiTocUserAgreementOTO getTocUserAgreement();

	/**
	 * Gets user summary
	 *
	 * @return user summary
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiTocUserSummaryOTO getTocUserSummary();

	/**
	 * Register salesman
	 *
	 * @param aSalesmanRegistrationITO data
	 */
	void registerSalesman(@NotNull @Valid @ValidTO BCiSalesmanRegistrationITO aSalesmanRegistrationITO);

	/**
	 * Accepts the last agreement
	 *
	 * @param aUserAgreementITO data
	 */
	void acceptTermOfConditions(@NotNull @Valid @ValidTO BCiTocUserAgreementITO aUserAgreementITO);

	/**
	 * Rejects agreement
	 */
	void rejectTermOfConditions();

	/**
	 * Modifies the user sale competition email
	 *
	 * @param aEmail the sale competition email
	 * @param aChangeTimestamp the change time stamp
	 */
	void modifySalesCompetitionEmail(
			@NotNull @Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.SC_EMAIL_LENGTH) String aEmail,
			@NotNull Long aChangeTimestamp);

	/**
	 * Modifies the view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyDealerParticipationViewConfiguration(
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets user agreement
	 *
	 * @return user agreement
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiTocDealerAgreementOTO getTocDealerAgreement();

	/**
	 * Accept dealer term of condition
	 *
	 * @param aAgreementId agreement id
	 */
	void acceptDealerTermOfConditions(@NotNull BCcDataId aAgreementId);

	/**
	 * Rejects dealer term of condition
	 *
	 * @param aAgreementId agreement id
	 */
	void rejectDealerTermOfConditions(@NotNull BCcDataId aAgreementId);

	/**
	 * Modifies the view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyUserListViewConfiguration(
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets user browse view
	 *
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiUserBrowseViewOTO getUserBrowseView(
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyUserGridConfiguration(
			@NotNull BCnUserGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getUserBrowseExportAsyncProcess(
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/* Reports */

	/**
	 * Generates the user list report
	 *
	 * @return process identifier.
	 */
	@NotNull
	String getUserListReportAsyncProcess();

}

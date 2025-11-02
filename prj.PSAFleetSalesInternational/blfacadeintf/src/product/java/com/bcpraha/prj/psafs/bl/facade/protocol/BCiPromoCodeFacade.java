package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Date;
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
import com.bcpraha.prj.psafs.bl.common.grid.BCnPromoCodeGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnPromoCodeGroupGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiChangedPromoCodeGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiChangedPromoCodeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiNewPromoCodeGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiNewPromoCodeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeGroupBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeSubSubChannelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiPromoCodeFacade}
 * </p>
 * <p>
 * Description: promo code facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2020 4:48 PM
 */
@Validated
public interface BCiPromoCodeFacade {

	/**
	 * Get list of currently filtered promo code groups and their total count.
	 *
	 * @param aDataFilter data filter
	 * @return promo code group browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoCodeGroupBrowseViewOTO getPromoCodeGroupBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify promo code group grid configuration according to given view type.
	 *
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyPromoCodeGroupGridConfiguration(
			@NotNull BCnPromoCodeGroupGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Creates the asynchronous process for exporting promo code group data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getPromoCodeGroupBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets promo code group detail
	 *
	 * @param aPromoCodeGroupId the identifier of the promo code group
	 * @return promo code group detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoCodeGroupDetailOTO getPromoCodeGroupDetail(@NotNull BCcDataId aPromoCodeGroupId);

	/**
	 * Creates new promo code group
	 *
	 * @param aNewPromoCodeGroupITO the input data
	 * @return identifier of the new promo code group
	 */
	@NotNull
	BCcDataId createPromoCodeGroup(@NotNull @Valid @ValidTO BCiNewPromoCodeGroupITO aNewPromoCodeGroupITO);

	/**
	 * Modifies promo code group
	 *
	 * @param aChangedPromoCodeGroupITO the input data
	 */
	void modifyPromoCodeGroup(@NotNull @Valid @ValidTO BCiChangedPromoCodeGroupITO aChangedPromoCodeGroupITO);

	/**
	 * Deletes promo code group
	 *
	 * @param aPromoCodeGroupId the identifier of the promo code group
	 * @param aChangeTimestamp change time stamp
	 */
	void deletePromoCodeGroup(@NotNull BCcDataId aPromoCodeGroupId, @NotNull Long aChangeTimestamp);

	/**
	 * Get list of currently filtered promo code and their total count.
	 *
	 * @param aDataFilter data filter
	 * @return promo code browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoCodeBrowseViewOTO getPromoCodeBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify promo code grid configuration according to given view type.
	 *
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyPromoCodeGridConfiguration(
			@NotNull BCnPromoCodeGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Creates the asynchronous process for exporting promo code data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getPromoCodeBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets promo code detail
	 *
	 * @param aPromoCodeId the identifier of the promo code
	 * @return promo code detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoCodeDetailOTO getPromoCodeDetail(@NotNull BCcDataId aPromoCodeId);

	/**
	 * Gets promo code detail
	 *
	 * @return promo code detail
	 */
	@NotNull
	@ValidTO
	BCiPromoCodeDetailOTO getPromoCodeDetailForNew();

	/**
	 * Gets promo code history
	 *
	 * @param aPromoCodeId the promo code id
	 * @return promo code history
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiPromoCodeHistoryItemOTO> getPromoCodeHistoryList(@NotNull BCcDataId aPromoCodeId);

	/**
	 * Creates new promo code
	 *
	 * @param aNewPromoCodeITO the input data
	 * @return identifier of the new promo code
	 */
	@NotNull
	BCcDataId createPromoCode(@NotNull @Valid @ValidTO BCiNewPromoCodeITO aNewPromoCodeITO);

	/**
	 * Modifies promo code
	 *
	 * @param aChangedPromoCodeITO the input data
	 */
	void modifyPromoCode(@NotNull @Valid @ValidTO BCiChangedPromoCodeITO aChangedPromoCodeITO);

	/**
	 * Deletes promo code
	 *
	 * @param aPromoCodeId the identifier of the promo code
	 * @param aChangeTimestamp change time stamp
	 */
	void deletePromoCode(@NotNull BCcDataId aPromoCodeId, @NotNull Long aChangeTimestamp);

	/**
	 * Validates the promo code attributes
	 *
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aPromoCodeId promo code id
	 * @param aPromoCode The promo code
	 * @param aValidSince Valid since date
	 * @param aValidUntil Valid until date
	 * @param aSubSubChannelIdList sub sub channel id list
	 * @return The result of the validation
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoCodeValidationResultOTO validatePromoCodeAttributes(
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aPromoCodeId,
			String aPromoCode,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aSubSubChannelIdList);

	/**
	 * Gets available promo code list
	 *
	 * @param aPromoCodeId promo code id
	 * @param aSearchPattern the search pattern
	 * @return promo code list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoCodeGroupList(BCcDataId aPromoCodeId, String aSearchPattern);

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

	/**
	 * @param aMarketId the market id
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
	 * @param aMarketId market id
	 * @param aPromoCodeId promo code id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return available sub sub channel list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiPromoCodeSubSubChannelOTO> getAvailableSubSubChannelList(
			@NotNull BCcDataId aMarketId,
			BCcDataId aPromoCodeId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil);
}

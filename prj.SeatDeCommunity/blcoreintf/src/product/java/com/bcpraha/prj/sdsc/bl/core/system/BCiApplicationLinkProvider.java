package com.bcpraha.prj.sdsc.bl.core.system;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;

/**
 * <p>
 * Title: {@link BCiApplicationLinkProvider}
 * </p>
 * <p>
 * Description: Application link provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 22. 12. 2016 14:15:40
 */
/* HPTASK simon.kohout 17.09.2020 12:10 integrate department */
public interface BCiApplicationLinkProvider {

	/**
	 * Gets application link
	 *
	 * @param aApplicationModule application module
	 * @param aDepartment department
	 * @return application link
	 */
	String getApplicationLink(BCnApplicationModule aApplicationModule, BCnDepartment aDepartment);

	/**
	 * Resolves whether the link is internal
	 *
	 * @param aUrl URL
	 * @return true if the link is internal
	 */
	boolean isInternalLink(String aUrl);

	/**
	 * Create link to forum topic article
	 *
	 * @param aForumTopicId forum topic id
	 * @param aArticleId article id
	 * @param aDepartment department
	 * @return link
	 */
	String createForumTopicArticleLink(
			BCcDataId aForumTopicId,
			BCcDataId aArticleId,
			BCnDepartment aDepartment);

	/**
	 * Creates link to gallery
	 *
	 * @param aGalleryId gallery id
	 * @param aDepartment department
	 * @return link
	 */
	String createGalleryLink(BCcDataId aGalleryId, BCnDepartment aDepartment);

	/**
	 * Create link to gallery media
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @param aDepartment department
	 * @return link
	 */
	String createGalleryMediaLink(
			BCcDataId aGalleryId,
			BCcDataId aGalleryMediaId,
			BCnDepartment aDepartment);

	/**
	 * Creates link to gallery media article
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @param aArticleId article id
	 * @param aDepartment department
	 * @return link
	 */
	String createGalleryMediaArticleLink(
			BCcDataId aGalleryId,
			BCcDataId aGalleryMediaId,
			BCcDataId aArticleId, BCnDepartment aDepartment);

	/**
	 * Creates slot machine link
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanId the identifier of the salesman
	 * @param aDepartment department
	 * @return slot machine link
	 */
	String createSlotMachineLink(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanId, BCnDepartment aDepartment);

	/**
	 * Creates slot machine configuration link
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aDepartment department
	 * @return slot machine configuration link
	 */
	String createSlotMachineConfigurationLink(BCcDataId aCompetitionId, BCnDepartment aDepartment);

	/**
	 * Creates spinning wheel link
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanId the identifier of the salesman
	 * @param aDepartment department
	 * @return spinning wheel link
	 */
	String createSpinningWheelLink(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanId, BCnDepartment aDepartment);

	/**
	 * Creates spinning wheel configuration link
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aDepartment department
	 * @return spinning wheel configuration link
	 */
	String createSpinningWheelConfigurationLink(BCcDataId aCompetitionId, BCnDepartment aDepartment);

	/**
	 * Creates salesman prize link
	 *
	 * @param aDepartment department
	 * @return salesman prize link
	 */
	String createSalesmanPrizeLink(BCnDepartment aDepartment);

	/**
	 * Prapares ulr params for sale registration list view
	 *
	 * @param aSaleRegistrationFilterType sale registration filter type
	 * @return link
	 */
	Map<String, String> prepareSaleRegistrationListUlrParams(BCnSaleRegistrationFilterType aSaleRegistrationFilterType);

	/**
	 * Encodes image id
	 *
	 * @param aImageId the identifier of the image
	 * @param aImageType the image type (optional)
	 * @return image src
	 */
	String encodeImageSrc(BCcDataId aImageId, BCnImageType aImageType);

	/**
	 * Decodes image src
	 *
	 * @param aImageSrc image src string
	 * @return image id
	 */
	BCcDataId decodeImageSrc(String aImageSrc);

}

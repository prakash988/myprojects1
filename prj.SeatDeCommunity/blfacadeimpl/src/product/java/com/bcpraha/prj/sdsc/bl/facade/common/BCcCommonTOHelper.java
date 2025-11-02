package com.bcpraha.prj.sdsc.bl.facade.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

import com.bcpraha.common.common.BCcgdFieldDescriptorOTO;
import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiGroupedKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCiTitleMessageOTO;
import com.bcpraha.common.common.BCigdFieldDescriptorOTO;
import com.bcpraha.common.common.BCigdGroupedKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.BCigdMessageOTO;
import com.bcpraha.common.common.BCigdTitleMessageOTO;
import com.bcpraha.common.common.datalist.BCigdBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordVersionOTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCigdRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCigdRecordVersionOTO;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCigdImageInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemNotificationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCigdSystemNotificationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCnSystemNotificationType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResponsiveImageEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCommonTOHelper}
 * </p>
 * <p>
 * Description: Common TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 639 $
 * @date 4.2.2013 11:12:02
 */
public abstract class BCcCommonTOHelper {

	/**
	 * Constructs {@link BCcCommonTOHelper}
	 */
	public BCcCommonTOHelper() {
	}

	/**
	 * Fills {@link BCiMessageOTO}
	 *
	 * @param aMessageOTO TO to fill
	 * @param aMessageType Message type
	 * @param aText Text
	 * @return Filled TO
	 */
	public BCigdMessageOTO fillMessageOTO(BCigdMessageOTO aMessageOTO, BCnMessageType aMessageType, String aText) {

		aMessageOTO.setMessageType(aMessageType);
		aMessageOTO.setText(aText);

		return aMessageOTO;
	}

	/**
	 * Fills {@link BCiTitleMessageOTO}
	 *
	 * @param aTitledMessageOTO TO to fill
	 * @param aMessageType Message type
	 * @param aTitle Title
	 * @param aText Text
	 * @return Filled TO
	 */
	public BCigdTitleMessageOTO fillTitledMessageOTO(
			BCigdTitleMessageOTO aTitledMessageOTO,
			BCnMessageType aMessageType,
			String aTitle,
			String aText) {

		fillMessageOTO(aTitledMessageOTO, aMessageType, aText);

		aTitledMessageOTO.setTitle(aTitle);

		return aTitledMessageOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param <K> Type for a key
	 * @param <V> Type for a value
	 * @param aKeyValueOTO TO to fill
	 * @param aKey Key
	 * @param aValue Value
	 * @return Filled TO
	 */
	public <K, V> BCigdKeyValueOTO<K, V> fillKeyValueOTO(BCigdKeyValueOTO<K, V> aKeyValueOTO, K aKey, V aValue) {

		aKeyValueOTO.setId(aKey);
		aKeyValueOTO.setText(aValue);

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiGroupedKeyValueOTO}
	 *
	 * @param <K> Type for a key
	 * @param <V> Type for a value
	 * @param aKeyValueOTO TO to fill
	 * @param aGroupName Group name
	 * @param aKey Key
	 * @param aValue Value
	 * @return Filled TO
	 */
	public <K, V> BCigdGroupedKeyValueOTO<K, V> fillGroupedKeyValueOTO(
			BCigdGroupedKeyValueOTO<K, V> aKeyValueOTO,
			String aGroupName,
			K aKey,
			V aValue) {

		aKeyValueOTO.setGroupName(aGroupName);
		aKeyValueOTO.setId(aKey);
		aKeyValueOTO.setText(aValue);

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiRecordVersionOTO}
	 *
	 * @param aRecordVersionOTO TO to fill
	 * @param aPersistentEO Persistent EO
	 * @return Filled TO
	 */
	public BCigdRecordVersionOTO fillRecordVersionOTO(BCigdRecordVersionOTO aRecordVersionOTO, BCcCommonPersistentEO aPersistentEO) {

		aRecordVersionOTO.setChangeTimestamp(aPersistentEO.getChangeTimestamp());

		return aRecordVersionOTO;
	}

	/**
	 * Fills {@link BCiFieldDescriptorOTO}
	 *
	 * @param aFieldDescriptorOTO TO to fill
	 * @param aFieldName Field name
	 * @param aMandatory Mandatory flag
	 * @param aRecommended Recommended flag
	 * @return Filled TO
	 */
	public BCigdFieldDescriptorOTO fillFieldDescriptorOTO(
			BCigdFieldDescriptorOTO aFieldDescriptorOTO,
			String aFieldName,
			boolean aMandatory,
			boolean aRecommended) {

		aFieldDescriptorOTO.setFieldName(aFieldName);
		aFieldDescriptorOTO.setMandatory(aMandatory);
		aFieldDescriptorOTO.setRecommended(aRecommended);
		aFieldDescriptorOTO.setMessage(null);

		return aFieldDescriptorOTO;
	}

	/**
	 * Creates the list of field descriptors
	 *
	 * @param aMandatoryFieldNameList The list of mandatory fields
	 * @param aRecommendedFieldNameList The list of recommended fields
	 * @param aOptionalFieldNameList The list of optional fields
	 * @return the list of field descriptors
	 */
	public List<BCiFieldDescriptorOTO> createFieldDescriptorList(
			List<String> aMandatoryFieldNameList,
			List<String> aRecommendedFieldNameList,
			List<String> aOptionalFieldNameList) {
		if (aMandatoryFieldNameList.isEmpty() && aRecommendedFieldNameList.isEmpty()) {
			return Collections.emptyList();
		}

		List<BCiFieldDescriptorOTO> fieldDescriptionList = new ArrayList<>();

		for (String fieldName : aMandatoryFieldNameList) {
			BCiFieldDescriptorOTO fieldDescriptorOTO = fillFieldDescriptorOTO(new BCcgdFieldDescriptorOTO(), fieldName, true, false);
			fieldDescriptionList.add(fieldDescriptorOTO);
		}

		for (String fieldName : aRecommendedFieldNameList) {
			BCiFieldDescriptorOTO fieldDescriptorOTO = fillFieldDescriptorOTO(new BCcgdFieldDescriptorOTO(), fieldName, false, true);
			fieldDescriptionList.add(fieldDescriptorOTO);
		}

		for (String fieldName : aOptionalFieldNameList) {
			BCiFieldDescriptorOTO fieldDescriptorOTO = fillFieldDescriptorOTO(new BCcgdFieldDescriptorOTO(), fieldName, false, false);
			fieldDescriptionList.add(fieldDescriptorOTO);
		}

		return fieldDescriptionList;
	}

	/**
	 * @param aRecordPositionInResultSetOTO the TO to fill
	 * @param aRecordId the record Id
	 * @param aPage the page
	 * @param aRowIndex the row index
	 * @param aIsRecordFound is record found
	 * @return filled OTO
	 */
	public BCigdRecordPositionInResultSetOTO fillRecordPositionInResultSetOTO(
			BCigdRecordPositionInResultSetOTO aRecordPositionInResultSetOTO,
			BCcDataId aRecordId,
			Integer aPage,
			Integer aRowIndex,
			boolean aIsRecordFound
	) {

		aRecordPositionInResultSetOTO.setRecordId(aRecordId);
		aRecordPositionInResultSetOTO.setPage(aPage == null ? 0 : aPage);
		aRecordPositionInResultSetOTO.setRowIndex(aRowIndex == null ? 0 : aRowIndex);
		aRecordPositionInResultSetOTO.setIsRecordFound(aIsRecordFound);

		return aRecordPositionInResultSetOTO;
	}

	/**
	 * Creates the user OTO
	 *
	 * @param aUserEO The user data
	 * @return the user OTO
	 */
	public BCiKeyValueOTO<BCcDataId, String> createUserOTO(BCcUserEO aUserEO) {
		return createUserOTO(aUserEO, false);
	}

	/**
	 * Creates the user OTO
	 *
	 * @param aUserEO The user data
	 * @param aIncludeLogin Decides whether to append the login name to the displayed string
	 * @return the user OTO
	 */
	public BCiKeyValueOTO<BCcDataId, String> createUserOTO(BCcUserEO aUserEO, boolean aIncludeLogin) {

		if (aUserEO == null) {
			return null;
		}
		else {
			String displayName = resolveDisplayName(aUserEO, aIncludeLogin, false);
			return fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aUserEO.getUserId(), displayName);
		}
	}

	/**
	 * Creates the "ALL" item
	 *
	 * @return the item
	 */
	public BCiKeyValueOTO<BCcDataId, String> createAllItemOTO() {
		BCiKeyValueOTO<BCcDataId, String> allItemOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				null,
				""/* BCsLocalizator.getText(BCrgSDRPBundle.COMMON_ITEM_ALL) */);
		return allItemOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aSalesmanKeyValueOTO TO to fill
	 * @param aSalesmanEO salesman EO
	 * @return Filled TO
	 */
	public BCiKeyValueOTO<BCcDataId, String> fillSalesmanKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aSalesmanKeyValueOTO,
			BCcSalesmanEO aSalesmanEO) {

		BCcDealerEO dealerEO = aSalesmanEO.getDealer();

		String displayName = resolveDisplayName(aSalesmanEO.getUser(), true) + " (" + BCsCommonUtils.concatenateValues(
				dealerEO.getDealerName(),
				dealerEO.getDealerNumber()) + ")";

		aSalesmanKeyValueOTO.setId(aSalesmanEO.getSalesmanId());
		aSalesmanKeyValueOTO.setText(displayName);

		return aSalesmanKeyValueOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO TO to fill
	 * @param aDistrictEO district EO
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillDistrictKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcDistrictEO aDistrictEO) {

		fillKeyValueOTO(aKeyValueOTO, aDistrictEO.getDistrictId(), aDistrictEO.getDistrictName());

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO TO to fill
	 * @param aRegionEO region EO
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillRegionKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcRegionEO aRegionEO) {

		fillKeyValueOTO(aKeyValueOTO, aRegionEO.getRegionId(), aRegionEO.getRegionName());

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiImageInfoOTO}
	 *
	 * @param aImageInfoOTO TO to fill
	 * @param aImageEO image EO
	 * @return Filled TO
	 */
	public BCigdImageInfoOTO fillImageInfoOTO(BCigdImageInfoOTO aImageInfoOTO, BCcImageEO aImageEO) {

		Collection<BCcResponsiveImageEO> responsiveImageCollection = aImageEO.getResponsiveImageCollection();
		BCcResponsiveImageEO responsiveImageEO = responsiveImageCollection.stream()
				.max(Comparator.comparing(BCcResponsiveImageEO::getImageType))
				.orElseThrow(() -> new IllegalStateException("The image [" + aImageEO.getImageId() + "] doesn't contain any data!"));

		aImageInfoOTO.setImageId(aImageEO.getImageId());
		aImageInfoOTO.setWidth(responsiveImageEO.getWidth());
		aImageInfoOTO.setHeight(responsiveImageEO.getHeight());

		return aImageInfoOTO;
	}

	/**
	 * Fills {@link BCiSystemNotificationOTO}
	 *
	 * @param aSystemNotificationOTO TO to fill
	 * @param aSystemNotificationType notification type
	 * @param aMessage message
	 * @param aLinkText link text
	 * @param aViewType view type
	 * @param aUrlParamMap url params
	 * @return filled TO
	 */
	public BCigdSystemNotificationOTO fillSystemNotificationOTO(
			BCigdSystemNotificationOTO aSystemNotificationOTO,
			BCnSystemNotificationType aSystemNotificationType, String aMessage,
			String aLinkText,
			BCnViewType aViewType,
			Map<String, String> aUrlParamMap) {

		aSystemNotificationOTO.setNotificationType(aSystemNotificationType);
		aSystemNotificationOTO.setMessage(aMessage);
		aSystemNotificationOTO.setLinkText(aLinkText);
		aSystemNotificationOTO.setViewType(aViewType);
		aSystemNotificationOTO.setUrlParams(aUrlParamMap);

		return aSystemNotificationOTO;
	}

	/**
	 * Fills base data list OTO
	 *
	 * @param aBaseDataListOTO base data list
	 * @param aData data list
	 * @param aTotalCount total count
	 * @param <T> base data list type
	 * @param <S> data type
	 * @return Filled TO
	 */
	public <T extends BCigdBaseDataListOTO<S>, S extends BCiOutputDataObject> T fillBaseDataList(
			T aBaseDataListOTO,
			List<S> aData,
			Long aTotalCount) {

		aBaseDataListOTO.setData(aData);
		aBaseDataListOTO.setTotalCount(aTotalCount);

		return aBaseDataListOTO;
	}

	/**
	 * Resolves display name
	 *
	 * @param aUserEO User record
	 * @param aShowRealNameOfInactiveUser Indicates whether the real name is show for the inactive user as well
	 * @return Display name
	 */
	protected String resolveDisplayName(BCcUserEO aUserEO, boolean aShowRealNameOfInactiveUser) {
		return resolveDisplayName(aUserEO, false, aShowRealNameOfInactiveUser);
	}

	/**
	 * Resolves display name
	 *
	 * @param aUserEO User record
	 * @param aIncludeLogin Decides whether to append the login name to the displayed string
	 * @param aShowRealNameOfInactiveUser Indicates whether the real name is show for the inactive user as well
	 * @return Display name
	 */
	protected String resolveDisplayName(BCcUserEO aUserEO, boolean aIncludeLogin, boolean aShowRealNameOfInactiveUser) {

		if (aUserEO == null) {
			return null;
		}

		String result = BCsCommonUtils.resolveDisplayName(
				aUserEO.getFirstName(),
				aUserEO.getLastName(),
				BCnUserState.WITHDRAWN.equals(aUserEO.getState()),
				aShowRealNameOfInactiveUser);
		if (aIncludeLogin) {
			result += " (" + aUserEO.getLoginName() + ")";
		}
		return result;
	}

	/**
	 * Extract value from object or return null
	 *
	 * @param aValue optional value
	 * @param aExtractor extractor function
	 * @param <T> type of optional
	 * @param <S> type of returned value
	 * @return extracted value or null
	 */
	protected <T, S> S getValueOrNull(T aValue, Function<T, S> aExtractor) {
		return getValueOrDefault(aValue, aExtractor, null);
	}

	/**
	 * Extract value from object or return null
	 *
	 * @param aValue optional value
	 * @param aExtractor extractor function
	 * @param aDefaultValue default value
	 * @param <T> type of optional
	 * @param <S> type of returned value
	 * @return extracted value or null
	 */
	protected <T, S> S getValueOrDefault(T aValue, Function<T, S> aExtractor, S aDefaultValue) {
		Optional<T> optional = Optional.ofNullable(aValue);
		S extractedValue = optional.map(aExtractor).orElse(aDefaultValue);

		return extractedValue;
	}

}

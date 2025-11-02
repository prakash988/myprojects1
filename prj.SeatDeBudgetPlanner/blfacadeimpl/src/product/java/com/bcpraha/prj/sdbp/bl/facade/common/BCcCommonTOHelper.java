package com.bcpraha.prj.sdbp.bl.facade.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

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
import com.bcpraha.common.common.BCigdLocalizedEnumOTO;
import com.bcpraha.common.common.BCigdMessageOTO;
import com.bcpraha.common.common.BCigdTitleMessageOTO;
import com.bcpraha.common.common.datalist.BCigdBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiCustomerCategoryInfo;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiRecordVersionOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCigdRecordVersionOTO;
import com.bcpraha.prj.sdbp.bl.common.util.BCsLocalizedEnumUtils;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCigdModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCigdStartTransactionResultOTO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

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
	 * Fills {@link BCiMessageOTO}
	 *
	 * @param aMessageOTO TO to fill
	 * @param aMessageType Message type
	 * @param aMessageList message list
	 * @return Filled TO
	 */
	public BCigdMessageOTO fillMessageOTO(BCigdMessageOTO aMessageOTO, BCnMessageType aMessageType, List<String> aMessageList) {

		String message = aMessageList.stream().distinct().collect(Collectors.joining("<br><br>"));
		fillMessageOTO(aMessageOTO, aMessageType, message);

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
	 * @param aLocalizedEnumOTO TO to fill
	 * @param aEnum enum
	 * @return filled enum OTO
	 */
	public BCigdLocalizedEnumOTO fillLocalizedEnumOTO(BCigdLocalizedEnumOTO aLocalizedEnumOTO, BCiLocalizedEnumItem aEnum) {
		BCsLocalizedEnumUtils.fillLocalizedEnumOTO(aLocalizedEnumOTO, aEnum);
		return aLocalizedEnumOTO;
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
	 * Fills {@link BCiModificationResultOTO}
	 *
	 * @param aModificationResultOTO TO to fill
	 * @param aSuccess result state
	 * @param aMessageOTO message
	 * @return filled TO
	 */
	public BCigdModificationResultOTO fillModificationResultOTO(
			BCigdModificationResultOTO aModificationResultOTO,
			boolean aSuccess,
			BCiMessageOTO aMessageOTO) {

		aModificationResultOTO.setSuccess(aSuccess);
		aModificationResultOTO.setMessage(aMessageOTO);

		return aModificationResultOTO;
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
		aFieldDescriptorOTO.setInactive(false);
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
	 * Fills customer category key value OTO
	 *
	 * @param aKeyValueOTO key value OTO
	 * @param aCustomerCategoryInfo customer category info
	 * @param aCustomerCategoryLeafIdSet set of customer category leaves
	 * @return the filled OTO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillCustomerCategoryKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCiCustomerCategoryInfo aCustomerCategoryInfo,
			Set<BCcDataId> aCustomerCategoryLeafIdSet) {

		fillCustomerCategoryKeyValueOTO(
				aKeyValueOTO,
				aCustomerCategoryInfo,
				aCustomerCategoryLeafIdSet != null && aCustomerCategoryLeafIdSet.contains(aCustomerCategoryInfo.getCustomerCategoryId()));
		return aKeyValueOTO;
	}

	/**
	 * Fills customer category key value OTO
	 *
	 * @param aKeyValueOTO key value OTO
	 * @param aCustomerCategoryInfo customer category info
	 * @param aIncludeCode include code to text
	 * @return the filled OTO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillCustomerCategoryKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCiCustomerCategoryInfo aCustomerCategoryInfo, boolean aIncludeCode) {

		String text = aCustomerCategoryInfo.getCustomerCategoryName();
		if (aIncludeCode) {
			text += " (" + aCustomerCategoryInfo.getCustomerCategoryCode() + ")";
		}

		fillKeyValueOTO(
				aKeyValueOTO,
				aCustomerCategoryInfo.getCustomerCategoryId(),
				text);
		return aKeyValueOTO;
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
			String displayName = resolveDisplayName(aUserEO, aIncludeLogin);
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
	 * Fills {@link BCiStartTransactionResultOTO}
	 *
	 * @param aStartTransactionResultOTO TO to fill
	 * @param aTransactionEO transaction EO
	 * @param aIsReloadRequired is reload required
	 * @return Filled TO
	 */
	public BCigdStartTransactionResultOTO fillStartTransactionResultOTO(
			BCigdStartTransactionResultOTO aStartTransactionResultOTO,
			BCcTransactionEO aTransactionEO,
			boolean aIsReloadRequired) {

		aStartTransactionResultOTO.setTransactionId(aTransactionEO.getTransactionId());
		aStartTransactionResultOTO.setReloadRequired(aIsReloadRequired);

		return aStartTransactionResultOTO;
	}

	/**
	 * Creates document description
	 *
	 * @param aDocumentEO Document EO
	 * @return the document description
	 */
	protected BCiKeyValueOTO<BCcDataId, String> createDocumentDescriptionOTO(BCcDocumentEO aDocumentEO) {
		if (aDocumentEO == null) {
			return null;
		}
		else {
			BCiKeyValueOTO<BCcDataId, String> documentDescriptionOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aDocumentEO.getDocumentId(),
					aDocumentEO.getDocumentName());

			return documentDescriptionOTO;
		}
	}

	/**
	 * Resolves display name
	 *
	 * @param aUserEO User record
	 * @return Display name
	 */
	protected String resolveDisplayName(BCcUserEO aUserEO) {
		return resolveDisplayName(aUserEO, false);
	}

	/**
	 * Resolves display name
	 *
	 * @param aUserEO User record
	 * @param aIncludeLogin Decides whether to append the login name to the displayed string
	 * @return Display name
	 */
	protected String resolveDisplayName(BCcUserEO aUserEO, boolean aIncludeLogin) {

		if (aUserEO == null) {
			return null;
		}

		String result = BCsCommonUtils.resolveDisplayName(aUserEO.getFirstName(), aUserEO.getLastName());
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

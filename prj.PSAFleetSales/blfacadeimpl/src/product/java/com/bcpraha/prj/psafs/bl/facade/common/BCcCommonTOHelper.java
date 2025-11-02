package com.bcpraha.prj.psafs.bl.facade.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.BCcgdFieldDescriptorOTO;
import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiGroupedKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdFieldDescriptorOTO;
import com.bcpraha.common.common.BCigdGroupedKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.BCigdMessageOTO;
import com.bcpraha.common.common.datalist.BCigdBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordVersionOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCigdRecordVersionOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUserContext;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinkOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdOtherMandantDataLinkOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiDataDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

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

	protected static final String INVISIBLE_DATA = "xxx";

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
	 * Fills {@link BCiOtherMandantDataLinkOTO}
	 *
	 * @param <T> Type of the linked data
	 * @param aOtherMandantDataLinkOTO TO to fill
	 * @param aSessionUser Session user
	 * @param aLinkedDataId Identifier of the linked data
	 * @param aLinkedDataLabel the linked data label
	 * @param aLinkedData the linked data
	 * @param aLinkedMandant Mandant of the linked data
	 * @param aDataLinkPermissionLevel Permission level
	 * @return Filled TO
	 */
	public <T extends BCiOutputDataObject> BCigdOtherMandantDataLinkOTO<T> fillOtherMandantDataLinkOTO(
			BCigdOtherMandantDataLinkOTO<T> aOtherMandantDataLinkOTO,
			BCiSessionUser aSessionUser,
			BCcDataId aLinkedDataId,
			String aLinkedDataLabel,
			T aLinkedData,
			BCnMandant aLinkedMandant,
			BCnPermissionLevel aDataLinkPermissionLevel) {

		Map<BCnMandant, BCiSessionUserContext> userContextMap = aSessionUser.getUserContextMap();
		BCiSessionUserContext sessionUserContext = userContextMap.get(aLinkedMandant);
		boolean userLogged = sessionUserContext != null;

		aOtherMandantDataLinkOTO.setDataLinkPermissionLevel(aDataLinkPermissionLevel);
		aOtherMandantDataLinkOTO.setLinkedDataId(aLinkedDataId);
		aOtherMandantDataLinkOTO.setLinkedDataLabel(aLinkedDataLabel);
		aOtherMandantDataLinkOTO.setLinkedData(aLinkedData);
		aOtherMandantDataLinkOTO.setMandant(aLinkedMandant);
		aOtherMandantDataLinkOTO.setUserContextCode(aLinkedMandant == null ? null : aLinkedMandant.getItemCode());
		aOtherMandantDataLinkOTO.setUserLogged(userLogged);

		return aOtherMandantDataLinkOTO;
	}

	/**
	 * Fills {@link BCiOtherMandantDataLinksOTO}
	 *
	 * @param <T> Type of the linked data
	 * @param aOtherMandantDataLinksOTO TO to fill
	 * @param aOtherMandantDataLinkList the list of the other mandant data links
	 * @param aDataLinkPermissionLevel Permission level
	 * @return Filled TO
	 */
	public <T extends BCiOutputDataObject> BCigdOtherMandantDataLinksOTO<T> fillOtherMandantDataLinksOTO(
			BCigdOtherMandantDataLinksOTO<T> aOtherMandantDataLinksOTO,
			List<BCiOtherMandantDataLinkOTO<T>> aOtherMandantDataLinkList,
			BCnPermissionLevel aDataLinkPermissionLevel) {

		aOtherMandantDataLinksOTO.setDataLinkPermissionLevel(aDataLinkPermissionLevel);
		aOtherMandantDataLinksOTO.setOtherMandantDataLinkList(aOtherMandantDataLinkList);

		return aOtherMandantDataLinksOTO;
	}

	/**
	 * Fills {@link BCiDataDocumentItemOTO}
	 *
	 * @param aDataDocumentItemOTO TO to fill
	 * @param aDataDocumentEO Data document EO
	 * @return Filled TO
	 */
	public BCigdDataDocumentItemOTO fillDataDocumentItemOTO(
			BCigdDataDocumentItemOTO aDataDocumentItemOTO,
			BCiDataDocumentEO aDataDocumentEO) {

		BCiKeyValueOTO<BCcDataId, String> documentDescriptor = createDocumentDescriptionOTO(aDataDocumentEO.getDocument(), false);

		aDataDocumentItemOTO.setDataDocumentId(aDataDocumentEO.getDataDocumentId());
		aDataDocumentItemOTO.setKeyword(aDataDocumentEO.getKeyword());
		aDataDocumentItemOTO.setDescription(aDataDocumentEO.getDescription());
		aDataDocumentItemOTO.setDocument(documentDescriptor);

		return aDataDocumentItemOTO;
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
	 * Creates list of data document items
	 *
	 * @param aDataDocumentCollection Collection of data document EOs
	 * @return list of data document items
	 */
	public List<BCiDataDocumentItemOTO> createDataDocumentItemList(Collection<? extends BCiDataDocumentEO> aDataDocumentCollection) {

		List<BCiDataDocumentItemOTO> dataDocumentItemList = new ArrayList<>(aDataDocumentCollection.size());
		for (BCiDataDocumentEO dataDocumentEO : aDataDocumentCollection) {
			BCigdDataDocumentItemOTO dataDocumentItemOTO = fillDataDocumentItemOTO(new BCcgdDataDocumentItemOTO(), dataDocumentEO);
			dataDocumentItemList.add(dataDocumentItemOTO);
		}

		return dataDocumentItemList;
	}

	/**
	 * Creates list of library items
	 *
	 * @param aLibraryItemCollection Library item EO
	 * @return the list of library items
	 */
	public List<BCiKeyValueOTO<BCcDataId, String>> createLibraryItemList(Collection<? extends BCiLibraryItemEO> aLibraryItemCollection) {

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = new ArrayList<>(aLibraryItemCollection.size());
		for (BCiLibraryItemEO libraryItemEO : aLibraryItemCollection) {

			BCiKeyValueOTO<BCcDataId, String> keyValueOTO = createLibraryItemOTO(libraryItemEO);

			keyValueList.add(keyValueOTO);
		}

		return keyValueList;
	}

	/**
	 * Creates library item OTO
	 *
	 * @param aLibraryItemEO Library item EO
	 * @return the library item description
	 */
	public BCiKeyValueOTO<BCcDataId, String> createLibraryItemOTO(BCiLibraryItemEO aLibraryItemEO) {

		if (aLibraryItemEO == null) {
			return null;
		}
		else {
			BCiKeyValueOTO<BCcDataId, String> libraryItemOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aLibraryItemEO.getItemId(),
					aLibraryItemEO.getItemName());

			return libraryItemOTO;
		}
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
	 * Creates document description
	 *
	 * @param aDocumentEO Document EO
	 * @param aIncludingFileExtension Indicates whether the file extension is added to document name
	 * @return the document description
	 */
	protected BCiKeyValueOTO<BCcDataId, String> createDocumentDescriptionOTO(BCcDocumentEO aDocumentEO, boolean aIncludingFileExtension) {
		if (aDocumentEO == null) {
			return null;
		}
		else {
			String documentName = aDocumentEO.getDocumentName();
			if (aIncludingFileExtension) {
				String fileExtension = aDocumentEO.getFileName();
				if (StringUtils.isNotEmpty(fileExtension)) {
					if (!fileExtension.startsWith(".")) {
						fileExtension = "." + fileExtension;
					}
					documentName = documentName + fileExtension;
				}
			}

			BCiKeyValueOTO<BCcDataId, String> documentDescriptionOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aDocumentEO.getDocumentId(),
					documentName);

			return documentDescriptionOTO;
		}
	}

}

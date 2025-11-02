package com.bcpraha.prj.psafs.bl.facade.common;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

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
import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.grid.BCiGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCiGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigSortOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCcgdStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiDateCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordVersionOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiTreeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCigdBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCigdCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCigdDateCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCigdIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCigdRecordVersionOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCigdStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCigdTreeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiCommonLocalizedReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiCommonLocalizedReportTemplateDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiProcessAwareModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdCommonLocalizedReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdCommonLocalizedReportTemplateDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdDataOriginTypeAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdMarketContextAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdMarketMandantContextAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdProcessAwareModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportStatisticsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCigdExternalSystemDataExportAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCigdOpportunityAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdMandantKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdCurrencyKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiDataDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiDataOriginDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;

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
	 * Fills {@link BCiSkippableMessageOTO}
	 *
	 * @param aSkippableMessageOTO TO to fill
	 * @param aMessageType Message type
	 * @param aText Text
	 * @param aIsSkippable is skippable
	 * @param aMessageCode message code
	 * @return filled TO
	 */
	public BCigdSkippableMessageOTO fillSkippableMessageOTO(
			BCigdSkippableMessageOTO aSkippableMessageOTO,
			BCnMessageType aMessageType,
			String aText,
			boolean aIsSkippable,
			String aMessageCode) {

		fillMessageOTO(aSkippableMessageOTO, aMessageType, aText);
		aSkippableMessageOTO.setSkippable(aIsSkippable);
		aSkippableMessageOTO.setMessageCode(aMessageCode);

		return aSkippableMessageOTO;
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
	 * Fills KeyValueOTO or creates a default one if the supplied object is null.
	 *
	 * @param aObject object
	 * @param aKeyExtractor function to get key from the casted object
	 * @param aValueExtractor function to get value from the casted object
	 * @param <K> key type
	 * @param <C> object type
	 * @return filled KeyValueOTO
	 */
	protected <K, C> BCiKeyValueOTO<K, String> createNullableKeyValueOTO(
			C aObject,
			Function<C, K> aKeyExtractor,
			Function<C, String> aValueExtractor) {

		if (aObject == null) {
			return createAllItemKeyValueOTO();
		}

		return fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				aKeyExtractor.apply(aObject),
				aValueExtractor.apply(aObject));
	}

	/**
	 * Creates default KeyValueOTO for {@code null} key. The value is set to a constant.
	 *
	 * @param <K> Key type
	 * @return default KeyValueOTO
	 */
	public <K> BCiKeyValueOTO<K, String> createAllItemKeyValueOTO() {
		return fillKeyValueOTO(new BCcgdKeyValueOTO<>(), null, BCsLocalizator.getText(BCrgPSAFSBundle.COMMON_ITEM_ALL));
	}

	/**
	 * Creates default KeyValueOTO for "ALL" item. The value is set to a constant.
	 *
	 * @param aKey Key
	 * @return default KeyValueOTO
	 */
	public BCiKeyValueOTO<String, String> createAllItemKeyValueOTO(String aKey) {
		return fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aKey, BCsLocalizator.getText(BCrgPSAFSBundle.COMMON_ITEM_ALL));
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
	 * Fills {@link BCiMarketMandantContextAwareOTO}
	 *
	 * @param aMarketMandantContextAwareOTO OTO to fill
	 * @param aMarketMandantDependentEO market mandant dependent EO
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @return filled OTO
	 */
	public BCigdMarketMandantContextAwareOTO fillMarketMandantContextAwareOTO(
			BCigdMarketMandantContextAwareOTO aMarketMandantContextAwareOTO,
			BCiMarketMandantDependentEO aMarketMandantDependentEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aMarketMandantContextAwareOTO,
				aMarketMandantDependentEO.getMarket(),
				aMarketMandantDependentEO.getMandant(),
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		return aMarketMandantContextAwareOTO;
	}

	/**
	 * Fills {@link BCiMarketMandantContextAwareOTO}
	 *
	 * @param aMarketMandantContextAwareOTO OTO to fill
	 * @param aMarketEO market
	 * @param aMandantEO mandant
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @return filled OTO
	 */
	public BCigdMarketMandantContextAwareOTO fillMarketMandantContextAwareOTO(
			BCigdMarketMandantContextAwareOTO aMarketMandantContextAwareOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel) {

		fillMarketContextAwareOTO(aMarketMandantContextAwareOTO, aMarketEO, aMarketFieldPermissionLevel);

		aMarketMandantContextAwareOTO.setMandant(aMandantEO != null ? fillMandantKeyValueOTO(new BCcgdMandantKeyValueOTO(), aMandantEO) : null);
		aMarketMandantContextAwareOTO.setMandantCode(aMandantEO != null ? aMandantEO.getMandantCode() : null);

		aMarketMandantContextAwareOTO.setMandantFieldPermissionLevel(aMandantFieldPermissionLevel);

		return aMarketMandantContextAwareOTO;
	}

	/**
	 * Fills {@link BCiMarketContextAwareOTO}
	 *
	 * @param aMarketContextAwareOTO TO to fill
	 * @param aMarketEO market EO
	 * @param aMarketFieldPermissionLevel market field permission
	 * @return Filled OTO
	 */
	public BCigdMarketContextAwareOTO fillMarketContextAwareOTO(
			BCigdMarketContextAwareOTO aMarketContextAwareOTO,
			BCcMarketEO aMarketEO,
			BCnPermissionLevel aMarketFieldPermissionLevel) {

		aMarketContextAwareOTO.setMarket(createLibraryItemOTO(aMarketEO));
		aMarketContextAwareOTO.setMarketCode(aMarketEO != null ? aMarketEO.getMarketCode() : null);
		aMarketContextAwareOTO.setMarketFieldPermissionLevel(aMarketFieldPermissionLevel);

		return aMarketContextAwareOTO;
	}

	/**
	 * Fills mandant key value OTO
	 *
	 * @param aMandantKeyValueOTO key value OTO
	 * @param aMandantEO mandant EO
	 * @return filled TO
	 */
	public BCigdMandantKeyValueOTO fillMandantKeyValueOTO(
			BCigdMandantKeyValueOTO aMandantKeyValueOTO,
			BCcMandantEO aMandantEO) {

		BCnMandant mandant = aMandantEO.getMandant();

		fillKeyValueOTO(aMandantKeyValueOTO, aMandantEO.getMandantId(), BCsLocalizator.getText(mandant.getLocalizationKey()));
		aMandantKeyValueOTO.setMandantCode(aMandantEO.getMandantCode());

		return aMandantKeyValueOTO;
	}

	/**
	 * Fills mandant key value OTO
	 *
	 * @param aMandantKeyValueOTO key value OTO
	 * @return filled TO
	 */
	public BCigdMandantKeyValueOTO fillNullableMandantKeyValueOTO(BCigdMandantKeyValueOTO aMandantKeyValueOTO) {

		fillKeyValueOTO(aMandantKeyValueOTO, null, BCsLocalizator.getText(BCrgPSAFSBundle.COMMON_ITEM_ALL));
		aMandantKeyValueOTO.setMandantCode(null);

		return aMandantKeyValueOTO;
	}

	/**
	 * Fills currency key value OTO
	 *
	 * @param aCurrencyKeyValueOTO key value OTO
	 * @param aCurrencyEO currency EO
	 * @return filled TO
	 */
	public BCigdCurrencyKeyValueOTO fillCurrencyKeyValueOTO(
			BCigdCurrencyKeyValueOTO aCurrencyKeyValueOTO,
			BCcCurrencyEO aCurrencyEO) {

		fillKeyValueOTO(aCurrencyKeyValueOTO, aCurrencyEO.getCurrencyId(), aCurrencyEO.getIso3Code());
		aCurrencyKeyValueOTO.setCurrencySymbol(aCurrencyEO.getCurrencySymbol());

		return aCurrencyKeyValueOTO;
	}

	/**
	 * Fills {@link BCiLanguageKeyValueOTO}
	 *
	 * @param aLanguageKeyValueOTO TO to fill
	 * @param aLanguageEO language EO
	 * @return filled OTO
	 */
	public BCigdLanguageKeyValueOTO fillLanguageKeyValueOTO(BCigdLanguageKeyValueOTO aLanguageKeyValueOTO, BCcLanguageEO aLanguageEO) {
		/* HPTASK simon.kohout 21.09.2020 12:29 add new column with "localized" lang name */
		fillKeyValueOTO(aLanguageKeyValueOTO, aLanguageEO.getItemId(), aLanguageEO.getLanguageName());
		aLanguageKeyValueOTO.setCode(aLanguageEO.getIso2Code());

		return aLanguageKeyValueOTO;
	}

	/**
	 * Fills {@link BCiMarketMandantContextAwareOTO}
	 *
	 * @param aDataOriginTypeAwareOTO OTO to fill
	 * @param aDataOriginTypeDependentEO data origin dependent EO
	 * @return filled OTO
	 */
	public BCigdDataOriginTypeAwareOTO fillDataOriginTypeAwareOTO(
			BCigdDataOriginTypeAwareOTO aDataOriginTypeAwareOTO,
			BCiDataOriginDependentEO aDataOriginTypeDependentEO) {

		fillDataOriginTypeAwareOTO(
				aDataOriginTypeAwareOTO,
				aDataOriginTypeDependentEO.getOriginType());

		return aDataOriginTypeAwareOTO;
	}

	/**
	 * Fills {@link BCiMarketMandantContextAwareOTO}
	 *
	 * @param aDataOriginTypeAwareOTO OTO to fill
	 * @param aDataOriginType data origin type
	 * @return filled OTO
	 */
	public BCigdDataOriginTypeAwareOTO fillDataOriginTypeAwareOTO(
			BCigdDataOriginTypeAwareOTO aDataOriginTypeAwareOTO,
			BCnDataOriginType aDataOriginType) {

		aDataOriginTypeAwareOTO.setOriginType(aDataOriginType);

		return aDataOriginTypeAwareOTO;
	}

	/**
	 * Fills {@link BCiExternalSystemDataExportAwareOTO}
	 *
	 * @param aExternalSystemDataExportAwareOTO OTO to fill
	 * @param aExternalSystemDataExportStatisticsOTO statistics OTO
	 * @return filled TO
	 */
	public BCigdExternalSystemDataExportAwareOTO fillExternalSystemDataExportAwareOTO(
			BCigdExternalSystemDataExportAwareOTO aExternalSystemDataExportAwareOTO,
			BCiExternalSystemDataExportStatisticsOTO aExternalSystemDataExportStatisticsOTO) {
		aExternalSystemDataExportAwareOTO.setExternalSystemDataExportStatistics(aExternalSystemDataExportStatisticsOTO);

		return aExternalSystemDataExportAwareOTO;
	}

	/**
	 * Fills {@link BCiGridConfigFieldOTO}
	 *
	 * @param aGridConfigFieldOTO OTO to fill
	 * @param aGridFieldDefinitionOTO the source field definition
	 * @return filled OTO
	 */
	public BCigdGridConfigFieldOTO fillGridConfigFieldOTO(
			BCigdGridConfigFieldOTO aGridConfigFieldOTO,
			BCiGridFieldDefinitionOTO aGridFieldDefinitionOTO) {

		aGridConfigFieldOTO.setName(aGridFieldDefinitionOTO.getSystemName());
		aGridConfigFieldOTO.setWidth(aGridFieldDefinitionOTO.getWidth());
		aGridConfigFieldOTO.setIsSelected(true);

		return aGridConfigFieldOTO;
	}

	/**
	 * Fills {@link BCiGridConfigSortOTO}
	 *
	 * @param aGridConfigSortOTO OTO to fill
	 * @param aFieldName the field name
	 * @param aSortType the sort type
	 * @return filled OTO
	 */
	public BCigdGridConfigSortOTO fillGridConfigSortOTO(BCigdGridConfigSortOTO aGridConfigSortOTO, String aFieldName, BCnSortType aSortType) {

		aGridConfigSortOTO.setName(aFieldName);
		aGridConfigSortOTO.setType(aSortType);

		return aGridConfigSortOTO;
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
	 * Fills {@link BCiCellValueOTO}
	 *
	 * @param <T> value type
	 * @param aCellValueOTO TO to fill
	 * @param aValue the value
	 * @param aTooltip the tool tip
	 * @param aDirty the dirty flag
	 * @param aChangeDate the change date
	 * @param aModificationPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public <T> BCigdCellValueOTO<T> fillCellValueOTO(
			BCigdCellValueOTO<T> aCellValueOTO,
			T aValue,
			String aTooltip,
			boolean aDirty,
			Date aChangeDate,
			BCnPermissionLevel aModificationPermissionLevel) {

		aCellValueOTO.setValue(aValue);
		aCellValueOTO.setTooltip(aTooltip);
		aCellValueOTO.setDirty(aDirty);
		aCellValueOTO.setChangeTimestamp(aChangeDate == null ? null : aChangeDate.getTime());
		aCellValueOTO.setModificationPermissionLevel(aModificationPermissionLevel);

		return aCellValueOTO;
	}

	/**
	 * Fills {@link BCiIntegerCellValueOTO}
	 *
	 * @param aCellValueOTO TO to fill
	 * @param aValue the value
	 * @param aTooltip the tool tip
	 * @param aDirty the dirty flag
	 * @param aMinValue the minimal value
	 * @param aMaxValue the maximal value
	 * @param aChangeDate the change timestamp
	 * @param aModificationPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdIntegerCellValueOTO fillIntegerCellValueOTO(
			BCigdIntegerCellValueOTO aCellValueOTO,
			Integer aValue,
			String aTooltip,
			boolean aDirty,
			Integer aMinValue,
			Integer aMaxValue,
			Date aChangeDate,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCellValueOTO(aCellValueOTO, aValue, aTooltip, aDirty, aChangeDate, aModificationPermissionLevel);

		aCellValueOTO.setMinValue(aMinValue);
		aCellValueOTO.setMaxValue(aMaxValue);

		return aCellValueOTO;
	}

	/**
	 * Fills {@link BCiBigDecimalCellValueOTO}
	 *
	 * @param aCellValueOTO TO to fill
	 * @param aValue the value
	 * @param aTooltip the tool tip
	 * @param aDirty the dirty flag
	 * @param aMinValue the minimal value
	 * @param aMaxValue the maximal value
	 * @param aChangeDate the change timestamp
	 * @param aModificationPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdBigDecimalCellValueOTO fillBigDecimalCellValueOTO(
			BCigdBigDecimalCellValueOTO aCellValueOTO,
			BigDecimal aValue,
			String aTooltip,
			boolean aDirty,
			BigDecimal aMinValue,
			BigDecimal aMaxValue,
			Date aChangeDate,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCellValueOTO(aCellValueOTO, aValue, aTooltip, aDirty, aChangeDate, aModificationPermissionLevel);

		aCellValueOTO.setMinValue(aMinValue);
		aCellValueOTO.setMaxValue(aMaxValue);

		return aCellValueOTO;
	}

	/**
	 * Fills {@link BCiStringCellValueOTO}
	 *
	 * @param aCellValueOTO TO to fill
	 * @param aValue the value
	 * @param aTooltip the tool tip
	 * @param aDirty the dirty flag
	 * @param aChangeDate the change timestamp
	 * @param aModificationPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdStringCellValueOTO fillStringCellValueOTO(
			BCigdStringCellValueOTO aCellValueOTO,
			String aValue,
			String aTooltip,
			boolean aDirty,
			Date aChangeDate,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCellValueOTO(aCellValueOTO, aValue, aTooltip, aDirty, aChangeDate, aModificationPermissionLevel);

		return aCellValueOTO;
	}

	/**
	 * Fills {@link BCiDateCellValueOTO}
	 *
	 * @param aCellValueOTO TO to fill
	 * @param aValue the value
	 * @param aTooltip the tool tip
	 * @param aDirty the dirty flag
	 * @param aMinValue the minimal value
	 * @param aMaxValue the maximal value
	 * @param aChangeDate the change timestamp
	 * @param aModificationPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdDateCellValueOTO fillDateCellValueOTO(
			BCigdDateCellValueOTO aCellValueOTO,
			Date aValue,
			String aTooltip,
			boolean aDirty,
			Date aMinValue,
			Date aMaxValue,
			Date aChangeDate,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCellValueOTO(aCellValueOTO, aValue, aTooltip, aDirty, aChangeDate, aModificationPermissionLevel);
		aCellValueOTO.setMinValue(aMinValue);
		aCellValueOTO.setMaxValue(aMaxValue);

		return aCellValueOTO;
	}

	/**
	 * Creates the default integer cell value
	 *
	 * @param aValue the value
	 * @return the default integer cell value
	 */
	public BCiIntegerCellValueOTO createDefaultCellValueOTO(Integer aValue) {
		return fillIntegerCellValueOTO(new BCcgdIntegerCellValueOTO(), aValue, null, false, null, null, null, BCnPermissionLevel.DISABLED);
	}

	/**
	 * Creates the default bigDecimal cell value
	 *
	 * @param aValue the value
	 * @return the default bigDecimal cell value
	 */
	public BCiBigDecimalCellValueOTO createDefaultCellValueOTO(BigDecimal aValue) {
		return fillBigDecimalCellValueOTO(
				new BCcgdBigDecimalCellValueOTO(),
				aValue,
				null,
				false,
				null,
				null,
				null,
				BCnPermissionLevel.DISABLED);
	}

	/**
	 * Creates the default string cell value
	 *
	 * @param aValue the value
	 * @return the default string cell value
	 */
	public BCiStringCellValueOTO createDefaultCellValueOTO(String aValue) {
		return fillStringCellValueOTO(new BCcgdStringCellValueOTO(), aValue, null, false, null, BCnPermissionLevel.DISABLED);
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
	 * Fills {@link BCiProcessAwareModificationResultOTO}
	 *
	 * @param aProcessAwareModificationResultOTO TO to fill
	 * @param aSuccess success
	 * @param aMessageOTO message OTO
	 * @param aSkippableMessageList skippable message list
	 * @param aProcessId post process ID
	 * @param aProcessName process name
	 * @param aIsPostProcess is post process
	 * @return filled TO
	 */
	public BCigdProcessAwareModificationResultOTO fillProcessAwareModificationResultOTO(
			BCigdProcessAwareModificationResultOTO aProcessAwareModificationResultOTO,
			boolean aSuccess,
			BCiMessageOTO aMessageOTO,
			List<BCiSkippableMessageOTO> aSkippableMessageList,
			String aProcessId,
			String aProcessName,
			boolean aIsPostProcess) {

		fillModificationResultOTO(aProcessAwareModificationResultOTO, aSuccess, aMessageOTO);
		aProcessAwareModificationResultOTO.setSkippableMessageList(aSkippableMessageList);
		aProcessAwareModificationResultOTO.setProcessId(aProcessId);
		aProcessAwareModificationResultOTO.setProcessName(aProcessName);
		aProcessAwareModificationResultOTO.setPostProcess(aIsPostProcess);

		return aProcessAwareModificationResultOTO;
	}

	/**
	 * Fills {@link BCiModificationResultOTO}
	 *
	 * @param aTreeItemOTO TO to fill
	 * @param aChildren children
	 * @param aLeaf leaf
	 * @param aExpanded expanded
	 * @param <T> t
	 * @return filled TO
	 */
	public <T extends BCiTreeItemOTO<T>> BCigdTreeItemOTO<T> fillTreeItemOTO(
			BCigdTreeItemOTO<T> aTreeItemOTO,
			List<T> aChildren,
			Boolean aLeaf,
			Boolean aExpanded) {

		aTreeItemOTO.setChildren(aChildren);
		aTreeItemOTO.setLeaf(aLeaf);
		aTreeItemOTO.setExpanded(aExpanded);

		return aTreeItemOTO;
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
		aFieldDescriptorOTO.setInactive(false);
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
	public BCigdKeyValueOTO<BCcDataId, String> createLibraryItemOTO(BCiLibraryItemEO aLibraryItemEO) {

		if (aLibraryItemEO == null) {
			return null;
		}

		return fillLibraryItemOTO(new BCcgdKeyValueOTO<>(), aLibraryItemEO);
	}

	/**
	 * @param aKeyValueOTO key value OTO
	 * @param aLibraryItemEO Library item EO
	 * @return the library item description
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillLibraryItemOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCiLibraryItemEO aLibraryItemEO) {

		BCigdKeyValueOTO<BCcDataId, String> libraryItemOTO = fillKeyValueOTO(
				aKeyValueOTO,
				aLibraryItemEO.getItemId(),
				aLibraryItemEO.getItemName());

		return libraryItemOTO;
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
			String displayName = resolveDisplayName(aUserEO, null, aIncludeLogin);
			return fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aUserEO.getUserId(), displayName);
		}
	}

	/**
	 * Resolves the sales area name
	 *
	 * @param aSalesAreaEO the sales area EO
	 * @param aIncludeSalesAreaType Indicates whether the sales area type has to be added
	 * @return the sales area name
	 */
	protected String resolveSalesAreaName(BCcSalesAreaEO aSalesAreaEO, boolean aIncludeSalesAreaType) {
		if (aSalesAreaEO == null) {
			return null;
		}
		BCnSalesAreaType salesAreaType = aSalesAreaEO.getSalesAreaType();

		StringBuilder builder = new StringBuilder();
		if (aIncludeSalesAreaType) {
			builder.append(StringUtils.rightPad(BCsLocalizator.getText(salesAreaType.getLocalizationKey()) + ":", 3));
		}
		builder.append(aSalesAreaEO.getSalesAreaName());
		if (BCnSalesAreaType.DEALER.equals(salesAreaType) && aSalesAreaEO.getBusinessType() != null) {
			builder.append(" (").append(BCsLocalizator.getText(aSalesAreaEO.getBusinessType().getLocalizationKey())).append(")");
		}

		return builder.toString();
	}

	/**
	 * Resolves display name
	 *
	 * @param aUserEO User record
	 * @return Display name
	 */
	protected String resolveDisplayName(BCcUserEO aUserEO) {
		return resolveDisplayName(aUserEO, null, false);
	}

	/**
	 * Resolves display name
	 *
	 * @param aUserEO User record
	 * @param aUserRole the user role (optional)
	 * @return Display name
	 */
	protected String resolveDisplayName(BCcUserEO aUserEO, BCnUserRole aUserRole) {
		return resolveDisplayName(aUserEO, aUserRole, false);
	}

	/**
	 * Resolves display name
	 *
	 * @param aUserEO User record
	 * @param aUserRole the user role (optional)
	 * @param aIncludeLogin Decides whether to append the login name to the displayed string
	 * @return Display name
	 */
	protected String resolveDisplayName(BCcUserEO aUserEO, BCnUserRole aUserRole, boolean aIncludeLogin) {

		if (aUserEO == null) {
			return null;
		}

		String result = BCsCommonUtils.resolveDisplayName(aUserEO.getFirstName(), aUserEO.getLastName(), aUserRole);
		if (aIncludeLogin) {
			result += " (" + aUserEO.getUsername() + ")";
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

	/**
	 * Fills {@link BCiCommonLocalizedReportTemplateDataOTO}
	 *
	 * @param aLocalizedReportTemplateDataOTO TO to fill
	 * @param aTemplateMarketCode the template market code
	 * @param aTemplateLanguageCode the template language code
	 * @return OTO to fill
	 */
	protected BCigdCommonLocalizedReportTemplateDataOTO fillCommonLocalizedReportTemplateDataOTO(
			BCigdCommonLocalizedReportTemplateDataOTO aLocalizedReportTemplateDataOTO,
			String aTemplateMarketCode,
			String aTemplateLanguageCode) {

		aLocalizedReportTemplateDataOTO.setTemplateMarketCode(aTemplateMarketCode);
		aLocalizedReportTemplateDataOTO.setTemplateLanguageCode(aTemplateLanguageCode);

		return aLocalizedReportTemplateDataOTO;
	}

	/**
	 * Fills {@link BCiCommonLocalizedReportDataOTO}
	 *
	 * @param aLocalizedReportDataOTO TO to fill
	 * @param aTemplateMarketEO the template market
	 * @param aMarketEO the market
	 * @param aLanguageEO the language
	 * @return OTO to fill
	 */
	protected BCigdCommonLocalizedReportDataOTO fillCommonLocalizedReportDataOTO(
			BCigdCommonLocalizedReportDataOTO aLocalizedReportDataOTO,
			BCcMarketEO aTemplateMarketEO,
			BCcMarketEO aMarketEO,
			BCcLanguageEO aLanguageEO) {

		aLocalizedReportDataOTO.setTemplateMarketCode(aTemplateMarketEO == null ? null : aTemplateMarketEO.getMarketCode());
		aLocalizedReportDataOTO.setTemplateLanguageCode(aLanguageEO.getIso2Code());

		aLocalizedReportDataOTO.setMarketCode(aMarketEO.getMarketCode());
		aLocalizedReportDataOTO.setLanguageCode(aLanguageEO.getIso2Code());

		aLocalizedReportDataOTO.setTimeZoneID(BCsLocaleContextHolder.getTimeZone().getID());

		return aLocalizedReportDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerKeyValueOTO}
	 *
	 * @param aCustomerKeyValueOTO TO to fill
	 * @param aCustomerEO the name of the customer
	 * @return Filled TO
	 */
	protected BCigdCustomerKeyValueOTO fillCommonCustomerKeyValueOTO(
			BCigdCustomerKeyValueOTO aCustomerKeyValueOTO,
			BCcCustomerEO aCustomerEO) {

		BCcDataId customerId = aCustomerEO.getCustomerId();
		String customerLegalName = aCustomerEO.getCustomerLegalName();
		String customerNationalIdent = aCustomerEO.getCustomerNationalIdent();
		String customerCode = aCustomerEO.getCustomerCode();

		String customerValue = BCsCommonUtils.resolveCustomerNameAndNumber(customerLegalName, customerCode);

		customerValue = StringUtils.isEmpty(aCustomerEO.getCity()) ? customerValue : customerValue + ", " + aCustomerEO.getCity();

		this.fillKeyValueOTO(aCustomerKeyValueOTO, customerId, customerValue);
		aCustomerKeyValueOTO.setCustomerCode(customerCode);
		aCustomerKeyValueOTO.setCustomerNationalIdent(customerNationalIdent);
		aCustomerKeyValueOTO.setCustomerLegalName(customerLegalName);
		aCustomerKeyValueOTO.setLeaser(aCustomerEO.isLeaser());

		return aCustomerKeyValueOTO;
	}

	/**
	 * Fills {@link BCiOpportunityAwareOTO}
	 *
	 * @param aOpportunityAwareOTO TO to fill
	 * @param aOpportunityDataOTO opportunity data OTO
	 * @return filled OTO
	 */
	protected BCigdOpportunityAwareOTO fillOpportunityAwareOTO(
			BCigdOpportunityAwareOTO aOpportunityAwareOTO,
			BCiOpportunityDataOTO aOpportunityDataOTO) {
		aOpportunityAwareOTO.setOpportunityData(aOpportunityDataOTO);

		return aOpportunityAwareOTO;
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

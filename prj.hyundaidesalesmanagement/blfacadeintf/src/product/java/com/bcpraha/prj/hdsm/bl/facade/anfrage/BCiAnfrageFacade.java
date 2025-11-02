package com.bcpraha.prj.hdsm.bl.facade.anfrage;
import java.util.List;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageAnlassLoesungTyp;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import org.springframework.transaction.annotation.Transactional;
import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnMeineAnfragePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnAnfrageGridViewType;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommentRestrictEmpfaengerRequestITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonEmpfaengerItemOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.sun.istack.Nullable;

/**
 * <p>
 * Title: {@link BCiAnfrageFacade}
 * </p>
 * <p>
 * Description: AnfrageFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-05-2023 16:49
 */
public interface BCiAnfrageFacade {

	/**
	 * @return the outputObject
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMeineAnfragePortletBasicInfoOTO getPortletBasicInfo();

	/**
	 * @param aViewType AnfrageGridViewType
	 * @param aGridConfiguration GridConfiguration
	 * @param aFilteringEntity MeineAnfragePortletFilteringEntity
	 * @param aFilterValue FilterValue
	 * @return GridConfiguration Object
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyMeineAnfrageGridConfiguration(
			@NotNull BCnAnfrageGridViewType aViewType, @NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration,
			BCnMeineAnfragePortletFilteringEntity aFilteringEntity,	String aFilterValue);

	/**
	 * @param aViewType  AnfrageGridViewType
	 * @param aGridConfiguration GridConfigurationO
	 * @return GridConfiguration Object
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyAnfrageGridConfiguration(
			@NotNull BCnAnfrageGridViewType aViewType,@Nullable BCnMeineAnfragePortletFilteringEntity aFilteringEntity,@Nullable String aFilterValue, @NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);


	/**
	 * Get browse data for Kulanzquote
	 *
	 * @param aDataFilter Data filter
	 * @param aJahr year
	 * @return browse data for Meine fahrzeuge
	 */
	@NotNull
	@Valid
	@ValidTO
	BCigdKulanzquoteBrowseViewOTO getKulanzquoteBrowseData(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter, Integer aJahr);

	/**
	 * Get browse data for Meine fahrzeuge
	 *
	 * @param aDataFilter Data filter
	 * @return browse data for Meine fahrzeuge
	 */
	@NotNull
	@Valid
	@ValidTO
	BCigdAnfrageBrowseViewOTO getBrowseData(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aFilteringEntity MeineAnfragePortletFilteringEntity
	 * @param aSecondComponentValue SecondComponentValue
	 * @return MeineAnfragePortletData Object
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMeineAnfragePortletDataOTO getPortletData(
			@Valid @ValidTO BCnMeineAnfragePortletFilteringEntity aFilteringEntity,
			String aSecondComponentValue);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getAnfrageBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @param aJahr year
	 * @return process identifier.
	 */
	@NotNull
	String getKulanzquoteBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter, Integer aJahr);

	/**
	 * @return list of Anfrage-Typ for combobox
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiCommonString4ComboOTO> getAnfrageTypList4Combo();

	/**
	 * @return list of Zustaendig values for combobox in Anfrage browse grid
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCommonString4ComboOTO> getZustaendigList4Filter();

	/**
	 * @return list of ErstelltVon values for combobox in Anfrage browse grid
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCommonString4ComboOTO> getErstelltVonList4Filter();

	/**
	 * Gets list of districts sorted alphabetically
	 *
	 * @return List of districts which user can use for filtering
	 */
	@Valid
	@ValidTO
	List<BCiDistriktOTO> getDistriktList();

	/**
	 * Gets list of regions sorted alphabetically
	 *
	 * @return List of regions which user can use for filtering
	 */
	@Valid
	@ValidTO
	List<BCiRegionOTO> getRegionList();

	/**
	 * @param aRequest request from PL
	 * @return Anfrage basic info
	 */
	@Valid
	@ValidTO
	BCiAnfrageBasicInfoOTO getBasicInfo(@Valid @ValidTO BCiAnfrageBasicInfoRequestITO aRequest);

	/**
	 * @param aIdAnfrage request from PL - Kulanz identifier
	 * @return list of Kulanz Bemerkungen
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiAnfrageCommentItemOTO> getBemerkungList(@Valid	@ValidTO Long aIdAnfrage);

	/**
	 * @return List of KulanzQuoteJahr
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<Integer> getKulanzQuoteJahrCombo();

	/**
	 * @param aRequest request from PL
	 * @return list of items for the history subtab in the Kulanz detail
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiAnfrageHistorieItemOTO> getAnfrageHistoryList(@Valid	@ValidTO BCiAnfrageBasicInfoRequestITO aRequest);

	/**
	 * @return default values for the Anfrage creation dialog
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	BCiAnfrageDefaultInfoOTO getAnfrageDefaultInfo();

	/**
	 * @param aRequest request from PL for Wertigkeit info
	 * @return data for the Wertigkeit subtab in Kulanz detail
	 */

	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	BCiKulanzTabInfoOTO getKulanzInfo(@Valid @ValidTO  BCiKulanzTabInfoITO aRequest);

	/**
	 * @param aRequest Kulanz request
	 * @return list of localized items for combobox in status change dialog
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiLocalizedEnumOTO> getStatusList4StatusChangeDialog(@Valid	@ValidTO BCiAnfrageBasicInfoRequestITO aRequest);

	/**
	 * @param aRequest request from PL
	 * @return list of Zustaendig values for combobox in status change dialog
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiCommonLongAndStringOTO> getZustaendigList4StatusChangeDialog(@Valid	@ValidTO BCiAnfrageStatusInfoITO aRequest);

	/**
	 * @param aRequest request from PL
	 * @return list of <ID; Name> of active users (used for Bearbeiter settings)
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiCommonLongAndStringOTO> getBearbeiterList(@Valid	@ValidTO BCiAnfrageBasicInfoRequestITO aRequest);

	/**
	 * getExistingAnfrageForCombo
	 *
	 * @param aAnfrageLike AnfrageLike
	 * @return List of Common String Object
	 */
	@Valid
	@ValidTO
	List<BCiCommonLongAndStringOTO> getExistingAnfrageForCombo(@Nullable String aAnfrageLike);

	/**
	 * @param aIdAnfrageAnlassLoesung Identifier AnfrageAnlassLoesung
	 * @param aTyp AnfrageAnlassLoesungTyp
	 * @param aIdAnfrageAnlass identifier of selected Anlass
	 * @return list of options for combobox "Loesung"
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiAnfrageLoesungItemOTO> getAnfrageAnlassLoesungList4Combo(Long aIdAnfrageAnlassLoesung, Long aIdAnfrageAnlass, BCnAnfrageAnlassLoesungTyp aTyp);

	/**
	 * @param aAnfrageTyp Kulanz type
	 * @return list of Anlaesse (only those Anlass items are returned that have been checked by the second person - i.e. 4-eyes principle is fulfilled)
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiAnfrageAnlassComboOTO> getAnlassListCombo(BCnAnfrageTypProgramCode aAnfrageTyp);

	/**
	 * @return List of Anfrage Combo
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiLocalizedEnumOTO> getAnfrageTypList4ComboNewAnfrage();

	/**
	 * @return list of Sichtbar fuer values (comment visibility)
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiLocalizedEnumOTO> getSichtbarFuerList();

	/**
	 * @return list of user groups that can be selected in the Freigabe definition (combobox Freigabe
	 * von)
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiCommonLongAndStringOTO> getBenutzerGrp4Freigabe();

	/**
	 * @param aIdAnfrageAnlass Identifier for AnfrageAnlass
	 * @return default list of user groups
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiCommonLongAndStringOTO> getDefaultCommentUserGroups(Long aIdAnfrageAnlass);

	/**
	 * @param aClassification visibility of the comment
	 * @param aIdAnfrageAnlass Identifier for AnfrageAnlass
	 * @return list of user groups
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	List<BCiCommonLongAndStringOTO> getCommentUserGroups(BCnAdminInternAllClassification aClassification, Long aIdAnfrageAnlass);


	/**
	 * saveAnfrageBemerung
	 *
	 * @param aAnfrage AnfrageInfoITO
	 * @return AnfrageInsertInfo Object
	 */
	@Valid
	@ValidTO
	BCiAnfrageInsertInfoOTO saveAnfrageBemerkung(@Valid @ValidTO BCiAnfrageInfoITO aAnfrage);

	/**
	 * @param aComment comment to be inserted
	 * @return identifier of the newly inserted Kulanz comment
	 */
	Long insertComment(@Valid @ValidTO BCiAnfrageCommentInfoITO aComment);

	/**
	 * @return Anfrage number for the newly created Anfrage
	 */
	String getAnfrageNumber();

	/**
	 * @param aIdKulanzBemerkung Kulanz Bemerkung identifier
	 * @param aVersion           version
	 */
	void deleteComment(Long aIdKulanzBemerkung, Long aVersion);

	/**
	 * @param aRequest request from PL
	 * @return initialization data for the Kulanz status dialog
	 */
	@Valid
	@ValidTO
	BCiAnfrageStatusInfoOTO getStatusInitValues(@Valid @ValidTO BCiNewAnfrageStatusInfoITO aRequest);

	/**
	 * @param aComment Kulanz Bemerkung info to be updated
	 */
	void updateComment(@Valid @ValidTO BCiAnfrageCommentInfoITO aComment);

	/**
	 * @param aData Anfrage data to be updated
	 * @return possible problem with email notification sending, <code>null</code> if everything is
	 * passed.
	 */
	String updateAnfrage(@Valid @ValidTO BCiAnfrageSaveInfoITO aData);

	/**
	 * @param aData data to be verified
	 * @return info about results of uniqueness checking - if there is different Anfrage with the same dealer, Kulanztyp and Bezug,
	 * the user must be informed about that to decide whether the Anfrage should be saved anyway or not
	 */
	@Valid
	@ValidTO
	BCiAnfrageUniquenessInfoOTO checkKulanzDuplicity(@Valid @ValidTO BCiAnfrageSaveInfoITO aData);

	/**
	 * getAnfrageBemerkungInfo
	 * @param aIdAnfrage Identifier for Anfrage
	 * @return AnfrageBemerkungInfo Object
	 */

	@Valid
	@ValidTO
	BCiAnfrageBemerkungInfoOTO getAnfrageBemerkungInfo(Long aIdAnfrage);

	/**
	 * @param aRequest request from PL
	 * @return list of default items set for the Freigabe grid regardless on the saved values to the
	 * given Kulanz. This is useful when the user changes the Bereich/Anlass and the
	 * application reloads the Freigabe grid by the default items.
	 */

	@Valid
	@ValidTO
	List<BCiAnfrageFreigabeItemOTO> getDefaultFreigabeList(@Valid @ValidTO BCiAnfrageBasicInfoRequestITO aRequest);

	/**
	 * @param aRequest request from PL
	 * @return items of the Empfaenger-Liste restricted by the new value of "Sichbar fuer" field (the
	 * invalid values have been removed).
	 */
	@Valid
	@ValidTO
	List<BCiCommonEmpfaengerItemOTO> restrictCommentUserGroups(@Valid @ValidTO	BCiCommentRestrictEmpfaengerRequestITO aRequest);

	/**
	 * @param aRequest request from PL
	 * @return sample document as input for the import routine
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	BCiDocumentOTO getSampleDocument4Import(@Valid @ValidTO BCiAnfrageBasicInfoRequestITO aRequest);

	/**
	 *
	 *
	 * @param aRequest request from PL with identifier of import file
	 * @return list of Bezuege from the import file
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	BCiAnfrageBezugImportInfoOTO importBezuege(@Valid @ValidTO BCiAnfrageBezugImportRequestITO aRequest);

	/**
	 * @param aRequest request from PL
	 * @return info for the subtab Freigabe in the Kulanz detail
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	BCiAnfrageBezugInfoOTO getBezugInfo(@Valid @ValidTO BCiAnfrageBezugInfoRequestITO aRequest);

	/**
	 * @param aBezugRequest Bezug item from PL (filled by the user in the Bezug dialog)
	 * @return item for the grid (incl. IDs and checks whether the given record corresponds with the
	 * 		rules)
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true, rollbackFor = Throwable.class)
	BCiAnfrageBezugItemOTO getAnfrageBezugItemInclVerification(@Valid @ValidTO BCiAnfrageBezugRequestITO aBezugRequest);


	/**
	 * Update the Einzelfreigabe record for the given parameter. It makes the same operation as the
	 * update method for Kulanz but this is used for the direct update of the Einzelfreigabe from the
	 * grid in the view mode.
	 *
	 * @param aFreigabeItem Freigabe item to be updated
	 * @return change timestamp of the actualized Einzelfreigabe record
	 */
	@Valid
	@ValidTO
	BCiAnfrageUpdateWrapperOTO updateEinzelfreigabe(@Valid @ValidTO BCiAnfrageFreigabeItemITO aFreigabeItem);
}

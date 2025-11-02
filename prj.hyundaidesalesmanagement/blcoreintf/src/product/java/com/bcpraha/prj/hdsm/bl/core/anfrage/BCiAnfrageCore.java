package com.bcpraha.prj.hdsm.bl.core.anfrage;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.common.BCnTrueFalseUndefined;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonEmpfaengerItemITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonEmpfaengerItemOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEinzelfreigabeEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzTypEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzBemerkungEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

/**
 * <p>
 * Title: {@link BCiAnfrageCore}
 * </p>
 * <p>
 * Description:AnfrageCore
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-05-2023 16:51
 */
@Validated
public interface BCiAnfrageCore {

	/**
	 * browse data
	 *
	 * @param aDataFilter, filter settings
	 * @param aSessionBenutzer SessionBenutzer
	 * @param aJahr year
	 * @return KulanzquoteBrowseView output Object
	 */
	BCigdKulanzquoteBrowseViewOTO getKulanzquoteBrowseData(
			BCiDataFilterITO<?> aDataFilter,
			BCiSessionBenutzer aSessionBenutzer,
			Integer aJahr);

	/**
	 * browse data
	 *
	 * @param aDataFilter, filter settings
	 * @param aSessionBenutzer SessionBenutzer
	 * @return AnfrageBrowseViewOTO
	 */
	BCigdAnfrageBrowseViewOTO getBrowseData(BCiDataFilterITO<?> aDataFilter, BCiSessionBenutzer aSessionBenutzer);

	/**
	 * @return list of Anfrage types for combo in browse list filter
	 */
	List<BCiCommonString4ComboOTO> getAnfrageTypList4Combo();

	/**
	 * @param aDataFilter , filter settings
	 * @param aSessionBenutzer , current benutzer
	 * @return list count
	 */
	Long getBrowseItemListCount(BCiDataFilterITO<?> aDataFilter, BCiSessionBenutzer aSessionBenutzer);

	/**
	 * @param aIdAnfrage {@link BCcKulanzEO#getIdKulanz()}
	 * @return Anfrage entity according to the given identifier incl. all relations
	 */
	BCcKulanzEO getAnfrageFullEntity(Long aIdAnfrage);

	/**
	 * @param aIdAnfrage Anfrage identifier
	 * @param aSessionBenutzer SessionBenutzer
	 * @return list of Kulanz Bemerkungen
	 */
	List<BCiAnfrageCommentItemOTO> getBemerkungList(Long aIdAnfrage, BCiSessionBenutzer aSessionBenutzer);

	/**
	 * @param aIdAnfrage Kulanz identifier
	 * @return maximal IdKulanzBemerkung for the given Anfrage identifier
	 */
	Long getLatestIdKulanzBemerkung(Long aIdAnfrage);

	/**
	 * @param aRequest request from PL
	 * @return list of items for the history subtab in the Kulanz detail
	 */
	List<BCiAnfrageHistorieItemOTO> getAnfrageHistoryList(BCiAnfrageBasicInfoRequestITO aRequest);

	/**
	 * @return distinct year from CREATE DATE column...from BCcKulanzEO
	 */
	List<Integer> getKulanzQuoteJahrCombo();

	/**
	 * getBemerkungEmpfaengerModificationRight
	 *
	 * @param aIstHaendler IstHaendler
	 * @return  PermissionLevel for BemerkungEmpfaengerModificationRight
	 */
	BCnPermissionLevel getBemerkungEmpfaengerModificationRight(boolean aIstHaendler);

	/**
	 * @param aKulanzEntity       Kulanz entity
	 * @param aIsDefaultRequired  <code>true</code> if the default set of Freigabe items is requested (it has no sense for new Kulanz - the
	 *                            default set is always returned for the new Kulanz)
	 * @param aKulanzAnlassEntity if the parameteraIsDefaultRequired is set to <code>true</code> then the logic uses this property to load a
	 *                            default set of Freigaben to the given Anlass, Otherwise this property is ignored and the really saved Anlass from the Kulanz entity
	 *                            (the first param) is used.
	 * @param aSessionBenutzer SessionBenutzer
	 * @return list of Freigaben for the Freigabe grid in Kulanz detail
	 */
	List<BCiAnfrageFreigabeItemOTO> getFreigabeList(
			BCcKulanzEO aKulanzEntity,
			Boolean aIsDefaultRequired,
			BCcKulanzAnlassEO aKulanzAnlassEntity,
			BCiSessionBenutzer aSessionBenutzer);

	/**
	 * @param aIdKulanzEinzelfreigabe identifier of the requested Einzelfreigabe entity
	 * @return Einzelfreigabe entity of the given identifier
	 */
	BCcKulanzEinzelfreigabeEO getFreigabeEntity(Long aIdKulanzEinzelfreigabe);

	/**
	 * @param aFreigabeEntity freigabe entity to be persisted
	 */
	void updateKulanzEinzelfreigabe(BCcKulanzEinzelfreigabeEO aFreigabeEntity);

	/**
	 * check if  Freigabe Available For the combination of parameter
	 * @param aIdKulanz , uniqueidentifier of Kulanz entity
	 * @param aEinzelFrgabeList , list of values of Einzel FrgabeList for kulanz
	 * @param  aIsAll, tru if need to check all freigabe is equal to the singleton list of aEinzelFrgabeList, else false (at least 1)
	 * @return true if either of the values in the list aEinzelFrgabeList is available for IdKulanz in entity BCcKulanzEnzelfreigabeEO
	 */
	boolean isFreigabeAvailableFor(long aIdKulanz, List<BCnTrueFalseUndefined> aEinzelFrgabeList,boolean aIsAll);

	/**
	 * getExistingAnfrageForCombo
	 *
	 * @param aAnfrageLike anfrageLike
	 * @return List odf Common String Object
	 */
	List<BCiCommonLongAndStringOTO> getExistingAnfrageForCombo(String aAnfrageLike);

	/**
	 * @return Anfrage number for the newly created Anfrage
	 */
	String getAnfrageNumber();

	/**
	 * @param aIdBenutzerGrp Identifier for BenuzertGrp
	 * @param aAnfrageTyp kulanz type
	 * @return list of Anlaesse (only those Anlass items are returned that have been checked by the second person - i.e. 4-eyes principle is fulfilled)
	 */
	List<BCiAnfrageAnlassComboOTO> getAnlassList4Combo( Long aIdBenutzerGrp,
			BCnAnfrageTypProgramCode aAnfrageTyp);

	/**
	 * getAnfrageTypEntityList
	 *
	 * @return List of KulanzTyp Entitty Object
	 */
	List<BCcKulanzTypEO> getAnfrageTypEntityList();

	/**
	 * @return list of workflow user groups (at the moment used for filter in browse Antrag view).
	 */
	List<BCiCommonLongAndStringOTO> getListOfWorkflowBenutzerGrpIdAndName();

	/**
	 * @param aUserRole list of user roles
	 * @return list of items for the combo (e.g. Empfaenger-Liste)
	 */
	List<BCiCommonLongAndStringOTO> getBenutzerGrpList4Combo(final BCnBenutzerRolle... aUserRole);

	/**
	 * @param aKulanzEntity Kulanz entity to be persisted
	 * @return identifier of the newly created Kulanz Antrag
	 */
	Long insertKulanz(BCcKulanzEO aKulanzEntity);


	/**
	 * @param aKulanzBemerkungEntity entity to be inserted
	 * @return identifier of the newly inserted comment
	 */
	Long insertComment(BCcKulanzBemerkungEO aKulanzBemerkungEntity);

	/**
	 * @param aIdAnfrage {@link BCcKulanzAnlassEO#getIdKulanzAnlass()}
	 * @return entity identified by the specified ID
	 */
	BCcKulanzEO getAnfrageEntity(Long aIdAnfrage);

	/**
	 * @param aIdKulanzBemerkung Kulanz Bemerkung identifier
	 * @return {@link BCcKulanzBemerkungEO} instance of the given identifier
	 */
	BCcKulanzBemerkungEO getKulanzBemerkung(Long aIdKulanzBemerkung);

	/**
	 * @param aKulanzBemerkungEntity entity to be deleted
	 */
	void deleteKulanzBemerkung(BCcKulanzBemerkungEO aKulanzBemerkungEntity);

	/**
	 * @param aIdBenutzerGrp the unique identifier of the user group
	 * @return entity object with user group
	 */
	BCcRolleEO getBenutzerGrp(final Long aIdBenutzerGrp);

	/**
	 * @param aIdBemerkung identifier of the comment
	 * @param aIdParent identifier of the parental record for the comment
	 * @param aIdCreateUser create user's identifier of the comment
	 * @param aDatum date of the comment
	 * @param aCommand command
	 * @param aSessionBenutzer SessionBenutzer
	 */
	void checkDeleteUpdateCommentAllowed(
			final Long aIdBemerkung,
			final Long aIdParent,
			final Long aIdCreateUser,
			final Date aDatum,
			final BCiMaxCommentIdLoaderCommand aCommand,
			final BCiSessionBenutzer aSessionBenutzer);

	/**
	 * @param aKulanzBemerkung updated entity to be persisted
	 */
	void updateKulanzBemerkung(BCcKulanzBemerkungEO aKulanzBemerkung);

	/**
	 * @param aRole role  (e.g. {@link BCnBenutzerRolle} )
	 * @return entity object with user group
	 */
	BCcRolleEO getBenutzerGrp(BCnBenutzerRolle aRole);

	/**
	 * Get Benutzer rolle by Benutzer rolle enum
	 *
	 * @param aBenutzerRolle Benutzer rolle enum
	 * @return Benutzer rolle
	 */
	BCcRolleEO getBenutzerRolle(BCnBenutzerRolle aBenutzerRolle);

	/**
	 * getBemerkungEntityList
	 * @param aIstHaendler IstHaendler
	 * @param aIdKulanz Identifier for Kulanz
	 * @return List of KulanzBemerkung
	 */
	List<BCcKulanzBemerkungEO> getBemerkungEntityList(final Long aIdKulanz,boolean aIstHaendler);

	/**
	 * @param aKulanzEntity Kulanz entity to be persisted
	 */
	void updateKulanz(BCcKulanzEO aKulanzEntity);

	/**
	 * @param aSessionBenutzer SessionBenutzer
	 * @return if current session role is admin role
	 */
	boolean isAdminUser( BCiSessionBenutzer aSessionBenutzer);
	/**
	 * @param aKulanzEntity parental Kulanz entity
	 * @param aFreigabeItemITO Freigabe item to be found
	 * @return Kulanz Einzelfreigabe of the given parameters
	 */
	BCcKulanzEinzelfreigabeEO findFreigabeEntity(BCcKulanzEO aKulanzEntity, BCiAnfrageFreigabeItemITO aFreigabeItemITO);

	/**
	 * @param aAnfrageStatus Anfrage status
	 * @param aFreigabeEntity Freigabe entity where the values should be actualized
	 * @param aEinzelfreigabe requested Freigabe value
	 * @param  aIdBenutzer current benutzer Id
	 * @param aChangeTimestamp change timestamp of the Freigabe entity
	 */
	void updateEinzelfreigabeValue(
			BCnAnfrageStatus aAnfrageStatus,
			BCcKulanzEinzelfreigabeEO aFreigabeEntity,
			BCnTrueFalseUndefined aEinzelfreigabe,
			Long aIdBenutzer,
			Long aChangeTimestamp);

	/**
	 * @param aKulanzEntity Kulanz entity
	 * @return value for {@link BCcKulanzEO#getOffeneFreigabe()}
	 */
	String getOffeneFreigabeText(BCcKulanzEO aKulanzEntity);

	/**
	 * @param aData data from PL to be verified
	 * @param aKulanzEO Kulanz entity to be updated after verification
	 * @return info about results of uniqueness checking - if there is different Kulanz with the same dealer, Kulanztyp and Bezug,
	 * 		the user must be informed about that to decide whether the Kulanz should be saved anyway or not
	 */
	BCiAnfrageUniquenessInfoOTO checkKulanzDuplicity(BCiAnfrageSaveInfoITO aData, BCcKulanzEO aKulanzEO);


	/**
	 * @param aEmpfaengerList items of the Empfaenger-Liste on PL
	 * @param aUserRole available user roles
	 * @return items of the Empfaenger-Liste restricted by the new value of "Sichbar fuer" field (the invalid values that do not pass the
	 * 		parameter aUserRole have been removed).
	 */
	List<BCiCommonEmpfaengerItemOTO> restrictEmpfaengerList(
			final List<BCiCommonEmpfaengerItemITO> aEmpfaengerList,
			final BCnBenutzerRolle... aUserRole);

	/**
	 * @param aKulanzEntity Kulanz entity which  should be imported
	 * @return sample document as input for the import routine
	 */
	BCiDocumentOTO getSampleDocument4Import(BCcKulanzEO aKulanzEntity);

	/**
	 * Process Bezuege from uploaded file and return them as a list for PL. This import method does NOT save anything into the database,
	 * it only returns data for PL where the user can still change them.
	 *
	 * @param aDocument     document entity (import file)
	 * @param aKulanzEO     Kulanz entity
	 * @return list of Bezuege from the import file
	 */
	BCiAnfrageBezugImportInfoOTO importBezuege(BCcDokumentEO aDocument, BCcKulanzEO aKulanzEO);

	/**
	 * @param aBezugRequest Bezug item from PL (filled by the user in the Bezug dialog)
	 * @param aKulanzEntity Kulanz entity
	 * @return item for the grid (incl. IDs and checks whether the given record corresponds with the rules)
	 */
	BCiAnfrageBezugItemOTO getAnfrageBezugItemInclVerification(BCiAnfrageBezugRequestITO aBezugRequest, BCcKulanzEO aKulanzEntity);

	/**
	 * @param aIdKulanz identifier for kulanz
	 * @param aKulanzEntity Kulanz entuity
	 * @return list of Bezug items
	 */
	List<BCiAnfrageBezugItemOTO> getBezugList(Long aIdKulanz, BCcKulanzEO aKulanzEntity);

	/**
	 * @param aKulanzEntity Kulanz entity as a parent
	 * @param aBezugList Bezug list from PL
	 * 		this option has no influence on other Bezug types
	 */
	void processBezuege(BCcKulanzEO aKulanzEntity, List<BCiAnfrageBezugItemITO> aBezugList);

	/**
	 * @param aJahr            Kulanz year
	 * @param aIdHaendler      dealer identifier (incl. all dealers that are in the dealer group with the
	 *                         parent dealer)
	 * @return list of Kulanzen in the status "Freigegeben" for the Kulanz combo in VFW module
	 */
	List<BCiCommonLongAndStringOTO> getKulanzList4VfwCombo(
			Integer aJahr,
			Long... aIdHaendler);

	/**
	 * @param aIdAnfrage      anfrage identifier
	 * @return list of Amodell set  combo in VFW module
	 */
	List<BCiCommonLongAndStringOTO> getModellSetList4VfwCombo(
			Long aIdAnfrage);
}

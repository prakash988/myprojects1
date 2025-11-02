package com.bcpraha.prj.hdsm.dal.dao.anfrage;

import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.common.BCnTrueFalseUndefined;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.*;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzNeueBemerkungEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.meinefzg.BCcVBdMeineFahrzeugeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;

/**
 * <p>
 * Title: {@link BCiAnfrageDAO}
 * </p>
 * <p>
 * Description: AnfrageDAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17 -05-2023 17:00
 */
public interface BCiAnfrageDAO extends BCiCommonDAO {

	/**
	 * @param aIdAnfrage {@link BCcKulanzEO#getIdKulanz()}
	 * @return Anfrage entity according to the given identifier incl. all relations
	 */
	BCcKulanzEO getAnfrageFullEntity(Long aIdAnfrage);

	/**
	 * @param aDataFilter grid filter
	 * @param aJahr year
	 * @return list of haendlers
	 */
	List<BCiKulanzquoteBrowseViewItemOTO> getKulanzquoteItemList(BCiDataFilterITO<?> aDataFilter, Integer aJahr);

	/**
	 * @param aDataFilter grid filter
	 * @return count of records
	 */
	Long getKulanzquoteItemCount(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get List of anfrage anlass
	 *
	 * @param aDataFilter filter
	 * @param aBenutzerId Benutzer Id
	 * @return List of anfrage anlass
	 */
	List<BCiAnfrageBrowseViewItemOTO> getBrowseItemList(BCiDataFilterITO<?> aDataFilter, Long aBenutzerId);

	/**
	 * Get total count of anfrage anlass
	 *
	 * @param aDataFilter a data filter
	 * @param aBenutzerId Benutzer Id
	 * @return count of all anfrage
	 */
	Long getBrowseTotalCountOfItems(BCiDataFilterITO<?> aDataFilter, Long aBenutzerId);

	/**
	 * @param aRequest request from PL
	 * @return list of items for the history subtab in the Kulanz detail
	 */
	List<BCiAnfrageHistorieItemOTO> getAnfrageHistoryList(BCiAnfrageBasicInfoRequestITO aRequest);
	/**
	 * @return list of Kulanz types for combo in browse list filter
	 */
	List<BCiCommonString4ComboOTO> getKulanzTypList4Combo();

	/**
	 * @param aIdAnfrage {@link BCcKulanzAnlassEO#getIdKulanzAnlass()}
	 * @return entity identified by the specified ID
	 */
	BCcKulanzEO getAnfrageEntity(Long aIdAnfrage);

	/**
	 * @param aAnfrageEntity entity to be updated
	 */
	void updateAnfrage(BCcKulanzEO aAnfrageEntity);

	/**
	 * @param aIdAnfrageAnlass identifier of Kulanz-Anlass
	 * @return true if Kulanz-Anlass is already used by some Kulanz, false otherwise
	 */
	boolean isAnfrageInUse(Long aIdAnfrageAnlass);

	/**
	 * @param aAnfrageEO entity to be deleted
	 */
	void deleteAnfrageAnlassEntity(BCcKulanzEO aAnfrageEO);

	/**
	 *
	 * @param aIdAnfrage Kulanz identifier
	 * @param aIstHaendler, is current benutzer handler
	 * @return List of KulanzBemerkung
	 */
	List<BCcKulanzBemerkungEO> getKulanzBemerkungList(Long aIdAnfrage,Boolean aIstHaendler);

	/**
	 * @param aIdAnfrage Kulanz identifier
	 * @return maximal IdKulanzBemerkung for the given Anfrage identifier
	 */
	Long getLatestIdKulanzBemerkung(Long aIdAnfrage);

	/**
	 * @return distinct year from CREATE DATE column...from BCcKulanzEO
	 */
	List<Integer> getKulanzQuoteJahrCombo();

	/**
	 * @param aIdKulanz Kulanz identifier
	 * @return list of Freigaben to the specified Kulanz
	 */
	List<BCcKulanzEinzelfreigabeEO> getFreigabeList(Long aIdKulanz);

	/**
	 * @param aFreigabeEntity freigabe entity to be persisted
	 */
	void updateKulanzEinzelfreigabe(BCcKulanzEinzelfreigabeEO aFreigabeEntity);

	/**
	 * @param aIdKulanzEinzelfreigabe identifier of the requested Einzelfreigabe entity
	 * @return Einzelfreigabe entity of the given identifier
	 */
	BCcKulanzEinzelfreigabeEO getFreigabeEntity(Long aIdKulanzEinzelfreigabe);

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
	 * @param aAnfrageLike AnfrageLike
	 * @return List of Objects
	 */
	List<BCiCommonLongAndStringOTO> getExistingAnfrageForCombo(String aAnfrageLike);

	/**
	 * @param aJahr year
	 * @return Kulanz number postfix
	 * @see BCcKulanzEO#getNummer()
	 */
	Long getAnfrageNumberPostfix(Integer aJahr);

	/**
	 * @param aKulanzEntity Kulanz entity to be persisted
	 * @return identifier of the newly created Kulanz Antrag
	 */
	Long insertKulanz(BCcKulanzEO aKulanzEntity);


	/**
	 * @param aKulanzBemerkungEntity entity to be inserted
	 * @return identifier of the newly inserted comment
	 */
	Long insertKulanzComment(BCcKulanzBemerkungEO aKulanzBemerkungEntity);

	/**
	 * @param aIdKulanz Kulanz identifier
	 * @param aIdBenutzerGrp user group identifier
	 * @return <code>true</code> if the Kulanz contains some Bemerkung to be read by the given user group
	 */
	Boolean getIsBemerkungZuLesen(Long aIdKulanz, Long aIdBenutzerGrp);

	/**
	 * @param aKulanzEntity Kulanz entity as owner
	 * @param aBenutzerGrp user group as owner
	 * @return entity of {@link BCcKulanzNeueBemerkungEO} if there exists some for the given user group, <code>null</code> otherwise.
	 */
	BCcKulanzNeueBemerkungEO getKulanzNeueBemerkung(BCcKulanzEO aKulanzEntity, BCcRolleEO aBenutzerGrp);

	/**
	 * @param aEntity entity to be persisted
	 */
	void insertKulanzNeueBemerkung(BCcKulanzNeueBemerkungEO aEntity);

	/**
	 * Delete all available (if any) records for the given Kulanz in the entity
	 * {@link BCcKulanzNeueBemerkungEO}
	 *
	 * @param aKulanzEntity owner of the {@link BCcKulanzNeueBemerkungEO} entities
	 */
	void deleteKulanzNeueBemerkung(BCcKulanzEO aKulanzEntity);

	/**
	 * getAnfrageTypEntityList
	 *
	 * @return List of KulanzTyp
	 */
	List<BCcKulanzTypEO> getAnfrageTypEntityList();

	/**
	 * @param aIdBenutzerGrp Identifier for BenutzerGrp
	 * @param aAnfrageTyp Kulanz type
	 * @return list of Anlaesse (only those Anlass items are returned that have been checked by the second person - i.e. 4-eyes principle is fulfilled)
	 */
	List<BCiAnfrageAnlassComboOTO> getAnlassListCombo(
			final Long aIdBenutzerGrp,
			final BCnAnfrageTypProgramCode aAnfrageTyp);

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
	 * @param aKulanzBemerkung updated entity to be persisted
	 */
	void updateKulanzBemerkung(BCcKulanzBemerkungEO aKulanzBemerkung);

	/**
	 * @param aKulanzEntity Kulanz entity to be persisted
	 */
	void updateKulanz(BCcKulanzEO aKulanzEntity);

	/**
	 * @param aFGN a FGN
	 * @param aIdHaendler Identifier for the haendler
	 * @return {@link BCcVBdMeineFahrzeugeEO}  instance of the given identifier
	 */
	BCcVBdMeineFahrzeugeEO getMeineFahrzeuge(String aFGN, Long aIdHaendler);

	/**
	 * Gets the List of VKulanzBezug
	 *
	 * @param aIdKulanz Identifier for Kulanz
	 * @return List of VkulanzBezug
	 */
	List<BCcVKulanzBezugEO> getKulanzBezugList(Long aIdKulanz);

	/**
	 * @param aPramienAntragItem Bezug identification
	 * @param aKulanzEO updated Kulanz
	 * @return list of Kulanz with the same Bezug, dealer and KulanzTyp but different from the updated Kulanz
	 */
	List<BCcKulanzEO> getDifferentAnfrageWithSameBezugPramienAntragOrNull(BCiAnfrageBezugPramienAntragCheckTO aPramienAntragItem, BCcKulanzEO aKulanzEO);

	/**
	 * @param aVfwItem Bezug identification
	 * @param aKulanzEO updated Kulanz
	 * @return list of Kulanz with the same Bezug, dealer and KulanzTyp but different from the updated Kulanz
	 */
	List<BCcKulanzEO> getDifferentAnfrageWithSameBezugVfwOrNull(BCiAnfrageBezugVfwCheckTO aVfwItem, BCcKulanzEO aKulanzEO);

	/**
	 * @param aLwItem Bezug identification
	 * @param aKulanzEO updated Kulanz
	 * @return list of Kulanz with the same Bezug, dealer and KulanzTyp but different from the updated Kulanz
	 */
	List<BCcKulanzEO> getDifferentAnfrageWithSameBezugLwOrNull(BCiAnfrageBezugLwCheckTO aLwItem, BCcKulanzEO aKulanzEO);

	/**
	 * @param aIdModellSet Identifier for ModellSet
	 * @return {@link BCcModellSetEO} instance of the given Identifier
	 */
	BCcModellSetEO getModellSetEO(Long aIdModellSet);

	/**
	 * @param aModellSetName ModellSet Name
	 * @param  aJahr year
	 * @param aNutzungType NutzungType
	 * @return {@link BCcModellSetEO} model set based on name
	 */
	BCcModellSetEO getModellSetInfo(final String aModellSetName, Integer aJahr,String aNutzungType);

	/**
	 * @param aJahr Kulanz year
	 * @param aIdHaendler dealer identifier (incl. all dealers that are in the dealer group with the
	 * 		parent dealer)
	 * @return list of Kulanzen for the Kulanz combo in VFW module
	 */
	List<BCiAnfrageInfo4ComboOTO> getKulanzList4VfwCombo(Integer aJahr, Long... aIdHaendler);

	/**
	 * @param aIdAnfrage anfrage identifier
	 * @return list of Amodell set  combo in VFW module
	 */
	List<BCiCommonLongAndStringOTO> getModellSetList4VfwCombo(
			Long aIdAnfrage);
}
